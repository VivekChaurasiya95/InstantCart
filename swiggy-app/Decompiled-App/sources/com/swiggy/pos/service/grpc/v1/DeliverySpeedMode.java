package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/DeliverySpeedMode;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "DELIVERY_SPEED_MODE_INVALID", "DELIVERY_SPEED_MODE_FAST_MODE", "Unrecognized", "Lcom/swiggy/pos/service/grpc/v1/DeliverySpeedMode$DELIVERY_SPEED_MODE_FAST_MODE;", "Lcom/swiggy/pos/service/grpc/v1/DeliverySpeedMode$DELIVERY_SPEED_MODE_INVALID;", "Lcom/swiggy/pos/service/grpc/v1/DeliverySpeedMode$Unrecognized;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class DeliverySpeedMode implements WireEnum {

    @NotNull
    public static final ProtoAdapter<DeliverySpeedMode> ADAPTER = new r(kotlin.jvm.internal.q.a(DeliverySpeedMode.class), Syntax.PROTO_3, DELIVERY_SPEED_MODE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27033a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/DeliverySpeedMode$DELIVERY_SPEED_MODE_FAST_MODE;", "Lcom/swiggy/pos/service/grpc/v1/DeliverySpeedMode;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DELIVERY_SPEED_MODE_FAST_MODE extends DeliverySpeedMode {

        @NotNull
        public static final DELIVERY_SPEED_MODE_FAST_MODE INSTANCE = new DELIVERY_SPEED_MODE_FAST_MODE();

        private DELIVERY_SPEED_MODE_FAST_MODE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DELIVERY_SPEED_MODE_FAST_MODE);
        }

        public final int hashCode() {
            return -1709311342;
        }

        public final String toString() {
            return "DELIVERY_SPEED_MODE_FAST_MODE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/DeliverySpeedMode$DELIVERY_SPEED_MODE_INVALID;", "Lcom/swiggy/pos/service/grpc/v1/DeliverySpeedMode;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DELIVERY_SPEED_MODE_INVALID extends DeliverySpeedMode {

        @NotNull
        public static final DELIVERY_SPEED_MODE_INVALID INSTANCE = new DELIVERY_SPEED_MODE_INVALID();

        private DELIVERY_SPEED_MODE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DELIVERY_SPEED_MODE_INVALID);
        }

        public final int hashCode() {
            return 1399345091;
        }

        public final String toString() {
            return "DELIVERY_SPEED_MODE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/DeliverySpeedMode$Unrecognized;", "Lcom/swiggy/pos/service/grpc/v1/DeliverySpeedMode;", "", "value", "<init>", "(I)V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends DeliverySpeedMode {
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

        @Override // com.swiggy.pos.service.grpc.v1.DeliverySpeedMode, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27033a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private DeliverySpeedMode(int i2) {
        this.f27033a = i2;
    }

    @NotNull
    public static final DeliverySpeedMode fromValue(int i2) {
        if (i2 != 0) {
            return i2 != 1 ? new Unrecognized(i2) : DELIVERY_SPEED_MODE_FAST_MODE.INSTANCE;
        }
        return DELIVERY_SPEED_MODE_INVALID.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27033a() {
        return this.f27033a;
    }

    public /* synthetic */ DeliverySpeedMode(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
