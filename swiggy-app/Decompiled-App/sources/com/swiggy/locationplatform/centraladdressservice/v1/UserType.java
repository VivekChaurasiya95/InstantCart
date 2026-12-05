package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "USER_TYPE_INVALID", "USER_TYPE_DE", "USER_TYPE_CUSTOMER", "USER_TYPE_PARTNER", "USER_TYPE_OPS", "Unrecognized", "Companion", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType$USER_TYPE_CUSTOMER;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType$USER_TYPE_DE;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType$USER_TYPE_INVALID;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType$USER_TYPE_OPS;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType$USER_TYPE_PARTNER;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType$Unrecognized;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class UserType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<UserType> ADAPTER = new i1(kotlin.jvm.internal.q.a(UserType.class), Syntax.PROTO_3, USER_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26925a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static UserType a(int i2) {
            if (i2 == 0) {
                return USER_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return USER_TYPE_DE.INSTANCE;
            }
            if (i2 == 2) {
                return USER_TYPE_CUSTOMER.INSTANCE;
            }
            if (i2 != 3) {
                return i2 != 4 ? new Unrecognized(i2) : USER_TYPE_OPS.INSTANCE;
            }
            return USER_TYPE_PARTNER.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType$USER_TYPE_CUSTOMER;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class USER_TYPE_CUSTOMER extends UserType {

        @NotNull
        public static final USER_TYPE_CUSTOMER INSTANCE = new USER_TYPE_CUSTOMER();

        private USER_TYPE_CUSTOMER() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof USER_TYPE_CUSTOMER);
        }

        public final int hashCode() {
            return 604586614;
        }

        public final String toString() {
            return "USER_TYPE_CUSTOMER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType$USER_TYPE_DE;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class USER_TYPE_DE extends UserType {

        @NotNull
        public static final USER_TYPE_DE INSTANCE = new USER_TYPE_DE();

        private USER_TYPE_DE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof USER_TYPE_DE);
        }

        public final int hashCode() {
            return 291089689;
        }

        public final String toString() {
            return "USER_TYPE_DE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType$USER_TYPE_INVALID;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class USER_TYPE_INVALID extends UserType {

        @NotNull
        public static final USER_TYPE_INVALID INSTANCE = new USER_TYPE_INVALID();

        private USER_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof USER_TYPE_INVALID);
        }

        public final int hashCode() {
            return 1544091711;
        }

        public final String toString() {
            return "USER_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType$USER_TYPE_OPS;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class USER_TYPE_OPS extends UserType {

        @NotNull
        public static final USER_TYPE_OPS INSTANCE = new USER_TYPE_OPS();

        private USER_TYPE_OPS() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof USER_TYPE_OPS);
        }

        public final int hashCode() {
            return 433856762;
        }

        public final String toString() {
            return "USER_TYPE_OPS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType$USER_TYPE_PARTNER;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class USER_TYPE_PARTNER extends UserType {

        @NotNull
        public static final USER_TYPE_PARTNER INSTANCE = new USER_TYPE_PARTNER();

        private USER_TYPE_PARTNER() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof USER_TYPE_PARTNER);
        }

        public final int hashCode() {
            return -1208622320;
        }

        public final String toString() {
            return "USER_TYPE_PARTNER";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType$Unrecognized;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType;", "", "value", "<init>", "(I)V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends UserType {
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

        @Override // com.swiggy.locationplatform.centraladdressservice.v1.UserType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26928a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private UserType(int i2) {
        this.f26925a = i2;
    }

    @NotNull
    public static final UserType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26928a() {
        return this.f26925a;
    }

    public /* synthetic */ UserType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
