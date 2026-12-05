package com.swiggy.dinersone.deals.v1;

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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\b\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b\"\u0010\u0018¨\u0006#"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/LoyaltyDiscoverPresentationInfo;", "Lcom/squareup/wire/Message;", "", "", "exclusive_offer_message", "Lcom/swiggy/dinersone/deals/v1/LogoCtx;", "logo_context", "", "is_one_exclusive", "one_exclusive", "Lcom/swiggy/dinersone/deals/v1/Cta;", "cta", "Lcom/swiggy/dinersone/deals/v1/OfferPresentationInfo;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.RX_OFFER_DETAIL, "one_benefit", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/dinersone/deals/v1/LogoCtx;ZLcom/swiggy/dinersone/deals/v1/LogoCtx;Lcom/swiggy/dinersone/deals/v1/Cta;Lcom/swiggy/dinersone/deals/v1/OfferPresentationInfo;Lcom/swiggy/dinersone/deals/v1/LogoCtx;Lokio/ByteString;)V", "Ljava/lang/String;", "getExclusive_offer_message", "()Ljava/lang/String;", "Lcom/swiggy/dinersone/deals/v1/LogoCtx;", "getLogo_context", "()Lcom/swiggy/dinersone/deals/v1/LogoCtx;", "Z", "()Z", "getOne_exclusive", "Lcom/swiggy/dinersone/deals/v1/Cta;", "getCta", "()Lcom/swiggy/dinersone/deals/v1/Cta;", "Lcom/swiggy/dinersone/deals/v1/OfferPresentationInfo;", "getOffer_detail", "()Lcom/swiggy/dinersone/deals/v1/OfferPresentationInfo;", "getOne_benefit", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LoyaltyDiscoverPresentationInfo extends Message {

    @NotNull
    public static final ProtoAdapter<LoyaltyDiscoverPresentationInfo> ADAPTER = new o(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LoyaltyDiscoverPresentationInfo.class), "type.googleapis.com/swiggy.dinersone.deals.v1.LoyaltyDiscoverPresentationInfo", Syntax.PROTO_3, null, "swiggy/dinersone/deals/v1/offer_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "exclusiveOfferMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String exclusive_offer_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isOneExclusive", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean is_one_exclusive;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.LogoCtx#ADAPTER", jsonName = "logoContext", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final LogoCtx logo_context;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.OfferPresentationInfo#ADAPTER", jsonName = "offerDetail", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final OfferPresentationInfo offer_detail;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.LogoCtx#ADAPTER", jsonName = "oneBenefit", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final LogoCtx one_benefit;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.LogoCtx#ADAPTER", jsonName = "oneExclusive", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final LogoCtx one_exclusive;

    public /* synthetic */ LoyaltyDiscoverPresentationInfo(String str, LogoCtx logoCtx, boolean z, LogoCtx logoCtx2, Cta cta, OfferPresentationInfo offerPresentationInfo, LogoCtx logoCtx3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : logoCtx, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? null : logoCtx2, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? null : offerPresentationInfo, (i2 & 64) != 0 ? null : logoCtx3, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static LoyaltyDiscoverPresentationInfo a(LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo, LogoCtx logoCtx, LogoCtx logoCtx2, Cta cta, OfferPresentationInfo offerPresentationInfo, LogoCtx logoCtx3, ByteString byteString) {
        String str = loyaltyDiscoverPresentationInfo.exclusive_offer_message;
        boolean z = loyaltyDiscoverPresentationInfo.is_one_exclusive;
        loyaltyDiscoverPresentationInfo.getClass();
        return new LoyaltyDiscoverPresentationInfo(str, logoCtx, z, logoCtx2, cta, offerPresentationInfo, logoCtx3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LoyaltyDiscoverPresentationInfo)) {
            return false;
        }
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo = (LoyaltyDiscoverPresentationInfo) obj;
        return Intrinsics.e(unknownFields(), loyaltyDiscoverPresentationInfo.unknownFields()) && Intrinsics.e(this.exclusive_offer_message, loyaltyDiscoverPresentationInfo.exclusive_offer_message) && Intrinsics.e(this.logo_context, loyaltyDiscoverPresentationInfo.logo_context) && this.is_one_exclusive == loyaltyDiscoverPresentationInfo.is_one_exclusive && Intrinsics.e(this.one_exclusive, loyaltyDiscoverPresentationInfo.one_exclusive) && Intrinsics.e(this.cta, loyaltyDiscoverPresentationInfo.cta) && Intrinsics.e(this.offer_detail, loyaltyDiscoverPresentationInfo.offer_detail) && Intrinsics.e(this.one_benefit, loyaltyDiscoverPresentationInfo.one_benefit);
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final String getExclusive_offer_message() {
        return this.exclusive_offer_message;
    }

    public final LogoCtx getLogo_context() {
        return this.logo_context;
    }

    public final OfferPresentationInfo getOffer_detail() {
        return this.offer_detail;
    }

    public final LogoCtx getOne_benefit() {
        return this.one_benefit;
    }

    public final LogoCtx getOne_exclusive() {
        return this.one_exclusive;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.exclusive_offer_message);
        LogoCtx logoCtx = this.logo_context;
        int iC = defpackage.w.c((iB + (logoCtx != null ? logoCtx.hashCode() : 0)) * 37, 37, this.is_one_exclusive);
        LogoCtx logoCtx2 = this.one_exclusive;
        int iHashCode = (iC + (logoCtx2 != null ? logoCtx2.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode2 = (iHashCode + (cta != null ? cta.hashCode() : 0)) * 37;
        OfferPresentationInfo offerPresentationInfo = this.offer_detail;
        int iHashCode3 = (iHashCode2 + (offerPresentationInfo != null ? offerPresentationInfo.hashCode() : 0)) * 37;
        LogoCtx logoCtx3 = this.one_benefit;
        int iHashCode4 = iHashCode3 + (logoCtx3 != null ? logoCtx3.hashCode() : 0);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    /* JADX INFO: renamed from: is_one_exclusive, reason: from getter */
    public final boolean getIs_one_exclusive() {
        return this.is_one_exclusive;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("exclusive_offer_message=", Internal.sanitize(this.exclusive_offer_message), arrayList);
        LogoCtx logoCtx = this.logo_context;
        if (logoCtx != null) {
            arrayList.add("logo_context=" + logoCtx);
        }
        com.appsflyer.internal.k.y("is_one_exclusive=", arrayList, this.is_one_exclusive);
        LogoCtx logoCtx2 = this.one_exclusive;
        if (logoCtx2 != null) {
            arrayList.add("one_exclusive=" + logoCtx2);
        }
        Cta cta = this.cta;
        if (cta != null) {
            arrayList.add("cta=" + cta);
        }
        OfferPresentationInfo offerPresentationInfo = this.offer_detail;
        if (offerPresentationInfo != null) {
            arrayList.add("offer_detail=" + offerPresentationInfo);
        }
        LogoCtx logoCtx3 = this.one_benefit;
        if (logoCtx3 != null) {
            arrayList.add("one_benefit=" + logoCtx3);
        }
        return CollectionsKt.b0(arrayList, ", ", "LoyaltyDiscoverPresentationInfo{", "}", null, 56);
    }

    public LoyaltyDiscoverPresentationInfo() {
        this(null, null, false, null, null, null, null, null, 255, null);
    }

    public LoyaltyDiscoverPresentationInfo(@NotNull String str, LogoCtx logoCtx, boolean z, LogoCtx logoCtx2, Cta cta, OfferPresentationInfo offerPresentationInfo, LogoCtx logoCtx3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.exclusive_offer_message = str;
        this.logo_context = logoCtx;
        this.is_one_exclusive = z;
        this.one_exclusive = logoCtx2;
        this.cta = cta;
        this.offer_detail = offerPresentationInfo;
        this.one_benefit = logoCtx3;
    }
}
