package com.swiggy.presentation.food.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.rng.growth.offersfoodbusiness.v1.BadgeType;
import com.swiggy.rng.growth.offersfoodbusiness.v1.MovComputationType;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B»\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\"\u0010!R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b#\u0010!R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b*\u0010&R\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b+\u0010&R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b,\u0010!R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b-\u0010!R\u001a\u0010\u000f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b.\u0010&R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010/\u001a\u0004\b0\u00101R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00102\u001a\u0004\b3\u00104R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00102\u001a\u0004\b5\u00104R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00106\u001a\u0004\b7\u00108R\u001a\u0010\u0018\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u00109\u001a\u0004\b:\u0010;R\u001a\u0010\u001a\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010<\u001a\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lcom/swiggy/presentation/food/v2/NudgeBanner;", "Lcom/squareup/wire/Message;", "", "", "min_value", "max_value", HexAttribute.HEX_ATTR_THREAD_PRI, "", "coupon_code", "Lcom/swiggy/presentation/food/v2/DiscountInfo;", "discount_info", "locked_message", "unlocked_message", "min_item_count", "max_item_count", "type", "Lcom/swiggy/presentation/food/v2/NudgeTagInfo;", "nudge_tag_info", "Lcom/swiggy/presentation/food/v2/NudgeBannerStyling;", "styling", "unlocked_styling", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoCtx;", "logo_ctx", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType;", "badge_type", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/MovComputationType;", "mov_computation_type", "Lokio/ByteString;", "unknownFields", "<init>", "(IIILjava/lang/String;Lcom/swiggy/presentation/food/v2/DiscountInfo;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Lcom/swiggy/presentation/food/v2/NudgeTagInfo;Lcom/swiggy/presentation/food/v2/NudgeBannerStyling;Lcom/swiggy/presentation/food/v2/NudgeBannerStyling;Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoCtx;Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType;Lcom/swiggy/rng/growth/offersfoodbusiness/v1/MovComputationType;Lokio/ByteString;)V", "I", "getMin_value", "()I", "getMax_value", "getPriority", "Ljava/lang/String;", "getCoupon_code", "()Ljava/lang/String;", "Lcom/swiggy/presentation/food/v2/DiscountInfo;", "getDiscount_info", "()Lcom/swiggy/presentation/food/v2/DiscountInfo;", "getLocked_message", "getUnlocked_message", "getMin_item_count", "getMax_item_count", "getType", "Lcom/swiggy/presentation/food/v2/NudgeTagInfo;", "getNudge_tag_info", "()Lcom/swiggy/presentation/food/v2/NudgeTagInfo;", "Lcom/swiggy/presentation/food/v2/NudgeBannerStyling;", "getStyling", "()Lcom/swiggy/presentation/food/v2/NudgeBannerStyling;", "getUnlocked_styling", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoCtx;", "getLogo_ctx", "()Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoCtx;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType;", "getBadge_type", "()Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/MovComputationType;", "getMov_computation_type", "()Lcom/swiggy/rng/growth/offersfoodbusiness/v1/MovComputationType;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NudgeBanner extends Message {

    @NotNull
    public static final ProtoAdapter<NudgeBanner> ADAPTER = new o7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(NudgeBanner.class), "type.googleapis.com/swiggy.presentation.food.v2.NudgeBanner", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.BadgeType#ADAPTER", jsonName = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.BADGE_TYPE, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final BadgeType badge_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "couponCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String coupon_code;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DiscountInfo#ADAPTER", jsonName = "discountInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final DiscountInfo discount_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lockedMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String locked_message;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx#ADAPTER", jsonName = "logoCtx", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx logo_ctx;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxItemCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final int max_item_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int max_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "minItemCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final int min_item_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "minValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int min_value;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.MovComputationType#ADAPTER", jsonName = "movComputationType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    @NotNull
    private final MovComputationType mov_computation_type;

    @WireField(adapter = "com.swiggy.presentation.food.v2.NudgeTagInfo#ADAPTER", jsonName = "nudgeTagInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final NudgeTagInfo nudge_tag_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int priority;

    @WireField(adapter = "com.swiggy.presentation.food.v2.NudgeBannerStyling#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final NudgeBannerStyling styling;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unlockedMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String unlocked_message;

    @WireField(adapter = "com.swiggy.presentation.food.v2.NudgeBannerStyling#ADAPTER", jsonName = "unlockedStyling", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final NudgeBannerStyling unlocked_styling;

    public /* synthetic */ NudgeBanner(int i2, int i3, int i4, String str, DiscountInfo discountInfo, String str2, String str3, int i5, int i6, String str4, NudgeTagInfo nudgeTagInfo, NudgeBannerStyling nudgeBannerStyling, NudgeBannerStyling nudgeBannerStyling2, com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx logoCtx, BadgeType badgeType, MovComputationType movComputationType, ByteString byteString, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0 : i2, (i7 & 2) != 0 ? 0 : i3, (i7 & 4) != 0 ? 0 : i4, (i7 & 8) != 0 ? "" : str, (i7 & 16) != 0 ? null : discountInfo, (i7 & 32) != 0 ? "" : str2, (i7 & 64) != 0 ? "" : str3, (i7 & 128) != 0 ? 0 : i5, (i7 & 256) == 0 ? i6 : 0, (i7 & 512) == 0 ? str4 : "", (i7 & 1024) != 0 ? null : nudgeTagInfo, (i7 & Barcode.FORMAT_PDF417) != 0 ? null : nudgeBannerStyling, (i7 & 4096) != 0 ? null : nudgeBannerStyling2, (i7 & 8192) == 0 ? logoCtx : null, (i7 & 16384) != 0 ? BadgeType.BADGE_TYPE_INVALID.INSTANCE : badgeType, (i7 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? MovComputationType.MOV_COMPUTATION_TYPE_INVALID.INSTANCE : movComputationType, (i7 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ByteString.f88811d : byteString);
    }

    public static NudgeBanner a(NudgeBanner nudgeBanner, DiscountInfo discountInfo, NudgeTagInfo nudgeTagInfo, NudgeBannerStyling nudgeBannerStyling, NudgeBannerStyling nudgeBannerStyling2, com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx logoCtx, ByteString byteString) {
        int i2 = nudgeBanner.min_value;
        int i3 = nudgeBanner.max_value;
        int i4 = nudgeBanner.priority;
        String str = nudgeBanner.coupon_code;
        String str2 = nudgeBanner.locked_message;
        String str3 = nudgeBanner.unlocked_message;
        int i5 = nudgeBanner.min_item_count;
        int i6 = nudgeBanner.max_item_count;
        String str4 = nudgeBanner.type;
        BadgeType badgeType = nudgeBanner.badge_type;
        MovComputationType movComputationType = nudgeBanner.mov_computation_type;
        nudgeBanner.getClass();
        return new NudgeBanner(i2, i3, i4, str, discountInfo, str2, str3, i5, i6, str4, nudgeTagInfo, nudgeBannerStyling, nudgeBannerStyling2, logoCtx, badgeType, movComputationType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NudgeBanner)) {
            return false;
        }
        NudgeBanner nudgeBanner = (NudgeBanner) obj;
        return Intrinsics.e(unknownFields(), nudgeBanner.unknownFields()) && this.min_value == nudgeBanner.min_value && this.max_value == nudgeBanner.max_value && this.priority == nudgeBanner.priority && Intrinsics.e(this.coupon_code, nudgeBanner.coupon_code) && Intrinsics.e(this.discount_info, nudgeBanner.discount_info) && Intrinsics.e(this.locked_message, nudgeBanner.locked_message) && Intrinsics.e(this.unlocked_message, nudgeBanner.unlocked_message) && this.min_item_count == nudgeBanner.min_item_count && this.max_item_count == nudgeBanner.max_item_count && Intrinsics.e(this.type, nudgeBanner.type) && Intrinsics.e(this.nudge_tag_info, nudgeBanner.nudge_tag_info) && Intrinsics.e(this.styling, nudgeBanner.styling) && Intrinsics.e(this.unlocked_styling, nudgeBanner.unlocked_styling) && Intrinsics.e(this.logo_ctx, nudgeBanner.logo_ctx) && Intrinsics.e(this.badge_type, nudgeBanner.badge_type) && Intrinsics.e(this.mov_computation_type, nudgeBanner.mov_computation_type);
    }

    @NotNull
    public final BadgeType getBadge_type() {
        return this.badge_type;
    }

    @NotNull
    public final String getCoupon_code() {
        return this.coupon_code;
    }

    public final DiscountInfo getDiscount_info() {
        return this.discount_info;
    }

    @NotNull
    public final String getLocked_message() {
        return this.locked_message;
    }

    public final com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx getLogo_ctx() {
        return this.logo_ctx;
    }

    public final int getMax_item_count() {
        return this.max_item_count;
    }

    public final int getMax_value() {
        return this.max_value;
    }

    public final int getMin_item_count() {
        return this.min_item_count;
    }

    public final int getMin_value() {
        return this.min_value;
    }

    @NotNull
    public final MovComputationType getMov_computation_type() {
        return this.mov_computation_type;
    }

    public final NudgeTagInfo getNudge_tag_info() {
        return this.nudge_tag_info;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final NudgeBannerStyling getStyling() {
        return this.styling;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getUnlocked_message() {
        return this.unlocked_message;
    }

    public final NudgeBannerStyling getUnlocked_styling() {
        return this.unlocked_styling;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.b(this.priority, androidx.camera.camera2.internal.l.b(this.max_value, androidx.camera.camera2.internal.l.b(this.min_value, unknownFields().hashCode() * 37, 37), 37), 37), 37, this.coupon_code);
        DiscountInfo discountInfo = this.discount_info;
        int iB2 = defpackage.w.b(androidx.camera.camera2.internal.l.b(this.max_item_count, androidx.camera.camera2.internal.l.b(this.min_item_count, defpackage.w.b(defpackage.w.b((iB + (discountInfo != null ? discountInfo.hashCode() : 0)) * 37, 37, this.locked_message), 37, this.unlocked_message), 37), 37), 37, this.type);
        NudgeTagInfo nudgeTagInfo = this.nudge_tag_info;
        int iHashCode = (iB2 + (nudgeTagInfo != null ? nudgeTagInfo.hashCode() : 0)) * 37;
        NudgeBannerStyling nudgeBannerStyling = this.styling;
        int iHashCode2 = (iHashCode + (nudgeBannerStyling != null ? nudgeBannerStyling.hashCode() : 0)) * 37;
        NudgeBannerStyling nudgeBannerStyling2 = this.unlocked_styling;
        int iHashCode3 = (iHashCode2 + (nudgeBannerStyling2 != null ? nudgeBannerStyling2.hashCode() : 0)) * 37;
        com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx logoCtx = this.logo_ctx;
        int iHashCode4 = this.mov_computation_type.hashCode() + ((this.badge_type.hashCode() + ((iHashCode3 + (logoCtx != null ? logoCtx.hashCode() : 0)) * 37)) * 37);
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
        com.appsflyer.internal.k.q(this.min_value, "min_value=", arrayList);
        com.appsflyer.internal.k.q(this.max_value, "max_value=", arrayList);
        com.appsflyer.internal.k.q(this.priority, "priority=", arrayList);
        com.google.android.gms.internal.ads.a.v("coupon_code=", Internal.sanitize(this.coupon_code), arrayList);
        DiscountInfo discountInfo = this.discount_info;
        if (discountInfo != null) {
            arrayList.add("discount_info=" + discountInfo);
        }
        com.google.android.gms.internal.ads.a.v("locked_message=", Internal.sanitize(this.locked_message), arrayList);
        com.google.android.gms.internal.ads.a.v("unlocked_message=", Internal.sanitize(this.unlocked_message), arrayList);
        com.appsflyer.internal.k.q(this.min_item_count, "min_item_count=", arrayList);
        com.appsflyer.internal.k.q(this.max_item_count, "max_item_count=", arrayList);
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        NudgeTagInfo nudgeTagInfo = this.nudge_tag_info;
        if (nudgeTagInfo != null) {
            arrayList.add("nudge_tag_info=" + nudgeTagInfo);
        }
        NudgeBannerStyling nudgeBannerStyling = this.styling;
        if (nudgeBannerStyling != null) {
            arrayList.add("styling=" + nudgeBannerStyling);
        }
        NudgeBannerStyling nudgeBannerStyling2 = this.unlocked_styling;
        if (nudgeBannerStyling2 != null) {
            arrayList.add("unlocked_styling=" + nudgeBannerStyling2);
        }
        com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx logoCtx = this.logo_ctx;
        if (logoCtx != null) {
            arrayList.add("logo_ctx=" + logoCtx);
        }
        arrayList.add("badge_type=" + this.badge_type);
        arrayList.add("mov_computation_type=" + this.mov_computation_type);
        return CollectionsKt.b0(arrayList, ", ", "NudgeBanner{", "}", null, 56);
    }

    public NudgeBanner() {
        this(0, 0, 0, null, null, null, null, 0, 0, null, null, null, null, null, null, null, null, 131071, null);
    }

    public NudgeBanner(int i2, int i3, int i4, @NotNull String str, DiscountInfo discountInfo, @NotNull String str2, @NotNull String str3, int i5, int i6, @NotNull String str4, NudgeTagInfo nudgeTagInfo, NudgeBannerStyling nudgeBannerStyling, NudgeBannerStyling nudgeBannerStyling2, com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx logoCtx, @NotNull BadgeType badgeType, @NotNull MovComputationType movComputationType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.min_value = i2;
        this.max_value = i3;
        this.priority = i4;
        this.coupon_code = str;
        this.discount_info = discountInfo;
        this.locked_message = str2;
        this.unlocked_message = str3;
        this.min_item_count = i5;
        this.max_item_count = i6;
        this.type = str4;
        this.nudge_tag_info = nudgeTagInfo;
        this.styling = nudgeBannerStyling;
        this.unlocked_styling = nudgeBannerStyling2;
        this.logo_ctx = logoCtx;
        this.badge_type = badgeType;
        this.mov_computation_type = movComputationType;
    }
}
