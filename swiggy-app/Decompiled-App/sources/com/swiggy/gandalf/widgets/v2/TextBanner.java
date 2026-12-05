package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bµ\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b*\u0010)R\u001a\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b+\u0010)R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010/\u001a\u0004\b0\u00101R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00102\u001a\u0004\b3\u00104R\u001a\u0010\u0011\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010'\u001a\u0004\b5\u0010)R\u001a\u0010\u0012\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010'\u001a\u0004\b6\u0010)R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00107\u001a\u0004\b8\u00109R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010\u0018\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010\u001a\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010@\u001a\u0004\bA\u0010BR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010C\u001a\u0004\bD\u0010E¨\u0006F"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBanner;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/RichText;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "", "bg_colour", "icon_url", "border_colour", "Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;", "background_gradient", "Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType;", "display_type", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "icon_style", "subtitle_background_color", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "accessibility", "Lcom/swiggy/gandalf/widgets/v2/PopUpEntity;", "pop_up", "Lcom/swiggy/gandalf/widgets/v2/Position;", "position", "", "hide_chevron", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/RichText;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;Lcom/swiggy/gandalf/widgets/v2/PopUpEntity;Lcom/swiggy/gandalf/widgets/v2/Position;ZLcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/RichText;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Ljava/lang/String;", "getBg_colour", "()Ljava/lang/String;", "getIcon_url", "getBorder_colour", "Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;", "getBackground_gradient", "()Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;", "Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType;", "getDisplay_type", "()Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getIcon_style", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getSubtitle_background_color", "getWidget_id", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getAccessibility", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "Lcom/swiggy/gandalf/widgets/v2/PopUpEntity;", "getPop_up", "()Lcom/swiggy/gandalf/widgets/v2/PopUpEntity;", "Lcom/swiggy/gandalf/widgets/v2/Position;", "getPosition", "()Lcom/swiggy/gandalf/widgets/v2/Position;", "Z", "getHide_chevron", "()Z", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TextBanner extends Message {

    @NotNull
    public static final ProtoAdapter<TextBanner> ADAPTER = new oo(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TextBanner.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TextBanner", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/text_banner.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final ImageInfoLayoutCard.Accessibility accessibility;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Cta action;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LeftToRightLinearGradient#ADAPTER", jsonName = "backgroundGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final LeftToRightLinearGradient background_gradient;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bgColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String bg_colour;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "borderColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String border_colour;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextBannerDisplayType#ADAPTER", jsonName = "displayType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final TextBannerDisplayType display_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hideChevron", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final boolean hide_chevron;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "iconStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final ImageInfoLayoutCard.ItemStyle icon_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String icon_url;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PopUpEntity#ADAPTER", jsonName = "popUp", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final PopUpEntity pop_up;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Position#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final Position position;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subtitleBackgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String subtitle_background_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RichText#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final RichText text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String widget_id;

    public /* synthetic */ TextBanner(RichText richText, Cta cta, String str, String str2, String str3, LeftToRightLinearGradient leftToRightLinearGradient, TextBannerDisplayType textBannerDisplayType, ImageInfoLayoutCard.ItemStyle itemStyle, String str4, String str5, ImageInfoLayoutCard.Accessibility accessibility, PopUpEntity popUpEntity, Position position, boolean z, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : richText, (i2 & 2) != 0 ? null : cta, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? null : leftToRightLinearGradient, (i2 & 64) != 0 ? TextBannerDisplayType.TEXT_BANNER_DISPLAY_TYPE_INVALID.INSTANCE : textBannerDisplayType, (i2 & 128) != 0 ? null : itemStyle, (i2 & 256) != 0 ? "" : str4, (i2 & 512) == 0 ? str5 : "", (i2 & 1024) != 0 ? null : accessibility, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : popUpEntity, (i2 & 4096) != 0 ? Position.POSITION_INVALID.INSTANCE : position, (i2 & 8192) != 0 ? false : z, (i2 & 16384) != 0 ? null : analytics, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? ByteString.f88811d : byteString);
    }

    public static TextBanner a(TextBanner textBanner, RichText richText, Cta cta, LeftToRightLinearGradient leftToRightLinearGradient, ImageInfoLayoutCard.ItemStyle itemStyle, ImageInfoLayoutCard.Accessibility accessibility, PopUpEntity popUpEntity, Analytics analytics, ByteString byteString) {
        String str = textBanner.bg_colour;
        String str2 = textBanner.icon_url;
        String str3 = textBanner.border_colour;
        TextBannerDisplayType textBannerDisplayType = textBanner.display_type;
        String str4 = textBanner.subtitle_background_color;
        String str5 = textBanner.widget_id;
        Position position = textBanner.position;
        boolean z = textBanner.hide_chevron;
        textBanner.getClass();
        return new TextBanner(richText, cta, str, str2, str3, leftToRightLinearGradient, textBannerDisplayType, itemStyle, str4, str5, accessibility, popUpEntity, position, z, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextBanner)) {
            return false;
        }
        TextBanner textBanner = (TextBanner) obj;
        return Intrinsics.e(unknownFields(), textBanner.unknownFields()) && Intrinsics.e(this.text, textBanner.text) && Intrinsics.e(this.action, textBanner.action) && Intrinsics.e(this.bg_colour, textBanner.bg_colour) && Intrinsics.e(this.icon_url, textBanner.icon_url) && Intrinsics.e(this.border_colour, textBanner.border_colour) && Intrinsics.e(this.background_gradient, textBanner.background_gradient) && Intrinsics.e(this.display_type, textBanner.display_type) && Intrinsics.e(this.icon_style, textBanner.icon_style) && Intrinsics.e(this.subtitle_background_color, textBanner.subtitle_background_color) && Intrinsics.e(this.widget_id, textBanner.widget_id) && Intrinsics.e(this.accessibility, textBanner.accessibility) && Intrinsics.e(this.pop_up, textBanner.pop_up) && Intrinsics.e(this.position, textBanner.position) && this.hide_chevron == textBanner.hide_chevron && Intrinsics.e(this.analytics, textBanner.analytics);
    }

    public final ImageInfoLayoutCard.Accessibility getAccessibility() {
        return this.accessibility;
    }

    public final Cta getAction() {
        return this.action;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final LeftToRightLinearGradient getBackground_gradient() {
        return this.background_gradient;
    }

    @NotNull
    public final String getBg_colour() {
        return this.bg_colour;
    }

    @NotNull
    public final String getBorder_colour() {
        return this.border_colour;
    }

    @NotNull
    public final TextBannerDisplayType getDisplay_type() {
        return this.display_type;
    }

    public final boolean getHide_chevron() {
        return this.hide_chevron;
    }

    public final ImageInfoLayoutCard.ItemStyle getIcon_style() {
        return this.icon_style;
    }

    @NotNull
    public final String getIcon_url() {
        return this.icon_url;
    }

    public final PopUpEntity getPop_up() {
        return this.pop_up;
    }

    @NotNull
    public final Position getPosition() {
        return this.position;
    }

    @NotNull
    public final String getSubtitle_background_color() {
        return this.subtitle_background_color;
    }

    public final RichText getText() {
        return this.text;
    }

    @NotNull
    public final String getWidget_id() {
        return this.widget_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        RichText richText = this.text;
        int iHashCode2 = (iHashCode + (richText != null ? richText.hashCode() : 0)) * 37;
        Cta cta = this.action;
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b((iHashCode2 + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.bg_colour), 37, this.icon_url), 37, this.border_colour);
        LeftToRightLinearGradient leftToRightLinearGradient = this.background_gradient;
        int iHashCode3 = (this.display_type.hashCode() + ((iB + (leftToRightLinearGradient != null ? leftToRightLinearGradient.hashCode() : 0)) * 37)) * 37;
        ImageInfoLayoutCard.ItemStyle itemStyle = this.icon_style;
        int iB2 = defpackage.w.b(defpackage.w.b((iHashCode3 + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37, 37, this.subtitle_background_color), 37, this.widget_id);
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        int iHashCode4 = (iB2 + (accessibility != null ? accessibility.hashCode() : 0)) * 37;
        PopUpEntity popUpEntity = this.pop_up;
        int iC = defpackage.w.c((this.position.hashCode() + ((iHashCode4 + (popUpEntity != null ? popUpEntity.hashCode() : 0)) * 37)) * 37, 37, this.hide_chevron);
        Analytics analytics = this.analytics;
        int iHashCode5 = iC + (analytics != null ? analytics.hashCode() : 0);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        RichText richText = this.text;
        if (richText != null) {
            arrayList.add("text=" + richText);
        }
        Cta cta = this.action;
        if (cta != null) {
            com.appsflyer.internal.k.u("action=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("bg_colour=", Internal.sanitize(this.bg_colour), arrayList);
        com.google.android.gms.internal.ads.a.v("icon_url=", Internal.sanitize(this.icon_url), arrayList);
        com.google.android.gms.internal.ads.a.v("border_colour=", Internal.sanitize(this.border_colour), arrayList);
        LeftToRightLinearGradient leftToRightLinearGradient = this.background_gradient;
        if (leftToRightLinearGradient != null) {
            arrayList.add("background_gradient=" + leftToRightLinearGradient);
        }
        arrayList.add("display_type=" + this.display_type);
        ImageInfoLayoutCard.ItemStyle itemStyle = this.icon_style;
        if (itemStyle != null) {
            com.google.android.gms.internal.ads.a.t("icon_style=", itemStyle, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("subtitle_background_color=", Internal.sanitize(this.subtitle_background_color), arrayList);
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        if (accessibility != null) {
            h.y("accessibility=", accessibility, arrayList);
        }
        PopUpEntity popUpEntity = this.pop_up;
        if (popUpEntity != null) {
            arrayList.add("pop_up=" + popUpEntity);
        }
        arrayList.add("position=" + this.position);
        com.appsflyer.internal.k.y("hide_chevron=", arrayList, this.hide_chevron);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "TextBanner{", "}", null, 56);
    }

    public TextBanner() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null);
    }

    public TextBanner(RichText richText, Cta cta, @NotNull String str, @NotNull String str2, @NotNull String str3, LeftToRightLinearGradient leftToRightLinearGradient, @NotNull TextBannerDisplayType textBannerDisplayType, ImageInfoLayoutCard.ItemStyle itemStyle, @NotNull String str4, @NotNull String str5, ImageInfoLayoutCard.Accessibility accessibility, PopUpEntity popUpEntity, @NotNull Position position, boolean z, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = richText;
        this.action = cta;
        this.bg_colour = str;
        this.icon_url = str2;
        this.border_colour = str3;
        this.background_gradient = leftToRightLinearGradient;
        this.display_type = textBannerDisplayType;
        this.icon_style = itemStyle;
        this.subtitle_background_color = str4;
        this.widget_id = str5;
        this.accessibility = accessibility;
        this.pop_up = popUpEntity;
        this.position = position;
        this.hide_chevron = z;
        this.analytics = analytics;
    }
}
