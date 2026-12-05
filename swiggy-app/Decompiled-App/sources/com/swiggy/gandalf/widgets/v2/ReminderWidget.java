package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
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
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B«\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010&\u001a\u0004\b/\u0010(R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00100\u001a\u0004\b1\u00102R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00103\u001a\u0004\b4\u00105R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00106\u001a\u0004\b7\u00108R\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00109\u001a\u0004\b\u0015\u0010:R\u001a\u0010\u0016\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010&\u001a\u0004\b;\u0010(R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010<\u001a\u0004\b=\u0010>R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010\u001b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010&\u001a\u0004\bB\u0010(¨\u0006C"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ReminderWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Engagement;", "engagement", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "", "background_color", "Lcom/swiggy/gandalf/widgets/v2/DismissButton;", "dismiss_button", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "text_info", "creative_id", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "creative_type", "", "expires_in", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "frequency_capping_info", "", "is_timer_enabled", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/OfferTimerTextInfo;", "offer_timer_text_info", "border_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Engagement;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/DismissButton;Lcom/swiggy/gandalf/widgets/v2/RichText;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/CreativeType;JLcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;ZLjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/OfferTimerTextInfo;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Engagement;", "getEngagement", "()Lcom/swiggy/gandalf/widgets/v2/Engagement;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Ljava/lang/String;", "getBackground_color", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/DismissButton;", "getDismiss_button", "()Lcom/swiggy/gandalf/widgets/v2/DismissButton;", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "getText_info", "()Lcom/swiggy/gandalf/widgets/v2/RichText;", "getCreative_id", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "getCreative_type", "()Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "J", "getExpires_in", "()J", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "getFrequency_capping_info", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "Z", "()Z", "getWidget_id", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/OfferTimerTextInfo;", "getOffer_timer_text_info", "()Lcom/swiggy/gandalf/widgets/v2/OfferTimerTextInfo;", "getBorder_color", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ReminderWidget extends Message {

    @NotNull
    public static final ProtoAdapter<ReminderWidget> ADAPTER = new bk(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ReminderWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ReminderWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/reminder_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Cta action;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "borderColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final String border_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String creative_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CreativeType#ADAPTER", jsonName = "creativeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final CreativeType creative_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DismissButton#ADAPTER", jsonName = "dismissButton", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final DismissButton dismiss_button;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Engagement#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Engagement engagement;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "expiresIn", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final long expires_in;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo#ADAPTER", jsonName = "frequencyCappingInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final FrequencyCappingInfo frequency_capping_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isTimerEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final boolean is_timer_enabled;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.OfferTimerTextInfo#ADAPTER", jsonName = "offerTimerTextInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final OfferTimerTextInfo offer_timer_text_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RichText#ADAPTER", jsonName = "textInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final RichText text_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String widget_id;

    public /* synthetic */ ReminderWidget(Engagement engagement, Cta cta, String str, DismissButton dismissButton, RichText richText, String str2, CreativeType creativeType, long j2, FrequencyCappingInfo frequencyCappingInfo, boolean z, String str3, Analytics analytics, OfferTimerTextInfo offerTimerTextInfo, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : engagement, (i2 & 2) != 0 ? null : cta, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? null : dismissButton, (i2 & 16) != 0 ? null : richText, (i2 & 32) != 0 ? "" : str2, (i2 & 64) != 0 ? CreativeType.CREATIVE_TYPE_INVALID.INSTANCE : creativeType, (i2 & 128) != 0 ? 0L : j2, (i2 & 256) != 0 ? null : frequencyCappingInfo, (i2 & 512) != 0 ? false : z, (i2 & 1024) != 0 ? "" : str3, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : analytics, (i2 & 4096) != 0 ? null : offerTimerTextInfo, (i2 & 8192) == 0 ? str4 : "", (i2 & 16384) != 0 ? ByteString.f88811d : byteString);
    }

    public static ReminderWidget a(ReminderWidget reminderWidget, Engagement engagement, Cta cta, DismissButton dismissButton, RichText richText, FrequencyCappingInfo frequencyCappingInfo, Analytics analytics, OfferTimerTextInfo offerTimerTextInfo, ByteString byteString) {
        String str = reminderWidget.background_color;
        String str2 = reminderWidget.creative_id;
        CreativeType creativeType = reminderWidget.creative_type;
        long j2 = reminderWidget.expires_in;
        boolean z = reminderWidget.is_timer_enabled;
        String str3 = reminderWidget.widget_id;
        String str4 = reminderWidget.border_color;
        reminderWidget.getClass();
        return new ReminderWidget(engagement, cta, str, dismissButton, richText, str2, creativeType, j2, frequencyCappingInfo, z, str3, analytics, offerTimerTextInfo, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReminderWidget)) {
            return false;
        }
        ReminderWidget reminderWidget = (ReminderWidget) obj;
        return Intrinsics.e(unknownFields(), reminderWidget.unknownFields()) && Intrinsics.e(this.engagement, reminderWidget.engagement) && Intrinsics.e(this.action, reminderWidget.action) && Intrinsics.e(this.background_color, reminderWidget.background_color) && Intrinsics.e(this.dismiss_button, reminderWidget.dismiss_button) && Intrinsics.e(this.text_info, reminderWidget.text_info) && Intrinsics.e(this.creative_id, reminderWidget.creative_id) && Intrinsics.e(this.creative_type, reminderWidget.creative_type) && this.expires_in == reminderWidget.expires_in && Intrinsics.e(this.frequency_capping_info, reminderWidget.frequency_capping_info) && this.is_timer_enabled == reminderWidget.is_timer_enabled && Intrinsics.e(this.widget_id, reminderWidget.widget_id) && Intrinsics.e(this.analytics, reminderWidget.analytics) && Intrinsics.e(this.offer_timer_text_info, reminderWidget.offer_timer_text_info) && Intrinsics.e(this.border_color, reminderWidget.border_color);
    }

    public final Cta getAction() {
        return this.action;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    @NotNull
    public final String getBorder_color() {
        return this.border_color;
    }

    @NotNull
    public final String getCreative_id() {
        return this.creative_id;
    }

    @NotNull
    public final CreativeType getCreative_type() {
        return this.creative_type;
    }

    public final DismissButton getDismiss_button() {
        return this.dismiss_button;
    }

    public final Engagement getEngagement() {
        return this.engagement;
    }

    public final long getExpires_in() {
        return this.expires_in;
    }

    public final FrequencyCappingInfo getFrequency_capping_info() {
        return this.frequency_capping_info;
    }

    public final OfferTimerTextInfo getOffer_timer_text_info() {
        return this.offer_timer_text_info;
    }

    public final RichText getText_info() {
        return this.text_info;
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
        Engagement engagement = this.engagement;
        int iHashCode2 = (iHashCode + (engagement != null ? engagement.hashCode() : 0)) * 37;
        Cta cta = this.action;
        int iB = defpackage.w.b((iHashCode2 + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.background_color);
        DismissButton dismissButton = this.dismiss_button;
        int iHashCode3 = (iB + (dismissButton != null ? dismissButton.hashCode() : 0)) * 37;
        RichText richText = this.text_info;
        int iC = androidx.camera.camera2.internal.l.c((this.creative_type.hashCode() + defpackage.w.b((iHashCode3 + (richText != null ? richText.hashCode() : 0)) * 37, 37, this.creative_id)) * 37, 37, this.expires_in);
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        int iB2 = defpackage.w.b(defpackage.w.c((iC + (frequencyCappingInfo != null ? frequencyCappingInfo.hashCode() : 0)) * 37, 37, this.is_timer_enabled), 37, this.widget_id);
        Analytics analytics = this.analytics;
        int iHashCode4 = (iB2 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        OfferTimerTextInfo offerTimerTextInfo = this.offer_timer_text_info;
        int iHashCode5 = this.border_color.hashCode() + ((iHashCode4 + (offerTimerTextInfo != null ? offerTimerTextInfo.hashCode() : 0)) * 37);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    /* JADX INFO: renamed from: is_timer_enabled, reason: from getter */
    public final boolean getIs_timer_enabled() {
        return this.is_timer_enabled;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Engagement engagement = this.engagement;
        if (engagement != null) {
            arrayList.add("engagement=" + engagement);
        }
        Cta cta = this.action;
        if (cta != null) {
            com.appsflyer.internal.k.u("action=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        DismissButton dismissButton = this.dismiss_button;
        if (dismissButton != null) {
            arrayList.add("dismiss_button=" + dismissButton);
        }
        RichText richText = this.text_info;
        if (richText != null) {
            arrayList.add("text_info=" + richText);
        }
        com.google.android.gms.internal.ads.a.v("creative_id=", Internal.sanitize(this.creative_id), arrayList);
        arrayList.add("creative_type=" + this.creative_type);
        com.google.android.gms.internal.ads.a.o(this.expires_in, "expires_in=", arrayList);
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        if (frequencyCappingInfo != null) {
            arrayList.add("frequency_capping_info=" + frequencyCappingInfo);
        }
        com.appsflyer.internal.k.y("is_timer_enabled=", arrayList, this.is_timer_enabled);
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        OfferTimerTextInfo offerTimerTextInfo = this.offer_timer_text_info;
        if (offerTimerTextInfo != null) {
            arrayList.add("offer_timer_text_info=" + offerTimerTextInfo);
        }
        com.google.android.gms.internal.ads.a.v("border_color=", Internal.sanitize(this.border_color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ReminderWidget{", "}", null, 56);
    }

    public ReminderWidget() {
        this(null, null, null, null, null, null, null, 0L, null, false, null, null, null, null, null, 32767, null);
    }

    public ReminderWidget(Engagement engagement, Cta cta, @NotNull String str, DismissButton dismissButton, RichText richText, @NotNull String str2, @NotNull CreativeType creativeType, long j2, FrequencyCappingInfo frequencyCappingInfo, boolean z, @NotNull String str3, Analytics analytics, OfferTimerTextInfo offerTimerTextInfo, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.engagement = engagement;
        this.action = cta;
        this.background_color = str;
        this.dismiss_button = dismissButton;
        this.text_info = richText;
        this.creative_id = str2;
        this.creative_type = creativeType;
        this.expires_in = j2;
        this.frequency_capping_info = frequencyCappingInfo;
        this.is_timer_enabled = z;
        this.widget_id = str3;
        this.analytics = analytics;
        this.offer_timer_text_info = offerTimerTextInfo;
        this.border_color = str4;
    }
}
