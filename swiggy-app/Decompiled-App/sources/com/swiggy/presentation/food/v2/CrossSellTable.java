package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/CrossSellTable;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/CrossSellPerItem;", "cross_sell_per_item", "Lcom/swiggy/presentation/food/v2/CrossSellConstraints;", "cross_sell_constraints", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/CrossSellPerItem;Lcom/swiggy/presentation/food/v2/CrossSellConstraints;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/CrossSellPerItem;", "getCross_sell_per_item", "()Lcom/swiggy/presentation/food/v2/CrossSellPerItem;", "Lcom/swiggy/presentation/food/v2/CrossSellConstraints;", "getCross_sell_constraints", "()Lcom/swiggy/presentation/food/v2/CrossSellConstraints;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CrossSellTable extends Message {

    @NotNull
    public static final ProtoAdapter<CrossSellTable> ADAPTER = new t1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CrossSellTable.class), "type.googleapis.com/swiggy.presentation.food.v2.CrossSellTable", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/item_cross_sell.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CrossSellConstraints#ADAPTER", jsonName = "crossSellConstraints", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final CrossSellConstraints cross_sell_constraints;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CrossSellPerItem#ADAPTER", jsonName = "crossSellPerItem", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final CrossSellPerItem cross_sell_per_item;

    public /* synthetic */ CrossSellTable(CrossSellPerItem crossSellPerItem, CrossSellConstraints crossSellConstraints, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : crossSellPerItem, (i2 & 2) != 0 ? null : crossSellConstraints, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrossSellTable)) {
            return false;
        }
        CrossSellTable crossSellTable = (CrossSellTable) obj;
        return Intrinsics.e(unknownFields(), crossSellTable.unknownFields()) && Intrinsics.e(this.cross_sell_per_item, crossSellTable.cross_sell_per_item) && Intrinsics.e(this.cross_sell_constraints, crossSellTable.cross_sell_constraints);
    }

    public final CrossSellConstraints getCross_sell_constraints() {
        return this.cross_sell_constraints;
    }

    public final CrossSellPerItem getCross_sell_per_item() {
        return this.cross_sell_per_item;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        CrossSellPerItem crossSellPerItem = this.cross_sell_per_item;
        int iHashCode2 = (iHashCode + (crossSellPerItem != null ? crossSellPerItem.hashCode() : 0)) * 37;
        CrossSellConstraints crossSellConstraints = this.cross_sell_constraints;
        int iHashCode3 = iHashCode2 + (crossSellConstraints != null ? crossSellConstraints.hashCode() : 0);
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
        CrossSellPerItem crossSellPerItem = this.cross_sell_per_item;
        if (crossSellPerItem != null) {
            arrayList.add("cross_sell_per_item=" + crossSellPerItem);
        }
        CrossSellConstraints crossSellConstraints = this.cross_sell_constraints;
        if (crossSellConstraints != null) {
            arrayList.add("cross_sell_constraints=" + crossSellConstraints);
        }
        return CollectionsKt.b0(arrayList, ", ", "CrossSellTable{", "}", null, 56);
    }

    public CrossSellTable() {
        this(null, null, null, 7, null);
    }

    public CrossSellTable(CrossSellPerItem crossSellPerItem, CrossSellConstraints crossSellConstraints, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.cross_sell_per_item = crossSellPerItem;
        this.cross_sell_constraints = crossSellConstraints;
    }
}
