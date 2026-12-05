package com.swiggy.im.v1;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Discount.Nudge.CTA ctaDecode = null;
        double dDoubleValue = 0.0d;
        int iIntValue = 0;
        int iIntValue2 = 0;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Discount.Nudge(strDecode, strDecode2, dDoubleValue, iIntValue, iIntValue2, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    dDoubleValue = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
                    break;
                case 4:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 5:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 6:
                    ctaDecode = Discount.Nudge.CTA.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Discount.Nudge nudge = (Discount.Nudge) obj;
        if (!Intrinsics.e(nudge.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, nudge.getMessage());
        }
        if (!Intrinsics.e(nudge.getLogo_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, nudge.getLogo_id());
        }
        if (!Double.valueOf(nudge.getThreshold()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 3, Double.valueOf(nudge.getThreshold()));
        }
        if (nudge.getFrequency() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(nudge.getFrequency()));
        }
        if (nudge.getTimeout() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(nudge.getTimeout()));
        }
        if (nudge.getCta() != null) {
            Discount.Nudge.CTA.ADAPTER.encodeWithTag(protoWriter, 6, nudge.getCta());
        }
        protoWriter.writeBytes(nudge.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Discount.Nudge nudge = (Discount.Nudge) obj;
        int iE = nudge.unknownFields().e();
        if (!Intrinsics.e(nudge.getMessage(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, nudge.getMessage());
        }
        if (!Intrinsics.e(nudge.getLogo_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, nudge.getLogo_id());
        }
        if (!Double.valueOf(nudge.getThreshold()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            iE += ProtoAdapter.DOUBLE.encodedSizeWithTag(3, Double.valueOf(nudge.getThreshold()));
        }
        if (nudge.getFrequency() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(nudge.getFrequency()));
        }
        if (nudge.getTimeout() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(nudge.getTimeout()));
        }
        return nudge.getCta() != null ? Discount.Nudge.CTA.ADAPTER.encodedSizeWithTag(6, nudge.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Discount.Nudge nudge = (Discount.Nudge) obj;
        Discount.Nudge.CTA cta = nudge.getCta();
        return Discount.Nudge.a(nudge, cta != null ? Discount.Nudge.CTA.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Discount.Nudge nudge = (Discount.Nudge) obj;
        reverseProtoWriter.writeBytes(nudge.unknownFields());
        if (nudge.getCta() != null) {
            Discount.Nudge.CTA.ADAPTER.encodeWithTag(reverseProtoWriter, 6, nudge.getCta());
        }
        if (nudge.getTimeout() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(nudge.getTimeout()));
        }
        if (nudge.getFrequency() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(nudge.getFrequency()));
        }
        if (!Double.valueOf(nudge.getThreshold()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 3, Double.valueOf(nudge.getThreshold()));
        }
        if (!Intrinsics.e(nudge.getLogo_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, nudge.getLogo_id());
        }
        if (Intrinsics.e(nudge.getMessage(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, nudge.getMessage());
    }
}
