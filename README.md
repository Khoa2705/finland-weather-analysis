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
3. I guess around 25% of the data will be marked (in this month there is one week when the temperature stays below -5°C and then goes back to over 0°C).
4. Recent years will likely experience more abrupt changes in weather and temperatures because of global warming and climate change.

## Results
* Prediction: Based on the 68-95-99.7 rule, it is expected that around 183 days (5%) will be considered anomalies. 
* Result: 118 days (3.23%), including 42 unusually hot days and 76 unusually cold days.
* **Reason**: Because the sample is small (N=10) so even when a year experienced extreme weather, it will cause the standard deviation to diverge significantly, making the threeshold ±2 standard deviations bigger than usual.

## How to Run

### Prerequisites
- **JDK:** 17 or higher
- **Scala:** 3.x
- **Data file:** Ensure `kaisaniemi daily.csv` is placed inside the `data/` directory at the project root (`data/kaisaniemi daily.csv`).

### Running in IntelliJ IDEA
1. Open the project root folder in IntelliJ IDEA and wait for Scala indexing to complete.
2. Open `src/Main.scala`.
3. Click the green **Run** icon next to `@main def analysis()` (make sure the working directory is set to the project root).

### Predictions for comparing two methods (IQR and standard deviation):
1. IQR will most likely be more precise in computing anomalies because it is not affected by extra large values, while standard deviation will experience a significant shift when a big enough outlier appears.
2. I guess IQR will find more than 118 days compared to the standard deviation method since its threshold is not stretched because of an extreme year.
3. However, its disadvantage is that it may ignore the magnitude of large values at both tails.

### Results for comparing two methods:
1. The number of anomalies marked by the IQR method is 138, which is higher than that of the mean and standard deviation method (118). Together, there are 88 days that both methods mark as unusual days, 50 days that IQR catches while the mean and standard deviation method does not, and 30 days that the mean and standard deviation method catches while IQR does not.
2. Why IQR can catch those 50 different days: After printing out some days, I deduced that in that 10-year period, if there are at least 2 years with extreme temperatures, both the mean and standard deviation will be stretched out significantly, making the ±2 standard deviations threshold wider and miss those days, whereas the IQR method is not affected because it skips the 25% at the head and tail of the dataset.
3. Why mean and standard deviation can catch those 30 different days: On some days (such as 14/2), even the normal temperatures range from +4.2°C to -7.8°C, making the IQR wide, so even an extreme temperature may still fall within the normal range (Q1 - 1.5* IQR, Q3 + 1.5* IQR).

### Temperature range for each month:
1. The highest daily temperature range occurs in May and June, around 8.0°C to 8.2°C, mostly because this is summer, so the sun is out for a long time, making the day hotter while cooling down considerably at night, causing the temperature range to be large.
2. The lowest daily temperature range is recorded in November and December, around 3.9°C to 4.1°C, because this is winter; daylight lasts for only around 5 to 6 hours, so the sun does not heat the area enough, making the difference in temperature smaller compared to summer.
