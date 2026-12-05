package com.swiggy.just.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B¹\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010 R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b\b\u0010$R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b%\u0010 R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001e\u001a\u0004\b)\u0010 R\u001a\u0010\u0012\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\"\u001a\u0004\b*\u0010$R\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001e\u001a\u0004\b+\u0010 R\u001a\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u001e\u001a\u0004\b,\u0010 R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b0\u0010 R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u00101\u001a\u0004\b2\u00103R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00104\u001a\u0004\b5\u00106R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00104\u001a\u0004\b7\u00106¨\u00068"}, d2 = {"Lcom/swiggy/just/v1/Item;", "Lcom/squareup/wire/Message;", "", "", "display_name", "brand", "", "in_stock", "is_avail", "", "Lcom/swiggy/just/v1/Variation;", "variations", "Lcom/swiggy/just/v1/Badge;", "badges", "source", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "product_id", "show_quantity", "ad_tracking_context", "parent_product_id", "Lcom/swiggy/just/v1/ListingVariantInfo;", "listing_variant_info", "vernacular_product_name", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "image_background", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZLjava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/swiggy/just/v1/ListingVariantInfo;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lokio/ByteString;)V", "Ljava/lang/String;", "getDisplay_name", "()Ljava/lang/String;", "getBrand", "Z", "getIn_stock", "()Z", "getSource", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getProduct_id", "getShow_quantity", "getAd_tracking_context", "getParent_product_id", "Lcom/swiggy/just/v1/ListingVariantInfo;", "getListing_variant_info", "()Lcom/swiggy/just/v1/ListingVariantInfo;", "getVernacular_product_name", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getImage_background", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "Ljava/util/List;", "getVariations", "()Ljava/util/List;", "getBadges", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Item extends Message {

    @NotNull
    public static final ProtoAdapter<Item> ADAPTER = new i(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Item.class), "type.googleapis.com/swiggy.just.v1.Item", Syntax.PROTO_3, null, "swiggy/just/v1/item.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "adTrackingContext", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String ad_tracking_context;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.just.v1.Badge#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<Badge> badges;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String brand;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "displayName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String display_name;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "imageBackground", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final LinearGradient image_background;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "inStock", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean in_stock;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isAvail", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean is_avail;

    @WireField(adapter = "com.swiggy.just.v1.ListingVariantInfo#ADAPTER", jsonName = "listingVariantInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final ListingVariantInfo listing_variant_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "parentProductId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String parent_product_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "productId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String product_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showQuantity", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final boolean show_quantity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String source;

    @WireField(adapter = "com.swiggy.just.v1.Variation#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<Variation> variations;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "vernacularProductName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final String vernacular_product_name;

    public Item(String str, String str2, boolean z, boolean z2, List list, List list2, String str3, Analytics analytics, String str4, boolean z3, String str5, String str6, ListingVariantInfo listingVariantInfo, String str7, LinearGradient linearGradient, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? false : z2, (i2 & 16) != 0 ? EmptyList.f87280a : list, (i2 & 32) != 0 ? EmptyList.f87280a : list2, (i2 & 64) != 0 ? "" : str3, (i2 & 128) != 0 ? null : analytics, (i2 & 256) != 0 ? "" : str4, (i2 & 512) == 0 ? z3 : false, (i2 & 1024) != 0 ? "" : str5, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str6, (i2 & 4096) != 0 ? null : listingVariantInfo, (i2 & 8192) == 0 ? str7 : "", (i2 & 16384) != 0 ? null : linearGradient, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? ByteString.f88811d : byteString);
    }

    public static Item a(Item item, List list, List list2, Analytics analytics, ListingVariantInfo listingVariantInfo, LinearGradient linearGradient, ByteString byteString) {
        String str = item.display_name;
        String str2 = item.brand;
        boolean z = item.in_stock;
        boolean z2 = item.is_avail;
        String str3 = item.source;
        String str4 = item.product_id;
        boolean z3 = item.show_quantity;
        String str5 = item.ad_tracking_context;
        String str6 = item.parent_product_id;
        String str7 = item.vernacular_product_name;
        item.getClass();
        return new Item(str, str2, z, z2, list, list2, str3, analytics, str4, z3, str5, str6, listingVariantInfo, str7, linearGradient, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Item)) {
            return false;
        }
        Item item = (Item) obj;
        return Intrinsics.e(unknownFields(), item.unknownFields()) && Intrinsics.e(this.display_name, item.display_name) && Intrinsics.e(this.brand, item.brand) && this.in_stock == item.in_stock && this.is_avail == item.is_avail && Intrinsics.e(this.variations, item.variations) && Intrinsics.e(this.badges, item.badges) && Intrinsics.e(this.source, item.source) && Intrinsics.e(this.analytics, item.analytics) && Intrinsics.e(this.product_id, item.product_id) && this.show_quantity == item.show_quantity && Intrinsics.e(this.ad_tracking_context, item.ad_tracking_context) && Intrinsics.e(this.parent_product_id, item.parent_product_id) && Intrinsics.e(this.listing_variant_info, item.listing_variant_info) && Intrinsics.e(this.vernacular_product_name, item.vernacular_product_name) && Intrinsics.e(this.image_background, item.image_background);
    }

    @NotNull
    public final String getAd_tracking_context() {
        return this.ad_tracking_context;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final List<Badge> getBadges() {
        return this.badges;
    }

    @NotNull
    public final String getBrand() {
        return this.brand;
    }

    @NotNull
    public final String getDisplay_name() {
        return this.display_name;
    }

    public final LinearGradient getImage_background() {
        return this.image_background;
    }

    public final boolean getIn_stock() {
        return this.in_stock;
    }

    public final ListingVariantInfo getListing_variant_info() {
        return this.listing_variant_info;
    }

    @NotNull
    public final String getParent_product_id() {
        return this.parent_product_id;
    }

    @NotNull
    public final String getProduct_id() {
        return this.product_id;
    }

    public final boolean getShow_quantity() {
        return this.show_quantity;
    }

    @NotNull
    public final String getSource() {
        return this.source;
    }

    @NotNull
    public final List<Variation> getVariations() {
        return this.variations;
    }

    @NotNull
    public final String getVernacular_product_name() {
        return this.vernacular_product_name;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(defpackage.w.c(defpackage.w.c(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.display_name), 37, this.brand), 37, this.in_stock), 37, this.is_avail), 37, this.variations), 37, this.badges), 37, this.source);
        Analytics analytics = this.analytics;
        int iB2 = defpackage.w.b(defpackage.w.b(defpackage.w.c(defpackage.w.b((iB + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.product_id), 37, this.show_quantity), 37, this.ad_tracking_context), 37, this.parent_product_id);
        ListingVariantInfo listingVariantInfo = this.listing_variant_info;
        int iB3 = defpackage.w.b((iB2 + (listingVariantInfo != null ? listingVariantInfo.hashCode() : 0)) * 37, 37, this.vernacular_product_name);
        LinearGradient linearGradient = this.image_background;
        int iHashCode = iB3 + (linearGradient != null ? linearGradient.hashCode() : 0);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_avail, reason: from getter */
    public final boolean getIs_avail() {
        return this.is_avail;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("display_name=", Internal.sanitize(this.display_name), arrayList);
        com.google.android.gms.internal.ads.a.v("brand=", Internal.sanitize(this.brand), arrayList);
        com.appsflyer.internal.k.y("in_stock=", arrayList, this.in_stock);
        com.appsflyer.internal.k.y("is_avail=", arrayList, this.is_avail);
        if (!this.variations.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("variations=", arrayList, this.variations);
        }
        if (!this.badges.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("badges=", arrayList, this.badges);
        }
        com.google.android.gms.internal.ads.a.v("source=", Internal.sanitize(this.source), arrayList);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("product_id=", Internal.sanitize(this.product_id), arrayList);
        com.appsflyer.internal.k.y("show_quantity=", arrayList, this.show_quantity);
        com.google.android.gms.internal.ads.a.v("ad_tracking_context=", Internal.sanitize(this.ad_tracking_context), arrayList);
        com.google.android.gms.internal.ads.a.v("parent_product_id=", Internal.sanitize(this.parent_product_id), arrayList);
        ListingVariantInfo listingVariantInfo = this.listing_variant_info;
        if (listingVariantInfo != null) {
            arrayList.add("listing_variant_info=" + listingVariantInfo);
        }
        com.google.android.gms.internal.ads.a.v("vernacular_product_name=", Internal.sanitize(this.vernacular_product_name), arrayList);
        LinearGradient linearGradient = this.image_background;
        if (linearGradient != null) {
            com.appsflyer.internal.k.w("image_background=", linearGradient, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "Item{", "}", null, 56);
    }

    public Item() {
        this(null, null, false, false, null, null, null, null, null, false, null, null, null, null, null, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null);
    }

    public Item(@NotNull String str, @NotNull String str2, boolean z, boolean z2, @NotNull List<Variation> list, @NotNull List<Badge> list2, @NotNull String str3, Analytics analytics, @NotNull String str4, boolean z3, @NotNull String str5, @NotNull String str6, ListingVariantInfo listingVariantInfo, @NotNull String str7, LinearGradient linearGradient, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.display_name = str;
        this.brand = str2;
        this.in_stock = z;
        this.is_avail = z2;
        this.source = str3;
        this.analytics = analytics;
        this.product_id = str4;
        this.show_quantity = z3;
        this.ad_tracking_context = str5;
        this.parent_product_id = str6;
        this.listing_variant_info = listingVariantInfo;
        this.vernacular_product_name = str7;
        this.image_background = linearGradient;
        this.variations = Internal.immutableCopyOf("variations", list);
        this.badges = Internal.immutableCopyOf("badges", list2);
    }
}
