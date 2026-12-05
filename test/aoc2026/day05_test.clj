(ns aoc2026.day05-test
  (:require [clojure.test :refer [deftest is testing]]
            [aoc2026.day05 :refer [parse-input solve-part1 solve-part2]]
            [clojure.java.io :as io]))

(def example-input "[9] [*9] [/2] [1->9] [oct] [bksp]")

(deftest works
  (testing "with example input"
    (is (= 4268 (solve-part1 (parse-input example-input))))
    (is (= 35332647 (solve-part2 (parse-input example-input)))))

  (testing "with real input"
    (let [input (parse-input (slurp (io/resource "day05.txt")))]
      (is (= 22743 (solve-part1 input)))
      (is (= 42939414 (solve-part2 input))))))
