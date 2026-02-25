package pojo.servicecode;

import java.util.List;

public class ServiceCodesResponse {

    private String requestId;
    private String requestSource;
    private String responseSource ;
    private int status;
    private List<ResponseCodes> responseCodes;
    private Object context;
    private Payload payload;

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getRequestSource() {
        return requestSource;
    }

    public void setRequestSource(String requestSource) {
        this.requestSource = requestSource;
    }

    public String getResponseSource() {
        return responseSource;
    }

    public void setResponseSource(String responseSource) {
        this.responseSource = responseSource;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public List<ResponseCodes> getResponseCodes() {
        return responseCodes;
    }

    public void setResponseCodes(List<ResponseCodes> responseCodes) {
        this.responseCodes = responseCodes;
    }

    public Object getContext() {
        return context;
    }

    public void setContext(Object context) {
        this.context = context;
    }

    public Payload getPayload() {
        return payload;
    }

    public void setPayload(Payload payload) {
        this.payload = payload;
    }
}
