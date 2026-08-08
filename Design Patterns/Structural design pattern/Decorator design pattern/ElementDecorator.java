abstract class ElementDecorator implements Element {
	private Element element;

	public ElementDecorator(Element element) {
		this.element = element;
	}

	public void render() {
		this.element.render();
	}
	public String selector() {
	    return element.selector();
	}
}
class BoldDecorator extends ElementDecorator {


	public BoldDecorator(Element element) {
		super(element);
	}
	public void render() {
		super.render();
		this.applyBold(super.selector());
	}
	public void applyBold(String selector) {
		System.out.format("%s{\"font-weight\": bold}\n", selector);
	}
}
class PaddingDecorator extends ElementDecorator {

	private String padding;

	public PaddingDecorator(Element element, String padding) {
		super(element);
		this.padding = padding;
	}
	public void render() {
		super.render();
		this.applyPadding(super.selector());
	}
	public void applyPadding(String selector) {
		System.out.format("%s{\"padding\": %s}\n", selector, this.padding);
	}
}
class MarginDecorator extends ElementDecorator {

	private String margin;

	public MarginDecorator(Element element, String margin) {
		super(element);
		this.margin = margin;
	}
	public void render() {
		super.render();
		this.applyMargin(super.selector());
	}
	public void applyMargin(String selector) {
		System.out.format("%s{\"margin\": %s}\n", selector, this.margin);
	}
}