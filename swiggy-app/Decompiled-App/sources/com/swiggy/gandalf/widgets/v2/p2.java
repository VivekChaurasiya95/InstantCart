package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        CPPopupWidget.TextStyle textStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CPPopupWidget.RenderableInfo(strDecode, textStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                textStyleDecode = CPPopupWidget.TextStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CPPopupWidget.RenderableInfo renderableInfo = (CPPopupWidget.RenderableInfo) obj;
        if (!Intrinsics.e(renderableInfo.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, renderableInfo.getText());
        }
        if (renderableInfo.getText_style() != null) {
            CPPopupWidget.TextStyle.ADAPTER.encodeWithTag(protoWriter, 2, renderableInfo.getText_style());
        }
        protoWriter.writeBytes(renderableInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CPPopupWidget.RenderableInfo renderableInfo = (CPPopupWidget.RenderableInfo) obj;
        int iE = renderableInfo.unknownFields().e();
        if (!Intrinsics.e(renderableInfo.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, renderableInfo.getText());
        }
        return renderableInfo.getText_style() != null ? CPPopupWidget.TextStyle.ADAPTER.encodedSizeWithTag(2, renderableInfo.getText_style()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CPPopupWidget.RenderableInfo renderableInfo = (CPPopupWidget.RenderableInfo) obj;
        CPPopupWidget.TextStyle text_style = renderableInfo.getText_style();
        return CPPopupWidget.RenderableInfo.a(renderableInfo, text_style != null ? CPPopupWidget.TextStyle.ADAPTER.redact(text_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CPPopupWidget.RenderableInfo renderableInfo = (CPPopupWidget.RenderableInfo) obj;
        reverseProtoWriter.writeBytes(renderableInfo.unknownFields());
        if (renderableInfo.getText_style() != null) {
            CPPopupWidget.TextStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, renderableInfo.getText_style());
        }
        if (Intrinsics.e(renderableInfo.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, renderableInfo.getText());
    }
}
