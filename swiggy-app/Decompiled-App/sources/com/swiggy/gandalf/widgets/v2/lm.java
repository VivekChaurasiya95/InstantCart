package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class lm extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f26830a;

    public lm(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.gandalf.widgets.v2.StatusCard", syntax, (Object) null, "swiggy/gandalf/widgets/v2/status_card.proto");
        this.f26830a = LazyKt.lazy(new com.swiggy.android.dw.schema.properties.a8(27));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        StatusCard.StatusPill statusPillDecode = null;
        StatusCard.LoaderCard loaderCardDecode = null;
        StatusCard.TwoCTACard twoCTACardDecode = null;
        StatusCard.ChestOfDrawerCard chestOfDrawerCardDecode = null;
        Padding paddingDecode = null;
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfoDecode = null;
        String strDecode = null;
        Analytics analyticsDecode = null;
        StatusCard.CollapsedStateHeaderSection collapsedStateHeaderSectionDecode = null;
        StatusCard.TwoTextCard twoTextCardDecode = null;
        StatusCard.HeaderSection headerSectionDecode = null;
        String strDecode2 = "";
        StatusCard.CoreSection coreSectionDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            StatusCard.CoreSection coreSection = coreSectionDecode;
            if (iNextTag == -1) {
                return new StatusCard(headerSectionDecode, coreSection, statusPillDecode, loaderCardDecode, twoCTACardDecode, chestOfDrawerCardDecode, strDecode2, paddingDecode, lotteCardInfoDecode, strDecode, analyticsDecode, linkedHashMap, collapsedStateHeaderSectionDecode, twoTextCardDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    headerSectionDecode = StatusCard.HeaderSection.ADAPTER.decode(protoReader);
                    coreSectionDecode = coreSection;
                    break;
                case 2:
                    coreSectionDecode = StatusCard.CoreSection.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    statusPillDecode = StatusCard.StatusPill.ADAPTER.decode(protoReader);
                    coreSectionDecode = coreSection;
                    break;
                case 4:
                    loaderCardDecode = StatusCard.LoaderCard.ADAPTER.decode(protoReader);
                    coreSectionDecode = coreSection;
                    break;
                case 5:
                    twoCTACardDecode = StatusCard.TwoCTACard.ADAPTER.decode(protoReader);
                    coreSectionDecode = coreSection;
                    break;
                case 6:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    coreSectionDecode = coreSection;
                    break;
                case 7:
                    paddingDecode = Padding.ADAPTER.decode(protoReader);
                    coreSectionDecode = coreSection;
                    break;
                case 8:
                    lotteCardInfoDecode = LotteInfoLayoutCard.LotteCardInfo.ADAPTER.decode(protoReader);
                    coreSectionDecode = coreSection;
                    break;
                case 9:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    coreSectionDecode = coreSection;
                    break;
                case 10:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    coreSectionDecode = coreSection;
                    break;
                case 11:
                    linkedHashMap.putAll((Map) ((ProtoAdapter) this.f26830a.getF87262a()).decode(protoReader));
                    coreSectionDecode = coreSection;
                    break;
                case 12:
                    collapsedStateHeaderSectionDecode = StatusCard.CollapsedStateHeaderSection.ADAPTER.decode(protoReader);
                    coreSectionDecode = coreSection;
                    break;
                case 13:
                    chestOfDrawerCardDecode = StatusCard.ChestOfDrawerCard.ADAPTER.decode(protoReader);
                    coreSectionDecode = coreSection;
                    break;
                case 14:
                    twoTextCardDecode = StatusCard.TwoTextCard.ADAPTER.decode(protoReader);
                    coreSectionDecode = coreSection;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    coreSectionDecode = coreSection;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StatusCard statusCard = (StatusCard) obj;
        if (statusCard.getHeader_section() != null) {
            StatusCard.HeaderSection.ADAPTER.encodeWithTag(protoWriter, 1, statusCard.getHeader_section());
        }
        if (statusCard.getCore_section() != null) {
            StatusCard.CoreSection.ADAPTER.encodeWithTag(protoWriter, 2, statusCard.getCore_section());
        }
        if (statusCard.getStatus_pill() != null) {
            StatusCard.StatusPill.ADAPTER.encodeWithTag(protoWriter, 3, statusCard.getStatus_pill());
        }
        if (!Intrinsics.e(statusCard.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, statusCard.getId());
        }
        if (statusCard.getWidget_padding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 7, statusCard.getWidget_padding());
        }
        if (statusCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 10, statusCard.getAnalytics());
        }
        ((ProtoAdapter) this.f26830a.getF87262a()).encodeWithTag(protoWriter, 11, statusCard.getMeta());
        if (statusCard.getCollapsed_state_header_section() != null) {
            StatusCard.CollapsedStateHeaderSection.ADAPTER.encodeWithTag(protoWriter, 12, statusCard.getCollapsed_state_header_section());
        }
        if (statusCard.getTwo_text_card() != null) {
            StatusCard.TwoTextCard.ADAPTER.encodeWithTag(protoWriter, 14, statusCard.getTwo_text_card());
        }
        StatusCard.LoaderCard.ADAPTER.encodeWithTag(protoWriter, 4, statusCard.getLoader_card());
        StatusCard.TwoCTACard.ADAPTER.encodeWithTag(protoWriter, 5, statusCard.getTwo_cta_card());
        StatusCard.ChestOfDrawerCard.ADAPTER.encodeWithTag(protoWriter, 13, statusCard.getChest_of_drawer_card());
        LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodeWithTag(protoWriter, 8, statusCard.getLottie_info());
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, statusCard.getImage_id());
        protoWriter.writeBytes(statusCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StatusCard statusCard = (StatusCard) obj;
        int iE = statusCard.unknownFields().e();
        if (statusCard.getHeader_section() != null) {
            iE += StatusCard.HeaderSection.ADAPTER.encodedSizeWithTag(1, statusCard.getHeader_section());
        }
        if (statusCard.getCore_section() != null) {
            iE += StatusCard.CoreSection.ADAPTER.encodedSizeWithTag(2, statusCard.getCore_section());
        }
        if (statusCard.getStatus_pill() != null) {
            iE += StatusCard.StatusPill.ADAPTER.encodedSizeWithTag(3, statusCard.getStatus_pill());
        }
        int iEncodedSizeWithTag = StatusCard.ChestOfDrawerCard.ADAPTER.encodedSizeWithTag(13, statusCard.getChest_of_drawer_card()) + StatusCard.TwoCTACard.ADAPTER.encodedSizeWithTag(5, statusCard.getTwo_cta_card()) + StatusCard.LoaderCard.ADAPTER.encodedSizeWithTag(4, statusCard.getLoader_card()) + iE;
        if (!Intrinsics.e(statusCard.getId(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(6, statusCard.getId());
        }
        if (statusCard.getWidget_padding() != null) {
            iEncodedSizeWithTag += Padding.ADAPTER.encodedSizeWithTag(7, statusCard.getWidget_padding());
        }
        int iEncodedSizeWithTag2 = ProtoAdapter.STRING.encodedSizeWithTag(9, statusCard.getImage_id()) + LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodedSizeWithTag(8, statusCard.getLottie_info()) + iEncodedSizeWithTag;
        if (statusCard.getAnalytics() != null) {
            iEncodedSizeWithTag2 += Analytics.ADAPTER.encodedSizeWithTag(10, statusCard.getAnalytics());
        }
        int iEncodedSizeWithTag3 = ((ProtoAdapter) this.f26830a.getF87262a()).encodedSizeWithTag(11, statusCard.getMeta()) + iEncodedSizeWithTag2;
        if (statusCard.getCollapsed_state_header_section() != null) {
            iEncodedSizeWithTag3 += StatusCard.CollapsedStateHeaderSection.ADAPTER.encodedSizeWithTag(12, statusCard.getCollapsed_state_header_section());
        }
        return statusCard.getTwo_text_card() != null ? StatusCard.TwoTextCard.ADAPTER.encodedSizeWithTag(14, statusCard.getTwo_text_card()) + iEncodedSizeWithTag3 : iEncodedSizeWithTag3;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StatusCard statusCard = (StatusCard) obj;
        StatusCard.HeaderSection header_section = statusCard.getHeader_section();
        StatusCard.HeaderSection headerSectionRedact = header_section != null ? StatusCard.HeaderSection.ADAPTER.redact(header_section) : null;
        StatusCard.CoreSection core_section = statusCard.getCore_section();
        StatusCard.CoreSection coreSectionRedact = core_section != null ? StatusCard.CoreSection.ADAPTER.redact(core_section) : null;
        StatusCard.StatusPill status_pill = statusCard.getStatus_pill();
        StatusCard.StatusPill statusPillRedact = status_pill != null ? StatusCard.StatusPill.ADAPTER.redact(status_pill) : null;
        StatusCard.LoaderCard loader_card = statusCard.getLoader_card();
        StatusCard.LoaderCard loaderCardRedact = loader_card != null ? StatusCard.LoaderCard.ADAPTER.redact(loader_card) : null;
        StatusCard.TwoCTACard two_cta_card = statusCard.getTwo_cta_card();
        StatusCard.TwoCTACard twoCTACardRedact = two_cta_card != null ? StatusCard.TwoCTACard.ADAPTER.redact(two_cta_card) : null;
        StatusCard.ChestOfDrawerCard chest_of_drawer_card = statusCard.getChest_of_drawer_card();
        StatusCard.ChestOfDrawerCard chestOfDrawerCardRedact = chest_of_drawer_card != null ? StatusCard.ChestOfDrawerCard.ADAPTER.redact(chest_of_drawer_card) : null;
        Padding widget_padding = statusCard.getWidget_padding();
        Padding paddingRedact = widget_padding != null ? Padding.ADAPTER.redact(widget_padding) : null;
        LotteInfoLayoutCard.LotteCardInfo lottie_info = statusCard.getLottie_info();
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfoRedact = lottie_info != null ? LotteInfoLayoutCard.LotteCardInfo.ADAPTER.redact(lottie_info) : null;
        Analytics analytics = statusCard.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        StatusCard.CollapsedStateHeaderSection collapsed_state_header_section = statusCard.getCollapsed_state_header_section();
        StatusCard.CollapsedStateHeaderSection collapsedStateHeaderSectionRedact = collapsed_state_header_section != null ? StatusCard.CollapsedStateHeaderSection.ADAPTER.redact(collapsed_state_header_section) : null;
        StatusCard.TwoTextCard two_text_card = statusCard.getTwo_text_card();
        return StatusCard.a(statusCard, headerSectionRedact, coreSectionRedact, statusPillRedact, loaderCardRedact, twoCTACardRedact, chestOfDrawerCardRedact, paddingRedact, lotteCardInfoRedact, analyticsRedact, collapsedStateHeaderSectionRedact, two_text_card != null ? StatusCard.TwoTextCard.ADAPTER.redact(two_text_card) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StatusCard statusCard = (StatusCard) obj;
        reverseProtoWriter.writeBytes(statusCard.unknownFields());
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(reverseProtoWriter, 9, statusCard.getImage_id());
        LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 8, statusCard.getLottie_info());
        StatusCard.ChestOfDrawerCard.ADAPTER.encodeWithTag(reverseProtoWriter, 13, statusCard.getChest_of_drawer_card());
        StatusCard.TwoCTACard.ADAPTER.encodeWithTag(reverseProtoWriter, 5, statusCard.getTwo_cta_card());
        StatusCard.LoaderCard.ADAPTER.encodeWithTag(reverseProtoWriter, 4, statusCard.getLoader_card());
        if (statusCard.getTwo_text_card() != null) {
            StatusCard.TwoTextCard.ADAPTER.encodeWithTag(reverseProtoWriter, 14, statusCard.getTwo_text_card());
        }
        if (statusCard.getCollapsed_state_header_section() != null) {
            StatusCard.CollapsedStateHeaderSection.ADAPTER.encodeWithTag(reverseProtoWriter, 12, statusCard.getCollapsed_state_header_section());
        }
        ((ProtoAdapter) this.f26830a.getF87262a()).encodeWithTag(reverseProtoWriter, 11, statusCard.getMeta());
        if (statusCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 10, statusCard.getAnalytics());
        }
        if (statusCard.getWidget_padding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 7, statusCard.getWidget_padding());
        }
        if (!Intrinsics.e(statusCard.getId(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 6, statusCard.getId());
        }
        if (statusCard.getStatus_pill() != null) {
            StatusCard.StatusPill.ADAPTER.encodeWithTag(reverseProtoWriter, 3, statusCard.getStatus_pill());
        }
        if (statusCard.getCore_section() != null) {
            StatusCard.CoreSection.ADAPTER.encodeWithTag(reverseProtoWriter, 2, statusCard.getCore_section());
        }
        if (statusCard.getHeader_section() != null) {
            StatusCard.HeaderSection.ADAPTER.encodeWithTag(reverseProtoWriter, 1, statusCard.getHeader_section());
        }
    }
}
