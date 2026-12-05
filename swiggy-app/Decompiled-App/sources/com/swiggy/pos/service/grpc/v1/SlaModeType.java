package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/SlaModeType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "SLA_MODE_TYPE_INVALID", "SLA_MODE_TYPE_STANDARD", "SLA_MODE_TYPE_PRIORITY", "SLA_MODE_TYPE_NO_RUSH", "Unrecognized", "Companion", "Lcom/swiggy/pos/service/grpc/v1/SlaModeType$SLA_MODE_TYPE_INVALID;", "Lcom/swiggy/pos/service/grpc/v1/SlaModeType$SLA_MODE_TYPE_NO_RUSH;", "Lcom/swiggy/pos/service/grpc/v1/SlaModeType$SLA_MODE_TYPE_PRIORITY;", "Lcom/swiggy/pos/service/grpc/v1/SlaModeType$SLA_MODE_TYPE_STANDARD;", "Lcom/swiggy/pos/service/grpc/v1/SlaModeType$Unrecognized;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class SlaModeType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<SlaModeType> ADAPTER = new h0(kotlin.jvm.internal.q.a(SlaModeType.class), Syntax.PROTO_3, SLA_MODE_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27036a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/SlaModeType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/pos/service/grpc/v1/SlaModeType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static SlaModeType a(int i2) {
            if (i2 == 0) {
                return SLA_MODE_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return SLA_MODE_TYPE_STANDARD.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : SLA_MODE_TYPE_NO_RUSH.INSTANCE;
            }
            return SLA_MODE_TYPE_PRIORITY.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/SlaModeType$SLA_MODE_TYPE_INVALID;", "Lcom/swiggy/pos/service/grpc/v1/SlaModeType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SLA_MODE_TYPE_INVALID extends SlaModeType {

        @NotNull
        public static final SLA_MODE_TYPE_INVALID INSTANCE = new SLA_MODE_TYPE_INVALID();

        private SLA_MODE_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SLA_MODE_TYPE_INVALID);
        }

        public final int hashCode() {
            return 55283915;
        }

        public final String toString() {
            return "SLA_MODE_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/SlaModeType$SLA_MODE_TYPE_NO_RUSH;", "Lcom/swiggy/pos/service/grpc/v1/SlaModeType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SLA_MODE_TYPE_NO_RUSH extends SlaModeType {

        @NotNull
        public static final SLA_MODE_TYPE_NO_RUSH INSTANCE = new SLA_MODE_TYPE_NO_RUSH();

        private SLA_MODE_TYPE_NO_RUSH() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SLA_MODE_TYPE_NO_RUSH);
        }

        public final int hashCode() {
            return 235291274;
        }

        public final String toString() {
            return "SLA_MODE_TYPE_NO_RUSH";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/SlaModeType$SLA_MODE_TYPE_PRIORITY;", "Lcom/swiggy/pos/service/grpc/v1/SlaModeType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SLA_MODE_TYPE_PRIORITY extends SlaModeType {

        @NotNull
        public static final SLA_MODE_TYPE_PRIORITY INSTANCE = new SLA_MODE_TYPE_PRIORITY();

        private SLA_MODE_TYPE_PRIORITY() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SLA_MODE_TYPE_PRIORITY);
        }

        public final int hashCode() {
            return -75451088;
        }

        public final String toString() {
            return "SLA_MODE_TYPE_PRIORITY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/SlaModeType$SLA_MODE_TYPE_STANDARD;", "Lcom/swiggy/pos/service/grpc/v1/SlaModeType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SLA_MODE_TYPE_STANDARD extends SlaModeType {

        @NotNull
        public static final SLA_MODE_TYPE_STANDARD INSTANCE = new SLA_MODE_TYPE_STANDARD();

        private SLA_MODE_TYPE_STANDARD() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SLA_MODE_TYPE_STANDARD);
        }

        public final int hashCode() {
            return -1892328887;
        }

        public final String toString() {
            return "SLA_MODE_TYPE_STANDARD";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/SlaModeType$Unrecognized;", "Lcom/swiggy/pos/service/grpc/v1/SlaModeType;", "", "value", "<init>", "(I)V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends SlaModeType {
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

        @Override // com.swiggy.pos.service.grpc.v1.SlaModeType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27036a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private SlaModeType(int i2) {
        this.f27036a = i2;
    }

    @NotNull
    public static final SlaModeType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27036a() {
        return this.f27036a;
    }

    public /* synthetic */ SlaModeType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
