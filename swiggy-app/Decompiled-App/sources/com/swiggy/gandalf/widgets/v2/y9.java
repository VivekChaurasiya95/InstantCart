package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class y9 extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0034. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        String strDecode;
        long jBeginMessage = protoReader.beginMessage();
        String str = "";
        String strDecode2 = str;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        Cta ctaDecode = null;
        Header.HeaderStyle headerStyleDecode = null;
        Analytics analyticsDecode = null;
        Header.CollapseConfig collapseConfigDecode = null;
        Cta ctaDecode2 = null;
        Cta ctaDecode3 = null;
        MediaConfig mediaConfigDecode = null;
        Header.SectionIntro sectionIntroDecode = null;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        boolean zBooleanValue4 = false;
        String strDecode9 = strDecode8;
        String strDecode10 = strDecode9;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str2 = strDecode9;
            if (iNextTag == -1) {
                return new Header(str, str2, ctaDecode, strDecode10, headerStyleDecode, strDecode2, zBooleanValue, strDecode3, analyticsDecode, collapseConfigDecode, ctaDecode2, ctaDecode3, zBooleanValue2, zBooleanValue3, strDecode4, zBooleanValue4, strDecode5, strDecode6, strDecode7, mediaConfigDecode, sectionIntroDecode, strDecode8, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    strDecode9 = str2;
                    break;
                case 2:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    break;
                case 3:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 4:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 5:
                    headerStyleDecode = Header.HeaderStyle.ADAPTER.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 6:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 7:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 8:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 9:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 10:
                    collapseConfigDecode = Header.CollapseConfig.ADAPTER.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 11:
                    ctaDecode2 = Cta.ADAPTER.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 12:
                    ctaDecode3 = Cta.ADAPTER.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 13:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 14:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 15:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 16:
                    zBooleanValue4 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 17:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 18:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 20:
                    mediaConfigDecode = MediaConfig.ADAPTER.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 21:
                    sectionIntroDecode = Header.SectionIntro.ADAPTER.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 22:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode = str;
                    strDecode9 = str2;
                    break;
            }
            str = strDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Header header = (Header) obj;
        if (!Intrinsics.e(header.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, header.getTitle());
        }
        if (!Intrinsics.e(header.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, header.getSubtitle());
        }
        if (header.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, header.getAction());
        }
        if (!Intrinsics.e(header.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, header.getImage_id());
        }
        if (header.getHeader_styling() != null) {
            Header.HeaderStyle.ADAPTER.encodeWithTag(protoWriter, 5, header.getHeader_styling());
        }
        if (!Intrinsics.e(header.getLeading_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, header.getLeading_text());
        }
        if (header.getVisibility()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 7, Boolean.valueOf(header.getVisibility()));
        }
        if (!Intrinsics.e(header.getTooltip(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, header.getTooltip());
        }
        if (header.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 9, header.getAnalytics());
        }
        if (header.getCollapse_config() != null) {
            Header.CollapseConfig.ADAPTER.encodeWithTag(protoWriter, 10, header.getCollapse_config());
        }
        if (header.getSecondary_action() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 11, header.getSecondary_action());
        }
        if (header.getShare_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 12, header.getShare_cta());
        }
        if (header.getIs_back_navigation()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 13, Boolean.valueOf(header.getIs_back_navigation()));
        }
        if (header.getChevron_hidden()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 14, Boolean.valueOf(header.getChevron_hidden()));
        }
        if (!Intrinsics.e(header.getSubtitle_prefix_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 15, header.getSubtitle_prefix_icon());
        }
        if (header.getHide_header()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 16, Boolean.valueOf(header.getHide_header()));
        }
        if (!Intrinsics.e(header.getSubtitle_v2(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 17, header.getSubtitle_v2());
        }
        if (!Intrinsics.e(header.getHeader_icon_size(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 18, header.getHeader_icon_size());
        }
        if (!Intrinsics.e(header.getHeader_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 19, header.getHeader_icon_id());
        }
        if (header.getMedia_config() != null) {
            MediaConfig.ADAPTER.encodeWithTag(protoWriter, 20, header.getMedia_config());
        }
        if (header.getSection_intro() != null) {
            Header.SectionIntro.ADAPTER.encodeWithTag(protoWriter, 21, header.getSection_intro());
        }
        if (!Intrinsics.e(header.getSubtitle_suffix_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 22, header.getSubtitle_suffix_icon());
        }
        protoWriter.writeBytes(header.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Header header = (Header) obj;
        int iE = header.unknownFields().e();
        if (!Intrinsics.e(header.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, header.getTitle());
        }
        if (!Intrinsics.e(header.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, header.getSubtitle());
        }
        if (header.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(3, header.getAction());
        }
        if (!Intrinsics.e(header.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, header.getImage_id());
        }
        if (header.getHeader_styling() != null) {
            iE += Header.HeaderStyle.ADAPTER.encodedSizeWithTag(5, header.getHeader_styling());
        }
        if (!Intrinsics.e(header.getLeading_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, header.getLeading_text());
        }
        if (header.getVisibility()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(7, Boolean.valueOf(header.getVisibility()));
        }
        if (!Intrinsics.e(header.getTooltip(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, header.getTooltip());
        }
        if (header.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(9, header.getAnalytics());
        }
        if (header.getCollapse_config() != null) {
            iE += Header.CollapseConfig.ADAPTER.encodedSizeWithTag(10, header.getCollapse_config());
        }
        if (header.getSecondary_action() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(11, header.getSecondary_action());
        }
        if (header.getShare_cta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(12, header.getShare_cta());
        }
        if (header.getIs_back_navigation()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(13, Boolean.valueOf(header.getIs_back_navigation()));
        }
        if (header.getChevron_hidden()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(14, Boolean.valueOf(header.getChevron_hidden()));
        }
        if (!Intrinsics.e(header.getSubtitle_prefix_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(15, header.getSubtitle_prefix_icon());
        }
        if (header.getHide_header()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(16, Boolean.valueOf(header.getHide_header()));
        }
        if (!Intrinsics.e(header.getSubtitle_v2(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(17, header.getSubtitle_v2());
        }
        if (!Intrinsics.e(header.getHeader_icon_size(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(18, header.getHeader_icon_size());
        }
        if (!Intrinsics.e(header.getHeader_icon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(19, header.getHeader_icon_id());
        }
        if (header.getMedia_config() != null) {
            iE += MediaConfig.ADAPTER.encodedSizeWithTag(20, header.getMedia_config());
        }
        if (header.getSection_intro() != null) {
            iE += Header.SectionIntro.ADAPTER.encodedSizeWithTag(21, header.getSection_intro());
        }
        return !Intrinsics.e(header.getSubtitle_suffix_icon(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(22, header.getSubtitle_suffix_icon()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Header header = (Header) obj;
        Cta action = header.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        Header.HeaderStyle header_styling = header.getHeader_styling();
        Header.HeaderStyle headerStyleRedact = header_styling != null ? Header.HeaderStyle.ADAPTER.redact(header_styling) : null;
        Analytics analytics = header.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        Header.CollapseConfig collapse_config = header.getCollapse_config();
        Header.CollapseConfig collapseConfigRedact = collapse_config != null ? Header.CollapseConfig.ADAPTER.redact(collapse_config) : null;
        Cta secondary_action = header.getSecondary_action();
        Cta ctaRedact2 = secondary_action != null ? Cta.ADAPTER.redact(secondary_action) : null;
        Cta share_cta = header.getShare_cta();
        Cta ctaRedact3 = share_cta != null ? Cta.ADAPTER.redact(share_cta) : null;
        MediaConfig media_config = header.getMedia_config();
        MediaConfig mediaConfigRedact = media_config != null ? MediaConfig.ADAPTER.redact(media_config) : null;
        Header.SectionIntro section_intro = header.getSection_intro();
        return Header.a(header, ctaRedact, headerStyleRedact, analyticsRedact, collapseConfigRedact, ctaRedact2, ctaRedact3, mediaConfigRedact, section_intro != null ? Header.SectionIntro.ADAPTER.redact(section_intro) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Header header = (Header) obj;
        reverseProtoWriter.writeBytes(header.unknownFields());
        if (!Intrinsics.e(header.getSubtitle_suffix_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 22, header.getSubtitle_suffix_icon());
        }
        if (header.getSection_intro() != null) {
            Header.SectionIntro.ADAPTER.encodeWithTag(reverseProtoWriter, 21, header.getSection_intro());
        }
        if (header.getMedia_config() != null) {
            MediaConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 20, header.getMedia_config());
        }
        if (!Intrinsics.e(header.getHeader_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 19, header.getHeader_icon_id());
        }
        if (!Intrinsics.e(header.getHeader_icon_size(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 18, header.getHeader_icon_size());
        }
        if (!Intrinsics.e(header.getSubtitle_v2(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 17, header.getSubtitle_v2());
        }
        if (header.getHide_header()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 16, Boolean.valueOf(header.getHide_header()));
        }
        if (!Intrinsics.e(header.getSubtitle_prefix_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 15, header.getSubtitle_prefix_icon());
        }
        if (header.getChevron_hidden()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 14, Boolean.valueOf(header.getChevron_hidden()));
        }
        if (header.getIs_back_navigation()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 13, Boolean.valueOf(header.getIs_back_navigation()));
        }
        if (header.getShare_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 12, header.getShare_cta());
        }
        if (header.getSecondary_action() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 11, header.getSecondary_action());
        }
        if (header.getCollapse_config() != null) {
            Header.CollapseConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 10, header.getCollapse_config());
        }
        if (header.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 9, header.getAnalytics());
        }
        if (!Intrinsics.e(header.getTooltip(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, header.getTooltip());
        }
        if (header.getVisibility()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 7, Boolean.valueOf(header.getVisibility()));
        }
        if (!Intrinsics.e(header.getLeading_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, header.getLeading_text());
        }
        if (header.getHeader_styling() != null) {
            Header.HeaderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 5, header.getHeader_styling());
        }
        if (!Intrinsics.e(header.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, header.getImage_id());
        }
        if (header.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, header.getAction());
        }
        if (!Intrinsics.e(header.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, header.getSubtitle());
        }
        if (Intrinsics.e(header.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, header.getTitle());
    }
}
