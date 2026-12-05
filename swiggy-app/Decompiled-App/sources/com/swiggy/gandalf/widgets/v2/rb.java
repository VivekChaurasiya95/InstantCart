package com.swiggy.gandalf.widgets.v2;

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

/* JADX INFO: loaded from: classes5.dex */
public final class rb extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0034. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        InlineViewFilterSortWidget.UIType uIType;
        int i2;
        int i3;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InlineViewFilterSortWidget.Type typeDecode = InlineViewFilterSortWidget.Type.TYPE_INVALID.INSTANCE;
        InlineViewFilterSortWidget.UIType.UI_TYPE_INVALID ui_type_invalid = InlineViewFilterSortWidget.UIType.UI_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        FixedFacetConfig fixedFacetConfigDecode = null;
        QuickFacetConfig quickFacetConfigDecode = null;
        Layout layoutDecode = null;
        ScrollAnchor scrollAnchorDecode = null;
        Analytics analyticsDecode = null;
        SortViewConfig sortViewConfigDecode = null;
        MoreFilter moreFilterDecode = null;
        GridElements gridElementsDecode = null;
        GridElements gridElementsDecode2 = null;
        PmmConfig pmmConfigDecode = null;
        String strDecode = "";
        int iIntValue = 0;
        int iIntValue2 = 0;
        InlineViewFilterSortWidget.UIType uITypeDecode = ui_type_invalid;
        while (true) {
            InlineViewFilterSortWidget.Type type = typeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new InlineViewFilterSortWidget(arrayList, iIntValue, arrayList2, fixedFacetConfigDecode, quickFacetConfigDecode, iIntValue2, layoutDecode, strDecode, scrollAnchorDecode, analyticsDecode, type, sortViewConfigDecode, uITypeDecode, moreFilterDecode, gridElementsDecode, gridElementsDecode2, pmmConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    uIType = uITypeDecode;
                    i2 = iIntValue;
                    i3 = iIntValue2;
                    arrayList.add(SortConfig.ADAPTER.decode(protoReader));
                    typeDecode = type;
                    uITypeDecode = uIType;
                    iIntValue = i2;
                    iIntValue2 = i3;
                    break;
                case 2:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    typeDecode = type;
                    break;
                case 3:
                    uIType = uITypeDecode;
                    i2 = iIntValue;
                    i3 = iIntValue2;
                    arrayList2.add(FacetWidget.Facet.ADAPTER.decode(protoReader));
                    typeDecode = type;
                    uITypeDecode = uIType;
                    iIntValue = i2;
                    iIntValue2 = i3;
                    break;
                case 4:
                    fixedFacetConfigDecode = FixedFacetConfig.ADAPTER.decode(protoReader);
                    typeDecode = type;
                    break;
                case 5:
                    quickFacetConfigDecode = QuickFacetConfig.ADAPTER.decode(protoReader);
                    typeDecode = type;
                    break;
                case 6:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    typeDecode = type;
                    break;
                case 7:
                    layoutDecode = Layout.ADAPTER.decode(protoReader);
                    typeDecode = type;
                    break;
                case 8:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    typeDecode = type;
                    break;
                case 9:
                    scrollAnchorDecode = ScrollAnchor.ADAPTER.decode(protoReader);
                    typeDecode = type;
                    break;
                case 10:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    typeDecode = type;
                    break;
                case 11:
                    uIType = uITypeDecode;
                    i2 = iIntValue;
                    i3 = iIntValue2;
                    try {
                        typeDecode = InlineViewFilterSortWidget.Type.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        typeDecode = type;
                    }
                    uITypeDecode = uIType;
                    iIntValue = i2;
                    iIntValue2 = i3;
                    break;
                case 12:
                    sortViewConfigDecode = SortViewConfig.ADAPTER.decode(protoReader);
                    typeDecode = type;
                    break;
                case 13:
                    try {
                        uITypeDecode = InlineViewFilterSortWidget.UIType.ADAPTER.decode(protoReader);
                        typeDecode = type;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        uIType = uITypeDecode;
                        i2 = iIntValue;
                        i3 = iIntValue2;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        typeDecode = type;
                        uITypeDecode = uIType;
                        iIntValue = i2;
                        iIntValue2 = i3;
                    }
                    break;
                case 14:
                    moreFilterDecode = MoreFilter.ADAPTER.decode(protoReader);
                    typeDecode = type;
                    break;
                case 15:
                    gridElementsDecode = GridElements.ADAPTER.decode(protoReader);
                    typeDecode = type;
                    break;
                case 16:
                    gridElementsDecode2 = GridElements.ADAPTER.decode(protoReader);
                    typeDecode = type;
                    break;
                case 17:
                    pmmConfigDecode = PmmConfig.ADAPTER.decode(protoReader);
                    typeDecode = type;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    uIType = uITypeDecode;
                    i2 = iIntValue;
                    i3 = iIntValue2;
                    typeDecode = type;
                    uITypeDecode = uIType;
                    iIntValue = i2;
                    iIntValue2 = i3;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        InlineViewFilterSortWidget inlineViewFilterSortWidget = (InlineViewFilterSortWidget) obj;
        SortConfig.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, inlineViewFilterSortWidget.getSort_configs());
        if (inlineViewFilterSortWidget.getRestaurant_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(inlineViewFilterSortWidget.getRestaurant_count()));
        }
        FacetWidget.Facet.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, inlineViewFilterSortWidget.getFacet_list());
        if (inlineViewFilterSortWidget.getFixed_facet_config() != null) {
            FixedFacetConfig.ADAPTER.encodeWithTag(protoWriter, 4, inlineViewFilterSortWidget.getFixed_facet_config());
        }
        if (inlineViewFilterSortWidget.getQuick_facet_config() != null) {
            QuickFacetConfig.ADAPTER.encodeWithTag(protoWriter, 5, inlineViewFilterSortWidget.getQuick_facet_config());
        }
        if (inlineViewFilterSortWidget.getResult_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(inlineViewFilterSortWidget.getResult_count()));
        }
        if (inlineViewFilterSortWidget.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(protoWriter, 7, inlineViewFilterSortWidget.getLayout());
        }
        if (!Intrinsics.e(inlineViewFilterSortWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, inlineViewFilterSortWidget.getWidget_id());
        }
        if (inlineViewFilterSortWidget.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(protoWriter, 9, inlineViewFilterSortWidget.getScroll_anchor());
        }
        if (inlineViewFilterSortWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 10, inlineViewFilterSortWidget.getAnalytics());
        }
        if (!Intrinsics.e(inlineViewFilterSortWidget.getType(), InlineViewFilterSortWidget.Type.TYPE_INVALID.INSTANCE)) {
            InlineViewFilterSortWidget.Type.ADAPTER.encodeWithTag(protoWriter, 11, inlineViewFilterSortWidget.getType());
        }
        if (inlineViewFilterSortWidget.getSort_view_config() != null) {
            SortViewConfig.ADAPTER.encodeWithTag(protoWriter, 12, inlineViewFilterSortWidget.getSort_view_config());
        }
        if (!Intrinsics.e(inlineViewFilterSortWidget.getUi_type(), InlineViewFilterSortWidget.UIType.UI_TYPE_INVALID.INSTANCE)) {
            InlineViewFilterSortWidget.UIType.ADAPTER.encodeWithTag(protoWriter, 13, inlineViewFilterSortWidget.getUi_type());
        }
        if (inlineViewFilterSortWidget.getMore_filter() != null) {
            MoreFilter.ADAPTER.encodeWithTag(protoWriter, 14, inlineViewFilterSortWidget.getMore_filter());
        }
        if (inlineViewFilterSortWidget.getFtue_loader() != null) {
            GridElements.ADAPTER.encodeWithTag(protoWriter, 15, inlineViewFilterSortWidget.getFtue_loader());
        }
        if (inlineViewFilterSortWidget.getPmm_lottie() != null) {
            GridElements.ADAPTER.encodeWithTag(protoWriter, 16, inlineViewFilterSortWidget.getPmm_lottie());
        }
        if (inlineViewFilterSortWidget.getPmm_config() != null) {
            PmmConfig.ADAPTER.encodeWithTag(protoWriter, 17, inlineViewFilterSortWidget.getPmm_config());
        }
        protoWriter.writeBytes(inlineViewFilterSortWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InlineViewFilterSortWidget inlineViewFilterSortWidget = (InlineViewFilterSortWidget) obj;
        int iEncodedSizeWithTag = SortConfig.ADAPTER.asRepeated().encodedSizeWithTag(1, inlineViewFilterSortWidget.getSort_configs()) + inlineViewFilterSortWidget.unknownFields().e();
        if (inlineViewFilterSortWidget.getRestaurant_count() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(inlineViewFilterSortWidget.getRestaurant_count()));
        }
        int iEncodedSizeWithTag2 = FacetWidget.Facet.ADAPTER.asRepeated().encodedSizeWithTag(3, inlineViewFilterSortWidget.getFacet_list()) + iEncodedSizeWithTag;
        if (inlineViewFilterSortWidget.getFixed_facet_config() != null) {
            iEncodedSizeWithTag2 += FixedFacetConfig.ADAPTER.encodedSizeWithTag(4, inlineViewFilterSortWidget.getFixed_facet_config());
        }
        if (inlineViewFilterSortWidget.getQuick_facet_config() != null) {
            iEncodedSizeWithTag2 += QuickFacetConfig.ADAPTER.encodedSizeWithTag(5, inlineViewFilterSortWidget.getQuick_facet_config());
        }
        if (inlineViewFilterSortWidget.getResult_count() != 0) {
            iEncodedSizeWithTag2 += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(inlineViewFilterSortWidget.getResult_count()));
        }
        if (inlineViewFilterSortWidget.getLayout() != null) {
            iEncodedSizeWithTag2 += Layout.ADAPTER.encodedSizeWithTag(7, inlineViewFilterSortWidget.getLayout());
        }
        if (!Intrinsics.e(inlineViewFilterSortWidget.getWidget_id(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(8, inlineViewFilterSortWidget.getWidget_id());
        }
        if (inlineViewFilterSortWidget.getScroll_anchor() != null) {
            iEncodedSizeWithTag2 += ScrollAnchor.ADAPTER.encodedSizeWithTag(9, inlineViewFilterSortWidget.getScroll_anchor());
        }
        if (inlineViewFilterSortWidget.getAnalytics() != null) {
            iEncodedSizeWithTag2 += Analytics.ADAPTER.encodedSizeWithTag(10, inlineViewFilterSortWidget.getAnalytics());
        }
        if (!Intrinsics.e(inlineViewFilterSortWidget.getType(), InlineViewFilterSortWidget.Type.TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag2 += InlineViewFilterSortWidget.Type.ADAPTER.encodedSizeWithTag(11, inlineViewFilterSortWidget.getType());
        }
        if (inlineViewFilterSortWidget.getSort_view_config() != null) {
            iEncodedSizeWithTag2 += SortViewConfig.ADAPTER.encodedSizeWithTag(12, inlineViewFilterSortWidget.getSort_view_config());
        }
        if (!Intrinsics.e(inlineViewFilterSortWidget.getUi_type(), InlineViewFilterSortWidget.UIType.UI_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag2 += InlineViewFilterSortWidget.UIType.ADAPTER.encodedSizeWithTag(13, inlineViewFilterSortWidget.getUi_type());
        }
        if (inlineViewFilterSortWidget.getMore_filter() != null) {
            iEncodedSizeWithTag2 += MoreFilter.ADAPTER.encodedSizeWithTag(14, inlineViewFilterSortWidget.getMore_filter());
        }
        if (inlineViewFilterSortWidget.getFtue_loader() != null) {
            iEncodedSizeWithTag2 += GridElements.ADAPTER.encodedSizeWithTag(15, inlineViewFilterSortWidget.getFtue_loader());
        }
        if (inlineViewFilterSortWidget.getPmm_lottie() != null) {
            iEncodedSizeWithTag2 += GridElements.ADAPTER.encodedSizeWithTag(16, inlineViewFilterSortWidget.getPmm_lottie());
        }
        return inlineViewFilterSortWidget.getPmm_config() != null ? PmmConfig.ADAPTER.encodedSizeWithTag(17, inlineViewFilterSortWidget.getPmm_config()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        InlineViewFilterSortWidget inlineViewFilterSortWidget = (InlineViewFilterSortWidget) obj;
        List listM256redactElements = Internal.m256redactElements(inlineViewFilterSortWidget.getSort_configs(), SortConfig.ADAPTER);
        List listM256redactElements2 = Internal.m256redactElements(inlineViewFilterSortWidget.getFacet_list(), FacetWidget.Facet.ADAPTER);
        FixedFacetConfig fixed_facet_config = inlineViewFilterSortWidget.getFixed_facet_config();
        FixedFacetConfig fixedFacetConfigRedact = fixed_facet_config != null ? FixedFacetConfig.ADAPTER.redact(fixed_facet_config) : null;
        QuickFacetConfig quick_facet_config = inlineViewFilterSortWidget.getQuick_facet_config();
        QuickFacetConfig quickFacetConfigRedact = quick_facet_config != null ? QuickFacetConfig.ADAPTER.redact(quick_facet_config) : null;
        Layout layout = inlineViewFilterSortWidget.getLayout();
        Layout layoutRedact = layout != null ? Layout.ADAPTER.redact(layout) : null;
        ScrollAnchor scroll_anchor = inlineViewFilterSortWidget.getScroll_anchor();
        ScrollAnchor scrollAnchorRedact = scroll_anchor != null ? ScrollAnchor.ADAPTER.redact(scroll_anchor) : null;
        Analytics analytics = inlineViewFilterSortWidget.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        SortViewConfig sort_view_config = inlineViewFilterSortWidget.getSort_view_config();
        SortViewConfig sortViewConfigRedact = sort_view_config != null ? SortViewConfig.ADAPTER.redact(sort_view_config) : null;
        MoreFilter more_filter = inlineViewFilterSortWidget.getMore_filter();
        MoreFilter moreFilterRedact = more_filter != null ? MoreFilter.ADAPTER.redact(more_filter) : null;
        GridElements ftue_loader = inlineViewFilterSortWidget.getFtue_loader();
        GridElements gridElementsRedact = ftue_loader != null ? GridElements.ADAPTER.redact(ftue_loader) : null;
        GridElements pmm_lottie = inlineViewFilterSortWidget.getPmm_lottie();
        GridElements gridElementsRedact2 = pmm_lottie != null ? GridElements.ADAPTER.redact(pmm_lottie) : null;
        PmmConfig pmm_config = inlineViewFilterSortWidget.getPmm_config();
        return InlineViewFilterSortWidget.a(inlineViewFilterSortWidget, listM256redactElements, listM256redactElements2, fixedFacetConfigRedact, quickFacetConfigRedact, layoutRedact, scrollAnchorRedact, analyticsRedact, sortViewConfigRedact, moreFilterRedact, gridElementsRedact, gridElementsRedact2, pmm_config != null ? PmmConfig.ADAPTER.redact(pmm_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InlineViewFilterSortWidget inlineViewFilterSortWidget = (InlineViewFilterSortWidget) obj;
        reverseProtoWriter.writeBytes(inlineViewFilterSortWidget.unknownFields());
        if (inlineViewFilterSortWidget.getPmm_config() != null) {
            PmmConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 17, inlineViewFilterSortWidget.getPmm_config());
        }
        if (inlineViewFilterSortWidget.getPmm_lottie() != null) {
            GridElements.ADAPTER.encodeWithTag(reverseProtoWriter, 16, inlineViewFilterSortWidget.getPmm_lottie());
        }
        if (inlineViewFilterSortWidget.getFtue_loader() != null) {
            GridElements.ADAPTER.encodeWithTag(reverseProtoWriter, 15, inlineViewFilterSortWidget.getFtue_loader());
        }
        if (inlineViewFilterSortWidget.getMore_filter() != null) {
            MoreFilter.ADAPTER.encodeWithTag(reverseProtoWriter, 14, inlineViewFilterSortWidget.getMore_filter());
        }
        if (!Intrinsics.e(inlineViewFilterSortWidget.getUi_type(), InlineViewFilterSortWidget.UIType.UI_TYPE_INVALID.INSTANCE)) {
            InlineViewFilterSortWidget.UIType.ADAPTER.encodeWithTag(reverseProtoWriter, 13, inlineViewFilterSortWidget.getUi_type());
        }
        if (inlineViewFilterSortWidget.getSort_view_config() != null) {
            SortViewConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 12, inlineViewFilterSortWidget.getSort_view_config());
        }
        if (!Intrinsics.e(inlineViewFilterSortWidget.getType(), InlineViewFilterSortWidget.Type.TYPE_INVALID.INSTANCE)) {
            InlineViewFilterSortWidget.Type.ADAPTER.encodeWithTag(reverseProtoWriter, 11, inlineViewFilterSortWidget.getType());
        }
        if (inlineViewFilterSortWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 10, inlineViewFilterSortWidget.getAnalytics());
        }
        if (inlineViewFilterSortWidget.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(reverseProtoWriter, 9, inlineViewFilterSortWidget.getScroll_anchor());
        }
        if (!Intrinsics.e(inlineViewFilterSortWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, inlineViewFilterSortWidget.getWidget_id());
        }
        if (inlineViewFilterSortWidget.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(reverseProtoWriter, 7, inlineViewFilterSortWidget.getLayout());
        }
        if (inlineViewFilterSortWidget.getResult_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(inlineViewFilterSortWidget.getResult_count()));
        }
        if (inlineViewFilterSortWidget.getQuick_facet_config() != null) {
            QuickFacetConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 5, inlineViewFilterSortWidget.getQuick_facet_config());
        }
        if (inlineViewFilterSortWidget.getFixed_facet_config() != null) {
            FixedFacetConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 4, inlineViewFilterSortWidget.getFixed_facet_config());
        }
        FacetWidget.Facet.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, inlineViewFilterSortWidget.getFacet_list());
        if (inlineViewFilterSortWidget.getRestaurant_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(inlineViewFilterSortWidget.getRestaurant_count()));
        }
        SortConfig.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, inlineViewFilterSortWidget.getSort_configs());
    }
}
