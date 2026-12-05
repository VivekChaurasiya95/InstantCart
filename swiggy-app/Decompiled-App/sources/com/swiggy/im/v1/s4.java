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
public final class s4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ServiceabilityStatus serviceabilityStatusDecode = ServiceabilityStatus.SERVICEABILITY_STATUS_INVALID.INSTANCE;
        ServiceabilityType serviceabilityTypeDecode = ServiceabilityType.SERVICEABILITY_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Sla slaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ServiceabilityDetails(serviceabilityStatusDecode, serviceabilityTypeDecode, slaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    serviceabilityStatusDecode = ServiceabilityStatus.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                try {
                    serviceabilityTypeDecode = ServiceabilityType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                }
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                slaDecode = Sla.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ServiceabilityDetails serviceabilityDetails = (ServiceabilityDetails) obj;
        if (!Intrinsics.e(serviceabilityDetails.getServiceability_status(), ServiceabilityStatus.SERVICEABILITY_STATUS_INVALID.INSTANCE)) {
            ServiceabilityStatus.ADAPTER.encodeWithTag(protoWriter, 1, serviceabilityDetails.getServiceability_status());
        }
        if (!Intrinsics.e(serviceabilityDetails.getServiceability_type(), ServiceabilityType.SERVICEABILITY_TYPE_INVALID.INSTANCE)) {
            ServiceabilityType.ADAPTER.encodeWithTag(protoWriter, 2, serviceabilityDetails.getServiceability_type());
        }
        if (serviceabilityDetails.getSla() != null) {
            Sla.ADAPTER.encodeWithTag(protoWriter, 3, serviceabilityDetails.getSla());
        }
        protoWriter.writeBytes(serviceabilityDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ServiceabilityDetails serviceabilityDetails = (ServiceabilityDetails) obj;
        int iE = serviceabilityDetails.unknownFields().e();
        if (!Intrinsics.e(serviceabilityDetails.getServiceability_status(), ServiceabilityStatus.SERVICEABILITY_STATUS_INVALID.INSTANCE)) {
            iE += ServiceabilityStatus.ADAPTER.encodedSizeWithTag(1, serviceabilityDetails.getServiceability_status());
        }
        if (!Intrinsics.e(serviceabilityDetails.getServiceability_type(), ServiceabilityType.SERVICEABILITY_TYPE_INVALID.INSTANCE)) {
            iE += ServiceabilityType.ADAPTER.encodedSizeWithTag(2, serviceabilityDetails.getServiceability_type());
        }
        return serviceabilityDetails.getSla() != null ? Sla.ADAPTER.encodedSizeWithTag(3, serviceabilityDetails.getSla()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ServiceabilityDetails serviceabilityDetails = (ServiceabilityDetails) obj;
        Sla sla = serviceabilityDetails.getSla();
        return ServiceabilityDetails.a(serviceabilityDetails, sla != null ? Sla.ADAPTER.redact(sla) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ServiceabilityDetails serviceabilityDetails = (ServiceabilityDetails) obj;
        reverseProtoWriter.writeBytes(serviceabilityDetails.unknownFields());
        if (serviceabilityDetails.getSla() != null) {
            Sla.ADAPTER.encodeWithTag(reverseProtoWriter, 3, serviceabilityDetails.getSla());
        }
        if (!Intrinsics.e(serviceabilityDetails.getServiceability_type(), ServiceabilityType.SERVICEABILITY_TYPE_INVALID.INSTANCE)) {
            ServiceabilityType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, serviceabilityDetails.getServiceability_type());
        }
        if (Intrinsics.e(serviceabilityDetails.getServiceability_status(), ServiceabilityStatus.SERVICEABILITY_STATUS_INVALID.INSTANCE)) {
            return;
        }
        ServiceabilityStatus.ADAPTER.encodeWithTag(reverseProtoWriter, 1, serviceabilityDetails.getServiceability_status());
    }
}
