package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.locationplatform.centraladdressservice.v1.Address;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Annotation annotationDecode = null;
        String strDecode = "";
        Address addressDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CustomerDetails(annotationDecode, addressDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                annotationDecode = Annotation.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                addressDecode = Address.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CustomerDetails customerDetails = (CustomerDetails) obj;
        if (customerDetails.getAnnotation_() != null) {
            Annotation.ADAPTER.encodeWithTag(protoWriter, 1, customerDetails.getAnnotation_());
        }
        if (customerDetails.getDelivery_address() != null) {
            Address.ADAPTER.encodeWithTag(protoWriter, 2, customerDetails.getDelivery_address());
        }
        if (!Intrinsics.e(customerDetails.getDelivery_address_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, customerDetails.getDelivery_address_id());
        }
        protoWriter.writeBytes(customerDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CustomerDetails customerDetails = (CustomerDetails) obj;
        int iE = customerDetails.unknownFields().e();
        if (customerDetails.getAnnotation_() != null) {
            iE += Annotation.ADAPTER.encodedSizeWithTag(1, customerDetails.getAnnotation_());
        }
        if (customerDetails.getDelivery_address() != null) {
            iE += Address.ADAPTER.encodedSizeWithTag(2, customerDetails.getDelivery_address());
        }
        return !Intrinsics.e(customerDetails.getDelivery_address_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, customerDetails.getDelivery_address_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CustomerDetails customerDetails = (CustomerDetails) obj;
        Annotation annotation_ = customerDetails.getAnnotation_();
        Annotation annotationRedact = annotation_ != null ? Annotation.ADAPTER.redact(annotation_) : null;
        Address delivery_address = customerDetails.getDelivery_address();
        return CustomerDetails.a(customerDetails, annotationRedact, delivery_address != null ? Address.ADAPTER.redact(delivery_address) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CustomerDetails customerDetails = (CustomerDetails) obj;
        reverseProtoWriter.writeBytes(customerDetails.unknownFields());
        if (!Intrinsics.e(customerDetails.getDelivery_address_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, customerDetails.getDelivery_address_id());
        }
        if (customerDetails.getDelivery_address() != null) {
            Address.ADAPTER.encodeWithTag(reverseProtoWriter, 2, customerDetails.getDelivery_address());
        }
        if (customerDetails.getAnnotation_() != null) {
            Annotation.ADAPTER.encodeWithTag(reverseProtoWriter, 1, customerDetails.getAnnotation_());
        }
    }
}
