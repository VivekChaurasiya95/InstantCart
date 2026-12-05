package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ReorderCTAMeta;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/OrderItem;", "order_items", "Lcom/swiggy/gandalf/widgets/v2/MealItem;", "meal_items", "", "restaurant_cover_image_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getRestaurant_cover_image_id", "()Ljava/lang/String;", "Ljava/util/List;", "getOrder_items", "()Ljava/util/List;", "getMeal_items", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ReorderCTAMeta extends Message {

    @NotNull
    public static final ProtoAdapter<ReorderCTAMeta> ADAPTER = new ek(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ReorderCTAMeta.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ReorderCTAMeta", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/order_details.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MealItem#ADAPTER", jsonName = "mealItems", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<MealItem> meal_items;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.OrderItem#ADAPTER", jsonName = "orderItems", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<OrderItem> order_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "restaurantCoverImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String restaurant_cover_image_id;

    public ReorderCTAMeta(List list, List list2, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? EmptyList.f87280a : list2, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static ReorderCTAMeta a(ReorderCTAMeta reorderCTAMeta, List list, List list2, ByteString byteString) {
        String str = reorderCTAMeta.restaurant_cover_image_id;
        reorderCTAMeta.getClass();
        return new ReorderCTAMeta(list, list2, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReorderCTAMeta)) {
            return false;
        }
        ReorderCTAMeta reorderCTAMeta = (ReorderCTAMeta) obj;
        return Intrinsics.e(unknownFields(), reorderCTAMeta.unknownFields()) && Intrinsics.e(this.order_items, reorderCTAMeta.order_items) && Intrinsics.e(this.meal_items, reorderCTAMeta.meal_items) && Intrinsics.e(this.restaurant_cover_image_id, reorderCTAMeta.restaurant_cover_image_id);
    }

    @NotNull
    public final List<MealItem> getMeal_items() {
        return this.meal_items;
    }

    @NotNull
    public final List<OrderItem> getOrder_items() {
        return this.order_items;
    }

    @NotNull
    public final String getRestaurant_cover_image_id() {
        return this.restaurant_cover_image_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.restaurant_cover_image_id.hashCode() + androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.order_items), 37, this.meal_items);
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
        if (!this.order_items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("order_items=", arrayList, this.order_items);
        }
        if (!this.meal_items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("meal_items=", arrayList, this.meal_items);
        }
        com.google.android.gms.internal.ads.a.v("restaurant_cover_image_id=", Internal.sanitize(this.restaurant_cover_image_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ReorderCTAMeta{", "}", null, 56);
    }

    public ReorderCTAMeta(@NotNull List<OrderItem> list, @NotNull List<MealItem> list2, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.restaurant_cover_image_id = str;
        this.order_items = Internal.immutableCopyOf("order_items", list);
        this.meal_items = Internal.immutableCopyOf("meal_items", list2);
    }

    public ReorderCTAMeta() {
        this(null, null, null, null, 15, null);
    }
}
