package com.swiggy.sand.frequency.frequencyservice.v1;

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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/sand/frequency/frequencyservice/v1/StatusCode;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "STATUS_CODE_INVALID", "STATUS_CODE_SUCCESS", "STATUS_CODE_FAILURE", "Unrecognized", "Lcom/swiggy/sand/frequency/frequencyservice/v1/StatusCode$STATUS_CODE_FAILURE;", "Lcom/swiggy/sand/frequency/frequencyservice/v1/StatusCode$STATUS_CODE_INVALID;", "Lcom/swiggy/sand/frequency/frequencyservice/v1/StatusCode$STATUS_CODE_SUCCESS;", "Lcom/swiggy/sand/frequency/frequencyservice/v1/StatusCode$Unrecognized;", "frequency-service-api"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class StatusCode implements WireEnum {

    @NotNull
    public static final ProtoAdapter<StatusCode> ADAPTER = new c(q.a(StatusCode.class), Syntax.PROTO_3, STATUS_CODE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27156a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/sand/frequency/frequencyservice/v1/StatusCode$STATUS_CODE_FAILURE;", "Lcom/swiggy/sand/frequency/frequencyservice/v1/StatusCode;", "<init>", "()V", "frequency-service-api"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class STATUS_CODE_FAILURE extends StatusCode {

        @NotNull
        public static final STATUS_CODE_FAILURE INSTANCE = new STATUS_CODE_FAILURE();

        private STATUS_CODE_FAILURE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof STATUS_CODE_FAILURE);
        }

        public final int hashCode() {
            return -1113897917;
        }

        public final String toString() {
            return "STATUS_CODE_FAILURE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/sand/frequency/frequencyservice/v1/StatusCode$STATUS_CODE_INVALID;", "Lcom/swiggy/sand/frequency/frequencyservice/v1/StatusCode;", "<init>", "()V", "frequency-service-api"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class STATUS_CODE_INVALID extends StatusCode {

        @NotNull
        public static final STATUS_CODE_INVALID INSTANCE = new STATUS_CODE_INVALID();

        private STATUS_CODE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof STATUS_CODE_INVALID);
        }

        public final int hashCode() {
            return 1932461232;
        }

        public final String toString() {
            return "STATUS_CODE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/sand/frequency/frequencyservice/v1/StatusCode$STATUS_CODE_SUCCESS;", "Lcom/swiggy/sand/frequency/frequencyservice/v1/StatusCode;", "<init>", "()V", "frequency-service-api"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class STATUS_CODE_SUCCESS extends StatusCode {

        @NotNull
        public static final STATUS_CODE_SUCCESS INSTANCE = new STATUS_CODE_SUCCESS();

        private STATUS_CODE_SUCCESS() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof STATUS_CODE_SUCCESS);
        }

        public final int hashCode() {
            return -1894493508;
        }

        public final String toString() {
            return "STATUS_CODE_SUCCESS";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/sand/frequency/frequencyservice/v1/StatusCode$Unrecognized;", "Lcom/swiggy/sand/frequency/frequencyservice/v1/StatusCode;", "", "value", "<init>", "(I)V", "frequency-service-api"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends StatusCode {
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

        @Override // com.swiggy.sand.frequency.frequencyservice.v1.StatusCode, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27152a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private StatusCode(int i2) {
        this.f27156a = i2;
    }

    @NotNull
    public static final StatusCode fromValue(int i2) {
        if (i2 == 0) {
            return STATUS_CODE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : STATUS_CODE_FAILURE.INSTANCE;
        }
        return STATUS_CODE_SUCCESS.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27152a() {
        return this.f27156a;
    }

    public /* synthetic */ StatusCode(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
