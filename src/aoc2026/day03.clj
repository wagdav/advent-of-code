(ns aoc2026.day03
  (:require [clojure.string :as str]))

(defn parse-input [input]
  (set
   (for [[i row] (map-indexed vector (str/split-lines input))
         [j val] (map-indexed vector row)
         :when (= val \#)]
     [i j])))

(defn tree? [m coord]
  (contains? m coord))

(defn solve-part1 [m]
  (apply +
         (for [a m
               b m
               :let [[dr dc] (mapv - b a)]
               :when (and (zero? dc)
                          (pos? dr)
                          (tree? m (mapv + a [0 dr]))
                          (tree? m (mapv + b [0 dr])))]
           1)))

(defn solve-part2 [m]
  (quot
   (count
    (for [a m
          b m
          :when (not= a b)
          :let [[ar ac] a
                [br bc] b
                dr (- br ar)
                dc (- bc ac)]
          :when (and (tree? m [(- ar dc) (+ ac dr)])
                     (tree? m [(- br dc) (+ bc dr)]))]
      1))
   4))
