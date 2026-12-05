package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class cc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedWidgetLogoCtx(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        StackedWidgetLogoCtx stackedWidgetLogoCtx = (StackedWidgetLogoCtx) obj;
        if (!Intrinsics.e(stackedWidgetLogoCtx.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, stackedWidgetLogoCtx.getText());
        }
        if (!Intrinsics.e(stackedWidgetLogoCtx.getLogo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, stackedWidgetLogoCtx.getLogo());
        }
        if (!Intrinsics.e(stackedWidgetLogoCtx.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, stackedWidgetLogoCtx.getText_color());
        }
        protoWriter.writeBytes(stackedWidgetLogoCtx.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidgetLogoCtx stackedWidgetLogoCtx = (StackedWidgetLogoCtx) obj;
        int iE = stackedWidgetLogoCtx.unknownFields().e();
        if (!Intrinsics.e(stackedWidgetLogoCtx.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, stackedWidgetLogoCtx.getText());
        }
        if (!Intrinsics.e(stackedWidgetLogoCtx.getLogo(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, stackedWidgetLogoCtx.getLogo());
        }
        return !Intrinsics.e(stackedWidgetLogoCtx.getText_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, stackedWidgetLogoCtx.getText_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return StackedWidgetLogoCtx.a((StackedWidgetLogoCtx) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidgetLogoCtx stackedWidgetLogoCtx = (StackedWidgetLogoCtx) obj;
        reverseProtoWriter.writeBytes(stackedWidgetLogoCtx.unknownFields());
        if (!Intrinsics.e(stackedWidgetLogoCtx.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, stackedWidgetLogoCtx.getText_color());
        }
        if (!Intrinsics.e(stackedWidgetLogoCtx.getLogo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, stackedWidgetLogoCtx.getLogo());
        }
        if (Intrinsics.e(stackedWidgetLogoCtx.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, stackedWidgetLogoCtx.getText());
    }
}
