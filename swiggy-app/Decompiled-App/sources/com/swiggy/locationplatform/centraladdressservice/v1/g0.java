package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        OperationalStatus operationalStatusDecode = OperationalStatus.OPERATIONAL_STATUS_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new HotelMeta(arrayList, operationalStatusDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(OperationalHours.ADAPTER.decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    operationalStatusDecode = OperationalStatus.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        HotelMeta hotelMeta = (HotelMeta) obj;
        OperationalHours.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, hotelMeta.getOperational_hours());
        if (!Intrinsics.e(hotelMeta.getOperational_status(), OperationalStatus.OPERATIONAL_STATUS_INVALID.INSTANCE)) {
            OperationalStatus.ADAPTER.encodeWithTag(protoWriter, 2, hotelMeta.getOperational_status());
        }
        protoWriter.writeBytes(hotelMeta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        HotelMeta hotelMeta = (HotelMeta) obj;
        int iEncodedSizeWithTag = OperationalHours.ADAPTER.asRepeated().encodedSizeWithTag(1, hotelMeta.getOperational_hours()) + hotelMeta.unknownFields().e();
        return !Intrinsics.e(hotelMeta.getOperational_status(), OperationalStatus.OPERATIONAL_STATUS_INVALID.INSTANCE) ? OperationalStatus.ADAPTER.encodedSizeWithTag(2, hotelMeta.getOperational_status()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        HotelMeta hotelMeta = (HotelMeta) obj;
        return HotelMeta.a(hotelMeta, Internal.m256redactElements(hotelMeta.getOperational_hours(), OperationalHours.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        HotelMeta hotelMeta = (HotelMeta) obj;
        reverseProtoWriter.writeBytes(hotelMeta.unknownFields());
        if (!Intrinsics.e(hotelMeta.getOperational_status(), OperationalStatus.OPERATIONAL_STATUS_INVALID.INSTANCE)) {
            OperationalStatus.ADAPTER.encodeWithTag(reverseProtoWriter, 2, hotelMeta.getOperational_status());
        }
        OperationalHours.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, hotelMeta.getOperational_hours());
    }
}
