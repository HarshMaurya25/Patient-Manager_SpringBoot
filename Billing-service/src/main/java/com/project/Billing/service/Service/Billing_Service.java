package com.project.Billing.service.Service;

import billing.BillingResponse;
import billing.Billing_ServiceGrpc.Billing_ServiceImplBase;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@GrpcService
public class Billing_Service extends Billing_ServiceImplBase {

    private static final Logger log = LoggerFactory.getLogger(Billing_Service.class);

    @Override
    public void createBillingAccount(
            billing.BillingRequest billingRequest,
            StreamObserver<billing.BillingResponse> billingResponseStreamObserver
    ){
        log.info("create billing request {}" , billingRequest.toString());

        BillingResponse billingResponse = BillingResponse.newBuilder()
                .setAccountId("Hello")
                .setStatus("ACTIVE")
                .build();

        billingResponseStreamObserver.onNext(billingResponse);
        billingResponseStreamObserver.onCompleted();
    }

}
