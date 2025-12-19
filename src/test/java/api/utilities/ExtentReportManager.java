package api.utilities;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    public static ExtentReports extent;

    public static void initReport() {

        if (extent == null) {

            String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss")
                    .format(new Date());

            String reportPath = System.getProperty("user.dir")
                    + "/reports/Test Report_" + timestamp + ".html";

            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setReportName("RestAssured API Automation");
            spark.config().setDocumentTitle("API Test Report");

            extent = new ExtentReports();
            extent.attachReporter(spark);
        }
    }
}
