(ns aoc2026.day03-test
  (:require [clojure.test :refer [deftest is testing]]
            [aoc2026.day03 :refer [parse-input solve-part1 solve-part2]]
            [clojure.java.io :as io]))

(def example-input "#..#
.##.
.##.
#..#")

(deftest works
  (testing "with example input"
    (is (= 2 (solve-part1 (parse-input example-input))))
    (is (= 196 (solve-part2 (set (for [i (range 7), j (range 7)] [i j]))))))

  (testing "with real input"
    (let [input (parse-input (slurp (io/resource "day03.txt")))]
      (is (= 418 (solve-part1 input)))
      (is (= 2544 (solve-part2 input))))))
