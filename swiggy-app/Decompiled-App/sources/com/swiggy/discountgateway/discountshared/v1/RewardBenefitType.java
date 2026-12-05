package com.swiggy.discountgateway.discountshared.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/RewardBenefitType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "REWARD_BENEFIT_TYPE_INVALID", "REWARD_BENEFIT_TYPE_NONE", "REWARD_BENEFIT_TYPE_STATIC_COUPON", "REWARD_BENEFIT_TYPE_UNIQUE_COUPON", "Unrecognized", "Companion", "Lcom/swiggy/discountgateway/discountshared/v1/RewardBenefitType$REWARD_BENEFIT_TYPE_INVALID;", "Lcom/swiggy/discountgateway/discountshared/v1/RewardBenefitType$REWARD_BENEFIT_TYPE_NONE;", "Lcom/swiggy/discountgateway/discountshared/v1/RewardBenefitType$REWARD_BENEFIT_TYPE_STATIC_COUPON;", "Lcom/swiggy/discountgateway/discountshared/v1/RewardBenefitType$REWARD_BENEFIT_TYPE_UNIQUE_COUPON;", "Lcom/swiggy/discountgateway/discountshared/v1/RewardBenefitType$Unrecognized;", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class RewardBenefitType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<RewardBenefitType> ADAPTER = new j(q.a(RewardBenefitType.class), Syntax.PROTO_3, REWARD_BENEFIT_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26670a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/RewardBenefitType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/discountgateway/discountshared/v1/RewardBenefitType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static RewardBenefitType a(int i2) {
            if (i2 == 0) {
                return REWARD_BENEFIT_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return REWARD_BENEFIT_TYPE_NONE.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : REWARD_BENEFIT_TYPE_UNIQUE_COUPON.INSTANCE;
            }
            return REWARD_BENEFIT_TYPE_STATIC_COUPON.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/RewardBenefitType$REWARD_BENEFIT_TYPE_INVALID;", "Lcom/swiggy/discountgateway/discountshared/v1/RewardBenefitType;", "<init>", "()V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class REWARD_BENEFIT_TYPE_INVALID extends RewardBenefitType {

        @NotNull
        public static final REWARD_BENEFIT_TYPE_INVALID INSTANCE = new REWARD_BENEFIT_TYPE_INVALID();

        private REWARD_BENEFIT_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof REWARD_BENEFIT_TYPE_INVALID);
        }

        public final int hashCode() {
            return -1894177989;
        }

        public final String toString() {
            return "REWARD_BENEFIT_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/RewardBenefitType$REWARD_BENEFIT_TYPE_NONE;", "Lcom/swiggy/discountgateway/discountshared/v1/RewardBenefitType;", "<init>", "()V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class REWARD_BENEFIT_TYPE_NONE extends RewardBenefitType {

        @NotNull
        public static final REWARD_BENEFIT_TYPE_NONE INSTANCE = new REWARD_BENEFIT_TYPE_NONE();

        private REWARD_BENEFIT_TYPE_NONE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof REWARD_BENEFIT_TYPE_NONE);
        }

        public final int hashCode() {
            return -917267372;
        }

        public final String toString() {
            return "REWARD_BENEFIT_TYPE_NONE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/RewardBenefitType$REWARD_BENEFIT_TYPE_STATIC_COUPON;", "Lcom/swiggy/discountgateway/discountshared/v1/RewardBenefitType;", "<init>", "()V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class REWARD_BENEFIT_TYPE_STATIC_COUPON extends RewardBenefitType {

        @NotNull
        public static final REWARD_BENEFIT_TYPE_STATIC_COUPON INSTANCE = new REWARD_BENEFIT_TYPE_STATIC_COUPON();

        private REWARD_BENEFIT_TYPE_STATIC_COUPON() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof REWARD_BENEFIT_TYPE_STATIC_COUPON);
        }

        public final int hashCode() {
            return 210049403;
        }

        public final String toString() {
            return "REWARD_BENEFIT_TYPE_STATIC_COUPON";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/RewardBenefitType$REWARD_BENEFIT_TYPE_UNIQUE_COUPON;", "Lcom/swiggy/discountgateway/discountshared/v1/RewardBenefitType;", "<init>", "()V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class REWARD_BENEFIT_TYPE_UNIQUE_COUPON extends RewardBenefitType {

        @NotNull
        public static final REWARD_BENEFIT_TYPE_UNIQUE_COUPON INSTANCE = new REWARD_BENEFIT_TYPE_UNIQUE_COUPON();

        private REWARD_BENEFIT_TYPE_UNIQUE_COUPON() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof REWARD_BENEFIT_TYPE_UNIQUE_COUPON);
        }

        public final int hashCode() {
            return 1218582200;
        }

        public final String toString() {
            return "REWARD_BENEFIT_TYPE_UNIQUE_COUPON";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/RewardBenefitType$Unrecognized;", "Lcom/swiggy/discountgateway/discountshared/v1/RewardBenefitType;", "", "value", "<init>", "(I)V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends RewardBenefitType {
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

        @Override // com.swiggy.discountgateway.discountshared.v1.RewardBenefitType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26697a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private RewardBenefitType(int i2) {
        this.f26670a = i2;
    }

    @NotNull
    public static final RewardBenefitType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getB() {
        return this.f26670a;
    }

    public /* synthetic */ RewardBenefitType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
