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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishPersonalizedMarker;", "Lcom/squareup/wire/Message;", "", "", "rating_text", "Lcom/swiggy/presentation/food/v2/OrderedCount;", "ordered_count", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/presentation/food/v2/OrderedCount;Lokio/ByteString;)V", "Ljava/lang/String;", "getRating_text", "()Ljava/lang/String;", "Lcom/swiggy/presentation/food/v2/OrderedCount;", "getOrdered_count", "()Lcom/swiggy/presentation/food/v2/OrderedCount;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DishPersonalizedMarker extends Message {

    @NotNull
    public static final ProtoAdapter<DishPersonalizedMarker> ADAPTER = new i3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DishPersonalizedMarker.class), "type.googleapis.com/swiggy.presentation.food.v2.DishPersonalizedMarker", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish_personalized_marker.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.OrderedCount#ADAPTER", jsonName = "orderedCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final OrderedCount ordered_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ratingText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String rating_text;

    public /* synthetic */ DishPersonalizedMarker(String str, OrderedCount orderedCount, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? OrderedCount.ORDERED_COUNT_INVALID.INSTANCE : orderedCount, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static DishPersonalizedMarker a(DishPersonalizedMarker dishPersonalizedMarker, ByteString byteString) {
        String str = dishPersonalizedMarker.rating_text;
        OrderedCount orderedCount = dishPersonalizedMarker.ordered_count;
        dishPersonalizedMarker.getClass();
        return new DishPersonalizedMarker(str, orderedCount, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DishPersonalizedMarker)) {
            return false;
        }
        DishPersonalizedMarker dishPersonalizedMarker = (DishPersonalizedMarker) obj;
        return Intrinsics.e(unknownFields(), dishPersonalizedMarker.unknownFields()) && Intrinsics.e(this.rating_text, dishPersonalizedMarker.rating_text) && Intrinsics.e(this.ordered_count, dishPersonalizedMarker.ordered_count);
    }

    @NotNull
    public final OrderedCount getOrdered_count() {
        return this.ordered_count;
    }

    @NotNull
    public final String getRating_text() {
        return this.rating_text;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.ordered_count.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.rating_text);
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
        com.google.android.gms.internal.ads.a.v("rating_text=", Internal.sanitize(this.rating_text), arrayList);
        arrayList.add("ordered_count=" + this.ordered_count);
        return CollectionsKt.b0(arrayList, ", ", "DishPersonalizedMarker{", "}", null, 56);
    }

    public DishPersonalizedMarker() {
        this(null, null, null, 7, null);
    }

    public DishPersonalizedMarker(@NotNull String str, @NotNull OrderedCount orderedCount, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.rating_text = str;
        this.ordered_count = orderedCount;
    }
}
