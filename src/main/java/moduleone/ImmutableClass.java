package moduleone;

final class ImmutableClass {

    private final ChangeableClass changeableClass;

    public ImmutableClass(ChangeableClass changeableClass) {
        this.changeableClass = new ChangeableClass(changeableClass);
    }

    public ChangeableClass getChangeableClass() {
        return new ChangeableClass(this.changeableClass);
    }

}
