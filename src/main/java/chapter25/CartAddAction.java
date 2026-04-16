package chapter25;

import java.util.ArrayList;
import java.util.List;

import bean.Item;
import bean.Product;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class CartAddAction extends Action {

	@SuppressWarnings("unchecked")
	public String execute(
		HttpServletRequest request, HttpServletResponse response
	) throws Exception {

		HttpSession session=request.getSession();
		String[] muchs=request.getParameterValues("much[]");
		String[] ids=request.getParameterValues("ids[]");
//		System.out.println(Arrays.toString(muchs));
//		System.out.println(Arrays.toString(ids)); チェック用
		List<Item> cart=(List<Item>)session.getAttribute("cart");
		if (cart==null) {
			cart=new ArrayList<Item>();
			session.setAttribute("cart", cart);
		}
		

		for (int idx = 0; idx < ids.length; idx++) {
		    int id = Integer.parseInt(ids[idx]);
		    int much = Integer.parseInt(muchs[id-1]);

		    boolean exists = false;

		    // 既存商品の更新
		    for (Item i : cart) {
		        if (i.getProduct().getId() == id) {
		            i.setCount(i.getCount() + much);
		            exists = true;
		            break;
		        }
		    }

		    // 新規追加
			// カート内に存在しない商品を追加する場合
			List<Product> list = (List<Product>) session.getAttribute("list");
		    if (!exists) {
		        for (Product p : list) {
		            if (p.getId() == id) {
		                Item i = new Item();
		                i.setProduct(p);
		                i.setCount(much);
		                cart.add(i);
		                break;
		            }
		        }
		    }
		}
		return "cart.jsp";
	}
}
