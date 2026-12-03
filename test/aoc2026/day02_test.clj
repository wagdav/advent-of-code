(ns aoc2026.day02-test
  (:require [clojure.test :refer [deftest is testing]]
            [aoc2026.day02 :refer [parse-input solve-part1 solve-part2]]
            [clojure.java.io :as io]))

(def example-input "obbvb")

(deftest works
  (testing "with example input"
    (is (= 16 (solve-part1 (parse-input example-input))))
    (is (nil? (solve-part2 (parse-input example-input)))))

  (testing "with real input"
    (let [input (parse-input (slurp (io/resource "day02.txt")))]
      (is (= 3228 (solve-part1 input)))
      (is (= 5443 (solve-part2 input))))))
