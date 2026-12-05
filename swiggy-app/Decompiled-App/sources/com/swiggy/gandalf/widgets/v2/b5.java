package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextBoxV2 textBoxV2Decode = null;
        SuperButton superButtonDecode = null;
        BorderAnimationConfig borderAnimationConfigDecode = null;
        CriticalCommsWidget.OverlaySection overlaySectionDecode = null;
        Padding paddingDecode = null;
        CriticalCommsWidget.FooterSection footerSectionDecode = null;
        Analytics analyticsDecode = null;
        String strDecode = "";
        SuperButton superButtonDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CriticalCommsWidget(textBoxV2Decode, strDecode, superButtonDecode2, superButtonDecode, borderAnimationConfigDecode, overlaySectionDecode, paddingDecode, footerSectionDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    textBoxV2Decode = TextBoxV2.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    superButtonDecode2 = SuperButton.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    superButtonDecode = SuperButton.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    borderAnimationConfigDecode = BorderAnimationConfig.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    overlaySectionDecode = CriticalCommsWidget.OverlaySection.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    paddingDecode = Padding.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    footerSectionDecode = CriticalCommsWidget.FooterSection.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CriticalCommsWidget criticalCommsWidget = (CriticalCommsWidget) obj;
        if (criticalCommsWidget.getText_info() != null) {
            TextBoxV2.ADAPTER.encodeWithTag(protoWriter, 1, criticalCommsWidget.getText_info());
        }
        if (!Intrinsics.e(criticalCommsWidget.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, criticalCommsWidget.getImage_id());
        }
        if (criticalCommsWidget.getPrimary_button() != null) {
            SuperButton.ADAPTER.encodeWithTag(protoWriter, 3, criticalCommsWidget.getPrimary_button());
        }
        if (criticalCommsWidget.getSecondary_button() != null) {
            SuperButton.ADAPTER.encodeWithTag(protoWriter, 4, criticalCommsWidget.getSecondary_button());
        }
        if (criticalCommsWidget.getBorder_animation() != null) {
            BorderAnimationConfig.ADAPTER.encodeWithTag(protoWriter, 5, criticalCommsWidget.getBorder_animation());
        }
        if (criticalCommsWidget.getOverlay() != null) {
            CriticalCommsWidget.OverlaySection.ADAPTER.encodeWithTag(protoWriter, 6, criticalCommsWidget.getOverlay());
        }
        if (criticalCommsWidget.getWidget_padding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 7, criticalCommsWidget.getWidget_padding());
        }
        if (criticalCommsWidget.getFooter() != null) {
            CriticalCommsWidget.FooterSection.ADAPTER.encodeWithTag(protoWriter, 8, criticalCommsWidget.getFooter());
        }
        if (criticalCommsWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 9, criticalCommsWidget.getAnalytics());
        }
        protoWriter.writeBytes(criticalCommsWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CriticalCommsWidget criticalCommsWidget = (CriticalCommsWidget) obj;
        int iE = criticalCommsWidget.unknownFields().e();
        if (criticalCommsWidget.getText_info() != null) {
            iE += TextBoxV2.ADAPTER.encodedSizeWithTag(1, criticalCommsWidget.getText_info());
        }
        if (!Intrinsics.e(criticalCommsWidget.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, criticalCommsWidget.getImage_id());
        }
        if (criticalCommsWidget.getPrimary_button() != null) {
            iE += SuperButton.ADAPTER.encodedSizeWithTag(3, criticalCommsWidget.getPrimary_button());
        }
        if (criticalCommsWidget.getSecondary_button() != null) {
            iE += SuperButton.ADAPTER.encodedSizeWithTag(4, criticalCommsWidget.getSecondary_button());
        }
        if (criticalCommsWidget.getBorder_animation() != null) {
            iE += BorderAnimationConfig.ADAPTER.encodedSizeWithTag(5, criticalCommsWidget.getBorder_animation());
        }
        if (criticalCommsWidget.getOverlay() != null) {
            iE += CriticalCommsWidget.OverlaySection.ADAPTER.encodedSizeWithTag(6, criticalCommsWidget.getOverlay());
        }
        if (criticalCommsWidget.getWidget_padding() != null) {
            iE += Padding.ADAPTER.encodedSizeWithTag(7, criticalCommsWidget.getWidget_padding());
        }
        if (criticalCommsWidget.getFooter() != null) {
            iE += CriticalCommsWidget.FooterSection.ADAPTER.encodedSizeWithTag(8, criticalCommsWidget.getFooter());
        }
        return criticalCommsWidget.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(9, criticalCommsWidget.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CriticalCommsWidget criticalCommsWidget = (CriticalCommsWidget) obj;
        TextBoxV2 text_info = criticalCommsWidget.getText_info();
        TextBoxV2 textBoxV2Redact = text_info != null ? TextBoxV2.ADAPTER.redact(text_info) : null;
        SuperButton primary_button = criticalCommsWidget.getPrimary_button();
        SuperButton superButtonRedact = primary_button != null ? SuperButton.ADAPTER.redact(primary_button) : null;
        SuperButton secondary_button = criticalCommsWidget.getSecondary_button();
        SuperButton superButtonRedact2 = secondary_button != null ? SuperButton.ADAPTER.redact(secondary_button) : null;
        BorderAnimationConfig border_animation = criticalCommsWidget.getBorder_animation();
        BorderAnimationConfig borderAnimationConfigRedact = border_animation != null ? BorderAnimationConfig.ADAPTER.redact(border_animation) : null;
        CriticalCommsWidget.OverlaySection overlay = criticalCommsWidget.getOverlay();
        CriticalCommsWidget.OverlaySection overlaySectionRedact = overlay != null ? CriticalCommsWidget.OverlaySection.ADAPTER.redact(overlay) : null;
        Padding widget_padding = criticalCommsWidget.getWidget_padding();
        Padding paddingRedact = widget_padding != null ? Padding.ADAPTER.redact(widget_padding) : null;
        CriticalCommsWidget.FooterSection footer = criticalCommsWidget.getFooter();
        CriticalCommsWidget.FooterSection footerSectionRedact = footer != null ? CriticalCommsWidget.FooterSection.ADAPTER.redact(footer) : null;
        Analytics analytics = criticalCommsWidget.getAnalytics();
        return CriticalCommsWidget.a(criticalCommsWidget, textBoxV2Redact, superButtonRedact, superButtonRedact2, borderAnimationConfigRedact, overlaySectionRedact, paddingRedact, footerSectionRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CriticalCommsWidget criticalCommsWidget = (CriticalCommsWidget) obj;
        reverseProtoWriter.writeBytes(criticalCommsWidget.unknownFields());
        if (criticalCommsWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 9, criticalCommsWidget.getAnalytics());
        }
        if (criticalCommsWidget.getFooter() != null) {
            CriticalCommsWidget.FooterSection.ADAPTER.encodeWithTag(reverseProtoWriter, 8, criticalCommsWidget.getFooter());
        }
        if (criticalCommsWidget.getWidget_padding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 7, criticalCommsWidget.getWidget_padding());
        }
        if (criticalCommsWidget.getOverlay() != null) {
            CriticalCommsWidget.OverlaySection.ADAPTER.encodeWithTag(reverseProtoWriter, 6, criticalCommsWidget.getOverlay());
        }
        if (criticalCommsWidget.getBorder_animation() != null) {
            BorderAnimationConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 5, criticalCommsWidget.getBorder_animation());
        }
        if (criticalCommsWidget.getSecondary_button() != null) {
            SuperButton.ADAPTER.encodeWithTag(reverseProtoWriter, 4, criticalCommsWidget.getSecondary_button());
        }
        if (criticalCommsWidget.getPrimary_button() != null) {
            SuperButton.ADAPTER.encodeWithTag(reverseProtoWriter, 3, criticalCommsWidget.getPrimary_button());
        }
        if (!Intrinsics.e(criticalCommsWidget.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, criticalCommsWidget.getImage_id());
        }
        if (criticalCommsWidget.getText_info() != null) {
            TextBoxV2.ADAPTER.encodeWithTag(reverseProtoWriter, 1, criticalCommsWidget.getText_info());
        }
    }
}
