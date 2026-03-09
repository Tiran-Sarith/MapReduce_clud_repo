# Sales Revenue Aggregation Per Region - MapReduce

## Prerequisites
- Java JDK 11+
- Maven
- Docker Desktop

## Dataset
Download `100000 Sales Records` from https://www.kaggle.com/datasets/okhiriadaveoseghale/100000-sales-records, rename the CSV file to `reviews.csv` and place it in the `input/` folder.

## Steps to Run

### 1. Build the JAR
```bash
mvn clean package
```

### 2. Start Hadoop
```bash
docker-compose up -d
```

### 3. Copy Files to Container
```bash
docker cp input/reviews.csv maven_project-namenode-1:/reviews.csv
docker cp target/amazon-ratings-mapreduce-1.0-SNAPSHOT-jar-with-dependencies.jar maven_project-namenode-1:/ratings.jar
```

### 4. Enter the Container
```bash
docker exec -it maven_project-namenode-1 bash
```

### 5. Upload Dataset to HDFS and Run the Job
```bash
hdfs dfs -mkdir -p /input
hdfs dfs -put /reviews.csv /input/
hadoop jar /ratings.jar RatingsDriver
```

### 6. View Results
```bash
hdfs dfs -cat /output/part-r-00000
hdfs dfs -cat /output/part-r-00000 > /tmp/results.txt
exit
```

### 7. Copy Results to Local Machine
```bash
docker cp maven_project-namenode-1:/tmp/results.txt ./results.txt
```

### 8. Stop Hadoop
```bash
docker-compose down
```

## Notes
- If output folder already exists: `hdfs dfs -rm -r /output`
- If input folder already exists: `hdfs dfs -rm -r /input`
- Hadoop Dashboard: http://localhost:9870
- YARN Resource Manager: http://localhost:8088
