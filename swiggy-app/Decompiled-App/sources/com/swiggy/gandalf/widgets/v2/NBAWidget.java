package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.analytics.FirebaseAnalytics;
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
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001BBÏ\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b$\u0010#R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b%\u0010#R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b&\u0010#R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b'\u0010#R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b(\u0010#R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010!\u001a\u0004\b,\u0010#R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010-\u001a\u0004\b.\u0010/R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010-\u001a\u0004\b0\u0010/R\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010!\u001a\u0004\b1\u0010#R\u001a\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010!\u001a\u0004\b2\u0010#R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00103\u001a\u0004\b4\u00105R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u00106\u001a\u0004\b7\u00108R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u00109\u001a\u0004\b:\u0010;R\u001a\u0010\u001c\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010<\u001a\u0004\b=\u0010>R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010?\u001a\u0004\b@\u0010A¨\u0006C"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/NBAWidget;", "Lcom/squareup/wire/Message;", "", "", "id", "bg_color", EntityTileTextContainer.TITLE, "title_text_color", "subtitle", "subtitle_text_color", "", "Lcom/swiggy/gandalf/widgets/v2/NBAWidget$DishItem;", FirebaseAnalytics.Param.ITEMS, "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "lottie_info", "image_id", "Lcom/swiggy/gandalf/widgets/v2/SuperButton;", "primary_button", "secondary_button", "otp", "otp_bg_color", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "widget_padding", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/BorderAnimationConfig;", "border_animation_config", "", "shakeable", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/SuperButton;Lcom/swiggy/gandalf/widgets/v2/SuperButton;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Padding;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/BorderAnimationConfig;ZLokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getBg_color", "getTitle", "getTitle_text_color", "getSubtitle", "getSubtitle_text_color", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "getLottie_info", "()Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "getImage_id", "Lcom/swiggy/gandalf/widgets/v2/SuperButton;", "getPrimary_button", "()Lcom/swiggy/gandalf/widgets/v2/SuperButton;", "getSecondary_button", "getOtp", "getOtp_bg_color", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getWidget_padding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/BorderAnimationConfig;", "getBorder_animation_config", "()Lcom/swiggy/gandalf/widgets/v2/BorderAnimationConfig;", "Z", "getShakeable", "()Z", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "DishItem", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NBAWidget extends Message {

    @NotNull
    public static final ProtoAdapter<NBAWidget> ADAPTER = new uf(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(NBAWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.NBAWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/nba_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 14)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bgColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String bg_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BorderAnimationConfig#ADAPTER", jsonName = "borderAnimationConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 15)
    private final BorderAnimationConfig border_animation_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", oneofName = "logo_details", schemaIndex = 8, tag = 9)
    private final String image_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.NBAWidget$DishItem#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 6, tag = 7)
    @NotNull
    private final List<DishItem> items;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard$LotteCardInfo#ADAPTER", jsonName = "lottieInfo", oneofName = "logo_details", schemaIndex = 7, tag = 8)
    private final LotteInfoLayoutCard.LotteCardInfo lottie_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String otp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "otpBgColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 16)
    @NotNull
    private final String otp_bg_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SuperButton#ADAPTER", jsonName = "primaryButton", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final SuperButton primary_button;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SuperButton#ADAPTER", jsonName = "secondaryButton", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final SuperButton secondary_button;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    private final boolean shakeable;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subtitleTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String subtitle_text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String title_text_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", jsonName = "widgetPadding", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 13)
    private final Padding widget_padding;

    public NBAWidget(String str, String str2, String str3, String str4, String str5, String str6, List list, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, String str7, SuperButton superButton, SuperButton superButton2, String str8, String str9, Padding padding, Analytics analytics, BorderAnimationConfig borderAnimationConfig, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? EmptyList.f87280a : list, (i2 & 128) != 0 ? null : lotteCardInfo, (i2 & 256) != 0 ? null : str7, (i2 & 512) != 0 ? null : superButton, (i2 & 1024) != 0 ? null : superButton2, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str8, (i2 & 4096) == 0 ? str9 : "", (i2 & 8192) != 0 ? null : padding, (i2 & 16384) != 0 ? null : analytics, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : borderAnimationConfig, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? false : z, (i2 & 131072) != 0 ? ByteString.f88811d : byteString);
    }

    public static NBAWidget a(NBAWidget nBAWidget, List list, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, SuperButton superButton, SuperButton superButton2, Padding padding, Analytics analytics, BorderAnimationConfig borderAnimationConfig, ByteString byteString) {
        String str = nBAWidget.id;
        String str2 = nBAWidget.bg_color;
        String str3 = nBAWidget.title;
        String str4 = nBAWidget.title_text_color;
        String str5 = nBAWidget.subtitle;
        String str6 = nBAWidget.subtitle_text_color;
        String str7 = nBAWidget.image_id;
        String str8 = nBAWidget.otp;
        String str9 = nBAWidget.otp_bg_color;
        boolean z = nBAWidget.shakeable;
        nBAWidget.getClass();
        return new NBAWidget(str, str2, str3, str4, str5, str6, list, lotteCardInfo, str7, superButton, superButton2, str8, str9, padding, analytics, borderAnimationConfig, z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NBAWidget)) {
            return false;
        }
        NBAWidget nBAWidget = (NBAWidget) obj;
        return Intrinsics.e(unknownFields(), nBAWidget.unknownFields()) && Intrinsics.e(this.id, nBAWidget.id) && Intrinsics.e(this.bg_color, nBAWidget.bg_color) && Intrinsics.e(this.title, nBAWidget.title) && Intrinsics.e(this.title_text_color, nBAWidget.title_text_color) && Intrinsics.e(this.subtitle, nBAWidget.subtitle) && Intrinsics.e(this.subtitle_text_color, nBAWidget.subtitle_text_color) && Intrinsics.e(this.items, nBAWidget.items) && Intrinsics.e(this.lottie_info, nBAWidget.lottie_info) && Intrinsics.e(this.image_id, nBAWidget.image_id) && Intrinsics.e(this.primary_button, nBAWidget.primary_button) && Intrinsics.e(this.secondary_button, nBAWidget.secondary_button) && Intrinsics.e(this.otp, nBAWidget.otp) && Intrinsics.e(this.otp_bg_color, nBAWidget.otp_bg_color) && Intrinsics.e(this.widget_padding, nBAWidget.widget_padding) && Intrinsics.e(this.analytics, nBAWidget.analytics) && Intrinsics.e(this.border_animation_config, nBAWidget.border_animation_config) && this.shakeable == nBAWidget.shakeable;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getBg_color() {
        return this.bg_color;
    }

    public final BorderAnimationConfig getBorder_animation_config() {
        return this.border_animation_config;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final String getImage_id() {
        return this.image_id;
    }

    @NotNull
    public final List<DishItem> getItems() {
        return this.items;
    }

    public final LotteInfoLayoutCard.LotteCardInfo getLottie_info() {
        return this.lottie_info;
    }

    @NotNull
    public final String getOtp() {
        return this.otp;
    }

    @NotNull
    public final String getOtp_bg_color() {
        return this.otp_bg_color;
    }

    public final SuperButton getPrimary_button() {
        return this.primary_button;
    }

    public final SuperButton getSecondary_button() {
        return this.secondary_button;
    }

    public final boolean getShakeable() {
        return this.shakeable;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getSubtitle_text_color() {
        return this.subtitle_text_color;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTitle_text_color() {
        return this.title_text_color;
    }

    public final Padding getWidget_padding() {
        return this.widget_padding;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.bg_color), 37, this.title), 37, this.title_text_color), 37, this.subtitle), 37, this.subtitle_text_color), 37, this.items);
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfo = this.lottie_info;
        int iHashCode = (iD + (lotteCardInfo != null ? lotteCardInfo.hashCode() : 0)) * 37;
        String str = this.image_id;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        SuperButton superButton = this.primary_button;
        int iHashCode3 = (iHashCode2 + (superButton != null ? superButton.hashCode() : 0)) * 37;
        SuperButton superButton2 = this.secondary_button;
        int iB = defpackage.w.b(defpackage.w.b((iHashCode3 + (superButton2 != null ? superButton2.hashCode() : 0)) * 37, 37, this.otp), 37, this.otp_bg_color);
        Padding padding = this.widget_padding;
        int iHashCode4 = (iB + (padding != null ? padding.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode5 = (iHashCode4 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        BorderAnimationConfig borderAnimationConfig = this.border_animation_config;
        int iHashCode6 = Boolean.hashCode(this.shakeable) + ((iHashCode5 + (borderAnimationConfig != null ? borderAnimationConfig.hashCode() : 0)) * 37);
        this.hashCode = iHashCode6;
        return iHashCode6;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("bg_color=", Internal.sanitize(this.bg_color), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("title_text_color=", Internal.sanitize(this.title_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle_text_color=", Internal.sanitize(this.subtitle_text_color), arrayList);
        if (!this.items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("items=", arrayList, this.items);
        }
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfo = this.lottie_info;
        if (lotteCardInfo != null) {
            arrayList.add("lottie_info=" + lotteCardInfo);
        }
        String str = this.image_id;
        if (str != null) {
            com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(str), arrayList);
        }
        SuperButton superButton = this.primary_button;
        if (superButton != null) {
            arrayList.add("primary_button=" + superButton);
        }
        SuperButton superButton2 = this.secondary_button;
        if (superButton2 != null) {
            arrayList.add("secondary_button=" + superButton2);
        }
        com.google.android.gms.internal.ads.a.v("otp=", Internal.sanitize(this.otp), arrayList);
        com.google.android.gms.internal.ads.a.v("otp_bg_color=", Internal.sanitize(this.otp_bg_color), arrayList);
        Padding padding = this.widget_padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("widget_padding=", padding, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        BorderAnimationConfig borderAnimationConfig = this.border_animation_config;
        if (borderAnimationConfig != null) {
            arrayList.add("border_animation_config=" + borderAnimationConfig);
        }
        com.appsflyer.internal.k.y("shakeable=", arrayList, this.shakeable);
        return CollectionsKt.b0(arrayList, ", ", "NBAWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/NBAWidget$DishItem;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "veg_classifier", "", FirebaseAnalytics.Param.ITEM_NAME, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/VegClassifier;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "getVeg_classifier", "()Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "Ljava/lang/String;", "getItem_name", "()Ljava/lang/String;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class DishItem extends Message {

        @NotNull
        public static final ProtoAdapter<DishItem> ADAPTER = new vf(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DishItem.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.NBAWidget.DishItem", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/nba_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String item_name;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.VegClassifier#ADAPTER", jsonName = "vegClassifier", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final VegClassifier veg_classifier;

        public /* synthetic */ DishItem(VegClassifier vegClassifier, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE : vegClassifier, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static DishItem a(DishItem dishItem, ByteString byteString) {
            VegClassifier vegClassifier = dishItem.veg_classifier;
            String str = dishItem.item_name;
            dishItem.getClass();
            return new DishItem(vegClassifier, str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DishItem)) {
                return false;
            }
            DishItem dishItem = (DishItem) obj;
            return Intrinsics.e(unknownFields(), dishItem.unknownFields()) && Intrinsics.e(this.veg_classifier, dishItem.veg_classifier) && Intrinsics.e(this.item_name, dishItem.item_name);
        }

        @NotNull
        public final String getItem_name() {
            return this.item_name;
        }

        @NotNull
        public final VegClassifier getVeg_classifier() {
            return this.veg_classifier;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.item_name.hashCode() + ((this.veg_classifier.hashCode() + (unknownFields().hashCode() * 37)) * 37);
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
            arrayList.add("veg_classifier=" + this.veg_classifier);
            com.google.android.gms.internal.ads.a.v("item_name=", Internal.sanitize(this.item_name), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "DishItem{", "}", null, 56);
        }

        public DishItem() {
            this(null, null, null, 7, null);
        }

        public DishItem(@NotNull VegClassifier vegClassifier, @NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.veg_classifier = vegClassifier;
            this.item_name = str;
        }
    }

    public NBAWidget() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 262143, null);
    }

    public NBAWidget(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull List<DishItem> list, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, String str7, SuperButton superButton, SuperButton superButton2, @NotNull String str8, @NotNull String str9, Padding padding, Analytics analytics, BorderAnimationConfig borderAnimationConfig, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.bg_color = str2;
        this.title = str3;
        this.title_text_color = str4;
        this.subtitle = str5;
        this.subtitle_text_color = str6;
        this.lottie_info = lotteCardInfo;
        this.image_id = str7;
        this.primary_button = superButton;
        this.secondary_button = superButton2;
        this.otp = str8;
        this.otp_bg_color = str9;
        this.widget_padding = padding;
        this.analytics = analytics;
        this.border_animation_config = borderAnimationConfig;
        this.shakeable = z;
        this.items = Internal.immutableCopyOf(FirebaseAnalytics.Param.ITEMS, list);
        if (Internal.countNonNull(lotteCardInfo, str7) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of lottie_info, image_id may be non-null");
        throw null;
    }
}
