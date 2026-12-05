package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BorderStyle;
import com.swiggy.gandalf.widgets.v2.Footer;
import com.swiggy.gandalf.widgets.v2.GradientStyle;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.ScrollAnchor;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class t extends ProtoAdapter {
    /* JADX WARN: Code duplicated, block: B:24:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x002c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0034 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x005d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0023 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x0020  */
    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0020. Please report as an issue. */
    /* JADX WARN: Switch 'out' block B:4:0x0019 for B:6:0x0020 already processed. Defaulting to fallback option. */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:30:0x003c
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.squareup.wire.ProtoAdapter
    public final java.lang.Object decode(com.squareup.wire.ProtoReader r18) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swiggy.presentation.dinersone.v1.t.decode(com.squareup.wire.ProtoReader):java.lang.Object");
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DealAndOfferInfo dealAndOfferInfo = (DealAndOfferInfo) obj;
        DayWiseOfferInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, dealAndOfferInfo.getDay_wise_offer_info());
        if (!Intrinsics.e(dealAndOfferInfo.getAuto_scroll_identifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dealAndOfferInfo.getAuto_scroll_identifier());
        }
        if (dealAndOfferInfo.getGradient_style() != null) {
            GradientStyle.ADAPTER.encodeWithTag(protoWriter, 3, dealAndOfferInfo.getGradient_style());
        }
        if (dealAndOfferInfo.getHeader_style() != null) {
            Header.HeaderStyle.ADAPTER.encodeWithTag(protoWriter, 4, dealAndOfferInfo.getHeader_style());
        }
        if (dealAndOfferInfo.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 5, dealAndOfferInfo.getPadding());
        }
        if (dealAndOfferInfo.getBorder_style() != null) {
            BorderStyle.ADAPTER.encodeWithTag(protoWriter, 6, dealAndOfferInfo.getBorder_style());
        }
        if (!Intrinsics.e(dealAndOfferInfo.getType(), DealAndOfferInfo.DealAndOfferInfoType.DEAL_AND_OFFER_INFO_TYPE_INVALID.INSTANCE)) {
            DealAndOfferInfo.DealAndOfferInfoType.ADAPTER.encodeWithTag(protoWriter, 7, dealAndOfferInfo.getType());
        }
        if (dealAndOfferInfo.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(protoWriter, 8, dealAndOfferInfo.getScroll_anchor());
        }
        if (dealAndOfferInfo.getFooter() != null) {
            Footer.ADAPTER.encodeWithTag(protoWriter, 9, dealAndOfferInfo.getFooter());
        }
        if (dealAndOfferInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 10, dealAndOfferInfo.getAnalytics());
        }
        protoWriter.writeBytes(dealAndOfferInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DealAndOfferInfo dealAndOfferInfo = (DealAndOfferInfo) obj;
        int iEncodedSizeWithTag = DayWiseOfferInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, dealAndOfferInfo.getDay_wise_offer_info()) + dealAndOfferInfo.unknownFields().e();
        if (!Intrinsics.e(dealAndOfferInfo.getAuto_scroll_identifier(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(2, dealAndOfferInfo.getAuto_scroll_identifier());
        }
        if (dealAndOfferInfo.getGradient_style() != null) {
            iEncodedSizeWithTag += GradientStyle.ADAPTER.encodedSizeWithTag(3, dealAndOfferInfo.getGradient_style());
        }
        if (dealAndOfferInfo.getHeader_style() != null) {
            iEncodedSizeWithTag += Header.HeaderStyle.ADAPTER.encodedSizeWithTag(4, dealAndOfferInfo.getHeader_style());
        }
        if (dealAndOfferInfo.getPadding() != null) {
            iEncodedSizeWithTag += Padding.ADAPTER.encodedSizeWithTag(5, dealAndOfferInfo.getPadding());
        }
        if (dealAndOfferInfo.getBorder_style() != null) {
            iEncodedSizeWithTag += BorderStyle.ADAPTER.encodedSizeWithTag(6, dealAndOfferInfo.getBorder_style());
        }
        if (!Intrinsics.e(dealAndOfferInfo.getType(), DealAndOfferInfo.DealAndOfferInfoType.DEAL_AND_OFFER_INFO_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += DealAndOfferInfo.DealAndOfferInfoType.ADAPTER.encodedSizeWithTag(7, dealAndOfferInfo.getType());
        }
        if (dealAndOfferInfo.getScroll_anchor() != null) {
            iEncodedSizeWithTag += ScrollAnchor.ADAPTER.encodedSizeWithTag(8, dealAndOfferInfo.getScroll_anchor());
        }
        if (dealAndOfferInfo.getFooter() != null) {
            iEncodedSizeWithTag += Footer.ADAPTER.encodedSizeWithTag(9, dealAndOfferInfo.getFooter());
        }
        return dealAndOfferInfo.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(10, dealAndOfferInfo.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DealAndOfferInfo dealAndOfferInfo = (DealAndOfferInfo) obj;
        List listM256redactElements = Internal.m256redactElements(dealAndOfferInfo.getDay_wise_offer_info(), DayWiseOfferInfo.ADAPTER);
        GradientStyle gradient_style = dealAndOfferInfo.getGradient_style();
        GradientStyle gradientStyleRedact = gradient_style != null ? GradientStyle.ADAPTER.redact(gradient_style) : null;
        Header.HeaderStyle header_style = dealAndOfferInfo.getHeader_style();
        Header.HeaderStyle headerStyleRedact = header_style != null ? Header.HeaderStyle.ADAPTER.redact(header_style) : null;
        Padding padding = dealAndOfferInfo.getPadding();
        Padding paddingRedact = padding != null ? Padding.ADAPTER.redact(padding) : null;
        BorderStyle border_style = dealAndOfferInfo.getBorder_style();
        BorderStyle borderStyleRedact = border_style != null ? BorderStyle.ADAPTER.redact(border_style) : null;
        ScrollAnchor scroll_anchor = dealAndOfferInfo.getScroll_anchor();
        ScrollAnchor scrollAnchorRedact = scroll_anchor != null ? ScrollAnchor.ADAPTER.redact(scroll_anchor) : null;
        Footer footer = dealAndOfferInfo.getFooter();
        Footer footerRedact = footer != null ? Footer.ADAPTER.redact(footer) : null;
        Analytics analytics = dealAndOfferInfo.getAnalytics();
        return DealAndOfferInfo.a(dealAndOfferInfo, listM256redactElements, gradientStyleRedact, headerStyleRedact, paddingRedact, borderStyleRedact, scrollAnchorRedact, footerRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DealAndOfferInfo dealAndOfferInfo = (DealAndOfferInfo) obj;
        reverseProtoWriter.writeBytes(dealAndOfferInfo.unknownFields());
        if (dealAndOfferInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 10, dealAndOfferInfo.getAnalytics());
        }
        if (dealAndOfferInfo.getFooter() != null) {
            Footer.ADAPTER.encodeWithTag(reverseProtoWriter, 9, dealAndOfferInfo.getFooter());
        }
        if (dealAndOfferInfo.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(reverseProtoWriter, 8, dealAndOfferInfo.getScroll_anchor());
        }
        if (!Intrinsics.e(dealAndOfferInfo.getType(), DealAndOfferInfo.DealAndOfferInfoType.DEAL_AND_OFFER_INFO_TYPE_INVALID.INSTANCE)) {
            DealAndOfferInfo.DealAndOfferInfoType.ADAPTER.encodeWithTag(reverseProtoWriter, 7, dealAndOfferInfo.getType());
        }
        if (dealAndOfferInfo.getBorder_style() != null) {
            BorderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 6, dealAndOfferInfo.getBorder_style());
        }
        if (dealAndOfferInfo.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 5, dealAndOfferInfo.getPadding());
        }
        if (dealAndOfferInfo.getHeader_style() != null) {
            Header.HeaderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, dealAndOfferInfo.getHeader_style());
        }
        if (dealAndOfferInfo.getGradient_style() != null) {
            GradientStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, dealAndOfferInfo.getGradient_style());
        }
        if (!Intrinsics.e(dealAndOfferInfo.getAuto_scroll_identifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, dealAndOfferInfo.getAuto_scroll_identifier());
        }
        DayWiseOfferInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, dealAndOfferInfo.getDay_wise_offer_info());
    }
}
