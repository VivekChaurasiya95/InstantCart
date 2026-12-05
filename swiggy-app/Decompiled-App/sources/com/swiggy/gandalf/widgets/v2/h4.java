package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class h4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ContextTriggerType contextTriggerTypeDecode = ContextTriggerType.CONTEXT_TRIGGER_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        TextBoxV2 textBoxV2Decode = null;
        TextBoxV2 textBoxV2Decode2 = null;
        TextBoxV2 textBoxV2Decode3 = null;
        Cta ctaDecode = null;
        AnyMessage anyMessageDecode = null;
        ImageInfoLayoutCard.Accessibility accessibilityDecode = null;
        Layout.CornerRadius cornerRadiusDecode = null;
        Padding paddingDecode = null;
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        int iIntValue4 = 0;
        int iIntValue5 = 0;
        boolean zBooleanValue = false;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        while (true) {
            ContextTriggerType contextTriggerType = contextTriggerTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ContextTriggerWidget(strDecode5, textBoxV2Decode, textBoxV2Decode2, textBoxV2Decode3, iIntValue, iIntValue2, ctaDecode, anyMessageDecode, strDecode6, strDecode, strDecode2, accessibilityDecode, iIntValue3, iIntValue4, contextTriggerType, iIntValue5, strDecode3, cornerRadiusDecode, strDecode4, paddingDecode, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    contextTriggerTypeDecode = contextTriggerType;
                    break;
                case 2:
                    textBoxV2Decode = TextBoxV2.ADAPTER.decode(protoReader);
                    contextTriggerTypeDecode = contextTriggerType;
                    break;
                case 3:
                    textBoxV2Decode2 = TextBoxV2.ADAPTER.decode(protoReader);
                    contextTriggerTypeDecode = contextTriggerType;
                    break;
                case 4:
                    textBoxV2Decode3 = TextBoxV2.ADAPTER.decode(protoReader);
                    contextTriggerTypeDecode = contextTriggerType;
                    break;
                case 5:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    contextTriggerTypeDecode = contextTriggerType;
                    break;
                case 6:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    contextTriggerTypeDecode = contextTriggerType;
                    break;
                case 7:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    contextTriggerTypeDecode = contextTriggerType;
                    break;
                case 8:
                    anyMessageDecode = AnyMessage.ADAPTER.decode(protoReader);
                    contextTriggerTypeDecode = contextTriggerType;
                    break;
                case 9:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    contextTriggerTypeDecode = contextTriggerType;
                    break;
                case 10:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    contextTriggerTypeDecode = contextTriggerType;
                    break;
                case 11:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    contextTriggerTypeDecode = contextTriggerType;
                    break;
                case 12:
                    accessibilityDecode = ImageInfoLayoutCard.Accessibility.ADAPTER.decode(protoReader);
                    contextTriggerTypeDecode = contextTriggerType;
                    break;
                case 13:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    contextTriggerTypeDecode = contextTriggerType;
                    break;
                case 14:
                    iIntValue4 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    contextTriggerTypeDecode = contextTriggerType;
                    break;
                case 15:
                    try {
                        contextTriggerTypeDecode = ContextTriggerType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        contextTriggerTypeDecode = contextTriggerType;
                        strDecode5 = strDecode5;
                        strDecode6 = strDecode6;
                        strDecode = strDecode;
                    }
                    break;
                case 16:
                    iIntValue5 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    contextTriggerTypeDecode = contextTriggerType;
                    break;
                case 17:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    contextTriggerTypeDecode = contextTriggerType;
                    break;
                case 18:
                    cornerRadiusDecode = Layout.CornerRadius.ADAPTER.decode(protoReader);
                    contextTriggerTypeDecode = contextTriggerType;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    contextTriggerTypeDecode = contextTriggerType;
                    break;
                case 20:
                    paddingDecode = Padding.ADAPTER.decode(protoReader);
                    contextTriggerTypeDecode = contextTriggerType;
                    break;
                case 21:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    contextTriggerTypeDecode = contextTriggerType;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    contextTriggerTypeDecode = contextTriggerType;
                    strDecode5 = strDecode5;
                    strDecode6 = strDecode6;
                    strDecode = strDecode;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ContextTriggerWidget contextTriggerWidget = (ContextTriggerWidget) obj;
        if (!Intrinsics.e(contextTriggerWidget.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, contextTriggerWidget.getId());
        }
        if (contextTriggerWidget.getTitle() != null) {
            TextBoxV2.ADAPTER.encodeWithTag(protoWriter, 2, contextTriggerWidget.getTitle());
        }
        if (contextTriggerWidget.getSub_title() != null) {
            TextBoxV2.ADAPTER.encodeWithTag(protoWriter, 3, contextTriggerWidget.getSub_title());
        }
        if (contextTriggerWidget.getCollapsed_title() != null) {
            TextBoxV2.ADAPTER.encodeWithTag(protoWriter, 4, contextTriggerWidget.getCollapsed_title());
        }
        if (contextTriggerWidget.getHide_after_some_time() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(contextTriggerWidget.getHide_after_some_time()));
        }
        if (contextTriggerWidget.getShow_after_time() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(contextTriggerWidget.getShow_after_time()));
        }
        if (contextTriggerWidget.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 7, contextTriggerWidget.getCta());
        }
        if (contextTriggerWidget.getMedia() != null) {
            AnyMessage.ADAPTER.encodeWithTag(protoWriter, 8, contextTriggerWidget.getMedia());
        }
        if (!Intrinsics.e(contextTriggerWidget.getStroke_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, contextTriggerWidget.getStroke_color());
        }
        if (!Intrinsics.e(contextTriggerWidget.getFill_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, contextTriggerWidget.getFill_color());
        }
        if (!Intrinsics.e(contextTriggerWidget.getCross_tint_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, contextTriggerWidget.getCross_tint_color());
        }
        if (contextTriggerWidget.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(protoWriter, 12, contextTriggerWidget.getAccessibility());
        }
        if (contextTriggerWidget.getMenu_visits() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 13, Integer.valueOf(contextTriggerWidget.getMenu_visits()));
        }
        if (contextTriggerWidget.getSearches() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 14, Integer.valueOf(contextTriggerWidget.getSearches()));
        }
        if (!Intrinsics.e(contextTriggerWidget.getType(), ContextTriggerType.CONTEXT_TRIGGER_TYPE_INVALID.INSTANCE)) {
            ContextTriggerType.ADAPTER.encodeWithTag(protoWriter, 15, contextTriggerWidget.getType());
        }
        if (contextTriggerWidget.getImage_height() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 16, Integer.valueOf(contextTriggerWidget.getImage_height()));
        }
        if (!Intrinsics.e(contextTriggerWidget.getCross_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 17, contextTriggerWidget.getCross_background_color());
        }
        if (contextTriggerWidget.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(protoWriter, 18, contextTriggerWidget.getCorner_radius());
        }
        if (!Intrinsics.e(contextTriggerWidget.getCross_stroke_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 19, contextTriggerWidget.getCross_stroke_color());
        }
        if (contextTriggerWidget.getContainer_padding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 20, contextTriggerWidget.getContainer_padding());
        }
        if (contextTriggerWidget.getHide_cross_icon()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 21, Boolean.valueOf(contextTriggerWidget.getHide_cross_icon()));
        }
        protoWriter.writeBytes(contextTriggerWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ContextTriggerWidget contextTriggerWidget = (ContextTriggerWidget) obj;
        int iE = contextTriggerWidget.unknownFields().e();
        if (!Intrinsics.e(contextTriggerWidget.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, contextTriggerWidget.getId());
        }
        if (contextTriggerWidget.getTitle() != null) {
            iE += TextBoxV2.ADAPTER.encodedSizeWithTag(2, contextTriggerWidget.getTitle());
        }
        if (contextTriggerWidget.getSub_title() != null) {
            iE += TextBoxV2.ADAPTER.encodedSizeWithTag(3, contextTriggerWidget.getSub_title());
        }
        if (contextTriggerWidget.getCollapsed_title() != null) {
            iE += TextBoxV2.ADAPTER.encodedSizeWithTag(4, contextTriggerWidget.getCollapsed_title());
        }
        if (contextTriggerWidget.getHide_after_some_time() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(contextTriggerWidget.getHide_after_some_time()));
        }
        if (contextTriggerWidget.getShow_after_time() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(contextTriggerWidget.getShow_after_time()));
        }
        if (contextTriggerWidget.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(7, contextTriggerWidget.getCta());
        }
        if (contextTriggerWidget.getMedia() != null) {
            iE += AnyMessage.ADAPTER.encodedSizeWithTag(8, contextTriggerWidget.getMedia());
        }
        if (!Intrinsics.e(contextTriggerWidget.getStroke_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, contextTriggerWidget.getStroke_color());
        }
        if (!Intrinsics.e(contextTriggerWidget.getFill_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, contextTriggerWidget.getFill_color());
        }
        if (!Intrinsics.e(contextTriggerWidget.getCross_tint_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, contextTriggerWidget.getCross_tint_color());
        }
        if (contextTriggerWidget.getAccessibility() != null) {
            iE += ImageInfoLayoutCard.Accessibility.ADAPTER.encodedSizeWithTag(12, contextTriggerWidget.getAccessibility());
        }
        if (contextTriggerWidget.getMenu_visits() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(13, Integer.valueOf(contextTriggerWidget.getMenu_visits()));
        }
        if (contextTriggerWidget.getSearches() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(14, Integer.valueOf(contextTriggerWidget.getSearches()));
        }
        if (!Intrinsics.e(contextTriggerWidget.getType(), ContextTriggerType.CONTEXT_TRIGGER_TYPE_INVALID.INSTANCE)) {
            iE += ContextTriggerType.ADAPTER.encodedSizeWithTag(15, contextTriggerWidget.getType());
        }
        if (contextTriggerWidget.getImage_height() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(16, Integer.valueOf(contextTriggerWidget.getImage_height()));
        }
        if (!Intrinsics.e(contextTriggerWidget.getCross_background_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(17, contextTriggerWidget.getCross_background_color());
        }
        if (contextTriggerWidget.getCorner_radius() != null) {
            iE += Layout.CornerRadius.ADAPTER.encodedSizeWithTag(18, contextTriggerWidget.getCorner_radius());
        }
        if (!Intrinsics.e(contextTriggerWidget.getCross_stroke_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(19, contextTriggerWidget.getCross_stroke_color());
        }
        if (contextTriggerWidget.getContainer_padding() != null) {
            iE += Padding.ADAPTER.encodedSizeWithTag(20, contextTriggerWidget.getContainer_padding());
        }
        return contextTriggerWidget.getHide_cross_icon() ? ProtoAdapter.BOOL.encodedSizeWithTag(21, Boolean.valueOf(contextTriggerWidget.getHide_cross_icon())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ContextTriggerWidget contextTriggerWidget = (ContextTriggerWidget) obj;
        TextBoxV2 title = contextTriggerWidget.getTitle();
        TextBoxV2 textBoxV2Redact = title != null ? TextBoxV2.ADAPTER.redact(title) : null;
        TextBoxV2 sub_title = contextTriggerWidget.getSub_title();
        TextBoxV2 textBoxV2Redact2 = sub_title != null ? TextBoxV2.ADAPTER.redact(sub_title) : null;
        TextBoxV2 collapsed_title = contextTriggerWidget.getCollapsed_title();
        TextBoxV2 textBoxV2Redact3 = collapsed_title != null ? TextBoxV2.ADAPTER.redact(collapsed_title) : null;
        Cta cta = contextTriggerWidget.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        AnyMessage media = contextTriggerWidget.getMedia();
        AnyMessage anyMessageRedact = media != null ? AnyMessage.ADAPTER.redact(media) : null;
        ImageInfoLayoutCard.Accessibility accessibility = contextTriggerWidget.getAccessibility();
        ImageInfoLayoutCard.Accessibility accessibilityRedact = accessibility != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.redact(accessibility) : null;
        Layout.CornerRadius corner_radius = contextTriggerWidget.getCorner_radius();
        Layout.CornerRadius cornerRadiusRedact = corner_radius != null ? Layout.CornerRadius.ADAPTER.redact(corner_radius) : null;
        Padding container_padding = contextTriggerWidget.getContainer_padding();
        return ContextTriggerWidget.a(contextTriggerWidget, textBoxV2Redact, textBoxV2Redact2, textBoxV2Redact3, ctaRedact, anyMessageRedact, accessibilityRedact, cornerRadiusRedact, container_padding != null ? Padding.ADAPTER.redact(container_padding) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ContextTriggerWidget contextTriggerWidget = (ContextTriggerWidget) obj;
        reverseProtoWriter.writeBytes(contextTriggerWidget.unknownFields());
        if (contextTriggerWidget.getHide_cross_icon()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 21, Boolean.valueOf(contextTriggerWidget.getHide_cross_icon()));
        }
        if (contextTriggerWidget.getContainer_padding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 20, contextTriggerWidget.getContainer_padding());
        }
        if (!Intrinsics.e(contextTriggerWidget.getCross_stroke_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 19, contextTriggerWidget.getCross_stroke_color());
        }
        if (contextTriggerWidget.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 18, contextTriggerWidget.getCorner_radius());
        }
        if (!Intrinsics.e(contextTriggerWidget.getCross_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 17, contextTriggerWidget.getCross_background_color());
        }
        if (contextTriggerWidget.getImage_height() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 16, Integer.valueOf(contextTriggerWidget.getImage_height()));
        }
        if (!Intrinsics.e(contextTriggerWidget.getType(), ContextTriggerType.CONTEXT_TRIGGER_TYPE_INVALID.INSTANCE)) {
            ContextTriggerType.ADAPTER.encodeWithTag(reverseProtoWriter, 15, contextTriggerWidget.getType());
        }
        if (contextTriggerWidget.getSearches() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 14, Integer.valueOf(contextTriggerWidget.getSearches()));
        }
        if (contextTriggerWidget.getMenu_visits() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 13, Integer.valueOf(contextTriggerWidget.getMenu_visits()));
        }
        if (contextTriggerWidget.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 12, contextTriggerWidget.getAccessibility());
        }
        if (!Intrinsics.e(contextTriggerWidget.getCross_tint_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, contextTriggerWidget.getCross_tint_color());
        }
        if (!Intrinsics.e(contextTriggerWidget.getFill_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, contextTriggerWidget.getFill_color());
        }
        if (!Intrinsics.e(contextTriggerWidget.getStroke_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, contextTriggerWidget.getStroke_color());
        }
        if (contextTriggerWidget.getMedia() != null) {
            AnyMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 8, contextTriggerWidget.getMedia());
        }
        if (contextTriggerWidget.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 7, contextTriggerWidget.getCta());
        }
        if (contextTriggerWidget.getShow_after_time() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(contextTriggerWidget.getShow_after_time()));
        }
        if (contextTriggerWidget.getHide_after_some_time() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(contextTriggerWidget.getHide_after_some_time()));
        }
        if (contextTriggerWidget.getCollapsed_title() != null) {
            TextBoxV2.ADAPTER.encodeWithTag(reverseProtoWriter, 4, contextTriggerWidget.getCollapsed_title());
        }
        if (contextTriggerWidget.getSub_title() != null) {
            TextBoxV2.ADAPTER.encodeWithTag(reverseProtoWriter, 3, contextTriggerWidget.getSub_title());
        }
        if (contextTriggerWidget.getTitle() != null) {
            TextBoxV2.ADAPTER.encodeWithTag(reverseProtoWriter, 2, contextTriggerWidget.getTitle());
        }
        if (Intrinsics.e(contextTriggerWidget.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, contextTriggerWidget.getId());
    }
}
