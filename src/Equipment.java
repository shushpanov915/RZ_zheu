public class Equipment {

    private String name;
    private String type;
    private int wear;
    private boolean needTool;

    public Equipment(String name, String type, int wear, boolean needTool) {
        this.name = name;
        this.type = type;
        this.wear = wear;
        this.needTool = needTool;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getWear() {
        return wear;
    }

    public boolean isNeedTool() {
        return needTool;
    }

    public void increaseWear() {
        wear += 10;
        if (wear > 100) {
            wear = 100;
        }
    }

    public void repair() {
        wear = 0;
    }
}