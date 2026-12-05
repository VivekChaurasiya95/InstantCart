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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0089\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\r\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010&\u001a\u0004\b)\u0010(R\u001a\u0010\u000e\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010&\u001a\u0004\b*\u0010(R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010.\u001a\u0004\b/\u00100R\u001a\u0010\u0014\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00101\u001a\u0004\b\u0014\u00102R\u001a\u0010\u0015\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010&\u001a\u0004\b3\u0010(¨\u00064"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PostOrderReminderWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Engagement;", "engagement", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "Lcom/swiggy/gandalf/widgets/v2/DismissButton;", "dismiss_button", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "text_info", "", "timer_text_color", "background_image_id", "product_image_id", "", "expires_in", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "frequency_capping_info", "", "is_timer_enabled", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Engagement;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/DismissButton;Lcom/swiggy/gandalf/widgets/v2/RichText;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;ZLjava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Engagement;", "getEngagement", "()Lcom/swiggy/gandalf/widgets/v2/Engagement;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/DismissButton;", "getDismiss_button", "()Lcom/swiggy/gandalf/widgets/v2/DismissButton;", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "getText_info", "()Lcom/swiggy/gandalf/widgets/v2/RichText;", "Ljava/lang/String;", "getTimer_text_color", "()Ljava/lang/String;", "getBackground_image_id", "getProduct_image_id", "J", "getExpires_in", "()J", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "getFrequency_capping_info", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "Z", "()Z", "getWidget_id", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PostOrderReminderWidget extends Message {

    @NotNull
    public static final ProtoAdapter<PostOrderReminderWidget> ADAPTER = new mi(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PostOrderReminderWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PostOrderReminderWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/post_order_reminder_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Cta action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String background_image_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DismissButton#ADAPTER", jsonName = "dismissButton", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final DismissButton dismiss_button;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Engagement#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Engagement engagement;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "expiresIn", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final long expires_in;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo#ADAPTER", jsonName = "frequencyCappingInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final FrequencyCappingInfo frequency_capping_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isTimerEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final boolean is_timer_enabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "productImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String product_image_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RichText#ADAPTER", jsonName = "textInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final RichText text_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "timerTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String timer_text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String widget_id;

    public /* synthetic */ PostOrderReminderWidget(Engagement engagement, Cta cta, DismissButton dismissButton, RichText richText, String str, String str2, String str3, long j2, FrequencyCappingInfo frequencyCappingInfo, boolean z, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : engagement, (i2 & 2) != 0 ? null : cta, (i2 & 4) != 0 ? null : dismissButton, (i2 & 8) != 0 ? null : richText, (i2 & 16) != 0 ? "" : str, (i2 & 32) != 0 ? "" : str2, (i2 & 64) != 0 ? "" : str3, (i2 & 128) != 0 ? 0L : j2, (i2 & 256) == 0 ? frequencyCappingInfo : null, (i2 & 512) != 0 ? false : z, (i2 & 1024) == 0 ? str4 : "", (i2 & Barcode.FORMAT_PDF417) != 0 ? ByteString.f88811d : byteString);
    }

    public static PostOrderReminderWidget a(PostOrderReminderWidget postOrderReminderWidget, Engagement engagement, Cta cta, DismissButton dismissButton, RichText richText, FrequencyCappingInfo frequencyCappingInfo, ByteString byteString) {
        String str = postOrderReminderWidget.timer_text_color;
        String str2 = postOrderReminderWidget.background_image_id;
        String str3 = postOrderReminderWidget.product_image_id;
        long j2 = postOrderReminderWidget.expires_in;
        boolean z = postOrderReminderWidget.is_timer_enabled;
        String str4 = postOrderReminderWidget.widget_id;
        postOrderReminderWidget.getClass();
        return new PostOrderReminderWidget(engagement, cta, dismissButton, richText, str, str2, str3, j2, frequencyCappingInfo, z, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PostOrderReminderWidget)) {
            return false;
        }
        PostOrderReminderWidget postOrderReminderWidget = (PostOrderReminderWidget) obj;
        return Intrinsics.e(unknownFields(), postOrderReminderWidget.unknownFields()) && Intrinsics.e(this.engagement, postOrderReminderWidget.engagement) && Intrinsics.e(this.action, postOrderReminderWidget.action) && Intrinsics.e(this.dismiss_button, postOrderReminderWidget.dismiss_button) && Intrinsics.e(this.text_info, postOrderReminderWidget.text_info) && Intrinsics.e(this.timer_text_color, postOrderReminderWidget.timer_text_color) && Intrinsics.e(this.background_image_id, postOrderReminderWidget.background_image_id) && Intrinsics.e(this.product_image_id, postOrderReminderWidget.product_image_id) && this.expires_in == postOrderReminderWidget.expires_in && Intrinsics.e(this.frequency_capping_info, postOrderReminderWidget.frequency_capping_info) && this.is_timer_enabled == postOrderReminderWidget.is_timer_enabled && Intrinsics.e(this.widget_id, postOrderReminderWidget.widget_id);
    }

    public final Cta getAction() {
        return this.action;
    }

    @NotNull
    public final String getBackground_image_id() {
        return this.background_image_id;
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

    @NotNull
    public final String getProduct_image_id() {
        return this.product_image_id;
    }

    public final RichText getText_info() {
        return this.text_info;
    }

    @NotNull
    public final String getTimer_text_color() {
        return this.timer_text_color;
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
        int iHashCode3 = (iHashCode2 + (cta != null ? cta.hashCode() : 0)) * 37;
        DismissButton dismissButton = this.dismiss_button;
        int iHashCode4 = (iHashCode3 + (dismissButton != null ? dismissButton.hashCode() : 0)) * 37;
        RichText richText = this.text_info;
        int iC = androidx.camera.camera2.internal.l.c(defpackage.w.b(defpackage.w.b(defpackage.w.b((iHashCode4 + (richText != null ? richText.hashCode() : 0)) * 37, 37, this.timer_text_color), 37, this.background_image_id), 37, this.product_image_id), 37, this.expires_in);
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        int iHashCode5 = this.widget_id.hashCode() + defpackage.w.c((iC + (frequencyCappingInfo != null ? frequencyCappingInfo.hashCode() : 0)) * 37, 37, this.is_timer_enabled);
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
        DismissButton dismissButton = this.dismiss_button;
        if (dismissButton != null) {
            arrayList.add("dismiss_button=" + dismissButton);
        }
        RichText richText = this.text_info;
        if (richText != null) {
            arrayList.add("text_info=" + richText);
        }
        com.google.android.gms.internal.ads.a.v("timer_text_color=", Internal.sanitize(this.timer_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("background_image_id=", Internal.sanitize(this.background_image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("product_image_id=", Internal.sanitize(this.product_image_id), arrayList);
        com.google.android.gms.internal.ads.a.o(this.expires_in, "expires_in=", arrayList);
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        if (frequencyCappingInfo != null) {
            arrayList.add("frequency_capping_info=" + frequencyCappingInfo);
        }
        com.appsflyer.internal.k.y("is_timer_enabled=", arrayList, this.is_timer_enabled);
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "PostOrderReminderWidget{", "}", null, 56);
    }

    public PostOrderReminderWidget() {
        this(null, null, null, null, null, null, null, 0L, null, false, null, null, 4095, null);
    }

    public PostOrderReminderWidget(Engagement engagement, Cta cta, DismissButton dismissButton, RichText richText, @NotNull String str, @NotNull String str2, @NotNull String str3, long j2, FrequencyCappingInfo frequencyCappingInfo, boolean z, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.engagement = engagement;
        this.action = cta;
        this.dismiss_button = dismissButton;
        this.text_info = richText;
        this.timer_text_color = str;
        this.background_image_id = str2;
        this.product_image_id = str3;
        this.expires_in = j2;
        this.frequency_capping_info = frequencyCappingInfo;
        this.is_timer_enabled = z;
        this.widget_id = str4;
    }
}
