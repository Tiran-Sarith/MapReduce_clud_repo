import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class RatingsDriver {

    public static void main(String[] args) throws Exception {

        // Hardcoded paths - no arguments needed
        String inputPath = "hdfs://namenode:8020/input/reviews.csv";
        String outputPath = "hdfs://namenode:8020/output";

        Configuration conf = new Configuration();
        conf.set("fs.defaultFS", "hdfs://namenode:8020");

        Job job = Job.getInstance(conf, "Sales Revenue Aggregation Per Region");

        job.setJarByClass(RatingsDriver.class);
        job.setMapperClass(RatingsMapper.class);
        job.setReducerClass(RatingsReducer.class);

        job.setMapOutputKeyClass(Text.class);
        job.setMapOutputValueClass(DoubleWritable.class);
        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(Text.class);

        FileInputFormat.addInputPath(job, new Path(inputPath));
        FileOutputFormat.setOutputPath(job, new Path(outputPath));

        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}