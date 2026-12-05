package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        DineoutEntityLottie.LottieType lottieTypeDecode = DineoutEntityLottie.LottieType.LOTTIE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DineoutEntityLottie.Lottie(lottieTypeDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    lottieTypeDecode = DineoutEntityLottie.LottieType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DineoutEntityLottie.Lottie lottie = (DineoutEntityLottie.Lottie) obj;
        if (!Intrinsics.e(lottie.getType(), DineoutEntityLottie.LottieType.LOTTIE_TYPE_INVALID.INSTANCE)) {
            DineoutEntityLottie.LottieType.ADAPTER.encodeWithTag(protoWriter, 1, lottie.getType());
        }
        if (!Intrinsics.e(lottie.getLotte(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, lottie.getLotte());
        }
        protoWriter.writeBytes(lottie.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DineoutEntityLottie.Lottie lottie = (DineoutEntityLottie.Lottie) obj;
        int iE = lottie.unknownFields().e();
        if (!Intrinsics.e(lottie.getType(), DineoutEntityLottie.LottieType.LOTTIE_TYPE_INVALID.INSTANCE)) {
            iE += DineoutEntityLottie.LottieType.ADAPTER.encodedSizeWithTag(1, lottie.getType());
        }
        return !Intrinsics.e(lottie.getLotte(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, lottie.getLotte()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return DineoutEntityLottie.Lottie.a((DineoutEntityLottie.Lottie) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DineoutEntityLottie.Lottie lottie = (DineoutEntityLottie.Lottie) obj;
        reverseProtoWriter.writeBytes(lottie.unknownFields());
        if (!Intrinsics.e(lottie.getLotte(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, lottie.getLotte());
        }
        if (Intrinsics.e(lottie.getType(), DineoutEntityLottie.LottieType.LOTTIE_TYPE_INVALID.INSTANCE)) {
            return;
        }
        DineoutEntityLottie.LottieType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, lottie.getType());
    }
}
