package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuperButtonState;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "SUPER_BUTTON_STATE_INVALID", "SUPER_BUTTON_STATE_ENABLED", "SUPER_BUTTON_STATE_DISABLED", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonState$SUPER_BUTTON_STATE_DISABLED;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonState$SUPER_BUTTON_STATE_ENABLED;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonState$SUPER_BUTTON_STATE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonState$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class SuperButtonState implements WireEnum {

    @NotNull
    public static final ProtoAdapter<SuperButtonState> ADAPTER = new nn(kotlin.jvm.internal.q.a(SuperButtonState.class), Syntax.PROTO_3, SUPER_BUTTON_STATE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26802a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuperButtonState$SUPER_BUTTON_STATE_DISABLED;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonState;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUPER_BUTTON_STATE_DISABLED extends SuperButtonState {

        @NotNull
        public static final SUPER_BUTTON_STATE_DISABLED INSTANCE = new SUPER_BUTTON_STATE_DISABLED();

        private SUPER_BUTTON_STATE_DISABLED() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUPER_BUTTON_STATE_DISABLED);
        }

        public final int hashCode() {
            return 455291436;
        }

        public final String toString() {
            return "SUPER_BUTTON_STATE_DISABLED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuperButtonState$SUPER_BUTTON_STATE_ENABLED;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonState;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUPER_BUTTON_STATE_ENABLED extends SuperButtonState {

        @NotNull
        public static final SUPER_BUTTON_STATE_ENABLED INSTANCE = new SUPER_BUTTON_STATE_ENABLED();

        private SUPER_BUTTON_STATE_ENABLED() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUPER_BUTTON_STATE_ENABLED);
        }

        public final int hashCode() {
            return -1465099919;
        }

        public final String toString() {
            return "SUPER_BUTTON_STATE_ENABLED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuperButtonState$SUPER_BUTTON_STATE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonState;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUPER_BUTTON_STATE_INVALID extends SuperButtonState {

        @NotNull
        public static final SUPER_BUTTON_STATE_INVALID INSTANCE = new SUPER_BUTTON_STATE_INVALID();

        private SUPER_BUTTON_STATE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUPER_BUTTON_STATE_INVALID);
        }

        public final int hashCode() {
            return 2104279079;
        }

        public final String toString() {
            return "SUPER_BUTTON_STATE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuperButtonState$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonState;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends SuperButtonState {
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

        @Override // com.swiggy.gandalf.widgets.v2.SuperButtonState, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26800a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private SuperButtonState(int i2) {
        this.f26802a = i2;
    }

    @NotNull
    public static final SuperButtonState fromValue(int i2) {
        if (i2 == 0) {
            return SUPER_BUTTON_STATE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : SUPER_BUTTON_STATE_DISABLED.INSTANCE;
        }
        return SUPER_BUTTON_STATE_ENABLED.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26800a() {
        return this.f26802a;
    }

    public /* synthetic */ SuperButtonState(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
