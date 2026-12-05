package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ADDRESS_CATEGORY_INVALID", "ADDRESS_CATEGORY_HOME", "ADDRESS_CATEGORY_WORK", "ADDRESS_CATEGORY_OTHER", "ADDRESS_CATEGORY_FRIENDS_AND_FAMILY", "Unrecognized", "Companion", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory$ADDRESS_CATEGORY_FRIENDS_AND_FAMILY;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory$ADDRESS_CATEGORY_HOME;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory$ADDRESS_CATEGORY_INVALID;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory$ADDRESS_CATEGORY_OTHER;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory$ADDRESS_CATEGORY_WORK;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory$Unrecognized;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class AddressCategory implements WireEnum {

    @NotNull
    public static final ProtoAdapter<AddressCategory> ADAPTER = new d(kotlin.jvm.internal.q.a(AddressCategory.class), Syntax.PROTO_3, ADDRESS_CATEGORY_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26916a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory$ADDRESS_CATEGORY_FRIENDS_AND_FAMILY;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADDRESS_CATEGORY_FRIENDS_AND_FAMILY extends AddressCategory {

        @NotNull
        public static final ADDRESS_CATEGORY_FRIENDS_AND_FAMILY INSTANCE = new ADDRESS_CATEGORY_FRIENDS_AND_FAMILY();

        private ADDRESS_CATEGORY_FRIENDS_AND_FAMILY() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADDRESS_CATEGORY_FRIENDS_AND_FAMILY);
        }

        public final int hashCode() {
            return 654325710;
        }

        public final String toString() {
            return "ADDRESS_CATEGORY_FRIENDS_AND_FAMILY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory$ADDRESS_CATEGORY_HOME;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADDRESS_CATEGORY_HOME extends AddressCategory {

        @NotNull
        public static final ADDRESS_CATEGORY_HOME INSTANCE = new ADDRESS_CATEGORY_HOME();

        private ADDRESS_CATEGORY_HOME() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADDRESS_CATEGORY_HOME);
        }

        public final int hashCode() {
            return 1177847479;
        }

        public final String toString() {
            return "ADDRESS_CATEGORY_HOME";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory$ADDRESS_CATEGORY_INVALID;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADDRESS_CATEGORY_INVALID extends AddressCategory {

        @NotNull
        public static final ADDRESS_CATEGORY_INVALID INSTANCE = new ADDRESS_CATEGORY_INVALID();

        private ADDRESS_CATEGORY_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADDRESS_CATEGORY_INVALID);
        }

        public final int hashCode() {
            return 238580991;
        }

        public final String toString() {
            return "ADDRESS_CATEGORY_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory$ADDRESS_CATEGORY_OTHER;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADDRESS_CATEGORY_OTHER extends AddressCategory {

        @NotNull
        public static final ADDRESS_CATEGORY_OTHER INSTANCE = new ADDRESS_CATEGORY_OTHER();

        private ADDRESS_CATEGORY_OTHER() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADDRESS_CATEGORY_OTHER);
        }

        public final int hashCode() {
            return -2134824936;
        }

        public final String toString() {
            return "ADDRESS_CATEGORY_OTHER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory$ADDRESS_CATEGORY_WORK;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADDRESS_CATEGORY_WORK extends AddressCategory {

        @NotNull
        public static final ADDRESS_CATEGORY_WORK INSTANCE = new ADDRESS_CATEGORY_WORK();

        private ADDRESS_CATEGORY_WORK() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADDRESS_CATEGORY_WORK);
        }

        public final int hashCode() {
            return 1178294505;
        }

        public final String toString() {
            return "ADDRESS_CATEGORY_WORK";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static AddressCategory a(int i2) {
            if (i2 == 0) {
                return ADDRESS_CATEGORY_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return ADDRESS_CATEGORY_HOME.INSTANCE;
            }
            if (i2 == 2) {
                return ADDRESS_CATEGORY_WORK.INSTANCE;
            }
            if (i2 != 3) {
                return i2 != 4 ? new Unrecognized(i2) : ADDRESS_CATEGORY_FRIENDS_AND_FAMILY.INSTANCE;
            }
            return ADDRESS_CATEGORY_OTHER.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory$Unrecognized;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory;", "", "value", "<init>", "(I)V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends AddressCategory {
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

        @Override // com.swiggy.locationplatform.centraladdressservice.v1.AddressCategory, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26908a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private AddressCategory(int i2) {
        this.f26916a = i2;
    }

    @NotNull
    public static final AddressCategory fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26908a() {
        return this.f26916a;
    }

    public /* synthetic */ AddressCategory(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
