package service;

import entity.Team;
import repository.TeamRepository;

public class TeamService {
 
	  public void printTeamDetails() {
		  
		   Team team = TeamRepository.getMITeamDetails();
		   System.out.println(team.getID());
		   System.out.println(team.getTeamName());
		   System.out.println(team.getCoachName());
		   System.out.println(team.getCoachName());
		   System.out.println(team.getnPR());
		   System.out.println(team.getisQualified());
	  }
}
