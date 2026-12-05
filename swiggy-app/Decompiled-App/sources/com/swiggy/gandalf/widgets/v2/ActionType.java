package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ActionType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ACTION_TYPE_INVALID", "ACTION_TYPE_LOGIN", "ACTION_TYPE_PROCEED", "ACTION_TYPE_VOUCHER_CHECKOUT", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/ActionType$ACTION_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/ActionType$ACTION_TYPE_LOGIN;", "Lcom/swiggy/gandalf/widgets/v2/ActionType$ACTION_TYPE_PROCEED;", "Lcom/swiggy/gandalf/widgets/v2/ActionType$ACTION_TYPE_VOUCHER_CHECKOUT;", "Lcom/swiggy/gandalf/widgets/v2/ActionType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ActionType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<ActionType> ADAPTER = new c(kotlin.jvm.internal.q.a(ActionType.class), Syntax.PROTO_3, ACTION_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26675a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ActionType$ACTION_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/ActionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ACTION_TYPE_INVALID extends ActionType {

        @NotNull
        public static final ACTION_TYPE_INVALID INSTANCE = new ACTION_TYPE_INVALID();

        private ACTION_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ACTION_TYPE_INVALID);
        }

        public final int hashCode() {
            return 646909920;
        }

        public final String toString() {
            return "ACTION_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ActionType$ACTION_TYPE_LOGIN;", "Lcom/swiggy/gandalf/widgets/v2/ActionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ACTION_TYPE_LOGIN extends ActionType {

        @NotNull
        public static final ACTION_TYPE_LOGIN INSTANCE = new ACTION_TYPE_LOGIN();

        private ACTION_TYPE_LOGIN() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ACTION_TYPE_LOGIN);
        }

        public final int hashCode() {
            return -1511622766;
        }

        public final String toString() {
            return "ACTION_TYPE_LOGIN";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ActionType$ACTION_TYPE_PROCEED;", "Lcom/swiggy/gandalf/widgets/v2/ActionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ACTION_TYPE_PROCEED extends ActionType {

        @NotNull
        public static final ACTION_TYPE_PROCEED INSTANCE = new ACTION_TYPE_PROCEED();

        private ACTION_TYPE_PROCEED() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ACTION_TYPE_PROCEED);
        }

        public final int hashCode() {
            return -1622394217;
        }

        public final String toString() {
            return "ACTION_TYPE_PROCEED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ActionType$ACTION_TYPE_VOUCHER_CHECKOUT;", "Lcom/swiggy/gandalf/widgets/v2/ActionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ACTION_TYPE_VOUCHER_CHECKOUT extends ActionType {

        @NotNull
        public static final ACTION_TYPE_VOUCHER_CHECKOUT INSTANCE = new ACTION_TYPE_VOUCHER_CHECKOUT();

        private ACTION_TYPE_VOUCHER_CHECKOUT() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ACTION_TYPE_VOUCHER_CHECKOUT);
        }

        public final int hashCode() {
            return 452066286;
        }

        public final String toString() {
            return "ACTION_TYPE_VOUCHER_CHECKOUT";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ActionType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/ActionType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static ActionType a(int i2) {
            if (i2 == 0) {
                return ACTION_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return ACTION_TYPE_LOGIN.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : ACTION_TYPE_VOUCHER_CHECKOUT.INSTANCE;
            }
            return ACTION_TYPE_PROCEED.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ActionType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/ActionType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends ActionType {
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

        @Override // com.swiggy.gandalf.widgets.v2.ActionType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26697a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private ActionType(int i2) {
        this.f26675a = i2;
    }

    @NotNull
    public static final ActionType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26697a() {
        return this.f26675a;
    }

    public /* synthetic */ ActionType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
