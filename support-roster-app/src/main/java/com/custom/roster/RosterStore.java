package com.custom.roster;

import java.util.ArrayList;
import java.util.List;

public class RosterStore {

    private static final List<Agent> agents = new ArrayList<>();

    public static void addAgent(Agent agent) {
        agents.add(agent);
    }

    public static List<Agent> getAgents() {
        return agents;
    }
}
