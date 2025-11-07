package com.action;

import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ActionContext;
import java.util.Map;

public class VerifyCodeAction extends ActionSupport {
    private String inputCode;

    public String execute() {
        Map<String, Object> sessionMap = ActionContext.getContext().getSession();
        String correctCode = (String) sessionMap.get("code");

        if (inputCode != null && inputCode.equals(correctCode)) {
            return "success";
        } else {
            addActionError("Incorrect code. Please try again.");
            return "verify";
        }
    }

    // Getter and Setter
    public void setInputCode(String inputCode) { this.inputCode = inputCode; }
    public String getInputCode() { return inputCode; }
}
