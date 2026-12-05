package com.swiggy.rng.growth.offersfoodbusiness.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0016\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0015\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0¨\u00061"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "DISCOUNT_TYPE_INVALID", "DISCOUNT_TYPE_FLAT", "DISCOUNT_TYPE_PERCENT", "DISCOUNT_TYPE_FREEBIE", "DISCOUNT_TYPE_FREE_DELIVERY", "DISCOUNT_TYPE_BXGY", "DISCOUNT_TYPE_FINAL_PRICE", "DISCOUNT_TYPE_COMBO", "DISCOUNT_TYPE_FLAT_CASHBACK", "DISCOUNT_TYPE_PERCENTAGE_CASHBACK", "DISCOUNT_TYPE_FREE_PACKAGING", "DISCOUNT_TYPE_CONVENIENCE_FEE", "DISCOUNT_TYPE_NOT_APPLICABLE", "DISCOUNT_TYPE_EXPRESS_FEE", "DISCOUNT_TYPE_BASE_CONVENIENCE_FEE", "DISCOUNT_TYPE_RAIN_CONVENIENCE_FEE", "DISCOUNT_TYPE_RAIN_WEATHER_FEE", "DISCOUNT_TYPE_ANCHOR_PRICE", "DISCOUNT_TYPE_SLASHED_PRICE", "DISCOUNT_TYPE_PAY_ON_DELIVERY_FEE", "Unrecognized", "Companion", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_ANCHOR_PRICE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_BASE_CONVENIENCE_FEE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_BXGY;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_COMBO;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_CONVENIENCE_FEE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_EXPRESS_FEE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_FINAL_PRICE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_FLAT;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_FLAT_CASHBACK;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_FREEBIE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_FREE_DELIVERY;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_FREE_PACKAGING;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_INVALID;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_NOT_APPLICABLE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_PAY_ON_DELIVERY_FEE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_PERCENT;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_PERCENTAGE_CASHBACK;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_RAIN_CONVENIENCE_FEE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_RAIN_WEATHER_FEE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_SLASHED_PRICE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$Unrecognized;", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class DiscountType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<DiscountType> ADAPTER = new f(q.a(DiscountType.class), Syntax.PROTO_3, DISCOUNT_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27148a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static DiscountType a(int i2) {
            switch (i2) {
                case 0:
                    return DISCOUNT_TYPE_INVALID.INSTANCE;
                case 1:
                    return DISCOUNT_TYPE_FLAT.INSTANCE;
                case 2:
                    return DISCOUNT_TYPE_PERCENT.INSTANCE;
                case 3:
                    return DISCOUNT_TYPE_FREEBIE.INSTANCE;
                case 4:
                    return DISCOUNT_TYPE_FREE_DELIVERY.INSTANCE;
                case 5:
                    return DISCOUNT_TYPE_BXGY.INSTANCE;
                case 6:
                    return DISCOUNT_TYPE_FINAL_PRICE.INSTANCE;
                case 7:
                    return DISCOUNT_TYPE_COMBO.INSTANCE;
                case 8:
                    return DISCOUNT_TYPE_FLAT_CASHBACK.INSTANCE;
                case 9:
                    return DISCOUNT_TYPE_PERCENTAGE_CASHBACK.INSTANCE;
                case 10:
                    return DISCOUNT_TYPE_FREE_PACKAGING.INSTANCE;
                case 11:
                    return DISCOUNT_TYPE_CONVENIENCE_FEE.INSTANCE;
                case 12:
                    return DISCOUNT_TYPE_NOT_APPLICABLE.INSTANCE;
                case 13:
                    return DISCOUNT_TYPE_EXPRESS_FEE.INSTANCE;
                case 14:
                    return DISCOUNT_TYPE_BASE_CONVENIENCE_FEE.INSTANCE;
                case 15:
                    return DISCOUNT_TYPE_RAIN_CONVENIENCE_FEE.INSTANCE;
                case 16:
                    return DISCOUNT_TYPE_RAIN_WEATHER_FEE.INSTANCE;
                case 17:
                    return DISCOUNT_TYPE_ANCHOR_PRICE.INSTANCE;
                case 18:
                    return DISCOUNT_TYPE_SLASHED_PRICE.INSTANCE;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    return DISCOUNT_TYPE_PAY_ON_DELIVERY_FEE.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_ANCHOR_PRICE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_ANCHOR_PRICE extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_ANCHOR_PRICE INSTANCE = new DISCOUNT_TYPE_ANCHOR_PRICE();

        private DISCOUNT_TYPE_ANCHOR_PRICE() {
            super(17, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_ANCHOR_PRICE);
        }

        public final int hashCode() {
            return 1307445192;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_ANCHOR_PRICE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_BASE_CONVENIENCE_FEE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_BASE_CONVENIENCE_FEE extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_BASE_CONVENIENCE_FEE INSTANCE = new DISCOUNT_TYPE_BASE_CONVENIENCE_FEE();

        private DISCOUNT_TYPE_BASE_CONVENIENCE_FEE() {
            super(14, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_BASE_CONVENIENCE_FEE);
        }

        public final int hashCode() {
            return 192607033;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_BASE_CONVENIENCE_FEE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_BXGY;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_BXGY extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_BXGY INSTANCE = new DISCOUNT_TYPE_BXGY();

        private DISCOUNT_TYPE_BXGY() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_BXGY);
        }

        public final int hashCode() {
            return -2075009679;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_BXGY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_COMBO;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_COMBO extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_COMBO INSTANCE = new DISCOUNT_TYPE_COMBO();

        private DISCOUNT_TYPE_COMBO() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_COMBO);
        }

        public final int hashCode() {
            return 99869925;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_COMBO";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_CONVENIENCE_FEE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_CONVENIENCE_FEE extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_CONVENIENCE_FEE INSTANCE = new DISCOUNT_TYPE_CONVENIENCE_FEE();

        private DISCOUNT_TYPE_CONVENIENCE_FEE() {
            super(11, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_CONVENIENCE_FEE);
        }

        public final int hashCode() {
            return 1400392629;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_CONVENIENCE_FEE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_EXPRESS_FEE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_EXPRESS_FEE extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_EXPRESS_FEE INSTANCE = new DISCOUNT_TYPE_EXPRESS_FEE();

        private DISCOUNT_TYPE_EXPRESS_FEE() {
            super(13, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_EXPRESS_FEE);
        }

        public final int hashCode() {
            return 1594632238;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_EXPRESS_FEE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_FINAL_PRICE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_FINAL_PRICE extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_FINAL_PRICE INSTANCE = new DISCOUNT_TYPE_FINAL_PRICE();

        private DISCOUNT_TYPE_FINAL_PRICE() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_FINAL_PRICE);
        }

        public final int hashCode() {
            return 465306423;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_FINAL_PRICE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_FLAT;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_FLAT extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_FLAT INSTANCE = new DISCOUNT_TYPE_FLAT();

        private DISCOUNT_TYPE_FLAT() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_FLAT);
        }

        public final int hashCode() {
            return -2074902238;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_FLAT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_FLAT_CASHBACK;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_FLAT_CASHBACK extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_FLAT_CASHBACK INSTANCE = new DISCOUNT_TYPE_FLAT_CASHBACK();

        private DISCOUNT_TYPE_FLAT_CASHBACK() {
            super(8, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_FLAT_CASHBACK);
        }

        public final int hashCode() {
            return 1380939031;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_FLAT_CASHBACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_FREEBIE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_FREEBIE extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_FREEBIE INSTANCE = new DISCOUNT_TYPE_FREEBIE();

        private DISCOUNT_TYPE_FREEBIE() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_FREEBIE);
        }

        public final int hashCode() {
            return -68160343;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_FREEBIE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_FREE_DELIVERY;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_FREE_DELIVERY extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_FREE_DELIVERY INSTANCE = new DISCOUNT_TYPE_FREE_DELIVERY();

        private DISCOUNT_TYPE_FREE_DELIVERY() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_FREE_DELIVERY);
        }

        public final int hashCode() {
            return -1285690146;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_FREE_DELIVERY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_FREE_PACKAGING;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_FREE_PACKAGING extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_FREE_PACKAGING INSTANCE = new DISCOUNT_TYPE_FREE_PACKAGING();

        private DISCOUNT_TYPE_FREE_PACKAGING() {
            super(10, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_FREE_PACKAGING);
        }

        public final int hashCode() {
            return 842703801;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_FREE_PACKAGING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_INVALID;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
            return -1799542898;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_NOT_APPLICABLE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_NOT_APPLICABLE extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_NOT_APPLICABLE INSTANCE = new DISCOUNT_TYPE_NOT_APPLICABLE();

        private DISCOUNT_TYPE_NOT_APPLICABLE() {
            super(12, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_NOT_APPLICABLE);
        }

        public final int hashCode() {
            return 1453380372;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_NOT_APPLICABLE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_PAY_ON_DELIVERY_FEE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_PAY_ON_DELIVERY_FEE extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_PAY_ON_DELIVERY_FEE INSTANCE = new DISCOUNT_TYPE_PAY_ON_DELIVERY_FEE();

        private DISCOUNT_TYPE_PAY_ON_DELIVERY_FEE() {
            super(19, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_PAY_ON_DELIVERY_FEE);
        }

        public final int hashCode() {
            return -87090053;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_PAY_ON_DELIVERY_FEE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_PERCENT;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_PERCENT extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_PERCENT INSTANCE = new DISCOUNT_TYPE_PERCENT();

        private DISCOUNT_TYPE_PERCENT() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_PERCENT);
        }

        public final int hashCode() {
            return -143287844;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_PERCENT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_PERCENTAGE_CASHBACK;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_PERCENTAGE_CASHBACK extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_PERCENTAGE_CASHBACK INSTANCE = new DISCOUNT_TYPE_PERCENTAGE_CASHBACK();

        private DISCOUNT_TYPE_PERCENTAGE_CASHBACK() {
            super(9, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_PERCENTAGE_CASHBACK);
        }

        public final int hashCode() {
            return 71732694;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_PERCENTAGE_CASHBACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_RAIN_CONVENIENCE_FEE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_RAIN_CONVENIENCE_FEE extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_RAIN_CONVENIENCE_FEE INSTANCE = new DISCOUNT_TYPE_RAIN_CONVENIENCE_FEE();

        private DISCOUNT_TYPE_RAIN_CONVENIENCE_FEE() {
            super(15, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_RAIN_CONVENIENCE_FEE);
        }

        public final int hashCode() {
            return -1377938948;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_RAIN_CONVENIENCE_FEE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_RAIN_WEATHER_FEE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_RAIN_WEATHER_FEE extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_RAIN_WEATHER_FEE INSTANCE = new DISCOUNT_TYPE_RAIN_WEATHER_FEE();

        private DISCOUNT_TYPE_RAIN_WEATHER_FEE() {
            super(16, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_RAIN_WEATHER_FEE);
        }

        public final int hashCode() {
            return -458739591;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_RAIN_WEATHER_FEE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$DISCOUNT_TYPE_SLASHED_PRICE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISCOUNT_TYPE_SLASHED_PRICE extends DiscountType {

        @NotNull
        public static final DISCOUNT_TYPE_SLASHED_PRICE INSTANCE = new DISCOUNT_TYPE_SLASHED_PRICE();

        private DISCOUNT_TYPE_SLASHED_PRICE() {
            super(18, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISCOUNT_TYPE_SLASHED_PRICE);
        }

        public final int hashCode() {
            return -1410420131;
        }

        public final String toString() {
            return "DISCOUNT_TYPE_SLASHED_PRICE";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType$Unrecognized;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountType;", "", "value", "<init>", "(I)V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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

        @Override // com.swiggy.rng.growth.offersfoodbusiness.v1.DiscountType, com.squareup.wire.WireEnum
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

    private DiscountType(int i2) {
        this.f27148a = i2;
    }

    @NotNull
    public static final DiscountType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getB() {
        return this.f27148a;
    }

    public /* synthetic */ DiscountType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
