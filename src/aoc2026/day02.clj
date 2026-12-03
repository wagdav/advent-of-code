(ns aoc2026.day02
  (:require [clojure.string :as str]))

(defn parse-input [input]
  (str/trim-newline input))

(def waypoints (zipmap "roygbv" (range)))
(def waypoints-rev (zipmap (range) "roygbv"))

(defn solve-part1 [input]
  (second
   (reduce
    (fn [[from distance] w]
      (let [to (waypoints w)
            delta (mod (- (+ 6 to) from) 6)]
        [to (+ distance (if (zero? delta) 6 delta))]))
    [0 0]
    input)))

(defn solve-part2 [input]
  (loop [from 0
         distance 0
         instructions (frequencies input)]
    (if (every? zero? (map second instructions))
      distance
      (let [step (->> (range (+ 6 from) from -1)
                      (map #(mod % 6))
                      (map waypoints-rev)
                      (some (fn [candidate]
                              (let [remaining (instructions candidate)]
                                (when (and remaining (pos? remaining))
                                  candidate)))))
            to (waypoints step)
            delta (mod (- (+ 6 to) from) 6)]
        (recur
         to
         (+ distance (if (zero? delta) 6 delta))
         (update instructions step dec))))))
