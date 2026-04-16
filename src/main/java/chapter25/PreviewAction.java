package chapter25;

import java.util.List;

import bean.Item;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class PreviewAction extends Action {
	@SuppressWarnings("unchecked")
	public String execute(
		HttpServletRequest request, HttpServletResponse response
	) throws Exception {

		HttpSession session=request.getSession();
		//セッション属性の中にキーワードcustomerに関するデータがあるか
		if (session.getAttribute("customer")==null) {
			//ない場合にログインページへ
			return "preview-error-login.jsp";
		}

		List<Item> cart=(List<Item>)session.getAttribute("cart");
		//カートの中身が空の場合
		if (cart==null || cart.size()==0) {
			return "preview-error-cart.jsp";
		}

		return "purchase-in.jsp";
	}
}
