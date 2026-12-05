package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/presentation/food/v2/FastestOutletViewType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "FASTEST_OUTLET_VIEW_TYPE_INVALID", "FASTEST_OUTLET_VIEW_TYPE_NUDGE", "FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE", "FASTEST_OUTLET_VIEW_TYPE_HALF_CARD", "FASTEST_OUTLET_VIEW_TYPE_AUTO_TRANSITION", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/FastestOutletViewType$FASTEST_OUTLET_VIEW_TYPE_AUTO_TRANSITION;", "Lcom/swiggy/presentation/food/v2/FastestOutletViewType$FASTEST_OUTLET_VIEW_TYPE_HALF_CARD;", "Lcom/swiggy/presentation/food/v2/FastestOutletViewType$FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE;", "Lcom/swiggy/presentation/food/v2/FastestOutletViewType$FASTEST_OUTLET_VIEW_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/FastestOutletViewType$FASTEST_OUTLET_VIEW_TYPE_NUDGE;", "Lcom/swiggy/presentation/food/v2/FastestOutletViewType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class FastestOutletViewType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<FastestOutletViewType> ADAPTER = new e4(kotlin.jvm.internal.q.a(FastestOutletViewType.class), Syntax.PROTO_3, FASTEST_OUTLET_VIEW_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27094a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/FastestOutletViewType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/FastestOutletViewType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static FastestOutletViewType a(int i2) {
            if (i2 == 0) {
                return FASTEST_OUTLET_VIEW_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return FASTEST_OUTLET_VIEW_TYPE_NUDGE.INSTANCE;
            }
            if (i2 == 2) {
                return FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE.INSTANCE;
            }
            if (i2 != 3) {
                return i2 != 4 ? new Unrecognized(i2) : FASTEST_OUTLET_VIEW_TYPE_AUTO_TRANSITION.INSTANCE;
            }
            return FASTEST_OUTLET_VIEW_TYPE_HALF_CARD.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/FastestOutletViewType$FASTEST_OUTLET_VIEW_TYPE_AUTO_TRANSITION;", "Lcom/swiggy/presentation/food/v2/FastestOutletViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FASTEST_OUTLET_VIEW_TYPE_AUTO_TRANSITION extends FastestOutletViewType {

        @NotNull
        public static final FASTEST_OUTLET_VIEW_TYPE_AUTO_TRANSITION INSTANCE = new FASTEST_OUTLET_VIEW_TYPE_AUTO_TRANSITION();

        private FASTEST_OUTLET_VIEW_TYPE_AUTO_TRANSITION() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FASTEST_OUTLET_VIEW_TYPE_AUTO_TRANSITION);
        }

        public final int hashCode() {
            return 255403710;
        }

        public final String toString() {
            return "FASTEST_OUTLET_VIEW_TYPE_AUTO_TRANSITION";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/FastestOutletViewType$FASTEST_OUTLET_VIEW_TYPE_HALF_CARD;", "Lcom/swiggy/presentation/food/v2/FastestOutletViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FASTEST_OUTLET_VIEW_TYPE_HALF_CARD extends FastestOutletViewType {

        @NotNull
        public static final FASTEST_OUTLET_VIEW_TYPE_HALF_CARD INSTANCE = new FASTEST_OUTLET_VIEW_TYPE_HALF_CARD();

        private FASTEST_OUTLET_VIEW_TYPE_HALF_CARD() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FASTEST_OUTLET_VIEW_TYPE_HALF_CARD);
        }

        public final int hashCode() {
            return 730452789;
        }

        public final String toString() {
            return "FASTEST_OUTLET_VIEW_TYPE_HALF_CARD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/FastestOutletViewType$FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE;", "Lcom/swiggy/presentation/food/v2/FastestOutletViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE extends FastestOutletViewType {

        @NotNull
        public static final FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE INSTANCE = new FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE();

        private FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE);
        }

        public final int hashCode() {
            return -832231654;
        }

        public final String toString() {
            return "FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/FastestOutletViewType$FASTEST_OUTLET_VIEW_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/FastestOutletViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FASTEST_OUTLET_VIEW_TYPE_INVALID extends FastestOutletViewType {

        @NotNull
        public static final FASTEST_OUTLET_VIEW_TYPE_INVALID INSTANCE = new FASTEST_OUTLET_VIEW_TYPE_INVALID();

        private FASTEST_OUTLET_VIEW_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FASTEST_OUTLET_VIEW_TYPE_INVALID);
        }

        public final int hashCode() {
            return -1778530384;
        }

        public final String toString() {
            return "FASTEST_OUTLET_VIEW_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/FastestOutletViewType$FASTEST_OUTLET_VIEW_TYPE_NUDGE;", "Lcom/swiggy/presentation/food/v2/FastestOutletViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FASTEST_OUTLET_VIEW_TYPE_NUDGE extends FastestOutletViewType {

        @NotNull
        public static final FASTEST_OUTLET_VIEW_TYPE_NUDGE INSTANCE = new FASTEST_OUTLET_VIEW_TYPE_NUDGE();

        private FASTEST_OUTLET_VIEW_TYPE_NUDGE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FASTEST_OUTLET_VIEW_TYPE_NUDGE);
        }

        public final int hashCode() {
            return -1033912044;
        }

        public final String toString() {
            return "FASTEST_OUTLET_VIEW_TYPE_NUDGE";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/FastestOutletViewType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/FastestOutletViewType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends FastestOutletViewType {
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

        @Override // com.swiggy.presentation.food.v2.FastestOutletViewType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27094a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private FastestOutletViewType(int i2) {
        this.f27094a = i2;
    }

    @NotNull
    public static final FastestOutletViewType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27094a() {
        return this.f27094a;
    }

    public /* synthetic */ FastestOutletViewType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
