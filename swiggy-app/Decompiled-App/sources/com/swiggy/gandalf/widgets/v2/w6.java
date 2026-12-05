package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.genai.common.GenAiException;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class w6 extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x004d. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FacetWidget.ViewType viewType;
        String str;
        String str2;
        FacetWidget.SelectType selectTypeDecode = FacetWidget.SelectType.SELECT_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        FacetWidget.ViewType.VIEW_TYPE_INVALID view_type_invalid = FacetWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        FacetWidget.Type.TYPE_INVALID type_invalid = FacetWidget.Type.TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        String strDecode10 = strDecode9;
        String strDecode11 = strDecode10;
        String strDecode12 = strDecode11;
        String strDecode13 = strDecode12;
        String strDecode14 = strDecode13;
        String strDecode15 = strDecode14;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        int iIntValue = 0;
        boolean zBooleanValue3 = false;
        boolean zBooleanValue4 = false;
        boolean zBooleanValue5 = false;
        int iIntValue2 = 0;
        FacetWidget.RangeSelection rangeSelectionDecode = null;
        FacetWidget.FilterToolTip filterToolTipDecode = null;
        FacetWidget.Type typeDecode = type_invalid;
        String strDecode16 = strDecode15;
        String strDecode17 = strDecode16;
        FacetWidget.ViewType viewTypeDecode = view_type_invalid;
        while (true) {
            FacetWidget.SelectType selectType = selectTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FacetWidget.Facet(strDecode16, strDecode17, selectType, arrayList, zBooleanValue, viewTypeDecode, zBooleanValue2, iIntValue, strDecode, zBooleanValue3, zBooleanValue4, strDecode2, strDecode3, strDecode4, strDecode5, strDecode6, strDecode7, strDecode8, strDecode9, strDecode10, strDecode11, zBooleanValue5, typeDecode, strDecode12, strDecode13, strDecode14, strDecode15, rangeSelectionDecode, filterToolTipDecode, iIntValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode16 = ProtoAdapter.STRING.decode(protoReader);
                    selectTypeDecode = selectType;
                    break;
                case 2:
                    strDecode17 = ProtoAdapter.STRING.decode(protoReader);
                    selectTypeDecode = selectType;
                    break;
                case 3:
                    viewType = viewTypeDecode;
                    str = strDecode16;
                    str2 = strDecode17;
                    try {
                        selectTypeDecode = FacetWidget.SelectType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        selectTypeDecode = selectType;
                    }
                    viewTypeDecode = viewType;
                    strDecode16 = str;
                    strDecode17 = str2;
                    break;
                case 4:
                    viewType = viewTypeDecode;
                    str = strDecode16;
                    str2 = strDecode17;
                    arrayList.add(FacetWidget.FacetInfo.ADAPTER.decode(protoReader));
                    selectTypeDecode = selectType;
                    viewTypeDecode = viewType;
                    strDecode16 = str;
                    strDecode17 = str2;
                    break;
                case 5:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    selectTypeDecode = selectType;
                    break;
                case 6:
                    viewType = viewTypeDecode;
                    str = strDecode16;
                    str2 = strDecode17;
                    try {
                        viewTypeDecode = FacetWidget.ViewType.ADAPTER.decode(protoReader);
                        strDecode16 = str;
                        strDecode17 = str2;
                        selectTypeDecode = selectType;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        selectTypeDecode = selectType;
                        viewTypeDecode = viewType;
                        strDecode16 = str;
                        strDecode17 = str2;
                    }
                    break;
                case 7:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    selectTypeDecode = selectType;
                    break;
                case 8:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    selectTypeDecode = selectType;
                    break;
                case 9:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    selectTypeDecode = selectType;
                    break;
                case 10:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    selectTypeDecode = selectType;
                    break;
                case 11:
                    zBooleanValue4 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    selectTypeDecode = selectType;
                    break;
                case 12:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    selectTypeDecode = selectType;
                    break;
                case 13:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    selectTypeDecode = selectType;
                    break;
                case 14:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    selectTypeDecode = selectType;
                    break;
                case 15:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    selectTypeDecode = selectType;
                    break;
                case 16:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    selectTypeDecode = selectType;
                    break;
                case 17:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    selectTypeDecode = selectType;
                    break;
                case 18:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    selectTypeDecode = selectType;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    selectTypeDecode = selectType;
                    break;
                case 20:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    selectTypeDecode = selectType;
                    break;
                case 21:
                    strDecode11 = ProtoAdapter.STRING.decode(protoReader);
                    selectTypeDecode = selectType;
                    break;
                case 22:
                    zBooleanValue5 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    selectTypeDecode = selectType;
                    break;
                case 23:
                    try {
                        typeDecode = FacetWidget.Type.ADAPTER.decode(protoReader);
                        selectTypeDecode = selectType;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                        viewType = viewTypeDecode;
                        str = strDecode16;
                        str2 = strDecode17;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                        selectTypeDecode = selectType;
                        viewTypeDecode = viewType;
                        strDecode16 = str;
                        strDecode17 = str2;
                    }
                    break;
                case 24:
                    strDecode12 = ProtoAdapter.STRING.decode(protoReader);
                    selectTypeDecode = selectType;
                    break;
                case 25:
                    strDecode13 = ProtoAdapter.STRING.decode(protoReader);
                    selectTypeDecode = selectType;
                    break;
                case 26:
                    strDecode14 = ProtoAdapter.STRING.decode(protoReader);
                    selectTypeDecode = selectType;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    strDecode15 = ProtoAdapter.STRING.decode(protoReader);
                    selectTypeDecode = selectType;
                    break;
                case 28:
                    rangeSelectionDecode = FacetWidget.RangeSelection.ADAPTER.decode(protoReader);
                    selectTypeDecode = selectType;
                    break;
                case 29:
                    filterToolTipDecode = FacetWidget.FilterToolTip.ADAPTER.decode(protoReader);
                    selectTypeDecode = selectType;
                    break;
                case 30:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    selectTypeDecode = selectType;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    viewType = viewTypeDecode;
                    str = strDecode16;
                    str2 = strDecode17;
                    selectTypeDecode = selectType;
                    viewTypeDecode = viewType;
                    strDecode16 = str;
                    strDecode17 = str2;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FacetWidget.Facet facet = (FacetWidget.Facet) obj;
        if (!Intrinsics.e(facet.getLabel(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, facet.getLabel());
        }
        if (!Intrinsics.e(facet.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, facet.getId());
        }
        if (!Intrinsics.e(facet.getSelection(), FacetWidget.SelectType.SELECT_TYPE_INVALID.INSTANCE)) {
            FacetWidget.SelectType.ADAPTER.encodeWithTag(protoWriter, 3, facet.getSelection());
        }
        FacetWidget.FacetInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, facet.getFacet_info());
        if (facet.getHidden()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(facet.getHidden()));
        }
        if (!Intrinsics.e(facet.getView_type(), FacetWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            FacetWidget.ViewType.ADAPTER.encodeWithTag(protoWriter, 6, facet.getView_type());
        }
        if (facet.getCan_search()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 7, Boolean.valueOf(facet.getCan_search()));
        }
        if (facet.getFirst_view_length() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 8, Integer.valueOf(facet.getFirst_view_length()));
        }
        if (!Intrinsics.e(facet.getSub_label(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, facet.getSub_label());
        }
        if (facet.getAll_filters()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 10, Boolean.valueOf(facet.getAll_filters()));
        }
        if (facet.getOpen_filter()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 11, Boolean.valueOf(facet.getOpen_filter()));
        }
        if (!Intrinsics.e(facet.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, facet.getIcon());
        }
        if (!Intrinsics.e(facet.getSelected_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, facet.getSelected_icon());
        }
        if (!Intrinsics.e(facet.getTool_tip_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, facet.getTool_tip_text());
        }
        if (!Intrinsics.e(facet.getDefault_selection(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 15, facet.getDefault_selection());
        }
        if (!Intrinsics.e(facet.getLottie(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 16, facet.getLottie());
        }
        if (!Intrinsics.e(facet.getSelected_lottie(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 17, facet.getSelected_lottie());
        }
        if (!Intrinsics.e(facet.getShadow_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 18, facet.getShadow_color());
        }
        if (!Intrinsics.e(facet.getSelected_shadow_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 19, facet.getSelected_shadow_color());
        }
        if (!Intrinsics.e(facet.getHighlight_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 20, facet.getHighlight_color());
        }
        if (!Intrinsics.e(facet.getSelected_highlight_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 21, facet.getSelected_highlight_color());
        }
        if (facet.getFilter_animate()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 22, Boolean.valueOf(facet.getFilter_animate()));
        }
        if (!Intrinsics.e(facet.getType(), FacetWidget.Type.TYPE_INVALID.INSTANCE)) {
            FacetWidget.Type.ADAPTER.encodeWithTag(protoWriter, 23, facet.getType());
        }
        if (!Intrinsics.e(facet.getSelected_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 24, facet.getSelected_text_color());
        }
        if (!Intrinsics.e(facet.getUnselected_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 25, facet.getUnselected_text_color());
        }
        if (!Intrinsics.e(facet.getSelected_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 26, facet.getSelected_background_color());
        }
        if (!Intrinsics.e(facet.getUnselected_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 27, facet.getUnselected_background_color());
        }
        if (facet.getRange() != null) {
            FacetWidget.RangeSelection.ADAPTER.encodeWithTag(protoWriter, 28, facet.getRange());
        }
        if (facet.getTool_tip() != null) {
            FacetWidget.FilterToolTip.ADAPTER.encodeWithTag(protoWriter, 29, facet.getTool_tip());
        }
        if (facet.getRanking() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 30, Integer.valueOf(facet.getRanking()));
        }
        protoWriter.writeBytes(facet.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FacetWidget.Facet facet = (FacetWidget.Facet) obj;
        int iE = facet.unknownFields().e();
        if (!Intrinsics.e(facet.getLabel(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, facet.getLabel());
        }
        if (!Intrinsics.e(facet.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, facet.getId());
        }
        if (!Intrinsics.e(facet.getSelection(), FacetWidget.SelectType.SELECT_TYPE_INVALID.INSTANCE)) {
            iE += FacetWidget.SelectType.ADAPTER.encodedSizeWithTag(3, facet.getSelection());
        }
        int iEncodedSizeWithTag = FacetWidget.FacetInfo.ADAPTER.asRepeated().encodedSizeWithTag(4, facet.getFacet_info()) + iE;
        if (facet.getHidden()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(facet.getHidden()));
        }
        if (!Intrinsics.e(facet.getView_type(), FacetWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += FacetWidget.ViewType.ADAPTER.encodedSizeWithTag(6, facet.getView_type());
        }
        if (facet.getCan_search()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(7, Boolean.valueOf(facet.getCan_search()));
        }
        if (facet.getFirst_view_length() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(8, Integer.valueOf(facet.getFirst_view_length()));
        }
        if (!Intrinsics.e(facet.getSub_label(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(9, facet.getSub_label());
        }
        if (facet.getAll_filters()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(10, Boolean.valueOf(facet.getAll_filters()));
        }
        if (facet.getOpen_filter()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(11, Boolean.valueOf(facet.getOpen_filter()));
        }
        if (!Intrinsics.e(facet.getIcon(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(12, facet.getIcon());
        }
        if (!Intrinsics.e(facet.getSelected_icon(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(13, facet.getSelected_icon());
        }
        if (!Intrinsics.e(facet.getTool_tip_text(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(14, facet.getTool_tip_text());
        }
        if (!Intrinsics.e(facet.getDefault_selection(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(15, facet.getDefault_selection());
        }
        if (!Intrinsics.e(facet.getLottie(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(16, facet.getLottie());
        }
        if (!Intrinsics.e(facet.getSelected_lottie(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(17, facet.getSelected_lottie());
        }
        if (!Intrinsics.e(facet.getShadow_color(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(18, facet.getShadow_color());
        }
        if (!Intrinsics.e(facet.getSelected_shadow_color(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(19, facet.getSelected_shadow_color());
        }
        if (!Intrinsics.e(facet.getHighlight_color(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(20, facet.getHighlight_color());
        }
        if (!Intrinsics.e(facet.getSelected_highlight_color(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(21, facet.getSelected_highlight_color());
        }
        if (facet.getFilter_animate()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(22, Boolean.valueOf(facet.getFilter_animate()));
        }
        if (!Intrinsics.e(facet.getType(), FacetWidget.Type.TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += FacetWidget.Type.ADAPTER.encodedSizeWithTag(23, facet.getType());
        }
        if (!Intrinsics.e(facet.getSelected_text_color(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(24, facet.getSelected_text_color());
        }
        if (!Intrinsics.e(facet.getUnselected_text_color(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(25, facet.getUnselected_text_color());
        }
        if (!Intrinsics.e(facet.getSelected_background_color(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(26, facet.getSelected_background_color());
        }
        if (!Intrinsics.e(facet.getUnselected_background_color(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(27, facet.getUnselected_background_color());
        }
        if (facet.getRange() != null) {
            iEncodedSizeWithTag += FacetWidget.RangeSelection.ADAPTER.encodedSizeWithTag(28, facet.getRange());
        }
        if (facet.getTool_tip() != null) {
            iEncodedSizeWithTag += FacetWidget.FilterToolTip.ADAPTER.encodedSizeWithTag(29, facet.getTool_tip());
        }
        return facet.getRanking() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(30, Integer.valueOf(facet.getRanking())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FacetWidget.Facet facet = (FacetWidget.Facet) obj;
        List listM256redactElements = Internal.m256redactElements(facet.getFacet_info(), FacetWidget.FacetInfo.ADAPTER);
        FacetWidget.RangeSelection range = facet.getRange();
        FacetWidget.RangeSelection rangeSelectionRedact = range != null ? FacetWidget.RangeSelection.ADAPTER.redact(range) : null;
        FacetWidget.FilterToolTip tool_tip = facet.getTool_tip();
        return FacetWidget.Facet.a(facet, listM256redactElements, rangeSelectionRedact, tool_tip != null ? FacetWidget.FilterToolTip.ADAPTER.redact(tool_tip) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FacetWidget.Facet facet = (FacetWidget.Facet) obj;
        reverseProtoWriter.writeBytes(facet.unknownFields());
        if (facet.getRanking() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 30, Integer.valueOf(facet.getRanking()));
        }
        if (facet.getTool_tip() != null) {
            FacetWidget.FilterToolTip.ADAPTER.encodeWithTag(reverseProtoWriter, 29, facet.getTool_tip());
        }
        if (facet.getRange() != null) {
            FacetWidget.RangeSelection.ADAPTER.encodeWithTag(reverseProtoWriter, 28, facet.getRange());
        }
        if (!Intrinsics.e(facet.getUnselected_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 27, facet.getUnselected_background_color());
        }
        if (!Intrinsics.e(facet.getSelected_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 26, facet.getSelected_background_color());
        }
        if (!Intrinsics.e(facet.getUnselected_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 25, facet.getUnselected_text_color());
        }
        if (!Intrinsics.e(facet.getSelected_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 24, facet.getSelected_text_color());
        }
        if (!Intrinsics.e(facet.getType(), FacetWidget.Type.TYPE_INVALID.INSTANCE)) {
            FacetWidget.Type.ADAPTER.encodeWithTag(reverseProtoWriter, 23, facet.getType());
        }
        if (facet.getFilter_animate()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 22, Boolean.valueOf(facet.getFilter_animate()));
        }
        if (!Intrinsics.e(facet.getSelected_highlight_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 21, facet.getSelected_highlight_color());
        }
        if (!Intrinsics.e(facet.getHighlight_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 20, facet.getHighlight_color());
        }
        if (!Intrinsics.e(facet.getSelected_shadow_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 19, facet.getSelected_shadow_color());
        }
        if (!Intrinsics.e(facet.getShadow_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 18, facet.getShadow_color());
        }
        if (!Intrinsics.e(facet.getSelected_lottie(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 17, facet.getSelected_lottie());
        }
        if (!Intrinsics.e(facet.getLottie(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 16, facet.getLottie());
        }
        if (!Intrinsics.e(facet.getDefault_selection(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 15, facet.getDefault_selection());
        }
        if (!Intrinsics.e(facet.getTool_tip_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, facet.getTool_tip_text());
        }
        if (!Intrinsics.e(facet.getSelected_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, facet.getSelected_icon());
        }
        if (!Intrinsics.e(facet.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, facet.getIcon());
        }
        if (facet.getOpen_filter()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 11, Boolean.valueOf(facet.getOpen_filter()));
        }
        if (facet.getAll_filters()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 10, Boolean.valueOf(facet.getAll_filters()));
        }
        if (!Intrinsics.e(facet.getSub_label(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, facet.getSub_label());
        }
        if (facet.getFirst_view_length() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 8, Integer.valueOf(facet.getFirst_view_length()));
        }
        if (facet.getCan_search()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 7, Boolean.valueOf(facet.getCan_search()));
        }
        if (!Intrinsics.e(facet.getView_type(), FacetWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            FacetWidget.ViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 6, facet.getView_type());
        }
        if (facet.getHidden()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(facet.getHidden()));
        }
        FacetWidget.FacetInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, facet.getFacet_info());
        if (!Intrinsics.e(facet.getSelection(), FacetWidget.SelectType.SELECT_TYPE_INVALID.INSTANCE)) {
            FacetWidget.SelectType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, facet.getSelection());
        }
        if (!Intrinsics.e(facet.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, facet.getId());
        }
        if (Intrinsics.e(facet.getLabel(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, facet.getLabel());
    }
}
