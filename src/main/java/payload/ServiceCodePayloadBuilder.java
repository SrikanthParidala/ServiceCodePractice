package payload;

import pojo.Addservicecode.AddServiceCodeRequest;
import pojo.Addservicecode.ServiceCodeParams;

import java.util.HashMap;

public class ServiceCodePayloadBuilder {

    public static AddServiceCodeRequest createServiceCode(String svcCodeMod){
        AddServiceCodeRequest createRequest= new AddServiceCodeRequest();
        createRequest.setBillingRole("R0016");
        createRequest.setClaimType("OTHER");
        createRequest.setAllocRatio("R11");
        createRequest.setHasFixedRate("Y");
        createRequest.setForPrivatePay("N");
        createRequest.setServiceCodeParams(new HashMap<>());
        createRequest.setStateCode("MN");
        createRequest.setSvcCodeMod(svcCodeMod);
        createRequest.setExpiryDate(20260228);
        createRequest.setSvcDesc("Test");
        createRequest.setModifier1("001");
        return createRequest;

    }

}
