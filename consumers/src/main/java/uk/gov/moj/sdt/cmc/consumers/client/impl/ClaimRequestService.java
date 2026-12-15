package uk.gov.moj.sdt.cmc.consumers.client.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.gov.moj.sdt.cmc.consumers.api.CMCApi;
import uk.gov.moj.sdt.cmc.consumers.api.IClaimRequestService;
import uk.gov.moj.sdt.cmc.consumers.request.claim.ClaimRequest;
import uk.gov.moj.sdt.cmc.consumers.response.ClaimResponse;

@Service("ClaimRequestService")
public class ClaimRequestService implements IClaimRequestService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ClaimRequestService.class);

    private CMCApi cmcApi;

    @Autowired
    public ClaimRequestService(CMCApi cmcApi) {
        this.cmcApi = cmcApi;
    }

    @Override
    public ClaimResponse claimRequest(String authorization,
                                      String serviceAuthorization,
                                      String idamId,
                                      String sdtRequestRef,
                                      ClaimRequest claimRequest) {
        LOGGER.info("Calling civil-service createSDTClaim for sdtRequestRef={}", sdtRequestRef);
        ClaimResponse response = cmcApi.createSDTClaim(authorization, serviceAuthorization, idamId, sdtRequestRef, claimRequest);
        LOGGER.info("createSDTClaim response for sdtRequestRef={} claimNumber={}",
                    sdtRequestRef,
                    response == null ? null : response.getClaimNumber());
        return response;
    }
}
