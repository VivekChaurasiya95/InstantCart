package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class fm extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StaggeredMediaLayoutCard.Overlay(textInfoDecode, strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StaggeredMediaLayoutCard.Overlay overlay = (StaggeredMediaLayoutCard.Overlay) obj;
        if (overlay.getText_info() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, overlay.getText_info());
        }
        if (!Intrinsics.e(overlay.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, overlay.getBackground_color());
        }
        if (!Intrinsics.e(overlay.getIcon_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, overlay.getIcon_url());
        }
        protoWriter.writeBytes(overlay.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StaggeredMediaLayoutCard.Overlay overlay = (StaggeredMediaLayoutCard.Overlay) obj;
        int iE = overlay.unknownFields().e();
        if (overlay.getText_info() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, overlay.getText_info());
        }
        if (!Intrinsics.e(overlay.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, overlay.getBackground_color());
        }
        return !Intrinsics.e(overlay.getIcon_url(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, overlay.getIcon_url()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StaggeredMediaLayoutCard.Overlay overlay = (StaggeredMediaLayoutCard.Overlay) obj;
        TextInfo text_info = overlay.getText_info();
        return StaggeredMediaLayoutCard.Overlay.a(overlay, text_info != null ? TextInfo.ADAPTER.redact(text_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StaggeredMediaLayoutCard.Overlay overlay = (StaggeredMediaLayoutCard.Overlay) obj;
        reverseProtoWriter.writeBytes(overlay.unknownFields());
        if (!Intrinsics.e(overlay.getIcon_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, overlay.getIcon_url());
        }
        if (!Intrinsics.e(overlay.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, overlay.getBackground_color());
        }
        if (overlay.getText_info() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, overlay.getText_info());
        }
    }
}
