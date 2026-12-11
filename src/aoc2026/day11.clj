(ns aoc2026.day11
  (:require [clojure.string :as str]))

(defn parse-input [input]
  (->> (str/split-lines input)
       (map #(re-seq #"-?\d+|[\+-<>]" %))))

(defn step [acc [a b c d]]
  (let [[op arg] (cond (= a "+") [+ (parse-long b)]
                       (= b "-") [- (parse-long a)])
        [kond kond-arg] (cond (and c (= c "<")) [< (parse-long d)]
                              (and c (= c ">")) [> (parse-long d)]
                              :else [])
        res (op arg acc)]
    (if kond
      (if (kond acc kond-arg)
        res
        acc)
      res)))

(defn solve-part1 [input]
  (reduce step 2026 input))

(defn solve-part2 [input])
