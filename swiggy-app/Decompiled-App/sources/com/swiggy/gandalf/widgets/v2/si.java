package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class si extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Layout layoutDecode = null;
        boolean zBooleanValue = false;
        Style styleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PrimaryFacetWidget.SeeAllFacet.GridStyle(layoutDecode, styleDecode, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        PrimaryFacetWidget.SeeAllFacet.GridStyle gridStyle = (PrimaryFacetWidget.SeeAllFacet.GridStyle) obj;
        if (gridStyle.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(protoWriter, 1, gridStyle.getLayout());
        }
        if (gridStyle.getItem_style() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 2, gridStyle.getItem_style());
        }
        if (gridStyle.getSupport_even_items_only()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(gridStyle.getSupport_even_items_only()));
        }
        protoWriter.writeBytes(gridStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PrimaryFacetWidget.SeeAllFacet.GridStyle gridStyle = (PrimaryFacetWidget.SeeAllFacet.GridStyle) obj;
        int iE = gridStyle.unknownFields().e();
        if (gridStyle.getLayout() != null) {
            iE += Layout.ADAPTER.encodedSizeWithTag(1, gridStyle.getLayout());
        }
        if (gridStyle.getItem_style() != null) {
            iE += Style.ADAPTER.encodedSizeWithTag(2, gridStyle.getItem_style());
        }
        return gridStyle.getSupport_even_items_only() ? ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(gridStyle.getSupport_even_items_only())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PrimaryFacetWidget.SeeAllFacet.GridStyle gridStyle = (PrimaryFacetWidget.SeeAllFacet.GridStyle) obj;
        Layout layout = gridStyle.getLayout();
        Layout layoutRedact = layout != null ? Layout.ADAPTER.redact(layout) : null;
        Style item_style = gridStyle.getItem_style();
        return PrimaryFacetWidget.SeeAllFacet.GridStyle.a(gridStyle, layoutRedact, item_style != null ? Style.ADAPTER.redact(item_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PrimaryFacetWidget.SeeAllFacet.GridStyle gridStyle = (PrimaryFacetWidget.SeeAllFacet.GridStyle) obj;
        reverseProtoWriter.writeBytes(gridStyle.unknownFields());
        if (gridStyle.getSupport_even_items_only()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(gridStyle.getSupport_even_items_only()));
        }
        if (gridStyle.getItem_style() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 2, gridStyle.getItem_style());
        }
        if (gridStyle.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(reverseProtoWriter, 1, gridStyle.getLayout());
        }
    }
}
