package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        PodDetails.Priority priorityDecode = PodDetails.Priority.PRIORITY_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        CartConstraints cartConstraintsDecode = null;
        ServiceabilityDetails serviceabilityDetailsDecode = null;
        int iIntValue = 0;
        String strDecode = "";
        String strDecode2 = strDecode;
        while (true) {
            PodDetails.Priority priority = priorityDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new PodDetails(strDecode, cartConstraintsDecode, priority, serviceabilityDetailsDecode, strDecode2, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        cartConstraintsDecode = CartConstraints.ADAPTER.decode(protoReader);
                        break;
                    case 3:
                        try {
                            priorityDecode = PodDetails.Priority.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    case 4:
                        serviceabilityDetailsDecode = ServiceabilityDetails.ADAPTER.decode(protoReader);
                        break;
                    case 5:
                        strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                        break;
                    default:
                        protoReader.readUnknownField(iNextTag);
                        break;
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PodDetails podDetails = (PodDetails) obj;
        if (!Intrinsics.e(podDetails.getPod_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, podDetails.getPod_id());
        }
        if (podDetails.getCart_constraints() != null) {
            CartConstraints.ADAPTER.encodeWithTag(protoWriter, 2, podDetails.getCart_constraints());
        }
        if (!Intrinsics.e(podDetails.getPriority(), PodDetails.Priority.PRIORITY_INVALID.INSTANCE)) {
            PodDetails.Priority.ADAPTER.encodeWithTag(protoWriter, 3, podDetails.getPriority());
        }
        if (podDetails.getServiceability_details() != null) {
            ServiceabilityDetails.ADAPTER.encodeWithTag(protoWriter, 4, podDetails.getServiceability_details());
        }
        if (!Intrinsics.e(podDetails.getBucket_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, podDetails.getBucket_id());
        }
        if (podDetails.getItem_fulfilment_priority() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(podDetails.getItem_fulfilment_priority()));
        }
        protoWriter.writeBytes(podDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PodDetails podDetails = (PodDetails) obj;
        int iE = podDetails.unknownFields().e();
        if (!Intrinsics.e(podDetails.getPod_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, podDetails.getPod_id());
        }
        if (podDetails.getCart_constraints() != null) {
            iE += CartConstraints.ADAPTER.encodedSizeWithTag(2, podDetails.getCart_constraints());
        }
        if (!Intrinsics.e(podDetails.getPriority(), PodDetails.Priority.PRIORITY_INVALID.INSTANCE)) {
            iE += PodDetails.Priority.ADAPTER.encodedSizeWithTag(3, podDetails.getPriority());
        }
        if (podDetails.getServiceability_details() != null) {
            iE += ServiceabilityDetails.ADAPTER.encodedSizeWithTag(4, podDetails.getServiceability_details());
        }
        if (!Intrinsics.e(podDetails.getBucket_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, podDetails.getBucket_id());
        }
        return podDetails.getItem_fulfilment_priority() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(podDetails.getItem_fulfilment_priority())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PodDetails podDetails = (PodDetails) obj;
        CartConstraints cart_constraints = podDetails.getCart_constraints();
        CartConstraints cartConstraintsRedact = cart_constraints != null ? CartConstraints.ADAPTER.redact(cart_constraints) : null;
        ServiceabilityDetails serviceability_details = podDetails.getServiceability_details();
        return PodDetails.a(podDetails, cartConstraintsRedact, serviceability_details != null ? ServiceabilityDetails.ADAPTER.redact(serviceability_details) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PodDetails podDetails = (PodDetails) obj;
        reverseProtoWriter.writeBytes(podDetails.unknownFields());
        if (podDetails.getItem_fulfilment_priority() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(podDetails.getItem_fulfilment_priority()));
        }
        if (!Intrinsics.e(podDetails.getBucket_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, podDetails.getBucket_id());
        }
        if (podDetails.getServiceability_details() != null) {
            ServiceabilityDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 4, podDetails.getServiceability_details());
        }
        if (!Intrinsics.e(podDetails.getPriority(), PodDetails.Priority.PRIORITY_INVALID.INSTANCE)) {
            PodDetails.Priority.ADAPTER.encodeWithTag(reverseProtoWriter, 3, podDetails.getPriority());
        }
        if (podDetails.getCart_constraints() != null) {
            CartConstraints.ADAPTER.encodeWithTag(reverseProtoWriter, 2, podDetails.getCart_constraints());
        }
        if (Intrinsics.e(podDetails.getPod_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, podDetails.getPod_id());
    }
}
