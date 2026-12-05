package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuperButtonType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "SUPER_BUTTON_TYPE_INVALID", "SUPER_BUTTON_TYPE_PRIMARY", "SUPER_BUTTON_TYPE_SECONDARY", "SUPER_BUTTON_TYPE_TERTIARY_HIGH", "SUPER_BUTTON_TYPE_TERTIARY_LOW", "SUPER_BUTTON_TYPE_POSITIVE", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonType$SUPER_BUTTON_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonType$SUPER_BUTTON_TYPE_POSITIVE;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonType$SUPER_BUTTON_TYPE_PRIMARY;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonType$SUPER_BUTTON_TYPE_SECONDARY;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonType$SUPER_BUTTON_TYPE_TERTIARY_HIGH;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonType$SUPER_BUTTON_TYPE_TERTIARY_LOW;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class SuperButtonType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<SuperButtonType> ADAPTER = new on(kotlin.jvm.internal.q.a(SuperButtonType.class), Syntax.PROTO_3, SUPER_BUTTON_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26803a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuperButtonType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static SuperButtonType a(int i2) {
            if (i2 == 0) {
                return SUPER_BUTTON_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return SUPER_BUTTON_TYPE_PRIMARY.INSTANCE;
            }
            if (i2 == 2) {
                return SUPER_BUTTON_TYPE_SECONDARY.INSTANCE;
            }
            if (i2 == 3) {
                return SUPER_BUTTON_TYPE_TERTIARY_HIGH.INSTANCE;
            }
            if (i2 != 4) {
                return i2 != 5 ? new Unrecognized(i2) : SUPER_BUTTON_TYPE_POSITIVE.INSTANCE;
            }
            return SUPER_BUTTON_TYPE_TERTIARY_LOW.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuperButtonType$SUPER_BUTTON_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUPER_BUTTON_TYPE_INVALID extends SuperButtonType {

        @NotNull
        public static final SUPER_BUTTON_TYPE_INVALID INSTANCE = new SUPER_BUTTON_TYPE_INVALID();

        private SUPER_BUTTON_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUPER_BUTTON_TYPE_INVALID);
        }

        public final int hashCode() {
            return -1873187791;
        }

        public final String toString() {
            return "SUPER_BUTTON_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuperButtonType$SUPER_BUTTON_TYPE_POSITIVE;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUPER_BUTTON_TYPE_POSITIVE extends SuperButtonType {

        @NotNull
        public static final SUPER_BUTTON_TYPE_POSITIVE INSTANCE = new SUPER_BUTTON_TYPE_POSITIVE();

        private SUPER_BUTTON_TYPE_POSITIVE() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUPER_BUTTON_TYPE_POSITIVE);
        }

        public final int hashCode() {
            return -2110232865;
        }

        public final String toString() {
            return "SUPER_BUTTON_TYPE_POSITIVE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuperButtonType$SUPER_BUTTON_TYPE_PRIMARY;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUPER_BUTTON_TYPE_PRIMARY extends SuperButtonType {

        @NotNull
        public static final SUPER_BUTTON_TYPE_PRIMARY INSTANCE = new SUPER_BUTTON_TYPE_PRIMARY();

        private SUPER_BUTTON_TYPE_PRIMARY() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUPER_BUTTON_TYPE_PRIMARY);
        }

        public final int hashCode() {
            return 147228732;
        }

        public final String toString() {
            return "SUPER_BUTTON_TYPE_PRIMARY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuperButtonType$SUPER_BUTTON_TYPE_SECONDARY;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUPER_BUTTON_TYPE_SECONDARY extends SuperButtonType {

        @NotNull
        public static final SUPER_BUTTON_TYPE_SECONDARY INSTANCE = new SUPER_BUTTON_TYPE_SECONDARY();

        private SUPER_BUTTON_TYPE_SECONDARY() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUPER_BUTTON_TYPE_SECONDARY);
        }

        public final int hashCode() {
            return 777535790;
        }

        public final String toString() {
            return "SUPER_BUTTON_TYPE_SECONDARY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuperButtonType$SUPER_BUTTON_TYPE_TERTIARY_HIGH;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUPER_BUTTON_TYPE_TERTIARY_HIGH extends SuperButtonType {

        @NotNull
        public static final SUPER_BUTTON_TYPE_TERTIARY_HIGH INSTANCE = new SUPER_BUTTON_TYPE_TERTIARY_HIGH();

        private SUPER_BUTTON_TYPE_TERTIARY_HIGH() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUPER_BUTTON_TYPE_TERTIARY_HIGH);
        }

        public final int hashCode() {
            return -1192674231;
        }

        public final String toString() {
            return "SUPER_BUTTON_TYPE_TERTIARY_HIGH";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuperButtonType$SUPER_BUTTON_TYPE_TERTIARY_LOW;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUPER_BUTTON_TYPE_TERTIARY_LOW extends SuperButtonType {

        @NotNull
        public static final SUPER_BUTTON_TYPE_TERTIARY_LOW INSTANCE = new SUPER_BUTTON_TYPE_TERTIARY_LOW();

        private SUPER_BUTTON_TYPE_TERTIARY_LOW() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUPER_BUTTON_TYPE_TERTIARY_LOW);
        }

        public final int hashCode() {
            return -454111315;
        }

        public final String toString() {
            return "SUPER_BUTTON_TYPE_TERTIARY_LOW";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuperButtonType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends SuperButtonType {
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

        @Override // com.swiggy.gandalf.widgets.v2.SuperButtonType, com.squareup.wire.WireEnum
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

    private SuperButtonType(int i2) {
        this.f26803a = i2;
    }

    @NotNull
    public static final SuperButtonType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26800a() {
        return this.f26803a;
    }

    public /* synthetic */ SuperButtonType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
