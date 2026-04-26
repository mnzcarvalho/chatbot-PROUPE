package chatbot.model;

public class SearchRequest {
    private String q;
    private String num;

    public SearchRequest(String query) {
        this.q = query;
        this.num = "5";
    }

    public String getQ() {
        return q;
    }

    public void setQ(String q) {
        this.q = q;
    }

    public String getNum() {
        return num;
    }

    public void setNum(String num) {
        this.num = num;
    }
}