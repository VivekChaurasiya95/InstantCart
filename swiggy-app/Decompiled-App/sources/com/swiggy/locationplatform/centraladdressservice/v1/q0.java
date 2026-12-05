package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import j$.time.Instant;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        Instant instantDecode = null;
        Instant instantDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OperationalHours(iIntValue, instantDecode, instantDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                instantDecode = ProtoAdapter.INSTANT.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                instantDecode2 = ProtoAdapter.INSTANT.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OperationalHours operationalHours = (OperationalHours) obj;
        if (operationalHours.getDay_of_week() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(operationalHours.getDay_of_week()));
        }
        if (operationalHours.getOpening_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(protoWriter, 2, operationalHours.getOpening_time());
        }
        if (operationalHours.getClosing_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(protoWriter, 3, operationalHours.getClosing_time());
        }
        protoWriter.writeBytes(operationalHours.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OperationalHours operationalHours = (OperationalHours) obj;
        int iE = operationalHours.unknownFields().e();
        if (operationalHours.getDay_of_week() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(operationalHours.getDay_of_week()));
        }
        if (operationalHours.getOpening_time() != null) {
            iE += ProtoAdapter.INSTANT.encodedSizeWithTag(2, operationalHours.getOpening_time());
        }
        return operationalHours.getClosing_time() != null ? ProtoAdapter.INSTANT.encodedSizeWithTag(3, operationalHours.getClosing_time()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OperationalHours operationalHours = (OperationalHours) obj;
        Instant opening_time = operationalHours.getOpening_time();
        Instant instantRedact = opening_time != null ? ProtoAdapter.INSTANT.redact(opening_time) : null;
        Instant closing_time = operationalHours.getClosing_time();
        return OperationalHours.a(operationalHours, instantRedact, closing_time != null ? ProtoAdapter.INSTANT.redact(closing_time) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OperationalHours operationalHours = (OperationalHours) obj;
        reverseProtoWriter.writeBytes(operationalHours.unknownFields());
        if (operationalHours.getClosing_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(reverseProtoWriter, 3, operationalHours.getClosing_time());
        }
        if (operationalHours.getOpening_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(reverseProtoWriter, 2, operationalHours.getOpening_time());
        }
        if (operationalHours.getDay_of_week() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(operationalHours.getDay_of_week()));
        }
    }
}
