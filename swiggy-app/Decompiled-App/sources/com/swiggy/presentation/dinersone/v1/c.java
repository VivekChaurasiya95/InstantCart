package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Layout;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Layout.CornerRadius cornerRadiusDecode = null;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ActionButton.Style(cornerRadiusDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                cornerRadiusDecode = Layout.CornerRadius.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ActionButton.Style style = (ActionButton.Style) obj;
        if (style.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(protoWriter, 1, style.getCorner_radius());
        }
        if (!Intrinsics.e(style.getBackground_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, style.getBackground_colour());
        }
        protoWriter.writeBytes(style.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ActionButton.Style style = (ActionButton.Style) obj;
        int iE = style.unknownFields().e();
        if (style.getCorner_radius() != null) {
            iE += Layout.CornerRadius.ADAPTER.encodedSizeWithTag(1, style.getCorner_radius());
        }
        return !Intrinsics.e(style.getBackground_colour(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, style.getBackground_colour()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ActionButton.Style style = (ActionButton.Style) obj;
        Layout.CornerRadius corner_radius = style.getCorner_radius();
        return ActionButton.Style.a(style, corner_radius != null ? Layout.CornerRadius.ADAPTER.redact(corner_radius) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ActionButton.Style style = (ActionButton.Style) obj;
        reverseProtoWriter.writeBytes(style.unknownFields());
        if (!Intrinsics.e(style.getBackground_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, style.getBackground_colour());
        }
        if (style.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 1, style.getCorner_radius());
        }
    }
}
