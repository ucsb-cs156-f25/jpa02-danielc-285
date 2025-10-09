package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TeamTest {

    Team team;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");    
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

   
    // TODO: Add additional tests as needed to get to 100% jacoco line coverage, and
    // 100% mutation coverage (all mutants timed out or killed)

    @Test
    public void toString_returns_correct_string() {
        assertEquals("Team(name=test-team, members=[])", team.toString());
    }

    @Test
    public void equals_works_correctly() {
        Team team1 = new Team();
        team1.setName("test1");
        team1.addMember("John");
        team1.addMember("Jane");

        Team team2 = new Team();
        team2.setName("test2");
        team2.addMember("Kyle");
        team2.addMember("Kylie");

        Team team3 = new Team();
        team3.setName("test1");
        team3.addMember("Kyle");
        team3.addMember("Kylie");

        Team team4 = new Team();
        team4.setName("test1");
        team4.addMember("Kyle");
        team4.addMember("Kylie");

        Team team5 = team3;

        Object obj = new Object();

        // Case 1
        assertEquals(true, team3.equals(team5));
        // Case 2
        assertEquals(false, team3.equals(obj));
        // Case 3
        assertEquals(true, team3.equals(team4));
        assertEquals(false, team1.equals(team3));
        assertEquals(false, team2.equals(team3));
        assertEquals(false, team1.equals(team2));
    }


    @Test
    public void hashCode_works_correctly() {
        Team team1 = new Team();
        team1.setName("test1");
        team1.addMember("John");
        team1.addMember("Jane");

        Team team2 = new Team();
        team2.setName("test2");
        team2.addMember("Kyle");
        team2.addMember("Kylie");

        Team team3 = new Team();
        team3.setName("test1");
        team3.addMember("Kyle");
        team3.addMember("Kylie");

        Team team4 = new Team();
        team4.setName("test1");
        team4.addMember("Kyle");
        team4.addMember("Kylie");

        Team team5 = team3;

        Object obj = new Object();

        int hash1 = team1.hashCode();
        int hash2 = team2.hashCode();
        int hash3 = team3.hashCode();
        int hash4 = team4.hashCode();
        int hash5 = team5.hashCode();
        int hashObj = obj.hashCode();

        // Case 1
        assertEquals(hash3, hash5);
        // Case 2
        if(!team3.equals(obj)){
            assertEquals(false, hash3 == hashObj);
        }
        else{
            assertEquals(true, hash3 == hashObj);
        }
        // Case 3
        assertEquals(hash3, hash4);
        if(!team1.equals(team3)){
            assertEquals(false, hash1 == hash3);
        }
        else{
            assertEquals(true, hash1 == hash3);
        }
        if(!team2.equals(team3)){
        assertEquals(false, hash2 == hash3);
        }
        else{
            assertEquals(true, hash2 == hash3);
        }
        if(!team1.equals(team2)){
            assertEquals(false, hash1 == hash2);
        }
        else{
            assertEquals(true, hash1 == hash2);
        }

        assertEquals(117177823, hash1);

    }

}
