package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        DotScrollBar.DotType.DOT_TYPE_INVALID dot_type_invalid = DotScrollBar.DotType.DOT_TYPE_INVALID.INSTANCE;
        DotScrollBar.DotScrollBarType.DOT_SCROLL_BAR_TYPE_INVALID dot_scroll_bar_type_invalid = DotScrollBar.DotScrollBarType.DOT_SCROLL_BAR_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        int iIntValue4 = 0;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        float fFloatValue = 0.0f;
        ScrollStyling scrollStylingDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        DotScrollBar.DotScrollBarType dotScrollBarTypeDecode = dot_scroll_bar_type_invalid;
        DotScrollBar.DotType dotTypeDecode = dot_type_invalid;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DotScrollBar(strDecode, strDecode2, iIntValue, iIntValue2, iIntValue3, fFloatValue, iIntValue4, zBooleanValue, strDecode3, scrollStylingDecode, dotTypeDecode, dotScrollBarTypeDecode, zBooleanValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 4:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 5:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 6:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 7:
                    iIntValue4 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 8:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 9:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 10:
                    scrollStylingDecode = ScrollStyling.ADAPTER.decode(protoReader);
                    break;
                case 11:
                    dotScrollBarTypeDecode = dotScrollBarTypeDecode;
                    strDecode = strDecode;
                    try {
                        strDecode = strDecode;
                        dotTypeDecode = DotScrollBar.DotType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        strDecode = strDecode;
                        strDecode2 = strDecode2;
                    }
                    dotScrollBarTypeDecode = dotScrollBarTypeDecode;
                    break;
                case 12:
                    try {
                        dotScrollBarTypeDecode = DotScrollBar.DotScrollBarType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        strDecode = strDecode;
                        strDecode2 = strDecode2;
                        dotScrollBarTypeDecode = dotScrollBarTypeDecode;
                    }
                    break;
                case 13:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode = strDecode;
                    strDecode2 = strDecode2;
                    dotScrollBarTypeDecode = dotScrollBarTypeDecode;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DotScrollBar dotScrollBar = (DotScrollBar) obj;
        if (!Intrinsics.e(dotScrollBar.getActive_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, dotScrollBar.getActive_color());
        }
        if (!Intrinsics.e(dotScrollBar.getInactive_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dotScrollBar.getInactive_color());
        }
        if (dotScrollBar.getActive_size() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(dotScrollBar.getActive_size()));
        }
        if (dotScrollBar.getInactive_medium_size() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(dotScrollBar.getInactive_medium_size()));
        }
        if (dotScrollBar.getInactive_small_size() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(dotScrollBar.getInactive_small_size()));
        }
        if (!Float.valueOf(dotScrollBar.getDot_spacing()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 6, Float.valueOf(dotScrollBar.getDot_spacing()));
        }
        if (dotScrollBar.getWindow_size() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, Integer.valueOf(dotScrollBar.getWindow_size()));
        }
        if (dotScrollBar.getShow_count()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, Boolean.valueOf(dotScrollBar.getShow_count()));
        }
        if (!Intrinsics.e(dotScrollBar.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, dotScrollBar.getText_color());
        }
        if (dotScrollBar.getScroll_styling() != null) {
            ScrollStyling.ADAPTER.encodeWithTag(protoWriter, 10, dotScrollBar.getScroll_styling());
        }
        if (!Intrinsics.e(dotScrollBar.getDot_type(), DotScrollBar.DotType.DOT_TYPE_INVALID.INSTANCE)) {
            DotScrollBar.DotType.ADAPTER.encodeWithTag(protoWriter, 11, dotScrollBar.getDot_type());
        }
        if (!Intrinsics.e(dotScrollBar.getType(), DotScrollBar.DotScrollBarType.DOT_SCROLL_BAR_TYPE_INVALID.INSTANCE)) {
            DotScrollBar.DotScrollBarType.ADAPTER.encodeWithTag(protoWriter, 12, dotScrollBar.getType());
        }
        if (dotScrollBar.getUse_color_alpha()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 13, Boolean.valueOf(dotScrollBar.getUse_color_alpha()));
        }
        protoWriter.writeBytes(dotScrollBar.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DotScrollBar dotScrollBar = (DotScrollBar) obj;
        int iE = dotScrollBar.unknownFields().e();
        if (!Intrinsics.e(dotScrollBar.getActive_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, dotScrollBar.getActive_color());
        }
        if (!Intrinsics.e(dotScrollBar.getInactive_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, dotScrollBar.getInactive_color());
        }
        if (dotScrollBar.getActive_size() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(dotScrollBar.getActive_size()));
        }
        if (dotScrollBar.getInactive_medium_size() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(dotScrollBar.getInactive_medium_size()));
        }
        if (dotScrollBar.getInactive_small_size() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(dotScrollBar.getInactive_small_size()));
        }
        if (!Float.valueOf(dotScrollBar.getDot_spacing()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(6, Float.valueOf(dotScrollBar.getDot_spacing()));
        }
        if (dotScrollBar.getWindow_size() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(dotScrollBar.getWindow_size()));
        }
        if (dotScrollBar.getShow_count()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(dotScrollBar.getShow_count()));
        }
        if (!Intrinsics.e(dotScrollBar.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, dotScrollBar.getText_color());
        }
        if (dotScrollBar.getScroll_styling() != null) {
            iE += ScrollStyling.ADAPTER.encodedSizeWithTag(10, dotScrollBar.getScroll_styling());
        }
        if (!Intrinsics.e(dotScrollBar.getDot_type(), DotScrollBar.DotType.DOT_TYPE_INVALID.INSTANCE)) {
            iE += DotScrollBar.DotType.ADAPTER.encodedSizeWithTag(11, dotScrollBar.getDot_type());
        }
        if (!Intrinsics.e(dotScrollBar.getType(), DotScrollBar.DotScrollBarType.DOT_SCROLL_BAR_TYPE_INVALID.INSTANCE)) {
            iE += DotScrollBar.DotScrollBarType.ADAPTER.encodedSizeWithTag(12, dotScrollBar.getType());
        }
        return dotScrollBar.getUse_color_alpha() ? ProtoAdapter.BOOL.encodedSizeWithTag(13, Boolean.valueOf(dotScrollBar.getUse_color_alpha())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DotScrollBar dotScrollBar = (DotScrollBar) obj;
        ScrollStyling scroll_styling = dotScrollBar.getScroll_styling();
        return DotScrollBar.a(dotScrollBar, scroll_styling != null ? ScrollStyling.ADAPTER.redact(scroll_styling) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DotScrollBar dotScrollBar = (DotScrollBar) obj;
        reverseProtoWriter.writeBytes(dotScrollBar.unknownFields());
        if (dotScrollBar.getUse_color_alpha()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 13, Boolean.valueOf(dotScrollBar.getUse_color_alpha()));
        }
        if (!Intrinsics.e(dotScrollBar.getType(), DotScrollBar.DotScrollBarType.DOT_SCROLL_BAR_TYPE_INVALID.INSTANCE)) {
            DotScrollBar.DotScrollBarType.ADAPTER.encodeWithTag(reverseProtoWriter, 12, dotScrollBar.getType());
        }
        if (!Intrinsics.e(dotScrollBar.getDot_type(), DotScrollBar.DotType.DOT_TYPE_INVALID.INSTANCE)) {
            DotScrollBar.DotType.ADAPTER.encodeWithTag(reverseProtoWriter, 11, dotScrollBar.getDot_type());
        }
        if (dotScrollBar.getScroll_styling() != null) {
            ScrollStyling.ADAPTER.encodeWithTag(reverseProtoWriter, 10, dotScrollBar.getScroll_styling());
        }
        if (!Intrinsics.e(dotScrollBar.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, dotScrollBar.getText_color());
        }
        if (dotScrollBar.getShow_count()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 8, Boolean.valueOf(dotScrollBar.getShow_count()));
        }
        if (dotScrollBar.getWindow_size() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 7, Integer.valueOf(dotScrollBar.getWindow_size()));
        }
        if (!Float.valueOf(dotScrollBar.getDot_spacing()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 6, Float.valueOf(dotScrollBar.getDot_spacing()));
        }
        if (dotScrollBar.getInactive_small_size() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(dotScrollBar.getInactive_small_size()));
        }
        if (dotScrollBar.getInactive_medium_size() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(dotScrollBar.getInactive_medium_size()));
        }
        if (dotScrollBar.getActive_size() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(dotScrollBar.getActive_size()));
        }
        if (!Intrinsics.e(dotScrollBar.getInactive_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, dotScrollBar.getInactive_color());
        }
        if (Intrinsics.e(dotScrollBar.getActive_color(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, dotScrollBar.getActive_color());
    }
}
