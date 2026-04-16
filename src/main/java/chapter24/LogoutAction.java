package chapter24;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class LogoutAction extends Action {
	public String execute(
		HttpServletRequest request, HttpServletResponse response
	) throws Exception {

		HttpSession session=request.getSession();
		//セッション属性に顧客Beaがあるか調べる（ユーザーがログイン中か）
		if (session.getAttribute("customer")!=null) {
			//セッション属性から顧客beanを削除
			session.removeAttribute("customer");
			return "logout-out.jsp";
		}
		
		return "logout-error.jsp";
	}
}
