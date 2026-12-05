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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "INSTRUCTION_TYPE_INVALID", "INSTRUCTION_TYPE_REACH", "INSTRUCTION_TYPE_CUSTOM", "INSTRUCTION_TYPE_DROP_AT_SECURITY", "INSTRUCTION_TYPE_DROP_AT_DOOR", "INSTRUCTION_TYPE_OTHERS", "Unrecognized", "Companion", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType$INSTRUCTION_TYPE_CUSTOM;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType$INSTRUCTION_TYPE_DROP_AT_DOOR;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType$INSTRUCTION_TYPE_DROP_AT_SECURITY;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType$INSTRUCTION_TYPE_INVALID;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType$INSTRUCTION_TYPE_OTHERS;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType$INSTRUCTION_TYPE_REACH;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType$Unrecognized;", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class InstructionType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<InstructionType> ADAPTER = new c(q.a(InstructionType.class), Syntax.PROTO_3, INSTRUCTION_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26654a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static InstructionType a(int i2) {
            if (i2 == 0) {
                return INSTRUCTION_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return INSTRUCTION_TYPE_REACH.INSTANCE;
            }
            if (i2 == 2) {
                return INSTRUCTION_TYPE_CUSTOM.INSTANCE;
            }
            if (i2 == 3) {
                return INSTRUCTION_TYPE_DROP_AT_SECURITY.INSTANCE;
            }
            if (i2 != 4) {
                return i2 != 5 ? new Unrecognized(i2) : INSTRUCTION_TYPE_OTHERS.INSTANCE;
            }
            return INSTRUCTION_TYPE_DROP_AT_DOOR.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType$INSTRUCTION_TYPE_CUSTOM;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType;", "<init>", "()V", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INSTRUCTION_TYPE_CUSTOM extends InstructionType {

        @NotNull
        public static final INSTRUCTION_TYPE_CUSTOM INSTANCE = new INSTRUCTION_TYPE_CUSTOM();

        private INSTRUCTION_TYPE_CUSTOM() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INSTRUCTION_TYPE_CUSTOM);
        }

        public final int hashCode() {
            return 764958936;
        }

        public final String toString() {
            return "INSTRUCTION_TYPE_CUSTOM";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType$INSTRUCTION_TYPE_DROP_AT_DOOR;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType;", "<init>", "()V", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INSTRUCTION_TYPE_DROP_AT_DOOR extends InstructionType {

        @NotNull
        public static final INSTRUCTION_TYPE_DROP_AT_DOOR INSTANCE = new INSTRUCTION_TYPE_DROP_AT_DOOR();

        private INSTRUCTION_TYPE_DROP_AT_DOOR() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INSTRUCTION_TYPE_DROP_AT_DOOR);
        }

        public final int hashCode() {
            return 553538321;
        }

        public final String toString() {
            return "INSTRUCTION_TYPE_DROP_AT_DOOR";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType$INSTRUCTION_TYPE_DROP_AT_SECURITY;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType;", "<init>", "()V", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INSTRUCTION_TYPE_DROP_AT_SECURITY extends InstructionType {

        @NotNull
        public static final INSTRUCTION_TYPE_DROP_AT_SECURITY INSTANCE = new INSTRUCTION_TYPE_DROP_AT_SECURITY();

        private INSTRUCTION_TYPE_DROP_AT_SECURITY() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INSTRUCTION_TYPE_DROP_AT_SECURITY);
        }

        public final int hashCode() {
            return -174705373;
        }

        public final String toString() {
            return "INSTRUCTION_TYPE_DROP_AT_SECURITY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType$INSTRUCTION_TYPE_INVALID;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType;", "<init>", "()V", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INSTRUCTION_TYPE_INVALID extends InstructionType {

        @NotNull
        public static final INSTRUCTION_TYPE_INVALID INSTANCE = new INSTRUCTION_TYPE_INVALID();

        private INSTRUCTION_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INSTRUCTION_TYPE_INVALID);
        }

        public final int hashCode() {
            return -1224224432;
        }

        public final String toString() {
            return "INSTRUCTION_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType$INSTRUCTION_TYPE_OTHERS;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType;", "<init>", "()V", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INSTRUCTION_TYPE_OTHERS extends InstructionType {

        @NotNull
        public static final INSTRUCTION_TYPE_OTHERS INSTANCE = new INSTRUCTION_TYPE_OTHERS();

        private INSTRUCTION_TYPE_OTHERS() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INSTRUCTION_TYPE_OTHERS);
        }

        public final int hashCode() {
            return 1107243210;
        }

        public final String toString() {
            return "INSTRUCTION_TYPE_OTHERS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType$INSTRUCTION_TYPE_REACH;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType;", "<init>", "()V", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INSTRUCTION_TYPE_REACH extends InstructionType {

        @NotNull
        public static final INSTRUCTION_TYPE_REACH INSTANCE = new INSTRUCTION_TYPE_REACH();

        private INSTRUCTION_TYPE_REACH() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INSTRUCTION_TYPE_REACH);
        }

        public final int hashCode() {
            return 869318412;
        }

        public final String toString() {
            return "INSTRUCTION_TYPE_REACH";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType$Unrecognized;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType;", "", "value", "<init>", "(I)V", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends InstructionType {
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

        @Override // com.swiggy.delivery.deliverycontroller.deliveryinstructor.v1.InstructionType, com.squareup.wire.WireEnum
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

    private InstructionType(int i2) {
        this.f26654a = i2;
    }

    @NotNull
    public static final InstructionType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26658a() {
        return this.f26654a;
    }

    public /* synthetic */ InstructionType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
