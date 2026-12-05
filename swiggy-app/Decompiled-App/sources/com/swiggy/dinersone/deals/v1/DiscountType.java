package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/DiscountType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "DISCOUNT_TYPE_INVALID", "DISCOUNT_TYPE_PERCENTAGE", "DISCOUNT_TYPE_FLAT", "DISCOUNT_TYPE_FINAL_PRICE", "DISCOUNT_TYPE_FLAT_CASHBACK", "DISCOUNT_TYPE_PERCENTAGE_CASHBACK", "Unrecognized", "Companion", "Lcom/swiggy/dinersone/deals/v1/DiscountType$DISCOUNT_TYPE_FINAL_PRICE;", "Lcom/swiggy/dinersone/deals/v1/DiscountType$DISCOUNT_TYPE_FLAT;", "Lcom/swiggy/dinersone/deals/v1/DiscountType$DISCOUNT_TYPE_FLAT_CASHBACK;", "Lcom/swiggy/dinersone/deals/v1/DiscountType$DISCOUNT_TYPE_INVALID;", "Lcom/swiggy/dinersone/deals/v1/DiscountType$DISCOUNT_TYPE_PERCENTAGE;", "Lcom/swiggy/dinersone/deals/v1/DiscountType$DISCOUNT_TYPE_PERCENTAGE_CASHBACK;", "Lcom/swiggy/dinersone/deals/v1/DiscountType$Unrecognized;", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class DiscountType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<DiscountType> ADAPTER = new j(kotlin.jvm.internal.q.a(DiscountType.class), Syntax.PROTO_3, DISCOUNT_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26658a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/DiscountType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/dinersone/deals/v1/DiscountType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static DiscountType a(int i2) {
            if (i2 == 0) {
                return DISCOUNT_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return DISCOUNT_TYPE_PERCENTAGE.INSTANCE;
            }
            if (i2 == 2) {
                return DISCOUNT_TYPE_FLAT.INSTANCE;
            }
            if (i2 == 3) {
                return DISCOUNT_TYPE_FINAL_PRICE.INSTANCE;
            }
            if (i2 != 4) {
                return i2 != 5 ? new Unrecognized(i2) : DISCOUNT_TYPE_PERCENTAGE_CASHBACK.INSTANCE;
            }
            return DISCOUNT_TYPE_FLAT_CASHBACK.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/DiscountType$DISCOUNT_TYPE_FINAL_PRICE;", "Lcom/swiggy/dinersone/deals/v1/DiscountType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_FINAL_PRICE extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_FINAL_PRICE INSTANCE = new DISCOUNT_TYPE_FINAL_PRICE();

        private DISCOUNT_TYPE_FINAL_PRICE() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_FINAL_PRICE);
        }

        public final int hashCode() {
            return -1584702624;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_FINAL_PRICE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/DiscountType$DISCOUNT_TYPE_FLAT;", "Lcom/swiggy/dinersone/deals/v1/DiscountType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_FLAT extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_FLAT INSTANCE = new DISCOUNT_TYPE_FLAT();

        private DISCOUNT_TYPE_FLAT() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_FLAT);
        }

        public final int hashCode() {
            return -1515514599;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_FLAT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/DiscountType$DISCOUNT_TYPE_FLAT_CASHBACK;", "Lcom/swiggy/dinersone/deals/v1/DiscountType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_FLAT_CASHBACK extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_FLAT_CASHBACK INSTANCE = new DISCOUNT_TYPE_FLAT_CASHBACK();

        private DISCOUNT_TYPE_FLAT_CASHBACK() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_FLAT_CASHBACK);
        }

        public final int hashCode() {
            return -1582733568;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_FLAT_CASHBACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/DiscountType$DISCOUNT_TYPE_INVALID;", "Lcom/swiggy/dinersone/deals/v1/DiscountType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_INVALID extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_INVALID INSTANCE = new DISCOUNT_TYPE_INVALID();

        private DISCOUNT_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_INVALID);
        }

        public final int hashCode() {
            return -1555497929;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/DiscountType$DISCOUNT_TYPE_PERCENTAGE;", "Lcom/swiggy/dinersone/deals/v1/DiscountType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_PERCENTAGE extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_PERCENTAGE INSTANCE = new DISCOUNT_TYPE_PERCENTAGE();

        private DISCOUNT_TYPE_PERCENTAGE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_PERCENTAGE);
        }

        public final int hashCode() {
            return -526564294;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_PERCENTAGE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/DiscountType$DISCOUNT_TYPE_PERCENTAGE_CASHBACK;", "Lcom/swiggy/dinersone/deals/v1/DiscountType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_PERCENTAGE_CASHBACK extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_PERCENTAGE_CASHBACK INSTANCE = new DISCOUNT_TYPE_PERCENTAGE_CASHBACK();

        private DISCOUNT_TYPE_PERCENTAGE_CASHBACK() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_PERCENTAGE_CASHBACK);
        }

        public final int hashCode() {
            return -1875661569;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_PERCENTAGE_CASHBACK";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/DiscountType$Unrecognized;", "Lcom/swiggy/dinersone/deals/v1/DiscountType;", "", "value", "<init>", "(I)V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends DiscountType {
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

        @Override // com.swiggy.dinersone.deals.v1.DiscountType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26658a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private DiscountType(int i2) {
        this.f26658a = i2;
    }

    @NotNull
    public static final DiscountType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26658a() {
        return this.f26658a;
    }

    public /* synthetic */ DiscountType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
