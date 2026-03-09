import java.io.IOException;
import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class RatingsMapper extends Mapper<Object, Text, Text, DoubleWritable> {

    private Text productId = new Text();
    private DoubleWritable rating = new DoubleWritable();
    private boolean isHeader = true;

    @Override
    public void map(Object key, Text value, Context context)
            throws IOException, InterruptedException {

        String line = value.toString();
        if (isHeader) { isHeader = false; return; }

        String[] fields = line.split(",", -1);
        if (fields.length >= 7) {
            try {
                String product = fields[0].trim().replaceAll("\"", "");    // Region
                double score = Double.parseDouble(fields[11].trim().replaceAll("\"", "")); // Total Revenue
                if (!product.isEmpty() && score > 0) {
                    productId.set(product);
                    rating.set(score);
                    context.write(productId, rating);
                }
            } catch (NumberFormatException e) { /* skip bad rows */ }
        }
    }
}