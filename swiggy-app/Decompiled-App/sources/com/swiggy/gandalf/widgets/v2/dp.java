package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class dp extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f26823a;

    public dp(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.gandalf.widgets.v2.TextInfoWidget", syntax, (Object) null, "swiggy/gandalf/widgets/v2/text_info_widget.proto");
        this.f26823a = LazyKt.lazy(new cp(0));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Alignment.ALIGNMENT_INVALID alignment_invalid = Alignment.ALIGNMENT_INVALID.INSTANCE;
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Alignment alignmentDecode = alignment_invalid;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        Layout.Theme themeDecode = null;
        Analytics analyticsDecode2 = null;
        ScrollAnchor scrollAnchorDecode = null;
        AdditionalInfo additionalInfoDecode = null;
        TextWithLimiter textWithLimiterDecode = null;
        Margin marginDecode = null;
        Padding paddingDecode = null;
        AnimationConfig animationConfigDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        boolean zBooleanValue = false;
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TextInfoWidget(textInfoDecode, textInfoDecode2, strDecode, strDecode2, ctaDecode, strDecode3, analyticsDecode, strDecode4, arrayList, themeDecode, zBooleanValue, analyticsDecode2, scrollAnchorDecode, linkedHashMap, additionalInfoDecode, textWithLimiterDecode, marginDecode, paddingDecode, alignmentDecode, arrayList2, animationConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    arrayList2 = arrayList2;
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    arrayList2 = arrayList2;
                    textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    arrayList2 = arrayList2;
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    arrayList2 = arrayList2;
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    arrayList2 = arrayList2;
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    arrayList2 = arrayList2;
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    arrayList2 = arrayList2;
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    arrayList2 = arrayList2;
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    arrayList2 = arrayList2;
                    textInfoDecode = textInfoDecode;
                    textInfoDecode2 = textInfoDecode2;
                    arrayList.add(TextContainer.ADAPTER.decode(protoReader));
                    textInfoDecode = textInfoDecode;
                    textInfoDecode2 = textInfoDecode2;
                    break;
                case 10:
                    arrayList2 = arrayList2;
                    themeDecode = Layout.Theme.ADAPTER.decode(protoReader);
                    break;
                case 11:
                    arrayList2 = arrayList2;
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 12:
                    arrayList2 = arrayList2;
                    analyticsDecode2 = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 13:
                    arrayList2 = arrayList2;
                    scrollAnchorDecode = ScrollAnchor.ADAPTER.decode(protoReader);
                    break;
                case 14:
                    arrayList2 = arrayList2;
                    textInfoDecode = textInfoDecode;
                    textInfoDecode2 = textInfoDecode2;
                    linkedHashMap.putAll((Map) ((ProtoAdapter) this.f26823a.getF87262a()).decode(protoReader));
                    textInfoDecode = textInfoDecode;
                    textInfoDecode2 = textInfoDecode2;
                    break;
                case 15:
                    arrayList2 = arrayList2;
                    additionalInfoDecode = AdditionalInfo.ADAPTER.decode(protoReader);
                    break;
                case 16:
                    arrayList2 = arrayList2;
                    textWithLimiterDecode = TextWithLimiter.ADAPTER.decode(protoReader);
                    break;
                case 17:
                    arrayList2 = arrayList2;
                    marginDecode = Margin.ADAPTER.decode(protoReader);
                    break;
                case 18:
                    arrayList2 = arrayList2;
                    paddingDecode = Padding.ADAPTER.decode(protoReader);
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    try {
                        alignmentDecode = Alignment.ADAPTER.decode(protoReader);
                        arrayList2 = arrayList2;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        textInfoDecode = textInfoDecode;
                        textInfoDecode2 = textInfoDecode2;
                    }
                    break;
                case 20:
                    arrayList2.add(TextInfo.ADAPTER.decode(protoReader));
                    textInfoDecode = textInfoDecode;
                    textInfoDecode2 = textInfoDecode2;
                    break;
                case 21:
                    animationConfigDecode = AnimationConfig.ADAPTER.decode(protoReader);
                    arrayList2 = arrayList2;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    textInfoDecode = textInfoDecode;
                    textInfoDecode2 = textInfoDecode2;
                    break;
            }
            arrayList2 = arrayList2;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TextInfoWidget textInfoWidget = (TextInfoWidget) obj;
        if (textInfoWidget.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, textInfoWidget.getTitle());
        }
        if (textInfoWidget.getDescription() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, textInfoWidget.getDescription());
        }
        if (!Intrinsics.e(textInfoWidget.getIcon_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, textInfoWidget.getIcon_url());
        }
        if (!Intrinsics.e(textInfoWidget.getImage_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, textInfoWidget.getImage_url());
        }
        if (textInfoWidget.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, textInfoWidget.getCta());
        }
        if (!Intrinsics.e(textInfoWidget.getTrailing_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, textInfoWidget.getTrailing_icon_id());
        }
        if (textInfoWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 7, textInfoWidget.getAnalytics());
        }
        if (!Intrinsics.e(textInfoWidget.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, textInfoWidget.getId());
        }
        TextContainer.ADAPTER.asRepeated().encodeWithTag(protoWriter, 9, textInfoWidget.getText_containers());
        if (textInfoWidget.getWidget_theme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(protoWriter, 10, textInfoWidget.getWidget_theme());
        }
        if (textInfoWidget.getHide_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 11, Boolean.valueOf(textInfoWidget.getHide_separator()));
        }
        if (textInfoWidget.getAnalytics_info() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 12, textInfoWidget.getAnalytics_info());
        }
        if (textInfoWidget.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(protoWriter, 13, textInfoWidget.getScroll_anchor());
        }
        ((ProtoAdapter) this.f26823a.getF87262a()).encodeWithTag(protoWriter, 14, textInfoWidget.getMeta_info());
        if (textInfoWidget.getAdditional_info() != null) {
            AdditionalInfo.ADAPTER.encodeWithTag(protoWriter, 15, textInfoWidget.getAdditional_info());
        }
        if (textInfoWidget.getDescription_with_limiter() != null) {
            TextWithLimiter.ADAPTER.encodeWithTag(protoWriter, 16, textInfoWidget.getDescription_with_limiter());
        }
        if (textInfoWidget.getMargin() != null) {
            Margin.ADAPTER.encodeWithTag(protoWriter, 17, textInfoWidget.getMargin());
        }
        if (textInfoWidget.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 18, textInfoWidget.getPadding());
        }
        if (!Intrinsics.e(textInfoWidget.getText_alignment(), Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            Alignment.ADAPTER.encodeWithTag(protoWriter, 19, textInfoWidget.getText_alignment());
        }
        TextInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 20, textInfoWidget.getTitles());
        if (textInfoWidget.getAnimation_config() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(protoWriter, 21, textInfoWidget.getAnimation_config());
        }
        protoWriter.writeBytes(textInfoWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TextInfoWidget textInfoWidget = (TextInfoWidget) obj;
        int iE = textInfoWidget.unknownFields().e();
        if (textInfoWidget.getTitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, textInfoWidget.getTitle());
        }
        if (textInfoWidget.getDescription() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, textInfoWidget.getDescription());
        }
        if (!Intrinsics.e(textInfoWidget.getIcon_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, textInfoWidget.getIcon_url());
        }
        if (!Intrinsics.e(textInfoWidget.getImage_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, textInfoWidget.getImage_url());
        }
        if (textInfoWidget.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(5, textInfoWidget.getCta());
        }
        if (!Intrinsics.e(textInfoWidget.getTrailing_icon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, textInfoWidget.getTrailing_icon_id());
        }
        if (textInfoWidget.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(7, textInfoWidget.getAnalytics());
        }
        if (!Intrinsics.e(textInfoWidget.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, textInfoWidget.getId());
        }
        int iEncodedSizeWithTag = TextContainer.ADAPTER.asRepeated().encodedSizeWithTag(9, textInfoWidget.getText_containers()) + iE;
        if (textInfoWidget.getWidget_theme() != null) {
            iEncodedSizeWithTag += Layout.Theme.ADAPTER.encodedSizeWithTag(10, textInfoWidget.getWidget_theme());
        }
        if (textInfoWidget.getHide_separator()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(11, Boolean.valueOf(textInfoWidget.getHide_separator()));
        }
        if (textInfoWidget.getAnalytics_info() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(12, textInfoWidget.getAnalytics_info());
        }
        if (textInfoWidget.getScroll_anchor() != null) {
            iEncodedSizeWithTag += ScrollAnchor.ADAPTER.encodedSizeWithTag(13, textInfoWidget.getScroll_anchor());
        }
        int iEncodedSizeWithTag2 = ((ProtoAdapter) this.f26823a.getF87262a()).encodedSizeWithTag(14, textInfoWidget.getMeta_info()) + iEncodedSizeWithTag;
        if (textInfoWidget.getAdditional_info() != null) {
            iEncodedSizeWithTag2 += AdditionalInfo.ADAPTER.encodedSizeWithTag(15, textInfoWidget.getAdditional_info());
        }
        if (textInfoWidget.getDescription_with_limiter() != null) {
            iEncodedSizeWithTag2 += TextWithLimiter.ADAPTER.encodedSizeWithTag(16, textInfoWidget.getDescription_with_limiter());
        }
        if (textInfoWidget.getMargin() != null) {
            iEncodedSizeWithTag2 += Margin.ADAPTER.encodedSizeWithTag(17, textInfoWidget.getMargin());
        }
        if (textInfoWidget.getPadding() != null) {
            iEncodedSizeWithTag2 += Padding.ADAPTER.encodedSizeWithTag(18, textInfoWidget.getPadding());
        }
        if (!Intrinsics.e(textInfoWidget.getText_alignment(), Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            iEncodedSizeWithTag2 += Alignment.ADAPTER.encodedSizeWithTag(19, textInfoWidget.getText_alignment());
        }
        int iEncodedSizeWithTag3 = TextInfo.ADAPTER.asRepeated().encodedSizeWithTag(20, textInfoWidget.getTitles()) + iEncodedSizeWithTag2;
        return textInfoWidget.getAnimation_config() != null ? AnimationConfig.ADAPTER.encodedSizeWithTag(21, textInfoWidget.getAnimation_config()) + iEncodedSizeWithTag3 : iEncodedSizeWithTag3;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TextInfoWidget textInfoWidget = (TextInfoWidget) obj;
        TextInfo title = textInfoWidget.getTitle();
        TextInfo textInfoRedact = title != null ? TextInfo.ADAPTER.redact(title) : null;
        TextInfo description = textInfoWidget.getDescription();
        TextInfo textInfoRedact2 = description != null ? TextInfo.ADAPTER.redact(description) : null;
        Cta cta = textInfoWidget.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = textInfoWidget.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        List listM256redactElements = Internal.m256redactElements(textInfoWidget.getText_containers(), TextContainer.ADAPTER);
        Layout.Theme widget_theme = textInfoWidget.getWidget_theme();
        Layout.Theme themeRedact = widget_theme != null ? Layout.Theme.ADAPTER.redact(widget_theme) : null;
        Analytics analytics_info = textInfoWidget.getAnalytics_info();
        Analytics analyticsRedact2 = analytics_info != null ? Analytics.ADAPTER.redact(analytics_info) : null;
        ScrollAnchor scroll_anchor = textInfoWidget.getScroll_anchor();
        ScrollAnchor scrollAnchorRedact = scroll_anchor != null ? ScrollAnchor.ADAPTER.redact(scroll_anchor) : null;
        AdditionalInfo additional_info = textInfoWidget.getAdditional_info();
        AdditionalInfo additionalInfoRedact = additional_info != null ? AdditionalInfo.ADAPTER.redact(additional_info) : null;
        TextWithLimiter description_with_limiter = textInfoWidget.getDescription_with_limiter();
        TextWithLimiter textWithLimiterRedact = description_with_limiter != null ? TextWithLimiter.ADAPTER.redact(description_with_limiter) : null;
        Margin margin = textInfoWidget.getMargin();
        Margin marginRedact = margin != null ? Margin.ADAPTER.redact(margin) : null;
        Padding padding = textInfoWidget.getPadding();
        Padding paddingRedact = padding != null ? Padding.ADAPTER.redact(padding) : null;
        List listM256redactElements2 = Internal.m256redactElements(textInfoWidget.getTitles(), TextInfo.ADAPTER);
        AnimationConfig animation_config = textInfoWidget.getAnimation_config();
        return TextInfoWidget.a(textInfoWidget, textInfoRedact, textInfoRedact2, ctaRedact, analyticsRedact, listM256redactElements, themeRedact, analyticsRedact2, scrollAnchorRedact, additionalInfoRedact, textWithLimiterRedact, marginRedact, paddingRedact, listM256redactElements2, animation_config != null ? AnimationConfig.ADAPTER.redact(animation_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TextInfoWidget textInfoWidget = (TextInfoWidget) obj;
        reverseProtoWriter.writeBytes(textInfoWidget.unknownFields());
        if (textInfoWidget.getAnimation_config() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 21, textInfoWidget.getAnimation_config());
        }
        ProtoAdapter<TextInfo> protoAdapter = TextInfo.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 20, textInfoWidget.getTitles());
        if (!Intrinsics.e(textInfoWidget.getText_alignment(), Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            Alignment.ADAPTER.encodeWithTag(reverseProtoWriter, 19, textInfoWidget.getText_alignment());
        }
        if (textInfoWidget.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 18, textInfoWidget.getPadding());
        }
        if (textInfoWidget.getMargin() != null) {
            Margin.ADAPTER.encodeWithTag(reverseProtoWriter, 17, textInfoWidget.getMargin());
        }
        if (textInfoWidget.getDescription_with_limiter() != null) {
            TextWithLimiter.ADAPTER.encodeWithTag(reverseProtoWriter, 16, textInfoWidget.getDescription_with_limiter());
        }
        if (textInfoWidget.getAdditional_info() != null) {
            AdditionalInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 15, textInfoWidget.getAdditional_info());
        }
        ((ProtoAdapter) this.f26823a.getF87262a()).encodeWithTag(reverseProtoWriter, 14, textInfoWidget.getMeta_info());
        if (textInfoWidget.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(reverseProtoWriter, 13, textInfoWidget.getScroll_anchor());
        }
        if (textInfoWidget.getAnalytics_info() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 12, textInfoWidget.getAnalytics_info());
        }
        if (textInfoWidget.getHide_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 11, Boolean.valueOf(textInfoWidget.getHide_separator()));
        }
        if (textInfoWidget.getWidget_theme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(reverseProtoWriter, 10, textInfoWidget.getWidget_theme());
        }
        TextContainer.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 9, textInfoWidget.getText_containers());
        if (!Intrinsics.e(textInfoWidget.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, textInfoWidget.getId());
        }
        if (textInfoWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 7, textInfoWidget.getAnalytics());
        }
        if (!Intrinsics.e(textInfoWidget.getTrailing_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, textInfoWidget.getTrailing_icon_id());
        }
        if (textInfoWidget.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, textInfoWidget.getCta());
        }
        if (!Intrinsics.e(textInfoWidget.getImage_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, textInfoWidget.getImage_url());
        }
        if (!Intrinsics.e(textInfoWidget.getIcon_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, textInfoWidget.getIcon_url());
        }
        if (textInfoWidget.getDescription() != null) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, textInfoWidget.getDescription());
        }
        if (textInfoWidget.getTitle() != null) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 1, textInfoWidget.getTitle());
        }
    }
}
