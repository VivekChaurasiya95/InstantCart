package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bw\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016R\u001a\u0010\u000e\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b \u0010!R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b\"\u0010!¨\u0006#"}, d2 = {"Lcom/swiggy/presentation/food/v2/ComboEntity;", "Lcom/squareup/wire/Message;", "", "", "name", "id", "veg_classifier", "", "Lcom/swiggy/presentation/food/v2/Dish;", "combo_items", "", "price", "final_price", "saving_text", "potential_discounted_price", "menu_filter_ids", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;FFLjava/lang/String;FLjava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "getId", "getVeg_classifier", "F", "getPrice", "()F", "getFinal_price", "getSaving_text", "getPotential_discounted_price", "Ljava/util/List;", "getCombo_items", "()Ljava/util/List;", "getMenu_filter_ids", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ComboEntity extends Message {

    @NotNull
    public static final ProtoAdapter<ComboEntity> ADAPTER = new e1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ComboEntity.class), "type.googleapis.com/swiggy.presentation.food.v2.ComboEntity", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/combo.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Dish#ADAPTER", jsonName = "comboItems", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<Dish> combo_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "finalPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final float final_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "menuFilterIds", label = WireField.Label.REPEATED, schemaIndex = 8, tag = 9)
    @NotNull
    private final List<String> menu_filter_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "potentialDiscountedPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final float potential_discounted_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final float price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "savingText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String saving_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "vegClassifier", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String veg_classifier;

    public ComboEntity(String str, String str2, String str3, List list, float f2, float f3, String str4, float f4, List list2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? EmptyList.f87280a : list, (i2 & 16) != 0 ? 0.0f : f2, (i2 & 32) != 0 ? 0.0f : f3, (i2 & 64) != 0 ? "" : str4, (i2 & 128) != 0 ? 0.0f : f4, (i2 & 256) != 0 ? EmptyList.f87280a : list2, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static ComboEntity a(ComboEntity comboEntity, List list, ByteString byteString) {
        String str = comboEntity.name;
        String str2 = comboEntity.id;
        String str3 = comboEntity.veg_classifier;
        float f2 = comboEntity.price;
        float f3 = comboEntity.final_price;
        String str4 = comboEntity.saving_text;
        float f4 = comboEntity.potential_discounted_price;
        List<String> list2 = comboEntity.menu_filter_ids;
        comboEntity.getClass();
        return new ComboEntity(str, str2, str3, list, f2, f3, str4, f4, list2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ComboEntity)) {
            return false;
        }
        ComboEntity comboEntity = (ComboEntity) obj;
        return Intrinsics.e(unknownFields(), comboEntity.unknownFields()) && Intrinsics.e(this.name, comboEntity.name) && Intrinsics.e(this.id, comboEntity.id) && Intrinsics.e(this.veg_classifier, comboEntity.veg_classifier) && Intrinsics.e(this.combo_items, comboEntity.combo_items) && this.price == comboEntity.price && this.final_price == comboEntity.final_price && Intrinsics.e(this.saving_text, comboEntity.saving_text) && this.potential_discounted_price == comboEntity.potential_discounted_price && Intrinsics.e(this.menu_filter_ids, comboEntity.menu_filter_ids);
    }

    @NotNull
    public final List<Dish> getCombo_items() {
        return this.combo_items;
    }

    public final float getFinal_price() {
        return this.final_price;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<String> getMenu_filter_ids() {
        return this.menu_filter_ids;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final float getPotential_discounted_price() {
        return this.potential_discounted_price;
    }

    public final float getPrice() {
        return this.price;
    }

    @NotNull
    public final String getSaving_text() {
        return this.saving_text;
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
        int iHashCode = this.menu_filter_ids.hashCode() + androidx.appcompat.widget.a1.c(this.potential_discounted_price, defpackage.w.b(androidx.appcompat.widget.a1.c(this.final_price, androidx.appcompat.widget.a1.c(this.price, androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.name), 37, this.id), 37, this.veg_classifier), 37, this.combo_items), 37), 37), 37, this.saving_text), 37);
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
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("veg_classifier=", Internal.sanitize(this.veg_classifier), arrayList);
        if (!this.combo_items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("combo_items=", arrayList, this.combo_items);
        }
        com.google.android.gms.internal.ads.a.p("price=", this.price, arrayList);
        com.google.android.gms.internal.ads.a.p("final_price=", this.final_price, arrayList);
        com.google.android.gms.internal.ads.a.v("saving_text=", Internal.sanitize(this.saving_text), arrayList);
        com.google.android.gms.internal.ads.a.p("potential_discounted_price=", this.potential_discounted_price, arrayList);
        if (!this.menu_filter_ids.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("menu_filter_ids=", Internal.sanitize(this.menu_filter_ids), arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "ComboEntity{", "}", null, 56);
    }

    public ComboEntity() {
        this(null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 1023, null);
    }

    public ComboEntity(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<Dish> list, float f2, float f3, @NotNull String str4, float f4, @NotNull List<String> list2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = str;
        this.id = str2;
        this.veg_classifier = str3;
        this.price = f2;
        this.final_price = f3;
        this.saving_text = str4;
        this.potential_discounted_price = f4;
        this.combo_items = Internal.immutableCopyOf("combo_items", list);
        this.menu_filter_ids = Internal.immutableCopyOf("menu_filter_ids", list2);
    }
}
