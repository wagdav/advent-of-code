(ns aoc2026.day11-test
  (:require [clojure.test :refer [deftest is testing]]
            [aoc2026.day11 :refer [parse-input solve-part1 solve-part2]]
            [clojure.java.io :as io]))

(def example-input "acc = acc + 48 if acc < 460
acc = 1538 - acc
acc = 2109 - acc if acc > 1055
acc = acc + 513
acc = acc + -8 if acc > 1554
acc = 3937 - acc
acc = 4773 - acc if acc > 2385
acc = acc + 1 if acc > 2380
acc = 4765 - acc if acc < 2382
acc = acc + -1 if acc < 2384
acc = 4769 - acc if acc < 2385
acc = acc + -359")

(deftest works
  (testing "with example input"
    (is (= 3545 (solve-part1 (parse-input example-input))))
    (is (nil? (solve-part2 (parse-input example-input)))))

  (testing "with real input"
    (let [input (parse-input (slurp (io/resource "day11.txt")))]
      (is (= 5227723 (solve-part1 input)))
      (is (nil? (solve-part2 input))))))
