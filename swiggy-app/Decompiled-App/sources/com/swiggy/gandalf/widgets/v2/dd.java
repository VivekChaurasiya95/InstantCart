package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class dd extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        BorderStyle borderStyleDecode = null;
        BorderStyle borderStyleDecode2 = null;
        BorderStyle borderStyleDecode3 = null;
        BorderStyle borderStyleDecode4 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Layout.WidgetBorderStyle(borderStyleDecode, borderStyleDecode2, borderStyleDecode3, borderStyleDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                borderStyleDecode = BorderStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                borderStyleDecode2 = BorderStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                borderStyleDecode3 = BorderStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                borderStyleDecode4 = BorderStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Layout.WidgetBorderStyle widgetBorderStyle = (Layout.WidgetBorderStyle) obj;
        if (widgetBorderStyle.getTop() != null) {
            BorderStyle.ADAPTER.encodeWithTag(protoWriter, 1, widgetBorderStyle.getTop());
        }
        if (widgetBorderStyle.getBottom() != null) {
            BorderStyle.ADAPTER.encodeWithTag(protoWriter, 2, widgetBorderStyle.getBottom());
        }
        if (widgetBorderStyle.getLeft() != null) {
            BorderStyle.ADAPTER.encodeWithTag(protoWriter, 3, widgetBorderStyle.getLeft());
        }
        if (widgetBorderStyle.getRight() != null) {
            BorderStyle.ADAPTER.encodeWithTag(protoWriter, 4, widgetBorderStyle.getRight());
        }
        protoWriter.writeBytes(widgetBorderStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Layout.WidgetBorderStyle widgetBorderStyle = (Layout.WidgetBorderStyle) obj;
        int iE = widgetBorderStyle.unknownFields().e();
        if (widgetBorderStyle.getTop() != null) {
            iE += BorderStyle.ADAPTER.encodedSizeWithTag(1, widgetBorderStyle.getTop());
        }
        if (widgetBorderStyle.getBottom() != null) {
            iE += BorderStyle.ADAPTER.encodedSizeWithTag(2, widgetBorderStyle.getBottom());
        }
        if (widgetBorderStyle.getLeft() != null) {
            iE += BorderStyle.ADAPTER.encodedSizeWithTag(3, widgetBorderStyle.getLeft());
        }
        return widgetBorderStyle.getRight() != null ? BorderStyle.ADAPTER.encodedSizeWithTag(4, widgetBorderStyle.getRight()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Layout.WidgetBorderStyle widgetBorderStyle = (Layout.WidgetBorderStyle) obj;
        BorderStyle top = widgetBorderStyle.getTop();
        BorderStyle borderStyleRedact = top != null ? BorderStyle.ADAPTER.redact(top) : null;
        BorderStyle bottom = widgetBorderStyle.getBottom();
        BorderStyle borderStyleRedact2 = bottom != null ? BorderStyle.ADAPTER.redact(bottom) : null;
        BorderStyle left = widgetBorderStyle.getLeft();
        BorderStyle borderStyleRedact3 = left != null ? BorderStyle.ADAPTER.redact(left) : null;
        BorderStyle right = widgetBorderStyle.getRight();
        return new Layout.WidgetBorderStyle(borderStyleRedact, borderStyleRedact2, borderStyleRedact3, right != null ? BorderStyle.ADAPTER.redact(right) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Layout.WidgetBorderStyle widgetBorderStyle = (Layout.WidgetBorderStyle) obj;
        reverseProtoWriter.writeBytes(widgetBorderStyle.unknownFields());
        if (widgetBorderStyle.getRight() != null) {
            BorderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, widgetBorderStyle.getRight());
        }
        if (widgetBorderStyle.getLeft() != null) {
            BorderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, widgetBorderStyle.getLeft());
        }
        if (widgetBorderStyle.getBottom() != null) {
            BorderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, widgetBorderStyle.getBottom());
        }
        if (widgetBorderStyle.getTop() != null) {
            BorderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 1, widgetBorderStyle.getTop());
        }
    }
}
