package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "OPERATIONAL_STATUS_INVALID", "OPERATIONAL_STATUS_PERMANENTLY_DISABLED", "OPERATIONAL_STATUS_INACTIVE", "OPERATIONAL_STATUS_TEST", "OPERATIONAL_STATUS_ACTIVE", "Unrecognized", "Companion", "Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus$OPERATIONAL_STATUS_ACTIVE;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus$OPERATIONAL_STATUS_INACTIVE;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus$OPERATIONAL_STATUS_INVALID;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus$OPERATIONAL_STATUS_PERMANENTLY_DISABLED;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus$OPERATIONAL_STATUS_TEST;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus$Unrecognized;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class OperationalStatus implements WireEnum {

    @NotNull
    public static final ProtoAdapter<OperationalStatus> ADAPTER = new r0(kotlin.jvm.internal.q.a(OperationalStatus.class), Syntax.PROTO_3, OPERATIONAL_STATUS_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26922a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static OperationalStatus a(int i2) {
            if (i2 == 0) {
                return OPERATIONAL_STATUS_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return OPERATIONAL_STATUS_PERMANENTLY_DISABLED.INSTANCE;
            }
            if (i2 == 2) {
                return OPERATIONAL_STATUS_INACTIVE.INSTANCE;
            }
            if (i2 != 3) {
                return i2 != 4 ? new Unrecognized(i2) : OPERATIONAL_STATUS_ACTIVE.INSTANCE;
            }
            return OPERATIONAL_STATUS_TEST.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus$OPERATIONAL_STATUS_ACTIVE;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OPERATIONAL_STATUS_ACTIVE extends OperationalStatus {

        @NotNull
        public static final OPERATIONAL_STATUS_ACTIVE INSTANCE = new OPERATIONAL_STATUS_ACTIVE();

        private OPERATIONAL_STATUS_ACTIVE() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OPERATIONAL_STATUS_ACTIVE);
        }

        public final int hashCode() {
            return -953106214;
        }

        public final String toString() {
            return "OPERATIONAL_STATUS_ACTIVE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus$OPERATIONAL_STATUS_INACTIVE;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OPERATIONAL_STATUS_INACTIVE extends OperationalStatus {

        @NotNull
        public static final OPERATIONAL_STATUS_INACTIVE INSTANCE = new OPERATIONAL_STATUS_INACTIVE();

        private OPERATIONAL_STATUS_INACTIVE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OPERATIONAL_STATUS_INACTIVE);
        }

        public final int hashCode() {
            return 573601087;
        }

        public final String toString() {
            return "OPERATIONAL_STATUS_INACTIVE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus$OPERATIONAL_STATUS_INVALID;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OPERATIONAL_STATUS_INVALID extends OperationalStatus {

        @NotNull
        public static final OPERATIONAL_STATUS_INVALID INSTANCE = new OPERATIONAL_STATUS_INVALID();

        private OPERATIONAL_STATUS_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OPERATIONAL_STATUS_INVALID);
        }

        public final int hashCode() {
            return -654906749;
        }

        public final String toString() {
            return "OPERATIONAL_STATUS_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus$OPERATIONAL_STATUS_PERMANENTLY_DISABLED;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OPERATIONAL_STATUS_PERMANENTLY_DISABLED extends OperationalStatus {

        @NotNull
        public static final OPERATIONAL_STATUS_PERMANENTLY_DISABLED INSTANCE = new OPERATIONAL_STATUS_PERMANENTLY_DISABLED();

        private OPERATIONAL_STATUS_PERMANENTLY_DISABLED() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OPERATIONAL_STATUS_PERMANENTLY_DISABLED);
        }

        public final int hashCode() {
            return -1888935308;
        }

        public final String toString() {
            return "OPERATIONAL_STATUS_PERMANENTLY_DISABLED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus$OPERATIONAL_STATUS_TEST;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OPERATIONAL_STATUS_TEST extends OperationalStatus {

        @NotNull
        public static final OPERATIONAL_STATUS_TEST INSTANCE = new OPERATIONAL_STATUS_TEST();

        private OPERATIONAL_STATUS_TEST() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OPERATIONAL_STATUS_TEST);
        }

        public final int hashCode() {
            return 2042031974;
        }

        public final String toString() {
            return "OPERATIONAL_STATUS_TEST";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus$Unrecognized;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/OperationalStatus;", "", "value", "<init>", "(I)V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends OperationalStatus {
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

        @Override // com.swiggy.locationplatform.centraladdressservice.v1.OperationalStatus, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26922a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private OperationalStatus(int i2) {
        this.f26922a = i2;
    }

    @NotNull
    public static final OperationalStatus fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26922a() {
        return this.f26922a;
    }

    public /* synthetic */ OperationalStatus(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
