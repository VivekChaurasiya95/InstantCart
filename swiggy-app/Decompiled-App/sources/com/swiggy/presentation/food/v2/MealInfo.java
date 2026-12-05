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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BK\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/swiggy/presentation/food/v2/MealInfo;", "Lcom/squareup/wire/Message;", "", "", "id", "", "Lcom/swiggy/presentation/food/v2/Dish;", "dishes", "", "price", "final_price", "Lcom/swiggy/presentation/food/v2/MastheadPresentation;", "masthead_presentation", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;FFLcom/swiggy/presentation/food/v2/MastheadPresentation;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "F", "getPrice", "()F", "getFinal_price", "Lcom/swiggy/presentation/food/v2/MastheadPresentation;", "getMasthead_presentation", "()Lcom/swiggy/presentation/food/v2/MastheadPresentation;", "Ljava/util/List;", "getDishes", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MealInfo extends Message {

    @NotNull
    public static final ProtoAdapter<MealInfo> ADAPTER = new u6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MealInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.MealInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/meal.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Dish#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 3)
    @NotNull
    private final List<Dish> dishes;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "finalPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 5)
    private final float final_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.MastheadPresentation#ADAPTER", jsonName = "mastheadPresentation", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 6)
    private final MastheadPresentation masthead_presentation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 4)
    private final float price;

    public MealInfo(String str, List list, float f2, float f3, MastheadPresentation mastheadPresentation, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? 0.0f : f2, (i2 & 8) != 0 ? 0.0f : f3, (i2 & 16) != 0 ? null : mastheadPresentation, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static MealInfo a(MealInfo mealInfo, List list, MastheadPresentation mastheadPresentation, ByteString byteString) {
        String str = mealInfo.id;
        float f2 = mealInfo.price;
        float f3 = mealInfo.final_price;
        mealInfo.getClass();
        return new MealInfo(str, list, f2, f3, mastheadPresentation, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MealInfo)) {
            return false;
        }
        MealInfo mealInfo = (MealInfo) obj;
        return Intrinsics.e(unknownFields(), mealInfo.unknownFields()) && Intrinsics.e(this.id, mealInfo.id) && Intrinsics.e(this.dishes, mealInfo.dishes) && this.price == mealInfo.price && this.final_price == mealInfo.final_price && Intrinsics.e(this.masthead_presentation, mealInfo.masthead_presentation);
    }

    @NotNull
    public final List<Dish> getDishes() {
        return this.dishes;
    }

    public final float getFinal_price() {
        return this.final_price;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final MastheadPresentation getMasthead_presentation() {
        return this.masthead_presentation;
    }

    public final float getPrice() {
        return this.price;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = androidx.appcompat.widget.a1.c(this.final_price, androidx.appcompat.widget.a1.c(this.price, androidx.camera.camera2.internal.l.d(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.dishes), 37), 37);
        MastheadPresentation mastheadPresentation = this.masthead_presentation;
        int iHashCode = iC + (mastheadPresentation != null ? mastheadPresentation.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        if (!this.dishes.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("dishes=", arrayList, this.dishes);
        }
        com.google.android.gms.internal.ads.a.p("price=", this.price, arrayList);
        com.google.android.gms.internal.ads.a.p("final_price=", this.final_price, arrayList);
        MastheadPresentation mastheadPresentation = this.masthead_presentation;
        if (mastheadPresentation != null) {
            arrayList.add("masthead_presentation=" + mastheadPresentation);
        }
        return CollectionsKt.b0(arrayList, ", ", "MealInfo{", "}", null, 56);
    }

    public MealInfo() {
        this(null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 63, null);
    }

    public MealInfo(@NotNull String str, @NotNull List<Dish> list, float f2, float f3, MastheadPresentation mastheadPresentation, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.price = f2;
        this.final_price = f3;
        this.masthead_presentation = mastheadPresentation;
        this.dishes = Internal.immutableCopyOf("dishes", list);
    }
}
