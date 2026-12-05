package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/AddButtonActionType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ADD_BUTTON_ACTION_TYPE_INVALID", "ADD_BUTTON_ACTION_TYPE_ADD", "ADD_BUTTON_ACTION_TYPE_OPTIONS", "Unrecognized", "Lcom/swiggy/presentation/food/v2/AddButtonActionType$ADD_BUTTON_ACTION_TYPE_ADD;", "Lcom/swiggy/presentation/food/v2/AddButtonActionType$ADD_BUTTON_ACTION_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/AddButtonActionType$ADD_BUTTON_ACTION_TYPE_OPTIONS;", "Lcom/swiggy/presentation/food/v2/AddButtonActionType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class AddButtonActionType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<AddButtonActionType> ADAPTER = new a(kotlin.jvm.internal.q.a(AddButtonActionType.class), Syntax.PROTO_3, ADD_BUTTON_ACTION_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27072a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AddButtonActionType$ADD_BUTTON_ACTION_TYPE_ADD;", "Lcom/swiggy/presentation/food/v2/AddButtonActionType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADD_BUTTON_ACTION_TYPE_ADD extends AddButtonActionType {

        @NotNull
        public static final ADD_BUTTON_ACTION_TYPE_ADD INSTANCE = new ADD_BUTTON_ACTION_TYPE_ADD();

        private ADD_BUTTON_ACTION_TYPE_ADD() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADD_BUTTON_ACTION_TYPE_ADD);
        }

        public final int hashCode() {
            return 54549802;
        }

        public final String toString() {
            return "ADD_BUTTON_ACTION_TYPE_ADD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AddButtonActionType$ADD_BUTTON_ACTION_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/AddButtonActionType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADD_BUTTON_ACTION_TYPE_INVALID extends AddButtonActionType {

        @NotNull
        public static final ADD_BUTTON_ACTION_TYPE_INVALID INSTANCE = new ADD_BUTTON_ACTION_TYPE_INVALID();

        private ADD_BUTTON_ACTION_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADD_BUTTON_ACTION_TYPE_INVALID);
        }

        public final int hashCode() {
            return 1031299584;
        }

        public final String toString() {
            return "ADD_BUTTON_ACTION_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AddButtonActionType$ADD_BUTTON_ACTION_TYPE_OPTIONS;", "Lcom/swiggy/presentation/food/v2/AddButtonActionType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADD_BUTTON_ACTION_TYPE_OPTIONS extends AddButtonActionType {

        @NotNull
        public static final ADD_BUTTON_ACTION_TYPE_OPTIONS INSTANCE = new ADD_BUTTON_ACTION_TYPE_OPTIONS();

        private ADD_BUTTON_ACTION_TYPE_OPTIONS() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADD_BUTTON_ACTION_TYPE_OPTIONS);
        }

        public final int hashCode() {
            return 2117007015;
        }

        public final String toString() {
            return "ADD_BUTTON_ACTION_TYPE_OPTIONS";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/AddButtonActionType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/AddButtonActionType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends AddButtonActionType {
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

        @Override // com.swiggy.presentation.food.v2.AddButtonActionType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27056a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private AddButtonActionType(int i2) {
        this.f27072a = i2;
    }

    @NotNull
    public static final AddButtonActionType fromValue(int i2) {
        if (i2 == 0) {
            return ADD_BUTTON_ACTION_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : ADD_BUTTON_ACTION_TYPE_OPTIONS.INSTANCE;
        }
        return ADD_BUTTON_ACTION_TYPE_ADD.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27056a() {
        return this.f27072a;
    }

    public /* synthetic */ AddButtonActionType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
