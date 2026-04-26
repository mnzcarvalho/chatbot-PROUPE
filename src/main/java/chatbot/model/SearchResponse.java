package chatbot.model;

import java.util.List;

public class SearchResponse {
    private List<SearchResult> organic;

    public List<SearchResult> getOrganic() {
        return organic;
    }

    public void setOrganic(List<SearchResult> organic) {
        this.organic = organic;
    }

    public String getFormattedResults() {
        if (organic == null || organic.isEmpty()) {
            return "Nenhum resultado encontrado.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Resultados da busca:\n\n");

        for (int i = 0; i < Math.min(organic.size(), 5); i++) {
            SearchResult result = organic.get(i);
            sb.append(i + 1).append(". ").append(result.getTitle()).append("\n");
            sb.append("   ").append(result.getLink()).append("\n");
            sb.append("   ").append(result.getSnippet()).append("\n\n");
        }

        return sb.toString();
    }

    public static class SearchResult {
        private String title;
        private String link;
        private String snippet;

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getLink() {
            return link;
        }

        public void setLink(String link) {
            this.link = link;
        }

        public String getSnippet() {
            return snippet;
        }

        public void setSnippet(String snippet) {
            this.snippet = snippet;
        }
    }
}