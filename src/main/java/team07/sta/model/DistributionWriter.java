package team07.sta.model;

//Contributing Authors: Adeeba(ADA) 3783784
import java.util.ArrayList;

public interface DistributionWriter {
	    //Writes a list of RawDistribution objects to an Excel file.
	    void writeRawDistributions(ArrayList<RawDistribution> rawList, String filePath);

	    //Writes a list of AreaDistribution objects to an Excel file.
	    void writeAreaDistributions(ArrayList<AreaDistribution> areaList, String filePath);

	   //Writes all distributions (both Raw and Area) in the same sheet using a DistributionService.
	    void writeAllDistributions(DistributionService service, String filePath);
	
}