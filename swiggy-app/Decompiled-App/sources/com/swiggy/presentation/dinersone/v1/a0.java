package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        int iIntValue = 0;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DealValidityInfo(strDecode, strDecode3, strDecode2, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DealValidityInfo dealValidityInfo = (DealValidityInfo) obj;
        if (!Intrinsics.e(dealValidityInfo.getAvailability_day(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, dealValidityInfo.getAvailability_day());
        }
        if (!Intrinsics.e(dealValidityInfo.getAvailability_time(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dealValidityInfo.getAvailability_time());
        }
        if (!Intrinsics.e(dealValidityInfo.getValidity_date(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, dealValidityInfo.getValidity_date());
        }
        if (dealValidityInfo.getGuest_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(dealValidityInfo.getGuest_count()));
        }
        protoWriter.writeBytes(dealValidityInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DealValidityInfo dealValidityInfo = (DealValidityInfo) obj;
        int iE = dealValidityInfo.unknownFields().e();
        if (!Intrinsics.e(dealValidityInfo.getAvailability_day(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, dealValidityInfo.getAvailability_day());
        }
        if (!Intrinsics.e(dealValidityInfo.getAvailability_time(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, dealValidityInfo.getAvailability_time());
        }
        if (!Intrinsics.e(dealValidityInfo.getValidity_date(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, dealValidityInfo.getValidity_date());
        }
        return dealValidityInfo.getGuest_count() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(dealValidityInfo.getGuest_count())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return DealValidityInfo.a((DealValidityInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DealValidityInfo dealValidityInfo = (DealValidityInfo) obj;
        reverseProtoWriter.writeBytes(dealValidityInfo.unknownFields());
        if (dealValidityInfo.getGuest_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(dealValidityInfo.getGuest_count()));
        }
        if (!Intrinsics.e(dealValidityInfo.getValidity_date(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, dealValidityInfo.getValidity_date());
        }
        if (!Intrinsics.e(dealValidityInfo.getAvailability_time(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, dealValidityInfo.getAvailability_time());
        }
        if (Intrinsics.e(dealValidityInfo.getAvailability_day(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, dealValidityInfo.getAvailability_day());
    }
}
