interface Element {
    public void render();
    public String selector();
}

class UnaryElement implements Element {
    
    private String tagName;
    private String className;
    private String id;
    private String value;
    
    public UnaryElement(String tagName, String className, String id, String value) {
        this.tagName = tagName;
        this.className = className;
        this.id = id;
        this.value = value;
    }
    public void render() {
        System.out.format("\n<%s class=\"%s\" id=\"%s\">%s</%s>\n", this.tagName, this.className, this.id, this.value, this.tagName);
    }
    public String selector() {
        return "" + this.tagName + "." + this.className + "#" + this.id + "";
    }
}