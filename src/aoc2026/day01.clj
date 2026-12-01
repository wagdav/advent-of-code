(ns aoc2026.day01)

(defn parse-input [input]
  (->> (re-seq #"-?\d+" input)
       (mapv parse-long)))

(defn ids [input]
  (->> (frequencies input)
       (sort-by second)
       (map first)))

(defn solve-part1 [input]
  (->> (ids input)
       (reverse)
       (take 3)
       (apply *)))

(defn solve-part2 [input]
  (->> (ids input)
       (take 3)
       (apply *)))
