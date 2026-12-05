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
public final class wq extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CardVisibility.CARD_VISIBILITY_INVALID card_visibility_invalid = CardVisibility.CARD_VISIBILITY_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        GradientBackgroundConfig gradientBackgroundConfigDecode = null;
        BorderConfig borderConfigDecode = null;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        SolidBorderConfig solidBorderConfigDecode = null;
        GradientBorderConfig gradientBorderConfigDecode = null;
        CornerRadius cornerRadiusDecode = null;
        boolean zBooleanValue = false;
        CardVisibility cardVisibilityDecode = card_visibility_invalid;
        SolidBackgroundConfig solidBackgroundConfigDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ViewConfig(solidBackgroundConfigDecode, gradientBackgroundConfigDecode, borderConfigDecode, zBooleanValue, ctaDecode, analyticsDecode, solidBorderConfigDecode, gradientBorderConfigDecode, cornerRadiusDecode, cardVisibilityDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    solidBackgroundConfigDecode = SolidBackgroundConfig.ADAPTER.decode(protoReader);
                    continue;
                case 2:
                    borderConfigDecode = BorderConfig.ADAPTER.decode(protoReader);
                    continue;
                case 3:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    continue;
                case 4:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    continue;
                case 5:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    continue;
                case 6:
                    solidBorderConfigDecode = SolidBorderConfig.ADAPTER.decode(protoReader);
                    continue;
                case 7:
                    gradientBorderConfigDecode = GradientBorderConfig.ADAPTER.decode(protoReader);
                    continue;
                case 8:
                    cornerRadiusDecode = CornerRadius.ADAPTER.decode(protoReader);
                    continue;
                case 9:
                    gradientBackgroundConfigDecode = GradientBackgroundConfig.ADAPTER.decode(protoReader);
                    continue;
                case 10:
                    try {
                        cardVisibilityDecode = CardVisibility.ADAPTER.decode(protoReader);
                        continue;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        solidBackgroundConfigDecode = solidBackgroundConfigDecode;
                        cardVisibilityDecode = cardVisibilityDecode;
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            solidBackgroundConfigDecode = solidBackgroundConfigDecode;
            cardVisibilityDecode = cardVisibilityDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ViewConfig viewConfig = (ViewConfig) obj;
        if (viewConfig.getBorder() != null) {
            BorderConfig.ADAPTER.encodeWithTag(protoWriter, 2, viewConfig.getBorder());
        }
        if (viewConfig.getIs_visible()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(viewConfig.getIs_visible()));
        }
        if (viewConfig.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, viewConfig.getAction());
        }
        if (viewConfig.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, viewConfig.getAnalytics());
        }
        if (viewConfig.getCorner_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(protoWriter, 8, viewConfig.getCorner_radius());
        }
        if (!Intrinsics.e(viewConfig.getVisibility(), CardVisibility.CARD_VISIBILITY_INVALID.INSTANCE)) {
            CardVisibility.ADAPTER.encodeWithTag(protoWriter, 10, viewConfig.getVisibility());
        }
        SolidBackgroundConfig.ADAPTER.encodeWithTag(protoWriter, 1, viewConfig.getSolid_background_config());
        GradientBackgroundConfig.ADAPTER.encodeWithTag(protoWriter, 9, viewConfig.getGradient_background_config());
        SolidBorderConfig.ADAPTER.encodeWithTag(protoWriter, 6, viewConfig.getSolid_border());
        GradientBorderConfig.ADAPTER.encodeWithTag(protoWriter, 7, viewConfig.getGradient_border());
        protoWriter.writeBytes(viewConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ViewConfig viewConfig = (ViewConfig) obj;
        int iEncodedSizeWithTag = GradientBackgroundConfig.ADAPTER.encodedSizeWithTag(9, viewConfig.getGradient_background_config()) + SolidBackgroundConfig.ADAPTER.encodedSizeWithTag(1, viewConfig.getSolid_background_config()) + viewConfig.unknownFields().e();
        if (viewConfig.getBorder() != null) {
            iEncodedSizeWithTag += BorderConfig.ADAPTER.encodedSizeWithTag(2, viewConfig.getBorder());
        }
        if (viewConfig.getIs_visible()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(viewConfig.getIs_visible()));
        }
        if (viewConfig.getAction() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(4, viewConfig.getAction());
        }
        if (viewConfig.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(5, viewConfig.getAnalytics());
        }
        int iEncodedSizeWithTag2 = GradientBorderConfig.ADAPTER.encodedSizeWithTag(7, viewConfig.getGradient_border()) + SolidBorderConfig.ADAPTER.encodedSizeWithTag(6, viewConfig.getSolid_border()) + iEncodedSizeWithTag;
        if (viewConfig.getCorner_radius() != null) {
            iEncodedSizeWithTag2 += CornerRadius.ADAPTER.encodedSizeWithTag(8, viewConfig.getCorner_radius());
        }
        return !Intrinsics.e(viewConfig.getVisibility(), CardVisibility.CARD_VISIBILITY_INVALID.INSTANCE) ? CardVisibility.ADAPTER.encodedSizeWithTag(10, viewConfig.getVisibility()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ViewConfig viewConfig = (ViewConfig) obj;
        SolidBackgroundConfig solid_background_config = viewConfig.getSolid_background_config();
        SolidBackgroundConfig solidBackgroundConfigRedact = solid_background_config != null ? SolidBackgroundConfig.ADAPTER.redact(solid_background_config) : null;
        GradientBackgroundConfig gradient_background_config = viewConfig.getGradient_background_config();
        GradientBackgroundConfig gradientBackgroundConfigRedact = gradient_background_config != null ? GradientBackgroundConfig.ADAPTER.redact(gradient_background_config) : null;
        BorderConfig border = viewConfig.getBorder();
        BorderConfig borderConfigRedact = border != null ? BorderConfig.ADAPTER.redact(border) : null;
        Cta action = viewConfig.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        Analytics analytics = viewConfig.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        SolidBorderConfig solid_border = viewConfig.getSolid_border();
        SolidBorderConfig solidBorderConfigRedact = solid_border != null ? SolidBorderConfig.ADAPTER.redact(solid_border) : null;
        GradientBorderConfig gradient_border = viewConfig.getGradient_border();
        GradientBorderConfig gradientBorderConfigRedact = gradient_border != null ? GradientBorderConfig.ADAPTER.redact(gradient_border) : null;
        CornerRadius corner_radius = viewConfig.getCorner_radius();
        return ViewConfig.a(viewConfig, solidBackgroundConfigRedact, gradientBackgroundConfigRedact, borderConfigRedact, ctaRedact, analyticsRedact, solidBorderConfigRedact, gradientBorderConfigRedact, corner_radius != null ? CornerRadius.ADAPTER.redact(corner_radius) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ViewConfig viewConfig = (ViewConfig) obj;
        reverseProtoWriter.writeBytes(viewConfig.unknownFields());
        GradientBorderConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 7, viewConfig.getGradient_border());
        SolidBorderConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 6, viewConfig.getSolid_border());
        GradientBackgroundConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 9, viewConfig.getGradient_background_config());
        SolidBackgroundConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 1, viewConfig.getSolid_background_config());
        if (!Intrinsics.e(viewConfig.getVisibility(), CardVisibility.CARD_VISIBILITY_INVALID.INSTANCE)) {
            CardVisibility.ADAPTER.encodeWithTag(reverseProtoWriter, 10, viewConfig.getVisibility());
        }
        if (viewConfig.getCorner_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 8, viewConfig.getCorner_radius());
        }
        if (viewConfig.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, viewConfig.getAnalytics());
        }
        if (viewConfig.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, viewConfig.getAction());
        }
        if (viewConfig.getIs_visible()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(viewConfig.getIs_visible()));
        }
        if (viewConfig.getBorder() != null) {
            BorderConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 2, viewConfig.getBorder());
        }
    }
}
