package com.swiggy.just.v1;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        double dDoubleValue = 0.0d;
        boolean zBooleanValue = false;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.PreBookInfo.PriceDetails(strDecode, dDoubleValue, strDecode2, strDecode3, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                dDoubleValue = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation.PreBookInfo.PriceDetails priceDetails = (Variation.PreBookInfo.PriceDetails) obj;
        if (!Intrinsics.e(priceDetails.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, priceDetails.getDescription());
        }
        if (!Double.valueOf(priceDetails.getPrice()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 2, Double.valueOf(priceDetails.getPrice()));
        }
        if (!Intrinsics.e(priceDetails.getFont_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, priceDetails.getFont_color());
        }
        if (!Intrinsics.e(priceDetails.getFont(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, priceDetails.getFont());
        }
        if (priceDetails.getStrikethrough()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(priceDetails.getStrikethrough()));
        }
        protoWriter.writeBytes(priceDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.PreBookInfo.PriceDetails priceDetails = (Variation.PreBookInfo.PriceDetails) obj;
        int iE = priceDetails.unknownFields().e();
        if (!Intrinsics.e(priceDetails.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, priceDetails.getDescription());
        }
        if (!Double.valueOf(priceDetails.getPrice()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            iE += ProtoAdapter.DOUBLE.encodedSizeWithTag(2, Double.valueOf(priceDetails.getPrice()));
        }
        if (!Intrinsics.e(priceDetails.getFont_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, priceDetails.getFont_color());
        }
        if (!Intrinsics.e(priceDetails.getFont(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, priceDetails.getFont());
        }
        return priceDetails.getStrikethrough() ? ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(priceDetails.getStrikethrough())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Variation.PreBookInfo.PriceDetails.a((Variation.PreBookInfo.PriceDetails) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.PreBookInfo.PriceDetails priceDetails = (Variation.PreBookInfo.PriceDetails) obj;
        reverseProtoWriter.writeBytes(priceDetails.unknownFields());
        if (priceDetails.getStrikethrough()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(priceDetails.getStrikethrough()));
        }
        if (!Intrinsics.e(priceDetails.getFont(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, priceDetails.getFont());
        }
        if (!Intrinsics.e(priceDetails.getFont_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, priceDetails.getFont_color());
        }
        if (!Double.valueOf(priceDetails.getPrice()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 2, Double.valueOf(priceDetails.getPrice()));
        }
        if (Intrinsics.e(priceDetails.getDescription(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, priceDetails.getDescription());
    }
}
