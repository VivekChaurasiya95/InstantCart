package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/presentation/food/v2/AnimationType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ANIMATION_TYPE_INVALID", "ANIMATION_TYPE_MILESTONE_UNLOCKED", "Unrecognized", "Lcom/swiggy/presentation/food/v2/AnimationType$ANIMATION_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/AnimationType$ANIMATION_TYPE_MILESTONE_UNLOCKED;", "Lcom/swiggy/presentation/food/v2/AnimationType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class AnimationType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<AnimationType> ADAPTER = new t(kotlin.jvm.internal.q.a(AnimationType.class), Syntax.PROTO_3, ANIMATION_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27078a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AnimationType$ANIMATION_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/AnimationType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ANIMATION_TYPE_INVALID extends AnimationType {

        @NotNull
        public static final ANIMATION_TYPE_INVALID INSTANCE = new ANIMATION_TYPE_INVALID();

        private ANIMATION_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ANIMATION_TYPE_INVALID);
        }

        public final int hashCode() {
            return -939762874;
        }

        public final String toString() {
            return "ANIMATION_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AnimationType$ANIMATION_TYPE_MILESTONE_UNLOCKED;", "Lcom/swiggy/presentation/food/v2/AnimationType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ANIMATION_TYPE_MILESTONE_UNLOCKED extends AnimationType {

        @NotNull
        public static final ANIMATION_TYPE_MILESTONE_UNLOCKED INSTANCE = new ANIMATION_TYPE_MILESTONE_UNLOCKED();

        private ANIMATION_TYPE_MILESTONE_UNLOCKED() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ANIMATION_TYPE_MILESTONE_UNLOCKED);
        }

        public final int hashCode() {
            return 399987747;
        }

        public final String toString() {
            return "ANIMATION_TYPE_MILESTONE_UNLOCKED";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/AnimationType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/AnimationType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends AnimationType {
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

        @Override // com.swiggy.presentation.food.v2.AnimationType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27078a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private AnimationType(int i2) {
        this.f27078a = i2;
    }

    @NotNull
    public static final AnimationType fromValue(int i2) {
        if (i2 != 0) {
            return i2 != 1 ? new Unrecognized(i2) : ANIMATION_TYPE_MILESTONE_UNLOCKED.INSTANCE;
        }
        return ANIMATION_TYPE_INVALID.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27078a() {
        return this.f27078a;
    }

    public /* synthetic */ AnimationType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
