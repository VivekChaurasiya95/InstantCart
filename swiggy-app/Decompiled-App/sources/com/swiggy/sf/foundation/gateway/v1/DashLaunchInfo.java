package com.swiggy.sf.foundation.gateway.v1;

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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/DashLaunchInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/sf/foundation/gateway/v1/LastActiveOrder;", "last_active_order", "Lcom/swiggy/sf/foundation/gateway/v1/LastCompletedOrder;", "last_completed_order", "", "Lcom/swiggy/sf/foundation/gateway/v1/LastCompletedOrderForFeedback;", "last_completed_orders_v2", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/sf/foundation/gateway/v1/LastActiveOrder;Lcom/swiggy/sf/foundation/gateway/v1/LastCompletedOrder;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/sf/foundation/gateway/v1/LastActiveOrder;", "getLast_active_order", "()Lcom/swiggy/sf/foundation/gateway/v1/LastActiveOrder;", "Lcom/swiggy/sf/foundation/gateway/v1/LastCompletedOrder;", "getLast_completed_order", "()Lcom/swiggy/sf/foundation/gateway/v1/LastCompletedOrder;", "Ljava/util/List;", "getLast_completed_orders_v2", "()Ljava/util/List;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DashLaunchInfo extends Message {

    @NotNull
    public static final ProtoAdapter<DashLaunchInfo> ADAPTER = new e(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DashLaunchInfo.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.DashLaunchInfo", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/launch_response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.LastActiveOrder#ADAPTER", jsonName = "lastActiveOrder", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final LastActiveOrder last_active_order;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.LastCompletedOrder#ADAPTER", jsonName = "lastCompletedOrder", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final LastCompletedOrder last_completed_order;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.LastCompletedOrderForFeedback#ADAPTER", jsonName = "lastCompletedOrdersV2", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<LastCompletedOrderForFeedback> last_completed_orders_v2;

    public DashLaunchInfo(LastActiveOrder lastActiveOrder, LastCompletedOrder lastCompletedOrder, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : lastActiveOrder, (i2 & 2) != 0 ? null : lastCompletedOrder, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DashLaunchInfo)) {
            return false;
        }
        DashLaunchInfo dashLaunchInfo = (DashLaunchInfo) obj;
        return Intrinsics.e(unknownFields(), dashLaunchInfo.unknownFields()) && Intrinsics.e(this.last_active_order, dashLaunchInfo.last_active_order) && Intrinsics.e(this.last_completed_order, dashLaunchInfo.last_completed_order) && Intrinsics.e(this.last_completed_orders_v2, dashLaunchInfo.last_completed_orders_v2);
    }

    public final LastActiveOrder getLast_active_order() {
        return this.last_active_order;
    }

    public final LastCompletedOrder getLast_completed_order() {
        return this.last_completed_order;
    }

    @NotNull
    public final List<LastCompletedOrderForFeedback> getLast_completed_orders_v2() {
        return this.last_completed_orders_v2;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        LastActiveOrder lastActiveOrder = this.last_active_order;
        int iHashCode2 = (iHashCode + (lastActiveOrder != null ? lastActiveOrder.hashCode() : 0)) * 37;
        LastCompletedOrder lastCompletedOrder = this.last_completed_order;
        int iHashCode3 = this.last_completed_orders_v2.hashCode() + ((iHashCode2 + (lastCompletedOrder != null ? lastCompletedOrder.hashCode() : 0)) * 37);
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
        LastActiveOrder lastActiveOrder = this.last_active_order;
        if (lastActiveOrder != null) {
            arrayList.add("last_active_order=" + lastActiveOrder);
        }
        LastCompletedOrder lastCompletedOrder = this.last_completed_order;
        if (lastCompletedOrder != null) {
            arrayList.add("last_completed_order=" + lastCompletedOrder);
        }
        if (!this.last_completed_orders_v2.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("last_completed_orders_v2=", arrayList, this.last_completed_orders_v2);
        }
        return CollectionsKt.b0(arrayList, ", ", "DashLaunchInfo{", "}", null, 56);
    }

    public DashLaunchInfo(LastActiveOrder lastActiveOrder, LastCompletedOrder lastCompletedOrder, @NotNull List<LastCompletedOrderForFeedback> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.last_active_order = lastActiveOrder;
        this.last_completed_order = lastCompletedOrder;
        this.last_completed_orders_v2 = Internal.immutableCopyOf("last_completed_orders_v2", list);
    }

    public DashLaunchInfo() {
        this(null, null, null, null, 15, null);
    }
}
