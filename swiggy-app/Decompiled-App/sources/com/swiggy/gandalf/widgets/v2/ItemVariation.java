package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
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

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B×\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d\u0012\b\b\u0002\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010%R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b'\u0010%R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b(\u0010%R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b,\u0010+R\u001a\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b-\u0010+R \u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010)\u0012\u0004\b/\u00100\u001a\u0004\b.\u0010+R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010#\u001a\u0004\b1\u0010%R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b2\u0010%R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00103\u001a\u0004\b4\u00105R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00106\u001a\u0004\b7\u00108R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00109\u001a\u0004\b:\u0010;R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010<\u001a\u0004\b=\u0010>R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010?\u001a\u0004\b@\u0010AR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\u001e\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010E\u001a\u0004\bF\u0010GR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010H\u001a\u0004\bI\u0010J¨\u0006K"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ItemVariation;", "Lcom/squareup/wire/Message;", "", "", "id", "spin", "quantity", "display_name", "", "max_allowed_quantity", "weight_in_grams", "volumetric_weight", "alcohol_content_percentage", "container_type", "sub_category_type", "", "images", "Lcom/swiggy/gandalf/widgets/v2/Price;", "price", "Lcom/swiggy/gandalf/widgets/v2/Inventory;", "inventory", "Lcom/swiggy/gandalf/widgets/v2/Dimensions;", "dimensions", "Lcom/swiggy/gandalf/widgets/v2/Meta;", "meta", "Lcom/swiggy/gandalf/widgets/v2/SkuSlotInfo;", "sku_slot_info", "Lcom/swiggy/gandalf/widgets/v2/CartAllowedQuantity;", "cart_allowed_quantity", "", "alcohol_content_percentage_float", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Price;Lcom/swiggy/gandalf/widgets/v2/Inventory;Lcom/swiggy/gandalf/widgets/v2/Dimensions;Lcom/swiggy/gandalf/widgets/v2/Meta;Lcom/swiggy/gandalf/widgets/v2/SkuSlotInfo;Lcom/swiggy/gandalf/widgets/v2/CartAllowedQuantity;FLokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getSpin", "getQuantity", "getDisplay_name", "I", "getMax_allowed_quantity", "()I", "getWeight_in_grams", "getVolumetric_weight", "getAlcohol_content_percentage", "getAlcohol_content_percentage$annotations", "()V", "getContainer_type", "getSub_category_type", "Lcom/swiggy/gandalf/widgets/v2/Price;", "getPrice", "()Lcom/swiggy/gandalf/widgets/v2/Price;", "Lcom/swiggy/gandalf/widgets/v2/Inventory;", "getInventory", "()Lcom/swiggy/gandalf/widgets/v2/Inventory;", "Lcom/swiggy/gandalf/widgets/v2/Dimensions;", "getDimensions", "()Lcom/swiggy/gandalf/widgets/v2/Dimensions;", "Lcom/swiggy/gandalf/widgets/v2/Meta;", "getMeta", "()Lcom/swiggy/gandalf/widgets/v2/Meta;", "Lcom/swiggy/gandalf/widgets/v2/SkuSlotInfo;", "getSku_slot_info", "()Lcom/swiggy/gandalf/widgets/v2/SkuSlotInfo;", "Lcom/swiggy/gandalf/widgets/v2/CartAllowedQuantity;", "getCart_allowed_quantity", "()Lcom/swiggy/gandalf/widgets/v2/CartAllowedQuantity;", "F", "getAlcohol_content_percentage_float", "()F", "Ljava/util/List;", "getImages", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ItemVariation extends Message {

    @NotNull
    public static final ProtoAdapter<ItemVariation> ADAPTER = new ic(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ItemVariation.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ItemVariation", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/mart_menu_item.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "alcoholContentPercentage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final int alcohol_content_percentage;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "alcoholContentPercentageFloat", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    private final float alcohol_content_percentage_float;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CartAllowedQuantity#ADAPTER", jsonName = "cartAllowedQuantity", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    private final CartAllowedQuantity cart_allowed_quantity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "containerType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String container_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimensions#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final Dimensions dimensions;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "displayName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String display_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 10, tag = 11)
    @NotNull
    private final List<String> images;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Inventory#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final Inventory inventory;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxAllowedQuantity", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int max_allowed_quantity;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Meta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final Meta meta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Price#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final Price price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String quantity;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SkuSlotInfo#ADAPTER", jsonName = "skuSlotInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final SkuSlotInfo sku_slot_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String spin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subCategoryType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String sub_category_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "volumetricWeight", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final int volumetric_weight;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "weightInGrams", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int weight_in_grams;

    public ItemVariation(String str, String str2, String str3, String str4, int i2, int i3, int i4, int i5, String str5, String str6, List list, Price price, Inventory inventory, Dimensions dimensions, Meta meta, SkuSlotInfo skuSlotInfo, CartAllowedQuantity cartAllowedQuantity, float f2, ByteString byteString, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? "" : str, (i6 & 2) != 0 ? "" : str2, (i6 & 4) != 0 ? "" : str3, (i6 & 8) != 0 ? "" : str4, (i6 & 16) != 0 ? 0 : i2, (i6 & 32) != 0 ? 0 : i3, (i6 & 64) != 0 ? 0 : i4, (i6 & 128) == 0 ? i5 : 0, (i6 & 256) != 0 ? "" : str5, (i6 & 512) == 0 ? str6 : "", (i6 & 1024) != 0 ? EmptyList.f87280a : list, (i6 & Barcode.FORMAT_PDF417) != 0 ? null : price, (i6 & 4096) != 0 ? null : inventory, (i6 & 8192) != 0 ? null : dimensions, (i6 & 16384) != 0 ? null : meta, (i6 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : skuSlotInfo, (i6 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : cartAllowedQuantity, (i6 & 131072) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i6 & 262144) != 0 ? ByteString.f88811d : byteString);
    }

    public static ItemVariation a(ItemVariation itemVariation, Price price, Inventory inventory, Dimensions dimensions, Meta meta, SkuSlotInfo skuSlotInfo, CartAllowedQuantity cartAllowedQuantity, ByteString byteString) {
        String str = itemVariation.id;
        String str2 = itemVariation.spin;
        String str3 = itemVariation.quantity;
        String str4 = itemVariation.display_name;
        int i2 = itemVariation.max_allowed_quantity;
        int i3 = itemVariation.weight_in_grams;
        int i4 = itemVariation.volumetric_weight;
        int i5 = itemVariation.alcohol_content_percentage;
        String str5 = itemVariation.container_type;
        String str6 = itemVariation.sub_category_type;
        List<String> list = itemVariation.images;
        float f2 = itemVariation.alcohol_content_percentage_float;
        itemVariation.getClass();
        return new ItemVariation(str, str2, str3, str4, i2, i3, i4, i5, str5, str6, list, price, inventory, dimensions, meta, skuSlotInfo, cartAllowedQuantity, f2, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getAlcohol_content_percentage$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemVariation)) {
            return false;
        }
        ItemVariation itemVariation = (ItemVariation) obj;
        return Intrinsics.e(unknownFields(), itemVariation.unknownFields()) && Intrinsics.e(this.id, itemVariation.id) && Intrinsics.e(this.spin, itemVariation.spin) && Intrinsics.e(this.quantity, itemVariation.quantity) && Intrinsics.e(this.display_name, itemVariation.display_name) && this.max_allowed_quantity == itemVariation.max_allowed_quantity && this.weight_in_grams == itemVariation.weight_in_grams && this.volumetric_weight == itemVariation.volumetric_weight && this.alcohol_content_percentage == itemVariation.alcohol_content_percentage && Intrinsics.e(this.container_type, itemVariation.container_type) && Intrinsics.e(this.sub_category_type, itemVariation.sub_category_type) && Intrinsics.e(this.images, itemVariation.images) && Intrinsics.e(this.price, itemVariation.price) && Intrinsics.e(this.inventory, itemVariation.inventory) && Intrinsics.e(this.dimensions, itemVariation.dimensions) && Intrinsics.e(this.meta, itemVariation.meta) && Intrinsics.e(this.sku_slot_info, itemVariation.sku_slot_info) && Intrinsics.e(this.cart_allowed_quantity, itemVariation.cart_allowed_quantity) && this.alcohol_content_percentage_float == itemVariation.alcohol_content_percentage_float;
    }

    public final int getAlcohol_content_percentage() {
        return this.alcohol_content_percentage;
    }

    public final float getAlcohol_content_percentage_float() {
        return this.alcohol_content_percentage_float;
    }

    public final CartAllowedQuantity getCart_allowed_quantity() {
        return this.cart_allowed_quantity;
    }

    @NotNull
    public final String getContainer_type() {
        return this.container_type;
    }

    public final Dimensions getDimensions() {
        return this.dimensions;
    }

    @NotNull
    public final String getDisplay_name() {
        return this.display_name;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<String> getImages() {
        return this.images;
    }

    public final Inventory getInventory() {
        return this.inventory;
    }

    public final int getMax_allowed_quantity() {
        return this.max_allowed_quantity;
    }

    public final Meta getMeta() {
        return this.meta;
    }

    public final Price getPrice() {
        return this.price;
    }

    @NotNull
    public final String getQuantity() {
        return this.quantity;
    }

    public final SkuSlotInfo getSku_slot_info() {
        return this.sku_slot_info;
    }

    @NotNull
    public final String getSpin() {
        return this.spin;
    }

    @NotNull
    public final String getSub_category_type() {
        return this.sub_category_type;
    }

    public final int getVolumetric_weight() {
        return this.volumetric_weight;
    }

    public final int getWeight_in_grams() {
        return this.weight_in_grams;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.alcohol_content_percentage, androidx.camera.camera2.internal.l.b(this.volumetric_weight, androidx.camera.camera2.internal.l.b(this.weight_in_grams, androidx.camera.camera2.internal.l.b(this.max_allowed_quantity, defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.spin), 37, this.quantity), 37, this.display_name), 37), 37), 37), 37), 37, this.container_type), 37, this.sub_category_type), 37, this.images);
        Price price = this.price;
        int iHashCode = (iD + (price != null ? price.hashCode() : 0)) * 37;
        Inventory inventory = this.inventory;
        int iHashCode2 = (iHashCode + (inventory != null ? inventory.hashCode() : 0)) * 37;
        Dimensions dimensions = this.dimensions;
        int iHashCode3 = (iHashCode2 + (dimensions != null ? dimensions.hashCode() : 0)) * 37;
        Meta meta = this.meta;
        int iHashCode4 = (iHashCode3 + (meta != null ? meta.hashCode() : 0)) * 37;
        SkuSlotInfo skuSlotInfo = this.sku_slot_info;
        int iHashCode5 = (iHashCode4 + (skuSlotInfo != null ? skuSlotInfo.hashCode() : 0)) * 37;
        CartAllowedQuantity cartAllowedQuantity = this.cart_allowed_quantity;
        int iHashCode6 = Float.hashCode(this.alcohol_content_percentage_float) + ((iHashCode5 + (cartAllowedQuantity != null ? cartAllowedQuantity.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.v("spin=", Internal.sanitize(this.spin), arrayList);
        com.google.android.gms.internal.ads.a.v("quantity=", Internal.sanitize(this.quantity), arrayList);
        com.google.android.gms.internal.ads.a.v("display_name=", Internal.sanitize(this.display_name), arrayList);
        com.appsflyer.internal.k.q(this.max_allowed_quantity, "max_allowed_quantity=", arrayList);
        com.appsflyer.internal.k.q(this.weight_in_grams, "weight_in_grams=", arrayList);
        com.appsflyer.internal.k.q(this.volumetric_weight, "volumetric_weight=", arrayList);
        com.appsflyer.internal.k.q(this.alcohol_content_percentage, "alcohol_content_percentage=", arrayList);
        com.google.android.gms.internal.ads.a.v("container_type=", Internal.sanitize(this.container_type), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_category_type=", Internal.sanitize(this.sub_category_type), arrayList);
        if (!this.images.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("images=", Internal.sanitize(this.images), arrayList);
        }
        Price price = this.price;
        if (price != null) {
            arrayList.add("price=" + price);
        }
        Inventory inventory = this.inventory;
        if (inventory != null) {
            arrayList.add("inventory=" + inventory);
        }
        Dimensions dimensions = this.dimensions;
        if (dimensions != null) {
            arrayList.add("dimensions=" + dimensions);
        }
        Meta meta = this.meta;
        if (meta != null) {
            arrayList.add("meta=" + meta);
        }
        SkuSlotInfo skuSlotInfo = this.sku_slot_info;
        if (skuSlotInfo != null) {
            arrayList.add("sku_slot_info=" + skuSlotInfo);
        }
        CartAllowedQuantity cartAllowedQuantity = this.cart_allowed_quantity;
        if (cartAllowedQuantity != null) {
            arrayList.add("cart_allowed_quantity=" + cartAllowedQuantity);
        }
        com.google.android.gms.internal.ads.a.p("alcohol_content_percentage_float=", this.alcohol_content_percentage_float, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ItemVariation{", "}", null, 56);
    }

    public ItemVariation() {
        this(null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 524287, null);
    }

    public ItemVariation(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i2, int i3, int i4, int i5, @NotNull String str5, @NotNull String str6, @NotNull List<String> list, Price price, Inventory inventory, Dimensions dimensions, Meta meta, SkuSlotInfo skuSlotInfo, CartAllowedQuantity cartAllowedQuantity, float f2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.spin = str2;
        this.quantity = str3;
        this.display_name = str4;
        this.max_allowed_quantity = i2;
        this.weight_in_grams = i3;
        this.volumetric_weight = i4;
        this.alcohol_content_percentage = i5;
        this.container_type = str5;
        this.sub_category_type = str6;
        this.price = price;
        this.inventory = inventory;
        this.dimensions = dimensions;
        this.meta = meta;
        this.sku_slot_info = skuSlotInfo;
        this.cart_allowed_quantity = cartAllowedQuantity;
        this.alcohol_content_percentage_float = f2;
        this.images = Internal.immutableCopyOf("images", list);
    }
}
