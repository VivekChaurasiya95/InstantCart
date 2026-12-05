package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\b\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/GenerateBillState;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "GENERATE_BILL_STATE_INVALID", "GENERATE_BILL_STATE_DEFAULT", "GENERATE_BILL_STATE_GENERATE", "GENERATE_BILL_STATE_PENDING", "GENERATE_BILL_STATE_TAKING_LONGER", "GENERATE_BILL_STATE_RETRY", "GENERATE_BILL_STATE_RECEIVED", "Unrecognized", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillState$GENERATE_BILL_STATE_DEFAULT;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillState$GENERATE_BILL_STATE_GENERATE;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillState$GENERATE_BILL_STATE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillState$GENERATE_BILL_STATE_PENDING;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillState$GENERATE_BILL_STATE_RECEIVED;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillState$GENERATE_BILL_STATE_RETRY;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillState$GENERATE_BILL_STATE_TAKING_LONGER;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillState$Unrecognized;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class GenerateBillState implements WireEnum {

    @NotNull
    public static final ProtoAdapter<GenerateBillState> ADAPTER = new k1(kotlin.jvm.internal.q.a(GenerateBillState.class), Syntax.PROTO_3, GENERATE_BILL_STATE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27054a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/GenerateBillState$GENERATE_BILL_STATE_DEFAULT;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillState;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class GENERATE_BILL_STATE_DEFAULT extends GenerateBillState {

        @NotNull
        public static final GENERATE_BILL_STATE_DEFAULT INSTANCE = new GENERATE_BILL_STATE_DEFAULT();

        private GENERATE_BILL_STATE_DEFAULT() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof GENERATE_BILL_STATE_DEFAULT);
        }

        public final int hashCode() {
            return -108434459;
        }

        public final String toString() {
            return "GENERATE_BILL_STATE_DEFAULT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/GenerateBillState$GENERATE_BILL_STATE_GENERATE;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillState;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class GENERATE_BILL_STATE_GENERATE extends GenerateBillState {

        @NotNull
        public static final GENERATE_BILL_STATE_GENERATE INSTANCE = new GENERATE_BILL_STATE_GENERATE();

        private GENERATE_BILL_STATE_GENERATE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof GENERATE_BILL_STATE_GENERATE);
        }

        public final int hashCode() {
            return 2099590193;
        }

        public final String toString() {
            return "GENERATE_BILL_STATE_GENERATE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/GenerateBillState$GENERATE_BILL_STATE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillState;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class GENERATE_BILL_STATE_INVALID extends GenerateBillState {

        @NotNull
        public static final GENERATE_BILL_STATE_INVALID INSTANCE = new GENERATE_BILL_STATE_INVALID();

        private GENERATE_BILL_STATE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof GENERATE_BILL_STATE_INVALID);
        }

        public final int hashCode() {
            return 306546587;
        }

        public final String toString() {
            return "GENERATE_BILL_STATE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/GenerateBillState$GENERATE_BILL_STATE_PENDING;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillState;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class GENERATE_BILL_STATE_PENDING extends GenerateBillState {

        @NotNull
        public static final GENERATE_BILL_STATE_PENDING INSTANCE = new GENERATE_BILL_STATE_PENDING();

        private GENERATE_BILL_STATE_PENDING() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof GENERATE_BILL_STATE_PENDING);
        }

        public final int hashCode() {
            return 1959141179;
        }

        public final String toString() {
            return "GENERATE_BILL_STATE_PENDING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/GenerateBillState$GENERATE_BILL_STATE_RECEIVED;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillState;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class GENERATE_BILL_STATE_RECEIVED extends GenerateBillState {

        @NotNull
        public static final GENERATE_BILL_STATE_RECEIVED INSTANCE = new GENERATE_BILL_STATE_RECEIVED();

        private GENERATE_BILL_STATE_RECEIVED() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof GENERATE_BILL_STATE_RECEIVED);
        }

        public final int hashCode() {
            return -519501667;
        }

        public final String toString() {
            return "GENERATE_BILL_STATE_RECEIVED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/GenerateBillState$GENERATE_BILL_STATE_RETRY;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillState;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class GENERATE_BILL_STATE_RETRY extends GenerateBillState {

        @NotNull
        public static final GENERATE_BILL_STATE_RETRY INSTANCE = new GENERATE_BILL_STATE_RETRY();

        private GENERATE_BILL_STATE_RETRY() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof GENERATE_BILL_STATE_RETRY);
        }

        public final int hashCode() {
            return 1796068684;
        }

        public final String toString() {
            return "GENERATE_BILL_STATE_RETRY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/GenerateBillState$GENERATE_BILL_STATE_TAKING_LONGER;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillState;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class GENERATE_BILL_STATE_TAKING_LONGER extends GenerateBillState {

        @NotNull
        public static final GENERATE_BILL_STATE_TAKING_LONGER INSTANCE = new GENERATE_BILL_STATE_TAKING_LONGER();

        private GENERATE_BILL_STATE_TAKING_LONGER() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof GENERATE_BILL_STATE_TAKING_LONGER);
        }

        public final int hashCode() {
            return -2038775800;
        }

        public final String toString() {
            return "GENERATE_BILL_STATE_TAKING_LONGER";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/GenerateBillState$Unrecognized;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillState;", "", "value", "<init>", "(I)V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends GenerateBillState {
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

        @Override // com.swiggy.presentation.dinersone.v1.GenerateBillState, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27043a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private GenerateBillState(int i2) {
        this.f27054a = i2;
    }

    @NotNull
    public static final GenerateBillState fromValue(int i2) {
        switch (i2) {
            case 0:
                return GENERATE_BILL_STATE_INVALID.INSTANCE;
            case 1:
                return GENERATE_BILL_STATE_DEFAULT.INSTANCE;
            case 2:
                return GENERATE_BILL_STATE_GENERATE.INSTANCE;
            case 3:
                return GENERATE_BILL_STATE_PENDING.INSTANCE;
            case 4:
                return GENERATE_BILL_STATE_TAKING_LONGER.INSTANCE;
            case 5:
                return GENERATE_BILL_STATE_RETRY.INSTANCE;
            case 6:
                return GENERATE_BILL_STATE_RECEIVED.INSTANCE;
            default:
                return new Unrecognized(i2);
        }
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27043a() {
        return this.f27054a;
    }

    public /* synthetic */ GenerateBillState(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
