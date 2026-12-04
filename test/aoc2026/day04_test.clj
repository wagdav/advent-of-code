(ns aoc2026.day04-test
  (:require [clojure.test :refer [deftest is testing]]
            [aoc2026.day04 :refer [parse-input solve-part1 solve-part2]]
            [clojure.java.io :as io]))

(def example-input "rgbrgbrgbr
?rv
o??v???y
??bg?v??
??b?????
???")

(def example-input2 "rro??
?g
?g???
??r?????
??g?
??
yy?v?o
???v
b?g??
?y??v?or
????r?o
??
?????
?r??v?r")

(deftest works
  (testing "with example input"
    (is (= 16 (solve-part1 (parse-input example-input))))
    (is (= 16 (solve-part2 (parse-input example-input2)))))

  (testing "with real input"
    (let [input (parse-input (slurp (io/resource "day04.txt")))]
      (is (= 7995 (solve-part1 input)))
      (is (= 1813 (solve-part2 input))))))
