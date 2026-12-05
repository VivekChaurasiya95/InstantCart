package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000fR&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/CrossSellPerItem;", "Lcom/squareup/wire/Message;", "", "", "", "Lcom/swiggy/presentation/food/v2/RawCrossSellItems;", "cross_sell_map", "Lcom/swiggy/presentation/food/v2/EnrichedItem;", "enriched_items_map", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/Map;Ljava/util/Map;Lokio/ByteString;)V", "Ljava/util/Map;", "getCross_sell_map", "()Ljava/util/Map;", "getEnriched_items_map", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CrossSellPerItem extends Message {

    @NotNull
    public static final ProtoAdapter<CrossSellPerItem> ADAPTER = new s1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CrossSellPerItem.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RawCrossSellItems#ADAPTER", jsonName = "crossSellMap", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 0, tag = 1)
    @NotNull
    private final Map<String, RawCrossSellItems> cross_sell_map;

    @WireField(adapter = "com.swiggy.presentation.food.v2.EnrichedItem#ADAPTER", jsonName = "enrichedItemsMap", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 1, tag = 2)
    @NotNull
    private final Map<String, EnrichedItem> enriched_items_map;

    public /* synthetic */ CrossSellPerItem(Map map, Map map2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? kotlin.collections.p0.c() : map, (i2 & 2) != 0 ? kotlin.collections.p0.c() : map2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrossSellPerItem)) {
            return false;
        }
        CrossSellPerItem crossSellPerItem = (CrossSellPerItem) obj;
        return Intrinsics.e(unknownFields(), crossSellPerItem.unknownFields()) && Intrinsics.e(this.cross_sell_map, crossSellPerItem.cross_sell_map) && Intrinsics.e(this.enriched_items_map, crossSellPerItem.enriched_items_map);
    }

    @NotNull
    public final Map<String, RawCrossSellItems> getCross_sell_map() {
        return this.cross_sell_map;
    }

    @NotNull
    public final Map<String, EnrichedItem> getEnriched_items_map() {
        return this.enriched_items_map;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.enriched_items_map.hashCode() + androidx.activity.a.d(this.cross_sell_map, unknownFields().hashCode() * 37, 37);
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
        if (!this.cross_sell_map.isEmpty()) {
            com.swiggy.assure.v1.x0.A("cross_sell_map=", this.cross_sell_map, arrayList);
        }
        if (!this.enriched_items_map.isEmpty()) {
            com.swiggy.assure.v1.x0.A("enriched_items_map=", this.enriched_items_map, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "CrossSellPerItem{", "}", null, 56);
    }

    public CrossSellPerItem() {
        this(null, null, null, 7, null);
    }

    public CrossSellPerItem(@NotNull Map<String, RawCrossSellItems> map, @NotNull Map<String, EnrichedItem> map2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.cross_sell_map = Internal.immutableCopyOf("cross_sell_map", map);
        this.enriched_items_map = Internal.immutableCopyOf("enriched_items_map", map2);
    }
}
