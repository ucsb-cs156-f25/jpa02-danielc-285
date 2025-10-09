package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;

import org.junit.jupiter.api.Test;

public class DeveloperTest {

    @Test
    public void testPrivateConstructor() throws Exception {
        // this hack is from https://www.timomeinen.de/2013/10/test-for-private-constructor-to-get-full-code-coverage/
        Constructor<Developer> constructor = Developer.class.getDeclaredConstructor();
        assertTrue(Modifier.isPrivate(constructor.getModifiers()),"Constructor is not private");

        constructor.setAccessible(true);
        constructor.newInstance();
    }

    @Test
    public void getName_returns_correct_name() {
        // TODO: Replace Chris G. with your name as shown on
        // <https://bit.ly/cs156-f25-teams>
        assertEquals("Daniel", Developer.getName());
    }

    // TODO: Add additional tests as needed to get to 100% jacoco line coverage, and
    // 100% mutation coverage (all mutants timed out or killed)

    @Test
    public void getGitHubId_returns_correct_github_id() {
        assertEquals("danielc-285", Developer.getGithubId());
    }

    @Test
    public void getTeam_returns_correct_team() {
        Team team = Developer.getTeam();
        assertEquals("f25-14", team.getName());
        assertTrue(team.getMembers().contains("PRATIMA REDDY"), "Team should contain PRATIMA REDDY");
        assertTrue(team.getMembers().contains("DANIEL JUNHYUK"), "Team should contain DANIEL JUNHYUK");
        assertTrue(team.getMembers().contains("LOGAN CHRISTOPHER"), "Team should contain LOGAN CHRISTOPHER");
        assertTrue(team.getMembers().contains("CATHERINE"), "Team should contain CATHERINE");
        assertTrue(team.getMembers().contains("FERNANDO"), "Team should contain FERNANDO");
        assertTrue(team.getMembers().contains("KEYI"), "Team should contain KEYI");
    }

}
