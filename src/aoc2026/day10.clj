(ns aoc2026.day10
  (:require [clojure.string :as str]
            [aoc2024.search :as search]))

(defn parse-input [input]
  (->> (str/split input #"\R\R")
       (map str/split-lines)))

(defn locate [c region]
  (for [[i row] (map-indexed vector region)
        [j val] (map-indexed vector row)
        :when (= val c)]
    [i j]))

(defn free? [region pos]
  (#{\. \@ \S} (get-in region pos)))

(defn move [pos d]
  (mapv + pos d))

(defn fewest-instructions [region start end]
  (:path-cost
    (search/uniform-cost
      (reify search/Problem
        (initial-state [_]
          start)
        (goal? [_ pos] (= pos end))
        (actions [_ pos]
          (for [d [[0 1] [1 0] [0 -1] [-1 0]]
                :when (free? region (move pos d))]
            d))
        (result [this pos action]
          (move pos action))
        (step-cost [this state action]
          1)))))

(defn distance-map
  "BFS from `end`: map of every reachable free cell -> steps to `end`."
  [region end]
  (loop [dist {end 0}
         frontier [end]
         k 0]
    (if (empty? frontier)
      dist
      (let [next (distinct
                   (for [p frontier
                         d [[0 1] [1 0] [0 -1] [-1 0]]
                         :let [n (move p d)]
                         :when (and (free? region n) (not (dist n)))]
                     n))]
        (recur (into dist (map vector next (repeat (inc k))))
               next
               (inc k))))))

(defn fewest-instructions-broadcast [region starts ends]
  (let [ends (vec ends)
        ;; computed once per region instead of a search per robot per node
        dists (mapv #(distance-map region %) ends)]
    (:path-cost
     (search/A*
        (reify search/Problem
          (initial-state [_]
            (vec starts))
          (goal? [_ positions] (= positions ends))
          (actions [_ positions]
            (for [d [[0 1] [1 0] [0 -1] [-1 0]]
                  :when (some #(free? region (move % d)) positions)]
              d))
          (result [this positions action]
            (mapv (fn [p]
                    (let [n (move p action)]
                      (if (free? region n) n p)))
                  positions))
          (step-cost [this state action]
            1))
        (fn [{:keys [state]}]
          (reduce max (map get dists state)))))))

(defn solve-part1 [input]
  (apply *
    (for [region input
          :let [starts (locate \@ region)
                ends (locate \S region)]]
      (apply +
        (for [[s e] (map vector starts ends)]
          (fewest-instructions region s e))))))

(defn solve-part2 [input]
  (apply *
    (for [region input
          :let [starts (locate \@ region)
                ends (locate \S region)]]
      (fewest-instructions-broadcast region starts ends))))
