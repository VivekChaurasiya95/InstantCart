package com.swiggy.rng.growth.offersfoodbusiness.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "BENEFIT_TYPE_INVALID", "BENEFIT_TYPE_INSTANT_CART_DISCOUNT", "BENEFIT_TYPE_CASHBACK", "BENEFIT_TYPE_BANK_OFFER", "BENEFIT_TYPE_OFFER", "Unrecognized", "Companion", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType$BENEFIT_TYPE_BANK_OFFER;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType$BENEFIT_TYPE_CASHBACK;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType$BENEFIT_TYPE_INSTANT_CART_DISCOUNT;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType$BENEFIT_TYPE_INVALID;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType$BENEFIT_TYPE_OFFER;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType$Unrecognized;", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class BenefitType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<BenefitType> ADAPTER = new d(q.a(BenefitType.class), Syntax.PROTO_3, BENEFIT_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27147a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType$BENEFIT_TYPE_BANK_OFFER;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BENEFIT_TYPE_BANK_OFFER extends BenefitType {

        @NotNull
        public static final BENEFIT_TYPE_BANK_OFFER INSTANCE = new BENEFIT_TYPE_BANK_OFFER();

        private BENEFIT_TYPE_BANK_OFFER() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BENEFIT_TYPE_BANK_OFFER);
        }

        public final int hashCode() {
            return 257693544;
        }

        public final String toString() {
            return "BENEFIT_TYPE_BANK_OFFER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType$BENEFIT_TYPE_CASHBACK;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BENEFIT_TYPE_CASHBACK extends BenefitType {

        @NotNull
        public static final BENEFIT_TYPE_CASHBACK INSTANCE = new BENEFIT_TYPE_CASHBACK();

        private BENEFIT_TYPE_CASHBACK() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BENEFIT_TYPE_CASHBACK);
        }

        public final int hashCode() {
            return 1663582025;
        }

        public final String toString() {
            return "BENEFIT_TYPE_CASHBACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType$BENEFIT_TYPE_INSTANT_CART_DISCOUNT;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BENEFIT_TYPE_INSTANT_CART_DISCOUNT extends BenefitType {

        @NotNull
        public static final BENEFIT_TYPE_INSTANT_CART_DISCOUNT INSTANCE = new BENEFIT_TYPE_INSTANT_CART_DISCOUNT();

        private BENEFIT_TYPE_INSTANT_CART_DISCOUNT() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BENEFIT_TYPE_INSTANT_CART_DISCOUNT);
        }

        public final int hashCode() {
            return 2131802419;
        }

        public final String toString() {
            return "BENEFIT_TYPE_INSTANT_CART_DISCOUNT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType$BENEFIT_TYPE_INVALID;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BENEFIT_TYPE_INVALID extends BenefitType {

        @NotNull
        public static final BENEFIT_TYPE_INVALID INSTANCE = new BENEFIT_TYPE_INVALID();

        private BENEFIT_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BENEFIT_TYPE_INVALID);
        }

        public final int hashCode() {
            return 1597016904;
        }

        public final String toString() {
            return "BENEFIT_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType$BENEFIT_TYPE_OFFER;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BENEFIT_TYPE_OFFER extends BenefitType {

        @NotNull
        public static final BENEFIT_TYPE_OFFER INSTANCE = new BENEFIT_TYPE_OFFER();

        private BENEFIT_TYPE_OFFER() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BENEFIT_TYPE_OFFER);
        }

        public final int hashCode() {
            return 2480109;
        }

        public final String toString() {
            return "BENEFIT_TYPE_OFFER";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static BenefitType a(int i2) {
            if (i2 == 0) {
                return BENEFIT_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return BENEFIT_TYPE_INSTANT_CART_DISCOUNT.INSTANCE;
            }
            if (i2 == 2) {
                return BENEFIT_TYPE_CASHBACK.INSTANCE;
            }
            if (i2 != 3) {
                return i2 != 4 ? new Unrecognized(i2) : BENEFIT_TYPE_OFFER.INSTANCE;
            }
            return BENEFIT_TYPE_BANK_OFFER.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType$Unrecognized;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BenefitType;", "", "value", "<init>", "(I)V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends BenefitType {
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

        @Override // com.swiggy.rng.growth.offersfoodbusiness.v1.BenefitType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27147a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private BenefitType(int i2) {
        this.f27147a = i2;
    }

    @NotNull
    public static final BenefitType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27147a() {
        return this.f27147a;
    }

    public /* synthetic */ BenefitType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
