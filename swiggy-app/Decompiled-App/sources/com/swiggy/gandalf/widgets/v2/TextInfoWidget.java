package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b7\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0093\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\b\u0002\u0010$\u001a\u00020#\u0012\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\b\b\u0002\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010,\u001a\u0004\b-\u0010.R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b/\u0010.R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\b1\u00102R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b3\u00102R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00104\u001a\u0004\b5\u00106R\u001a\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00100\u001a\u0004\b7\u00102R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00108\u001a\u0004\b9\u0010:R\u001a\u0010\u000e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00100\u001a\u0004\b;\u00102R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010<\u001a\u0004\b=\u0010>R\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010?\u001a\u0004\b@\u0010AR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00108\u001a\u0004\bB\u0010:R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010C\u001a\u0004\bD\u0010ER\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010F\u001a\u0004\bG\u0010HR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010I\u001a\u0004\bJ\u0010KR\u001c\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010L\u001a\u0004\bM\u0010NR\u001c\u0010\"\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010O\u001a\u0004\bP\u0010QR\u001a\u0010$\u001a\u00020#8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010R\u001a\u0004\bS\u0010TR\u001c\u0010'\u001a\u0004\u0018\u00010&8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010U\u001a\u0004\bV\u0010WR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010X\u001a\u0004\bY\u0010ZR&\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010[\u001a\u0004\b\\\u0010]R \u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010X\u001a\u0004\b^\u0010Z¨\u0006_"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextInfoWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", EntityTileTextContainer.TITLE, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "icon_url", "image_url", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "trailing_icon_id", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "id", "", "Lcom/swiggy/gandalf/widgets/v2/TextContainer;", "text_containers", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "widget_theme", "", "hide_separator", "analytics_info", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "scroll_anchor", "", "meta_info", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo;", "additional_info", "Lcom/swiggy/gandalf/widgets/v2/TextWithLimiter;", "description_with_limiter", "Lcom/swiggy/gandalf/widgets/v2/Margin;", "margin", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "padding", "Lcom/swiggy/gandalf/widgets/v2/Alignment;", "text_alignment", "titles", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "animation_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;ZLcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;Ljava/util/Map;Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo;Lcom/swiggy/gandalf/widgets/v2/TextWithLimiter;Lcom/swiggy/gandalf/widgets/v2/Margin;Lcom/swiggy/gandalf/widgets/v2/Padding;Lcom/swiggy/gandalf/widgets/v2/Alignment;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getDescription", "Ljava/lang/String;", "getIcon_url", "()Ljava/lang/String;", "getImage_url", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getTrailing_icon_id", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getId", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "getWidget_theme", "()Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "Z", "getHide_separator", "()Z", "getAnalytics_info", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "getScroll_anchor", "()Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo;", "getAdditional_info", "()Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo;", "Lcom/swiggy/gandalf/widgets/v2/TextWithLimiter;", "getDescription_with_limiter", "()Lcom/swiggy/gandalf/widgets/v2/TextWithLimiter;", "Lcom/swiggy/gandalf/widgets/v2/Margin;", "getMargin", "()Lcom/swiggy/gandalf/widgets/v2/Margin;", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getPadding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "Lcom/swiggy/gandalf/widgets/v2/Alignment;", "getText_alignment", "()Lcom/swiggy/gandalf/widgets/v2/Alignment;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "getAnimation_config", "()Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "Ljava/util/List;", "getText_containers", "()Ljava/util/List;", "Ljava/util/Map;", "getMeta_info", "()Ljava/util/Map;", "getTitles", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TextInfoWidget extends Message {

    @NotNull
    public static final ProtoAdapter<TextInfoWidget> ADAPTER = new dp(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TextInfoWidget.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AdditionalInfo#ADAPTER", jsonName = "additionalInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final AdditionalInfo additional_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", jsonName = "analyticsInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final Analytics analytics_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AnimationConfig#ADAPTER", jsonName = "animationConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
    private final AnimationConfig animation_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TextInfo description;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextWithLimiter#ADAPTER", jsonName = "descriptionWithLimiter", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final TextWithLimiter description_with_limiter;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hideSeparator", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final boolean hide_separator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String image_url;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Margin#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    private final Margin margin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "metaInfo", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 13, tag = 14)
    @NotNull
    private final Map<String, String> meta_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    private final Padding padding;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ScrollAnchor#ADAPTER", jsonName = "scrollAnchor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final ScrollAnchor scroll_anchor;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Alignment#ADAPTER", jsonName = "textAlignment", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    @NotNull
    private final Alignment text_alignment;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextContainer#ADAPTER", jsonName = "textContainers", label = WireField.Label.REPEATED, schemaIndex = 8, tag = 9)
    @NotNull
    private final List<TextContainer> text_containers;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextInfo title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    @NotNull
    private final List<TextInfo> titles;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "trailingIconId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String trailing_icon_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$Theme#ADAPTER", jsonName = "widgetTheme", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final Layout.Theme widget_theme;

    public TextInfoWidget(TextInfo textInfo, TextInfo textInfo2, String str, String str2, Cta cta, String str3, Analytics analytics, String str4, List list, Layout.Theme theme, boolean z, Analytics analytics2, ScrollAnchor scrollAnchor, Map map, AdditionalInfo additionalInfo, TextWithLimiter textWithLimiter, Margin margin, Padding padding, Alignment alignment, List list2, AnimationConfig animationConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? null : textInfo2, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? "" : str3, (i2 & 64) != 0 ? null : analytics, (i2 & 128) == 0 ? str4 : "", (i2 & 256) != 0 ? EmptyList.f87280a : list, (i2 & 512) != 0 ? null : theme, (i2 & 1024) != 0 ? false : z, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : analytics2, (i2 & 4096) != 0 ? null : scrollAnchor, (i2 & 8192) != 0 ? kotlin.collections.p0.c() : map, (i2 & 16384) != 0 ? null : additionalInfo, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : textWithLimiter, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : margin, (i2 & 131072) != 0 ? null : padding, (i2 & 262144) != 0 ? Alignment.ALIGNMENT_INVALID.INSTANCE : alignment, (i2 & 524288) != 0 ? EmptyList.f87280a : list2, (i2 & 1048576) != 0 ? null : animationConfig, (i2 & 2097152) != 0 ? ByteString.f88811d : byteString);
    }

    public static TextInfoWidget a(TextInfoWidget textInfoWidget, TextInfo textInfo, TextInfo textInfo2, Cta cta, Analytics analytics, List list, Layout.Theme theme, Analytics analytics2, ScrollAnchor scrollAnchor, AdditionalInfo additionalInfo, TextWithLimiter textWithLimiter, Margin margin, Padding padding, List list2, AnimationConfig animationConfig, ByteString byteString) {
        String str = textInfoWidget.icon_url;
        String str2 = textInfoWidget.image_url;
        String str3 = textInfoWidget.trailing_icon_id;
        String str4 = textInfoWidget.id;
        boolean z = textInfoWidget.hide_separator;
        Map<String, String> map = textInfoWidget.meta_info;
        Alignment alignment = textInfoWidget.text_alignment;
        textInfoWidget.getClass();
        return new TextInfoWidget(textInfo, textInfo2, str, str2, cta, str3, analytics, str4, list, theme, z, analytics2, scrollAnchor, map, additionalInfo, textWithLimiter, margin, padding, alignment, list2, animationConfig, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextInfoWidget)) {
            return false;
        }
        TextInfoWidget textInfoWidget = (TextInfoWidget) obj;
        return Intrinsics.e(unknownFields(), textInfoWidget.unknownFields()) && Intrinsics.e(this.title, textInfoWidget.title) && Intrinsics.e(this.description, textInfoWidget.description) && Intrinsics.e(this.icon_url, textInfoWidget.icon_url) && Intrinsics.e(this.image_url, textInfoWidget.image_url) && Intrinsics.e(this.cta, textInfoWidget.cta) && Intrinsics.e(this.trailing_icon_id, textInfoWidget.trailing_icon_id) && Intrinsics.e(this.analytics, textInfoWidget.analytics) && Intrinsics.e(this.id, textInfoWidget.id) && Intrinsics.e(this.text_containers, textInfoWidget.text_containers) && Intrinsics.e(this.widget_theme, textInfoWidget.widget_theme) && this.hide_separator == textInfoWidget.hide_separator && Intrinsics.e(this.analytics_info, textInfoWidget.analytics_info) && Intrinsics.e(this.scroll_anchor, textInfoWidget.scroll_anchor) && Intrinsics.e(this.meta_info, textInfoWidget.meta_info) && Intrinsics.e(this.additional_info, textInfoWidget.additional_info) && Intrinsics.e(this.description_with_limiter, textInfoWidget.description_with_limiter) && Intrinsics.e(this.margin, textInfoWidget.margin) && Intrinsics.e(this.padding, textInfoWidget.padding) && Intrinsics.e(this.text_alignment, textInfoWidget.text_alignment) && Intrinsics.e(this.titles, textInfoWidget.titles) && Intrinsics.e(this.animation_config, textInfoWidget.animation_config);
    }

    public final AdditionalInfo getAdditional_info() {
        return this.additional_info;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final Analytics getAnalytics_info() {
        return this.analytics_info;
    }

    public final AnimationConfig getAnimation_config() {
        return this.animation_config;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final TextInfo getDescription() {
        return this.description;
    }

    public final TextWithLimiter getDescription_with_limiter() {
        return this.description_with_limiter;
    }

    public final boolean getHide_separator() {
        return this.hide_separator;
    }

    @NotNull
    public final String getIcon_url() {
        return this.icon_url;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImage_url() {
        return this.image_url;
    }

    public final Margin getMargin() {
        return this.margin;
    }

    @NotNull
    public final Map<String, String> getMeta_info() {
        return this.meta_info;
    }

    public final Padding getPadding() {
        return this.padding;
    }

    public final ScrollAnchor getScroll_anchor() {
        return this.scroll_anchor;
    }

    @NotNull
    public final Alignment getText_alignment() {
        return this.text_alignment;
    }

    @NotNull
    public final List<TextContainer> getText_containers() {
        return this.text_containers;
    }

    public final TextInfo getTitle() {
        return this.title;
    }

    @NotNull
    public final List<TextInfo> getTitles() {
        return this.titles;
    }

    @NotNull
    public final String getTrailing_icon_id() {
        return this.trailing_icon_id;
    }

    public final Layout.Theme getWidget_theme() {
        return this.widget_theme;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TextInfo textInfo = this.title;
        int iHashCode2 = (iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        TextInfo textInfo2 = this.description;
        int iB = defpackage.w.b(defpackage.w.b((iHashCode2 + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37, 37, this.icon_url), 37, this.image_url);
        Cta cta = this.cta;
        int iB2 = defpackage.w.b((iB + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.trailing_icon_id);
        Analytics analytics = this.analytics;
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b((iB2 + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.id), 37, this.text_containers);
        Layout.Theme theme = this.widget_theme;
        int iC = defpackage.w.c((iD + (theme != null ? theme.hashCode() : 0)) * 37, 37, this.hide_separator);
        Analytics analytics2 = this.analytics_info;
        int iHashCode3 = (iC + (analytics2 != null ? analytics2.hashCode() : 0)) * 37;
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        int iD2 = androidx.activity.a.d(this.meta_info, (iHashCode3 + (scrollAnchor != null ? scrollAnchor.hashCode() : 0)) * 37, 37);
        AdditionalInfo additionalInfo = this.additional_info;
        int iHashCode4 = (iD2 + (additionalInfo != null ? additionalInfo.hashCode() : 0)) * 37;
        TextWithLimiter textWithLimiter = this.description_with_limiter;
        int iHashCode5 = (iHashCode4 + (textWithLimiter != null ? textWithLimiter.hashCode() : 0)) * 37;
        Margin margin = this.margin;
        int iHashCode6 = (iHashCode5 + (margin != null ? margin.hashCode() : 0)) * 37;
        Padding padding = this.padding;
        int iD3 = androidx.camera.camera2.internal.l.d((this.text_alignment.hashCode() + ((iHashCode6 + (padding != null ? padding.hashCode() : 0)) * 37)) * 37, 37, this.titles);
        AnimationConfig animationConfig = this.animation_config;
        int iHashCode7 = iD3 + (animationConfig != null ? animationConfig.hashCode() : 0);
        this.hashCode = iHashCode7;
        return iHashCode7;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        TextInfo textInfo = this.title;
        if (textInfo != null) {
            h.z("title=", textInfo, arrayList);
        }
        TextInfo textInfo2 = this.description;
        if (textInfo2 != null) {
            h.z("description=", textInfo2, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("icon_url=", Internal.sanitize(this.icon_url), arrayList);
        com.google.android.gms.internal.ads.a.v("image_url=", Internal.sanitize(this.image_url), arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("trailing_icon_id=", Internal.sanitize(this.trailing_icon_id), arrayList);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        if (!this.text_containers.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("text_containers=", arrayList, this.text_containers);
        }
        Layout.Theme theme = this.widget_theme;
        if (theme != null) {
            arrayList.add("widget_theme=" + theme);
        }
        com.appsflyer.internal.k.y("hide_separator=", arrayList, this.hide_separator);
        Analytics analytics2 = this.analytics_info;
        if (analytics2 != null) {
            com.google.android.gms.internal.ads.a.r("analytics_info=", analytics2, arrayList);
        }
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        if (scrollAnchor != null) {
            arrayList.add("scroll_anchor=" + scrollAnchor);
        }
        if (!this.meta_info.isEmpty()) {
            com.swiggy.assure.v1.x0.A("meta_info=", this.meta_info, arrayList);
        }
        AdditionalInfo additionalInfo = this.additional_info;
        if (additionalInfo != null) {
            arrayList.add("additional_info=" + additionalInfo);
        }
        TextWithLimiter textWithLimiter = this.description_with_limiter;
        if (textWithLimiter != null) {
            arrayList.add("description_with_limiter=" + textWithLimiter);
        }
        Margin margin = this.margin;
        if (margin != null) {
            arrayList.add("margin=" + margin);
        }
        Padding padding = this.padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("padding=", padding, arrayList);
        }
        arrayList.add("text_alignment=" + this.text_alignment);
        if (!this.titles.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("titles=", arrayList, this.titles);
        }
        AnimationConfig animationConfig = this.animation_config;
        if (animationConfig != null) {
            arrayList.add("animation_config=" + animationConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "TextInfoWidget{", "}", null, 56);
    }

    public TextInfoWidget() {
        this(null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
    }

    public TextInfoWidget(TextInfo textInfo, TextInfo textInfo2, @NotNull String str, @NotNull String str2, Cta cta, @NotNull String str3, Analytics analytics, @NotNull String str4, @NotNull List<TextContainer> list, Layout.Theme theme, boolean z, Analytics analytics2, ScrollAnchor scrollAnchor, @NotNull Map<String, String> map, AdditionalInfo additionalInfo, TextWithLimiter textWithLimiter, Margin margin, Padding padding, @NotNull Alignment alignment, @NotNull List<TextInfo> list2, AnimationConfig animationConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = textInfo;
        this.description = textInfo2;
        this.icon_url = str;
        this.image_url = str2;
        this.cta = cta;
        this.trailing_icon_id = str3;
        this.analytics = analytics;
        this.id = str4;
        this.widget_theme = theme;
        this.hide_separator = z;
        this.analytics_info = analytics2;
        this.scroll_anchor = scrollAnchor;
        this.additional_info = additionalInfo;
        this.description_with_limiter = textWithLimiter;
        this.margin = margin;
        this.padding = padding;
        this.text_alignment = alignment;
        this.animation_config = animationConfig;
        this.text_containers = Internal.immutableCopyOf("text_containers", list);
        this.meta_info = Internal.immutableCopyOf("meta_info", map);
        this.titles = Internal.immutableCopyOf("titles", list2);
    }
}
