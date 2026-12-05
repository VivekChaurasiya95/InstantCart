package com.swiggy.rng.growth.offersfoodbusiness.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import defpackage.w;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BY\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u001c\u0010\u0016R\u001a\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016¨\u0006\u001e"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LoyaltyDiscoverPresentationInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoCtx;", "logo_ctx", "", "freedel_message", "exclusive_offer_message", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType;", "badge_type", "offer_sub_text", "non_swiggy_one_freedel_message", "secondary_exclusive_offer_message", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoCtx;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoCtx;", "getLogo_ctx", "()Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoCtx;", "Ljava/lang/String;", "getFreedel_message", "()Ljava/lang/String;", "getExclusive_offer_message", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType;", "getBadge_type", "()Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType;", "getOffer_sub_text", "getNon_swiggy_one_freedel_message", "getSecondary_exclusive_offer_message", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LoyaltyDiscoverPresentationInfo extends Message {

    @NotNull
    public static final ProtoAdapter<LoyaltyDiscoverPresentationInfo> ADAPTER = new j(FieldEncoding.LENGTH_DELIMITED, q.a(LoyaltyDiscoverPresentationInfo.class), "type.googleapis.com/swiggy.rng.growth.offersfoodbusiness.v1.LoyaltyDiscoverPresentationInfo", Syntax.PROTO_3, null, "swiggy/rng/growth/offersfoodbusiness/v1/offers_food_business.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.BadgeType#ADAPTER", jsonName = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.BADGE_TYPE, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final BadgeType badge_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "exclusiveOfferMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String exclusive_offer_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "freedelMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String freedel_message;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx#ADAPTER", jsonName = "logoCtx", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final LogoCtx logo_ctx;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "nonSwiggyOneFreedelMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String non_swiggy_one_freedel_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerSubText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String offer_sub_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "secondaryExclusiveOfferMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String secondary_exclusive_offer_message;

    public /* synthetic */ LoyaltyDiscoverPresentationInfo(LogoCtx logoCtx, String str, String str2, BadgeType badgeType, String str3, String str4, String str5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : logoCtx, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? BadgeType.BADGE_TYPE_INVALID.INSTANCE : badgeType, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? "" : str5, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static LoyaltyDiscoverPresentationInfo a(LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo, LogoCtx logoCtx, ByteString byteString) {
        String str = loyaltyDiscoverPresentationInfo.freedel_message;
        String str2 = loyaltyDiscoverPresentationInfo.exclusive_offer_message;
        BadgeType badgeType = loyaltyDiscoverPresentationInfo.badge_type;
        String str3 = loyaltyDiscoverPresentationInfo.offer_sub_text;
        String str4 = loyaltyDiscoverPresentationInfo.non_swiggy_one_freedel_message;
        String str5 = loyaltyDiscoverPresentationInfo.secondary_exclusive_offer_message;
        loyaltyDiscoverPresentationInfo.getClass();
        return new LoyaltyDiscoverPresentationInfo(logoCtx, str, str2, badgeType, str3, str4, str5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LoyaltyDiscoverPresentationInfo)) {
            return false;
        }
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo = (LoyaltyDiscoverPresentationInfo) obj;
        return Intrinsics.e(unknownFields(), loyaltyDiscoverPresentationInfo.unknownFields()) && Intrinsics.e(this.logo_ctx, loyaltyDiscoverPresentationInfo.logo_ctx) && Intrinsics.e(this.freedel_message, loyaltyDiscoverPresentationInfo.freedel_message) && Intrinsics.e(this.exclusive_offer_message, loyaltyDiscoverPresentationInfo.exclusive_offer_message) && Intrinsics.e(this.badge_type, loyaltyDiscoverPresentationInfo.badge_type) && Intrinsics.e(this.offer_sub_text, loyaltyDiscoverPresentationInfo.offer_sub_text) && Intrinsics.e(this.non_swiggy_one_freedel_message, loyaltyDiscoverPresentationInfo.non_swiggy_one_freedel_message) && Intrinsics.e(this.secondary_exclusive_offer_message, loyaltyDiscoverPresentationInfo.secondary_exclusive_offer_message);
    }

    @NotNull
    public final BadgeType getBadge_type() {
        return this.badge_type;
    }

    @NotNull
    public final String getExclusive_offer_message() {
        return this.exclusive_offer_message;
    }

    @NotNull
    public final String getFreedel_message() {
        return this.freedel_message;
    }

    public final LogoCtx getLogo_ctx() {
        return this.logo_ctx;
    }

    @NotNull
    public final String getNon_swiggy_one_freedel_message() {
        return this.non_swiggy_one_freedel_message;
    }

    @NotNull
    public final String getOffer_sub_text() {
        return this.offer_sub_text;
    }

    @NotNull
    public final String getSecondary_exclusive_offer_message() {
        return this.secondary_exclusive_offer_message;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        LogoCtx logoCtx = this.logo_ctx;
        int iHashCode2 = this.secondary_exclusive_offer_message.hashCode() + w.b(w.b((this.badge_type.hashCode() + w.b(w.b((iHashCode + (logoCtx != null ? logoCtx.hashCode() : 0)) * 37, 37, this.freedel_message), 37, this.exclusive_offer_message)) * 37, 37, this.offer_sub_text), 37, this.non_swiggy_one_freedel_message);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        LogoCtx logoCtx = this.logo_ctx;
        if (logoCtx != null) {
            arrayList.add("logo_ctx=" + logoCtx);
        }
        com.google.android.gms.internal.ads.a.v("freedel_message=", Internal.sanitize(this.freedel_message), arrayList);
        com.google.android.gms.internal.ads.a.v("exclusive_offer_message=", Internal.sanitize(this.exclusive_offer_message), arrayList);
        arrayList.add("badge_type=" + this.badge_type);
        com.google.android.gms.internal.ads.a.v("offer_sub_text=", Internal.sanitize(this.offer_sub_text), arrayList);
        com.google.android.gms.internal.ads.a.v("non_swiggy_one_freedel_message=", Internal.sanitize(this.non_swiggy_one_freedel_message), arrayList);
        com.google.android.gms.internal.ads.a.v("secondary_exclusive_offer_message=", Internal.sanitize(this.secondary_exclusive_offer_message), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "LoyaltyDiscoverPresentationInfo{", "}", null, 56);
    }

    public LoyaltyDiscoverPresentationInfo() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public LoyaltyDiscoverPresentationInfo(LogoCtx logoCtx, @NotNull String str, @NotNull String str2, @NotNull BadgeType badgeType, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.logo_ctx = logoCtx;
        this.freedel_message = str;
        this.exclusive_offer_message = str2;
        this.badge_type = badgeType;
        this.offer_sub_text = str3;
        this.non_swiggy_one_freedel_message = str4;
        this.secondary_exclusive_offer_message = str5;
    }
}
