package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class fo extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Tab.LottieItem.LottieRepeatMode lottieRepeatModeDecode = Tab.LottieItem.LottieRepeatMode.LOTTIE_REPEAT_MODE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        long jLongValue = 0;
        while (true) {
            String str = strDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new Tab.LottieItem(str, jLongValue, lottieRepeatModeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag != 1) {
                    if (iNextTag == 2) {
                        jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    } else if (iNextTag != 3) {
                        protoReader.readUnknownField(iNextTag);
                    } else {
                        try {
                            lottieRepeatModeDecode = Tab.LottieItem.LottieRepeatMode.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                    }
                }
            }
            strDecode = ProtoAdapter.STRING.decode(protoReader);
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Tab.LottieItem lottieItem = (Tab.LottieItem) obj;
        if (!Intrinsics.e(lottieItem.getResource(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, lottieItem.getResource());
        }
        if (lottieItem.getRepeat_count() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(lottieItem.getRepeat_count()));
        }
        if (!Intrinsics.e(lottieItem.getRepeat_mode(), Tab.LottieItem.LottieRepeatMode.LOTTIE_REPEAT_MODE_INVALID.INSTANCE)) {
            Tab.LottieItem.LottieRepeatMode.ADAPTER.encodeWithTag(protoWriter, 3, lottieItem.getRepeat_mode());
        }
        protoWriter.writeBytes(lottieItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Tab.LottieItem lottieItem = (Tab.LottieItem) obj;
        int iE = lottieItem.unknownFields().e();
        if (!Intrinsics.e(lottieItem.getResource(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, lottieItem.getResource());
        }
        if (lottieItem.getRepeat_count() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(lottieItem.getRepeat_count()));
        }
        return !Intrinsics.e(lottieItem.getRepeat_mode(), Tab.LottieItem.LottieRepeatMode.LOTTIE_REPEAT_MODE_INVALID.INSTANCE) ? Tab.LottieItem.LottieRepeatMode.ADAPTER.encodedSizeWithTag(3, lottieItem.getRepeat_mode()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Tab.LottieItem.a((Tab.LottieItem) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Tab.LottieItem lottieItem = (Tab.LottieItem) obj;
        reverseProtoWriter.writeBytes(lottieItem.unknownFields());
        if (!Intrinsics.e(lottieItem.getRepeat_mode(), Tab.LottieItem.LottieRepeatMode.LOTTIE_REPEAT_MODE_INVALID.INSTANCE)) {
            Tab.LottieItem.LottieRepeatMode.ADAPTER.encodeWithTag(reverseProtoWriter, 3, lottieItem.getRepeat_mode());
        }
        if (lottieItem.getRepeat_count() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 2, Long.valueOf(lottieItem.getRepeat_count()));
        }
        if (Intrinsics.e(lottieItem.getResource(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, lottieItem.getResource());
    }
}
