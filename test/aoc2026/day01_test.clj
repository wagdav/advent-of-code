(ns aoc2026.day01-test
  (:require [clojure.test :refer [deftest is testing]]
            [aoc2026.day01 :refer [parse-input solve-part1 solve-part2]]
            [clojure.java.io :as io]))

(def example-input "57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76")

(deftest works
  (testing "with example input"
    (is (= 186276 (solve-part1 (parse-input example-input))))
    (is (= 193050 (solve-part2 (parse-input example-input)))))

  (testing "with real input"
    (let [input (parse-input (slurp (io/resource "day01.txt")))]
      (is (= 20065374 (solve-part1 input)))
      (is (= 226130328 (solve-part2 input))))))
