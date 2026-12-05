package moduleone;

class ChangeableClass {

    private String name;

    public ChangeableClass(String name) {
        this.name = name;
    }

    public ChangeableClass(ChangeableClass pClass) {
        this.name = pClass.name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
