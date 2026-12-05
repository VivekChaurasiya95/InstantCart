package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.Layout;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Dimension dimensionDecode = null;
        Dimension dimensionDecode2 = null;
        Layout.WidgetBorderStyle widgetBorderStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemStyle(dimensionDecode, dimensionDecode2, widgetBorderStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                dimensionDecode = Dimension.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                dimensionDecode2 = Dimension.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                widgetBorderStyleDecode = Layout.WidgetBorderStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemStyle itemStyle = (ItemStyle) obj;
        if (itemStyle.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 1, itemStyle.getWidth());
        }
        if (itemStyle.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 2, itemStyle.getHeight());
        }
        if (itemStyle.getBorder_style() != null) {
            Layout.WidgetBorderStyle.ADAPTER.encodeWithTag(protoWriter, 3, itemStyle.getBorder_style());
        }
        protoWriter.writeBytes(itemStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemStyle itemStyle = (ItemStyle) obj;
        int iE = itemStyle.unknownFields().e();
        if (itemStyle.getWidth() != null) {
            iE += Dimension.ADAPTER.encodedSizeWithTag(1, itemStyle.getWidth());
        }
        if (itemStyle.getHeight() != null) {
            iE += Dimension.ADAPTER.encodedSizeWithTag(2, itemStyle.getHeight());
        }
        return itemStyle.getBorder_style() != null ? Layout.WidgetBorderStyle.ADAPTER.encodedSizeWithTag(3, itemStyle.getBorder_style()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ItemStyle itemStyle = (ItemStyle) obj;
        Dimension width = itemStyle.getWidth();
        Dimension dimensionRedact = width != null ? Dimension.ADAPTER.redact(width) : null;
        Dimension height = itemStyle.getHeight();
        Dimension dimensionRedact2 = height != null ? Dimension.ADAPTER.redact(height) : null;
        Layout.WidgetBorderStyle border_style = itemStyle.getBorder_style();
        return new ItemStyle(dimensionRedact, dimensionRedact2, border_style != null ? Layout.WidgetBorderStyle.ADAPTER.redact(border_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemStyle itemStyle = (ItemStyle) obj;
        reverseProtoWriter.writeBytes(itemStyle.unknownFields());
        if (itemStyle.getBorder_style() != null) {
            Layout.WidgetBorderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, itemStyle.getBorder_style());
        }
        if (itemStyle.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 2, itemStyle.getHeight());
        }
        if (itemStyle.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 1, itemStyle.getWidth());
        }
    }
}
