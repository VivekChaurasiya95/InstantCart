package com.swiggy.presentation.food.v2;

import com.google.type.Money;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BG\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/swiggy/presentation/food/v2/VariantPricing;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/VariantIdentifier;", "variations", "", "price", "Lcom/swiggy/presentation/food/v2/AddonCombination;", "addon_combinations", "Lcom/google/type/Money;", "final_price", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;FLjava/util/List;Lcom/google/type/Money;Lokio/ByteString;)V", "F", "getPrice", "()F", "Lcom/google/type/Money;", "getFinal_price", "()Lcom/google/type/Money;", "Ljava/util/List;", "getVariations", "()Ljava/util/List;", "getAddon_combinations", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VariantPricing extends Message {

    @NotNull
    public static final ProtoAdapter<VariantPricing> ADAPTER = new sd(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(VariantPricing.class), "type.googleapis.com/swiggy.presentation.food.v2.VariantPricing", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AddonCombination#ADAPTER", jsonName = "addonCombinations", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<AddonCombination> addon_combinations;

    @WireField(adapter = "com.google.type.Money#ADAPTER", jsonName = "finalPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Money final_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final float price;

    @WireField(adapter = "com.swiggy.presentation.food.v2.VariantIdentifier#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<VariantIdentifier> variations;

    public VariantPricing(List list, float f2, List list2, Money money, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 4) != 0 ? EmptyList.f87280a : list2, (i2 & 8) != 0 ? null : money, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static VariantPricing a(VariantPricing variantPricing, List list, List list2, Money money, ByteString byteString) {
        float f2 = variantPricing.price;
        variantPricing.getClass();
        return new VariantPricing(list, f2, list2, money, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VariantPricing)) {
            return false;
        }
        VariantPricing variantPricing = (VariantPricing) obj;
        return Intrinsics.e(unknownFields(), variantPricing.unknownFields()) && Intrinsics.e(this.variations, variantPricing.variations) && this.price == variantPricing.price && Intrinsics.e(this.addon_combinations, variantPricing.addon_combinations) && Intrinsics.e(this.final_price, variantPricing.final_price);
    }

    @NotNull
    public final List<AddonCombination> getAddon_combinations() {
        return this.addon_combinations;
    }

    public final Money getFinal_price() {
        return this.final_price;
    }

    public final float getPrice() {
        return this.price;
    }

    @NotNull
    public final List<VariantIdentifier> getVariations() {
        return this.variations;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(androidx.appcompat.widget.a1.c(this.price, androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.variations), 37), 37, this.addon_combinations);
        Money money = this.final_price;
        int iHashCode = iD + (money != null ? money.hashCode() : 0);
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
        if (!this.variations.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("variations=", arrayList, this.variations);
        }
        com.google.android.gms.internal.ads.a.p("price=", this.price, arrayList);
        if (!this.addon_combinations.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("addon_combinations=", arrayList, this.addon_combinations);
        }
        Money money = this.final_price;
        if (money != null) {
            com.google.android.gms.internal.ads.a.q("final_price=", money, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "VariantPricing{", "}", null, 56);
    }

    public VariantPricing(@NotNull List<VariantIdentifier> list, float f2, @NotNull List<AddonCombination> list2, Money money, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.price = f2;
        this.final_price = money;
        this.variations = Internal.immutableCopyOf("variations", list);
        this.addon_combinations = Internal.immutableCopyOf("addon_combinations", list2);
    }

    public VariantPricing() {
        this(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, 31, null);
    }
}
