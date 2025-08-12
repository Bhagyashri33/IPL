package entity;

public class Team {
	private int id;
	private String teamName;
	private String captainName;
	private String coachName;
	private float nPR;
	private boolean isQualified;

//setter-getter
	   public int getID() {
		return id;
	}
		public void setId(int id ) {
			this.id=id;
	}
		public String getTeamName() {
			return teamName;
	}
	    public void setTeamName(String teamName) {
	    	this.teamName=teamName;
	    }
	    public String getCaptainName() {
	    	return captainName;
	    }
	    public void setCaptainName(String CaptainName) {
	    	this.captainName=captainName;
	    }
	    public String getCoachName() {
	    	return coachName;
	    }
	     public void setCoachName(String CoachName) {
	    	 this.coachName=coachName;
	     }     	
	     public float getnPR() {
	    	 return nPR;
	     }
	     public void setnPR(float nPR) {
	    	 this.nPR=nPR;
	     }
	     public boolean getisQualified() {
	    	 
	    	 return isQualified; 
	     }
	     public void setisQualified(boolean isQualified) {
	    	 this.isQualified=isQualified;
	     }
	
}
// add similar methods for remaining 9 teams
