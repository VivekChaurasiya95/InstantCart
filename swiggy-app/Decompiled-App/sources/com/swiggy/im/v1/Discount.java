package com.swiggy.im.v1;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002?@BÙ\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\"R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\"R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b%\u0010\"R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b&\u0010\"R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b'\u0010\"R\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b(\u0010\"R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010 \u001a\u0004\b/\u0010\"R\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010 \u001a\u0004\b0\u0010\"R\u001a\u0010\u0013\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010,\u001a\u0004\b1\u0010.R\u001a\u0010\u0014\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010,\u001a\u0004\b2\u0010.R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00103\u001a\u0004\b4\u00105R\u001a\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010 \u001a\u0004\b6\u0010\"R\u001a\u0010\u0018\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010 \u001a\u0004\b7\u0010\"R\u001a\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010 \u001a\u0004\b8\u0010\"R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u00109\u001a\u0004\b:\u0010;R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010<\u001a\u0004\b=\u0010>¨\u0006A"}, d2 = {"Lcom/swiggy/im/v1/Discount;", "Lcom/squareup/wire/Message;", "", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "short_description", "discount_type", "logo_id", EntityTileTextContainer.TITLE, "sub_title", "", "tnc", "coupon_code", "", "super_offer", "", "discount_cap", "valid_till", "offer_id", "minimum_order_value", "discount_value", "Lcom/swiggy/im/v1/Discount$Nudge;", "nudge", "prev_mov_text", "post_mov_text", "discount_on_type", "Lcom/swiggy/im/v1/Discount$InclusiveOfferTag;", "inclusive_offer_tag", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ZDLjava/lang/String;Ljava/lang/String;DDLcom/swiggy/im/v1/Discount$Nudge;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/im/v1/Discount$InclusiveOfferTag;Lokio/ByteString;)V", "Ljava/lang/String;", "getDescription", "()Ljava/lang/String;", "getShort_description", "getDiscount_type", "getLogo_id", "getTitle", "getSub_title", "getCoupon_code", "Z", "getSuper_offer", "()Z", "D", "getDiscount_cap", "()D", "getValid_till", "getOffer_id", "getMinimum_order_value", "getDiscount_value", "Lcom/swiggy/im/v1/Discount$Nudge;", "getNudge", "()Lcom/swiggy/im/v1/Discount$Nudge;", "getPrev_mov_text", "getPost_mov_text", "getDiscount_on_type", "Lcom/swiggy/im/v1/Discount$InclusiveOfferTag;", "getInclusive_offer_tag", "()Lcom/swiggy/im/v1/Discount$InclusiveOfferTag;", "Ljava/util/List;", "getTnc", "()Ljava/util/List;", "Nudge", "InclusiveOfferTag", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Discount extends Message {

    @NotNull
    public static final ProtoAdapter<Discount> ADAPTER = new b0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Discount.class), "type.googleapis.com/swiggy.im.v1.Discount", Syntax.PROTO_3, null, "swiggy/im/v1/discount_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "couponCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String coupon_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", jsonName = "discountCap", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final double discount_cap;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "discountOnType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    @NotNull
    private final String discount_on_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "discountType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String discount_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", jsonName = "discountValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final double discount_value;

    @WireField(adapter = "com.swiggy.im.v1.Discount$InclusiveOfferTag#ADAPTER", jsonName = "inclusiveOfferTag", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    private final InclusiveOfferTag inclusive_offer_tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "logoId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String logo_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", jsonName = "minimumOrderValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final double minimum_order_value;

    @WireField(adapter = "com.swiggy.im.v1.Discount$Nudge#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final Nudge nudge;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String offer_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "postMovText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    @NotNull
    private final String post_mov_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "prevMovText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    @NotNull
    private final String prev_mov_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "shortDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String short_description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String sub_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "superOffer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final boolean super_offer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 6, tag = 7)
    @NotNull
    private final List<String> tnc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "validTill", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String valid_till;

    public Discount(String str, String str2, String str3, String str4, String str5, String str6, List list, String str7, boolean z, double d2, String str8, String str9, double d3, double d4, Nudge nudge, String str10, String str11, String str12, InclusiveOfferTag inclusiveOfferTag, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? EmptyList.f87280a : list, (i2 & 128) != 0 ? "" : str7, (i2 & 256) != 0 ? false : z, (i2 & 512) != 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d2, (i2 & 1024) != 0 ? "" : str8, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str9, (i2 & 4096) != 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d3, (i2 & 8192) != 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d4, (i2 & 16384) != 0 ? null : nudge, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? "" : str10, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? "" : str11, (i2 & 131072) == 0 ? str12 : "", (i2 & 262144) == 0 ? inclusiveOfferTag : null, (i2 & 524288) != 0 ? ByteString.f88811d : byteString);
    }

    public static Discount a(Discount discount, Nudge nudge, InclusiveOfferTag inclusiveOfferTag, ByteString byteString) {
        String str = discount.description;
        String str2 = discount.short_description;
        String str3 = discount.discount_type;
        String str4 = discount.logo_id;
        String str5 = discount.title;
        String str6 = discount.sub_title;
        List<String> list = discount.tnc;
        String str7 = discount.coupon_code;
        boolean z = discount.super_offer;
        double d2 = discount.discount_cap;
        String str8 = discount.valid_till;
        String str9 = discount.offer_id;
        double d3 = discount.minimum_order_value;
        double d4 = discount.discount_value;
        String str10 = discount.prev_mov_text;
        String str11 = discount.post_mov_text;
        String str12 = discount.discount_on_type;
        discount.getClass();
        return new Discount(str, str2, str3, str4, str5, str6, list, str7, z, d2, str8, str9, d3, d4, nudge, str10, str11, str12, inclusiveOfferTag, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Discount)) {
            return false;
        }
        Discount discount = (Discount) obj;
        return Intrinsics.e(unknownFields(), discount.unknownFields()) && Intrinsics.e(this.description, discount.description) && Intrinsics.e(this.short_description, discount.short_description) && Intrinsics.e(this.discount_type, discount.discount_type) && Intrinsics.e(this.logo_id, discount.logo_id) && Intrinsics.e(this.title, discount.title) && Intrinsics.e(this.sub_title, discount.sub_title) && Intrinsics.e(this.tnc, discount.tnc) && Intrinsics.e(this.coupon_code, discount.coupon_code) && this.super_offer == discount.super_offer && this.discount_cap == discount.discount_cap && Intrinsics.e(this.valid_till, discount.valid_till) && Intrinsics.e(this.offer_id, discount.offer_id) && this.minimum_order_value == discount.minimum_order_value && this.discount_value == discount.discount_value && Intrinsics.e(this.nudge, discount.nudge) && Intrinsics.e(this.prev_mov_text, discount.prev_mov_text) && Intrinsics.e(this.post_mov_text, discount.post_mov_text) && Intrinsics.e(this.discount_on_type, discount.discount_on_type) && Intrinsics.e(this.inclusive_offer_tag, discount.inclusive_offer_tag);
    }

    @NotNull
    public final String getCoupon_code() {
        return this.coupon_code;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final double getDiscount_cap() {
        return this.discount_cap;
    }

    @NotNull
    public final String getDiscount_on_type() {
        return this.discount_on_type;
    }

    @NotNull
    public final String getDiscount_type() {
        return this.discount_type;
    }

    public final double getDiscount_value() {
        return this.discount_value;
    }

    public final InclusiveOfferTag getInclusive_offer_tag() {
        return this.inclusive_offer_tag;
    }

    @NotNull
    public final String getLogo_id() {
        return this.logo_id;
    }

    public final double getMinimum_order_value() {
        return this.minimum_order_value;
    }

    public final Nudge getNudge() {
        return this.nudge;
    }

    @NotNull
    public final String getOffer_id() {
        return this.offer_id;
    }

    @NotNull
    public final String getPost_mov_text() {
        return this.post_mov_text;
    }

    @NotNull
    public final String getPrev_mov_text() {
        return this.prev_mov_text;
    }

    @NotNull
    public final String getShort_description() {
        return this.short_description;
    }

    @NotNull
    public final String getSub_title() {
        return this.sub_title;
    }

    public final boolean getSuper_offer() {
        return this.super_offer;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final List<String> getTnc() {
        return this.tnc;
    }

    @NotNull
    public final String getValid_till() {
        return this.valid_till;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.appcompat.widget.a1.b(this.discount_value, androidx.appcompat.widget.a1.b(this.minimum_order_value, defpackage.w.b(defpackage.w.b(androidx.appcompat.widget.a1.b(this.discount_cap, defpackage.w.c(defpackage.w.b(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.description), 37, this.short_description), 37, this.discount_type), 37, this.logo_id), 37, this.title), 37, this.sub_title), 37, this.tnc), 37, this.coupon_code), 37, this.super_offer), 37), 37, this.valid_till), 37, this.offer_id), 37), 37);
        Nudge nudge = this.nudge;
        int iB2 = defpackage.w.b(defpackage.w.b(defpackage.w.b((iB + (nudge != null ? nudge.hashCode() : 0)) * 37, 37, this.prev_mov_text), 37, this.post_mov_text), 37, this.discount_on_type);
        InclusiveOfferTag inclusiveOfferTag = this.inclusive_offer_tag;
        int iHashCode = iB2 + (inclusiveOfferTag != null ? inclusiveOfferTag.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        com.google.android.gms.internal.ads.a.v("short_description=", Internal.sanitize(this.short_description), arrayList);
        com.google.android.gms.internal.ads.a.v("discount_type=", Internal.sanitize(this.discount_type), arrayList);
        com.google.android.gms.internal.ads.a.v("logo_id=", Internal.sanitize(this.logo_id), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_title=", Internal.sanitize(this.sub_title), arrayList);
        if (!this.tnc.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("tnc=", Internal.sanitize(this.tnc), arrayList);
        }
        com.google.android.gms.internal.ads.a.v("coupon_code=", Internal.sanitize(this.coupon_code), arrayList);
        com.appsflyer.internal.k.y("super_offer=", arrayList, this.super_offer);
        com.appsflyer.internal.k.t("discount_cap=", this.discount_cap, arrayList);
        com.google.android.gms.internal.ads.a.v("valid_till=", Internal.sanitize(this.valid_till), arrayList);
        com.google.android.gms.internal.ads.a.v("offer_id=", Internal.sanitize(this.offer_id), arrayList);
        com.appsflyer.internal.k.t("minimum_order_value=", this.minimum_order_value, arrayList);
        com.appsflyer.internal.k.t("discount_value=", this.discount_value, arrayList);
        Nudge nudge = this.nudge;
        if (nudge != null) {
            arrayList.add("nudge=" + nudge);
        }
        com.google.android.gms.internal.ads.a.v("prev_mov_text=", Internal.sanitize(this.prev_mov_text), arrayList);
        com.google.android.gms.internal.ads.a.v("post_mov_text=", Internal.sanitize(this.post_mov_text), arrayList);
        com.google.android.gms.internal.ads.a.v("discount_on_type=", Internal.sanitize(this.discount_on_type), arrayList);
        InclusiveOfferTag inclusiveOfferTag = this.inclusive_offer_tag;
        if (inclusiveOfferTag != null) {
            arrayList.add("inclusive_offer_tag=" + inclusiveOfferTag);
        }
        return CollectionsKt.b0(arrayList, ", ", "Discount{", "}", null, 56);
    }

    public Discount() {
        this(null, null, null, null, null, null, null, null, false, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, null, null, null, null, 1048575, null);
    }

    public Discount(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull List<String> list, @NotNull String str7, boolean z, double d2, @NotNull String str8, @NotNull String str9, double d3, double d4, Nudge nudge, @NotNull String str10, @NotNull String str11, @NotNull String str12, InclusiveOfferTag inclusiveOfferTag, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.description = str;
        this.short_description = str2;
        this.discount_type = str3;
        this.logo_id = str4;
        this.title = str5;
        this.sub_title = str6;
        this.coupon_code = str7;
        this.super_offer = z;
        this.discount_cap = d2;
        this.valid_till = str8;
        this.offer_id = str9;
        this.minimum_order_value = d3;
        this.discount_value = d4;
        this.nudge = nudge;
        this.prev_mov_text = str10;
        this.post_mov_text = str11;
        this.discount_on_type = str12;
        this.inclusive_offer_tag = inclusiveOfferTag;
        this.tnc = Internal.immutableCopyOf("tnc", list);
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fBO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/swiggy/im/v1/Discount$Nudge;", "Lcom/squareup/wire/Message;", "", "", "message", "logo_id", "", "threshold", "", "frequency", "timeout", "Lcom/swiggy/im/v1/Discount$Nudge$CTA;", "cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;DIILcom/swiggy/im/v1/Discount$Nudge$CTA;Lokio/ByteString;)V", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "getLogo_id", "D", "getThreshold", "()D", "I", "getFrequency", "()I", "getTimeout", "Lcom/swiggy/im/v1/Discount$Nudge$CTA;", "getCta", "()Lcom/swiggy/im/v1/Discount$Nudge$CTA;", "CTA", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Nudge extends Message {

        @NotNull
        public static final ProtoAdapter<Nudge> ADAPTER = new e0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Nudge.class), "type.googleapis.com/swiggy.im.v1.Discount.Nudge", Syntax.PROTO_3, null, "swiggy/im/v1/discount_info.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.im.v1.Discount$Nudge$CTA#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final CTA cta;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final int frequency;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "logoId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String logo_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String message;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final double threshold;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final int timeout;

        public /* synthetic */ Nudge(String str, String str2, double d2, int i2, int i3, CTA cta, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d2, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? 0 : i3, (i4 & 32) != 0 ? null : cta, (i4 & 64) != 0 ? ByteString.f88811d : byteString);
        }

        public static Nudge a(Nudge nudge, CTA cta, ByteString byteString) {
            String str = nudge.message;
            String str2 = nudge.logo_id;
            double d2 = nudge.threshold;
            int i2 = nudge.frequency;
            int i3 = nudge.timeout;
            nudge.getClass();
            return new Nudge(str, str2, d2, i2, i3, cta, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Nudge)) {
                return false;
            }
            Nudge nudge = (Nudge) obj;
            return Intrinsics.e(unknownFields(), nudge.unknownFields()) && Intrinsics.e(this.message, nudge.message) && Intrinsics.e(this.logo_id, nudge.logo_id) && this.threshold == nudge.threshold && this.frequency == nudge.frequency && this.timeout == nudge.timeout && Intrinsics.e(this.cta, nudge.cta);
        }

        public final CTA getCta() {
            return this.cta;
        }

        public final int getFrequency() {
            return this.frequency;
        }

        @NotNull
        public final String getLogo_id() {
            return this.logo_id;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public final double getThreshold() {
            return this.threshold;
        }

        public final int getTimeout() {
            return this.timeout;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = androidx.camera.camera2.internal.l.b(this.timeout, androidx.camera.camera2.internal.l.b(this.frequency, androidx.appcompat.widget.a1.b(this.threshold, defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.message), 37, this.logo_id), 37), 37), 37);
            CTA cta = this.cta;
            int iHashCode = iB + (cta != null ? cta.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("message=", Internal.sanitize(this.message), arrayList);
            com.google.android.gms.internal.ads.a.v("logo_id=", Internal.sanitize(this.logo_id), arrayList);
            com.appsflyer.internal.k.t("threshold=", this.threshold, arrayList);
            com.appsflyer.internal.k.q(this.frequency, "frequency=", arrayList);
            com.appsflyer.internal.k.q(this.timeout, "timeout=", arrayList);
            CTA cta = this.cta;
            if (cta != null) {
                arrayList.add("cta=" + cta);
            }
            return CollectionsKt.b0(arrayList, ", ", "Nudge{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/im/v1/Discount$Nudge$CTA;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "link", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getLink", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class CTA extends Message {

            @NotNull
            public static final ProtoAdapter<CTA> ADAPTER = new d0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CTA.class), "type.googleapis.com/swiggy.im.v1.Discount.Nudge.CTA", Syntax.PROTO_3, null, "swiggy/im/v1/discount_info.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            @NotNull
            private final String link;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final String text;

            public /* synthetic */ CTA(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
            }

            public static CTA a(CTA cta, ByteString byteString) {
                String str = cta.text;
                String str2 = cta.link;
                cta.getClass();
                return new CTA(str, str2, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof CTA)) {
                    return false;
                }
                CTA cta = (CTA) obj;
                return Intrinsics.e(unknownFields(), cta.unknownFields()) && Intrinsics.e(this.text, cta.text) && Intrinsics.e(this.link, cta.link);
            }

            @NotNull
            public final String getLink() {
                return this.link;
            }

            @NotNull
            public final String getText() {
                return this.text;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.link.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text);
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
                com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
                com.google.android.gms.internal.ads.a.v("link=", Internal.sanitize(this.link), arrayList);
                return CollectionsKt.b0(arrayList, ", ", "CTA{", "}", null, 56);
            }

            public CTA() {
                this(null, null, null, 7, null);
            }

            public CTA(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.text = str;
                this.link = str2;
            }
        }

        public Nudge() {
            this(null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 0, 0, null, null, 127, null);
        }

        public Nudge(@NotNull String str, @NotNull String str2, double d2, int i2, int i3, CTA cta, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.message = str;
            this.logo_id = str2;
            this.threshold = d2;
            this.frequency = i2;
            this.timeout = i3;
            this.cta = cta;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/im/v1/Discount$InclusiveOfferTag;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "avail_msg", "prev_mov_text", "post_mov_text", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getAvail_msg", "getPrev_mov_text", "getPost_mov_text", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class InclusiveOfferTag extends Message {

        @NotNull
        public static final ProtoAdapter<InclusiveOfferTag> ADAPTER = new c0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(InclusiveOfferTag.class), "type.googleapis.com/swiggy.im.v1.Discount.InclusiveOfferTag", Syntax.PROTO_3, null, "swiggy/im/v1/discount_info.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "availMsg", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String avail_msg;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "postMovText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String post_mov_text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "prevMovText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String prev_mov_text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String text;

        public /* synthetic */ InclusiveOfferTag(String str, String str2, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static InclusiveOfferTag a(InclusiveOfferTag inclusiveOfferTag, ByteString byteString) {
            String str = inclusiveOfferTag.text;
            String str2 = inclusiveOfferTag.avail_msg;
            String str3 = inclusiveOfferTag.prev_mov_text;
            String str4 = inclusiveOfferTag.post_mov_text;
            inclusiveOfferTag.getClass();
            return new InclusiveOfferTag(str, str2, str3, str4, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof InclusiveOfferTag)) {
                return false;
            }
            InclusiveOfferTag inclusiveOfferTag = (InclusiveOfferTag) obj;
            return Intrinsics.e(unknownFields(), inclusiveOfferTag.unknownFields()) && Intrinsics.e(this.text, inclusiveOfferTag.text) && Intrinsics.e(this.avail_msg, inclusiveOfferTag.avail_msg) && Intrinsics.e(this.prev_mov_text, inclusiveOfferTag.prev_mov_text) && Intrinsics.e(this.post_mov_text, inclusiveOfferTag.post_mov_text);
        }

        @NotNull
        public final String getAvail_msg() {
            return this.avail_msg;
        }

        @NotNull
        public final String getPost_mov_text() {
            return this.post_mov_text;
        }

        @NotNull
        public final String getPrev_mov_text() {
            return this.prev_mov_text;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.post_mov_text.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.avail_msg), 37, this.prev_mov_text);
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
            com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
            com.google.android.gms.internal.ads.a.v("avail_msg=", Internal.sanitize(this.avail_msg), arrayList);
            com.google.android.gms.internal.ads.a.v("prev_mov_text=", Internal.sanitize(this.prev_mov_text), arrayList);
            com.google.android.gms.internal.ads.a.v("post_mov_text=", Internal.sanitize(this.post_mov_text), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "InclusiveOfferTag{", "}", null, 56);
        }

        public InclusiveOfferTag() {
            this(null, null, null, null, null, 31, null);
        }

        public InclusiveOfferTag(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text = str;
            this.avail_msg = str2;
            this.prev_mov_text = str3;
            this.post_mov_text = str4;
        }
    }
}
