package pojo.servicecode;

public class ServiceCodes {
    private String tenantId;
    private String stateCode;
    private String svcCodeMod;
    private String svcDesc;
    private String billingRole;
    private String claimType;
    private String hasFixedRate;
    private int  expiryDate;
    private String serviceTypeCode;
    private String serviceTypeCodeDesc;
    private String allocRatio;
    private String forPrivatePay;
    private ServiceCodeParams serviceCodeParams;
    private String inUse;
    private String serviceLine;

    public String getTenantId() {
        return tenantId;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public String getStateCode() {
        return stateCode;
    }

    public void setStateCode(String stateCode) {
        this.stateCode = stateCode;
    }

    public String getSvcCodeMod() {
        return svcCodeMod;
    }

    public void setSvcCodeMod(String svcCodeMod) {
        this.svcCodeMod = svcCodeMod;
    }

    public String getSvcDesc() {
        return svcDesc;
    }

    public void setSvcDesc(String svcDesc) {
        this.svcDesc = svcDesc;
    }

    public String getBillingRole() {
        return billingRole;
    }

    public void setBillingRole(String billingRole) {
        this.billingRole = billingRole;
    }

    public String getClaimType() {
        return claimType;
    }

    public void setClaimType(String claimType) {
        this.claimType = claimType;
    }

    public String getHasFixedRate() {
        return hasFixedRate;
    }

    public void setHasFixedRate(String hasFixedRate) {
        this.hasFixedRate = hasFixedRate;
    }

    public int getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(int expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getServiceTypeCode() {
        return serviceTypeCode;
    }

    public void setServiceTypeCode(String serviceTypeCode) {
        this.serviceTypeCode = serviceTypeCode;
    }

    public String getServiceTypeCodeDesc() {
        return serviceTypeCodeDesc;
    }

    public void setServiceTypeCodeDesc(String serviceTypeCodeDesc) {
        this.serviceTypeCodeDesc = serviceTypeCodeDesc;
    }

    public String getAllocRatio() {
        return allocRatio;
    }

    public void setAllocRatio(String allocRatio) {
        this.allocRatio = allocRatio;
    }

    public String getForPrivatePay() {
        return forPrivatePay;
    }

    public void setForPrivatePay(String forPrivatePay) {
        this.forPrivatePay = forPrivatePay;
    }

    public ServiceCodeParams getServiceCodeParams() {
        return serviceCodeParams;
    }

    public void setServiceCodeParams(ServiceCodeParams serviceCodeParams) {
        this.serviceCodeParams = serviceCodeParams;
    }

    public String getInUse() {
        return inUse;
    }

    public void setInUse(String inUse) {
        this.inUse = inUse;
    }

    public String getServiceLine() {
        return serviceLine;
    }

    public void setServiceLine(String serviceLine) {
        this.serviceLine = serviceLine;
    }
}
