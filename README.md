# Finland Weather Anomalies Analysis

## Data Source
- **Provider:** Finnish Meteorological Institute (FMI) — Helsinki Kaisaniemi station
- **Download date:** 2026-12-02
- **License:** Creative Commons Attribution 4.0 International (CC BY 4.0)

## Research Question
Which days experience anomalous temperatures compared to the same calendar day across other years?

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

### Initial Anomaly Predictions (Written before analyzing the data and writing the program)
1. December will be the month with the most anomalies because it depends heavily on wind and sunlight at that time, and because December is the start of winter so temperatures might vary a lot.
2. Abnormal days will mostly be cold days, since there are periods when the temperature drops for several days and then goes back to normal (from what I have observed).
3. Around 25% of the data will be marked (for example, when there is a week when the temperature stays below -5°C and then goes back over 0°C).
4. Recent years will likely experience more abrupt changes in weather and temperature because of global warming and climate change.

### Predictions for Comparing Two Methods (IQR vs. Standard Deviation) (Written after using Standard Deviation but before the IQR method)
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

### Monthly Daily Temperature Range (`maxTemp - minTemp`)
1. The highest daily temperature range occurs in **May and June** (around **8.0°C to 8.2°C**), while the lowest occurs in **November and December** (around **3.9°C to 4.1°C**).
2. **Hypothesis (I did not directly test in CSV):** Because my dataset does not include cloud cover or solar radiation, this pattern is likely driven by seasonal sunlight and coastal effects. In May and June, higher solar angles and clearer skies warm the surface rapidly during long days, while the Baltic Sea remains cool after winter. In November and December, low solar angles and persistent cloud cover trap heat and keep day-night temperature differences small.

### Yearly Trend (2016–2026)
1. Overall, the percentage of anomalies in each year differs between the IQR and mean/standard deviation methods in normal years, but produces nearly identical percentages in years with extreme weather (such as **2018** at **6.85%** and **2021** at **7.40%**), showing that both methods agree closely during strong weather extremes.
2. My fourth prediction (about an upward trend in abrupt weather in recent years) was proven wrong, since anomaly rates remain relatively low across most years (around 0–3%) and only spike in specific years (**2018**, **2019**, and **2021**).

### Monthly Anomalies Distribution
- **IQR Method (`138` total):** Anomalies are highest in **March, August, and December (`17` days each)**, followed by **November (`16` days)**, while **September** is the most stable month with only **`1` anomalous day** across the 10-year period.
- **Standard Deviation Method (`118` total):** **January** has the highest count (**`16` days**), followed by **March, May, August, November, and December (`12` days each)**, with **September** again recording only **`1` day**.

### Consecutive Anomaly Streaks
- Under the `IQR` method, anomaly streaks extend up to **7 days** from `2018/2/26 – 2018/3/4` and **6 days** from `2021/12/24 – 2021/12/29`, both are unusually cold.
- This confirms that extreme weather tends to cluster across consecutive days rather than occurring in isolation.

### Summary of Predictions vs. Actual Results
| Prediction                              | Actual Result                                                                                                                      | Status    |
|:----------------------------------------|:-----------------------------------------------------------------------------------------------------------------------------------|:----------|
| **1. December has the most anomalies**  | December ranks among the top months for fluctuations, but does not have the highest anomalies compared to January, March or August | **False** |
| **2. Most anomalies are cold days**     | 76 cold days vs. 42 hot days (under `±2σ`)                                                                                         | **True**  |
| **3. ~25% of days will be marked**      | 3.23% (`±2σ`) and 3.78% (`IQR`)                                                                                                    | **False** |
| **4. Recent years have more anomalies** | Spikes in 2018 (6.85%) and 2021 (7.40%), not a trend and not affected by climate change as expected                                | **False** |
| **5. IQR detects more days than `±2σ`** | 138 days (IQR) vs. 118 days (`±2σ`)                                                                                                | **True**  |

## Limitations
1. The data is only taken from a single station in **Kaisaniemi**, which is close to the Baltic Sea (the sea helps moderate coastal temperatures).
2. The sample size per calendar day is small (`N = 10`), so it may overlook some hidden patterns (-16.4°C in 2024/1/3 was marked as normal in both methods).
3. The thresholds `±2σ` and `[Q1 - 1.5 * IQR, Q3 + 1.5 * IQR]` are conventional statistical rules rather than physical climate thresholds.
4. A 10-year period is not long enough to conclude long-term climate change trends for Helsinki.
5. Because each sample has N = 10, its standardized score (z-score) is mathematically bounded by $z_{\max} = (N - 1) / \sqrt{N} = 9 / \sqrt{10} \approx 2.85$. This means that the "68-95-99.7" rule can't be applied, making the initial prediction (5%) impossible.
6. The dataset starts in December 2016 (30 days) and ends on December 1, 2026 (335 days), so annual anomaly percentage for those 2 years are not fully comparable.