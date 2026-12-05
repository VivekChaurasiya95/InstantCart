package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\r\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\f\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e¨\u0006\u001f"}, d2 = {"Lcom/swiggy/presentation/food/v2/OrderedCount;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ORDERED_COUNT_INVALID", "ORDERED_COUNT_1", "ORDERED_COUNT_2", "ORDERED_COUNT_3", "ORDERED_COUNT_4", "ORDERED_COUNT_5", "ORDERED_COUNT_6", "ORDERED_COUNT_7", "ORDERED_COUNT_8", "ORDERED_COUNT_9", "ORDERED_COUNT_FREQUENT", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/OrderedCount$ORDERED_COUNT_1;", "Lcom/swiggy/presentation/food/v2/OrderedCount$ORDERED_COUNT_2;", "Lcom/swiggy/presentation/food/v2/OrderedCount$ORDERED_COUNT_3;", "Lcom/swiggy/presentation/food/v2/OrderedCount$ORDERED_COUNT_4;", "Lcom/swiggy/presentation/food/v2/OrderedCount$ORDERED_COUNT_5;", "Lcom/swiggy/presentation/food/v2/OrderedCount$ORDERED_COUNT_6;", "Lcom/swiggy/presentation/food/v2/OrderedCount$ORDERED_COUNT_7;", "Lcom/swiggy/presentation/food/v2/OrderedCount$ORDERED_COUNT_8;", "Lcom/swiggy/presentation/food/v2/OrderedCount$ORDERED_COUNT_9;", "Lcom/swiggy/presentation/food/v2/OrderedCount$ORDERED_COUNT_FREQUENT;", "Lcom/swiggy/presentation/food/v2/OrderedCount$ORDERED_COUNT_INVALID;", "Lcom/swiggy/presentation/food/v2/OrderedCount$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class OrderedCount implements WireEnum {

    @NotNull
    public static final ProtoAdapter<OrderedCount> ADAPTER = new i8(kotlin.jvm.internal.q.a(OrderedCount.class), Syntax.PROTO_3, ORDERED_COUNT_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27114a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/OrderedCount$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/OrderedCount;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static OrderedCount a(int i2) {
            switch (i2) {
                case 0:
                    return ORDERED_COUNT_INVALID.INSTANCE;
                case 1:
                    return ORDERED_COUNT_1.INSTANCE;
                case 2:
                    return ORDERED_COUNT_2.INSTANCE;
                case 3:
                    return ORDERED_COUNT_3.INSTANCE;
                case 4:
                    return ORDERED_COUNT_4.INSTANCE;
                case 5:
                    return ORDERED_COUNT_5.INSTANCE;
                case 6:
                    return ORDERED_COUNT_6.INSTANCE;
                case 7:
                    return ORDERED_COUNT_7.INSTANCE;
                case 8:
                    return ORDERED_COUNT_8.INSTANCE;
                case 9:
                    return ORDERED_COUNT_9.INSTANCE;
                case 10:
                    return ORDERED_COUNT_FREQUENT.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/OrderedCount$ORDERED_COUNT_1;", "Lcom/swiggy/presentation/food/v2/OrderedCount;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ORDERED_COUNT_1 extends OrderedCount {

        @NotNull
        public static final ORDERED_COUNT_1 INSTANCE = new ORDERED_COUNT_1();

        private ORDERED_COUNT_1() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ORDERED_COUNT_1);
        }

        public final int hashCode() {
            return -1571004404;
        }

        public final String toString() {
            return "ORDERED_COUNT_1";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/OrderedCount$ORDERED_COUNT_2;", "Lcom/swiggy/presentation/food/v2/OrderedCount;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ORDERED_COUNT_2 extends OrderedCount {

        @NotNull
        public static final ORDERED_COUNT_2 INSTANCE = new ORDERED_COUNT_2();

        private ORDERED_COUNT_2() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ORDERED_COUNT_2);
        }

        public final int hashCode() {
            return -1571004403;
        }

        public final String toString() {
            return "ORDERED_COUNT_2";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/OrderedCount$ORDERED_COUNT_3;", "Lcom/swiggy/presentation/food/v2/OrderedCount;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ORDERED_COUNT_3 extends OrderedCount {

        @NotNull
        public static final ORDERED_COUNT_3 INSTANCE = new ORDERED_COUNT_3();

        private ORDERED_COUNT_3() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ORDERED_COUNT_3);
        }

        public final int hashCode() {
            return -1571004402;
        }

        public final String toString() {
            return "ORDERED_COUNT_3";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/OrderedCount$ORDERED_COUNT_4;", "Lcom/swiggy/presentation/food/v2/OrderedCount;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ORDERED_COUNT_4 extends OrderedCount {

        @NotNull
        public static final ORDERED_COUNT_4 INSTANCE = new ORDERED_COUNT_4();

        private ORDERED_COUNT_4() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ORDERED_COUNT_4);
        }

        public final int hashCode() {
            return -1571004401;
        }

        public final String toString() {
            return "ORDERED_COUNT_4";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/OrderedCount$ORDERED_COUNT_5;", "Lcom/swiggy/presentation/food/v2/OrderedCount;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ORDERED_COUNT_5 extends OrderedCount {

        @NotNull
        public static final ORDERED_COUNT_5 INSTANCE = new ORDERED_COUNT_5();

        private ORDERED_COUNT_5() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ORDERED_COUNT_5);
        }

        public final int hashCode() {
            return -1571004400;
        }

        public final String toString() {
            return "ORDERED_COUNT_5";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/OrderedCount$ORDERED_COUNT_6;", "Lcom/swiggy/presentation/food/v2/OrderedCount;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ORDERED_COUNT_6 extends OrderedCount {

        @NotNull
        public static final ORDERED_COUNT_6 INSTANCE = new ORDERED_COUNT_6();

        private ORDERED_COUNT_6() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ORDERED_COUNT_6);
        }

        public final int hashCode() {
            return -1571004399;
        }

        public final String toString() {
            return "ORDERED_COUNT_6";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/OrderedCount$ORDERED_COUNT_7;", "Lcom/swiggy/presentation/food/v2/OrderedCount;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ORDERED_COUNT_7 extends OrderedCount {

        @NotNull
        public static final ORDERED_COUNT_7 INSTANCE = new ORDERED_COUNT_7();

        private ORDERED_COUNT_7() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ORDERED_COUNT_7);
        }

        public final int hashCode() {
            return -1571004398;
        }

        public final String toString() {
            return "ORDERED_COUNT_7";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/OrderedCount$ORDERED_COUNT_8;", "Lcom/swiggy/presentation/food/v2/OrderedCount;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ORDERED_COUNT_8 extends OrderedCount {

        @NotNull
        public static final ORDERED_COUNT_8 INSTANCE = new ORDERED_COUNT_8();

        private ORDERED_COUNT_8() {
            super(8, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ORDERED_COUNT_8);
        }

        public final int hashCode() {
            return -1571004397;
        }

        public final String toString() {
            return "ORDERED_COUNT_8";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/OrderedCount$ORDERED_COUNT_9;", "Lcom/swiggy/presentation/food/v2/OrderedCount;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ORDERED_COUNT_9 extends OrderedCount {

        @NotNull
        public static final ORDERED_COUNT_9 INSTANCE = new ORDERED_COUNT_9();

        private ORDERED_COUNT_9() {
            super(9, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ORDERED_COUNT_9);
        }

        public final int hashCode() {
            return -1571004396;
        }

        public final String toString() {
            return "ORDERED_COUNT_9";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/OrderedCount$ORDERED_COUNT_FREQUENT;", "Lcom/swiggy/presentation/food/v2/OrderedCount;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ORDERED_COUNT_FREQUENT extends OrderedCount {

        @NotNull
        public static final ORDERED_COUNT_FREQUENT INSTANCE = new ORDERED_COUNT_FREQUENT();

        private ORDERED_COUNT_FREQUENT() {
            super(10, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ORDERED_COUNT_FREQUENT);
        }

        public final int hashCode() {
            return 2132338323;
        }

        public final String toString() {
            return "ORDERED_COUNT_FREQUENT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/OrderedCount$ORDERED_COUNT_INVALID;", "Lcom/swiggy/presentation/food/v2/OrderedCount;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ORDERED_COUNT_INVALID extends OrderedCount {

        @NotNull
        public static final ORDERED_COUNT_INVALID INSTANCE = new ORDERED_COUNT_INVALID();

        private ORDERED_COUNT_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ORDERED_COUNT_INVALID);
        }

        public final int hashCode() {
            return -1108783758;
        }

        public final String toString() {
            return "ORDERED_COUNT_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/OrderedCount$Unrecognized;", "Lcom/swiggy/presentation/food/v2/OrderedCount;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends OrderedCount {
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

        @Override // com.swiggy.presentation.food.v2.OrderedCount, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27114a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private OrderedCount(int i2) {
        this.f27114a = i2;
    }

    @NotNull
    public static final OrderedCount fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27114a() {
        return this.f27114a;
    }

    public /* synthetic */ OrderedCount(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
