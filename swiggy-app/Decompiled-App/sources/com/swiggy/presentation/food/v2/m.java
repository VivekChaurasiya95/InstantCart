package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        AdsLottie.AdsLottieRepeatMode adsLottieRepeatModeDecode = AdsLottie.AdsLottieRepeatMode.ADS_LOTTIE_REPEAT_MODE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AdsLottie(strDecode, adsLottieRepeatModeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    adsLottieRepeatModeDecode = AdsLottie.AdsLottieRepeatMode.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AdsLottie adsLottie = (AdsLottie) obj;
        if (!Intrinsics.e(adsLottie.getResource(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, adsLottie.getResource());
        }
        if (!Intrinsics.e(adsLottie.getRepeat_mode(), AdsLottie.AdsLottieRepeatMode.ADS_LOTTIE_REPEAT_MODE_INVALID.INSTANCE)) {
            AdsLottie.AdsLottieRepeatMode.ADAPTER.encodeWithTag(protoWriter, 2, adsLottie.getRepeat_mode());
        }
        protoWriter.writeBytes(adsLottie.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AdsLottie adsLottie = (AdsLottie) obj;
        int iE = adsLottie.unknownFields().e();
        if (!Intrinsics.e(adsLottie.getResource(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, adsLottie.getResource());
        }
        return !Intrinsics.e(adsLottie.getRepeat_mode(), AdsLottie.AdsLottieRepeatMode.ADS_LOTTIE_REPEAT_MODE_INVALID.INSTANCE) ? AdsLottie.AdsLottieRepeatMode.ADAPTER.encodedSizeWithTag(2, adsLottie.getRepeat_mode()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return AdsLottie.a((AdsLottie) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AdsLottie adsLottie = (AdsLottie) obj;
        reverseProtoWriter.writeBytes(adsLottie.unknownFields());
        if (!Intrinsics.e(adsLottie.getRepeat_mode(), AdsLottie.AdsLottieRepeatMode.ADS_LOTTIE_REPEAT_MODE_INVALID.INSTANCE)) {
            AdsLottie.AdsLottieRepeatMode.ADAPTER.encodeWithTag(reverseProtoWriter, 2, adsLottie.getRepeat_mode());
        }
        if (Intrinsics.e(adsLottie.getResource(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, adsLottie.getResource());
    }
}
