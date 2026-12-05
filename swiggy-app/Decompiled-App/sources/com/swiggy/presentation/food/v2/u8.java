package com.swiggy.presentation.food.v2;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class u8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        double dDoubleValue = 0.0d;
        double dDoubleValue2 = 0.0d;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PreNudgeBanner(strDecode, strDecode2, dDoubleValue, strDecode3, dDoubleValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                dDoubleValue = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
            } else if (iNextTag == 4) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                dDoubleValue2 = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PreNudgeBanner preNudgeBanner = (PreNudgeBanner) obj;
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (!Intrinsics.e(preNudgeBanner.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, preNudgeBanner.getMessage());
        }
        if (!Intrinsics.e(preNudgeBanner.getImage_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, preNudgeBanner.getImage_url());
        }
        if (!Double.valueOf(preNudgeBanner.getMov_amount()).equals(dValueOf)) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 3, Double.valueOf(preNudgeBanner.getMov_amount()));
        }
        if (!Intrinsics.e(preNudgeBanner.getDiscount_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, preNudgeBanner.getDiscount_type());
        }
        if (!Double.valueOf(preNudgeBanner.getReward_amount()).equals(dValueOf)) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 5, Double.valueOf(preNudgeBanner.getReward_amount()));
        }
        protoWriter.writeBytes(preNudgeBanner.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PreNudgeBanner preNudgeBanner = (PreNudgeBanner) obj;
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        int iE = preNudgeBanner.unknownFields().e();
        if (!Intrinsics.e(preNudgeBanner.getMessage(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, preNudgeBanner.getMessage());
        }
        if (!Intrinsics.e(preNudgeBanner.getImage_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, preNudgeBanner.getImage_url());
        }
        if (!Double.valueOf(preNudgeBanner.getMov_amount()).equals(dValueOf)) {
            iE += ProtoAdapter.DOUBLE.encodedSizeWithTag(3, Double.valueOf(preNudgeBanner.getMov_amount()));
        }
        if (!Intrinsics.e(preNudgeBanner.getDiscount_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, preNudgeBanner.getDiscount_type());
        }
        return !Double.valueOf(preNudgeBanner.getReward_amount()).equals(dValueOf) ? ProtoAdapter.DOUBLE.encodedSizeWithTag(5, Double.valueOf(preNudgeBanner.getReward_amount())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return PreNudgeBanner.a((PreNudgeBanner) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PreNudgeBanner preNudgeBanner = (PreNudgeBanner) obj;
        reverseProtoWriter.writeBytes(preNudgeBanner.unknownFields());
        Double dValueOf = Double.valueOf(preNudgeBanner.getReward_amount());
        Double dValueOf2 = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (!dValueOf.equals(dValueOf2)) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 5, Double.valueOf(preNudgeBanner.getReward_amount()));
        }
        if (!Intrinsics.e(preNudgeBanner.getDiscount_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, preNudgeBanner.getDiscount_type());
        }
        if (!Double.valueOf(preNudgeBanner.getMov_amount()).equals(dValueOf2)) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 3, Double.valueOf(preNudgeBanner.getMov_amount()));
        }
        if (!Intrinsics.e(preNudgeBanner.getImage_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, preNudgeBanner.getImage_url());
        }
        if (Intrinsics.e(preNudgeBanner.getMessage(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, preNudgeBanner.getMessage());
    }
}
