package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.analytics.FirebaseAnalytics;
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MealGroup;", "Lcom/squareup/wire/Message;", "", "", FirebaseAnalytics.Param.GROUP_ID, "", "Lcom/swiggy/gandalf/widgets/v2/OrderItem;", FirebaseAnalytics.Param.ITEMS, "Lokio/ByteString;", "unknownFields", "<init>", "(JLjava/util/List;Lokio/ByteString;)V", "J", "getGroup_id", "()J", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MealGroup extends Message {

    @NotNull
    public static final ProtoAdapter<MealGroup> ADAPTER = new ke(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MealGroup.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MealGroup", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/order_details.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "groupId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final long group_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.OrderItem#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<OrderItem> items;

    public MealGroup(long j2, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static MealGroup a(MealGroup mealGroup, List list, ByteString byteString) {
        long j2 = mealGroup.group_id;
        mealGroup.getClass();
        return new MealGroup(j2, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MealGroup)) {
            return false;
        }
        MealGroup mealGroup = (MealGroup) obj;
        return Intrinsics.e(unknownFields(), mealGroup.unknownFields()) && this.group_id == mealGroup.group_id && Intrinsics.e(this.items, mealGroup.items);
    }

    public final long getGroup_id() {
        return this.group_id;
    }

    @NotNull
    public final List<OrderItem> getItems() {
        return this.items;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.items.hashCode() + androidx.camera.camera2.internal.l.c(unknownFields().hashCode() * 37, 37, this.group_id);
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
        com.google.android.gms.internal.ads.a.o(this.group_id, "group_id=", arrayList);
        if (!this.items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("items=", arrayList, this.items);
        }
        return CollectionsKt.b0(arrayList, ", ", "MealGroup{", "}", null, 56);
    }

    public MealGroup(long j2, @NotNull List<OrderItem> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.group_id = j2;
        this.items = Internal.immutableCopyOf(FirebaseAnalytics.Param.ITEMS, list);
    }

    public MealGroup() {
        this(0L, null, null, 7, null);
    }
}
