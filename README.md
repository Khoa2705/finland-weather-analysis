# Finland Weather Anomalies Analysis

## Research Question
How does the weather change suddenly during the year?

## Methodology

### Definition of "Anomaly"
A day when its daily average temperature deviates significantly from the norm—in this case, by more than twice the standard deviation (`±2σ`) or outside `[Q1 - 1.5 * IQR, Q3 + 1.5 * IQR]` for the same calendar day across all recorded years.

### Excluding 29/2 (Leap Day)
Because 29/2 only appears twice over the 10-year period, I excluded it as the sample size is too small to reliably compute the standard deviation.

## How to Run

### Prerequisites
- **JDK:** 17 or higher
- **Scala:** 3.x
- **Data file:** Ensure `kaisaniemi daily.csv` is placed inside the `data/` directory at the project root (`data/kaisaniemi daily.csv`).

### Running in IntelliJ IDEA
1. Open the project root folder in IntelliJ IDEA and wait for Scala indexing to complete.
2. If prompted with **"No Scala SDK in module"**, click **Setup Scala SDK** and select **Scala 3.x** (also ensure **JDK 17+** is selected under **File > Project Structure > Project**).
3. Right-click the `src` folder and select **Mark Directory as > Sources Root** (the folder icon will turn blue).
4. Open `src/Main.scala` and click the green **Run** icon next to `@main def analysis()` (make sure the working directory is set to the project root).
## Predictions (Made Before Reading the Data)

### Initial Anomaly Predictions
1. December will be the month with the most anomalies because it depends heavily on wind and sunlight at that time, and because December is the start of winter so temperatures might vary a lot.
2. Abnormal days will mostly be cold days, since there are periods when the temperature drops for several days and then goes back to normal (from what I have observed).
3. Around 25% of the data will be marked (for example, when there is a week when the temperature stays below -5°C and then goes back over 0°C).
4. Recent years will likely experience more abrupt changes in weather and temperature because of global warming and climate change.

### Predictions for Comparing Two Methods (IQR vs. Standard Deviation)
1. IQR will most likely be more precise in detecting anomalies because it is not affected by extreme values, while standard deviation will experience a significant shift when a large enough outlier appears.
2. IQR will likely detect more than 118 abnormal days compared to the standard deviation method, since its threshold is not stretched by a single extreme year.
3. However, its disadvantage is that it ignores the actual magnitude of large values at both tails.

## Results

### Standard Deviation Method (`±2σ`)
- **Prediction:** Based on the 68-95-99.7 rule, it is expected that around 183 days (5%) will be considered anomalies.
- **Result:** 118 days (3.23%), including 42 unusually hot days and 76 unusually cold days.
- **Reason:** Because the sample size per calendar day is small (`N = 10`), even when a single year experiences extreme weather, it causes the standard deviation to diverge significantly, making the `±2` standard deviations threshold wider than usual.

### Comparing Two Methods (`±2σ` vs. `1.5 × IQR`)
1. The number of anomalies marked by the IQR method is **138**, which is higher than that of the mean and standard deviation method (**118**). Together, there are **88 days** that both methods mark as unusual, **50 days** that IQR catches while the mean and standard deviation method does not, and **30 days** that the mean and standard deviation method catches while IQR does not.
2. **Why IQR catches those 50 different days:** After printing out some sample days, I deduced that in a 10-year period, if there are at least 2 years with extreme temperatures, both the mean and standard deviation stretch out significantly—making the `±2` standard deviations threshold wider and missing those days—whereas the IQR method is unaffected because it skips the 25% at the head and tail of the dataset.
3. **Why mean and standard deviation catch those 30 different days:** On some days (such as 14/2), even normal temperatures span a wide range from `+4.2°C` to `-7.8°C`, making the IQR wide so that an extreme temperature may still fall within the normal range (`[Q1 - 1.5 * IQR, Q3 + 1.5 * IQR]`).

### Monthly Diurnal Temperature Range (`maxTemp - minTemp`)
1. The highest daily temperature range occurs in **May and June**, around **8.0°C to 8.2°C**, mostly because this is summer when the sun is out for a long time—making the day warmer while cooling down considerably at night, causing the temperature range to be large.
2. The lowest daily temperature range is recorded in **November and December**, around **3.9°C to 4.1°C**, because in winter daylight lasts for only around 5 to 6 hours, so the sun does not heat the area enough, making the daily difference smaller compared to summer.

### Yearly Trend (2016–2026)
1. Overall, the percentage of anomalies in each year differs between the IQR and mean/standard deviation methods in normal years, but produces nearly identical percentages in years with extreme weather (such as **2018** at **6.85%** and **2021** at **7.40%**), showing that both methods agree closely during strong weather extremes.
2. My fourth prediction (about an upward trend in abrupt weather in recent years) was proven wrong, since anomaly rates remain relatively low across most years (around 0–3%) and only spike in specific years (**2018**, **2019**, and **2021**).

## Limitations
1. The data is only taken from a single station in **Kaisaniemi**, which is close to the Baltic Sea (the sea helps moderate coastal temperatures).
2. The sample size per calendar day is small (`N = 10`), so it may overlook some hidden patterns.
3. The thresholds `±2σ` and `[Q1 - 1.5 * IQR, Q3 + 1.5 * IQR]` are conventional statistical rules of thumb rather than physical climate thresholds.
4. A 10-year period is not long enough to conclude long-term climate change trends for Helsinki.