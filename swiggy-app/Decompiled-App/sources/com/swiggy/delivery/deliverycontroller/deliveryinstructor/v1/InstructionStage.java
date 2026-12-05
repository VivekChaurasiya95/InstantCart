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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionStage;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "INSTRUCTION_STAGE_INVALID", "INSTRUCTION_STAGE_PRE_ARRIVAL", "INSTRUCTION_STAGE_POST_ARRIVAL", "INSTRUCTION_STAGE_POST_COMPLETION", "Unrecognized", "Companion", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionStage$INSTRUCTION_STAGE_INVALID;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionStage$INSTRUCTION_STAGE_POST_ARRIVAL;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionStage$INSTRUCTION_STAGE_POST_COMPLETION;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionStage$INSTRUCTION_STAGE_PRE_ARRIVAL;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionStage$Unrecognized;", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class InstructionStage implements WireEnum {

    @NotNull
    public static final ProtoAdapter<InstructionStage> ADAPTER = new b(q.a(InstructionStage.class), Syntax.PROTO_3, INSTRUCTION_STAGE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26653a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionStage$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionStage;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static InstructionStage a(int i2) {
            if (i2 == 0) {
                return INSTRUCTION_STAGE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return INSTRUCTION_STAGE_PRE_ARRIVAL.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : INSTRUCTION_STAGE_POST_COMPLETION.INSTANCE;
            }
            return INSTRUCTION_STAGE_POST_ARRIVAL.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionStage$INSTRUCTION_STAGE_INVALID;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionStage;", "<init>", "()V", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INSTRUCTION_STAGE_INVALID extends InstructionStage {

        @NotNull
        public static final INSTRUCTION_STAGE_INVALID INSTANCE = new INSTRUCTION_STAGE_INVALID();

        private INSTRUCTION_STAGE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INSTRUCTION_STAGE_INVALID);
        }

        public final int hashCode() {
            return -1012723378;
        }

        public final String toString() {
            return "INSTRUCTION_STAGE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionStage$INSTRUCTION_STAGE_POST_ARRIVAL;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionStage;", "<init>", "()V", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INSTRUCTION_STAGE_POST_ARRIVAL extends InstructionStage {

        @NotNull
        public static final INSTRUCTION_STAGE_POST_ARRIVAL INSTANCE = new INSTRUCTION_STAGE_POST_ARRIVAL();

        private INSTRUCTION_STAGE_POST_ARRIVAL() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INSTRUCTION_STAGE_POST_ARRIVAL);
        }

        public final int hashCode() {
            return -1413478877;
        }

        public final String toString() {
            return "INSTRUCTION_STAGE_POST_ARRIVAL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionStage$INSTRUCTION_STAGE_POST_COMPLETION;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionStage;", "<init>", "()V", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INSTRUCTION_STAGE_POST_COMPLETION extends InstructionStage {

        @NotNull
        public static final INSTRUCTION_STAGE_POST_COMPLETION INSTANCE = new INSTRUCTION_STAGE_POST_COMPLETION();

        private INSTRUCTION_STAGE_POST_COMPLETION() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INSTRUCTION_STAGE_POST_COMPLETION);
        }

        public final int hashCode() {
            return 1155669330;
        }

        public final String toString() {
            return "INSTRUCTION_STAGE_POST_COMPLETION";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionStage$INSTRUCTION_STAGE_PRE_ARRIVAL;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionStage;", "<init>", "()V", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INSTRUCTION_STAGE_PRE_ARRIVAL extends InstructionStage {

        @NotNull
        public static final INSTRUCTION_STAGE_PRE_ARRIVAL INSTANCE = new INSTRUCTION_STAGE_PRE_ARRIVAL();

        private INSTRUCTION_STAGE_PRE_ARRIVAL() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INSTRUCTION_STAGE_PRE_ARRIVAL);
        }

        public final int hashCode() {
            return 798693908;
        }

        public final String toString() {
            return "INSTRUCTION_STAGE_PRE_ARRIVAL";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionStage$Unrecognized;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionStage;", "", "value", "<init>", "(I)V", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends InstructionStage {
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

        @Override // com.swiggy.delivery.deliverycontroller.deliveryinstructor.v1.InstructionStage, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26652a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private InstructionStage(int i2) {
        this.f26653a = i2;
    }

    @NotNull
    public static final InstructionStage fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26652a() {
        return this.f26653a;
    }

    public /* synthetic */ InstructionStage(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
