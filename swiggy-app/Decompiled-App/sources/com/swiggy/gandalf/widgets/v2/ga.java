package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ga extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        HeaderText headerTextDecode = null;
        Cta ctaDecode = null;
        CtaStyle ctaStyleDecode = null;
        PopupInfo popupInfoDecode = null;
        HeaderWidget.Icon iconDecode = null;
        HeaderWidget.Icon iconDecode2 = null;
        HeaderIcon headerIconDecode = null;
        FrequencyCappingInfo frequencyCappingInfoDecode = null;
        Padding paddingDecode = null;
        HeaderIcon headerIconDecode2 = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str = strDecode;
            if (iNextTag == -1) {
                return new HeaderWidget(str, headerTextDecode, ctaDecode, ctaStyleDecode, popupInfoDecode, iconDecode, iconDecode2, headerIconDecode, frequencyCappingInfoDecode, paddingDecode, strDecode2, headerIconDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 2:
                    headerTextDecode = HeaderText.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    ctaStyleDecode = CtaStyle.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    popupInfoDecode = PopupInfo.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    iconDecode = HeaderWidget.Icon.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    iconDecode2 = HeaderWidget.Icon.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    headerIconDecode = HeaderIcon.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    frequencyCappingInfoDecode = FrequencyCappingInfo.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    paddingDecode = Padding.ADAPTER.decode(protoReader);
                    break;
                case 11:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 12:
                    headerIconDecode2 = HeaderIcon.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            strDecode = str;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        HeaderWidget headerWidget = (HeaderWidget) obj;
        if (!Intrinsics.e(headerWidget.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, headerWidget.getBackground_color());
        }
        if (headerWidget.getHeader_text() != null) {
            HeaderText.ADAPTER.encodeWithTag(protoWriter, 2, headerWidget.getHeader_text());
        }
        if (headerWidget.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, headerWidget.getCta());
        }
        if (headerWidget.getCta_style() != null) {
            CtaStyle.ADAPTER.encodeWithTag(protoWriter, 4, headerWidget.getCta_style());
        }
        if (headerWidget.getPopup_info() != null) {
            PopupInfo.ADAPTER.encodeWithTag(protoWriter, 5, headerWidget.getPopup_info());
        }
        if (headerWidget.getLeft_icon() != null) {
            HeaderWidget.Icon.ADAPTER.encodeWithTag(protoWriter, 6, headerWidget.getLeft_icon());
        }
        if (headerWidget.getRight_icon() != null) {
            HeaderWidget.Icon.ADAPTER.encodeWithTag(protoWriter, 7, headerWidget.getRight_icon());
        }
        if (headerWidget.getHeader_icon() != null) {
            HeaderIcon.ADAPTER.encodeWithTag(protoWriter, 8, headerWidget.getHeader_icon());
        }
        if (headerWidget.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(protoWriter, 9, headerWidget.getFrequency_capping_info());
        }
        if (headerWidget.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 10, headerWidget.getPadding());
        }
        if (!Intrinsics.e(headerWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, headerWidget.getWidget_id());
        }
        if (headerWidget.getSub_header_icon() != null) {
            HeaderIcon.ADAPTER.encodeWithTag(protoWriter, 12, headerWidget.getSub_header_icon());
        }
        protoWriter.writeBytes(headerWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        HeaderWidget headerWidget = (HeaderWidget) obj;
        int iE = headerWidget.unknownFields().e();
        if (!Intrinsics.e(headerWidget.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, headerWidget.getBackground_color());
        }
        if (headerWidget.getHeader_text() != null) {
            iE += HeaderText.ADAPTER.encodedSizeWithTag(2, headerWidget.getHeader_text());
        }
        if (headerWidget.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(3, headerWidget.getCta());
        }
        if (headerWidget.getCta_style() != null) {
            iE += CtaStyle.ADAPTER.encodedSizeWithTag(4, headerWidget.getCta_style());
        }
        if (headerWidget.getPopup_info() != null) {
            iE += PopupInfo.ADAPTER.encodedSizeWithTag(5, headerWidget.getPopup_info());
        }
        if (headerWidget.getLeft_icon() != null) {
            iE += HeaderWidget.Icon.ADAPTER.encodedSizeWithTag(6, headerWidget.getLeft_icon());
        }
        if (headerWidget.getRight_icon() != null) {
            iE += HeaderWidget.Icon.ADAPTER.encodedSizeWithTag(7, headerWidget.getRight_icon());
        }
        if (headerWidget.getHeader_icon() != null) {
            iE += HeaderIcon.ADAPTER.encodedSizeWithTag(8, headerWidget.getHeader_icon());
        }
        if (headerWidget.getFrequency_capping_info() != null) {
            iE += FrequencyCappingInfo.ADAPTER.encodedSizeWithTag(9, headerWidget.getFrequency_capping_info());
        }
        if (headerWidget.getPadding() != null) {
            iE += Padding.ADAPTER.encodedSizeWithTag(10, headerWidget.getPadding());
        }
        if (!Intrinsics.e(headerWidget.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, headerWidget.getWidget_id());
        }
        return headerWidget.getSub_header_icon() != null ? HeaderIcon.ADAPTER.encodedSizeWithTag(12, headerWidget.getSub_header_icon()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        HeaderWidget headerWidget = (HeaderWidget) obj;
        HeaderText header_text = headerWidget.getHeader_text();
        HeaderText headerTextRedact = header_text != null ? HeaderText.ADAPTER.redact(header_text) : null;
        Cta cta = headerWidget.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        CtaStyle cta_style = headerWidget.getCta_style();
        CtaStyle ctaStyleRedact = cta_style != null ? CtaStyle.ADAPTER.redact(cta_style) : null;
        PopupInfo popup_info = headerWidget.getPopup_info();
        PopupInfo popupInfoRedact = popup_info != null ? PopupInfo.ADAPTER.redact(popup_info) : null;
        HeaderWidget.Icon left_icon = headerWidget.getLeft_icon();
        HeaderWidget.Icon iconRedact = left_icon != null ? HeaderWidget.Icon.ADAPTER.redact(left_icon) : null;
        HeaderWidget.Icon right_icon = headerWidget.getRight_icon();
        HeaderWidget.Icon iconRedact2 = right_icon != null ? HeaderWidget.Icon.ADAPTER.redact(right_icon) : null;
        HeaderIcon header_icon = headerWidget.getHeader_icon();
        HeaderIcon headerIconRedact = header_icon != null ? HeaderIcon.ADAPTER.redact(header_icon) : null;
        FrequencyCappingInfo frequency_capping_info = headerWidget.getFrequency_capping_info();
        FrequencyCappingInfo frequencyCappingInfoRedact = frequency_capping_info != null ? FrequencyCappingInfo.ADAPTER.redact(frequency_capping_info) : null;
        Padding padding = headerWidget.getPadding();
        Padding paddingRedact = padding != null ? Padding.ADAPTER.redact(padding) : null;
        HeaderIcon sub_header_icon = headerWidget.getSub_header_icon();
        return HeaderWidget.a(headerWidget, headerTextRedact, ctaRedact, ctaStyleRedact, popupInfoRedact, iconRedact, iconRedact2, headerIconRedact, frequencyCappingInfoRedact, paddingRedact, sub_header_icon != null ? HeaderIcon.ADAPTER.redact(sub_header_icon) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        HeaderWidget headerWidget = (HeaderWidget) obj;
        reverseProtoWriter.writeBytes(headerWidget.unknownFields());
        if (headerWidget.getSub_header_icon() != null) {
            HeaderIcon.ADAPTER.encodeWithTag(reverseProtoWriter, 12, headerWidget.getSub_header_icon());
        }
        if (!Intrinsics.e(headerWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, headerWidget.getWidget_id());
        }
        if (headerWidget.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 10, headerWidget.getPadding());
        }
        if (headerWidget.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 9, headerWidget.getFrequency_capping_info());
        }
        if (headerWidget.getHeader_icon() != null) {
            HeaderIcon.ADAPTER.encodeWithTag(reverseProtoWriter, 8, headerWidget.getHeader_icon());
        }
        if (headerWidget.getRight_icon() != null) {
            HeaderWidget.Icon.ADAPTER.encodeWithTag(reverseProtoWriter, 7, headerWidget.getRight_icon());
        }
        if (headerWidget.getLeft_icon() != null) {
            HeaderWidget.Icon.ADAPTER.encodeWithTag(reverseProtoWriter, 6, headerWidget.getLeft_icon());
        }
        if (headerWidget.getPopup_info() != null) {
            PopupInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 5, headerWidget.getPopup_info());
        }
        if (headerWidget.getCta_style() != null) {
            CtaStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, headerWidget.getCta_style());
        }
        if (headerWidget.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, headerWidget.getCta());
        }
        if (headerWidget.getHeader_text() != null) {
            HeaderText.ADAPTER.encodeWithTag(reverseProtoWriter, 2, headerWidget.getHeader_text());
        }
        if (Intrinsics.e(headerWidget.getBackground_color(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, headerWidget.getBackground_color());
    }
}
