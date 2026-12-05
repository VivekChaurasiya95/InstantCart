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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BY\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\t\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000e\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001f\u0010\u001e¨\u0006 "}, d2 = {"Lcom/swiggy/presentation/food/v2/DishCustomisation;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/VariantCombination;", "variants", "Lcom/swiggy/presentation/food/v2/AddonCombination;", "addons", "", "is_available", "", "veg_classifier", "", "total_price_in_paise", "quantity", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/util/List;ZLjava/lang/String;IILokio/ByteString;)V", "Z", "()Z", "Ljava/lang/String;", "getVeg_classifier", "()Ljava/lang/String;", "I", "getTotal_price_in_paise", "()I", "getQuantity", "Ljava/util/List;", "getVariants", "()Ljava/util/List;", "getAddons", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DishCustomisation extends Message {

    @NotNull
    public static final ProtoAdapter<DishCustomisation> ADAPTER = new b3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DishCustomisation.class), "type.googleapis.com/swiggy.presentation.food.v2.DishCustomisation", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AddonCombination#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<AddonCombination> addons;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isAvailable", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean is_available;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int quantity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "totalPriceInPaise", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int total_price_in_paise;

    @WireField(adapter = "com.swiggy.presentation.food.v2.VariantCombination#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<VariantCombination> variants;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "vegClassifier", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String veg_classifier;

    public DishCustomisation(List list, List list2, boolean z, String str, int i2, int i3, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? EmptyList.f87280a : list, (i4 & 2) != 0 ? EmptyList.f87280a : list2, (i4 & 4) != 0 ? false : z, (i4 & 8) != 0 ? "" : str, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? 0 : i3, (i4 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static DishCustomisation a(DishCustomisation dishCustomisation, List list, List list2, ByteString byteString) {
        boolean z = dishCustomisation.is_available;
        String str = dishCustomisation.veg_classifier;
        int i2 = dishCustomisation.total_price_in_paise;
        int i3 = dishCustomisation.quantity;
        dishCustomisation.getClass();
        return new DishCustomisation(list, list2, z, str, i2, i3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DishCustomisation)) {
            return false;
        }
        DishCustomisation dishCustomisation = (DishCustomisation) obj;
        return Intrinsics.e(unknownFields(), dishCustomisation.unknownFields()) && Intrinsics.e(this.variants, dishCustomisation.variants) && Intrinsics.e(this.addons, dishCustomisation.addons) && this.is_available == dishCustomisation.is_available && Intrinsics.e(this.veg_classifier, dishCustomisation.veg_classifier) && this.total_price_in_paise == dishCustomisation.total_price_in_paise && this.quantity == dishCustomisation.quantity;
    }

    @NotNull
    public final List<AddonCombination> getAddons() {
        return this.addons;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final int getTotal_price_in_paise() {
        return this.total_price_in_paise;
    }

    @NotNull
    public final List<VariantCombination> getVariants() {
        return this.variants;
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
        int iHashCode = Integer.hashCode(this.quantity) + androidx.camera.camera2.internal.l.b(this.total_price_in_paise, defpackage.w.b(defpackage.w.c(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.variants), 37, this.addons), 37, this.is_available), 37, this.veg_classifier), 37);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_available, reason: from getter */
    public final boolean getIs_available() {
        return this.is_available;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.variants.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("variants=", arrayList, this.variants);
        }
        if (!this.addons.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("addons=", arrayList, this.addons);
        }
        com.appsflyer.internal.k.y("is_available=", arrayList, this.is_available);
        com.google.android.gms.internal.ads.a.v("veg_classifier=", Internal.sanitize(this.veg_classifier), arrayList);
        com.appsflyer.internal.k.q(this.total_price_in_paise, "total_price_in_paise=", arrayList);
        com.appsflyer.internal.k.q(this.quantity, "quantity=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "DishCustomisation{", "}", null, 56);
    }

    public DishCustomisation(@NotNull List<VariantCombination> list, @NotNull List<AddonCombination> list2, boolean z, @NotNull String str, int i2, int i3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.is_available = z;
        this.veg_classifier = str;
        this.total_price_in_paise = i2;
        this.quantity = i3;
        this.variants = Internal.immutableCopyOf("variants", list);
        this.addons = Internal.immutableCopyOf("addons", list2);
    }

    public DishCustomisation() {
        this(null, null, false, null, 0, 0, null, 127, null);
    }
}
