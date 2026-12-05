package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class n9 extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x002c. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Header headerDecode;
        long jBeginMessage = protoReader.beginMessage();
        Header header = null;
        GridElements gridElementsDecode = null;
        Footer footerDecode = null;
        GridWidgetMeta gridWidgetMetaDecode = null;
        Analytics analyticsDecode = null;
        AnimationConfig animationConfigDecode = null;
        ScrollAnchor scrollAnchorDecode = null;
        FrequencyCapping frequencyCappingDecode = null;
        ScrollIndicatorConfig scrollIndicatorConfigDecode = null;
        ExploreMoreCard exploreMoreCardDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        Layout layoutDecode = null;
        ImageInfoLayoutCard imageInfoLayoutCardDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            Layout layout = layoutDecode;
            if (iNextTag == -1) {
                return new GridWidget(header, layout, imageInfoLayoutCardDecode, strDecode, gridElementsDecode, footerDecode, gridWidgetMetaDecode, analyticsDecode, animationConfigDecode, scrollAnchorDecode, frequencyCappingDecode, strDecode2, strDecode3, zBooleanValue, zBooleanValue2, zBooleanValue3, scrollIndicatorConfigDecode, exploreMoreCardDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    headerDecode = Header.ADAPTER.decode(protoReader);
                    layoutDecode = layout;
                    break;
                case 2:
                    layoutDecode = Layout.ADAPTER.decode(protoReader);
                    headerDecode = header;
                    break;
                case 3:
                    imageInfoLayoutCardDecode = ImageInfoLayoutCard.ADAPTER.decode(protoReader);
                    layoutDecode = layout;
                    headerDecode = header;
                    break;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    layoutDecode = layout;
                    headerDecode = header;
                    break;
                case 5:
                    gridElementsDecode = GridElements.ADAPTER.decode(protoReader);
                    layoutDecode = layout;
                    headerDecode = header;
                    break;
                case 6:
                    footerDecode = Footer.ADAPTER.decode(protoReader);
                    layoutDecode = layout;
                    headerDecode = header;
                    break;
                case 7:
                    gridWidgetMetaDecode = GridWidgetMeta.ADAPTER.decode(protoReader);
                    layoutDecode = layout;
                    headerDecode = header;
                    break;
                case 8:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    layoutDecode = layout;
                    headerDecode = header;
                    break;
                case 9:
                    animationConfigDecode = AnimationConfig.ADAPTER.decode(protoReader);
                    layoutDecode = layout;
                    headerDecode = header;
                    break;
                case 10:
                    scrollAnchorDecode = ScrollAnchor.ADAPTER.decode(protoReader);
                    layoutDecode = layout;
                    headerDecode = header;
                    break;
                case 11:
                    frequencyCappingDecode = FrequencyCapping.ADAPTER.decode(protoReader);
                    layoutDecode = layout;
                    headerDecode = header;
                    break;
                case 12:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    layoutDecode = layout;
                    headerDecode = header;
                    break;
                case 13:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    layoutDecode = layout;
                    headerDecode = header;
                    break;
                case 14:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    layoutDecode = layout;
                    headerDecode = header;
                    break;
                case 15:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    layoutDecode = layout;
                    headerDecode = header;
                    break;
                case 16:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    layoutDecode = layout;
                    headerDecode = header;
                    break;
                case 17:
                    scrollIndicatorConfigDecode = ScrollIndicatorConfig.ADAPTER.decode(protoReader);
                    layoutDecode = layout;
                    headerDecode = header;
                    break;
                case 18:
                    exploreMoreCardDecode = ExploreMoreCard.ADAPTER.decode(protoReader);
                    layoutDecode = layout;
                    headerDecode = header;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    headerDecode = header;
                    layoutDecode = layout;
                    break;
            }
            header = headerDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GridWidget gridWidget = (GridWidget) obj;
        if (gridWidget.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(protoWriter, 1, gridWidget.getHeader_());
        }
        if (gridWidget.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(protoWriter, 2, gridWidget.getLayout());
        }
        if (!Intrinsics.e(gridWidget.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, gridWidget.getId());
        }
        if (gridWidget.getGrid_elements() != null) {
            GridElements.ADAPTER.encodeWithTag(protoWriter, 5, gridWidget.getGrid_elements());
        }
        if (gridWidget.getFooter() != null) {
            Footer.ADAPTER.encodeWithTag(protoWriter, 6, gridWidget.getFooter());
        }
        if (gridWidget.getMeta() != null) {
            GridWidgetMeta.ADAPTER.encodeWithTag(protoWriter, 7, gridWidget.getMeta());
        }
        if (gridWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 8, gridWidget.getAnalytics());
        }
        if (gridWidget.getAnimation() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(protoWriter, 9, gridWidget.getAnimation());
        }
        if (gridWidget.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(protoWriter, 10, gridWidget.getScroll_anchor());
        }
        if (gridWidget.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(protoWriter, 11, gridWidget.getFrequency_capping());
        }
        if (!Intrinsics.e(gridWidget.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, gridWidget.getEntity_id());
        }
        if (!Intrinsics.e(gridWidget.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, gridWidget.getEntity_type());
        }
        if (gridWidget.getShow_arrow()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 14, Boolean.valueOf(gridWidget.getShow_arrow()));
        }
        if (gridWidget.getShow_scroll_indicator()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 15, Boolean.valueOf(gridWidget.getShow_scroll_indicator()));
        }
        if (gridWidget.getDisable_entrance_animation()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 16, Boolean.valueOf(gridWidget.getDisable_entrance_animation()));
        }
        if (gridWidget.getScroll_indicator_config() != null) {
            ScrollIndicatorConfig.ADAPTER.encodeWithTag(protoWriter, 17, gridWidget.getScroll_indicator_config());
        }
        if (gridWidget.getExplore_more() != null) {
            ExploreMoreCard.ADAPTER.encodeWithTag(protoWriter, 18, gridWidget.getExplore_more());
        }
        ImageInfoLayoutCard.ADAPTER.encodeWithTag(protoWriter, 3, gridWidget.getImage_grid_cards());
        protoWriter.writeBytes(gridWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GridWidget gridWidget = (GridWidget) obj;
        int iE = gridWidget.unknownFields().e();
        if (gridWidget.getHeader_() != null) {
            iE += Header.ADAPTER.encodedSizeWithTag(1, gridWidget.getHeader_());
        }
        if (gridWidget.getLayout() != null) {
            iE += Layout.ADAPTER.encodedSizeWithTag(2, gridWidget.getLayout());
        }
        int iEncodedSizeWithTag = ImageInfoLayoutCard.ADAPTER.encodedSizeWithTag(3, gridWidget.getImage_grid_cards()) + iE;
        if (!Intrinsics.e(gridWidget.getId(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(4, gridWidget.getId());
        }
        if (gridWidget.getGrid_elements() != null) {
            iEncodedSizeWithTag += GridElements.ADAPTER.encodedSizeWithTag(5, gridWidget.getGrid_elements());
        }
        if (gridWidget.getFooter() != null) {
            iEncodedSizeWithTag += Footer.ADAPTER.encodedSizeWithTag(6, gridWidget.getFooter());
        }
        if (gridWidget.getMeta() != null) {
            iEncodedSizeWithTag += GridWidgetMeta.ADAPTER.encodedSizeWithTag(7, gridWidget.getMeta());
        }
        if (gridWidget.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(8, gridWidget.getAnalytics());
        }
        if (gridWidget.getAnimation() != null) {
            iEncodedSizeWithTag += AnimationConfig.ADAPTER.encodedSizeWithTag(9, gridWidget.getAnimation());
        }
        if (gridWidget.getScroll_anchor() != null) {
            iEncodedSizeWithTag += ScrollAnchor.ADAPTER.encodedSizeWithTag(10, gridWidget.getScroll_anchor());
        }
        if (gridWidget.getFrequency_capping() != null) {
            iEncodedSizeWithTag += FrequencyCapping.ADAPTER.encodedSizeWithTag(11, gridWidget.getFrequency_capping());
        }
        if (!Intrinsics.e(gridWidget.getEntity_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(12, gridWidget.getEntity_id());
        }
        if (!Intrinsics.e(gridWidget.getEntity_type(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(13, gridWidget.getEntity_type());
        }
        if (gridWidget.getShow_arrow()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(14, Boolean.valueOf(gridWidget.getShow_arrow()));
        }
        if (gridWidget.getShow_scroll_indicator()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(15, Boolean.valueOf(gridWidget.getShow_scroll_indicator()));
        }
        if (gridWidget.getDisable_entrance_animation()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(16, Boolean.valueOf(gridWidget.getDisable_entrance_animation()));
        }
        if (gridWidget.getScroll_indicator_config() != null) {
            iEncodedSizeWithTag += ScrollIndicatorConfig.ADAPTER.encodedSizeWithTag(17, gridWidget.getScroll_indicator_config());
        }
        return gridWidget.getExplore_more() != null ? ExploreMoreCard.ADAPTER.encodedSizeWithTag(18, gridWidget.getExplore_more()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GridWidget gridWidget = (GridWidget) obj;
        Header header_ = gridWidget.getHeader_();
        Header headerRedact = header_ != null ? Header.ADAPTER.redact(header_) : null;
        Layout layout = gridWidget.getLayout();
        Layout layoutRedact = layout != null ? Layout.ADAPTER.redact(layout) : null;
        ImageInfoLayoutCard image_grid_cards = gridWidget.getImage_grid_cards();
        ImageInfoLayoutCard imageInfoLayoutCardRedact = image_grid_cards != null ? ImageInfoLayoutCard.ADAPTER.redact(image_grid_cards) : null;
        GridElements grid_elements = gridWidget.getGrid_elements();
        GridElements gridElementsRedact = grid_elements != null ? GridElements.ADAPTER.redact(grid_elements) : null;
        Footer footer = gridWidget.getFooter();
        Footer footerRedact = footer != null ? Footer.ADAPTER.redact(footer) : null;
        GridWidgetMeta meta = gridWidget.getMeta();
        GridWidgetMeta gridWidgetMetaRedact = meta != null ? GridWidgetMeta.ADAPTER.redact(meta) : null;
        Analytics analytics = gridWidget.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        AnimationConfig animation = gridWidget.getAnimation();
        AnimationConfig animationConfigRedact = animation != null ? AnimationConfig.ADAPTER.redact(animation) : null;
        ScrollAnchor scroll_anchor = gridWidget.getScroll_anchor();
        ScrollAnchor scrollAnchorRedact = scroll_anchor != null ? ScrollAnchor.ADAPTER.redact(scroll_anchor) : null;
        FrequencyCapping frequency_capping = gridWidget.getFrequency_capping();
        FrequencyCapping frequencyCappingRedact = frequency_capping != null ? FrequencyCapping.ADAPTER.redact(frequency_capping) : null;
        ScrollIndicatorConfig scroll_indicator_config = gridWidget.getScroll_indicator_config();
        ScrollIndicatorConfig scrollIndicatorConfigRedact = scroll_indicator_config != null ? ScrollIndicatorConfig.ADAPTER.redact(scroll_indicator_config) : null;
        ExploreMoreCard explore_more = gridWidget.getExplore_more();
        return GridWidget.a(gridWidget, headerRedact, layoutRedact, imageInfoLayoutCardRedact, null, gridElementsRedact, footerRedact, gridWidgetMetaRedact, analyticsRedact, animationConfigRedact, scrollAnchorRedact, frequencyCappingRedact, scrollIndicatorConfigRedact, explore_more != null ? ExploreMoreCard.ADAPTER.redact(explore_more) : null, ByteString.f88811d, 63496);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GridWidget gridWidget = (GridWidget) obj;
        reverseProtoWriter.writeBytes(gridWidget.unknownFields());
        ImageInfoLayoutCard.ADAPTER.encodeWithTag(reverseProtoWriter, 3, gridWidget.getImage_grid_cards());
        if (gridWidget.getExplore_more() != null) {
            ExploreMoreCard.ADAPTER.encodeWithTag(reverseProtoWriter, 18, gridWidget.getExplore_more());
        }
        if (gridWidget.getScroll_indicator_config() != null) {
            ScrollIndicatorConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 17, gridWidget.getScroll_indicator_config());
        }
        if (gridWidget.getDisable_entrance_animation()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 16, Boolean.valueOf(gridWidget.getDisable_entrance_animation()));
        }
        if (gridWidget.getShow_scroll_indicator()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 15, Boolean.valueOf(gridWidget.getShow_scroll_indicator()));
        }
        if (gridWidget.getShow_arrow()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 14, Boolean.valueOf(gridWidget.getShow_arrow()));
        }
        if (!Intrinsics.e(gridWidget.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, gridWidget.getEntity_type());
        }
        if (!Intrinsics.e(gridWidget.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, gridWidget.getEntity_id());
        }
        if (gridWidget.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(reverseProtoWriter, 11, gridWidget.getFrequency_capping());
        }
        if (gridWidget.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(reverseProtoWriter, 10, gridWidget.getScroll_anchor());
        }
        if (gridWidget.getAnimation() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 9, gridWidget.getAnimation());
        }
        if (gridWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 8, gridWidget.getAnalytics());
        }
        if (gridWidget.getMeta() != null) {
            GridWidgetMeta.ADAPTER.encodeWithTag(reverseProtoWriter, 7, gridWidget.getMeta());
        }
        if (gridWidget.getFooter() != null) {
            Footer.ADAPTER.encodeWithTag(reverseProtoWriter, 6, gridWidget.getFooter());
        }
        if (gridWidget.getGrid_elements() != null) {
            GridElements.ADAPTER.encodeWithTag(reverseProtoWriter, 5, gridWidget.getGrid_elements());
        }
        if (!Intrinsics.e(gridWidget.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, gridWidget.getId());
        }
        if (gridWidget.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(reverseProtoWriter, 2, gridWidget.getLayout());
        }
        if (gridWidget.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(reverseProtoWriter, 1, gridWidget.getHeader_());
        }
    }
}
