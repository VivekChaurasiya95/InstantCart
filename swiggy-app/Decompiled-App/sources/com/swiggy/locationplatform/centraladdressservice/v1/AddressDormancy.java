package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressDormancy;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ADDRESS_DORMANCY_INVALID", "ADDRESS_DORMANCY_VALID", "Unrecognized", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressDormancy$ADDRESS_DORMANCY_INVALID;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressDormancy$ADDRESS_DORMANCY_VALID;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressDormancy$Unrecognized;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class AddressDormancy implements WireEnum {

    @NotNull
    public static final ProtoAdapter<AddressDormancy> ADAPTER = new g(kotlin.jvm.internal.q.a(AddressDormancy.class), Syntax.PROTO_3, ADDRESS_DORMANCY_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26917a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressDormancy$ADDRESS_DORMANCY_INVALID;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressDormancy;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADDRESS_DORMANCY_INVALID extends AddressDormancy {

        @NotNull
        public static final ADDRESS_DORMANCY_INVALID INSTANCE = new ADDRESS_DORMANCY_INVALID();

        private ADDRESS_DORMANCY_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADDRESS_DORMANCY_INVALID);
        }

        public final int hashCode() {
            return -26658721;
        }

        public final String toString() {
            return "ADDRESS_DORMANCY_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressDormancy$ADDRESS_DORMANCY_VALID;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressDormancy;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADDRESS_DORMANCY_VALID extends AddressDormancy {

        @NotNull
        public static final ADDRESS_DORMANCY_VALID INSTANCE = new ADDRESS_DORMANCY_VALID();

        private ADDRESS_DORMANCY_VALID() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADDRESS_DORMANCY_VALID);
        }

        public final int hashCode() {
            return -614116252;
        }

        public final String toString() {
            return "ADDRESS_DORMANCY_VALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressDormancy$Unrecognized;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressDormancy;", "", "value", "<init>", "(I)V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends AddressDormancy {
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

        @Override // com.swiggy.locationplatform.centraladdressservice.v1.AddressDormancy, com.squareup.wire.WireEnum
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

    private AddressDormancy(int i2) {
        this.f26917a = i2;
    }

    @NotNull
    public static final AddressDormancy fromValue(int i2) {
        if (i2 != 0) {
            return i2 != 1 ? new Unrecognized(i2) : ADDRESS_DORMANCY_VALID.INSTANCE;
        }
        return ADDRESS_DORMANCY_INVALID.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26917a() {
        return this.f26917a;
    }

    public /* synthetic */ AddressDormancy(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
