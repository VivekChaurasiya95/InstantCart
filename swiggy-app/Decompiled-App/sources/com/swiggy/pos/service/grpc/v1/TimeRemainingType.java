package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/TimeRemainingType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "TIME_REMAINING_TYPE_INVALID", "TIME_REMAINING_TYPE_SECONDS", "TIME_REMAINING_TYPE_MINUTES", "TIME_REMAINING_TYPE_HOUR", "Unrecognized", "Companion", "Lcom/swiggy/pos/service/grpc/v1/TimeRemainingType$TIME_REMAINING_TYPE_HOUR;", "Lcom/swiggy/pos/service/grpc/v1/TimeRemainingType$TIME_REMAINING_TYPE_INVALID;", "Lcom/swiggy/pos/service/grpc/v1/TimeRemainingType$TIME_REMAINING_TYPE_MINUTES;", "Lcom/swiggy/pos/service/grpc/v1/TimeRemainingType$TIME_REMAINING_TYPE_SECONDS;", "Lcom/swiggy/pos/service/grpc/v1/TimeRemainingType$Unrecognized;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class TimeRemainingType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<TimeRemainingType> ADAPTER = new k0(kotlin.jvm.internal.q.a(TimeRemainingType.class), Syntax.PROTO_3, TIME_REMAINING_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27037a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/TimeRemainingType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/pos/service/grpc/v1/TimeRemainingType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static TimeRemainingType a(int i2) {
            if (i2 == 0) {
                return TIME_REMAINING_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return TIME_REMAINING_TYPE_SECONDS.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : TIME_REMAINING_TYPE_HOUR.INSTANCE;
            }
            return TIME_REMAINING_TYPE_MINUTES.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/TimeRemainingType$TIME_REMAINING_TYPE_HOUR;", "Lcom/swiggy/pos/service/grpc/v1/TimeRemainingType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TIME_REMAINING_TYPE_HOUR extends TimeRemainingType {

        @NotNull
        public static final TIME_REMAINING_TYPE_HOUR INSTANCE = new TIME_REMAINING_TYPE_HOUR();

        private TIME_REMAINING_TYPE_HOUR() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TIME_REMAINING_TYPE_HOUR);
        }

        public final int hashCode() {
            return 1558751772;
        }

        public final String toString() {
            return "TIME_REMAINING_TYPE_HOUR";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/TimeRemainingType$TIME_REMAINING_TYPE_INVALID;", "Lcom/swiggy/pos/service/grpc/v1/TimeRemainingType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TIME_REMAINING_TYPE_INVALID extends TimeRemainingType {

        @NotNull
        public static final TIME_REMAINING_TYPE_INVALID INSTANCE = new TIME_REMAINING_TYPE_INVALID();

        private TIME_REMAINING_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TIME_REMAINING_TYPE_INVALID);
        }

        public final int hashCode() {
            return 447002271;
        }

        public final String toString() {
            return "TIME_REMAINING_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/TimeRemainingType$TIME_REMAINING_TYPE_MINUTES;", "Lcom/swiggy/pos/service/grpc/v1/TimeRemainingType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TIME_REMAINING_TYPE_MINUTES extends TimeRemainingType {

        @NotNull
        public static final TIME_REMAINING_TYPE_MINUTES INSTANCE = new TIME_REMAINING_TYPE_MINUTES();

        private TIME_REMAINING_TYPE_MINUTES() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TIME_REMAINING_TYPE_MINUTES);
        }

        public final int hashCode() {
            return -447880825;
        }

        public final String toString() {
            return "TIME_REMAINING_TYPE_MINUTES";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/TimeRemainingType$TIME_REMAINING_TYPE_SECONDS;", "Lcom/swiggy/pos/service/grpc/v1/TimeRemainingType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TIME_REMAINING_TYPE_SECONDS extends TimeRemainingType {

        @NotNull
        public static final TIME_REMAINING_TYPE_SECONDS INSTANCE = new TIME_REMAINING_TYPE_SECONDS();

        private TIME_REMAINING_TYPE_SECONDS() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TIME_REMAINING_TYPE_SECONDS);
        }

        public final int hashCode() {
            return 457314087;
        }

        public final String toString() {
            return "TIME_REMAINING_TYPE_SECONDS";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/TimeRemainingType$Unrecognized;", "Lcom/swiggy/pos/service/grpc/v1/TimeRemainingType;", "", "value", "<init>", "(I)V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends TimeRemainingType {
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

        @Override // com.swiggy.pos.service.grpc.v1.TimeRemainingType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27037a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private TimeRemainingType(int i2) {
        this.f27037a = i2;
    }

    @NotNull
    public static final TimeRemainingType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27037a() {
        return this.f27037a;
    }

    public /* synthetic */ TimeRemainingType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
