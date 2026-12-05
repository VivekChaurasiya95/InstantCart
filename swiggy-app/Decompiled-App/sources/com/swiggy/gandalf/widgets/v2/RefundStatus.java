package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RefundStatus;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "REFUND_STATUS_INVALID", "REFUND_STATUS_IN_PROGRESS", "REFUND_STATUS_COMPLETED", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/RefundStatus$REFUND_STATUS_COMPLETED;", "Lcom/swiggy/gandalf/widgets/v2/RefundStatus$REFUND_STATUS_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/RefundStatus$REFUND_STATUS_IN_PROGRESS;", "Lcom/swiggy/gandalf/widgets/v2/RefundStatus$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class RefundStatus implements WireEnum {

    @NotNull
    public static final ProtoAdapter<RefundStatus> ADAPTER = new uj(kotlin.jvm.internal.q.a(RefundStatus.class), Syntax.PROTO_3, REFUND_STATUS_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26786a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RefundStatus$REFUND_STATUS_COMPLETED;", "Lcom/swiggy/gandalf/widgets/v2/RefundStatus;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class REFUND_STATUS_COMPLETED extends RefundStatus {

        @NotNull
        public static final REFUND_STATUS_COMPLETED INSTANCE = new REFUND_STATUS_COMPLETED();

        private REFUND_STATUS_COMPLETED() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof REFUND_STATUS_COMPLETED);
        }

        public final int hashCode() {
            return -336127900;
        }

        public final String toString() {
            return "REFUND_STATUS_COMPLETED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RefundStatus$REFUND_STATUS_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/RefundStatus;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class REFUND_STATUS_INVALID extends RefundStatus {

        @NotNull
        public static final REFUND_STATUS_INVALID INSTANCE = new REFUND_STATUS_INVALID();

        private REFUND_STATUS_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof REFUND_STATUS_INVALID);
        }

        public final int hashCode() {
            return -1011168688;
        }

        public final String toString() {
            return "REFUND_STATUS_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RefundStatus$REFUND_STATUS_IN_PROGRESS;", "Lcom/swiggy/gandalf/widgets/v2/RefundStatus;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class REFUND_STATUS_IN_PROGRESS extends RefundStatus {

        @NotNull
        public static final REFUND_STATUS_IN_PROGRESS INSTANCE = new REFUND_STATUS_IN_PROGRESS();

        private REFUND_STATUS_IN_PROGRESS() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof REFUND_STATUS_IN_PROGRESS);
        }

        public final int hashCode() {
            return 238664704;
        }

        public final String toString() {
            return "REFUND_STATUS_IN_PROGRESS";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RefundStatus$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/RefundStatus;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends RefundStatus {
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

        @Override // com.swiggy.gandalf.widgets.v2.RefundStatus, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26742a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private RefundStatus(int i2) {
        this.f26786a = i2;
    }

    @NotNull
    public static final RefundStatus fromValue(int i2) {
        if (i2 == 0) {
            return REFUND_STATUS_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : REFUND_STATUS_COMPLETED.INSTANCE;
        }
        return REFUND_STATUS_IN_PROGRESS.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26742a() {
        return this.f26786a;
    }

    public /* synthetic */ RefundStatus(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
