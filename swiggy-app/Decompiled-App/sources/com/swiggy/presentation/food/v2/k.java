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
public final class k extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        AdsImageAnimationDetails.AdsAnimationRepeatMode adsAnimationRepeatModeDecode = AdsImageAnimationDetails.AdsAnimationRepeatMode.ADS_ANIMATION_REPEAT_MODE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        long jLongValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AdsImageAnimationDetails(jLongValue, adsAnimationRepeatModeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    adsAnimationRepeatModeDecode = AdsImageAnimationDetails.AdsAnimationRepeatMode.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AdsImageAnimationDetails adsImageAnimationDetails = (AdsImageAnimationDetails) obj;
        if (adsImageAnimationDetails.getDelay() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(adsImageAnimationDetails.getDelay()));
        }
        if (!Intrinsics.e(adsImageAnimationDetails.getRepeat_mode(), AdsImageAnimationDetails.AdsAnimationRepeatMode.ADS_ANIMATION_REPEAT_MODE_INVALID.INSTANCE)) {
            AdsImageAnimationDetails.AdsAnimationRepeatMode.ADAPTER.encodeWithTag(protoWriter, 2, adsImageAnimationDetails.getRepeat_mode());
        }
        protoWriter.writeBytes(adsImageAnimationDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AdsImageAnimationDetails adsImageAnimationDetails = (AdsImageAnimationDetails) obj;
        int iE = adsImageAnimationDetails.unknownFields().e();
        if (adsImageAnimationDetails.getDelay() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(adsImageAnimationDetails.getDelay()));
        }
        return !Intrinsics.e(adsImageAnimationDetails.getRepeat_mode(), AdsImageAnimationDetails.AdsAnimationRepeatMode.ADS_ANIMATION_REPEAT_MODE_INVALID.INSTANCE) ? AdsImageAnimationDetails.AdsAnimationRepeatMode.ADAPTER.encodedSizeWithTag(2, adsImageAnimationDetails.getRepeat_mode()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return AdsImageAnimationDetails.a((AdsImageAnimationDetails) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AdsImageAnimationDetails adsImageAnimationDetails = (AdsImageAnimationDetails) obj;
        reverseProtoWriter.writeBytes(adsImageAnimationDetails.unknownFields());
        if (!Intrinsics.e(adsImageAnimationDetails.getRepeat_mode(), AdsImageAnimationDetails.AdsAnimationRepeatMode.ADS_ANIMATION_REPEAT_MODE_INVALID.INSTANCE)) {
            AdsImageAnimationDetails.AdsAnimationRepeatMode.ADAPTER.encodeWithTag(reverseProtoWriter, 2, adsImageAnimationDetails.getRepeat_mode());
        }
        if (adsImageAnimationDetails.getDelay() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 1, Long.valueOf(adsImageAnimationDetails.getDelay()));
        }
    }
}
