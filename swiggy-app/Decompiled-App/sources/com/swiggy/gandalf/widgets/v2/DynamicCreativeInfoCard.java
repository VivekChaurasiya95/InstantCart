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
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B¿\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b\b\u0010*R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b\t\u0010*R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b/\u00100R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00101\u001a\u0004\b2\u00103R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00104\u001a\u0004\b5\u00106R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00107\u001a\u0004\b8\u00109R\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010\u0016\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010:\u001a\u0004\b=\u0010<R\u001a\u0010\u0017\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010:\u001a\u0004\b>\u0010<R\u001a\u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010\u001a\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010:\u001a\u0004\bB\u0010<R\u001a\u0010\u001c\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010C\u001a\u0004\bD\u0010ER\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010F\u001a\u0004\bG\u0010H¨\u0006I"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/DynamicCreativeInfoCard;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/DynamicWidget;", "dynamic_widget", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "", "is_manual_ads", "is_frequency_capping_enabled", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "frequency_capping", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "Lcom/swiggy/gandalf/widgets/v2/ExternalMarketing;", "external_marketing", "Lcom/swiggy/gandalf/widgets/v2/AdProviderType;", "ad_provider_type", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "accessibility", "", EntityTileTextContainer.TITLE, "sub_title", "title_icon", "", "auto_scroll_timer", "background_image", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "theme_type", "Lcom/swiggy/gandalf/widgets/v2/PeriodicFrequencyCappingInfo;", "periodic_frequency_capping", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/DynamicWidget;Lcom/swiggy/gandalf/widgets/v2/Analytics;ZZLcom/swiggy/gandalf/widgets/v2/FrequencyCapping;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/ExternalMarketing;Lcom/swiggy/gandalf/widgets/v2/AdProviderType;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ThemeType;Lcom/swiggy/gandalf/widgets/v2/PeriodicFrequencyCappingInfo;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/DynamicWidget;", "getDynamic_widget", "()Lcom/swiggy/gandalf/widgets/v2/DynamicWidget;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Z", "()Z", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getFrequency_capping", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/ExternalMarketing;", "getExternal_marketing", "()Lcom/swiggy/gandalf/widgets/v2/ExternalMarketing;", "Lcom/swiggy/gandalf/widgets/v2/AdProviderType;", "getAd_provider_type", "()Lcom/swiggy/gandalf/widgets/v2/AdProviderType;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getAccessibility", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSub_title", "getTitle_icon", "I", "getAuto_scroll_timer", "()I", "getBackground_image", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "getTheme_type", "()Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "Lcom/swiggy/gandalf/widgets/v2/PeriodicFrequencyCappingInfo;", "getPeriodic_frequency_capping", "()Lcom/swiggy/gandalf/widgets/v2/PeriodicFrequencyCappingInfo;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DynamicCreativeInfoCard extends Message {

    @NotNull
    public static final ProtoAdapter<DynamicCreativeInfoCard> ADAPTER = new y5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DynamicCreativeInfoCard.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.DynamicCreativeInfoCard", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/dynamic_creative_info_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final ImageInfoLayoutCard.Accessibility accessibility;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Cta action;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AdProviderType#ADAPTER", jsonName = "adProviderType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final AdProviderType ad_provider_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "autoScrollTimer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final int auto_scroll_timer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final String background_image;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicWidget#ADAPTER", jsonName = "dynamicWidget", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final DynamicWidget dynamic_widget;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ExternalMarketing#ADAPTER", jsonName = "externalMarketing", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final ExternalMarketing external_marketing;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCapping#ADAPTER", jsonName = "frequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final FrequencyCapping frequency_capping;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isFrequencyCappingEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean is_frequency_capping_enabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isManualAds", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean is_manual_ads;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PeriodicFrequencyCappingInfo#ADAPTER", jsonName = "periodicFrequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final PeriodicFrequencyCappingInfo periodic_frequency_capping;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String sub_title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ThemeType#ADAPTER", jsonName = "themeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final ThemeType theme_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String title_icon;

    public /* synthetic */ DynamicCreativeInfoCard(DynamicWidget dynamicWidget, Analytics analytics, boolean z, boolean z2, FrequencyCapping frequencyCapping, Cta cta, ExternalMarketing externalMarketing, AdProviderType adProviderType, ImageInfoLayoutCard.Accessibility accessibility, String str, String str2, String str3, int i2, String str4, ThemeType themeType, PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : dynamicWidget, (i3 & 2) != 0 ? null : analytics, (i3 & 4) != 0 ? false : z, (i3 & 8) != 0 ? false : z2, (i3 & 16) != 0 ? null : frequencyCapping, (i3 & 32) != 0 ? null : cta, (i3 & 64) != 0 ? null : externalMarketing, (i3 & 128) != 0 ? AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE : adProviderType, (i3 & 256) != 0 ? null : accessibility, (i3 & 512) != 0 ? "" : str, (i3 & 1024) != 0 ? "" : str2, (i3 & Barcode.FORMAT_PDF417) != 0 ? "" : str3, (i3 & 4096) == 0 ? i2 : 0, (i3 & 8192) == 0 ? str4 : "", (i3 & 16384) != 0 ? ThemeType.THEME_TYPE_INVALID.INSTANCE : themeType, (i3 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : periodicFrequencyCappingInfo, (i3 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ByteString.f88811d : byteString);
    }

    public static DynamicCreativeInfoCard a(DynamicCreativeInfoCard dynamicCreativeInfoCard, DynamicWidget dynamicWidget, Analytics analytics, FrequencyCapping frequencyCapping, Cta cta, ExternalMarketing externalMarketing, ImageInfoLayoutCard.Accessibility accessibility, PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo, ByteString byteString) {
        boolean z = dynamicCreativeInfoCard.is_manual_ads;
        boolean z2 = dynamicCreativeInfoCard.is_frequency_capping_enabled;
        AdProviderType adProviderType = dynamicCreativeInfoCard.ad_provider_type;
        String str = dynamicCreativeInfoCard.title;
        String str2 = dynamicCreativeInfoCard.sub_title;
        String str3 = dynamicCreativeInfoCard.title_icon;
        int i2 = dynamicCreativeInfoCard.auto_scroll_timer;
        String str4 = dynamicCreativeInfoCard.background_image;
        ThemeType themeType = dynamicCreativeInfoCard.theme_type;
        dynamicCreativeInfoCard.getClass();
        return new DynamicCreativeInfoCard(dynamicWidget, analytics, z, z2, frequencyCapping, cta, externalMarketing, adProviderType, accessibility, str, str2, str3, i2, str4, themeType, periodicFrequencyCappingInfo, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DynamicCreativeInfoCard)) {
            return false;
        }
        DynamicCreativeInfoCard dynamicCreativeInfoCard = (DynamicCreativeInfoCard) obj;
        return Intrinsics.e(unknownFields(), dynamicCreativeInfoCard.unknownFields()) && Intrinsics.e(this.dynamic_widget, dynamicCreativeInfoCard.dynamic_widget) && Intrinsics.e(this.analytics, dynamicCreativeInfoCard.analytics) && this.is_manual_ads == dynamicCreativeInfoCard.is_manual_ads && this.is_frequency_capping_enabled == dynamicCreativeInfoCard.is_frequency_capping_enabled && Intrinsics.e(this.frequency_capping, dynamicCreativeInfoCard.frequency_capping) && Intrinsics.e(this.action, dynamicCreativeInfoCard.action) && Intrinsics.e(this.external_marketing, dynamicCreativeInfoCard.external_marketing) && Intrinsics.e(this.ad_provider_type, dynamicCreativeInfoCard.ad_provider_type) && Intrinsics.e(this.accessibility, dynamicCreativeInfoCard.accessibility) && Intrinsics.e(this.title, dynamicCreativeInfoCard.title) && Intrinsics.e(this.sub_title, dynamicCreativeInfoCard.sub_title) && Intrinsics.e(this.title_icon, dynamicCreativeInfoCard.title_icon) && this.auto_scroll_timer == dynamicCreativeInfoCard.auto_scroll_timer && Intrinsics.e(this.background_image, dynamicCreativeInfoCard.background_image) && Intrinsics.e(this.theme_type, dynamicCreativeInfoCard.theme_type) && Intrinsics.e(this.periodic_frequency_capping, dynamicCreativeInfoCard.periodic_frequency_capping);
    }

    public final ImageInfoLayoutCard.Accessibility getAccessibility() {
        return this.accessibility;
    }

    public final Cta getAction() {
        return this.action;
    }

    @NotNull
    public final AdProviderType getAd_provider_type() {
        return this.ad_provider_type;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final int getAuto_scroll_timer() {
        return this.auto_scroll_timer;
    }

    @NotNull
    public final String getBackground_image() {
        return this.background_image;
    }

    public final DynamicWidget getDynamic_widget() {
        return this.dynamic_widget;
    }

    public final ExternalMarketing getExternal_marketing() {
        return this.external_marketing;
    }

    public final FrequencyCapping getFrequency_capping() {
        return this.frequency_capping;
    }

    public final PeriodicFrequencyCappingInfo getPeriodic_frequency_capping() {
        return this.periodic_frequency_capping;
    }

    @NotNull
    public final String getSub_title() {
        return this.sub_title;
    }

    @NotNull
    public final ThemeType getTheme_type() {
        return this.theme_type;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTitle_icon() {
        return this.title_icon;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        DynamicWidget dynamicWidget = this.dynamic_widget;
        int iHashCode2 = (iHashCode + (dynamicWidget != null ? dynamicWidget.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iC = defpackage.w.c(defpackage.w.c((iHashCode2 + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.is_manual_ads), 37, this.is_frequency_capping_enabled);
        FrequencyCapping frequencyCapping = this.frequency_capping;
        int iHashCode3 = (iC + (frequencyCapping != null ? frequencyCapping.hashCode() : 0)) * 37;
        Cta cta = this.action;
        int iHashCode4 = (iHashCode3 + (cta != null ? cta.hashCode() : 0)) * 37;
        ExternalMarketing externalMarketing = this.external_marketing;
        int iHashCode5 = (this.ad_provider_type.hashCode() + ((iHashCode4 + (externalMarketing != null ? externalMarketing.hashCode() : 0)) * 37)) * 37;
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        int iHashCode6 = (this.theme_type.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.b(this.auto_scroll_timer, defpackage.w.b(defpackage.w.b(defpackage.w.b((iHashCode5 + (accessibility != null ? accessibility.hashCode() : 0)) * 37, 37, this.title), 37, this.sub_title), 37, this.title_icon), 37), 37, this.background_image)) * 37;
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo = this.periodic_frequency_capping;
        int iHashCode7 = iHashCode6 + (periodicFrequencyCappingInfo != null ? periodicFrequencyCappingInfo.hashCode() : 0);
        this.hashCode = iHashCode7;
        return iHashCode7;
    }

    /* JADX INFO: renamed from: is_frequency_capping_enabled, reason: from getter */
    public final boolean getIs_frequency_capping_enabled() {
        return this.is_frequency_capping_enabled;
    }

    /* JADX INFO: renamed from: is_manual_ads, reason: from getter */
    public final boolean getIs_manual_ads() {
        return this.is_manual_ads;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        DynamicWidget dynamicWidget = this.dynamic_widget;
        if (dynamicWidget != null) {
            arrayList.add("dynamic_widget=" + dynamicWidget);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.appsflyer.internal.k.y("is_manual_ads=", arrayList, this.is_manual_ads);
        com.appsflyer.internal.k.y("is_frequency_capping_enabled=", arrayList, this.is_frequency_capping_enabled);
        FrequencyCapping frequencyCapping = this.frequency_capping;
        if (frequencyCapping != null) {
            com.appsflyer.internal.k.v("frequency_capping=", frequencyCapping, arrayList);
        }
        Cta cta = this.action;
        if (cta != null) {
            com.appsflyer.internal.k.u("action=", cta, arrayList);
        }
        ExternalMarketing externalMarketing = this.external_marketing;
        if (externalMarketing != null) {
            arrayList.add("external_marketing=" + externalMarketing);
        }
        arrayList.add("ad_provider_type=" + this.ad_provider_type);
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        if (accessibility != null) {
            h.y("accessibility=", accessibility, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_title=", Internal.sanitize(this.sub_title), arrayList);
        com.google.android.gms.internal.ads.a.v("title_icon=", Internal.sanitize(this.title_icon), arrayList);
        com.appsflyer.internal.k.q(this.auto_scroll_timer, "auto_scroll_timer=", arrayList);
        com.google.android.gms.internal.ads.a.v("background_image=", Internal.sanitize(this.background_image), arrayList);
        arrayList.add("theme_type=" + this.theme_type);
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo = this.periodic_frequency_capping;
        if (periodicFrequencyCappingInfo != null) {
            arrayList.add("periodic_frequency_capping=" + periodicFrequencyCappingInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "DynamicCreativeInfoCard{", "}", null, 56);
    }

    public DynamicCreativeInfoCard() {
        this(null, null, false, false, null, null, null, null, null, null, null, null, 0, null, null, null, null, 131071, null);
    }

    public DynamicCreativeInfoCard(DynamicWidget dynamicWidget, Analytics analytics, boolean z, boolean z2, FrequencyCapping frequencyCapping, Cta cta, ExternalMarketing externalMarketing, @NotNull AdProviderType adProviderType, ImageInfoLayoutCard.Accessibility accessibility, @NotNull String str, @NotNull String str2, @NotNull String str3, int i2, @NotNull String str4, @NotNull ThemeType themeType, PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.dynamic_widget = dynamicWidget;
        this.analytics = analytics;
        this.is_manual_ads = z;
        this.is_frequency_capping_enabled = z2;
        this.frequency_capping = frequencyCapping;
        this.action = cta;
        this.external_marketing = externalMarketing;
        this.ad_provider_type = adProviderType;
        this.accessibility = accessibility;
        this.title = str;
        this.sub_title = str2;
        this.title_icon = str3;
        this.auto_scroll_timer = i2;
        this.background_image = str4;
        this.theme_type = themeType;
        this.periodic_frequency_capping = periodicFrequencyCappingInfo;
    }
}
