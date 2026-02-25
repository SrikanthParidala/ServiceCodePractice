package pojo.servicecode;

import java.util.List;

public class Payload {
    private int total;
    private List<ServiceCodes> serviceCodes;
    private int limit;
    private int offset;
    private int rowsCount;

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public List<ServiceCodes> getServiceCodes() {
        return serviceCodes;
    }

    public void setServiceCodes(List<ServiceCodes> serviceCodes) {
        this.serviceCodes = serviceCodes;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public int getOffset() {
        return offset;
    }

    public void setOffset(int offset) {
        this.offset = offset;
    }

    public int getRowsCount() {
        return rowsCount;
    }

    public void setRowsCount(int rowsCount) {
        this.rowsCount = rowsCount;
    }
}
