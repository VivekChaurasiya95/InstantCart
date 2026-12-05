package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OrderStatus;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ORDER_STATUS_INVALID", "ORDER_STATUS_CONFIRMED", "ORDER_STATUS_IN_PROGRESS", "ORDER_STATUS_DELIVERED", "ORDER_STATUS_CANCELLED", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/OrderStatus$ORDER_STATUS_CANCELLED;", "Lcom/swiggy/gandalf/widgets/v2/OrderStatus$ORDER_STATUS_CONFIRMED;", "Lcom/swiggy/gandalf/widgets/v2/OrderStatus$ORDER_STATUS_DELIVERED;", "Lcom/swiggy/gandalf/widgets/v2/OrderStatus$ORDER_STATUS_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/OrderStatus$ORDER_STATUS_IN_PROGRESS;", "Lcom/swiggy/gandalf/widgets/v2/OrderStatus$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class OrderStatus implements WireEnum {

    @NotNull
    public static final ProtoAdapter<OrderStatus> ADAPTER = new ah(kotlin.jvm.internal.q.a(OrderStatus.class), Syntax.PROTO_3, ORDER_STATUS_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26773a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OrderStatus$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/OrderStatus;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static OrderStatus a(int i2) {
            if (i2 == 0) {
                return ORDER_STATUS_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return ORDER_STATUS_CONFIRMED.INSTANCE;
            }
            if (i2 == 2) {
                return ORDER_STATUS_IN_PROGRESS.INSTANCE;
            }
            if (i2 != 3) {
                return i2 != 4 ? new Unrecognized(i2) : ORDER_STATUS_CANCELLED.INSTANCE;
            }
            return ORDER_STATUS_DELIVERED.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OrderStatus$ORDER_STATUS_CANCELLED;", "Lcom/swiggy/gandalf/widgets/v2/OrderStatus;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ORDER_STATUS_CANCELLED extends OrderStatus {

        @NotNull
        public static final ORDER_STATUS_CANCELLED INSTANCE = new ORDER_STATUS_CANCELLED();

        private ORDER_STATUS_CANCELLED() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ORDER_STATUS_CANCELLED);
        }

        public final int hashCode() {
            return 212743270;
        }

        public final String toString() {
            return "ORDER_STATUS_CANCELLED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OrderStatus$ORDER_STATUS_CONFIRMED;", "Lcom/swiggy/gandalf/widgets/v2/OrderStatus;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ORDER_STATUS_CONFIRMED extends OrderStatus {

        @NotNull
        public static final ORDER_STATUS_CONFIRMED INSTANCE = new ORDER_STATUS_CONFIRMED();

        private ORDER_STATUS_CONFIRMED() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ORDER_STATUS_CONFIRMED);
        }

        public final int hashCode() {
            return -1067954572;
        }

        public final String toString() {
            return "ORDER_STATUS_CONFIRMED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OrderStatus$ORDER_STATUS_DELIVERED;", "Lcom/swiggy/gandalf/widgets/v2/OrderStatus;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ORDER_STATUS_DELIVERED extends OrderStatus {

        @NotNull
        public static final ORDER_STATUS_DELIVERED INSTANCE = new ORDER_STATUS_DELIVERED();

        private ORDER_STATUS_DELIVERED() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ORDER_STATUS_DELIVERED);
        }

        public final int hashCode() {
            return -506172519;
        }

        public final String toString() {
            return "ORDER_STATUS_DELIVERED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OrderStatus$ORDER_STATUS_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/OrderStatus;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ORDER_STATUS_INVALID extends OrderStatus {

        @NotNull
        public static final ORDER_STATUS_INVALID INSTANCE = new ORDER_STATUS_INVALID();

        private ORDER_STATUS_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ORDER_STATUS_INVALID);
        }

        public final int hashCode() {
            return 1342751308;
        }

        public final String toString() {
            return "ORDER_STATUS_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OrderStatus$ORDER_STATUS_IN_PROGRESS;", "Lcom/swiggy/gandalf/widgets/v2/OrderStatus;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ORDER_STATUS_IN_PROGRESS extends OrderStatus {

        @NotNull
        public static final ORDER_STATUS_IN_PROGRESS INSTANCE = new ORDER_STATUS_IN_PROGRESS();

        private ORDER_STATUS_IN_PROGRESS() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ORDER_STATUS_IN_PROGRESS);
        }

        public final int hashCode() {
            return 1385387516;
        }

        public final String toString() {
            return "ORDER_STATUS_IN_PROGRESS";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OrderStatus$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/OrderStatus;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends OrderStatus {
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

        @Override // com.swiggy.gandalf.widgets.v2.OrderStatus, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26664a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private OrderStatus(int i2) {
        this.f26773a = i2;
    }

    @NotNull
    public static final OrderStatus fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26664a() {
        return this.f26773a;
    }

    public /* synthetic */ OrderStatus(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
