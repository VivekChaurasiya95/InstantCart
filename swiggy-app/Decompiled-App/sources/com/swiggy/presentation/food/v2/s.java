package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AnimationInfo(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AnimationInfo animationInfo = (AnimationInfo) obj;
        if (!Intrinsics.e(animationInfo.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, animationInfo.getIcon());
        }
        if (!Intrinsics.e(animationInfo.getLottie(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, animationInfo.getLottie());
        }
        if (!Intrinsics.e(animationInfo.getUnlocked_lottie(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, animationInfo.getUnlocked_lottie());
        }
        protoWriter.writeBytes(animationInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AnimationInfo animationInfo = (AnimationInfo) obj;
        int iE = animationInfo.unknownFields().e();
        if (!Intrinsics.e(animationInfo.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, animationInfo.getIcon());
        }
        if (!Intrinsics.e(animationInfo.getLottie(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, animationInfo.getLottie());
        }
        return !Intrinsics.e(animationInfo.getUnlocked_lottie(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, animationInfo.getUnlocked_lottie()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return AnimationInfo.a((AnimationInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AnimationInfo animationInfo = (AnimationInfo) obj;
        reverseProtoWriter.writeBytes(animationInfo.unknownFields());
        if (!Intrinsics.e(animationInfo.getUnlocked_lottie(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, animationInfo.getUnlocked_lottie());
        }
        if (!Intrinsics.e(animationInfo.getLottie(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, animationInfo.getLottie());
        }
        if (Intrinsics.e(animationInfo.getIcon(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, animationInfo.getIcon());
    }
}
