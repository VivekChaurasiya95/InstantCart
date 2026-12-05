package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressAccuracy;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ADDRESS_ACCURACY_INVALID", "ADDRESS_ACCURACY_INACCURATE", "Unrecognized", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressAccuracy$ADDRESS_ACCURACY_INACCURATE;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressAccuracy$ADDRESS_ACCURACY_INVALID;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressAccuracy$Unrecognized;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class AddressAccuracy implements WireEnum {

    @NotNull
    public static final ProtoAdapter<AddressAccuracy> ADAPTER = new c(kotlin.jvm.internal.q.a(AddressAccuracy.class), Syntax.PROTO_3, ADDRESS_ACCURACY_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26915a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressAccuracy$ADDRESS_ACCURACY_INACCURATE;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressAccuracy;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADDRESS_ACCURACY_INACCURATE extends AddressAccuracy {

        @NotNull
        public static final ADDRESS_ACCURACY_INACCURATE INSTANCE = new ADDRESS_ACCURACY_INACCURATE();

        private ADDRESS_ACCURACY_INACCURATE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADDRESS_ACCURACY_INACCURATE);
        }

        public final int hashCode() {
            return 1152411025;
        }

        public final String toString() {
            return "ADDRESS_ACCURACY_INACCURATE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressAccuracy$ADDRESS_ACCURACY_INVALID;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressAccuracy;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADDRESS_ACCURACY_INVALID extends AddressAccuracy {

        @NotNull
        public static final ADDRESS_ACCURACY_INVALID INSTANCE = new ADDRESS_ACCURACY_INVALID();

        private ADDRESS_ACCURACY_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADDRESS_ACCURACY_INVALID);
        }

        public final int hashCode() {
            return -1034212769;
        }

        public final String toString() {
            return "ADDRESS_ACCURACY_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressAccuracy$Unrecognized;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressAccuracy;", "", "value", "<init>", "(I)V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends AddressAccuracy {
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

        @Override // com.swiggy.locationplatform.centraladdressservice.v1.AddressAccuracy, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26915a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private AddressAccuracy(int i2) {
        this.f26915a = i2;
    }

    @NotNull
    public static final AddressAccuracy fromValue(int i2) {
        if (i2 != 0) {
            return i2 != 1 ? new Unrecognized(i2) : ADDRESS_ACCURACY_INACCURATE.INSTANCE;
        }
        return ADDRESS_ACCURACY_INVALID.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26915a() {
        return this.f26915a;
    }

    public /* synthetic */ AddressAccuracy(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
