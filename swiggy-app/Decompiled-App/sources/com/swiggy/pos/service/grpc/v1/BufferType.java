package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/BufferType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "BUFFER_TYPE_INVALID", "BUFFER_TYPE_TIME_WINDOW", "BUFFER_TYPE_EXPLICIT", "Unrecognized", "Lcom/swiggy/pos/service/grpc/v1/BufferType$BUFFER_TYPE_EXPLICIT;", "Lcom/swiggy/pos/service/grpc/v1/BufferType$BUFFER_TYPE_INVALID;", "Lcom/swiggy/pos/service/grpc/v1/BufferType$BUFFER_TYPE_TIME_WINDOW;", "Lcom/swiggy/pos/service/grpc/v1/BufferType$Unrecognized;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class BufferType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<BufferType> ADAPTER = new i(kotlin.jvm.internal.q.a(BufferType.class), Syntax.PROTO_3, BUFFER_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27030a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/BufferType$BUFFER_TYPE_EXPLICIT;", "Lcom/swiggy/pos/service/grpc/v1/BufferType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUFFER_TYPE_EXPLICIT extends BufferType {

        @NotNull
        public static final BUFFER_TYPE_EXPLICIT INSTANCE = new BUFFER_TYPE_EXPLICIT();

        private BUFFER_TYPE_EXPLICIT() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUFFER_TYPE_EXPLICIT);
        }

        public final int hashCode() {
            return 1728506539;
        }

        public final String toString() {
            return "BUFFER_TYPE_EXPLICIT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/BufferType$BUFFER_TYPE_INVALID;", "Lcom/swiggy/pos/service/grpc/v1/BufferType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUFFER_TYPE_INVALID extends BufferType {

        @NotNull
        public static final BUFFER_TYPE_INVALID INSTANCE = new BUFFER_TYPE_INVALID();

        private BUFFER_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUFFER_TYPE_INVALID);
        }

        public final int hashCode() {
            return -693174656;
        }

        public final String toString() {
            return "BUFFER_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/BufferType$BUFFER_TYPE_TIME_WINDOW;", "Lcom/swiggy/pos/service/grpc/v1/BufferType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUFFER_TYPE_TIME_WINDOW extends BufferType {

        @NotNull
        public static final BUFFER_TYPE_TIME_WINDOW INSTANCE = new BUFFER_TYPE_TIME_WINDOW();

        private BUFFER_TYPE_TIME_WINDOW() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUFFER_TYPE_TIME_WINDOW);
        }

        public final int hashCode() {
            return -520997429;
        }

        public final String toString() {
            return "BUFFER_TYPE_TIME_WINDOW";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/BufferType$Unrecognized;", "Lcom/swiggy/pos/service/grpc/v1/BufferType;", "", "value", "<init>", "(I)V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends BufferType {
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

        @Override // com.swiggy.pos.service.grpc.v1.BufferType, com.squareup.wire.WireEnum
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

    private BufferType(int i2) {
        this.f27030a = i2;
    }

    @NotNull
    public static final BufferType fromValue(int i2) {
        if (i2 == 0) {
            return BUFFER_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : BUFFER_TYPE_EXPLICIT.INSTANCE;
        }
        return BUFFER_TYPE_TIME_WINDOW.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27031a() {
        return this.f27030a;
    }

    public /* synthetic */ BufferType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
