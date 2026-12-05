package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/RatingMode;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "RATING_MODE_INVALID", "RATING_MODE_CONTACTLESS_DELIVERY", "RATING_MODE_REGULAR", "Unrecognized", "Lcom/swiggy/pos/service/grpc/v1/RatingMode$RATING_MODE_CONTACTLESS_DELIVERY;", "Lcom/swiggy/pos/service/grpc/v1/RatingMode$RATING_MODE_INVALID;", "Lcom/swiggy/pos/service/grpc/v1/RatingMode$RATING_MODE_REGULAR;", "Lcom/swiggy/pos/service/grpc/v1/RatingMode$Unrecognized;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class RatingMode implements WireEnum {

    @NotNull
    public static final ProtoAdapter<RatingMode> ADAPTER = new f0(kotlin.jvm.internal.q.a(RatingMode.class), Syntax.PROTO_3, RATING_MODE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27035a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/RatingMode$RATING_MODE_CONTACTLESS_DELIVERY;", "Lcom/swiggy/pos/service/grpc/v1/RatingMode;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RATING_MODE_CONTACTLESS_DELIVERY extends RatingMode {

        @NotNull
        public static final RATING_MODE_CONTACTLESS_DELIVERY INSTANCE = new RATING_MODE_CONTACTLESS_DELIVERY();

        private RATING_MODE_CONTACTLESS_DELIVERY() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RATING_MODE_CONTACTLESS_DELIVERY);
        }

        public final int hashCode() {
            return 623660447;
        }

        public final String toString() {
            return "RATING_MODE_CONTACTLESS_DELIVERY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/RatingMode$RATING_MODE_INVALID;", "Lcom/swiggy/pos/service/grpc/v1/RatingMode;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RATING_MODE_INVALID extends RatingMode {

        @NotNull
        public static final RATING_MODE_INVALID INSTANCE = new RATING_MODE_INVALID();

        private RATING_MODE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RATING_MODE_INVALID);
        }

        public final int hashCode() {
            return 1344398322;
        }

        public final String toString() {
            return "RATING_MODE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/RatingMode$RATING_MODE_REGULAR;", "Lcom/swiggy/pos/service/grpc/v1/RatingMode;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RATING_MODE_REGULAR extends RatingMode {

        @NotNull
        public static final RATING_MODE_REGULAR INSTANCE = new RATING_MODE_REGULAR();

        private RATING_MODE_REGULAR() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RATING_MODE_REGULAR);
        }

        public final int hashCode() {
            return 471077271;
        }

        public final String toString() {
            return "RATING_MODE_REGULAR";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/RatingMode$Unrecognized;", "Lcom/swiggy/pos/service/grpc/v1/RatingMode;", "", "value", "<init>", "(I)V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends RatingMode {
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

        @Override // com.swiggy.pos.service.grpc.v1.RatingMode, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27031a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private RatingMode(int i2) {
        this.f27035a = i2;
    }

    @NotNull
    public static final RatingMode fromValue(int i2) {
        if (i2 == 0) {
            return RATING_MODE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : RATING_MODE_REGULAR.INSTANCE;
        }
        return RATING_MODE_CONTACTLESS_DELIVERY.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27031a() {
        return this.f27035a;
    }

    public /* synthetic */ RatingMode(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
