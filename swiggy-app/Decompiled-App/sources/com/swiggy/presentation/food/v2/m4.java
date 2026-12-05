package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        FilterToolTip filterToolTipDecode = null;
        boolean zBooleanValue = false;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FilterAttributes(strDecode, filterToolTipDecode, strDecode3, strDecode4, strDecode2, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    filterToolTipDecode = FilterToolTip.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FilterAttributes filterAttributes = (FilterAttributes) obj;
        if (!Intrinsics.e(filterAttributes.getDisplay_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, filterAttributes.getDisplay_text());
        }
        if (filterAttributes.getTooltip() != null) {
            FilterToolTip.ADAPTER.encodeWithTag(protoWriter, 2, filterAttributes.getTooltip());
        }
        if (!Intrinsics.e(filterAttributes.getDisplay_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, filterAttributes.getDisplay_image());
        }
        if (!Intrinsics.e(filterAttributes.getUnselected_display_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, filterAttributes.getUnselected_display_image());
        }
        if (!Intrinsics.e(filterAttributes.getMatch_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, filterAttributes.getMatch_text());
        }
        if (filterAttributes.getDisable_cross_sell_on_selection()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(filterAttributes.getDisable_cross_sell_on_selection()));
        }
        protoWriter.writeBytes(filterAttributes.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FilterAttributes filterAttributes = (FilterAttributes) obj;
        int iE = filterAttributes.unknownFields().e();
        if (!Intrinsics.e(filterAttributes.getDisplay_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, filterAttributes.getDisplay_text());
        }
        if (filterAttributes.getTooltip() != null) {
            iE += FilterToolTip.ADAPTER.encodedSizeWithTag(2, filterAttributes.getTooltip());
        }
        if (!Intrinsics.e(filterAttributes.getDisplay_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, filterAttributes.getDisplay_image());
        }
        if (!Intrinsics.e(filterAttributes.getUnselected_display_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, filterAttributes.getUnselected_display_image());
        }
        if (!Intrinsics.e(filterAttributes.getMatch_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, filterAttributes.getMatch_text());
        }
        return filterAttributes.getDisable_cross_sell_on_selection() ? ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(filterAttributes.getDisable_cross_sell_on_selection())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FilterAttributes filterAttributes = (FilterAttributes) obj;
        FilterToolTip tooltip = filterAttributes.getTooltip();
        return FilterAttributes.a(filterAttributes, tooltip != null ? FilterToolTip.ADAPTER.redact(tooltip) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FilterAttributes filterAttributes = (FilterAttributes) obj;
        reverseProtoWriter.writeBytes(filterAttributes.unknownFields());
        if (filterAttributes.getDisable_cross_sell_on_selection()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(filterAttributes.getDisable_cross_sell_on_selection()));
        }
        if (!Intrinsics.e(filterAttributes.getMatch_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, filterAttributes.getMatch_text());
        }
        if (!Intrinsics.e(filterAttributes.getUnselected_display_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, filterAttributes.getUnselected_display_image());
        }
        if (!Intrinsics.e(filterAttributes.getDisplay_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, filterAttributes.getDisplay_image());
        }
        if (filterAttributes.getTooltip() != null) {
            FilterToolTip.ADAPTER.encodeWithTag(reverseProtoWriter, 2, filterAttributes.getTooltip());
        }
        if (Intrinsics.e(filterAttributes.getDisplay_text(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, filterAttributes.getDisplay_text());
    }
}
