package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateMode;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "UPDATE_MODE_INVALID", "UPDATE_MODE_REPLACE", "UPDATE_MODE_PARTIAL", "Unrecognized", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateMode$UPDATE_MODE_INVALID;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateMode$UPDATE_MODE_PARTIAL;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateMode$UPDATE_MODE_REPLACE;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateMode$Unrecognized;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class UpdateMode implements WireEnum {

    @NotNull
    public static final ProtoAdapter<UpdateMode> ADAPTER = new e1(kotlin.jvm.internal.q.a(UpdateMode.class), Syntax.PROTO_3, UPDATE_MODE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26923a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateMode$UPDATE_MODE_INVALID;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateMode;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class UPDATE_MODE_INVALID extends UpdateMode {

        @NotNull
        public static final UPDATE_MODE_INVALID INSTANCE = new UPDATE_MODE_INVALID();

        private UPDATE_MODE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof UPDATE_MODE_INVALID);
        }

        public final int hashCode() {
            return -1951610479;
        }

        public final String toString() {
            return "UPDATE_MODE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateMode$UPDATE_MODE_PARTIAL;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateMode;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class UPDATE_MODE_PARTIAL extends UpdateMode {

        @NotNull
        public static final UPDATE_MODE_PARTIAL INSTANCE = new UPDATE_MODE_PARTIAL();

        private UPDATE_MODE_PARTIAL() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof UPDATE_MODE_PARTIAL);
        }

        public final int hashCode() {
            return -409362149;
        }

        public final String toString() {
            return "UPDATE_MODE_PARTIAL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateMode$UPDATE_MODE_REPLACE;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateMode;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class UPDATE_MODE_REPLACE extends UpdateMode {

        @NotNull
        public static final UPDATE_MODE_REPLACE INSTANCE = new UPDATE_MODE_REPLACE();

        private UPDATE_MODE_REPLACE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof UPDATE_MODE_REPLACE);
        }

        public final int hashCode() {
            return 1478068814;
        }

        public final String toString() {
            return "UPDATE_MODE_REPLACE";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateMode$Unrecognized;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateMode;", "", "value", "<init>", "(I)V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends UpdateMode {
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

        @Override // com.swiggy.locationplatform.centraladdressservice.v1.UpdateMode, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26917a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private UpdateMode(int i2) {
        this.f26923a = i2;
    }

    @NotNull
    public static final UpdateMode fromValue(int i2) {
        if (i2 == 0) {
            return UPDATE_MODE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : UPDATE_MODE_PARTIAL.INSTANCE;
        }
        return UPDATE_MODE_REPLACE.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26917a() {
        return this.f26923a;
    }

    public /* synthetic */ UpdateMode(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
