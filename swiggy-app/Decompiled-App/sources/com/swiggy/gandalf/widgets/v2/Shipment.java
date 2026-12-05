package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\t\u0010\u001bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Shipment;", "Lcom/squareup/wire/Message;", "", "", "order_id", EntityTileTextContainer.TITLE, in.swiggy.android.tejas.oldapi.models.tracknew.o.ORDER_STATE_MESSAGE_KEY, "ordered_items", "", "is_active_order", "", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTA;", "actions", "Lcom/swiggy/gandalf/widgets/v2/RatingInfo;", "food_rating", "delivery_rating", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lcom/swiggy/gandalf/widgets/v2/RatingInfo;Lcom/swiggy/gandalf/widgets/v2/RatingInfo;Lokio/ByteString;)V", "Ljava/lang/String;", "getOrder_id", "()Ljava/lang/String;", "getTitle", "getOrder_status", "getOrdered_items", "Z", "()Z", "Lcom/swiggy/gandalf/widgets/v2/RatingInfo;", "getFood_rating", "()Lcom/swiggy/gandalf/widgets/v2/RatingInfo;", "getDelivery_rating", "Ljava/util/List;", "getActions", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Shipment extends Message {

    @NotNull
    public static final ProtoAdapter<Shipment> ADAPTER = new pl(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Shipment.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Shipment", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/order_details.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PastOrderCTA#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<PastOrderCTA> actions;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RatingInfo#ADAPTER", jsonName = "deliveryRating", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final RatingInfo delivery_rating;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RatingInfo#ADAPTER", jsonName = "foodRating", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final RatingInfo food_rating;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isActiveOrder", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final boolean is_active_order;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String order_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderStatus", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String order_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderedItems", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String ordered_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    public Shipment(String str, String str2, String str3, String str4, boolean z, List list, RatingInfo ratingInfo, RatingInfo ratingInfo2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? EmptyList.f87280a : list, (i2 & 64) != 0 ? null : ratingInfo, (i2 & 128) != 0 ? null : ratingInfo2, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static Shipment a(Shipment shipment, List list, RatingInfo ratingInfo, RatingInfo ratingInfo2, ByteString byteString) {
        String str = shipment.order_id;
        String str2 = shipment.title;
        String str3 = shipment.order_status;
        String str4 = shipment.ordered_items;
        boolean z = shipment.is_active_order;
        shipment.getClass();
        return new Shipment(str, str2, str3, str4, z, list, ratingInfo, ratingInfo2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Shipment)) {
            return false;
        }
        Shipment shipment = (Shipment) obj;
        return Intrinsics.e(unknownFields(), shipment.unknownFields()) && Intrinsics.e(this.order_id, shipment.order_id) && Intrinsics.e(this.title, shipment.title) && Intrinsics.e(this.order_status, shipment.order_status) && Intrinsics.e(this.ordered_items, shipment.ordered_items) && this.is_active_order == shipment.is_active_order && Intrinsics.e(this.actions, shipment.actions) && Intrinsics.e(this.food_rating, shipment.food_rating) && Intrinsics.e(this.delivery_rating, shipment.delivery_rating);
    }

    @NotNull
    public final List<PastOrderCTA> getActions() {
        return this.actions;
    }

    public final RatingInfo getDelivery_rating() {
        return this.delivery_rating;
    }

    public final RatingInfo getFood_rating() {
        return this.food_rating;
    }

    @NotNull
    public final String getOrder_id() {
        return this.order_id;
    }

    @NotNull
    public final String getOrder_status() {
        return this.order_status;
    }

    @NotNull
    public final String getOrdered_items() {
        return this.ordered_items;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.order_id), 37, this.title), 37, this.order_status), 37, this.ordered_items), 37, this.is_active_order), 37, this.actions);
        RatingInfo ratingInfo = this.food_rating;
        int iHashCode = (iD + (ratingInfo != null ? ratingInfo.hashCode() : 0)) * 37;
        RatingInfo ratingInfo2 = this.delivery_rating;
        int iHashCode2 = iHashCode + (ratingInfo2 != null ? ratingInfo2.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    /* JADX INFO: renamed from: is_active_order, reason: from getter */
    public final boolean getIs_active_order() {
        return this.is_active_order;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("order_id=", Internal.sanitize(this.order_id), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("order_status=", Internal.sanitize(this.order_status), arrayList);
        com.google.android.gms.internal.ads.a.v("ordered_items=", Internal.sanitize(this.ordered_items), arrayList);
        com.appsflyer.internal.k.y("is_active_order=", arrayList, this.is_active_order);
        if (!this.actions.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("actions=", arrayList, this.actions);
        }
        RatingInfo ratingInfo = this.food_rating;
        if (ratingInfo != null) {
            arrayList.add("food_rating=" + ratingInfo);
        }
        RatingInfo ratingInfo2 = this.delivery_rating;
        if (ratingInfo2 != null) {
            arrayList.add("delivery_rating=" + ratingInfo2);
        }
        return CollectionsKt.b0(arrayList, ", ", "Shipment{", "}", null, 56);
    }

    public Shipment() {
        this(null, null, null, null, false, null, null, null, null, 511, null);
    }

    public Shipment(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, @NotNull List<PastOrderCTA> list, RatingInfo ratingInfo, RatingInfo ratingInfo2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.order_id = str;
        this.title = str2;
        this.order_status = str3;
        this.ordered_items = str4;
        this.is_active_order = z;
        this.food_rating = ratingInfo;
        this.delivery_rating = ratingInfo2;
        this.actions = Internal.immutableCopyOf("actions", list);
    }
}
