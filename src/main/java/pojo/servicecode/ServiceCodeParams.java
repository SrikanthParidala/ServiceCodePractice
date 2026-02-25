package pojo.servicecode;

public class ServiceCodeParams {
    private String tenantId;
    private String svcDefnId;
    private String svcCodeMod;
    private int effectiveDate;
    private String paramsJson;
    private String serviceTypeCode;
    private String inUse;
    private String waiverType;
    private int expiryDate;
    private String svcQualifier;
    private String svcTenantId;
    private String forPrivatePay;
    private String defType;

    public String getTenantId() {
        return tenantId;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public String getSvcDefnId() {
        return svcDefnId;
    }

    public void setSvcDefnId(String svcDefnId) {
        this.svcDefnId = svcDefnId;
    }

    public String getSvcCodeMod() {
        return svcCodeMod;
    }

    public void setSvcCodeMod(String svcCodeMod) {
        this.svcCodeMod = svcCodeMod;
    }

    public int getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(int effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    public String getParamsJson() {
        return paramsJson;
    }

    public void setParamsJson(String paramsJson) {
        this.paramsJson = paramsJson;
    }

    public String getServiceTypeCode() {
        return serviceTypeCode;
    }

    public void setServiceTypeCode(String serviceTypeCode) {
        this.serviceTypeCode = serviceTypeCode;
    }

    public String getInUse() {
        return inUse;
    }

    public void setInUse(String inUse) {
        this.inUse = inUse;
    }

    public String getWaiverType() {
        return waiverType;
    }

    public void setWaiverType(String waiverType) {
        this.waiverType = waiverType;
    }

    public int getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(int expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getSvcQualifier() {
        return svcQualifier;
    }

    public void setSvcQualifier(String svcQualifier) {
        this.svcQualifier = svcQualifier;
    }

    public String getSvcTenantId() {
        return svcTenantId;
    }

    public void setSvcTenantId(String svcTenantId) {
        this.svcTenantId = svcTenantId;
    }

    public String getForPrivatePay() {
        return forPrivatePay;
    }

    public void setForPrivatePay(String forPrivatePay) {
        this.forPrivatePay = forPrivatePay;
    }

    public String getDefType() {
        return defType;
    }

    public void setDefType(String defType) {
        this.defType = defType;
    }
}
