package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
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
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u00ad\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b#\u0010\u001dR\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b$\u0010\u001dR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b%\u0010\"R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b)\u0010\u001dR\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b*\u0010\u001dR\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b+\u0010\u001dR\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b,\u0010\u001dR\u001a\u0010\u0013\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010-\u001a\u0004\b.\u0010/R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00100\u001a\u0004\b1\u00102R\u001a\u0010\u0016\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010-\u001a\u0004\b\u0016\u0010/¨\u00063"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/EventTriggerCtaConfig;", "Lcom/squareup/wire/Message;", "", "", "cta_text", "cta_text_color_token", "drag_icon_image_id", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "cta_bg_gradient", "sub_text", "sub_text_color_token", "widget_bg_gradient", "Lcom/swiggy/gandalf/widgets/v2/EventTriggerCtaType;", "cta_type", "deeplink", "event_name", "adjoining_text", "adjoining_text_icon", "", "show_separator", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "is_disabled", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lcom/swiggy/gandalf/widgets/v2/EventTriggerCtaType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/swiggy/gandalf/widgets/v2/Analytics;ZLokio/ByteString;)V", "Ljava/lang/String;", "getCta_text", "()Ljava/lang/String;", "getCta_text_color_token", "getDrag_icon_image_id", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getCta_bg_gradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getSub_text", "getSub_text_color_token", "getWidget_bg_gradient", "Lcom/swiggy/gandalf/widgets/v2/EventTriggerCtaType;", "getCta_type", "()Lcom/swiggy/gandalf/widgets/v2/EventTriggerCtaType;", "getDeeplink", "getEvent_name", "getAdjoining_text", "getAdjoining_text_icon", "Z", "getShow_separator", "()Z", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EventTriggerCtaConfig extends Message {

    @NotNull
    public static final ProtoAdapter<EventTriggerCtaConfig> ADAPTER = new j6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(EventTriggerCtaConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.EventTriggerCtaConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/event_trigger_cta.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "adjoiningText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String adjoining_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "adjoiningTextIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String adjoining_text_icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "ctaBgGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final LinearGradient cta_bg_gradient;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String cta_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaTextColorToken", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String cta_text_color_token;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.EventTriggerCtaType#ADAPTER", jsonName = "ctaType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final EventTriggerCtaType cta_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String deeplink;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "dragIconImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String drag_icon_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = EntityTileTextContainer.EVENT_NAME, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String event_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isDisabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final boolean is_disabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showSeparator", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final boolean show_separator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String sub_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTextColorToken", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String sub_text_color_token;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "widgetBgGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final LinearGradient widget_bg_gradient;

    public /* synthetic */ EventTriggerCtaConfig(String str, String str2, String str3, LinearGradient linearGradient, String str4, String str5, LinearGradient linearGradient2, EventTriggerCtaType eventTriggerCtaType, String str6, String str7, String str8, String str9, boolean z, Analytics analytics, boolean z2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : linearGradient, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? null : linearGradient2, (i2 & 128) != 0 ? EventTriggerCtaType.EVENT_TRIGGER_CTA_TYPE_INVALID.INSTANCE : eventTriggerCtaType, (i2 & 256) != 0 ? "" : str6, (i2 & 512) != 0 ? "" : str7, (i2 & 1024) != 0 ? "" : str8, (i2 & Barcode.FORMAT_PDF417) == 0 ? str9 : "", (i2 & 4096) != 0 ? false : z, (i2 & 8192) != 0 ? null : analytics, (i2 & 16384) != 0 ? false : z2, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? ByteString.f88811d : byteString);
    }

    public static EventTriggerCtaConfig a(EventTriggerCtaConfig eventTriggerCtaConfig, LinearGradient linearGradient, LinearGradient linearGradient2, Analytics analytics, ByteString byteString) {
        String str = eventTriggerCtaConfig.cta_text;
        String str2 = eventTriggerCtaConfig.cta_text_color_token;
        String str3 = eventTriggerCtaConfig.drag_icon_image_id;
        String str4 = eventTriggerCtaConfig.sub_text;
        String str5 = eventTriggerCtaConfig.sub_text_color_token;
        EventTriggerCtaType eventTriggerCtaType = eventTriggerCtaConfig.cta_type;
        String str6 = eventTriggerCtaConfig.deeplink;
        String str7 = eventTriggerCtaConfig.event_name;
        String str8 = eventTriggerCtaConfig.adjoining_text;
        String str9 = eventTriggerCtaConfig.adjoining_text_icon;
        boolean z = eventTriggerCtaConfig.show_separator;
        boolean z2 = eventTriggerCtaConfig.is_disabled;
        eventTriggerCtaConfig.getClass();
        return new EventTriggerCtaConfig(str, str2, str3, linearGradient, str4, str5, linearGradient2, eventTriggerCtaType, str6, str7, str8, str9, z, analytics, z2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EventTriggerCtaConfig)) {
            return false;
        }
        EventTriggerCtaConfig eventTriggerCtaConfig = (EventTriggerCtaConfig) obj;
        return Intrinsics.e(unknownFields(), eventTriggerCtaConfig.unknownFields()) && Intrinsics.e(this.cta_text, eventTriggerCtaConfig.cta_text) && Intrinsics.e(this.cta_text_color_token, eventTriggerCtaConfig.cta_text_color_token) && Intrinsics.e(this.drag_icon_image_id, eventTriggerCtaConfig.drag_icon_image_id) && Intrinsics.e(this.cta_bg_gradient, eventTriggerCtaConfig.cta_bg_gradient) && Intrinsics.e(this.sub_text, eventTriggerCtaConfig.sub_text) && Intrinsics.e(this.sub_text_color_token, eventTriggerCtaConfig.sub_text_color_token) && Intrinsics.e(this.widget_bg_gradient, eventTriggerCtaConfig.widget_bg_gradient) && Intrinsics.e(this.cta_type, eventTriggerCtaConfig.cta_type) && Intrinsics.e(this.deeplink, eventTriggerCtaConfig.deeplink) && Intrinsics.e(this.event_name, eventTriggerCtaConfig.event_name) && Intrinsics.e(this.adjoining_text, eventTriggerCtaConfig.adjoining_text) && Intrinsics.e(this.adjoining_text_icon, eventTriggerCtaConfig.adjoining_text_icon) && this.show_separator == eventTriggerCtaConfig.show_separator && Intrinsics.e(this.analytics, eventTriggerCtaConfig.analytics) && this.is_disabled == eventTriggerCtaConfig.is_disabled;
    }

    @NotNull
    public final String getAdjoining_text() {
        return this.adjoining_text;
    }

    @NotNull
    public final String getAdjoining_text_icon() {
        return this.adjoining_text_icon;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final LinearGradient getCta_bg_gradient() {
        return this.cta_bg_gradient;
    }

    @NotNull
    public final String getCta_text() {
        return this.cta_text;
    }

    @NotNull
    public final String getCta_text_color_token() {
        return this.cta_text_color_token;
    }

    @NotNull
    public final EventTriggerCtaType getCta_type() {
        return this.cta_type;
    }

    @NotNull
    public final String getDeeplink() {
        return this.deeplink;
    }

    @NotNull
    public final String getDrag_icon_image_id() {
        return this.drag_icon_image_id;
    }

    @NotNull
    public final String getEvent_name() {
        return this.event_name;
    }

    public final boolean getShow_separator() {
        return this.show_separator;
    }

    @NotNull
    public final String getSub_text() {
        return this.sub_text;
    }

    @NotNull
    public final String getSub_text_color_token() {
        return this.sub_text_color_token;
    }

    public final LinearGradient getWidget_bg_gradient() {
        return this.widget_bg_gradient;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.cta_text), 37, this.cta_text_color_token), 37, this.drag_icon_image_id);
        LinearGradient linearGradient = this.cta_bg_gradient;
        int iB2 = defpackage.w.b(defpackage.w.b((iB + (linearGradient != null ? linearGradient.hashCode() : 0)) * 37, 37, this.sub_text), 37, this.sub_text_color_token);
        LinearGradient linearGradient2 = this.widget_bg_gradient;
        int iC = defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((this.cta_type.hashCode() + ((iB2 + (linearGradient2 != null ? linearGradient2.hashCode() : 0)) * 37)) * 37, 37, this.deeplink), 37, this.event_name), 37, this.adjoining_text), 37, this.adjoining_text_icon), 37, this.show_separator);
        Analytics analytics = this.analytics;
        int iHashCode = Boolean.hashCode(this.is_disabled) + ((iC + (analytics != null ? analytics.hashCode() : 0)) * 37);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_disabled, reason: from getter */
    public final boolean getIs_disabled() {
        return this.is_disabled;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("cta_text=", Internal.sanitize(this.cta_text), arrayList);
        com.google.android.gms.internal.ads.a.v("cta_text_color_token=", Internal.sanitize(this.cta_text_color_token), arrayList);
        com.google.android.gms.internal.ads.a.v("drag_icon_image_id=", Internal.sanitize(this.drag_icon_image_id), arrayList);
        LinearGradient linearGradient = this.cta_bg_gradient;
        if (linearGradient != null) {
            com.appsflyer.internal.k.w("cta_bg_gradient=", linearGradient, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("sub_text=", Internal.sanitize(this.sub_text), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_text_color_token=", Internal.sanitize(this.sub_text_color_token), arrayList);
        LinearGradient linearGradient2 = this.widget_bg_gradient;
        if (linearGradient2 != null) {
            com.appsflyer.internal.k.w("widget_bg_gradient=", linearGradient2, arrayList);
        }
        arrayList.add("cta_type=" + this.cta_type);
        com.google.android.gms.internal.ads.a.v("deeplink=", Internal.sanitize(this.deeplink), arrayList);
        com.google.android.gms.internal.ads.a.v("event_name=", Internal.sanitize(this.event_name), arrayList);
        com.google.android.gms.internal.ads.a.v("adjoining_text=", Internal.sanitize(this.adjoining_text), arrayList);
        com.google.android.gms.internal.ads.a.v("adjoining_text_icon=", Internal.sanitize(this.adjoining_text_icon), arrayList);
        com.appsflyer.internal.k.y("show_separator=", arrayList, this.show_separator);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.appsflyer.internal.k.y("is_disabled=", arrayList, this.is_disabled);
        return CollectionsKt.b0(arrayList, ", ", "EventTriggerCtaConfig{", "}", null, 56);
    }

    public EventTriggerCtaConfig() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null);
    }

    public EventTriggerCtaConfig(@NotNull String str, @NotNull String str2, @NotNull String str3, LinearGradient linearGradient, @NotNull String str4, @NotNull String str5, LinearGradient linearGradient2, @NotNull EventTriggerCtaType eventTriggerCtaType, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, boolean z, Analytics analytics, boolean z2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.cta_text = str;
        this.cta_text_color_token = str2;
        this.drag_icon_image_id = str3;
        this.cta_bg_gradient = linearGradient;
        this.sub_text = str4;
        this.sub_text_color_token = str5;
        this.widget_bg_gradient = linearGradient2;
        this.cta_type = eventTriggerCtaType;
        this.deeplink = str6;
        this.event_name = str7;
        this.adjoining_text = str8;
        this.adjoining_text_icon = str9;
        this.show_separator = z;
        this.analytics = analytics;
        this.is_disabled = z2;
    }
}
