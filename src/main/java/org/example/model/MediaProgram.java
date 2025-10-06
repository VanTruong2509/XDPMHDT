package org.example.model;

public class MediaProgram {
    private String name;
    private String targetGroup;
    private String goal;

    public MediaProgram(String name, String targetGroup, String goal) {
        this.name = name;
        this.targetGroup = targetGroup;
        this.goal = goal;
    }

    public String getName() {
        return name;
    }

    public String getTargetGroup() {
        return targetGroup;
    }

    public String getGoal() {
        return goal;
    }

    @Override
    public String toString() {
        return "MediaProgram{" +
                "name='" + name + '\'' +
                ", targetGroup='" + targetGroup + '\'' +
                ", goal='" + goal + '\'' +
                '}';
    }
}
