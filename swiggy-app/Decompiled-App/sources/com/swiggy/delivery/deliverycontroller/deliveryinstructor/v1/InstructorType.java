package com.swiggy.delivery.deliverycontroller.deliveryinstructor.v1;

import androidx.camera.camera2.internal.l;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "INSTRUCTOR_TYPE_INVALID", "INSTRUCTOR_TYPE_CUSTOMER", "INSTRUCTOR_TYPE_STORE", "INSTRUCTOR_TYPE_RESTAURANT", "INSTRUCTOR_TYPE_SWIGGY_WAREHOUSE", "INSTRUCTOR_TYPE_SWIGGY_INTERNAL_SYSTEM", "Unrecognized", "Companion", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType$INSTRUCTOR_TYPE_CUSTOMER;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType$INSTRUCTOR_TYPE_INVALID;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType$INSTRUCTOR_TYPE_RESTAURANT;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType$INSTRUCTOR_TYPE_STORE;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType$INSTRUCTOR_TYPE_SWIGGY_INTERNAL_SYSTEM;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType$INSTRUCTOR_TYPE_SWIGGY_WAREHOUSE;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType$Unrecognized;", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class InstructorType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<InstructorType> ADAPTER = new d(q.a(InstructorType.class), Syntax.PROTO_3, INSTRUCTOR_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26655a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static InstructorType a(int i2) {
            if (i2 == 0) {
                return INSTRUCTOR_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return INSTRUCTOR_TYPE_CUSTOMER.INSTANCE;
            }
            if (i2 == 2) {
                return INSTRUCTOR_TYPE_STORE.INSTANCE;
            }
            if (i2 == 3) {
                return INSTRUCTOR_TYPE_RESTAURANT.INSTANCE;
            }
            if (i2 != 4) {
                return i2 != 5 ? new Unrecognized(i2) : INSTRUCTOR_TYPE_SWIGGY_INTERNAL_SYSTEM.INSTANCE;
            }
            return INSTRUCTOR_TYPE_SWIGGY_WAREHOUSE.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType$INSTRUCTOR_TYPE_CUSTOMER;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType;", "<init>", "()V", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INSTRUCTOR_TYPE_CUSTOMER extends InstructorType {

        @NotNull
        public static final INSTRUCTOR_TYPE_CUSTOMER INSTANCE = new INSTRUCTOR_TYPE_CUSTOMER();

        private INSTRUCTOR_TYPE_CUSTOMER() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INSTRUCTOR_TYPE_CUSTOMER);
        }

        public final int hashCode() {
            return 1787179473;
        }

        public final String toString() {
            return "INSTRUCTOR_TYPE_CUSTOMER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType$INSTRUCTOR_TYPE_INVALID;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType;", "<init>", "()V", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INSTRUCTOR_TYPE_INVALID extends InstructorType {

        @NotNull
        public static final INSTRUCTOR_TYPE_INVALID INSTANCE = new INSTRUCTOR_TYPE_INVALID();

        private INSTRUCTOR_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INSTRUCTOR_TYPE_INVALID);
        }

        public final int hashCode() {
            return 1859334532;
        }

        public final String toString() {
            return "INSTRUCTOR_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType$INSTRUCTOR_TYPE_RESTAURANT;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType;", "<init>", "()V", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INSTRUCTOR_TYPE_RESTAURANT extends InstructorType {

        @NotNull
        public static final INSTRUCTOR_TYPE_RESTAURANT INSTANCE = new INSTRUCTOR_TYPE_RESTAURANT();

        private INSTRUCTOR_TYPE_RESTAURANT() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INSTRUCTOR_TYPE_RESTAURANT);
        }

        public final int hashCode() {
            return -698726288;
        }

        public final String toString() {
            return "INSTRUCTOR_TYPE_RESTAURANT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType$INSTRUCTOR_TYPE_STORE;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType;", "<init>", "()V", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INSTRUCTOR_TYPE_STORE extends InstructorType {

        @NotNull
        public static final INSTRUCTOR_TYPE_STORE INSTANCE = new INSTRUCTOR_TYPE_STORE();

        private INSTRUCTOR_TYPE_STORE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INSTRUCTOR_TYPE_STORE);
        }

        public final int hashCode() {
            return -1481393234;
        }

        public final String toString() {
            return "INSTRUCTOR_TYPE_STORE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType$INSTRUCTOR_TYPE_SWIGGY_INTERNAL_SYSTEM;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType;", "<init>", "()V", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INSTRUCTOR_TYPE_SWIGGY_INTERNAL_SYSTEM extends InstructorType {

        @NotNull
        public static final INSTRUCTOR_TYPE_SWIGGY_INTERNAL_SYSTEM INSTANCE = new INSTRUCTOR_TYPE_SWIGGY_INTERNAL_SYSTEM();

        private INSTRUCTOR_TYPE_SWIGGY_INTERNAL_SYSTEM() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INSTRUCTOR_TYPE_SWIGGY_INTERNAL_SYSTEM);
        }

        public final int hashCode() {
            return 1107383129;
        }

        public final String toString() {
            return "INSTRUCTOR_TYPE_SWIGGY_INTERNAL_SYSTEM";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType$INSTRUCTOR_TYPE_SWIGGY_WAREHOUSE;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType;", "<init>", "()V", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INSTRUCTOR_TYPE_SWIGGY_WAREHOUSE extends InstructorType {

        @NotNull
        public static final INSTRUCTOR_TYPE_SWIGGY_WAREHOUSE INSTANCE = new INSTRUCTOR_TYPE_SWIGGY_WAREHOUSE();

        private INSTRUCTOR_TYPE_SWIGGY_WAREHOUSE() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INSTRUCTOR_TYPE_SWIGGY_WAREHOUSE);
        }

        public final int hashCode() {
            return -991707637;
        }

        public final String toString() {
            return "INSTRUCTOR_TYPE_SWIGGY_WAREHOUSE";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType$Unrecognized;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType;", "", "value", "<init>", "(I)V", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends InstructorType {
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

        @Override // com.swiggy.delivery.deliverycontroller.deliveryinstructor.v1.InstructorType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26658a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private InstructorType(int i2) {
        this.f26655a = i2;
    }

    @NotNull
    public static final InstructorType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26658a() {
        return this.f26655a;
    }

    public /* synthetic */ InstructorType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
