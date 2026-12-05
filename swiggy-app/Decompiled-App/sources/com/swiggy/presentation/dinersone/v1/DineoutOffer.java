package com.swiggy.presentation.dinersone.v1;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.RichText;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.TooltipV2;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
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
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b8\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0099\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0018\u0012\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00180 \u0012\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050 \u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\b\b\u0002\u0010&\u001a\u00020%\u0012\b\b\u0002\u0010'\u001a\u00020%\u0012\b\b\u0002\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u00101R \u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010/\u0012\u0004\b3\u00104\u001a\u0004\b2\u00101R\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b5\u00101R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00106\u001a\u0004\b7\u00108R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00109\u001a\u0004\b:\u0010;R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010<\u001a\u0004\b=\u0010>R\u001a\u0010\u000f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010/\u001a\u0004\b?\u00101R\u001a\u0010\u0010\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010/\u001a\u0004\b@\u00101R\u001a\u0010\u0011\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010/\u001a\u0004\bA\u00101R\u001a\u0010\u0013\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010B\u001a\u0004\b\u0013\u0010CR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010D\u001a\u0004\bE\u0010FR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010G\u001a\u0004\bH\u0010IR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010J\u001a\u0004\bK\u0010LR\u001a\u0010\u001a\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010/\u001a\u0004\bM\u00101R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010N\u001a\u0004\bO\u0010PR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010Q\u001a\u0004\bR\u0010SR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010J\u001a\u0004\bT\u0010LR\u001c\u0010$\u001a\u0004\u0018\u00010#8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010U\u001a\u0004\bV\u0010WR\u001a\u0010&\u001a\u00020%8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010X\u001a\u0004\bY\u0010ZR\u001a\u0010'\u001a\u00020%8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010X\u001a\u0004\b[\u0010ZR \u0010!\u001a\b\u0012\u0004\u0012\u00020\u00180 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\\\u001a\u0004\b]\u0010^R \u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\\\u001a\u0004\b_\u0010^¨\u0006`"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DineoutOffer;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Header;", "header_", "", "type", EntityTileTextContainer.TITLE, "subtitle", "Lcom/swiggy/presentation/dinersone/v1/TermsAndConditions;", "tnc", "Lcom/swiggy/presentation/dinersone/v1/DineoutOfferCoupon;", FirebaseAnalytics.Param.COUPON, "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "adjoining_subtext", "subtext_color", "", "is_available", "Lcom/swiggy/presentation/dinersone/v1/StyleInfo;", "style_info", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "secondary_subtext", "Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "offer_logo", "timing_description", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "text_info", "offer_theme", "", "offer_callout", "offer_ids", "Lcom/swiggy/gandalf/widgets/v2/TooltipV2;", "offer_tooltip", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "title_font", "subtitle_font", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Header;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/dinersone/v1/TermsAndConditions;Lcom/swiggy/presentation/dinersone/v1/DineoutOfferCoupon;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/swiggy/presentation/dinersone/v1/StyleInfo;Lcom/swiggy/gandalf/widgets/v2/RichText;Lcom/swiggy/presentation/dinersone/v1/LogoCtx;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/presentation/dinersone/v1/LogoCtx;Ljava/util/List;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/TooltipV2;Lcom/swiggy/gandalf/widgets/v2/FontName;Lcom/swiggy/gandalf/widgets/v2/FontName;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Header;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/Header;", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "getTitle", "getTitle$annotations", "()V", "getSubtitle", "Lcom/swiggy/presentation/dinersone/v1/TermsAndConditions;", "getTnc", "()Lcom/swiggy/presentation/dinersone/v1/TermsAndConditions;", "Lcom/swiggy/presentation/dinersone/v1/DineoutOfferCoupon;", "getCoupon", "()Lcom/swiggy/presentation/dinersone/v1/DineoutOfferCoupon;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getDescription", "getAdjoining_subtext", "getSubtext_color", "Z", "()Z", "Lcom/swiggy/presentation/dinersone/v1/StyleInfo;", "getStyle_info", "()Lcom/swiggy/presentation/dinersone/v1/StyleInfo;", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "getSecondary_subtext", "()Lcom/swiggy/gandalf/widgets/v2/RichText;", "Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "getOffer_logo", "()Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "getTiming_description", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText_info", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getOffer_theme", "Lcom/swiggy/gandalf/widgets/v2/TooltipV2;", "getOffer_tooltip", "()Lcom/swiggy/gandalf/widgets/v2/TooltipV2;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getTitle_font", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "getSubtitle_font", "Ljava/util/List;", "getOffer_callout", "()Ljava/util/List;", "getOffer_ids", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutOffer extends Message {

    @NotNull
    public static final ProtoAdapter<DineoutOffer> ADAPTER = new k0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DineoutOffer.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.DineoutOffer", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "adjoiningSubtext", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String adjoining_subtext;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DineoutOfferCoupon#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final DineoutOfferCoupon coupon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String description;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Header header_;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isAvailable", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final boolean is_available;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.LogoCtx#ADAPTER", jsonName = "offerCallout", label = WireField.Label.REPEATED, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    @NotNull
    private final List<LogoCtx> offer_callout;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerIds", label = WireField.Label.REPEATED, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    @NotNull
    private final List<String> offer_ids;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.LogoCtx#ADAPTER", jsonName = "offerLogo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final LogoCtx offer_logo;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.LogoCtx#ADAPTER", jsonName = "offerTheme", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    private final LogoCtx offer_theme;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TooltipV2#ADAPTER", jsonName = "offerTooltip", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
    private final TooltipV2 offer_tooltip;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RichText#ADAPTER", jsonName = "secondarySubtext", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final RichText secondary_subtext;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.StyleInfo#ADAPTER", jsonName = "styleInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final StyleInfo style_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subtextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String subtext_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "subtitleFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 23)
    @NotNull
    private final FontName subtitle_font;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "textInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    private final TextInfo text_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "timingDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final String timing_description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "titleFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 22)
    @NotNull
    private final FontName title_font;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.TermsAndConditions#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final TermsAndConditions tnc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String type;

    public DineoutOffer(Header header, String str, String str2, String str3, TermsAndConditions termsAndConditions, DineoutOfferCoupon dineoutOfferCoupon, Cta cta, String str4, String str5, String str6, boolean z, StyleInfo styleInfo, RichText richText, LogoCtx logoCtx, String str7, Analytics analytics, TextInfo textInfo, LogoCtx logoCtx2, List list, List list2, TooltipV2 tooltipV2, FontName fontName, FontName fontName2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : header, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? null : termsAndConditions, (i2 & 32) != 0 ? null : dineoutOfferCoupon, (i2 & 64) != 0 ? null : cta, (i2 & 128) != 0 ? "" : str4, (i2 & 256) != 0 ? "" : str5, (i2 & 512) != 0 ? "" : str6, (i2 & 1024) != 0 ? false : z, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : styleInfo, (i2 & 4096) != 0 ? null : richText, (i2 & 8192) != 0 ? null : logoCtx, (i2 & 16384) == 0 ? str7 : "", (32768 & i2) != 0 ? null : analytics, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : textInfo, (i2 & 131072) != 0 ? null : logoCtx2, (i2 & 262144) != 0 ? EmptyList.f87280a : list, (i2 & 524288) != 0 ? EmptyList.f87280a : list2, (i2 & 1048576) != 0 ? null : tooltipV2, (i2 & 2097152) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 4194304) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName2, (i2 & 8388608) != 0 ? ByteString.f88811d : byteString);
    }

    public static DineoutOffer a(DineoutOffer dineoutOffer, Header header, TermsAndConditions termsAndConditions, DineoutOfferCoupon dineoutOfferCoupon, Cta cta, StyleInfo styleInfo, RichText richText, LogoCtx logoCtx, Analytics analytics, TextInfo textInfo, LogoCtx logoCtx2, List list, TooltipV2 tooltipV2, ByteString byteString) {
        String str = dineoutOffer.type;
        String str2 = dineoutOffer.title;
        String str3 = dineoutOffer.subtitle;
        String str4 = dineoutOffer.description;
        String str5 = dineoutOffer.adjoining_subtext;
        String str6 = dineoutOffer.subtext_color;
        boolean z = dineoutOffer.is_available;
        String str7 = dineoutOffer.timing_description;
        List<String> list2 = dineoutOffer.offer_ids;
        FontName fontName = dineoutOffer.title_font;
        FontName fontName2 = dineoutOffer.subtitle_font;
        dineoutOffer.getClass();
        return new DineoutOffer(header, str, str2, str3, termsAndConditions, dineoutOfferCoupon, cta, str4, str5, str6, z, styleInfo, richText, logoCtx, str7, analytics, textInfo, logoCtx2, list, list2, tooltipV2, fontName, fontName2, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getTitle$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DineoutOffer)) {
            return false;
        }
        DineoutOffer dineoutOffer = (DineoutOffer) obj;
        return Intrinsics.e(unknownFields(), dineoutOffer.unknownFields()) && Intrinsics.e(this.header_, dineoutOffer.header_) && Intrinsics.e(this.type, dineoutOffer.type) && Intrinsics.e(this.title, dineoutOffer.title) && Intrinsics.e(this.subtitle, dineoutOffer.subtitle) && Intrinsics.e(this.tnc, dineoutOffer.tnc) && Intrinsics.e(this.coupon, dineoutOffer.coupon) && Intrinsics.e(this.cta, dineoutOffer.cta) && Intrinsics.e(this.description, dineoutOffer.description) && Intrinsics.e(this.adjoining_subtext, dineoutOffer.adjoining_subtext) && Intrinsics.e(this.subtext_color, dineoutOffer.subtext_color) && this.is_available == dineoutOffer.is_available && Intrinsics.e(this.style_info, dineoutOffer.style_info) && Intrinsics.e(this.secondary_subtext, dineoutOffer.secondary_subtext) && Intrinsics.e(this.offer_logo, dineoutOffer.offer_logo) && Intrinsics.e(this.timing_description, dineoutOffer.timing_description) && Intrinsics.e(this.analytics, dineoutOffer.analytics) && Intrinsics.e(this.text_info, dineoutOffer.text_info) && Intrinsics.e(this.offer_theme, dineoutOffer.offer_theme) && Intrinsics.e(this.offer_callout, dineoutOffer.offer_callout) && Intrinsics.e(this.offer_ids, dineoutOffer.offer_ids) && Intrinsics.e(this.offer_tooltip, dineoutOffer.offer_tooltip) && Intrinsics.e(this.title_font, dineoutOffer.title_font) && Intrinsics.e(this.subtitle_font, dineoutOffer.subtitle_font);
    }

    @NotNull
    public final String getAdjoining_subtext() {
        return this.adjoining_subtext;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final DineoutOfferCoupon getCoupon() {
        return this.coupon;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final Header getHeader_() {
        return this.header_;
    }

    @NotNull
    public final List<LogoCtx> getOffer_callout() {
        return this.offer_callout;
    }

    @NotNull
    public final List<String> getOffer_ids() {
        return this.offer_ids;
    }

    public final LogoCtx getOffer_logo() {
        return this.offer_logo;
    }

    public final LogoCtx getOffer_theme() {
        return this.offer_theme;
    }

    public final TooltipV2 getOffer_tooltip() {
        return this.offer_tooltip;
    }

    public final RichText getSecondary_subtext() {
        return this.secondary_subtext;
    }

    public final StyleInfo getStyle_info() {
        return this.style_info;
    }

    @NotNull
    public final String getSubtext_color() {
        return this.subtext_color;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final FontName getSubtitle_font() {
        return this.subtitle_font;
    }

    public final TextInfo getText_info() {
        return this.text_info;
    }

    @NotNull
    public final String getTiming_description() {
        return this.timing_description;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final FontName getTitle_font() {
        return this.title_font;
    }

    public final TermsAndConditions getTnc() {
        return this.tnc;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Header header = this.header_;
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b((iHashCode + (header != null ? header.hashCode() : 0)) * 37, 37, this.type), 37, this.title), 37, this.subtitle);
        TermsAndConditions termsAndConditions = this.tnc;
        int iHashCode2 = (iB + (termsAndConditions != null ? termsAndConditions.hashCode() : 0)) * 37;
        DineoutOfferCoupon dineoutOfferCoupon = this.coupon;
        int iHashCode3 = (iHashCode2 + (dineoutOfferCoupon != null ? dineoutOfferCoupon.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iC = defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b((iHashCode3 + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.description), 37, this.adjoining_subtext), 37, this.subtext_color), 37, this.is_available);
        StyleInfo styleInfo = this.style_info;
        int iHashCode4 = (iC + (styleInfo != null ? styleInfo.hashCode() : 0)) * 37;
        RichText richText = this.secondary_subtext;
        int iHashCode5 = (iHashCode4 + (richText != null ? richText.hashCode() : 0)) * 37;
        LogoCtx logoCtx = this.offer_logo;
        int iB2 = defpackage.w.b((iHashCode5 + (logoCtx != null ? logoCtx.hashCode() : 0)) * 37, 37, this.timing_description);
        Analytics analytics = this.analytics;
        int iHashCode6 = (iB2 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        TextInfo textInfo = this.text_info;
        int iHashCode7 = (iHashCode6 + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        LogoCtx logoCtx2 = this.offer_theme;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iHashCode7 + (logoCtx2 != null ? logoCtx2.hashCode() : 0)) * 37, 37, this.offer_callout), 37, this.offer_ids);
        TooltipV2 tooltipV2 = this.offer_tooltip;
        int iHashCode8 = this.subtitle_font.hashCode() + com.swiggy.assure.v1.x0.a(this.title_font, (iD + (tooltipV2 != null ? tooltipV2.hashCode() : 0)) * 37, 37);
        this.hashCode = iHashCode8;
        return iHashCode8;
    }

    /* JADX INFO: renamed from: is_available, reason: from getter */
    public final boolean getIs_available() {
        return this.is_available;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Header header = this.header_;
        if (header != null) {
            com.swiggy.gandalf.widgets.v2.h.x("header_=", header, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        TermsAndConditions termsAndConditions = this.tnc;
        if (termsAndConditions != null) {
            arrayList.add("tnc=" + termsAndConditions);
        }
        DineoutOfferCoupon dineoutOfferCoupon = this.coupon;
        if (dineoutOfferCoupon != null) {
            arrayList.add("coupon=" + dineoutOfferCoupon);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        com.google.android.gms.internal.ads.a.v("adjoining_subtext=", Internal.sanitize(this.adjoining_subtext), arrayList);
        com.google.android.gms.internal.ads.a.v("subtext_color=", Internal.sanitize(this.subtext_color), arrayList);
        com.appsflyer.internal.k.y("is_available=", arrayList, this.is_available);
        StyleInfo styleInfo = this.style_info;
        if (styleInfo != null) {
            arrayList.add("style_info=" + styleInfo);
        }
        RichText richText = this.secondary_subtext;
        if (richText != null) {
            arrayList.add("secondary_subtext=" + richText);
        }
        LogoCtx logoCtx = this.offer_logo;
        if (logoCtx != null) {
            arrayList.add("offer_logo=" + logoCtx);
        }
        com.google.android.gms.internal.ads.a.v("timing_description=", Internal.sanitize(this.timing_description), arrayList);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        TextInfo textInfo = this.text_info;
        if (textInfo != null) {
            com.swiggy.gandalf.widgets.v2.h.z("text_info=", textInfo, arrayList);
        }
        LogoCtx logoCtx2 = this.offer_theme;
        if (logoCtx2 != null) {
            arrayList.add("offer_theme=" + logoCtx2);
        }
        if (!this.offer_callout.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("offer_callout=", arrayList, this.offer_callout);
        }
        if (!this.offer_ids.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("offer_ids=", Internal.sanitize(this.offer_ids), arrayList);
        }
        TooltipV2 tooltipV2 = this.offer_tooltip;
        if (tooltipV2 != null) {
            arrayList.add("offer_tooltip=" + tooltipV2);
        }
        com.google.android.gms.internal.ads.a.s("title_font=", this.title_font, arrayList);
        com.google.android.gms.internal.ads.a.s("subtitle_font=", this.subtitle_font, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "DineoutOffer{", "}", null, 56);
    }

    public DineoutOffer() {
        this(null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 16777215, null);
    }

    public DineoutOffer(Header header, @NotNull String str, @NotNull String str2, @NotNull String str3, TermsAndConditions termsAndConditions, DineoutOfferCoupon dineoutOfferCoupon, Cta cta, @NotNull String str4, @NotNull String str5, @NotNull String str6, boolean z, StyleInfo styleInfo, RichText richText, LogoCtx logoCtx, @NotNull String str7, Analytics analytics, TextInfo textInfo, LogoCtx logoCtx2, @NotNull List<LogoCtx> list, @NotNull List<String> list2, TooltipV2 tooltipV2, @NotNull FontName fontName, @NotNull FontName fontName2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_ = header;
        this.type = str;
        this.title = str2;
        this.subtitle = str3;
        this.tnc = termsAndConditions;
        this.coupon = dineoutOfferCoupon;
        this.cta = cta;
        this.description = str4;
        this.adjoining_subtext = str5;
        this.subtext_color = str6;
        this.is_available = z;
        this.style_info = styleInfo;
        this.secondary_subtext = richText;
        this.offer_logo = logoCtx;
        this.timing_description = str7;
        this.analytics = analytics;
        this.text_info = textInfo;
        this.offer_theme = logoCtx2;
        this.offer_tooltip = tooltipV2;
        this.title_font = fontName;
        this.subtitle_font = fontName2;
        this.offer_callout = Internal.immutableCopyOf("offer_callout", list);
        this.offer_ids = Internal.immutableCopyOf("offer_ids", list2);
    }
}
