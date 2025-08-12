package repository;

 import entity.Team;
public class TeamRepository {
	//Should return MI team details
	
	public static Team getMITeamDetails() {
	Team team = new Team();
	team.setId(45);
	team.setTeamName("MI");
	team.setCaptainName("Hardik Pandya");
	team.setCoachName("Mahela Jayawardene");
	team.setisQualified(false);
	team.setnPR(104);
	return team;
	
	
	}

}
