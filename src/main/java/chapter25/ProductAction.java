package chapter25;

import java.util.List;

import bean.Product;
import dao.ProductDAO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class ProductAction extends Action {
	public String execute(
		HttpServletRequest request, HttpServletResponse response
	) throws Exception {

		HttpSession session=request.getSession();

		String price1=request.getParameter("price1");
		String price2=request.getParameter("price2");
		ProductDAO dao=new ProductDAO();
		if(price1!=null & price2!=null) {
			int price1r=Integer.parseInt(request.getParameter("price1"));
			int price2r=Integer.parseInt(request.getParameter("price2"));
			List<Product> list=dao.searchprice(price1r,price2r);
			session.setAttribute("list", list);
			//product.jspにフォワード(先生はこう書いたが実際はもっと細かい動きがほかにある）
			return "product.jsp";
		}
		String keyword=request.getParameter("keyword");
		if (keyword==null) keyword="";

		List<Product> list=dao.search(keyword);

		session.setAttribute("list", list);
		//product.jspにフォワード(先生はこう書いたが実際はもっと細かい動きがほかにある）
		return "product.jsp";
	}
}

//- execute() が "product.jsp" を返す
//- フレームワーク側（Action を呼び出したコントローラ）がその文字列を受け取る
//- その JSP に フォワード（forward） する
//- product.jsp が表示される
//- そのとき session.setAttribute("list", list); で入れた商品リストが JSP で利用できる
