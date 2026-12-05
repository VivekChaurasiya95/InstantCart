package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/presentation/food/v2/ButtonType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "BUTTON_TYPE_INVALID", "BUTTON_TYPE_PRIMARY", "BUTTON_TYPE_SECONDARY", "BUTTON_TYPE_TERTIARY", "BUTTON_TYPE_POSITIVE", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/ButtonType$BUTTON_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/ButtonType$BUTTON_TYPE_POSITIVE;", "Lcom/swiggy/presentation/food/v2/ButtonType$BUTTON_TYPE_PRIMARY;", "Lcom/swiggy/presentation/food/v2/ButtonType$BUTTON_TYPE_SECONDARY;", "Lcom/swiggy/presentation/food/v2/ButtonType$BUTTON_TYPE_TERTIARY;", "Lcom/swiggy/presentation/food/v2/ButtonType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ButtonType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<ButtonType> ADAPTER = new g0(kotlin.jvm.internal.q.a(ButtonType.class), Syntax.PROTO_3, BUTTON_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27080a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/ButtonType$BUTTON_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/ButtonType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUTTON_TYPE_INVALID extends ButtonType {

        @NotNull
        public static final BUTTON_TYPE_INVALID INSTANCE = new BUTTON_TYPE_INVALID();

        private BUTTON_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUTTON_TYPE_INVALID);
        }

        public final int hashCode() {
            return 1087038086;
        }

        public final String toString() {
            return "BUTTON_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/ButtonType$BUTTON_TYPE_POSITIVE;", "Lcom/swiggy/presentation/food/v2/ButtonType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUTTON_TYPE_POSITIVE extends ButtonType {

        @NotNull
        public static final BUTTON_TYPE_POSITIVE INSTANCE = new BUTTON_TYPE_POSITIVE();

        private BUTTON_TYPE_POSITIVE() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUTTON_TYPE_POSITIVE);
        }

        public final int hashCode() {
            return -537543894;
        }

        public final String toString() {
            return "BUTTON_TYPE_POSITIVE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/ButtonType$BUTTON_TYPE_PRIMARY;", "Lcom/swiggy/presentation/food/v2/ButtonType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUTTON_TYPE_PRIMARY extends ButtonType {

        @NotNull
        public static final BUTTON_TYPE_PRIMARY INSTANCE = new BUTTON_TYPE_PRIMARY();

        private BUTTON_TYPE_PRIMARY() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUTTON_TYPE_PRIMARY);
        }

        public final int hashCode() {
            return -1187512687;
        }

        public final String toString() {
            return "BUTTON_TYPE_PRIMARY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/ButtonType$BUTTON_TYPE_SECONDARY;", "Lcom/swiggy/presentation/food/v2/ButtonType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUTTON_TYPE_SECONDARY extends ButtonType {

        @NotNull
        public static final BUTTON_TYPE_SECONDARY INSTANCE = new BUTTON_TYPE_SECONDARY();

        private BUTTON_TYPE_SECONDARY() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUTTON_TYPE_SECONDARY);
        }

        public final int hashCode() {
            return -2008713661;
        }

        public final String toString() {
            return "BUTTON_TYPE_SECONDARY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/ButtonType$BUTTON_TYPE_TERTIARY;", "Lcom/swiggy/presentation/food/v2/ButtonType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUTTON_TYPE_TERTIARY extends ButtonType {

        @NotNull
        public static final BUTTON_TYPE_TERTIARY INSTANCE = new BUTTON_TYPE_TERTIARY();

        private BUTTON_TYPE_TERTIARY() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUTTON_TYPE_TERTIARY);
        }

        public final int hashCode() {
            return 1834822019;
        }

        public final String toString() {
            return "BUTTON_TYPE_TERTIARY";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/ButtonType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/ButtonType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static ButtonType a(int i2) {
            if (i2 == 0) {
                return BUTTON_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return BUTTON_TYPE_PRIMARY.INSTANCE;
            }
            if (i2 == 2) {
                return BUTTON_TYPE_SECONDARY.INSTANCE;
            }
            if (i2 != 3) {
                return i2 != 4 ? new Unrecognized(i2) : BUTTON_TYPE_POSITIVE.INSTANCE;
            }
            return BUTTON_TYPE_TERTIARY.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/ButtonType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/ButtonType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends ButtonType {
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

        @Override // com.swiggy.presentation.food.v2.ButtonType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27080a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private ButtonType(int i2) {
        this.f27080a = i2;
    }

    @NotNull
    public static final ButtonType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27080a() {
        return this.f27080a;
    }

    public /* synthetic */ ButtonType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
