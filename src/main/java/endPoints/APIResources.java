package endPoints;

public enum APIResources {
    GET_SERVICE_CODES("/api/sys/v0.4/service-codes"),
    ADD_SERVICE_CODES("/api/sys/v0.2/service-codes");

    private String resource;

    APIResources(String resource) {
        this.resource = resource;
    }

    public String getResource() {
        return resource;
    }
}
