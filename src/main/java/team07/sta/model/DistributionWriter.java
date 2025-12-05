package team07.sta.model;

//Contributing Authors: Adeeba(ADA) 3783784

public interface DistributionWriter {
	   //Writes all distributions (both Raw and Area) in the same sheet using a DistributionService.
	    void generateAll(DistributionService service, String filePath);
	
}