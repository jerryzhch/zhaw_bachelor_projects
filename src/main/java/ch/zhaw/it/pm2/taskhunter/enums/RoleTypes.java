package ch.zhaw.it.pm2.taskhunter.enums;

public enum RoleTypes {
    MEMBER("MEMBER"), ADMIN("ADMIN"), PROJECT_MANAGER("PROJECT_MANAGER");

    private String text;

    RoleTypes(String text) {
        this.text = text;
    }

    public String getText() {
        return this.text;
    }

}
