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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000f\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u000e\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"¨\u0006#"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "HEADER_TYPE_V2_INVALID", "HEADER_TYPE_V2_TOP_UP", "HEADER_TYPE_V2_FINAL_PRICE", "HEADER_TYPE_V2_FREEBIE", "HEADER_TYPE_V2_FREE_DELIVERY", "HEADER_TYPE_V2_DEFAULT", "HEADER_TYPE_V2_ONE", "HEADER_TYPE_V2_ONE_LITE", "HEADER_TYPE_V2_OFFER_PACK", "HEADER_TYPE_V2_POCKET_HERO", "HEADER_TYPE_V2_STANDARD_DISCOUNT", "HEADER_TYPE_V2_NEXT_ORDER_BENEFIT", "HEADER_TYPE_V2_CRICKET_MATCH", "Unrecognized", "Companion", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_CRICKET_MATCH;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_DEFAULT;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_FINAL_PRICE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_FREEBIE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_FREE_DELIVERY;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_INVALID;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_NEXT_ORDER_BENEFIT;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_OFFER_PACK;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_ONE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_ONE_LITE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_POCKET_HERO;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_STANDARD_DISCOUNT;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_TOP_UP;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$Unrecognized;", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class HeaderTypeV2 implements WireEnum {

    @NotNull
    public static final ProtoAdapter<HeaderTypeV2> ADAPTER = new g(q.a(HeaderTypeV2.class), Syntax.PROTO_3, HEADER_TYPE_V2_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27149a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static HeaderTypeV2 a(int i2) {
            switch (i2) {
                case 0:
                    return HEADER_TYPE_V2_INVALID.INSTANCE;
                case 1:
                    return HEADER_TYPE_V2_TOP_UP.INSTANCE;
                case 2:
                    return HEADER_TYPE_V2_FINAL_PRICE.INSTANCE;
                case 3:
                    return HEADER_TYPE_V2_FREEBIE.INSTANCE;
                case 4:
                    return HEADER_TYPE_V2_FREE_DELIVERY.INSTANCE;
                case 5:
                    return HEADER_TYPE_V2_DEFAULT.INSTANCE;
                case 6:
                    return HEADER_TYPE_V2_ONE.INSTANCE;
                case 7:
                    return HEADER_TYPE_V2_ONE_LITE.INSTANCE;
                case 8:
                    return HEADER_TYPE_V2_OFFER_PACK.INSTANCE;
                case 9:
                    return HEADER_TYPE_V2_POCKET_HERO.INSTANCE;
                case 10:
                    return HEADER_TYPE_V2_STANDARD_DISCOUNT.INSTANCE;
                case 11:
                    return HEADER_TYPE_V2_NEXT_ORDER_BENEFIT.INSTANCE;
                case 12:
                    return HEADER_TYPE_V2_CRICKET_MATCH.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_CRICKET_MATCH;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class HEADER_TYPE_V2_CRICKET_MATCH extends HeaderTypeV2 {

        @NotNull
        public static final HEADER_TYPE_V2_CRICKET_MATCH INSTANCE = new HEADER_TYPE_V2_CRICKET_MATCH();

        private HEADER_TYPE_V2_CRICKET_MATCH() {
            super(12, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HEADER_TYPE_V2_CRICKET_MATCH);
        }

        public final int hashCode() {
            return -1698334431;
        }

        public final String toString() {
            return "HEADER_TYPE_V2_CRICKET_MATCH";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_DEFAULT;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class HEADER_TYPE_V2_DEFAULT extends HeaderTypeV2 {

        @NotNull
        public static final HEADER_TYPE_V2_DEFAULT INSTANCE = new HEADER_TYPE_V2_DEFAULT();

        private HEADER_TYPE_V2_DEFAULT() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HEADER_TYPE_V2_DEFAULT);
        }

        public final int hashCode() {
            return 1343037195;
        }

        public final String toString() {
            return "HEADER_TYPE_V2_DEFAULT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_FINAL_PRICE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class HEADER_TYPE_V2_FINAL_PRICE extends HeaderTypeV2 {

        @NotNull
        public static final HEADER_TYPE_V2_FINAL_PRICE INSTANCE = new HEADER_TYPE_V2_FINAL_PRICE();

        private HEADER_TYPE_V2_FINAL_PRICE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HEADER_TYPE_V2_FINAL_PRICE);
        }

        public final int hashCode() {
            return 408241386;
        }

        public final String toString() {
            return "HEADER_TYPE_V2_FINAL_PRICE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_FREEBIE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class HEADER_TYPE_V2_FREEBIE extends HeaderTypeV2 {

        @NotNull
        public static final HEADER_TYPE_V2_FREEBIE INSTANCE = new HEADER_TYPE_V2_FREEBIE();

        private HEADER_TYPE_V2_FREEBIE() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HEADER_TYPE_V2_FREEBIE);
        }

        public final int hashCode() {
            return -805566500;
        }

        public final String toString() {
            return "HEADER_TYPE_V2_FREEBIE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_FREE_DELIVERY;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class HEADER_TYPE_V2_FREE_DELIVERY extends HeaderTypeV2 {

        @NotNull
        public static final HEADER_TYPE_V2_FREE_DELIVERY INSTANCE = new HEADER_TYPE_V2_FREE_DELIVERY();

        private HEADER_TYPE_V2_FREE_DELIVERY() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HEADER_TYPE_V2_FREE_DELIVERY);
        }

        public final int hashCode() {
            return -290615855;
        }

        public final String toString() {
            return "HEADER_TYPE_V2_FREE_DELIVERY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_INVALID;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class HEADER_TYPE_V2_INVALID extends HeaderTypeV2 {

        @NotNull
        public static final HEADER_TYPE_V2_INVALID INSTANCE = new HEADER_TYPE_V2_INVALID();

        private HEADER_TYPE_V2_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HEADER_TYPE_V2_INVALID);
        }

        public final int hashCode() {
            return 1758018241;
        }

        public final String toString() {
            return "HEADER_TYPE_V2_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_NEXT_ORDER_BENEFIT;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class HEADER_TYPE_V2_NEXT_ORDER_BENEFIT extends HeaderTypeV2 {

        @NotNull
        public static final HEADER_TYPE_V2_NEXT_ORDER_BENEFIT INSTANCE = new HEADER_TYPE_V2_NEXT_ORDER_BENEFIT();

        private HEADER_TYPE_V2_NEXT_ORDER_BENEFIT() {
            super(11, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HEADER_TYPE_V2_NEXT_ORDER_BENEFIT);
        }

        public final int hashCode() {
            return 1041499376;
        }

        public final String toString() {
            return "HEADER_TYPE_V2_NEXT_ORDER_BENEFIT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_OFFER_PACK;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class HEADER_TYPE_V2_OFFER_PACK extends HeaderTypeV2 {

        @NotNull
        public static final HEADER_TYPE_V2_OFFER_PACK INSTANCE = new HEADER_TYPE_V2_OFFER_PACK();

        private HEADER_TYPE_V2_OFFER_PACK() {
            super(8, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HEADER_TYPE_V2_OFFER_PACK);
        }

        public final int hashCode() {
            return -1981736686;
        }

        public final String toString() {
            return "HEADER_TYPE_V2_OFFER_PACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_ONE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class HEADER_TYPE_V2_ONE extends HeaderTypeV2 {

        @NotNull
        public static final HEADER_TYPE_V2_ONE INSTANCE = new HEADER_TYPE_V2_ONE();

        private HEADER_TYPE_V2_ONE() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HEADER_TYPE_V2_ONE);
        }

        public final int hashCode() {
            return -2036992976;
        }

        public final String toString() {
            return "HEADER_TYPE_V2_ONE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_ONE_LITE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class HEADER_TYPE_V2_ONE_LITE extends HeaderTypeV2 {

        @NotNull
        public static final HEADER_TYPE_V2_ONE_LITE INSTANCE = new HEADER_TYPE_V2_ONE_LITE();

        private HEADER_TYPE_V2_ONE_LITE() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HEADER_TYPE_V2_ONE_LITE);
        }

        public final int hashCode() {
            return 71928669;
        }

        public final String toString() {
            return "HEADER_TYPE_V2_ONE_LITE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_POCKET_HERO;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class HEADER_TYPE_V2_POCKET_HERO extends HeaderTypeV2 {

        @NotNull
        public static final HEADER_TYPE_V2_POCKET_HERO INSTANCE = new HEADER_TYPE_V2_POCKET_HERO();

        private HEADER_TYPE_V2_POCKET_HERO() {
            super(9, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HEADER_TYPE_V2_POCKET_HERO);
        }

        public final int hashCode() {
            return -829047571;
        }

        public final String toString() {
            return "HEADER_TYPE_V2_POCKET_HERO";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_STANDARD_DISCOUNT;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class HEADER_TYPE_V2_STANDARD_DISCOUNT extends HeaderTypeV2 {

        @NotNull
        public static final HEADER_TYPE_V2_STANDARD_DISCOUNT INSTANCE = new HEADER_TYPE_V2_STANDARD_DISCOUNT();

        private HEADER_TYPE_V2_STANDARD_DISCOUNT() {
            super(10, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HEADER_TYPE_V2_STANDARD_DISCOUNT);
        }

        public final int hashCode() {
            return -159978259;
        }

        public final String toString() {
            return "HEADER_TYPE_V2_STANDARD_DISCOUNT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$HEADER_TYPE_V2_TOP_UP;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class HEADER_TYPE_V2_TOP_UP extends HeaderTypeV2 {

        @NotNull
        public static final HEADER_TYPE_V2_TOP_UP INSTANCE = new HEADER_TYPE_V2_TOP_UP();

        private HEADER_TYPE_V2_TOP_UP() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HEADER_TYPE_V2_TOP_UP);
        }

        public final int hashCode() {
            return -320331845;
        }

        public final String toString() {
            return "HEADER_TYPE_V2_TOP_UP";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2$Unrecognized;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;", "", "value", "<init>", "(I)V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends HeaderTypeV2 {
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

        @Override // com.swiggy.rng.growth.offersfoodbusiness.v1.HeaderTypeV2, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27092a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private HeaderTypeV2(int i2) {
        this.f27149a = i2;
    }

    @NotNull
    public static final HeaderTypeV2 fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27092a() {
        return this.f27149a;
    }

    public /* synthetic */ HeaderTypeV2(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
