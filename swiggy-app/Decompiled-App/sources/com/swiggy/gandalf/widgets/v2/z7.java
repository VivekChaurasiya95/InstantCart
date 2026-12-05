package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FloatingProgressButtonVariant floatingProgressButtonVariantDecode = FloatingProgressButtonVariant.FLOATING_PROGRESS_BUTTON_VARIANT_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        float fFloatValue = 0.0f;
        float fFloatValue2 = 0.0f;
        String strDecode = "";
        String strDecode2 = strDecode;
        FloatingProgressButton.StrokeConfig strokeConfigDecode = null;
        FloatingProgressButton.IconBackgroundConfig iconBackgroundConfigDecode = null;
        Margin marginDecode = null;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        TextInfo textInfoDecode = null;
        FloatingProgressButton.Button buttonDecode = null;
        ContainerStyle containerStyleDecode = null;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        while (true) {
            FloatingProgressButtonVariant floatingProgressButtonVariant = floatingProgressButtonVariantDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FloatingProgressButton(iIntValue2, iIntValue3, fFloatValue, strDecode, iIntValue, strokeConfigDecode, iconBackgroundConfigDecode, marginDecode, ctaDecode, analyticsDecode, strDecode2, textInfoDecode, fFloatValue2, buttonDecode, containerStyleDecode, floatingProgressButtonVariant, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    iIntValue2 = ProtoAdapter.UINT32.decode(protoReader).intValue();
                    floatingProgressButtonVariantDecode = floatingProgressButtonVariant;
                    break;
                case 2:
                    iIntValue3 = ProtoAdapter.UINT32.decode(protoReader).intValue();
                    floatingProgressButtonVariantDecode = floatingProgressButtonVariant;
                    break;
                case 3:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    floatingProgressButtonVariantDecode = floatingProgressButtonVariant;
                    break;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    floatingProgressButtonVariantDecode = floatingProgressButtonVariant;
                    break;
                case 5:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    floatingProgressButtonVariantDecode = floatingProgressButtonVariant;
                    break;
                case 6:
                    strokeConfigDecode = FloatingProgressButton.StrokeConfig.ADAPTER.decode(protoReader);
                    floatingProgressButtonVariantDecode = floatingProgressButtonVariant;
                    break;
                case 7:
                    iconBackgroundConfigDecode = FloatingProgressButton.IconBackgroundConfig.ADAPTER.decode(protoReader);
                    floatingProgressButtonVariantDecode = floatingProgressButtonVariant;
                    break;
                case 8:
                    marginDecode = Margin.ADAPTER.decode(protoReader);
                    floatingProgressButtonVariantDecode = floatingProgressButtonVariant;
                    break;
                case 9:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    floatingProgressButtonVariantDecode = floatingProgressButtonVariant;
                    break;
                case 10:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    floatingProgressButtonVariantDecode = floatingProgressButtonVariant;
                    break;
                case 11:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    floatingProgressButtonVariantDecode = floatingProgressButtonVariant;
                    break;
                case 12:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    floatingProgressButtonVariantDecode = floatingProgressButtonVariant;
                    break;
                case 13:
                    fFloatValue2 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    floatingProgressButtonVariantDecode = floatingProgressButtonVariant;
                    break;
                case 14:
                    buttonDecode = FloatingProgressButton.Button.ADAPTER.decode(protoReader);
                    floatingProgressButtonVariantDecode = floatingProgressButtonVariant;
                    break;
                case 15:
                    containerStyleDecode = ContainerStyle.ADAPTER.decode(protoReader);
                    floatingProgressButtonVariantDecode = floatingProgressButtonVariant;
                    break;
                case 16:
                    try {
                        floatingProgressButtonVariantDecode = FloatingProgressButtonVariant.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        floatingProgressButtonVariantDecode = floatingProgressButtonVariant;
                        strDecode = strDecode;
                        iIntValue2 = iIntValue2;
                        iIntValue3 = iIntValue3;
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    floatingProgressButtonVariantDecode = floatingProgressButtonVariant;
                    strDecode = strDecode;
                    iIntValue2 = iIntValue2;
                    iIntValue3 = iIntValue3;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FloatingProgressButton floatingProgressButton = (FloatingProgressButton) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (floatingProgressButton.getMin_progress() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(protoWriter, 1, Integer.valueOf(floatingProgressButton.getMin_progress()));
        }
        if (floatingProgressButton.getMax_progress() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(protoWriter, 2, Integer.valueOf(floatingProgressButton.getMax_progress()));
        }
        if (!Float.valueOf(floatingProgressButton.getProgress_on_selection()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, Float.valueOf(floatingProgressButton.getProgress_on_selection()));
        }
        if (!Intrinsics.e(floatingProgressButton.getCenter_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, floatingProgressButton.getCenter_icon());
        }
        if (floatingProgressButton.getDiameter() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(floatingProgressButton.getDiameter()));
        }
        if (floatingProgressButton.getStroke_config() != null) {
            FloatingProgressButton.StrokeConfig.ADAPTER.encodeWithTag(protoWriter, 6, floatingProgressButton.getStroke_config());
        }
        if (floatingProgressButton.getIcon_background_config() != null) {
            FloatingProgressButton.IconBackgroundConfig.ADAPTER.encodeWithTag(protoWriter, 7, floatingProgressButton.getIcon_background_config());
        }
        if (floatingProgressButton.getMargin() != null) {
            Margin.ADAPTER.encodeWithTag(protoWriter, 8, floatingProgressButton.getMargin());
        }
        if (floatingProgressButton.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 9, floatingProgressButton.getCta());
        }
        if (floatingProgressButton.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 10, floatingProgressButton.getAnalytics());
        }
        if (!Intrinsics.e(floatingProgressButton.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, floatingProgressButton.getWidget_id());
        }
        if (floatingProgressButton.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 12, floatingProgressButton.getText());
        }
        if (!Float.valueOf(floatingProgressButton.getTime()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 13, Float.valueOf(floatingProgressButton.getTime()));
        }
        if (floatingProgressButton.getButton() != null) {
            FloatingProgressButton.Button.ADAPTER.encodeWithTag(protoWriter, 14, floatingProgressButton.getButton());
        }
        if (floatingProgressButton.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 15, floatingProgressButton.getContainer_style());
        }
        if (!Intrinsics.e(floatingProgressButton.getMode(), FloatingProgressButtonVariant.FLOATING_PROGRESS_BUTTON_VARIANT_INVALID.INSTANCE)) {
            FloatingProgressButtonVariant.ADAPTER.encodeWithTag(protoWriter, 16, floatingProgressButton.getMode());
        }
        protoWriter.writeBytes(floatingProgressButton.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FloatingProgressButton floatingProgressButton = (FloatingProgressButton) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        int iE = floatingProgressButton.unknownFields().e();
        if (floatingProgressButton.getMin_progress() != 0) {
            iE += ProtoAdapter.UINT32.encodedSizeWithTag(1, Integer.valueOf(floatingProgressButton.getMin_progress()));
        }
        if (floatingProgressButton.getMax_progress() != 0) {
            iE += ProtoAdapter.UINT32.encodedSizeWithTag(2, Integer.valueOf(floatingProgressButton.getMax_progress()));
        }
        if (!Float.valueOf(floatingProgressButton.getProgress_on_selection()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(3, Float.valueOf(floatingProgressButton.getProgress_on_selection()));
        }
        if (!Intrinsics.e(floatingProgressButton.getCenter_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, floatingProgressButton.getCenter_icon());
        }
        if (floatingProgressButton.getDiameter() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(floatingProgressButton.getDiameter()));
        }
        if (floatingProgressButton.getStroke_config() != null) {
            iE += FloatingProgressButton.StrokeConfig.ADAPTER.encodedSizeWithTag(6, floatingProgressButton.getStroke_config());
        }
        if (floatingProgressButton.getIcon_background_config() != null) {
            iE += FloatingProgressButton.IconBackgroundConfig.ADAPTER.encodedSizeWithTag(7, floatingProgressButton.getIcon_background_config());
        }
        if (floatingProgressButton.getMargin() != null) {
            iE += Margin.ADAPTER.encodedSizeWithTag(8, floatingProgressButton.getMargin());
        }
        if (floatingProgressButton.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(9, floatingProgressButton.getCta());
        }
        if (floatingProgressButton.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(10, floatingProgressButton.getAnalytics());
        }
        if (!Intrinsics.e(floatingProgressButton.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, floatingProgressButton.getWidget_id());
        }
        if (floatingProgressButton.getText() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(12, floatingProgressButton.getText());
        }
        if (!Float.valueOf(floatingProgressButton.getTime()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(13, Float.valueOf(floatingProgressButton.getTime()));
        }
        if (floatingProgressButton.getButton() != null) {
            iE += FloatingProgressButton.Button.ADAPTER.encodedSizeWithTag(14, floatingProgressButton.getButton());
        }
        if (floatingProgressButton.getContainer_style() != null) {
            iE += ContainerStyle.ADAPTER.encodedSizeWithTag(15, floatingProgressButton.getContainer_style());
        }
        return !Intrinsics.e(floatingProgressButton.getMode(), FloatingProgressButtonVariant.FLOATING_PROGRESS_BUTTON_VARIANT_INVALID.INSTANCE) ? FloatingProgressButtonVariant.ADAPTER.encodedSizeWithTag(16, floatingProgressButton.getMode()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FloatingProgressButton floatingProgressButton = (FloatingProgressButton) obj;
        FloatingProgressButton.StrokeConfig stroke_config = floatingProgressButton.getStroke_config();
        FloatingProgressButton.StrokeConfig strokeConfigRedact = stroke_config != null ? FloatingProgressButton.StrokeConfig.ADAPTER.redact(stroke_config) : null;
        FloatingProgressButton.IconBackgroundConfig icon_background_config = floatingProgressButton.getIcon_background_config();
        FloatingProgressButton.IconBackgroundConfig iconBackgroundConfigRedact = icon_background_config != null ? FloatingProgressButton.IconBackgroundConfig.ADAPTER.redact(icon_background_config) : null;
        Margin margin = floatingProgressButton.getMargin();
        Margin marginRedact = margin != null ? Margin.ADAPTER.redact(margin) : null;
        Cta cta = floatingProgressButton.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = floatingProgressButton.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        TextInfo text = floatingProgressButton.getText();
        TextInfo textInfoRedact = text != null ? TextInfo.ADAPTER.redact(text) : null;
        FloatingProgressButton.Button button = floatingProgressButton.getButton();
        FloatingProgressButton.Button buttonRedact = button != null ? FloatingProgressButton.Button.ADAPTER.redact(button) : null;
        ContainerStyle container_style = floatingProgressButton.getContainer_style();
        return FloatingProgressButton.a(floatingProgressButton, strokeConfigRedact, iconBackgroundConfigRedact, marginRedact, ctaRedact, analyticsRedact, textInfoRedact, buttonRedact, container_style != null ? ContainerStyle.ADAPTER.redact(container_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FloatingProgressButton floatingProgressButton = (FloatingProgressButton) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        reverseProtoWriter.writeBytes(floatingProgressButton.unknownFields());
        if (!Intrinsics.e(floatingProgressButton.getMode(), FloatingProgressButtonVariant.FLOATING_PROGRESS_BUTTON_VARIANT_INVALID.INSTANCE)) {
            FloatingProgressButtonVariant.ADAPTER.encodeWithTag(reverseProtoWriter, 16, floatingProgressButton.getMode());
        }
        if (floatingProgressButton.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 15, floatingProgressButton.getContainer_style());
        }
        if (floatingProgressButton.getButton() != null) {
            FloatingProgressButton.Button.ADAPTER.encodeWithTag(reverseProtoWriter, 14, floatingProgressButton.getButton());
        }
        if (!Float.valueOf(floatingProgressButton.getTime()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 13, Float.valueOf(floatingProgressButton.getTime()));
        }
        if (floatingProgressButton.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 12, floatingProgressButton.getText());
        }
        if (!Intrinsics.e(floatingProgressButton.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, floatingProgressButton.getWidget_id());
        }
        if (floatingProgressButton.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 10, floatingProgressButton.getAnalytics());
        }
        if (floatingProgressButton.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 9, floatingProgressButton.getCta());
        }
        if (floatingProgressButton.getMargin() != null) {
            Margin.ADAPTER.encodeWithTag(reverseProtoWriter, 8, floatingProgressButton.getMargin());
        }
        if (floatingProgressButton.getIcon_background_config() != null) {
            FloatingProgressButton.IconBackgroundConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 7, floatingProgressButton.getIcon_background_config());
        }
        if (floatingProgressButton.getStroke_config() != null) {
            FloatingProgressButton.StrokeConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 6, floatingProgressButton.getStroke_config());
        }
        if (floatingProgressButton.getDiameter() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(floatingProgressButton.getDiameter()));
        }
        if (!Intrinsics.e(floatingProgressButton.getCenter_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, floatingProgressButton.getCenter_icon());
        }
        if (!Float.valueOf(floatingProgressButton.getProgress_on_selection()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 3, Float.valueOf(floatingProgressButton.getProgress_on_selection()));
        }
        if (floatingProgressButton.getMax_progress() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(floatingProgressButton.getMax_progress()));
        }
        if (floatingProgressButton.getMin_progress() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(floatingProgressButton.getMin_progress()));
        }
    }
}
