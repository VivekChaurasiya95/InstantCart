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
public final class k6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LottieItem.LottieRepeatMode lottieRepeatModeDecode = LottieItem.LottieRepeatMode.LOTTIE_REPEAT_MODE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LottieItem(strDecode, lottieRepeatModeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    lottieRepeatModeDecode = LottieItem.LottieRepeatMode.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LottieItem lottieItem = (LottieItem) obj;
        if (!Intrinsics.e(lottieItem.getResource(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, lottieItem.getResource());
        }
        if (!Intrinsics.e(lottieItem.getRepeat_mode(), LottieItem.LottieRepeatMode.LOTTIE_REPEAT_MODE_INVALID.INSTANCE)) {
            LottieItem.LottieRepeatMode.ADAPTER.encodeWithTag(protoWriter, 2, lottieItem.getRepeat_mode());
        }
        protoWriter.writeBytes(lottieItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LottieItem lottieItem = (LottieItem) obj;
        int iE = lottieItem.unknownFields().e();
        if (!Intrinsics.e(lottieItem.getResource(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, lottieItem.getResource());
        }
        return !Intrinsics.e(lottieItem.getRepeat_mode(), LottieItem.LottieRepeatMode.LOTTIE_REPEAT_MODE_INVALID.INSTANCE) ? LottieItem.LottieRepeatMode.ADAPTER.encodedSizeWithTag(2, lottieItem.getRepeat_mode()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return LottieItem.a((LottieItem) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LottieItem lottieItem = (LottieItem) obj;
        reverseProtoWriter.writeBytes(lottieItem.unknownFields());
        if (!Intrinsics.e(lottieItem.getRepeat_mode(), LottieItem.LottieRepeatMode.LOTTIE_REPEAT_MODE_INVALID.INSTANCE)) {
            LottieItem.LottieRepeatMode.ADAPTER.encodeWithTag(reverseProtoWriter, 2, lottieItem.getRepeat_mode());
        }
        if (Intrinsics.e(lottieItem.getResource(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, lottieItem.getResource());
    }
}
