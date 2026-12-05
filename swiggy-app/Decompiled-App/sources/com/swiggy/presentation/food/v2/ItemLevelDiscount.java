package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/presentation/food/v2/ItemLevelDiscount;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ITEM_LEVEL_DISCOUNT_INVALID", "ITEM_LEVEL_DISCOUNT_B1G1", "ITEM_LEVEL_DISCOUNT_B1G2", "ITEM_LEVEL_DISCOUNT_B2G1", "ITEM_LEVEL_DISCOUNT_B2G2", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/ItemLevelDiscount$ITEM_LEVEL_DISCOUNT_B1G1;", "Lcom/swiggy/presentation/food/v2/ItemLevelDiscount$ITEM_LEVEL_DISCOUNT_B1G2;", "Lcom/swiggy/presentation/food/v2/ItemLevelDiscount$ITEM_LEVEL_DISCOUNT_B2G1;", "Lcom/swiggy/presentation/food/v2/ItemLevelDiscount$ITEM_LEVEL_DISCOUNT_B2G2;", "Lcom/swiggy/presentation/food/v2/ItemLevelDiscount$ITEM_LEVEL_DISCOUNT_INVALID;", "Lcom/swiggy/presentation/food/v2/ItemLevelDiscount$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ItemLevelDiscount implements WireEnum {

    @NotNull
    public static final ProtoAdapter<ItemLevelDiscount> ADAPTER = new c6(kotlin.jvm.internal.q.a(ItemLevelDiscount.class), Syntax.PROTO_3, ITEM_LEVEL_DISCOUNT_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27104a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/ItemLevelDiscount$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/ItemLevelDiscount;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static ItemLevelDiscount a(int i2) {
            if (i2 == 0) {
                return ITEM_LEVEL_DISCOUNT_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return ITEM_LEVEL_DISCOUNT_B1G1.INSTANCE;
            }
            if (i2 == 2) {
                return ITEM_LEVEL_DISCOUNT_B1G2.INSTANCE;
            }
            if (i2 != 3) {
                return i2 != 4 ? new Unrecognized(i2) : ITEM_LEVEL_DISCOUNT_B2G2.INSTANCE;
            }
            return ITEM_LEVEL_DISCOUNT_B2G1.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/ItemLevelDiscount$ITEM_LEVEL_DISCOUNT_B1G1;", "Lcom/swiggy/presentation/food/v2/ItemLevelDiscount;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ITEM_LEVEL_DISCOUNT_B1G1 extends ItemLevelDiscount {

        @NotNull
        public static final ITEM_LEVEL_DISCOUNT_B1G1 INSTANCE = new ITEM_LEVEL_DISCOUNT_B1G1();

        private ITEM_LEVEL_DISCOUNT_B1G1() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ITEM_LEVEL_DISCOUNT_B1G1);
        }

        public final int hashCode() {
            return 162933045;
        }

        public final String toString() {
            return "ITEM_LEVEL_DISCOUNT_B1G1";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/ItemLevelDiscount$ITEM_LEVEL_DISCOUNT_B1G2;", "Lcom/swiggy/presentation/food/v2/ItemLevelDiscount;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ITEM_LEVEL_DISCOUNT_B1G2 extends ItemLevelDiscount {

        @NotNull
        public static final ITEM_LEVEL_DISCOUNT_B1G2 INSTANCE = new ITEM_LEVEL_DISCOUNT_B1G2();

        private ITEM_LEVEL_DISCOUNT_B1G2() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ITEM_LEVEL_DISCOUNT_B1G2);
        }

        public final int hashCode() {
            return 162933046;
        }

        public final String toString() {
            return "ITEM_LEVEL_DISCOUNT_B1G2";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/ItemLevelDiscount$ITEM_LEVEL_DISCOUNT_B2G1;", "Lcom/swiggy/presentation/food/v2/ItemLevelDiscount;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ITEM_LEVEL_DISCOUNT_B2G1 extends ItemLevelDiscount {

        @NotNull
        public static final ITEM_LEVEL_DISCOUNT_B2G1 INSTANCE = new ITEM_LEVEL_DISCOUNT_B2G1();

        private ITEM_LEVEL_DISCOUNT_B2G1() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ITEM_LEVEL_DISCOUNT_B2G1);
        }

        public final int hashCode() {
            return 162934006;
        }

        public final String toString() {
            return "ITEM_LEVEL_DISCOUNT_B2G1";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/ItemLevelDiscount$ITEM_LEVEL_DISCOUNT_B2G2;", "Lcom/swiggy/presentation/food/v2/ItemLevelDiscount;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ITEM_LEVEL_DISCOUNT_B2G2 extends ItemLevelDiscount {

        @NotNull
        public static final ITEM_LEVEL_DISCOUNT_B2G2 INSTANCE = new ITEM_LEVEL_DISCOUNT_B2G2();

        private ITEM_LEVEL_DISCOUNT_B2G2() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ITEM_LEVEL_DISCOUNT_B2G2);
        }

        public final int hashCode() {
            return 162934007;
        }

        public final String toString() {
            return "ITEM_LEVEL_DISCOUNT_B2G2";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/ItemLevelDiscount$ITEM_LEVEL_DISCOUNT_INVALID;", "Lcom/swiggy/presentation/food/v2/ItemLevelDiscount;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ITEM_LEVEL_DISCOUNT_INVALID extends ItemLevelDiscount {

        @NotNull
        public static final ITEM_LEVEL_DISCOUNT_INVALID INSTANCE = new ITEM_LEVEL_DISCOUNT_INVALID();

        private ITEM_LEVEL_DISCOUNT_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ITEM_LEVEL_DISCOUNT_INVALID);
        }

        public final int hashCode() {
            return -907459493;
        }

        public final String toString() {
            return "ITEM_LEVEL_DISCOUNT_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/ItemLevelDiscount$Unrecognized;", "Lcom/swiggy/presentation/food/v2/ItemLevelDiscount;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends ItemLevelDiscount {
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

        @Override // com.swiggy.presentation.food.v2.ItemLevelDiscount, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27104a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private ItemLevelDiscount(int i2) {
        this.f27104a = i2;
    }

    @NotNull
    public static final ItemLevelDiscount fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27104a() {
        return this.f27104a;
    }

    public /* synthetic */ ItemLevelDiscount(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
