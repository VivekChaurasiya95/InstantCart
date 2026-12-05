package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.MenuImages;
import com.swiggy.gandalf.widgets.v2.RichText;
import com.swiggy.gandalf.widgets.v2.ScrollAnchor;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x002b. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CtaList.CtaListState ctaListState;
        MenuImages menuImages;
        RichText richText;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        CtaList.CtaListType ctaListTypeDecode = CtaList.CtaListType.CTA_LIST_TYPE_INVALID.INSTANCE;
        CtaList.CtaListState.CTA_LIST_STATE_INVALID cta_list_state_invalid = CtaList.CtaListState.CTA_LIST_STATE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        RichText richTextDecode = null;
        Layout.Theme themeDecode = null;
        Analytics analyticsDecode = null;
        ContainerStyle containerStyleDecode = null;
        ScrollAnchor scrollAnchorDecode = null;
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        String strDecode = "";
        CtaList.CtaListState ctaListStateDecode = cta_list_state_invalid;
        MenuImages menuImagesDecode = null;
        while (true) {
            CtaList.CtaListType ctaListType = ctaListTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CtaList(arrayList, menuImagesDecode, richTextDecode, themeDecode, analyticsDecode, arrayList2, containerStyleDecode, scrollAnchorDecode, textInfoDecode, ctaListType, ctaListStateDecode, strDecode, textInfoDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    ctaListState = ctaListStateDecode;
                    menuImages = menuImagesDecode;
                    richText = richTextDecode;
                    arrayList.add(Cta.ADAPTER.decode(protoReader));
                    ctaListTypeDecode = ctaListType;
                    ctaListStateDecode = ctaListState;
                    menuImagesDecode = menuImages;
                    richTextDecode = richText;
                    break;
                case 2:
                    menuImagesDecode = MenuImages.ADAPTER.decode(protoReader);
                    ctaListTypeDecode = ctaListType;
                    break;
                case 3:
                    richTextDecode = RichText.ADAPTER.decode(protoReader);
                    ctaListTypeDecode = ctaListType;
                    break;
                case 4:
                    themeDecode = Layout.Theme.ADAPTER.decode(protoReader);
                    ctaListTypeDecode = ctaListType;
                    break;
                case 5:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    ctaListTypeDecode = ctaListType;
                    break;
                case 6:
                    ctaListState = ctaListStateDecode;
                    menuImages = menuImagesDecode;
                    richText = richTextDecode;
                    arrayList2.add(Nudge.ADAPTER.decode(protoReader));
                    ctaListTypeDecode = ctaListType;
                    ctaListStateDecode = ctaListState;
                    menuImagesDecode = menuImages;
                    richTextDecode = richText;
                    break;
                case 7:
                    containerStyleDecode = ContainerStyle.ADAPTER.decode(protoReader);
                    ctaListTypeDecode = ctaListType;
                    break;
                case 8:
                    scrollAnchorDecode = ScrollAnchor.ADAPTER.decode(protoReader);
                    ctaListTypeDecode = ctaListType;
                    break;
                case 9:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    ctaListTypeDecode = ctaListType;
                    break;
                case 10:
                    ctaListState = ctaListStateDecode;
                    menuImages = menuImagesDecode;
                    richText = richTextDecode;
                    try {
                        ctaListTypeDecode = CtaList.CtaListType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        ctaListTypeDecode = ctaListType;
                    }
                    ctaListStateDecode = ctaListState;
                    menuImagesDecode = menuImages;
                    richTextDecode = richText;
                    break;
                case 11:
                    try {
                        ctaListStateDecode = CtaList.CtaListState.ADAPTER.decode(protoReader);
                        ctaListTypeDecode = ctaListType;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        ctaListState = ctaListStateDecode;
                        menuImages = menuImagesDecode;
                        richText = richTextDecode;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        ctaListTypeDecode = ctaListType;
                        ctaListStateDecode = ctaListState;
                        menuImagesDecode = menuImages;
                        richTextDecode = richText;
                    }
                    break;
                case 12:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    ctaListTypeDecode = ctaListType;
                    break;
                case 13:
                    textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
                    ctaListTypeDecode = ctaListType;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    ctaListState = ctaListStateDecode;
                    menuImages = menuImagesDecode;
                    richText = richTextDecode;
                    ctaListTypeDecode = ctaListType;
                    ctaListStateDecode = ctaListState;
                    menuImagesDecode = menuImages;
                    richTextDecode = richText;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CtaList ctaList = (CtaList) obj;
        Cta.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, ctaList.getCtas());
        if (ctaList.getMenu_images() != null) {
            MenuImages.ADAPTER.encodeWithTag(protoWriter, 2, ctaList.getMenu_images());
        }
        if (ctaList.getText() != null) {
            RichText.ADAPTER.encodeWithTag(protoWriter, 3, ctaList.getText());
        }
        if (ctaList.getWidget_theme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(protoWriter, 4, ctaList.getWidget_theme());
        }
        if (ctaList.getAnalytics_info() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, ctaList.getAnalytics_info());
        }
        Nudge.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, ctaList.getNudges());
        if (ctaList.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 7, ctaList.getContainer_style());
        }
        if (ctaList.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(protoWriter, 8, ctaList.getScroll_anchor());
        }
        if (ctaList.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 9, ctaList.getSubtext());
        }
        if (!Intrinsics.e(ctaList.getCta_list_type(), CtaList.CtaListType.CTA_LIST_TYPE_INVALID.INSTANCE)) {
            CtaList.CtaListType.ADAPTER.encodeWithTag(protoWriter, 10, ctaList.getCta_list_type());
        }
        if (!Intrinsics.e(ctaList.getCta_list_state(), CtaList.CtaListState.CTA_LIST_STATE_INVALID.INSTANCE)) {
            CtaList.CtaListState.ADAPTER.encodeWithTag(protoWriter, 11, ctaList.getCta_list_state());
        }
        if (!Intrinsics.e(ctaList.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, ctaList.getWidget_id());
        }
        if (ctaList.getDescription() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 13, ctaList.getDescription());
        }
        protoWriter.writeBytes(ctaList.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CtaList ctaList = (CtaList) obj;
        int iEncodedSizeWithTag = Cta.ADAPTER.asRepeated().encodedSizeWithTag(1, ctaList.getCtas()) + ctaList.unknownFields().e();
        if (ctaList.getMenu_images() != null) {
            iEncodedSizeWithTag += MenuImages.ADAPTER.encodedSizeWithTag(2, ctaList.getMenu_images());
        }
        if (ctaList.getText() != null) {
            iEncodedSizeWithTag += RichText.ADAPTER.encodedSizeWithTag(3, ctaList.getText());
        }
        if (ctaList.getWidget_theme() != null) {
            iEncodedSizeWithTag += Layout.Theme.ADAPTER.encodedSizeWithTag(4, ctaList.getWidget_theme());
        }
        if (ctaList.getAnalytics_info() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(5, ctaList.getAnalytics_info());
        }
        int iEncodedSizeWithTag2 = Nudge.ADAPTER.asRepeated().encodedSizeWithTag(6, ctaList.getNudges()) + iEncodedSizeWithTag;
        if (ctaList.getContainer_style() != null) {
            iEncodedSizeWithTag2 += ContainerStyle.ADAPTER.encodedSizeWithTag(7, ctaList.getContainer_style());
        }
        if (ctaList.getScroll_anchor() != null) {
            iEncodedSizeWithTag2 += ScrollAnchor.ADAPTER.encodedSizeWithTag(8, ctaList.getScroll_anchor());
        }
        if (ctaList.getSubtext() != null) {
            iEncodedSizeWithTag2 += TextInfo.ADAPTER.encodedSizeWithTag(9, ctaList.getSubtext());
        }
        if (!Intrinsics.e(ctaList.getCta_list_type(), CtaList.CtaListType.CTA_LIST_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag2 += CtaList.CtaListType.ADAPTER.encodedSizeWithTag(10, ctaList.getCta_list_type());
        }
        if (!Intrinsics.e(ctaList.getCta_list_state(), CtaList.CtaListState.CTA_LIST_STATE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag2 += CtaList.CtaListState.ADAPTER.encodedSizeWithTag(11, ctaList.getCta_list_state());
        }
        if (!Intrinsics.e(ctaList.getWidget_id(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(12, ctaList.getWidget_id());
        }
        return ctaList.getDescription() != null ? TextInfo.ADAPTER.encodedSizeWithTag(13, ctaList.getDescription()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CtaList ctaList = (CtaList) obj;
        List listM256redactElements = Internal.m256redactElements(ctaList.getCtas(), Cta.ADAPTER);
        MenuImages menu_images = ctaList.getMenu_images();
        MenuImages menuImagesRedact = menu_images != null ? MenuImages.ADAPTER.redact(menu_images) : null;
        RichText text = ctaList.getText();
        RichText richTextRedact = text != null ? RichText.ADAPTER.redact(text) : null;
        Layout.Theme widget_theme = ctaList.getWidget_theme();
        Layout.Theme themeRedact = widget_theme != null ? Layout.Theme.ADAPTER.redact(widget_theme) : null;
        Analytics analytics_info = ctaList.getAnalytics_info();
        Analytics analyticsRedact = analytics_info != null ? Analytics.ADAPTER.redact(analytics_info) : null;
        List listM256redactElements2 = Internal.m256redactElements(ctaList.getNudges(), Nudge.ADAPTER);
        ContainerStyle container_style = ctaList.getContainer_style();
        ContainerStyle containerStyleRedact = container_style != null ? ContainerStyle.ADAPTER.redact(container_style) : null;
        ScrollAnchor scroll_anchor = ctaList.getScroll_anchor();
        ScrollAnchor scrollAnchorRedact = scroll_anchor != null ? ScrollAnchor.ADAPTER.redact(scroll_anchor) : null;
        TextInfo subtext = ctaList.getSubtext();
        TextInfo textInfoRedact = subtext != null ? TextInfo.ADAPTER.redact(subtext) : null;
        TextInfo description = ctaList.getDescription();
        return CtaList.a(ctaList, listM256redactElements, menuImagesRedact, richTextRedact, themeRedact, analyticsRedact, listM256redactElements2, containerStyleRedact, scrollAnchorRedact, textInfoRedact, description != null ? TextInfo.ADAPTER.redact(description) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CtaList ctaList = (CtaList) obj;
        reverseProtoWriter.writeBytes(ctaList.unknownFields());
        if (ctaList.getDescription() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 13, ctaList.getDescription());
        }
        if (!Intrinsics.e(ctaList.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, ctaList.getWidget_id());
        }
        if (!Intrinsics.e(ctaList.getCta_list_state(), CtaList.CtaListState.CTA_LIST_STATE_INVALID.INSTANCE)) {
            CtaList.CtaListState.ADAPTER.encodeWithTag(reverseProtoWriter, 11, ctaList.getCta_list_state());
        }
        if (!Intrinsics.e(ctaList.getCta_list_type(), CtaList.CtaListType.CTA_LIST_TYPE_INVALID.INSTANCE)) {
            CtaList.CtaListType.ADAPTER.encodeWithTag(reverseProtoWriter, 10, ctaList.getCta_list_type());
        }
        if (ctaList.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 9, ctaList.getSubtext());
        }
        if (ctaList.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(reverseProtoWriter, 8, ctaList.getScroll_anchor());
        }
        if (ctaList.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 7, ctaList.getContainer_style());
        }
        Nudge.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 6, ctaList.getNudges());
        if (ctaList.getAnalytics_info() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, ctaList.getAnalytics_info());
        }
        if (ctaList.getWidget_theme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(reverseProtoWriter, 4, ctaList.getWidget_theme());
        }
        if (ctaList.getText() != null) {
            RichText.ADAPTER.encodeWithTag(reverseProtoWriter, 3, ctaList.getText());
        }
        if (ctaList.getMenu_images() != null) {
            MenuImages.ADAPTER.encodeWithTag(reverseProtoWriter, 2, ctaList.getMenu_images());
        }
        Cta.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, ctaList.getCtas());
    }
}
