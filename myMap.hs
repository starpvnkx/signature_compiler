module Main where

myMap :: (Int -> Int) -> [Int] -> [Int]
myMap _ []      = []
myMap f (x:xs) = f x : myMap f xs

myMapDouble :: (Double -> Double) -> [Double] -> [Double]
myMapDouble _ []     = []
myMapDouble f (x:xs) = f x : myMapDouble f xs

main :: IO ()
main = do
  let ints = [1, 2, 3, 4] :: [Int]
      dbls = [1.0, 2.0, 3.0, 4.0] :: [Double]

  print (myMap (* 2) ints)           -- [2,4,6,8]
  print (myMap (`mod` 2) ints)       -- [1,0,1,0]
  print (myMap (`div` 2) ints)       -- [0,1,1,2]

  print (myMapDouble (* 2) dbls)     -- [2.0,4.0,6.0,8.0]
  print (myMapDouble (/ 2) dbls)     -- [0.5,1.0,1.5,2.0]