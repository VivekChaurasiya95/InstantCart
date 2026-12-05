package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002()Bs\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b'\u0010\u0017¨\u0006*"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GiftRevealWidget;", "Lcom/squareup/wire/Message;", "", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "banner_id", EntityTileTextContainer.TITLE, "sub_title", "Lcom/swiggy/gandalf/widgets/v2/GiftRevealWidget$OfferBanner;", "offer", "Lcom/swiggy/gandalf/widgets/v2/GiftRevealWidget$Timer;", "timer", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "accessibility", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "lottie_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/GiftRevealWidget$OfferBanner;Lcom/swiggy/gandalf/widgets/v2/GiftRevealWidget$Timer;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "getBanner_id", "getTitle", "getSub_title", "Lcom/swiggy/gandalf/widgets/v2/GiftRevealWidget$OfferBanner;", "getOffer", "()Lcom/swiggy/gandalf/widgets/v2/GiftRevealWidget$OfferBanner;", "Lcom/swiggy/gandalf/widgets/v2/GiftRevealWidget$Timer;", "getTimer", "()Lcom/swiggy/gandalf/widgets/v2/GiftRevealWidget$Timer;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getAccessibility", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getLottie_id", "OfferBanner", "Timer", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GiftRevealWidget extends Message {

    @NotNull
    public static final ProtoAdapter<GiftRevealWidget> ADAPTER = new u8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GiftRevealWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.GiftRevealWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/gift_reveal_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final ImageInfoLayoutCard.Accessibility accessibility;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Cta action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bannerId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String banner_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lottieId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String lottie_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GiftRevealWidget$OfferBanner#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final OfferBanner offer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String sub_title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GiftRevealWidget$Timer#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Timer timer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String widget_id;

    public /* synthetic */ GiftRevealWidget(String str, String str2, String str3, String str4, OfferBanner offerBanner, Timer timer, ImageInfoLayoutCard.Accessibility accessibility, Cta cta, String str5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? null : offerBanner, (i2 & 32) != 0 ? null : timer, (i2 & 64) != 0 ? null : accessibility, (i2 & 128) != 0 ? null : cta, (i2 & 256) != 0 ? "" : str5, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static GiftRevealWidget a(GiftRevealWidget giftRevealWidget, OfferBanner offerBanner, Timer timer, ImageInfoLayoutCard.Accessibility accessibility, Cta cta, ByteString byteString) {
        String str = giftRevealWidget.widget_id;
        String str2 = giftRevealWidget.banner_id;
        String str3 = giftRevealWidget.title;
        String str4 = giftRevealWidget.sub_title;
        String str5 = giftRevealWidget.lottie_id;
        giftRevealWidget.getClass();
        return new GiftRevealWidget(str, str2, str3, str4, offerBanner, timer, accessibility, cta, str5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GiftRevealWidget)) {
            return false;
        }
        GiftRevealWidget giftRevealWidget = (GiftRevealWidget) obj;
        return Intrinsics.e(unknownFields(), giftRevealWidget.unknownFields()) && Intrinsics.e(this.widget_id, giftRevealWidget.widget_id) && Intrinsics.e(this.banner_id, giftRevealWidget.banner_id) && Intrinsics.e(this.title, giftRevealWidget.title) && Intrinsics.e(this.sub_title, giftRevealWidget.sub_title) && Intrinsics.e(this.offer, giftRevealWidget.offer) && Intrinsics.e(this.timer, giftRevealWidget.timer) && Intrinsics.e(this.accessibility, giftRevealWidget.accessibility) && Intrinsics.e(this.action, giftRevealWidget.action) && Intrinsics.e(this.lottie_id, giftRevealWidget.lottie_id);
    }

    public final ImageInfoLayoutCard.Accessibility getAccessibility() {
        return this.accessibility;
    }

    public final Cta getAction() {
        return this.action;
    }

    @NotNull
    public final String getBanner_id() {
        return this.banner_id;
    }

    @NotNull
    public final String getLottie_id() {
        return this.lottie_id;
    }

    public final OfferBanner getOffer() {
        return this.offer;
    }

    @NotNull
    public final String getSub_title() {
        return this.sub_title;
    }

    public final Timer getTimer() {
        return this.timer;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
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
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.widget_id), 37, this.banner_id), 37, this.title), 37, this.sub_title);
        OfferBanner offerBanner = this.offer;
        int iHashCode = (iB + (offerBanner != null ? offerBanner.hashCode() : 0)) * 37;
        Timer timer = this.timer;
        int iHashCode2 = (iHashCode + (timer != null ? timer.hashCode() : 0)) * 37;
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        int iHashCode3 = (iHashCode2 + (accessibility != null ? accessibility.hashCode() : 0)) * 37;
        Cta cta = this.action;
        int iHashCode4 = this.lottie_id.hashCode() + ((iHashCode3 + (cta != null ? cta.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        com.google.android.gms.internal.ads.a.v("banner_id=", Internal.sanitize(this.banner_id), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_title=", Internal.sanitize(this.sub_title), arrayList);
        OfferBanner offerBanner = this.offer;
        if (offerBanner != null) {
            arrayList.add("offer=" + offerBanner);
        }
        Timer timer = this.timer;
        if (timer != null) {
            arrayList.add("timer=" + timer);
        }
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        if (accessibility != null) {
            h.y("accessibility=", accessibility, arrayList);
        }
        Cta cta = this.action;
        if (cta != null) {
            com.appsflyer.internal.k.u("action=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("lottie_id=", Internal.sanitize(this.lottie_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "GiftRevealWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GiftRevealWidget$OfferBanner;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "sub_title", "prefix_offer_text", "coupon_code", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSub_title", "getPrefix_offer_text", "getCoupon_code", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class OfferBanner extends Message {

        @NotNull
        public static final ProtoAdapter<OfferBanner> ADAPTER = new v8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OfferBanner.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.GiftRevealWidget.OfferBanner", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/gift_reveal_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "couponCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String coupon_code;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "prefixOfferText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String prefix_offer_text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String sub_title;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String title;

        public /* synthetic */ OfferBanner(String str, String str2, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static OfferBanner a(OfferBanner offerBanner, ByteString byteString) {
            String str = offerBanner.title;
            String str2 = offerBanner.sub_title;
            String str3 = offerBanner.prefix_offer_text;
            String str4 = offerBanner.coupon_code;
            offerBanner.getClass();
            return new OfferBanner(str, str2, str3, str4, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof OfferBanner)) {
                return false;
            }
            OfferBanner offerBanner = (OfferBanner) obj;
            return Intrinsics.e(unknownFields(), offerBanner.unknownFields()) && Intrinsics.e(this.title, offerBanner.title) && Intrinsics.e(this.sub_title, offerBanner.sub_title) && Intrinsics.e(this.prefix_offer_text, offerBanner.prefix_offer_text) && Intrinsics.e(this.coupon_code, offerBanner.coupon_code);
        }

        @NotNull
        public final String getCoupon_code() {
            return this.coupon_code;
        }

        @NotNull
        public final String getPrefix_offer_text() {
            return this.prefix_offer_text;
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
            int iHashCode = this.coupon_code.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.sub_title), 37, this.prefix_offer_text);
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
            com.google.android.gms.internal.ads.a.v("prefix_offer_text=", Internal.sanitize(this.prefix_offer_text), arrayList);
            com.google.android.gms.internal.ads.a.v("coupon_code=", Internal.sanitize(this.coupon_code), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "OfferBanner{", "}", null, 56);
        }

        public OfferBanner() {
            this(null, null, null, null, null, 31, null);
        }

        public OfferBanner(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.title = str;
            this.sub_title = str2;
            this.prefix_offer_text = str3;
            this.coupon_code = str4;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u0004\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GiftRevealWidget$Timer;", "Lcom/squareup/wire/Message;", "", "", "is_timer_enabled", "", "expires_in_seconds", "", "prefix_text", "Lokio/ByteString;", "unknownFields", "<init>", "(ZJLjava/lang/String;Lokio/ByteString;)V", "Z", "()Z", "J", "getExpires_in_seconds", "()J", "Ljava/lang/String;", "getPrefix_text", "()Ljava/lang/String;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Timer extends Message {

        @NotNull
        public static final ProtoAdapter<Timer> ADAPTER = new w8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Timer.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.GiftRevealWidget.Timer", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/gift_reveal_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "expiresInSeconds", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final long expires_in_seconds;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isTimerEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final boolean is_timer_enabled;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "prefixText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 4)
        @NotNull
        private final String prefix_text;

        public /* synthetic */ Timer(boolean z, long j2, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? 0L : j2, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static Timer a(Timer timer, ByteString byteString) {
            boolean z = timer.is_timer_enabled;
            long j2 = timer.expires_in_seconds;
            String str = timer.prefix_text;
            timer.getClass();
            return new Timer(z, j2, str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Timer)) {
                return false;
            }
            Timer timer = (Timer) obj;
            return Intrinsics.e(unknownFields(), timer.unknownFields()) && this.is_timer_enabled == timer.is_timer_enabled && this.expires_in_seconds == timer.expires_in_seconds && Intrinsics.e(this.prefix_text, timer.prefix_text);
        }

        public final long getExpires_in_seconds() {
            return this.expires_in_seconds;
        }

        @NotNull
        public final String getPrefix_text() {
            return this.prefix_text;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.prefix_text.hashCode() + androidx.camera.camera2.internal.l.c(defpackage.w.c(unknownFields().hashCode() * 37, 37, this.is_timer_enabled), 37, this.expires_in_seconds);
            this.hashCode = iHashCode;
            return iHashCode;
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
            com.appsflyer.internal.k.y("is_timer_enabled=", arrayList, this.is_timer_enabled);
            com.google.android.gms.internal.ads.a.o(this.expires_in_seconds, "expires_in_seconds=", arrayList);
            com.google.android.gms.internal.ads.a.v("prefix_text=", Internal.sanitize(this.prefix_text), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Timer{", "}", null, 56);
        }

        public Timer() {
            this(false, 0L, null, null, 15, null);
        }

        public Timer(boolean z, long j2, @NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.is_timer_enabled = z;
            this.expires_in_seconds = j2;
            this.prefix_text = str;
        }
    }

    public GiftRevealWidget() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public GiftRevealWidget(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, OfferBanner offerBanner, Timer timer, ImageInfoLayoutCard.Accessibility accessibility, Cta cta, @NotNull String str5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.widget_id = str;
        this.banner_id = str2;
        this.title = str3;
        this.sub_title = str4;
        this.offer = offerBanner;
        this.timer = timer;
        this.accessibility = accessibility;
        this.action = cta;
        this.lottie_id = str5;
    }
}
