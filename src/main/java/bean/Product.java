package bean;

public class Product implements java.io.Serializable {
	//本来ならコンストラクタの定義が必要だが、省略可能
	//コンパイラが自動で引数なしのコンストラクタを生成するため
	
	//フィールドの定義
	private int id;
	private String name;
	private int price;
	//それぞれのフィールドのゲッターとセッターを記述する
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public int getPrice() {
		return price;
	}

	public void setId(int id) {
		this.id=id;
	}
	public void setName(String name) {
		this.name=name;
	}
	public void setPrice(int price) {
		this.price=price;
	}
}
