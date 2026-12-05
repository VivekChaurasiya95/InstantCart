package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NavigationCard.Tab.ColorGradient(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        NavigationCard.Tab.ColorGradient colorGradient = (NavigationCard.Tab.ColorGradient) obj;
        if (!Intrinsics.e(colorGradient.getBg_gradient_color_start(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, colorGradient.getBg_gradient_color_start());
        }
        if (!Intrinsics.e(colorGradient.getBg_gradient_color_end(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, colorGradient.getBg_gradient_color_end());
        }
        protoWriter.writeBytes(colorGradient.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NavigationCard.Tab.ColorGradient colorGradient = (NavigationCard.Tab.ColorGradient) obj;
        int iE = colorGradient.unknownFields().e();
        if (!Intrinsics.e(colorGradient.getBg_gradient_color_start(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, colorGradient.getBg_gradient_color_start());
        }
        return !Intrinsics.e(colorGradient.getBg_gradient_color_end(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, colorGradient.getBg_gradient_color_end()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return NavigationCard.Tab.ColorGradient.a((NavigationCard.Tab.ColorGradient) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NavigationCard.Tab.ColorGradient colorGradient = (NavigationCard.Tab.ColorGradient) obj;
        reverseProtoWriter.writeBytes(colorGradient.unknownFields());
        if (!Intrinsics.e(colorGradient.getBg_gradient_color_end(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, colorGradient.getBg_gradient_color_end());
        }
        if (Intrinsics.e(colorGradient.getBg_gradient_color_start(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, colorGradient.getBg_gradient_color_start());
    }
}
