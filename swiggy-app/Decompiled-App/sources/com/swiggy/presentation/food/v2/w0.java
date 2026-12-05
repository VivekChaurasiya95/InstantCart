package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Layout;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Layout layoutDecode = null;
        boolean zBooleanValue = false;
        Style styleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CategoryGridStyle(layoutDecode, styleDecode, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                layoutDecode = Layout.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                styleDecode = Style.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CategoryGridStyle categoryGridStyle = (CategoryGridStyle) obj;
        if (categoryGridStyle.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(protoWriter, 1, categoryGridStyle.getLayout());
        }
        if (categoryGridStyle.getItem_style() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 2, categoryGridStyle.getItem_style());
        }
        if (categoryGridStyle.getSupport_even_items_only()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(categoryGridStyle.getSupport_even_items_only()));
        }
        protoWriter.writeBytes(categoryGridStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CategoryGridStyle categoryGridStyle = (CategoryGridStyle) obj;
        int iE = categoryGridStyle.unknownFields().e();
        if (categoryGridStyle.getLayout() != null) {
            iE += Layout.ADAPTER.encodedSizeWithTag(1, categoryGridStyle.getLayout());
        }
        if (categoryGridStyle.getItem_style() != null) {
            iE += Style.ADAPTER.encodedSizeWithTag(2, categoryGridStyle.getItem_style());
        }
        return categoryGridStyle.getSupport_even_items_only() ? ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(categoryGridStyle.getSupport_even_items_only())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CategoryGridStyle categoryGridStyle = (CategoryGridStyle) obj;
        Layout layout = categoryGridStyle.getLayout();
        Layout layoutRedact = layout != null ? Layout.ADAPTER.redact(layout) : null;
        Style item_style = categoryGridStyle.getItem_style();
        return CategoryGridStyle.a(categoryGridStyle, layoutRedact, item_style != null ? Style.ADAPTER.redact(item_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CategoryGridStyle categoryGridStyle = (CategoryGridStyle) obj;
        reverseProtoWriter.writeBytes(categoryGridStyle.unknownFields());
        if (categoryGridStyle.getSupport_even_items_only()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(categoryGridStyle.getSupport_even_items_only()));
        }
        if (categoryGridStyle.getItem_style() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 2, categoryGridStyle.getItem_style());
        }
        if (categoryGridStyle.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(reverseProtoWriter, 1, categoryGridStyle.getLayout());
        }
    }
}
