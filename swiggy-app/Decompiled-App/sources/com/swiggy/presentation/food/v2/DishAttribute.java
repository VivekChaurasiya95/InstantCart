package com.swiggy.presentation.food.v2;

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

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0087\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b'\u0010(R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishAttribute;", "Lcom/squareup/wire/Message;", "", "", "veg_classifier", "spice_level", "accompaniments", "portion_size", "allergen_info", "gravy_property", "bone_property", "Lcom/swiggy/presentation/food/v2/Quantity;", "quantity", "", "contains_seasonal_ingredient", "", "serves_how_many", "", "accompaniments_list", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/Quantity;ZILjava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getVeg_classifier", "()Ljava/lang/String;", "getSpice_level", "getAccompaniments", "getPortion_size", "getAllergen_info", "getGravy_property", "getBone_property", "Lcom/swiggy/presentation/food/v2/Quantity;", "getQuantity", "()Lcom/swiggy/presentation/food/v2/Quantity;", "Z", "getContains_seasonal_ingredient", "()Z", "I", "getServes_how_many", "()I", "Ljava/util/List;", "getAccompaniments_list", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DishAttribute extends Message {

    @NotNull
    public static final ProtoAdapter<DishAttribute> ADAPTER = new y2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DishAttribute.class), "type.googleapis.com/swiggy.presentation.food.v2.DishAttribute", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String accompaniments;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "accompanimentsList", label = WireField.Label.REPEATED, schemaIndex = 10, tag = 11)
    @NotNull
    private final List<String> accompaniments_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "allergenInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String allergen_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "boneProperty", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String bone_property;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "containsSeasonalIngredient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final boolean contains_seasonal_ingredient;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "gravyProperty", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String gravy_property;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "portionSize", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String portion_size;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Quantity#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Quantity quantity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "servesHowMany", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final int serves_how_many;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "spiceLevel", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String spice_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "vegClassifier", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String veg_classifier;

    public DishAttribute(String str, String str2, String str3, String str4, String str5, String str6, String str7, Quantity quantity, boolean z, int i2, List list, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? "" : str4, (i3 & 16) != 0 ? "" : str5, (i3 & 32) != 0 ? "" : str6, (i3 & 64) != 0 ? "" : str7, (i3 & 128) != 0 ? null : quantity, (i3 & 256) != 0 ? false : z, (i3 & 512) != 0 ? 0 : i2, (i3 & 1024) != 0 ? EmptyList.f87280a : list, (i3 & Barcode.FORMAT_PDF417) != 0 ? ByteString.f88811d : byteString);
    }

    public static DishAttribute a(DishAttribute dishAttribute, Quantity quantity, ByteString byteString) {
        String str = dishAttribute.veg_classifier;
        String str2 = dishAttribute.spice_level;
        String str3 = dishAttribute.accompaniments;
        String str4 = dishAttribute.portion_size;
        String str5 = dishAttribute.allergen_info;
        String str6 = dishAttribute.gravy_property;
        String str7 = dishAttribute.bone_property;
        boolean z = dishAttribute.contains_seasonal_ingredient;
        int i2 = dishAttribute.serves_how_many;
        List<String> list = dishAttribute.accompaniments_list;
        dishAttribute.getClass();
        return new DishAttribute(str, str2, str3, str4, str5, str6, str7, quantity, z, i2, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DishAttribute)) {
            return false;
        }
        DishAttribute dishAttribute = (DishAttribute) obj;
        return Intrinsics.e(unknownFields(), dishAttribute.unknownFields()) && Intrinsics.e(this.veg_classifier, dishAttribute.veg_classifier) && Intrinsics.e(this.spice_level, dishAttribute.spice_level) && Intrinsics.e(this.accompaniments, dishAttribute.accompaniments) && Intrinsics.e(this.portion_size, dishAttribute.portion_size) && Intrinsics.e(this.allergen_info, dishAttribute.allergen_info) && Intrinsics.e(this.gravy_property, dishAttribute.gravy_property) && Intrinsics.e(this.bone_property, dishAttribute.bone_property) && Intrinsics.e(this.quantity, dishAttribute.quantity) && this.contains_seasonal_ingredient == dishAttribute.contains_seasonal_ingredient && this.serves_how_many == dishAttribute.serves_how_many && Intrinsics.e(this.accompaniments_list, dishAttribute.accompaniments_list);
    }

    @NotNull
    public final String getAccompaniments() {
        return this.accompaniments;
    }

    @NotNull
    public final List<String> getAccompaniments_list() {
        return this.accompaniments_list;
    }

    @NotNull
    public final String getAllergen_info() {
        return this.allergen_info;
    }

    @NotNull
    public final String getBone_property() {
        return this.bone_property;
    }

    public final boolean getContains_seasonal_ingredient() {
        return this.contains_seasonal_ingredient;
    }

    @NotNull
    public final String getGravy_property() {
        return this.gravy_property;
    }

    @NotNull
    public final String getPortion_size() {
        return this.portion_size;
    }

    public final Quantity getQuantity() {
        return this.quantity;
    }

    public final int getServes_how_many() {
        return this.serves_how_many;
    }

    @NotNull
    public final String getSpice_level() {
        return this.spice_level;
    }

    @NotNull
    public final String getVeg_classifier() {
        return this.veg_classifier;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.veg_classifier), 37, this.spice_level), 37, this.accompaniments), 37, this.portion_size), 37, this.allergen_info), 37, this.gravy_property), 37, this.bone_property);
        Quantity quantity = this.quantity;
        int iHashCode = this.accompaniments_list.hashCode() + androidx.camera.camera2.internal.l.b(this.serves_how_many, defpackage.w.c((iB + (quantity != null ? quantity.hashCode() : 0)) * 37, 37, this.contains_seasonal_ingredient), 37);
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
        com.google.android.gms.internal.ads.a.v("veg_classifier=", Internal.sanitize(this.veg_classifier), arrayList);
        com.google.android.gms.internal.ads.a.v("spice_level=", Internal.sanitize(this.spice_level), arrayList);
        com.google.android.gms.internal.ads.a.v("accompaniments=", Internal.sanitize(this.accompaniments), arrayList);
        com.google.android.gms.internal.ads.a.v("portion_size=", Internal.sanitize(this.portion_size), arrayList);
        com.google.android.gms.internal.ads.a.v("allergen_info=", Internal.sanitize(this.allergen_info), arrayList);
        com.google.android.gms.internal.ads.a.v("gravy_property=", Internal.sanitize(this.gravy_property), arrayList);
        com.google.android.gms.internal.ads.a.v("bone_property=", Internal.sanitize(this.bone_property), arrayList);
        Quantity quantity = this.quantity;
        if (quantity != null) {
            arrayList.add("quantity=" + quantity);
        }
        com.appsflyer.internal.k.y("contains_seasonal_ingredient=", arrayList, this.contains_seasonal_ingredient);
        com.appsflyer.internal.k.q(this.serves_how_many, "serves_how_many=", arrayList);
        if (!this.accompaniments_list.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("accompaniments_list=", Internal.sanitize(this.accompaniments_list), arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "DishAttribute{", "}", null, 56);
    }

    public DishAttribute() {
        this(null, null, null, null, null, null, null, null, false, 0, null, null, 4095, null);
    }

    public DishAttribute(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, Quantity quantity, boolean z, int i2, @NotNull List<String> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.veg_classifier = str;
        this.spice_level = str2;
        this.accompaniments = str3;
        this.portion_size = str4;
        this.allergen_info = str5;
        this.gravy_property = str6;
        this.bone_property = str7;
        this.quantity = quantity;
        this.contains_seasonal_ingredient = z;
        this.serves_how_many = i2;
        this.accompaniments_list = Internal.immutableCopyOf("accompaniments_list", list);
    }
}
