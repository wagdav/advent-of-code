(ns aoc2025.day10
  (:require [clojure.string :as str]))

(def example-input "[.##.] (3) (1,3) (2) (2,3) (0,2) (0,1) {3,5,4,7}
[...#.] (0,2,3,4) (2,3) (0,4) (0,1,2) (1,2,3,4) {7,5,12,7,2}
[.###.#] (0,1,2,3,4) (0,3,4) (0,1,2,4,5) (1,2) {10,11,11,5,10,5}")

(defn power [s]
  (loop [[f & r] (seq s) p '(())]
    (if f (recur r (concat p (map (partial cons f) p)))
        p)))

(defn parse-input [input]
  (->> (str/split-lines input)
       (map (fn [line]
              (let [parts (str/split line #" ")]
                {:indicators (->> (first parts)
                                  (keep #{\. \#})
                                  (mapv {\. false \# true}))
                 :buttons (->> (butlast parts)
                               (drop 1)
                               (map #(re-seq #"\d+" %))
                               (map #(mapv parse-long %))
                               (map set))
                 :joltages (->> (last parts)
                                (re-seq #"\d+")
                                (mapv parse-long))})))))

(defn toggle [state buttons]
  (map-indexed (fn [i s]
                 (if (buttons i)
                   (not s)
                   s))
               state))

(defn increase-joltage [state buttons]
  (loop [i 0
         res state]
    (if (= i (count state))
      res
      (recur
       (inc i)
       (if (buttons i)
         (update res i inc)
         res)))))

(increase-joltage [1 2 3 4 5] #{0})

(defn fewest-presses-power [{:keys [indicators buttons]}]
  (apply min
         (for [subset (power (set buttons))
               :let [rr (reduce
                         toggle
                         (vec (repeat (count indicators) false))
                         subset)]
               :when (= rr indicators)]
           (count subset))))

(->> example-input
     parse-input
     second
     fewest-presses-power)

(defn solve-part1 [input]
  (apply + (map fewest-presses-power input)))

(defn- rref
  "Reduced row echelon form of an augmented matrix (exact rationals).
   Returns [reduced-matrix pivots], pivots = [row col] pairs. Last column is the RHS."
  [mat]
  (let [rows (count mat) cols (count (first mat))]
    (loop [m (mapv vec mat) r 0 c 0 pivots []]
      (if (or (= r rows) (= c (dec cols))) [m pivots]
          (if-let [prow (first (filter #(not (zero? (get-in m [% c]))) (range r rows)))]
            (let [m  (if (= prow r) m (assoc m r (m prow) prow (m r)))
                  pv (get-in m [r c])
                  m  (assoc m r (mapv #(/ % pv) (m r)))
                  m  (reduce (fn [m i]
                               (if (= i r) m
                                   (let [f (get-in m [i c])]
                                     (if (zero? f) m
                                         (assoc m i (mapv - (m i) (mapv #(* f %) (m r))))))))
                             m (range rows))]
              (recur m (inc r) (inc c) (conj pivots [r c])))
            (recur m r (inc c) pivots))))))

(defn- grid
  "Cartesian product of (range 0 (inc c)) for each cap c, as a seq of vectors."
  [caps]
  (reduce (fn [acc c] (for [xs acc, t (range 0 (inc c))] (conj xs t)))
          [[]] caps))

(defn fewest-presses
  "Min total button presses to reach the target joltages. Each press adds 1 to every
   index a button covers, so this is an integer linear program: minimise (sum x) with
   A x = joltages, x >= 0. Gaussian elimination pins all but a handful of free buttons;
   we then try every non-negative assignment of those few and keep the cheapest feasible
   one. (A search over joltage vectors never scaled: values reach ~270, hundreds of
   presses deep.)"
  [{:keys [buttons joltages]}]
  (let [buttons (vec buttons)
        n   (count buttons)
        cap (fn [j] (apply min (map joltages (buttons j))))   ; most presses button j allows
        ;; eliminate big-cap buttons first, leaving small-cap ones free -> small grid
        cols (vec (sort-by (comp - cap) (range n)))
        aug  (for [i (range (count joltages))]
               (conj (mapv #(if (contains? (buttons %) i) 1 0) cols) (joltages i)))
        [R pivots] (rref (vec aug))
        frees (remove (set (map second pivots)) (range n))
        ;; each pinned button's count as an affine form of the free counts t: rhs - coefs·t
        forms (for [[r _] pivots] [(get-in R [r n]) (mapv #(get-in R [r %]) frees)])]
    (->> (grid (map #(cap (cols %)) frees))
         (keep (fn [t]
                 (let [xs (map (fn [[rhs coefs]] (- rhs (reduce + (map * coefs t)))) forms)]
                   (when (every? #(and (integer? %) (>= % 0)) xs)
                     (apply + (concat xs t))))))
         (reduce min ##Inf))))

(defn solve-part2 [input]
  (apply + (map fewest-presses input)))

(comment
  (time (->> example-input
             parse-input
             solve-part2)))
