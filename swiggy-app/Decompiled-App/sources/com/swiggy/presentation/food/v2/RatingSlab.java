package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/food/v2/RatingSlab;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "RATING_SLAB_INVALID", "RATING_SLAB_1", "RATING_SLAB_2", "RATING_SLAB_3", "RATING_SLAB_4", "RATING_SLAB_5", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/RatingSlab$RATING_SLAB_1;", "Lcom/swiggy/presentation/food/v2/RatingSlab$RATING_SLAB_2;", "Lcom/swiggy/presentation/food/v2/RatingSlab$RATING_SLAB_3;", "Lcom/swiggy/presentation/food/v2/RatingSlab$RATING_SLAB_4;", "Lcom/swiggy/presentation/food/v2/RatingSlab$RATING_SLAB_5;", "Lcom/swiggy/presentation/food/v2/RatingSlab$RATING_SLAB_INVALID;", "Lcom/swiggy/presentation/food/v2/RatingSlab$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class RatingSlab implements WireEnum {

    @NotNull
    public static final ProtoAdapter<RatingSlab> ADAPTER = new f9(kotlin.jvm.internal.q.a(RatingSlab.class), Syntax.PROTO_3, RATING_SLAB_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27118a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/RatingSlab$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/RatingSlab;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static RatingSlab a(int i2) {
            if (i2 == 0) {
                return RATING_SLAB_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return RATING_SLAB_1.INSTANCE;
            }
            if (i2 == 2) {
                return RATING_SLAB_2.INSTANCE;
            }
            if (i2 == 3) {
                return RATING_SLAB_3.INSTANCE;
            }
            if (i2 != 4) {
                return i2 != 5 ? new Unrecognized(i2) : RATING_SLAB_5.INSTANCE;
            }
            return RATING_SLAB_4.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RatingSlab$RATING_SLAB_1;", "Lcom/swiggy/presentation/food/v2/RatingSlab;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RATING_SLAB_1 extends RatingSlab {

        @NotNull
        public static final RATING_SLAB_1 INSTANCE = new RATING_SLAB_1();

        private RATING_SLAB_1() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RATING_SLAB_1);
        }

        public final int hashCode() {
            return 542892800;
        }

        public final String toString() {
            return "RATING_SLAB_1";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RatingSlab$RATING_SLAB_2;", "Lcom/swiggy/presentation/food/v2/RatingSlab;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RATING_SLAB_2 extends RatingSlab {

        @NotNull
        public static final RATING_SLAB_2 INSTANCE = new RATING_SLAB_2();

        private RATING_SLAB_2() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RATING_SLAB_2);
        }

        public final int hashCode() {
            return 542892801;
        }

        public final String toString() {
            return "RATING_SLAB_2";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RatingSlab$RATING_SLAB_3;", "Lcom/swiggy/presentation/food/v2/RatingSlab;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RATING_SLAB_3 extends RatingSlab {

        @NotNull
        public static final RATING_SLAB_3 INSTANCE = new RATING_SLAB_3();

        private RATING_SLAB_3() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RATING_SLAB_3);
        }

        public final int hashCode() {
            return 542892802;
        }

        public final String toString() {
            return "RATING_SLAB_3";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RatingSlab$RATING_SLAB_4;", "Lcom/swiggy/presentation/food/v2/RatingSlab;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RATING_SLAB_4 extends RatingSlab {

        @NotNull
        public static final RATING_SLAB_4 INSTANCE = new RATING_SLAB_4();

        private RATING_SLAB_4() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RATING_SLAB_4);
        }

        public final int hashCode() {
            return 542892803;
        }

        public final String toString() {
            return "RATING_SLAB_4";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RatingSlab$RATING_SLAB_5;", "Lcom/swiggy/presentation/food/v2/RatingSlab;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RATING_SLAB_5 extends RatingSlab {

        @NotNull
        public static final RATING_SLAB_5 INSTANCE = new RATING_SLAB_5();

        private RATING_SLAB_5() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RATING_SLAB_5);
        }

        public final int hashCode() {
            return 542892804;
        }

        public final String toString() {
            return "RATING_SLAB_5";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RatingSlab$RATING_SLAB_INVALID;", "Lcom/swiggy/presentation/food/v2/RatingSlab;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RATING_SLAB_INVALID extends RatingSlab {

        @NotNull
        public static final RATING_SLAB_INVALID INSTANCE = new RATING_SLAB_INVALID();

        private RATING_SLAB_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RATING_SLAB_INVALID);
        }

        public final int hashCode() {
            return -701511322;
        }

        public final String toString() {
            return "RATING_SLAB_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/RatingSlab$Unrecognized;", "Lcom/swiggy/presentation/food/v2/RatingSlab;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends RatingSlab {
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

        @Override // com.swiggy.presentation.food.v2.RatingSlab, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27118a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private RatingSlab(int i2) {
        this.f27118a = i2;
    }

    @NotNull
    public static final RatingSlab fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27118a() {
        return this.f27118a;
    }

    public /* synthetic */ RatingSlab(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
