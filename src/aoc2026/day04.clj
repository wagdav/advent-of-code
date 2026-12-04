(ns aoc2026.day04
  (:require [clojure.string :as str]))

(defn parse-input [input]
  (str/split-lines input))

(defn cost [code]
  (let [defined (->> code
                     (map-indexed vector)
                     (remove (fn [[_ v]] (= v \?))))]
    (some
     (fn [size]
       (when (->> (group-by (fn [[i _]] (mod i size)) defined) ; form residue classes
                  vals
                  (map #(map second %)) ; drop index
                  (every? #(apply = %))) ; at most one color in a residue class
         size))
     (range 1 (inc (count code))))))

(defn solve-part1 [input]
  (apply + (map cost input)))

(defn solve-part2 [input]
  (cost (str/join "" input)))
