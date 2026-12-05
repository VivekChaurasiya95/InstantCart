package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.im.v1.Item;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/swiggy/presentation/food/v2/ProductInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/Dish;", "dish", "Lcom/swiggy/im/v1/Item;", "mart_item", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "secondary_cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/Dish;Lcom/swiggy/im/v1/Item;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Cta;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/Dish;", "getDish", "()Lcom/swiggy/presentation/food/v2/Dish;", "Lcom/swiggy/im/v1/Item;", "getMart_item", "()Lcom/swiggy/im/v1/Item;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getSecondary_cta", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ProductInfo extends Message {

    @NotNull
    public static final ProtoAdapter<ProductInfo> ADAPTER = new b9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ProductInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.ProductInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/product_item_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Dish#ADAPTER", oneofName = "product_item", schemaIndex = 0, tag = 1)
    private final Dish dish;

    @WireField(adapter = "com.swiggy.im.v1.Item#ADAPTER", jsonName = "martItem", oneofName = "product_item", schemaIndex = 1, tag = 2)
    private final Item mart_item;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "secondaryCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Cta secondary_cta;

    public /* synthetic */ ProductInfo(Dish dish, Item item, Cta cta, Cta cta2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : dish, (i2 & 2) != 0 ? null : item, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? null : cta2, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ProductInfo)) {
            return false;
        }
        ProductInfo productInfo = (ProductInfo) obj;
        return Intrinsics.e(unknownFields(), productInfo.unknownFields()) && Intrinsics.e(this.dish, productInfo.dish) && Intrinsics.e(this.mart_item, productInfo.mart_item) && Intrinsics.e(this.cta, productInfo.cta) && Intrinsics.e(this.secondary_cta, productInfo.secondary_cta);
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final Dish getDish() {
        return this.dish;
    }

    public final Item getMart_item() {
        return this.mart_item;
    }

    public final Cta getSecondary_cta() {
        return this.secondary_cta;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Dish dish = this.dish;
        int iHashCode2 = (iHashCode + (dish != null ? dish.hashCode() : 0)) * 37;
        Item item = this.mart_item;
        int iHashCode3 = (iHashCode2 + (item != null ? item.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode4 = (iHashCode3 + (cta != null ? cta.hashCode() : 0)) * 37;
        Cta cta2 = this.secondary_cta;
        int iHashCode5 = iHashCode4 + (cta2 != null ? cta2.hashCode() : 0);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Dish dish = this.dish;
        if (dish != null) {
            arrayList.add("dish=" + dish);
        }
        Item item = this.mart_item;
        if (item != null) {
            arrayList.add("mart_item=" + item);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        Cta cta2 = this.secondary_cta;
        if (cta2 != null) {
            com.appsflyer.internal.k.u("secondary_cta=", cta2, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "ProductInfo{", "}", null, 56);
    }

    public ProductInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public ProductInfo(Dish dish, Item item, Cta cta, Cta cta2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.dish = dish;
        this.mart_item = item;
        this.cta = cta;
        this.secondary_cta = cta2;
        if (Internal.countNonNull(dish, item) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of dish, mart_item may be non-null");
        throw null;
    }
}
