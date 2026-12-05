package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000f\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u000e\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"¨\u0006#"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "OFFER_TYPE_INVALID", "OFFER_TYPE_WEEKEND", "OFFER_TYPE_WEEKDAY", "OFFER_TYPE_HAPPY_HOUR", "OFFER_TYPE_EXCLUSIVE", "OFFER_TYPE_GIRF_TOTAL_BILL", "OFFER_TYPE_GIRF_BUFFET", "OFFER_TYPE_PRE_BOOK", "OFFER_TYPE_PREPAID_VOUCHER", "OFFER_TYPE_LIVE_EVENTS", "OFFER_TYPE_PRIME_DEAL", "OFFER_TYPE_BASE_WALK_IN", "OFFER_TYPE_DAY_WALK_IN", "Unrecognized", "Companion", "Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_BASE_WALK_IN;", "Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_DAY_WALK_IN;", "Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_EXCLUSIVE;", "Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_GIRF_BUFFET;", "Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_GIRF_TOTAL_BILL;", "Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_HAPPY_HOUR;", "Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_INVALID;", "Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_LIVE_EVENTS;", "Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_PREPAID_VOUCHER;", "Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_PRE_BOOK;", "Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_PRIME_DEAL;", "Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_WEEKDAY;", "Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_WEEKEND;", "Lcom/swiggy/dinersone/deals/v1/OfferType$Unrecognized;", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class OfferType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<OfferType> ADAPTER = new u(kotlin.jvm.internal.q.a(OfferType.class), Syntax.PROTO_3, OFFER_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26664a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/dinersone/deals/v1/OfferType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static OfferType a(int i2) {
            switch (i2) {
                case 0:
                    return OFFER_TYPE_INVALID.INSTANCE;
                case 1:
                    return OFFER_TYPE_WEEKEND.INSTANCE;
                case 2:
                    return OFFER_TYPE_WEEKDAY.INSTANCE;
                case 3:
                    return OFFER_TYPE_HAPPY_HOUR.INSTANCE;
                case 4:
                    return OFFER_TYPE_EXCLUSIVE.INSTANCE;
                case 5:
                    return OFFER_TYPE_GIRF_TOTAL_BILL.INSTANCE;
                case 6:
                    return OFFER_TYPE_GIRF_BUFFET.INSTANCE;
                case 7:
                    return OFFER_TYPE_PRE_BOOK.INSTANCE;
                case 8:
                    return OFFER_TYPE_PREPAID_VOUCHER.INSTANCE;
                case 9:
                    return OFFER_TYPE_LIVE_EVENTS.INSTANCE;
                case 10:
                    return OFFER_TYPE_PRIME_DEAL.INSTANCE;
                case 11:
                    return OFFER_TYPE_BASE_WALK_IN.INSTANCE;
                case 12:
                    return OFFER_TYPE_DAY_WALK_IN.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_BASE_WALK_IN;", "Lcom/swiggy/dinersone/deals/v1/OfferType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TYPE_BASE_WALK_IN extends OfferType {

        @NotNull
        public static final OFFER_TYPE_BASE_WALK_IN INSTANCE = new OFFER_TYPE_BASE_WALK_IN();

        private OFFER_TYPE_BASE_WALK_IN() {
            super(11, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TYPE_BASE_WALK_IN);
        }

        public final int hashCode() {
            return -1183975843;
        }

        public final String toString() {
            return "OFFER_TYPE_BASE_WALK_IN";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_DAY_WALK_IN;", "Lcom/swiggy/dinersone/deals/v1/OfferType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TYPE_DAY_WALK_IN extends OfferType {

        @NotNull
        public static final OFFER_TYPE_DAY_WALK_IN INSTANCE = new OFFER_TYPE_DAY_WALK_IN();

        private OFFER_TYPE_DAY_WALK_IN() {
            super(12, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TYPE_DAY_WALK_IN);
        }

        public final int hashCode() {
            return -1960543960;
        }

        public final String toString() {
            return "OFFER_TYPE_DAY_WALK_IN";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_EXCLUSIVE;", "Lcom/swiggy/dinersone/deals/v1/OfferType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TYPE_EXCLUSIVE extends OfferType {

        @NotNull
        public static final OFFER_TYPE_EXCLUSIVE INSTANCE = new OFFER_TYPE_EXCLUSIVE();

        private OFFER_TYPE_EXCLUSIVE() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TYPE_EXCLUSIVE);
        }

        public final int hashCode() {
            return -1951607282;
        }

        public final String toString() {
            return "OFFER_TYPE_EXCLUSIVE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_GIRF_BUFFET;", "Lcom/swiggy/dinersone/deals/v1/OfferType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TYPE_GIRF_BUFFET extends OfferType {

        @NotNull
        public static final OFFER_TYPE_GIRF_BUFFET INSTANCE = new OFFER_TYPE_GIRF_BUFFET();

        private OFFER_TYPE_GIRF_BUFFET() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TYPE_GIRF_BUFFET);
        }

        public final int hashCode() {
            return 1654952347;
        }

        public final String toString() {
            return "OFFER_TYPE_GIRF_BUFFET";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_GIRF_TOTAL_BILL;", "Lcom/swiggy/dinersone/deals/v1/OfferType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TYPE_GIRF_TOTAL_BILL extends OfferType {

        @NotNull
        public static final OFFER_TYPE_GIRF_TOTAL_BILL INSTANCE = new OFFER_TYPE_GIRF_TOTAL_BILL();

        private OFFER_TYPE_GIRF_TOTAL_BILL() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TYPE_GIRF_TOTAL_BILL);
        }

        public final int hashCode() {
            return -628556517;
        }

        public final String toString() {
            return "OFFER_TYPE_GIRF_TOTAL_BILL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_HAPPY_HOUR;", "Lcom/swiggy/dinersone/deals/v1/OfferType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TYPE_HAPPY_HOUR extends OfferType {

        @NotNull
        public static final OFFER_TYPE_HAPPY_HOUR INSTANCE = new OFFER_TYPE_HAPPY_HOUR();

        private OFFER_TYPE_HAPPY_HOUR() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TYPE_HAPPY_HOUR);
        }

        public final int hashCode() {
            return -1775736205;
        }

        public final String toString() {
            return "OFFER_TYPE_HAPPY_HOUR";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_INVALID;", "Lcom/swiggy/dinersone/deals/v1/OfferType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TYPE_INVALID extends OfferType {

        @NotNull
        public static final OFFER_TYPE_INVALID INSTANCE = new OFFER_TYPE_INVALID();

        private OFFER_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TYPE_INVALID);
        }

        public final int hashCode() {
            return 744827239;
        }

        public final String toString() {
            return "OFFER_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_LIVE_EVENTS;", "Lcom/swiggy/dinersone/deals/v1/OfferType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TYPE_LIVE_EVENTS extends OfferType {

        @NotNull
        public static final OFFER_TYPE_LIVE_EVENTS INSTANCE = new OFFER_TYPE_LIVE_EVENTS();

        private OFFER_TYPE_LIVE_EVENTS() {
            super(9, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TYPE_LIVE_EVENTS);
        }

        public final int hashCode() {
            return 964225884;
        }

        public final String toString() {
            return "OFFER_TYPE_LIVE_EVENTS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_PREPAID_VOUCHER;", "Lcom/swiggy/dinersone/deals/v1/OfferType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TYPE_PREPAID_VOUCHER extends OfferType {

        @NotNull
        public static final OFFER_TYPE_PREPAID_VOUCHER INSTANCE = new OFFER_TYPE_PREPAID_VOUCHER();

        private OFFER_TYPE_PREPAID_VOUCHER() {
            super(8, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TYPE_PREPAID_VOUCHER);
        }

        public final int hashCode() {
            return -1517210194;
        }

        public final String toString() {
            return "OFFER_TYPE_PREPAID_VOUCHER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_PRE_BOOK;", "Lcom/swiggy/dinersone/deals/v1/OfferType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TYPE_PRE_BOOK extends OfferType {

        @NotNull
        public static final OFFER_TYPE_PRE_BOOK INSTANCE = new OFFER_TYPE_PRE_BOOK();

        private OFFER_TYPE_PRE_BOOK() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TYPE_PRE_BOOK);
        }

        public final int hashCode() {
            return -274655851;
        }

        public final String toString() {
            return "OFFER_TYPE_PRE_BOOK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_PRIME_DEAL;", "Lcom/swiggy/dinersone/deals/v1/OfferType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TYPE_PRIME_DEAL extends OfferType {

        @NotNull
        public static final OFFER_TYPE_PRIME_DEAL INSTANCE = new OFFER_TYPE_PRIME_DEAL();

        private OFFER_TYPE_PRIME_DEAL() {
            super(10, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TYPE_PRIME_DEAL);
        }

        public final int hashCode() {
            return 2030141628;
        }

        public final String toString() {
            return "OFFER_TYPE_PRIME_DEAL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_WEEKDAY;", "Lcom/swiggy/dinersone/deals/v1/OfferType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TYPE_WEEKDAY extends OfferType {

        @NotNull
        public static final OFFER_TYPE_WEEKDAY INSTANCE = new OFFER_TYPE_WEEKDAY();

        private OFFER_TYPE_WEEKDAY() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TYPE_WEEKDAY);
        }

        public final int hashCode() {
            return 11904664;
        }

        public final String toString() {
            return "OFFER_TYPE_WEEKDAY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferType$OFFER_TYPE_WEEKEND;", "Lcom/swiggy/dinersone/deals/v1/OfferType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TYPE_WEEKEND extends OfferType {

        @NotNull
        public static final OFFER_TYPE_WEEKEND INSTANCE = new OFFER_TYPE_WEEKEND();

        private OFFER_TYPE_WEEKEND() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TYPE_WEEKEND);
        }

        public final int hashCode() {
            return 11906007;
        }

        public final String toString() {
            return "OFFER_TYPE_WEEKEND";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferType$Unrecognized;", "Lcom/swiggy/dinersone/deals/v1/OfferType;", "", "value", "<init>", "(I)V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends OfferType {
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

        @Override // com.swiggy.dinersone.deals.v1.OfferType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26663a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private OfferType(int i2) {
        this.f26664a = i2;
    }

    @NotNull
    public static final OfferType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26663a() {
        return this.f26664a;
    }

    public /* synthetic */ OfferType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
