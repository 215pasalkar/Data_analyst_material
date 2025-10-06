package com.examplw.spark;


import org.apache.spark.sql.SparkSession;
import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;

public class FirstSparkCode {
    public static void main(String[] args) {
        SparkSession spark = SparkSession.builder()
                .appName("Simple Java Spark App")
                .master("local[*]")  // Run locally using all cores
                .getOrCreate();

        // Example action
        Dataset<Row> data = spark.range(1, 6).toDF("number");
        data.show();

        spark.stop();
    }
}
