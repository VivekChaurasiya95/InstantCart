package com.swiggy.dinersone.deals.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B£\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\t\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b\b\u0010!R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u0010\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010 \u001a\u0004\b\u0010\u0010!R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010%\u001a\u0004\b&\u0010'R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b)\u0010*R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b+\u0010*R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010(\u001a\u0004\b,\u0010*R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010(\u001a\u0004\b-\u0010*R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010(\u001a\u0004\b.\u0010*¨\u0006/"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/DineoutOfferPresentationInfoV2;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/dinersone/deals/v1/OfferPresentationInfo;", "info", "Lcom/swiggy/dinersone/deals/v1/LoyaltyDiscoverPresentationInfo;", "loyalty_info", "", "is_one_exclusive", "", "other_offers_info", "infos", "", "offer_count", "Lcom/swiggy/dinersone/deals/v1/HighLights;", "offer_highlights", "is_non_participating_restaurant", "vendor_offer_infos", "", "upgraded_offers", "Lcom/swiggy/dinersone/deals/v1/NoCostEmiInfo;", "no_cost_emi_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/dinersone/deals/v1/OfferPresentationInfo;Lcom/swiggy/dinersone/deals/v1/LoyaltyDiscoverPresentationInfo;ZLjava/util/List;Ljava/util/List;ILjava/util/List;ZLjava/util/List;Ljava/util/List;Lcom/swiggy/dinersone/deals/v1/NoCostEmiInfo;Lokio/ByteString;)V", "Lcom/swiggy/dinersone/deals/v1/OfferPresentationInfo;", "getInfo", "()Lcom/swiggy/dinersone/deals/v1/OfferPresentationInfo;", "Lcom/swiggy/dinersone/deals/v1/LoyaltyDiscoverPresentationInfo;", "getLoyalty_info", "()Lcom/swiggy/dinersone/deals/v1/LoyaltyDiscoverPresentationInfo;", "Z", "()Z", "I", "getOffer_count", "()I", "Lcom/swiggy/dinersone/deals/v1/NoCostEmiInfo;", "getNo_cost_emi_info", "()Lcom/swiggy/dinersone/deals/v1/NoCostEmiInfo;", "Ljava/util/List;", "getOther_offers_info", "()Ljava/util/List;", "getInfos", "getOffer_highlights", "getVendor_offer_infos", "getUpgraded_offers", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutOfferPresentationInfoV2 extends Message {

    @NotNull
    public static final ProtoAdapter<DineoutOfferPresentationInfoV2> ADAPTER = new h(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DineoutOfferPresentationInfoV2.class), "type.googleapis.com/swiggy.dinersone.deals.v1.DineoutOfferPresentationInfoV2", Syntax.PROTO_3, null, "swiggy/dinersone/deals/v1/offer_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.OfferPresentationInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final OfferPresentationInfo info;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.OfferPresentationInfo#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<OfferPresentationInfo> infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isNonParticipatingRestaurant", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final boolean is_non_participating_restaurant;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isOneExclusive", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean is_one_exclusive;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.LoyaltyDiscoverPresentationInfo#ADAPTER", jsonName = "loyaltyInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final LoyaltyDiscoverPresentationInfo loyalty_info;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.NoCostEmiInfo#ADAPTER", jsonName = "noCostEmiInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final NoCostEmiInfo no_cost_emi_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "offerCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int offer_count;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.HighLights#ADAPTER", jsonName = "offerHighlights", label = WireField.Label.REPEATED, schemaIndex = 6, tag = 7)
    @NotNull
    private final List<HighLights> offer_highlights;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.OfferPresentationInfo#ADAPTER", jsonName = "otherOffersInfo", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<OfferPresentationInfo> other_offers_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "upgradedOffers", label = WireField.Label.REPEATED, schemaIndex = 9, tag = 10)
    @NotNull
    private final List<String> upgraded_offers;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.OfferPresentationInfo#ADAPTER", jsonName = "vendorOfferInfos", label = WireField.Label.REPEATED, schemaIndex = 8, tag = 9)
    @NotNull
    private final List<OfferPresentationInfo> vendor_offer_infos;

    public DineoutOfferPresentationInfoV2(OfferPresentationInfo offerPresentationInfo, LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo, boolean z, List list, List list2, int i2, List list3, boolean z2, List list4, List list5, NoCostEmiInfo noCostEmiInfo, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : offerPresentationInfo, (i3 & 2) != 0 ? null : loyaltyDiscoverPresentationInfo, (i3 & 4) != 0 ? false : z, (i3 & 8) != 0 ? EmptyList.f87280a : list, (i3 & 16) != 0 ? EmptyList.f87280a : list2, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) != 0 ? EmptyList.f87280a : list3, (i3 & 128) == 0 ? z2 : false, (i3 & 256) != 0 ? EmptyList.f87280a : list4, (i3 & 512) != 0 ? EmptyList.f87280a : list5, (i3 & 1024) == 0 ? noCostEmiInfo : null, (i3 & Barcode.FORMAT_PDF417) != 0 ? ByteString.f88811d : byteString);
    }

    public static DineoutOfferPresentationInfoV2 a(DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV2, OfferPresentationInfo offerPresentationInfo, LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo, List list, List list2, List list3, List list4, NoCostEmiInfo noCostEmiInfo, ByteString byteString) {
        boolean z = dineoutOfferPresentationInfoV2.is_one_exclusive;
        int i2 = dineoutOfferPresentationInfoV2.offer_count;
        boolean z2 = dineoutOfferPresentationInfoV2.is_non_participating_restaurant;
        List<String> list5 = dineoutOfferPresentationInfoV2.upgraded_offers;
        dineoutOfferPresentationInfoV2.getClass();
        return new DineoutOfferPresentationInfoV2(offerPresentationInfo, loyaltyDiscoverPresentationInfo, z, list, list2, i2, list3, z2, list4, list5, noCostEmiInfo, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DineoutOfferPresentationInfoV2)) {
            return false;
        }
        DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV2 = (DineoutOfferPresentationInfoV2) obj;
        return Intrinsics.e(unknownFields(), dineoutOfferPresentationInfoV2.unknownFields()) && Intrinsics.e(this.info, dineoutOfferPresentationInfoV2.info) && Intrinsics.e(this.loyalty_info, dineoutOfferPresentationInfoV2.loyalty_info) && this.is_one_exclusive == dineoutOfferPresentationInfoV2.is_one_exclusive && Intrinsics.e(this.other_offers_info, dineoutOfferPresentationInfoV2.other_offers_info) && Intrinsics.e(this.infos, dineoutOfferPresentationInfoV2.infos) && this.offer_count == dineoutOfferPresentationInfoV2.offer_count && Intrinsics.e(this.offer_highlights, dineoutOfferPresentationInfoV2.offer_highlights) && this.is_non_participating_restaurant == dineoutOfferPresentationInfoV2.is_non_participating_restaurant && Intrinsics.e(this.vendor_offer_infos, dineoutOfferPresentationInfoV2.vendor_offer_infos) && Intrinsics.e(this.upgraded_offers, dineoutOfferPresentationInfoV2.upgraded_offers) && Intrinsics.e(this.no_cost_emi_info, dineoutOfferPresentationInfoV2.no_cost_emi_info);
    }

    public final OfferPresentationInfo getInfo() {
        return this.info;
    }

    @NotNull
    public final List<OfferPresentationInfo> getInfos() {
        return this.infos;
    }

    public final LoyaltyDiscoverPresentationInfo getLoyalty_info() {
        return this.loyalty_info;
    }

    public final NoCostEmiInfo getNo_cost_emi_info() {
        return this.no_cost_emi_info;
    }

    public final int getOffer_count() {
        return this.offer_count;
    }

    @NotNull
    public final List<HighLights> getOffer_highlights() {
        return this.offer_highlights;
    }

    @NotNull
    public final List<OfferPresentationInfo> getOther_offers_info() {
        return this.other_offers_info;
    }

    @NotNull
    public final List<String> getUpgraded_offers() {
        return this.upgraded_offers;
    }

    @NotNull
    public final List<OfferPresentationInfo> getVendor_offer_infos() {
        return this.vendor_offer_infos;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        OfferPresentationInfo offerPresentationInfo = this.info;
        int iHashCode2 = (iHashCode + (offerPresentationInfo != null ? offerPresentationInfo.hashCode() : 0)) * 37;
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo = this.loyalty_info;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(defpackage.w.c(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.b(this.offer_count, androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(defpackage.w.c((iHashCode2 + (loyaltyDiscoverPresentationInfo != null ? loyaltyDiscoverPresentationInfo.hashCode() : 0)) * 37, 37, this.is_one_exclusive), 37, this.other_offers_info), 37, this.infos), 37), 37, this.offer_highlights), 37, this.is_non_participating_restaurant), 37, this.vendor_offer_infos), 37, this.upgraded_offers);
        NoCostEmiInfo noCostEmiInfo = this.no_cost_emi_info;
        int iHashCode3 = iD + (noCostEmiInfo != null ? noCostEmiInfo.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    /* JADX INFO: renamed from: is_non_participating_restaurant, reason: from getter */
    public final boolean getIs_non_participating_restaurant() {
        return this.is_non_participating_restaurant;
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
        OfferPresentationInfo offerPresentationInfo = this.info;
        if (offerPresentationInfo != null) {
            arrayList.add("info=" + offerPresentationInfo);
        }
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo = this.loyalty_info;
        if (loyaltyDiscoverPresentationInfo != null) {
            arrayList.add("loyalty_info=" + loyaltyDiscoverPresentationInfo);
        }
        com.appsflyer.internal.k.y("is_one_exclusive=", arrayList, this.is_one_exclusive);
        if (!this.other_offers_info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("other_offers_info=", arrayList, this.other_offers_info);
        }
        if (!this.infos.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("infos=", arrayList, this.infos);
        }
        com.appsflyer.internal.k.q(this.offer_count, "offer_count=", arrayList);
        if (!this.offer_highlights.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("offer_highlights=", arrayList, this.offer_highlights);
        }
        com.appsflyer.internal.k.y("is_non_participating_restaurant=", arrayList, this.is_non_participating_restaurant);
        if (!this.vendor_offer_infos.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("vendor_offer_infos=", arrayList, this.vendor_offer_infos);
        }
        if (!this.upgraded_offers.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("upgraded_offers=", Internal.sanitize(this.upgraded_offers), arrayList);
        }
        NoCostEmiInfo noCostEmiInfo = this.no_cost_emi_info;
        if (noCostEmiInfo != null) {
            arrayList.add("no_cost_emi_info=" + noCostEmiInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "DineoutOfferPresentationInfoV2{", "}", null, 56);
    }

    public DineoutOfferPresentationInfoV2() {
        this(null, null, false, null, null, 0, null, false, null, null, null, null, 4095, null);
    }

    public DineoutOfferPresentationInfoV2(OfferPresentationInfo offerPresentationInfo, LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo, boolean z, @NotNull List<OfferPresentationInfo> list, @NotNull List<OfferPresentationInfo> list2, int i2, @NotNull List<HighLights> list3, boolean z2, @NotNull List<OfferPresentationInfo> list4, @NotNull List<String> list5, NoCostEmiInfo noCostEmiInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.info = offerPresentationInfo;
        this.loyalty_info = loyaltyDiscoverPresentationInfo;
        this.is_one_exclusive = z;
        this.offer_count = i2;
        this.is_non_participating_restaurant = z2;
        this.no_cost_emi_info = noCostEmiInfo;
        this.other_offers_info = Internal.immutableCopyOf("other_offers_info", list);
        this.infos = Internal.immutableCopyOf("infos", list2);
        this.offer_highlights = Internal.immutableCopyOf("offer_highlights", list3);
        this.vendor_offer_infos = Internal.immutableCopyOf("vendor_offer_infos", list4);
        this.upgraded_offers = Internal.immutableCopyOf("upgraded_offers", list5);
    }
}
