package com.swiggy.just.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Badge.ViewStyling viewStylingDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Badge.Icon(strDecode, viewStylingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                viewStylingDecode = Badge.ViewStyling.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Badge.Icon icon = (Badge.Icon) obj;
        if (!Intrinsics.e(icon.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, icon.getCreative_id());
        }
        if (icon.getStyle() != null) {
            Badge.ViewStyling.ADAPTER.encodeWithTag(protoWriter, 2, icon.getStyle());
        }
        protoWriter.writeBytes(icon.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Badge.Icon icon = (Badge.Icon) obj;
        int iE = icon.unknownFields().e();
        if (!Intrinsics.e(icon.getCreative_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, icon.getCreative_id());
        }
        return icon.getStyle() != null ? Badge.ViewStyling.ADAPTER.encodedSizeWithTag(2, icon.getStyle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Badge.Icon icon = (Badge.Icon) obj;
        Badge.ViewStyling style = icon.getStyle();
        return Badge.Icon.a(icon, style != null ? Badge.ViewStyling.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Badge.Icon icon = (Badge.Icon) obj;
        reverseProtoWriter.writeBytes(icon.unknownFields());
        if (icon.getStyle() != null) {
            Badge.ViewStyling.ADAPTER.encodeWithTag(reverseProtoWriter, 2, icon.getStyle());
        }
        if (Intrinsics.e(icon.getCreative_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, icon.getCreative_id());
    }
}
