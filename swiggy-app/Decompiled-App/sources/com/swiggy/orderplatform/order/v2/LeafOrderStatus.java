package com.swiggy.orderplatform.order.v2;

import androidx.camera.camera2.internal.l;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "LEAF_ORDER_STATUS_INVALID", "LEAF_ORDER_STATUS_CREATED", "LEAF_ORDER_STATUS_CONFIRMED", "LEAF_ORDER_STATUS_COMPLETED", "LEAF_ORDER_STATUS_FAILED", "LEAF_ORDER_STATUS_CANCELLED", "Unrecognized", "Companion", "Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus$LEAF_ORDER_STATUS_CANCELLED;", "Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus$LEAF_ORDER_STATUS_COMPLETED;", "Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus$LEAF_ORDER_STATUS_CONFIRMED;", "Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus$LEAF_ORDER_STATUS_CREATED;", "Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus$LEAF_ORDER_STATUS_FAILED;", "Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus$LEAF_ORDER_STATUS_INVALID;", "Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus$Unrecognized;", "order-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class LeafOrderStatus implements WireEnum {

    @NotNull
    public static final ProtoAdapter<LeafOrderStatus> ADAPTER = new a(q.a(LeafOrderStatus.class), Syntax.PROTO_3, LEAF_ORDER_STATUS_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27022a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "order-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static LeafOrderStatus a(int i2) {
            if (i2 == 0) {
                return LEAF_ORDER_STATUS_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return LEAF_ORDER_STATUS_CREATED.INSTANCE;
            }
            if (i2 == 2) {
                return LEAF_ORDER_STATUS_CONFIRMED.INSTANCE;
            }
            if (i2 == 3) {
                return LEAF_ORDER_STATUS_COMPLETED.INSTANCE;
            }
            if (i2 != 4) {
                return i2 != 5 ? new Unrecognized(i2) : LEAF_ORDER_STATUS_CANCELLED.INSTANCE;
            }
            return LEAF_ORDER_STATUS_FAILED.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus$LEAF_ORDER_STATUS_CANCELLED;", "Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus;", "<init>", "()V", "order-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class LEAF_ORDER_STATUS_CANCELLED extends LeafOrderStatus {

        @NotNull
        public static final LEAF_ORDER_STATUS_CANCELLED INSTANCE = new LEAF_ORDER_STATUS_CANCELLED();

        private LEAF_ORDER_STATUS_CANCELLED() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LEAF_ORDER_STATUS_CANCELLED);
        }

        public final int hashCode() {
            return -81644558;
        }

        public final String toString() {
            return "LEAF_ORDER_STATUS_CANCELLED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus$LEAF_ORDER_STATUS_COMPLETED;", "Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus;", "<init>", "()V", "order-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class LEAF_ORDER_STATUS_COMPLETED extends LeafOrderStatus {

        @NotNull
        public static final LEAF_ORDER_STATUS_COMPLETED INSTANCE = new LEAF_ORDER_STATUS_COMPLETED();

        private LEAF_ORDER_STATUS_COMPLETED() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LEAF_ORDER_STATUS_COMPLETED);
        }

        public final int hashCode() {
            return -1961164564;
        }

        public final String toString() {
            return "LEAF_ORDER_STATUS_COMPLETED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus$LEAF_ORDER_STATUS_CONFIRMED;", "Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus;", "<init>", "()V", "order-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class LEAF_ORDER_STATUS_CONFIRMED extends LeafOrderStatus {

        @NotNull
        public static final LEAF_ORDER_STATUS_CONFIRMED INSTANCE = new LEAF_ORDER_STATUS_CONFIRMED();

        private LEAF_ORDER_STATUS_CONFIRMED() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LEAF_ORDER_STATUS_CONFIRMED);
        }

        public final int hashCode() {
            return -1362342400;
        }

        public final String toString() {
            return "LEAF_ORDER_STATUS_CONFIRMED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus$LEAF_ORDER_STATUS_CREATED;", "Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus;", "<init>", "()V", "order-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class LEAF_ORDER_STATUS_CREATED extends LeafOrderStatus {

        @NotNull
        public static final LEAF_ORDER_STATUS_CREATED INSTANCE = new LEAF_ORDER_STATUS_CREATED();

        private LEAF_ORDER_STATUS_CREATED() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LEAF_ORDER_STATUS_CREATED);
        }

        public final int hashCode() {
            return 2127413705;
        }

        public final String toString() {
            return "LEAF_ORDER_STATUS_CREATED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus$LEAF_ORDER_STATUS_FAILED;", "Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus;", "<init>", "()V", "order-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class LEAF_ORDER_STATUS_FAILED extends LeafOrderStatus {

        @NotNull
        public static final LEAF_ORDER_STATUS_FAILED INSTANCE = new LEAF_ORDER_STATUS_FAILED();

        private LEAF_ORDER_STATUS_FAILED() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LEAF_ORDER_STATUS_FAILED);
        }

        public final int hashCode() {
            return 831679772;
        }

        public final String toString() {
            return "LEAF_ORDER_STATUS_FAILED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus$LEAF_ORDER_STATUS_INVALID;", "Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus;", "<init>", "()V", "order-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class LEAF_ORDER_STATUS_INVALID extends LeafOrderStatus {

        @NotNull
        public static final LEAF_ORDER_STATUS_INVALID INSTANCE = new LEAF_ORDER_STATUS_INVALID();

        private LEAF_ORDER_STATUS_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LEAF_ORDER_STATUS_INVALID);
        }

        public final int hashCode() {
            return -1236323112;
        }

        public final String toString() {
            return "LEAF_ORDER_STATUS_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus$Unrecognized;", "Lcom/swiggy/orderplatform/order/v2/LeafOrderStatus;", "", "value", "<init>", "(I)V", "order-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends LeafOrderStatus {
        public final int b;

        public Unrecognized(int i2) {
            super(i2, null);
            this.b = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
        }

        @Override // com.swiggy.orderplatform.order.v2.LeafOrderStatus, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26925a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private LeafOrderStatus(int i2) {
        this.f27022a = i2;
    }

    @NotNull
    public static final LeafOrderStatus fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26925a() {
        return this.f27022a;
    }

    public /* synthetic */ LeafOrderStatus(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
