package com.swiggy.presentation.food.v2;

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

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001By\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018R\u001a\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b \u0010\u001eR\u001a\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u000b\u0010\u001eR\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\f\u0010\u001eR\u001a\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001c\u001a\u0004\b\r\u0010\u001eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/swiggy/presentation/food/v2/VariantVariationStaticInfo;", "Lcom/squareup/wire/Message;", "", "", "name", "", "price", "", "default", "id", "in_stock", "is_veg", "is_enabled", "is_selected", "Lcom/swiggy/presentation/food/v2/DishAttribute;", "item_attribute", "Lcom/swiggy/presentation/food/v2/VariantIdentifier;", "dependant_variation", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;FILjava/lang/String;IIIILcom/swiggy/presentation/food/v2/DishAttribute;Lcom/swiggy/presentation/food/v2/VariantIdentifier;Lokio/ByteString;)V", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "F", "getPrice", "()F", "I", "getDefault", "()I", "getId", "getIn_stock", "Lcom/swiggy/presentation/food/v2/DishAttribute;", "getItem_attribute", "()Lcom/swiggy/presentation/food/v2/DishAttribute;", "Lcom/swiggy/presentation/food/v2/VariantIdentifier;", "getDependant_variation", "()Lcom/swiggy/presentation/food/v2/VariantIdentifier;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VariantVariationStaticInfo extends Message {

    @NotNull
    public static final ProtoAdapter<VariantVariationStaticInfo> ADAPTER = new ud(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(VariantVariationStaticInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.VariantVariationStaticInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int default;

    @WireField(adapter = "com.swiggy.presentation.food.v2.VariantIdentifier#ADAPTER", jsonName = "dependantVariation", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final VariantIdentifier dependant_variation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "inStock", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int in_stock;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "isEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final int is_enabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "isSelected", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final int is_selected;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "isVeg", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int is_veg;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DishAttribute#ADAPTER", jsonName = "itemAttribute", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final DishAttribute item_attribute;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final float price;

    public /* synthetic */ VariantVariationStaticInfo(String str, float f2, int i2, String str2, int i3, int i4, int i5, int i6, DishAttribute dishAttribute, VariantIdentifier variantIdentifier, ByteString byteString, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i7 & 4) != 0 ? 0 : i2, (i7 & 8) != 0 ? "" : str2, (i7 & 16) != 0 ? 0 : i3, (i7 & 32) != 0 ? 0 : i4, (i7 & 64) != 0 ? 0 : i5, (i7 & 128) != 0 ? 0 : i6, (i7 & 256) != 0 ? null : dishAttribute, (i7 & 512) != 0 ? null : variantIdentifier, (i7 & 1024) != 0 ? ByteString.f88811d : byteString);
    }

    public static VariantVariationStaticInfo a(VariantVariationStaticInfo variantVariationStaticInfo, DishAttribute dishAttribute, VariantIdentifier variantIdentifier, ByteString byteString) {
        String str = variantVariationStaticInfo.name;
        float f2 = variantVariationStaticInfo.price;
        int i2 = variantVariationStaticInfo.default;
        String str2 = variantVariationStaticInfo.id;
        int i3 = variantVariationStaticInfo.in_stock;
        int i4 = variantVariationStaticInfo.is_veg;
        int i5 = variantVariationStaticInfo.is_enabled;
        int i6 = variantVariationStaticInfo.is_selected;
        variantVariationStaticInfo.getClass();
        return new VariantVariationStaticInfo(str, f2, i2, str2, i3, i4, i5, i6, dishAttribute, variantIdentifier, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VariantVariationStaticInfo)) {
            return false;
        }
        VariantVariationStaticInfo variantVariationStaticInfo = (VariantVariationStaticInfo) obj;
        return Intrinsics.e(unknownFields(), variantVariationStaticInfo.unknownFields()) && Intrinsics.e(this.name, variantVariationStaticInfo.name) && this.price == variantVariationStaticInfo.price && this.default == variantVariationStaticInfo.default && Intrinsics.e(this.id, variantVariationStaticInfo.id) && this.in_stock == variantVariationStaticInfo.in_stock && this.is_veg == variantVariationStaticInfo.is_veg && this.is_enabled == variantVariationStaticInfo.is_enabled && this.is_selected == variantVariationStaticInfo.is_selected && Intrinsics.e(this.item_attribute, variantVariationStaticInfo.item_attribute) && Intrinsics.e(this.dependant_variation, variantVariationStaticInfo.dependant_variation);
    }

    public final int getDefault() {
        return this.default;
    }

    public final VariantIdentifier getDependant_variation() {
        return this.dependant_variation;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final int getIn_stock() {
        return this.in_stock;
    }

    public final DishAttribute getItem_attribute() {
        return this.item_attribute;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final float getPrice() {
        return this.price;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.is_selected, androidx.camera.camera2.internal.l.b(this.is_enabled, androidx.camera.camera2.internal.l.b(this.is_veg, androidx.camera.camera2.internal.l.b(this.in_stock, defpackage.w.b(androidx.camera.camera2.internal.l.b(this.default, androidx.appcompat.widget.a1.c(this.price, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.name), 37), 37), 37, this.id), 37), 37), 37), 37);
        DishAttribute dishAttribute = this.item_attribute;
        int iHashCode = (iB + (dishAttribute != null ? dishAttribute.hashCode() : 0)) * 37;
        VariantIdentifier variantIdentifier = this.dependant_variation;
        int iHashCode2 = iHashCode + (variantIdentifier != null ? variantIdentifier.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    /* JADX INFO: renamed from: is_enabled, reason: from getter */
    public final int getIs_enabled() {
        return this.is_enabled;
    }

    /* JADX INFO: renamed from: is_selected, reason: from getter */
    public final int getIs_selected() {
        return this.is_selected;
    }

    /* JADX INFO: renamed from: is_veg, reason: from getter */
    public final int getIs_veg() {
        return this.is_veg;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        com.google.android.gms.internal.ads.a.p("price=", this.price, arrayList);
        com.appsflyer.internal.k.q(this.default, "default=", arrayList);
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.appsflyer.internal.k.q(this.in_stock, "in_stock=", arrayList);
        com.appsflyer.internal.k.q(this.is_veg, "is_veg=", arrayList);
        com.appsflyer.internal.k.q(this.is_enabled, "is_enabled=", arrayList);
        com.appsflyer.internal.k.q(this.is_selected, "is_selected=", arrayList);
        DishAttribute dishAttribute = this.item_attribute;
        if (dishAttribute != null) {
            arrayList.add("item_attribute=" + dishAttribute);
        }
        VariantIdentifier variantIdentifier = this.dependant_variation;
        if (variantIdentifier != null) {
            arrayList.add("dependant_variation=" + variantIdentifier);
        }
        return CollectionsKt.b0(arrayList, ", ", "VariantVariationStaticInfo{", "}", null, 56);
    }

    public VariantVariationStaticInfo() {
        this(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, null, 0, 0, 0, 0, null, null, null, 2047, null);
    }

    public VariantVariationStaticInfo(@NotNull String str, float f2, int i2, @NotNull String str2, int i3, int i4, int i5, int i6, DishAttribute dishAttribute, VariantIdentifier variantIdentifier, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = str;
        this.price = f2;
        this.default = i2;
        this.id = str2;
        this.in_stock = i3;
        this.is_veg = i4;
        this.is_enabled = i5;
        this.is_selected = i6;
        this.item_attribute = dishAttribute;
        this.dependant_variation = variantIdentifier;
    }
}
