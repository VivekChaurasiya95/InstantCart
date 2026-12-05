package com.swiggy.im.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.gandalf.widgets.v2.MediaConfig;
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
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001JBë\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\t\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\b\b\u0002\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b)\u0010(R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b\b\u0010,R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010&\u001a\u0004\b-\u0010(R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010.\u001a\u0004\b/\u00100R\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010&\u001a\u0004\b1\u0010(R\u001a\u0010\u0012\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010*\u001a\u0004\b2\u0010,R\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010&\u001a\u0004\b3\u0010(R\u001a\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010&\u001a\u0004\b4\u0010(R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00105\u001a\u0004\b6\u00107R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u00108\u001a\u0004\b9\u0010:R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010;\u001a\u0004\b<\u0010=R\u001a\u0010\u001d\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010&\u001a\u0004\b>\u0010(R\u001a\u0010\u001f\u001a\u00020\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010?\u001a\u0004\b@\u0010AR\u001c\u0010!\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010B\u001a\u0004\bC\u0010DR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010E\u001a\u0004\bF\u0010GR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010E\u001a\u0004\bH\u0010GR \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010E\u001a\u0004\bI\u0010G¨\u0006K"}, d2 = {"Lcom/swiggy/im/v1/Item;", "Lcom/squareup/wire/Message;", "", "", "display_name", "brand", "", "in_stock", "is_avail", "", "Lcom/swiggy/im/v1/Variation;", "variations", "Lcom/swiggy/im/v1/Badge;", "badges", "source", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "product_id", "show_quantity", "ad_tracking_context", "parent_product_id", "Lcom/swiggy/im/v1/ListingVariantInfo;", "listing_variant_info", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "image_background", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "view_similar_cta", "Lcom/swiggy/im/v1/Item$CalloutInfo;", "callouts", "overlay_image_text", "Lcom/swiggy/im/v1/ProductType;", "type", "Lcom/swiggy/im/v1/ItemCustomization;", "item_customization", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZLjava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/swiggy/im/v1/ListingVariantInfo;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/util/List;Ljava/lang/String;Lcom/swiggy/im/v1/ProductType;Lcom/swiggy/im/v1/ItemCustomization;Lokio/ByteString;)V", "Ljava/lang/String;", "getDisplay_name", "()Ljava/lang/String;", "getBrand", "Z", "getIn_stock", "()Z", "getSource", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getProduct_id", "getShow_quantity", "getAd_tracking_context", "getParent_product_id", "Lcom/swiggy/im/v1/ListingVariantInfo;", "getListing_variant_info", "()Lcom/swiggy/im/v1/ListingVariantInfo;", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getImage_background", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getView_similar_cta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getOverlay_image_text", "Lcom/swiggy/im/v1/ProductType;", "getType", "()Lcom/swiggy/im/v1/ProductType;", "Lcom/swiggy/im/v1/ItemCustomization;", "getItem_customization", "()Lcom/swiggy/im/v1/ItemCustomization;", "Ljava/util/List;", "getVariations", "()Ljava/util/List;", "getBadges", "getCallouts", "CalloutInfo", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Item extends Message {

    @NotNull
    public static final ProtoAdapter<Item> ADAPTER = new n1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Item.class), "type.googleapis.com/swiggy.im.v1.Item", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "adTrackingContext", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String ad_tracking_context;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.im.v1.Badge#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<Badge> badges;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String brand;

    @WireField(adapter = "com.swiggy.im.v1.Item$CalloutInfo#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 15, tag = 16)
    @NotNull
    private final List<CalloutInfo> callouts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "displayName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String display_name;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "imageBackground", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final LinearGradient image_background;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "inStock", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean in_stock;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isAvail", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean is_avail;

    @WireField(adapter = "com.swiggy.im.v1.ItemCustomization#ADAPTER", jsonName = "itemCustomization", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    private final ItemCustomization item_customization;

    @WireField(adapter = "com.swiggy.im.v1.ListingVariantInfo#ADAPTER", jsonName = "listingVariantInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final ListingVariantInfo listing_variant_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "overlayImageText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    @NotNull
    private final String overlay_image_text;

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

    @WireField(adapter = "com.swiggy.im.v1.ProductType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    @NotNull
    private final ProductType type;

    @WireField(adapter = "com.swiggy.im.v1.Variation#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<Variation> variations;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "viewSimilarCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final Cta view_similar_cta;

    public Item(String str, String str2, boolean z, boolean z2, List list, List list2, String str3, Analytics analytics, String str4, boolean z3, String str5, String str6, ListingVariantInfo listingVariantInfo, LinearGradient linearGradient, Cta cta, List list3, String str7, ProductType productType, ItemCustomization itemCustomization, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? false : z2, (i2 & 16) != 0 ? EmptyList.f87280a : list, (i2 & 32) != 0 ? EmptyList.f87280a : list2, (i2 & 64) != 0 ? "" : str3, (i2 & 128) != 0 ? null : analytics, (i2 & 256) != 0 ? "" : str4, (i2 & 512) == 0 ? z3 : false, (i2 & 1024) != 0 ? "" : str5, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str6, (i2 & 4096) != 0 ? null : listingVariantInfo, (i2 & 8192) != 0 ? null : linearGradient, (i2 & 16384) != 0 ? null : cta, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? EmptyList.f87280a : list3, (i2 & Streams.DEFAULT_BUFFER_SIZE) == 0 ? str7 : "", (i2 & 131072) != 0 ? ProductType.PRODUCT_TYPE_INVALID.INSTANCE : productType, (i2 & 262144) != 0 ? null : itemCustomization, (i2 & 524288) != 0 ? ByteString.f88811d : byteString);
    }

    public static Item a(Item item, List list, List list2, Analytics analytics, ListingVariantInfo listingVariantInfo, LinearGradient linearGradient, Cta cta, List list3, ItemCustomization itemCustomization, ByteString byteString) {
        String str = item.display_name;
        String str2 = item.brand;
        boolean z = item.in_stock;
        boolean z2 = item.is_avail;
        String str3 = item.source;
        String str4 = item.product_id;
        boolean z3 = item.show_quantity;
        String str5 = item.ad_tracking_context;
        String str6 = item.parent_product_id;
        String str7 = item.overlay_image_text;
        ProductType productType = item.type;
        item.getClass();
        return new Item(str, str2, z, z2, list, list2, str3, analytics, str4, z3, str5, str6, listingVariantInfo, linearGradient, cta, list3, str7, productType, itemCustomization, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Item)) {
            return false;
        }
        Item item = (Item) obj;
        return Intrinsics.e(unknownFields(), item.unknownFields()) && Intrinsics.e(this.display_name, item.display_name) && Intrinsics.e(this.brand, item.brand) && this.in_stock == item.in_stock && this.is_avail == item.is_avail && Intrinsics.e(this.variations, item.variations) && Intrinsics.e(this.badges, item.badges) && Intrinsics.e(this.source, item.source) && Intrinsics.e(this.analytics, item.analytics) && Intrinsics.e(this.product_id, item.product_id) && this.show_quantity == item.show_quantity && Intrinsics.e(this.ad_tracking_context, item.ad_tracking_context) && Intrinsics.e(this.parent_product_id, item.parent_product_id) && Intrinsics.e(this.listing_variant_info, item.listing_variant_info) && Intrinsics.e(this.image_background, item.image_background) && Intrinsics.e(this.view_similar_cta, item.view_similar_cta) && Intrinsics.e(this.callouts, item.callouts) && Intrinsics.e(this.overlay_image_text, item.overlay_image_text) && Intrinsics.e(this.type, item.type) && Intrinsics.e(this.item_customization, item.item_customization);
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
    public final List<CalloutInfo> getCallouts() {
        return this.callouts;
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

    public final ItemCustomization getItem_customization() {
        return this.item_customization;
    }

    public final ListingVariantInfo getListing_variant_info() {
        return this.listing_variant_info;
    }

    @NotNull
    public final String getOverlay_image_text() {
        return this.overlay_image_text;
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
    public final ProductType getType() {
        return this.type;
    }

    @NotNull
    public final List<Variation> getVariations() {
        return this.variations;
    }

    public final Cta getView_similar_cta() {
        return this.view_similar_cta;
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
        int iHashCode = (iB2 + (listingVariantInfo != null ? listingVariantInfo.hashCode() : 0)) * 37;
        LinearGradient linearGradient = this.image_background;
        int iHashCode2 = (iHashCode + (linearGradient != null ? linearGradient.hashCode() : 0)) * 37;
        Cta cta = this.view_similar_cta;
        int iHashCode3 = (this.type.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.d((iHashCode2 + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.callouts), 37, this.overlay_image_text)) * 37;
        ItemCustomization itemCustomization = this.item_customization;
        int iHashCode4 = iHashCode3 + (itemCustomization != null ? itemCustomization.hashCode() : 0);
        this.hashCode = iHashCode4;
        return iHashCode4;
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
        LinearGradient linearGradient = this.image_background;
        if (linearGradient != null) {
            com.appsflyer.internal.k.w("image_background=", linearGradient, arrayList);
        }
        Cta cta = this.view_similar_cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("view_similar_cta=", cta, arrayList);
        }
        if (!this.callouts.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("callouts=", arrayList, this.callouts);
        }
        com.google.android.gms.internal.ads.a.v("overlay_image_text=", Internal.sanitize(this.overlay_image_text), arrayList);
        arrayList.add("type=" + this.type);
        ItemCustomization itemCustomization = this.item_customization;
        if (itemCustomization != null) {
            arrayList.add("item_customization=" + itemCustomization);
        }
        return CollectionsKt.b0(arrayList, ", ", "Item{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0016\u0017\u0018B3\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/swiggy/im/v1/Item$CalloutInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/Item$CalloutInfo$Type;", "type", "Lcom/swiggy/im/v1/Item$CalloutInfo$SwitchCallout;", "switch_callout", "Lcom/swiggy/im/v1/Item$CalloutInfo$LpgCallout;", "lpg_callout", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/Item$CalloutInfo$Type;Lcom/swiggy/im/v1/Item$CalloutInfo$SwitchCallout;Lcom/swiggy/im/v1/Item$CalloutInfo$LpgCallout;Lokio/ByteString;)V", "Lcom/swiggy/im/v1/Item$CalloutInfo$Type;", "getType", "()Lcom/swiggy/im/v1/Item$CalloutInfo$Type;", "Lcom/swiggy/im/v1/Item$CalloutInfo$SwitchCallout;", "getSwitch_callout", "()Lcom/swiggy/im/v1/Item$CalloutInfo$SwitchCallout;", "Lcom/swiggy/im/v1/Item$CalloutInfo$LpgCallout;", "getLpg_callout", "()Lcom/swiggy/im/v1/Item$CalloutInfo$LpgCallout;", "Type", "SwitchCallout", "LpgCallout", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class CalloutInfo extends Message {

        @NotNull
        public static final ProtoAdapter<CalloutInfo> ADAPTER = new i1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CalloutInfo.class), "type.googleapis.com/swiggy.im.v1.Item.CalloutInfo", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.im.v1.Item$CalloutInfo$LpgCallout#ADAPTER", jsonName = "lpgCallout", oneofName = "callout", schemaIndex = 2, tag = 3)
        private final LpgCallout lpg_callout;

        @WireField(adapter = "com.swiggy.im.v1.Item$CalloutInfo$SwitchCallout#ADAPTER", jsonName = "switchCallout", oneofName = "callout", schemaIndex = 1, tag = 2)
        private final SwitchCallout switch_callout;

        @WireField(adapter = "com.swiggy.im.v1.Item$CalloutInfo$Type#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final Type type;

        public /* synthetic */ CalloutInfo(Type type, SwitchCallout switchCallout, LpgCallout lpgCallout, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? Type.TYPE_INVALID.INSTANCE : type, (i2 & 2) != 0 ? null : switchCallout, (i2 & 4) != 0 ? null : lpgCallout, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static CalloutInfo a(CalloutInfo calloutInfo, SwitchCallout switchCallout, LpgCallout lpgCallout, ByteString byteString) {
            Type type = calloutInfo.type;
            calloutInfo.getClass();
            return new CalloutInfo(type, switchCallout, lpgCallout, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CalloutInfo)) {
                return false;
            }
            CalloutInfo calloutInfo = (CalloutInfo) obj;
            return Intrinsics.e(unknownFields(), calloutInfo.unknownFields()) && Intrinsics.e(this.type, calloutInfo.type) && Intrinsics.e(this.switch_callout, calloutInfo.switch_callout) && Intrinsics.e(this.lpg_callout, calloutInfo.lpg_callout);
        }

        public final LpgCallout getLpg_callout() {
            return this.lpg_callout;
        }

        public final SwitchCallout getSwitch_callout() {
            return this.switch_callout;
        }

        @NotNull
        public final Type getType() {
            return this.type;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = (this.type.hashCode() + (unknownFields().hashCode() * 37)) * 37;
            SwitchCallout switchCallout = this.switch_callout;
            int iHashCode2 = (iHashCode + (switchCallout != null ? switchCallout.hashCode() : 0)) * 37;
            LpgCallout lpgCallout = this.lpg_callout;
            int iHashCode3 = iHashCode2 + (lpgCallout != null ? lpgCallout.hashCode() : 0);
            this.hashCode = iHashCode3;
            return iHashCode3;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            arrayList.add("type=" + this.type);
            SwitchCallout switchCallout = this.switch_callout;
            if (switchCallout != null) {
                arrayList.add("switch_callout=" + switchCallout);
            }
            LpgCallout lpgCallout = this.lpg_callout;
            if (lpgCallout != null) {
                arrayList.add("lpg_callout=" + lpgCallout);
            }
            return CollectionsKt.b0(arrayList, ", ", "CalloutInfo{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dBG\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/swiggy/im/v1/Item$CalloutInfo$LpgCallout;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "logo", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "image_size", "", EntityTileTextContainer.TITLE, "sub_title", "Lcom/swiggy/im/v1/Item$CalloutInfo$LpgCallout$LpgType;", "lpg_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/MediaConfig;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/im/v1/Item$CalloutInfo$LpgCallout$LpgType;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "getLogo", "()Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getImage_size", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSub_title", "Lcom/swiggy/im/v1/Item$CalloutInfo$LpgCallout$LpgType;", "getLpg_type", "()Lcom/swiggy/im/v1/Item$CalloutInfo$LpgCallout$LpgType;", "LpgType", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class LpgCallout extends Message {

            @NotNull
            public static final ProtoAdapter<LpgCallout> ADAPTER = new j1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LpgCallout.class), "type.googleapis.com/swiggy.im.v1.Item.CalloutInfo.LpgCallout", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "imageSize", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            private final ImageInfoLayoutCard.ItemStyle image_size;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaConfig#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            private final MediaConfig logo;

            @WireField(adapter = "com.swiggy.im.v1.Item$CalloutInfo$LpgCallout$LpgType#ADAPTER", jsonName = "lpgType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
            @NotNull
            private final LpgType lpg_type;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
            @NotNull
            private final String sub_title;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            @NotNull
            private final String title;

            public /* synthetic */ LpgCallout(MediaConfig mediaConfig, ImageInfoLayoutCard.ItemStyle itemStyle, String str, String str2, LpgType lpgType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? null : mediaConfig, (i2 & 2) != 0 ? null : itemStyle, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? LpgType.LPG_TYPE_INVALID.INSTANCE : lpgType, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
            }

            public static LpgCallout a(LpgCallout lpgCallout, MediaConfig mediaConfig, ImageInfoLayoutCard.ItemStyle itemStyle, ByteString byteString) {
                String str = lpgCallout.title;
                String str2 = lpgCallout.sub_title;
                LpgType lpgType = lpgCallout.lpg_type;
                lpgCallout.getClass();
                return new LpgCallout(mediaConfig, itemStyle, str, str2, lpgType, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof LpgCallout)) {
                    return false;
                }
                LpgCallout lpgCallout = (LpgCallout) obj;
                return Intrinsics.e(unknownFields(), lpgCallout.unknownFields()) && Intrinsics.e(this.logo, lpgCallout.logo) && Intrinsics.e(this.image_size, lpgCallout.image_size) && Intrinsics.e(this.title, lpgCallout.title) && Intrinsics.e(this.sub_title, lpgCallout.sub_title) && Intrinsics.e(this.lpg_type, lpgCallout.lpg_type);
            }

            public final ImageInfoLayoutCard.ItemStyle getImage_size() {
                return this.image_size;
            }

            public final MediaConfig getLogo() {
                return this.logo;
            }

            @NotNull
            public final LpgType getLpg_type() {
                return this.lpg_type;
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
                int iHashCode = unknownFields().hashCode() * 37;
                MediaConfig mediaConfig = this.logo;
                int iHashCode2 = (iHashCode + (mediaConfig != null ? mediaConfig.hashCode() : 0)) * 37;
                ImageInfoLayoutCard.ItemStyle itemStyle = this.image_size;
                int iHashCode3 = this.lpg_type.hashCode() + defpackage.w.b(defpackage.w.b((iHashCode2 + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37, 37, this.title), 37, this.sub_title);
                this.hashCode = iHashCode3;
                return iHashCode3;
            }

            @Override // com.squareup.wire.Message
            public final /* synthetic */ Message.Builder newBuilder() {
                throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
            }

            @Override // com.squareup.wire.Message
            public final String toString() {
                ArrayList arrayList = new ArrayList();
                MediaConfig mediaConfig = this.logo;
                if (mediaConfig != null) {
                    arrayList.add("logo=" + mediaConfig);
                }
                ImageInfoLayoutCard.ItemStyle itemStyle = this.image_size;
                if (itemStyle != null) {
                    com.google.android.gms.internal.ads.a.t("image_size=", itemStyle, arrayList);
                }
                com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
                com.google.android.gms.internal.ads.a.v("sub_title=", Internal.sanitize(this.sub_title), arrayList);
                arrayList.add("lpg_type=" + this.lpg_type);
                return CollectionsKt.b0(arrayList, ", ", "LpgCallout{", "}", null, 56);
            }

            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/im/v1/Item$CalloutInfo$LpgCallout$LpgType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "LPG_TYPE_INVALID", "LPG_TYPE_NEW", "LPG_TYPE_REFILL", "Unrecognized", "Lcom/swiggy/im/v1/Item$CalloutInfo$LpgCallout$LpgType$LPG_TYPE_INVALID;", "Lcom/swiggy/im/v1/Item$CalloutInfo$LpgCallout$LpgType$LPG_TYPE_NEW;", "Lcom/swiggy/im/v1/Item$CalloutInfo$LpgCallout$LpgType$LPG_TYPE_REFILL;", "Lcom/swiggy/im/v1/Item$CalloutInfo$LpgCallout$LpgType$Unrecognized;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static abstract class LpgType implements WireEnum {

                @NotNull
                public static final ProtoAdapter<LpgType> ADAPTER = new k1(kotlin.jvm.internal.q.a(LpgType.class), Syntax.PROTO_3, LPG_TYPE_INVALID.INSTANCE);

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final int f26855a;

                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/Item$CalloutInfo$LpgCallout$LpgType$LPG_TYPE_INVALID;", "Lcom/swiggy/im/v1/Item$CalloutInfo$LpgCallout$LpgType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
                public static final /* data */ class LPG_TYPE_INVALID extends LpgType {

                    @NotNull
                    public static final LPG_TYPE_INVALID INSTANCE = new LPG_TYPE_INVALID();

                    private LPG_TYPE_INVALID() {
                        super(0, null);
                    }

                    public final boolean equals(Object obj) {
                        return this == obj || (obj instanceof LPG_TYPE_INVALID);
                    }

                    public final int hashCode() {
                        return 1349028971;
                    }

                    public final String toString() {
                        return "LPG_TYPE_INVALID";
                    }
                }

                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/Item$CalloutInfo$LpgCallout$LpgType$LPG_TYPE_NEW;", "Lcom/swiggy/im/v1/Item$CalloutInfo$LpgCallout$LpgType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
                public static final /* data */ class LPG_TYPE_NEW extends LpgType {

                    @NotNull
                    public static final LPG_TYPE_NEW INSTANCE = new LPG_TYPE_NEW();

                    private LPG_TYPE_NEW() {
                        super(1, null);
                    }

                    public final boolean equals(Object obj) {
                        return this == obj || (obj instanceof LPG_TYPE_NEW);
                    }

                    public final int hashCode() {
                        return 1462019604;
                    }

                    public final String toString() {
                        return "LPG_TYPE_NEW";
                    }
                }

                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/Item$CalloutInfo$LpgCallout$LpgType$LPG_TYPE_REFILL;", "Lcom/swiggy/im/v1/Item$CalloutInfo$LpgCallout$LpgType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
                public static final /* data */ class LPG_TYPE_REFILL extends LpgType {

                    @NotNull
                    public static final LPG_TYPE_REFILL INSTANCE = new LPG_TYPE_REFILL();

                    private LPG_TYPE_REFILL() {
                        super(2, null);
                    }

                    public final boolean equals(Object obj) {
                        return this == obj || (obj instanceof LPG_TYPE_REFILL);
                    }

                    public final int hashCode() {
                        return -123243230;
                    }

                    public final String toString() {
                        return "LPG_TYPE_REFILL";
                    }
                }

                @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/Item$CalloutInfo$LpgCallout$LpgType$Unrecognized;", "Lcom/swiggy/im/v1/Item$CalloutInfo$LpgCallout$LpgType;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
                public static final /* data */ class Unrecognized extends LpgType {
                    public final int b;

                    public Unrecognized(int i2) {
                        super(i2, null);
                        this.b = i2;
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
                    }

                    @Override // com.swiggy.im.v1.Item.CalloutInfo.LpgCallout.LpgType, com.squareup.wire.WireEnum
                    /* JADX INFO: renamed from: getValue, reason: from getter */
                    public final int getF27081a() {
                        return this.b;
                    }

                    public final int hashCode() {
                        return Integer.hashCode(this.b);
                    }

                    public final String toString() {
                        return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                    }
                }

                private LpgType(int i2) {
                    this.f26855a = i2;
                }

                @NotNull
                public static final LpgType fromValue(int i2) {
                    if (i2 == 0) {
                        return LPG_TYPE_INVALID.INSTANCE;
                    }
                    if (i2 != 1) {
                        return i2 != 2 ? new Unrecognized(i2) : LPG_TYPE_REFILL.INSTANCE;
                    }
                    return LPG_TYPE_NEW.INSTANCE;
                }

                @Override // com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public int getF27081a() {
                    return this.f26855a;
                }

                public /* synthetic */ LpgType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                    this(i2);
                }
            }

            public LpgCallout() {
                this(null, null, null, null, null, null, 63, null);
            }

            public LpgCallout(MediaConfig mediaConfig, ImageInfoLayoutCard.ItemStyle itemStyle, @NotNull String str, @NotNull String str2, @NotNull LpgType lpgType, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.logo = mediaConfig;
                this.image_size = itemStyle;
                this.title = str;
                this.sub_title = str2;
                this.lpg_type = lpgType;
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/im/v1/Item$CalloutInfo$Type;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "TYPE_INVALID", "TYPE_SWITCH", "TYPE_LPG", "Unrecognized", "Lcom/swiggy/im/v1/Item$CalloutInfo$Type$TYPE_INVALID;", "Lcom/swiggy/im/v1/Item$CalloutInfo$Type$TYPE_LPG;", "Lcom/swiggy/im/v1/Item$CalloutInfo$Type$TYPE_SWITCH;", "Lcom/swiggy/im/v1/Item$CalloutInfo$Type$Unrecognized;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class Type implements WireEnum {

            @NotNull
            public static final ProtoAdapter<Type> ADAPTER = new m1(kotlin.jvm.internal.q.a(Type.class), Syntax.PROTO_3, TYPE_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f26856a;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/Item$CalloutInfo$Type$TYPE_INVALID;", "Lcom/swiggy/im/v1/Item$CalloutInfo$Type;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class TYPE_INVALID extends Type {

                @NotNull
                public static final TYPE_INVALID INSTANCE = new TYPE_INVALID();

                private TYPE_INVALID() {
                    super(0, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof TYPE_INVALID);
                }

                public final int hashCode() {
                    return -1939939407;
                }

                public final String toString() {
                    return "TYPE_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/Item$CalloutInfo$Type$TYPE_LPG;", "Lcom/swiggy/im/v1/Item$CalloutInfo$Type;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class TYPE_LPG extends Type {

                @NotNull
                public static final TYPE_LPG INSTANCE = new TYPE_LPG();

                private TYPE_LPG() {
                    super(2, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof TYPE_LPG);
                }

                public final int hashCode() {
                    return 354649629;
                }

                public final String toString() {
                    return "TYPE_LPG";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/Item$CalloutInfo$Type$TYPE_SWITCH;", "Lcom/swiggy/im/v1/Item$CalloutInfo$Type;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class TYPE_SWITCH extends Type {

                @NotNull
                public static final TYPE_SWITCH INSTANCE = new TYPE_SWITCH();

                private TYPE_SWITCH() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof TYPE_SWITCH);
                }

                public final int hashCode() {
                    return -45439462;
                }

                public final String toString() {
                    return "TYPE_SWITCH";
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/Item$CalloutInfo$Type$Unrecognized;", "Lcom/swiggy/im/v1/Item$CalloutInfo$Type;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class Unrecognized extends Type {
                public final int b;

                public Unrecognized(int i2) {
                    super(i2, null);
                    this.b = i2;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
                }

                @Override // com.swiggy.im.v1.Item.CalloutInfo.Type, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF27081a() {
                    return this.b;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.b);
                }

                public final String toString() {
                    return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                }
            }

            private Type(int i2) {
                this.f26856a = i2;
            }

            @NotNull
            public static final Type fromValue(int i2) {
                if (i2 == 0) {
                    return TYPE_INVALID.INSTANCE;
                }
                if (i2 != 1) {
                    return i2 != 2 ? new Unrecognized(i2) : TYPE_LPG.INSTANCE;
                }
                return TYPE_SWITCH.INSTANCE;
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF27081a() {
                return this.f26856a;
            }

            public /* synthetic */ Type(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        public CalloutInfo() {
            this(null, null, null, null, 15, null);
        }

        public CalloutInfo(@NotNull Type type, SwitchCallout switchCallout, LpgCallout lpgCallout, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.type = type;
            this.switch_callout = switchCallout;
            this.lpg_callout = lpgCallout;
            if (Internal.countNonNull(switchCallout, lpgCallout) <= 1) {
                return;
            }
            com.google.gson.internal.c.t("At most one of switch_callout, lpg_callout may be non-null");
            throw null;
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/im/v1/Item$CalloutInfo$SwitchCallout;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "logo", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "image_size", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/MediaConfig;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "getLogo", "()Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getImage_size", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getBackground", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class SwitchCallout extends Message {

            @NotNull
            public static final ProtoAdapter<SwitchCallout> ADAPTER = new l1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SwitchCallout.class), "type.googleapis.com/swiggy.im.v1.Item.CalloutInfo.SwitchCallout", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
            private final LinearGradient background;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "imageSize", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            private final ImageInfoLayoutCard.ItemStyle image_size;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaConfig#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            private final MediaConfig logo;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            @NotNull
            private final String text;

            public /* synthetic */ SwitchCallout(MediaConfig mediaConfig, String str, ImageInfoLayoutCard.ItemStyle itemStyle, LinearGradient linearGradient, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? null : mediaConfig, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : itemStyle, (i2 & 8) != 0 ? null : linearGradient, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
            }

            public static SwitchCallout a(SwitchCallout switchCallout, MediaConfig mediaConfig, ImageInfoLayoutCard.ItemStyle itemStyle, LinearGradient linearGradient, ByteString byteString) {
                String str = switchCallout.text;
                switchCallout.getClass();
                return new SwitchCallout(mediaConfig, str, itemStyle, linearGradient, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof SwitchCallout)) {
                    return false;
                }
                SwitchCallout switchCallout = (SwitchCallout) obj;
                return Intrinsics.e(unknownFields(), switchCallout.unknownFields()) && Intrinsics.e(this.logo, switchCallout.logo) && Intrinsics.e(this.text, switchCallout.text) && Intrinsics.e(this.image_size, switchCallout.image_size) && Intrinsics.e(this.background, switchCallout.background);
            }

            public final LinearGradient getBackground() {
                return this.background;
            }

            public final ImageInfoLayoutCard.ItemStyle getImage_size() {
                return this.image_size;
            }

            public final MediaConfig getLogo() {
                return this.logo;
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
                int iHashCode = unknownFields().hashCode() * 37;
                MediaConfig mediaConfig = this.logo;
                int iB = defpackage.w.b((iHashCode + (mediaConfig != null ? mediaConfig.hashCode() : 0)) * 37, 37, this.text);
                ImageInfoLayoutCard.ItemStyle itemStyle = this.image_size;
                int iHashCode2 = (iB + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37;
                LinearGradient linearGradient = this.background;
                int iHashCode3 = iHashCode2 + (linearGradient != null ? linearGradient.hashCode() : 0);
                this.hashCode = iHashCode3;
                return iHashCode3;
            }

            @Override // com.squareup.wire.Message
            public final /* synthetic */ Message.Builder newBuilder() {
                throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
            }

            @Override // com.squareup.wire.Message
            public final String toString() {
                ArrayList arrayList = new ArrayList();
                MediaConfig mediaConfig = this.logo;
                if (mediaConfig != null) {
                    arrayList.add("logo=" + mediaConfig);
                }
                com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
                ImageInfoLayoutCard.ItemStyle itemStyle = this.image_size;
                if (itemStyle != null) {
                    com.google.android.gms.internal.ads.a.t("image_size=", itemStyle, arrayList);
                }
                LinearGradient linearGradient = this.background;
                if (linearGradient != null) {
                    com.appsflyer.internal.k.w("background=", linearGradient, arrayList);
                }
                return CollectionsKt.b0(arrayList, ", ", "SwitchCallout{", "}", null, 56);
            }

            public SwitchCallout() {
                this(null, null, null, null, null, 31, null);
            }

            public SwitchCallout(MediaConfig mediaConfig, @NotNull String str, ImageInfoLayoutCard.ItemStyle itemStyle, LinearGradient linearGradient, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.logo = mediaConfig;
                this.text = str;
                this.image_size = itemStyle;
                this.background = linearGradient;
            }
        }
    }

    public Item() {
        this(null, null, false, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, 1048575, null);
    }

    public Item(@NotNull String str, @NotNull String str2, boolean z, boolean z2, @NotNull List<Variation> list, @NotNull List<Badge> list2, @NotNull String str3, Analytics analytics, @NotNull String str4, boolean z3, @NotNull String str5, @NotNull String str6, ListingVariantInfo listingVariantInfo, LinearGradient linearGradient, Cta cta, @NotNull List<CalloutInfo> list3, @NotNull String str7, @NotNull ProductType productType, ItemCustomization itemCustomization, @NotNull ByteString byteString) {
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
        this.image_background = linearGradient;
        this.view_similar_cta = cta;
        this.overlay_image_text = str7;
        this.type = productType;
        this.item_customization = itemCustomization;
        this.variations = Internal.immutableCopyOf("variations", list);
        this.badges = Internal.immutableCopyOf("badges", list2);
        this.callouts = Internal.immutableCopyOf("callouts", list3);
    }
}
