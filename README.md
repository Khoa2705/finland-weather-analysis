# Finland Weather Anomalies Analysis

## Research question
How does the weather change suddenly during the year?

## Definition of "Anomaly"
A day when its daily average temperature deviates significantly from the norm, in this case by more than twice the standard deviation for the same day across all recorded years.

## Excluding 29/2 (Leap Day)
Because 29/2 only appears twice over the 10-year period, I cross it out as the sample size is too small to reliably compute the standard deviation.

## Predictions (made before reading the data):
1. December will be the month with the most anomalies because it depends on the wind and sunlight that time. Also, because December is the start of winter so temperature might vary a lot.
2. Abnormal days will be cold days since there will be a time when the temperature drops for several days and then goes back to normal (from what I have observed).
3. I guess around 25% of the data will be marked (in this month there is one week when the temperature stays below -5 degrees Celsius and then goes back to over 0 degrees Celsius).
4. Recent years will likely experience more abrupt changes in weather and temperatures because of global warming and climate change.

## Results
* Prediction: Based on the 68-95-99.7 rule, it is expected that around 183 days (5%) will be considered anomalies. 
* Result: 118 days (3.23%), including 42 unusually hot days and 76 unusually cold days.
* **Reason**: Because the sample is small (N=10) so even when a year experienced extreme weather, it will cause the standard deviation to diverge significantly, making the threeshold ±2 standard deviations bigger than usual.