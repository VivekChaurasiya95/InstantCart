package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NudgeBannerStyling(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        NudgeBannerStyling nudgeBannerStyling = (NudgeBannerStyling) obj;
        if (!Intrinsics.e(nudgeBannerStyling.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, nudgeBannerStyling.getBackground_color());
        }
        if (!Intrinsics.e(nudgeBannerStyling.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, nudgeBannerStyling.getText_color());
        }
        protoWriter.writeBytes(nudgeBannerStyling.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NudgeBannerStyling nudgeBannerStyling = (NudgeBannerStyling) obj;
        int iE = nudgeBannerStyling.unknownFields().e();
        if (!Intrinsics.e(nudgeBannerStyling.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, nudgeBannerStyling.getBackground_color());
        }
        return !Intrinsics.e(nudgeBannerStyling.getText_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, nudgeBannerStyling.getText_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return NudgeBannerStyling.a((NudgeBannerStyling) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NudgeBannerStyling nudgeBannerStyling = (NudgeBannerStyling) obj;
        reverseProtoWriter.writeBytes(nudgeBannerStyling.unknownFields());
        if (!Intrinsics.e(nudgeBannerStyling.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, nudgeBannerStyling.getText_color());
        }
        if (Intrinsics.e(nudgeBannerStyling.getBackground_color(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, nudgeBannerStyling.getBackground_color());
    }
}
