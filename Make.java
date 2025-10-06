package project1;


public enum Make {
		CHEVY("Silverado", 75.00),
	    CHEVY("Malibu", 45.00),
	    FORD("F-150", 80.00),
	    FORD("Explorer", 65.00),
	    HONDA("Civic", 40.00),
	    HONDA("CR-V", 55.00),
	    TOYOTA("Camry", 42.00),
	    TOYOTA("RAV4", 58.00);
	    
	    private String model;
	    private double dailyRate;
	    
	    Make(String model, double dailyRate) {
	        this.model = model;
	        this.dailyRate = dailyRate;
	    }
	    
	    public String getModel() {
	        return model;
	    }
	    
	    public double getDailyRate() {
	        return dailyRate;
	    }
}
