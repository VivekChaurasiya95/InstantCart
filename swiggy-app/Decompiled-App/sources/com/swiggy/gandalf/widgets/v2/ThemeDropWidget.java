package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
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
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001BB½\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\"R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\"R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b(\u0010\"R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010,\u001a\u0004\b-\u0010.R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010/\u001a\u0004\b0\u00101R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00102\u001a\u0004\b3\u00104R\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010 \u001a\u0004\b5\u0010\"R\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010 \u001a\u0004\b6\u0010\"R\u001a\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010 \u001a\u0004\b7\u0010\"R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00108\u001a\u0004\b9\u0010:R\u001a\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010 \u001a\u0004\b;\u0010\"R\u001a\u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010<\u001a\u0004\b=\u0010>R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010?\u001a\u0004\b@\u0010A¨\u0006C"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ThemeDropWidget;", "Lcom/squareup/wire/Message;", "", "", "background_image", "account_icon", "footer_image", "", "auto_apply", "theme_id", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "widget_theme", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "accessibility", "Lcom/swiggy/gandalf/widgets/v2/ThemeDropWidget$PopupInfo;", "popup_info", "lottie_url", "entity_id", "entity_type", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "frequency_capping", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "", "asset_height", "Lcom/swiggy/gandalf/widgets/v2/ThemeConfig;", "theme_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;Lcom/swiggy/gandalf/widgets/v2/ThemeDropWidget$PopupInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;Ljava/lang/String;FLcom/swiggy/gandalf/widgets/v2/ThemeConfig;Lokio/ByteString;)V", "Ljava/lang/String;", "getBackground_image", "()Ljava/lang/String;", "getAccount_icon", "getFooter_image", "Z", "getAuto_apply", "()Z", "getTheme_id", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "getWidget_theme", "()Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getAccessibility", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "Lcom/swiggy/gandalf/widgets/v2/ThemeDropWidget$PopupInfo;", "getPopup_info", "()Lcom/swiggy/gandalf/widgets/v2/ThemeDropWidget$PopupInfo;", "getLottie_url", "getEntity_id", "getEntity_type", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getFrequency_capping", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getWidget_id", "F", "getAsset_height", "()F", "Lcom/swiggy/gandalf/widgets/v2/ThemeConfig;", "getTheme_config", "()Lcom/swiggy/gandalf/widgets/v2/ThemeConfig;", "PopupInfo", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ThemeDropWidget extends Message {

    @NotNull
    public static final ProtoAdapter<ThemeDropWidget> ADAPTER = new jp(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ThemeDropWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ThemeDropWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/theme_drop.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final ImageInfoLayoutCard.Accessibility accessibility;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "accountIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String account_icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "assetHeight", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final float asset_height;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "autoApply", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean auto_apply;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String background_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String entity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String entity_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "footerImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String footer_image;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCapping#ADAPTER", jsonName = "frequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final FrequencyCapping frequency_capping;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lottieUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String lottie_url;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ThemeDropWidget$PopupInfo#ADAPTER", jsonName = "popupInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final PopupInfo popup_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ThemeConfig#ADAPTER", jsonName = "themeConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final ThemeConfig theme_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "themeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String theme_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final String widget_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$Theme#ADAPTER", jsonName = "widgetTheme", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Layout.Theme widget_theme;

    public /* synthetic */ ThemeDropWidget(String str, String str2, String str3, boolean z, String str4, Layout.Theme theme, Analytics analytics, ImageInfoLayoutCard.Accessibility accessibility, PopupInfo popupInfo, String str5, String str6, String str7, FrequencyCapping frequencyCapping, String str8, float f2, ThemeConfig themeConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? null : theme, (i2 & 64) != 0 ? null : analytics, (i2 & 128) != 0 ? null : accessibility, (i2 & 256) != 0 ? null : popupInfo, (i2 & 512) != 0 ? "" : str5, (i2 & 1024) != 0 ? "" : str6, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str7, (i2 & 4096) != 0 ? null : frequencyCapping, (i2 & 8192) == 0 ? str8 : "", (i2 & 16384) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : themeConfig, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ByteString.f88811d : byteString);
    }

    public static ThemeDropWidget a(ThemeDropWidget themeDropWidget, Layout.Theme theme, Analytics analytics, ImageInfoLayoutCard.Accessibility accessibility, PopupInfo popupInfo, FrequencyCapping frequencyCapping, ThemeConfig themeConfig, ByteString byteString) {
        String str = themeDropWidget.background_image;
        String str2 = themeDropWidget.account_icon;
        String str3 = themeDropWidget.footer_image;
        boolean z = themeDropWidget.auto_apply;
        String str4 = themeDropWidget.theme_id;
        String str5 = themeDropWidget.lottie_url;
        String str6 = themeDropWidget.entity_id;
        String str7 = themeDropWidget.entity_type;
        String str8 = themeDropWidget.widget_id;
        float f2 = themeDropWidget.asset_height;
        themeDropWidget.getClass();
        return new ThemeDropWidget(str, str2, str3, z, str4, theme, analytics, accessibility, popupInfo, str5, str6, str7, frequencyCapping, str8, f2, themeConfig, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ThemeDropWidget)) {
            return false;
        }
        ThemeDropWidget themeDropWidget = (ThemeDropWidget) obj;
        return Intrinsics.e(unknownFields(), themeDropWidget.unknownFields()) && Intrinsics.e(this.background_image, themeDropWidget.background_image) && Intrinsics.e(this.account_icon, themeDropWidget.account_icon) && Intrinsics.e(this.footer_image, themeDropWidget.footer_image) && this.auto_apply == themeDropWidget.auto_apply && Intrinsics.e(this.theme_id, themeDropWidget.theme_id) && Intrinsics.e(this.widget_theme, themeDropWidget.widget_theme) && Intrinsics.e(this.analytics, themeDropWidget.analytics) && Intrinsics.e(this.accessibility, themeDropWidget.accessibility) && Intrinsics.e(this.popup_info, themeDropWidget.popup_info) && Intrinsics.e(this.lottie_url, themeDropWidget.lottie_url) && Intrinsics.e(this.entity_id, themeDropWidget.entity_id) && Intrinsics.e(this.entity_type, themeDropWidget.entity_type) && Intrinsics.e(this.frequency_capping, themeDropWidget.frequency_capping) && Intrinsics.e(this.widget_id, themeDropWidget.widget_id) && this.asset_height == themeDropWidget.asset_height && Intrinsics.e(this.theme_config, themeDropWidget.theme_config);
    }

    public final ImageInfoLayoutCard.Accessibility getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final String getAccount_icon() {
        return this.account_icon;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final float getAsset_height() {
        return this.asset_height;
    }

    public final boolean getAuto_apply() {
        return this.auto_apply;
    }

    @NotNull
    public final String getBackground_image() {
        return this.background_image;
    }

    @NotNull
    public final String getEntity_id() {
        return this.entity_id;
    }

    @NotNull
    public final String getEntity_type() {
        return this.entity_type;
    }

    @NotNull
    public final String getFooter_image() {
        return this.footer_image;
    }

    public final FrequencyCapping getFrequency_capping() {
        return this.frequency_capping;
    }

    @NotNull
    public final String getLottie_url() {
        return this.lottie_url;
    }

    public final PopupInfo getPopup_info() {
        return this.popup_info;
    }

    public final ThemeConfig getTheme_config() {
        return this.theme_config;
    }

    @NotNull
    public final String getTheme_id() {
        return this.theme_id;
    }

    @NotNull
    public final String getWidget_id() {
        return this.widget_id;
    }

    public final Layout.Theme getWidget_theme() {
        return this.widget_theme;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.background_image), 37, this.account_icon), 37, this.footer_image), 37, this.auto_apply), 37, this.theme_id);
        Layout.Theme theme = this.widget_theme;
        int iHashCode = (iB + (theme != null ? theme.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode2 = (iHashCode + (analytics != null ? analytics.hashCode() : 0)) * 37;
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        int iHashCode3 = (iHashCode2 + (accessibility != null ? accessibility.hashCode() : 0)) * 37;
        PopupInfo popupInfo = this.popup_info;
        int iB2 = defpackage.w.b(defpackage.w.b(defpackage.w.b((iHashCode3 + (popupInfo != null ? popupInfo.hashCode() : 0)) * 37, 37, this.lottie_url), 37, this.entity_id), 37, this.entity_type);
        FrequencyCapping frequencyCapping = this.frequency_capping;
        int iC = androidx.appcompat.widget.a1.c(this.asset_height, defpackage.w.b((iB2 + (frequencyCapping != null ? frequencyCapping.hashCode() : 0)) * 37, 37, this.widget_id), 37);
        ThemeConfig themeConfig = this.theme_config;
        int iHashCode4 = iC + (themeConfig != null ? themeConfig.hashCode() : 0);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("background_image=", Internal.sanitize(this.background_image), arrayList);
        com.google.android.gms.internal.ads.a.v("account_icon=", Internal.sanitize(this.account_icon), arrayList);
        com.google.android.gms.internal.ads.a.v("footer_image=", Internal.sanitize(this.footer_image), arrayList);
        com.appsflyer.internal.k.y("auto_apply=", arrayList, this.auto_apply);
        com.google.android.gms.internal.ads.a.v("theme_id=", Internal.sanitize(this.theme_id), arrayList);
        Layout.Theme theme = this.widget_theme;
        if (theme != null) {
            arrayList.add("widget_theme=" + theme);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        if (accessibility != null) {
            h.y("accessibility=", accessibility, arrayList);
        }
        PopupInfo popupInfo = this.popup_info;
        if (popupInfo != null) {
            arrayList.add("popup_info=" + popupInfo);
        }
        com.google.android.gms.internal.ads.a.v("lottie_url=", Internal.sanitize(this.lottie_url), arrayList);
        com.google.android.gms.internal.ads.a.v("entity_id=", Internal.sanitize(this.entity_id), arrayList);
        com.google.android.gms.internal.ads.a.v("entity_type=", Internal.sanitize(this.entity_type), arrayList);
        FrequencyCapping frequencyCapping = this.frequency_capping;
        if (frequencyCapping != null) {
            com.appsflyer.internal.k.v("frequency_capping=", frequencyCapping, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        com.google.android.gms.internal.ads.a.p("asset_height=", this.asset_height, arrayList);
        ThemeConfig themeConfig = this.theme_config;
        if (themeConfig != null) {
            arrayList.add("theme_config=" + themeConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "ThemeDropWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0014\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ThemeDropWidget$PopupInfo;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "sub_title", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "image_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSub_title", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getImage_id", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class PopupInfo extends Message {

        @NotNull
        public static final ProtoAdapter<PopupInfo> ADAPTER = new kp(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PopupInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ThemeDropWidget.PopupInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/theme_drop.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final Cta cta;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String sub_title;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String title;

        public /* synthetic */ PopupInfo(String str, String str2, Cta cta, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static PopupInfo a(PopupInfo popupInfo, Cta cta, ByteString byteString) {
            String str = popupInfo.title;
            String str2 = popupInfo.sub_title;
            String str3 = popupInfo.image_id;
            popupInfo.getClass();
            return new PopupInfo(str, str2, cta, str3, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof PopupInfo)) {
                return false;
            }
            PopupInfo popupInfo = (PopupInfo) obj;
            return Intrinsics.e(unknownFields(), popupInfo.unknownFields()) && Intrinsics.e(this.title, popupInfo.title) && Intrinsics.e(this.sub_title, popupInfo.sub_title) && Intrinsics.e(this.cta, popupInfo.cta) && Intrinsics.e(this.image_id, popupInfo.image_id);
        }

        public final Cta getCta() {
            return this.cta;
        }

        @NotNull
        public final String getImage_id() {
            return this.image_id;
        }

        @NotNull
        public final String getSub_title() {
            return this.sub_title;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.sub_title);
            Cta cta = this.cta;
            int iHashCode = this.image_id.hashCode() + ((iB + (cta != null ? cta.hashCode() : 0)) * 37);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
            com.google.android.gms.internal.ads.a.v("sub_title=", Internal.sanitize(this.sub_title), arrayList);
            Cta cta = this.cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta=", cta, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "PopupInfo{", "}", null, 56);
        }

        public PopupInfo() {
            this(null, null, null, null, null, 31, null);
        }

        public PopupInfo(@NotNull String str, @NotNull String str2, Cta cta, @NotNull String str3, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.title = str;
            this.sub_title = str2;
            this.cta = cta;
            this.image_id = str3;
        }
    }

    public ThemeDropWidget() {
        this(null, null, null, false, null, null, null, null, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 131071, null);
    }

    public ThemeDropWidget(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @NotNull String str4, Layout.Theme theme, Analytics analytics, ImageInfoLayoutCard.Accessibility accessibility, PopupInfo popupInfo, @NotNull String str5, @NotNull String str6, @NotNull String str7, FrequencyCapping frequencyCapping, @NotNull String str8, float f2, ThemeConfig themeConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.background_image = str;
        this.account_icon = str2;
        this.footer_image = str3;
        this.auto_apply = z;
        this.theme_id = str4;
        this.widget_theme = theme;
        this.analytics = analytics;
        this.accessibility = accessibility;
        this.popup_info = popupInfo;
        this.lottie_url = str5;
        this.entity_id = str6;
        this.entity_type = str7;
        this.frequency_capping = frequencyCapping;
        this.widget_id = str8;
        this.asset_height = f2;
        this.theme_config = themeConfig;
    }
}
