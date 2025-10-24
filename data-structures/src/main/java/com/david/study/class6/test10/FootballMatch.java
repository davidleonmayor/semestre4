package com.david.study.class6.test10;

public class FootballMatch {
    String localTeam;
    String visitorTeam;
    int localScore;
    int visitorScore;

    public FootballMatch(String localTeam, String visitorTeam, int localScore, int visitorScore) {
        this.localTeam = localTeam;
        this.visitorTeam = visitorTeam;
        this.localScore = localScore;
        this.visitorScore = visitorScore;
    }

    @Override
    public String toString() {
        return localTeam + " (" + localScore + ") - " + visitorTeam + " (" + visitorScore + ")";
    }
}
