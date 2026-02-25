package pojo.Addservicecode;

import java.util.Map;

public class AddServiceCodeRequest {
    private String billingRole;
    private String claimType;
    private String allocRatio;
    private String hasFixedRate;
    private String forPrivatePay;
    private Map<String,Object> serviceCodeParams;
    private String stateCode;
    private String svcCodeMod;
    private int expiryDate;
    private String svcDesc;
    private String modifier1;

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

    public String getAllocRatio() {
        return allocRatio;
    }

    public void setAllocRatio(String allocRatio) {
        this.allocRatio = allocRatio;
    }

    public String getHasFixedRate() {
        return hasFixedRate;
    }

    public void setHasFixedRate(String hasFixedRate) {
        this.hasFixedRate = hasFixedRate;
    }

    public String getForPrivatePay() {
        return forPrivatePay;
    }

    public void setForPrivatePay(String forPrivatePay) {
        this.forPrivatePay = forPrivatePay;
    }

    public Map<String, Object> getServiceCodeParams() {
        return serviceCodeParams;
    }

    public void setServiceCodeParams(Map<String, Object> serviceCodeParams) {
        this.serviceCodeParams = serviceCodeParams;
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

    public int getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(int expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getSvcDesc() {
        return svcDesc;
    }

    public void setSvcDesc(String svcDesc) {
        this.svcDesc = svcDesc;
    }

    public String getModifier1() {
        return modifier1;
    }

    public void setModifier1(String modifier1) {
        this.modifier1 = modifier1;
    }
}
