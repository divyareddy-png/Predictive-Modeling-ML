# Predictive Modeling Using Machine Learning

## 1. Project Overview
This project focuses on predicting students' mathematics scores using machine learning algorithms. The Students Performance in Exams dataset is used to train and evaluate different predictive models using Java and the Weka library.

## 2. Objectives
- Understand and prepare the student performance dataset.
- Apply machine learning algorithms.
- Predict students' mathematics scores.
- Evaluate model performance.
- Compare different machine learning algorithms.

## 3. Technologies Used
- Java
- Weka Machine Learning Library
- Visual Studio Code
- CSV Dataset

## 4. Dataset Information
**Dataset:** Students Performance in Exams

**Total Records:** 1000

**Total Attributes:** 8

The dataset contains:
- Gender
- Race/Ethnicity
- Parental Level of Education
- Lunch
- Test Preparation Course
- Math Score
- Reading Score
- Writing Score

**Target Attribute:** Math Score

## 5. Machine Learning Algorithms

Three algorithms were implemented:

1. Linear Regression
2. Decision Tree (REPTree)
3. Random Forest

## 6. Model Evaluation

The models were evaluated using 10-fold cross-validation.

| Algorithm | MAE | RMSE | Correlation |
|---|---:|---:|---:|
| Linear Regression | 4.3161 | 5.4160 | 0.9340 |
| Decision Tree | 5.4350 | 6.7857 | 0.8947 |
| Random Forest | 4.9127 | 6.2165 | 0.9135 |

## 7. Project Structure

```text
Predictive-Modeling-ML/
│
├── data/
│   └── StudentsPerformance.csv
│
├── lib/
│   ├── weka.jar
│   ├── arpack.jar
│   ├── mtj.jar
│   └── netlib-core.jar
│
├── output/
│   ├── MLProject.class
│   └── model_results.txt
│
├── src/
│   └── MLProject.java
│
├── visualizations/
│
├── .vscode/
│   └── settings.json
│
└── README.md
```

## 8. How to Run the Project

### Compile the Java program

```powershell
javac -cp ".;lib\*" -d output src\MLProject.java
```

### Execute the program

```powershell
java --add-opens java.base/java.lang=ALL-UNNAMED -cp ".;lib\*;output" MLProject
```

## 9. Conclusion

The project successfully implements Linear Regression, Decision Tree and Random Forest algorithms to predict students' mathematics scores.

Based on the evaluation results, Linear Regression achieved the lowest MAE and RMSE and the highest correlation among the three models.

This project demonstrates the application of machine learning techniques for student performance prediction.