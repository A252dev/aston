package moduleone;

final class Main {

    private final ChangeableClass changeableClass;

    public Main(ChangeableClass changeableClass) {
        this.changeableClass = new ChangeableClass(changeableClass);
    }

    public ChangeableClass getChangeableClass() {
        return new ChangeableClass(this.changeableClass);
    }

}
