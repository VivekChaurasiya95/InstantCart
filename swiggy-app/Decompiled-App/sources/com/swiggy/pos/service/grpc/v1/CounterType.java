package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/CounterType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "COUNTER_TYPE_INVALID", "COUNTER_TYPE_PRE_CANCELLATION", "COUNTER_TYPE_PRE_CANCELLATION_CONFIRMATION", "Unrecognized", "Lcom/swiggy/pos/service/grpc/v1/CounterType$COUNTER_TYPE_INVALID;", "Lcom/swiggy/pos/service/grpc/v1/CounterType$COUNTER_TYPE_PRE_CANCELLATION;", "Lcom/swiggy/pos/service/grpc/v1/CounterType$COUNTER_TYPE_PRE_CANCELLATION_CONFIRMATION;", "Lcom/swiggy/pos/service/grpc/v1/CounterType$Unrecognized;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class CounterType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<CounterType> ADAPTER = new n(kotlin.jvm.internal.q.a(CounterType.class), Syntax.PROTO_3, COUNTER_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27032a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/CounterType$COUNTER_TYPE_INVALID;", "Lcom/swiggy/pos/service/grpc/v1/CounterType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class COUNTER_TYPE_INVALID extends CounterType {

        @NotNull
        public static final COUNTER_TYPE_INVALID INSTANCE = new COUNTER_TYPE_INVALID();

        private COUNTER_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof COUNTER_TYPE_INVALID);
        }

        public final int hashCode() {
            return -1150591600;
        }

        public final String toString() {
            return "COUNTER_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/CounterType$COUNTER_TYPE_PRE_CANCELLATION;", "Lcom/swiggy/pos/service/grpc/v1/CounterType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class COUNTER_TYPE_PRE_CANCELLATION extends CounterType {

        @NotNull
        public static final COUNTER_TYPE_PRE_CANCELLATION INSTANCE = new COUNTER_TYPE_PRE_CANCELLATION();

        private COUNTER_TYPE_PRE_CANCELLATION() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof COUNTER_TYPE_PRE_CANCELLATION);
        }

        public final int hashCode() {
            return 809587110;
        }

        public final String toString() {
            return "COUNTER_TYPE_PRE_CANCELLATION";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/CounterType$COUNTER_TYPE_PRE_CANCELLATION_CONFIRMATION;", "Lcom/swiggy/pos/service/grpc/v1/CounterType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class COUNTER_TYPE_PRE_CANCELLATION_CONFIRMATION extends CounterType {

        @NotNull
        public static final COUNTER_TYPE_PRE_CANCELLATION_CONFIRMATION INSTANCE = new COUNTER_TYPE_PRE_CANCELLATION_CONFIRMATION();

        private COUNTER_TYPE_PRE_CANCELLATION_CONFIRMATION() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof COUNTER_TYPE_PRE_CANCELLATION_CONFIRMATION);
        }

        public final int hashCode() {
            return 769124910;
        }

        public final String toString() {
            return "COUNTER_TYPE_PRE_CANCELLATION_CONFIRMATION";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/CounterType$Unrecognized;", "Lcom/swiggy/pos/service/grpc/v1/CounterType;", "", "value", "<init>", "(I)V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends CounterType {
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

        @Override // com.swiggy.pos.service.grpc.v1.CounterType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27032a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private CounterType(int i2) {
        this.f27032a = i2;
    }

    @NotNull
    public static final CounterType fromValue(int i2) {
        if (i2 == 0) {
            return COUNTER_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : COUNTER_TYPE_PRE_CANCELLATION_CONFIRMATION.INSTANCE;
        }
        return COUNTER_TYPE_PRE_CANCELLATION.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27032a() {
        return this.f27032a;
    }

    public /* synthetic */ CounterType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
