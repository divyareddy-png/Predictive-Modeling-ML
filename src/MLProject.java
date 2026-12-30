import weka.classifiers.functions.LinearRegression;
import weka.core.Instances;
import weka.core.converters.CSVLoader;
import weka.classifiers.Evaluation;
import weka.classifiers.trees.REPTree;
import weka.classifiers.trees.RandomForest;

import java.io.File;
import java.util.Random;

public class MLProject {

    public static void main(String[] args) {

        try {
            // Load dataset
            CSVLoader loader = new CSVLoader();
            loader.setSource(new File("data/StudentsPerformance.csv"));

            Instances dataset = loader.getDataSet();

            dataset.setClassIndex(
                dataset.attribute("math score").index()
            );

            System.out.println("Total Records: " + dataset.numInstances());
            System.out.println("Target Attribute: " +
                    dataset.classAttribute().name());

            // 1. LINEAR REGRESSION
            LinearRegression linear = new LinearRegression();

            Evaluation linearEvaluation = new Evaluation(dataset);

            linearEvaluation.crossValidateModel(
                linear, dataset, 10, new Random(1)
            );

            System.out.println("\nLINEAR REGRESSION RESULTS");
            System.out.println("-------------------------");
            System.out.println("MAE: " +
                    linearEvaluation.meanAbsoluteError());
            System.out.println("RMSE: " +
                    linearEvaluation.rootMeanSquaredError());
            System.out.println("Correlation: " +
                    linearEvaluation.correlationCoefficient());

            // 2. DECISION TREE
            REPTree decisionTree = new REPTree();

            Evaluation treeEvaluation = new Evaluation(dataset);

            treeEvaluation.crossValidateModel(
                decisionTree, dataset, 10, new Random(1)
            );

            System.out.println("\nDECISION TREE RESULTS");
            System.out.println("---------------------");
            System.out.println("MAE: " +
                    treeEvaluation.meanAbsoluteError());
            System.out.println("RMSE: " +
                    treeEvaluation.rootMeanSquaredError());
            System.out.println("Correlation: " +
                    treeEvaluation.correlationCoefficient());

            // 3. RANDOM FOREST
            RandomForest randomForest = new RandomForest();
            randomForest.setNumIterations(100);

            Evaluation forestEvaluation = new Evaluation(dataset);

            forestEvaluation.crossValidateModel(
                randomForest, dataset, 10, new Random(1)
            );

            System.out.println("\nRANDOM FOREST RESULTS");
            System.out.println("---------------------");
            System.out.println("MAE: " +
                    forestEvaluation.meanAbsoluteError());
            System.out.println("RMSE: " +
                    forestEvaluation.rootMeanSquaredError());
            System.out.println("Correlation: " +
                    forestEvaluation.correlationCoefficient());

            System.out.println("\nAll three models completed successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
