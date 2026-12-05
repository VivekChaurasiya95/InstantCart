package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000b\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\n\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "AGGREGATED_OFFER_TYPE_INVALID", "AGGREGATED_OFFER_TYPE_WELCOME", "AGGREGATED_OFFER_TYPE_LOYALTY", "AGGREGATED_OFFER_TYPE_TOTAL", "AGGREGATED_OFFER_TYPE_HAPPY_HOUR", "AGGREGATED_OFFER_TYPE_TODAYS", "AGGREGATED_OFFER_TYPE_BASE", "AGGREGATED_OFFER_TYPE_REGULAR", "AGGREGATED_OFFER_TYPE_GIRF", "Unrecognized", "Companion", "Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType$AGGREGATED_OFFER_TYPE_BASE;", "Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType$AGGREGATED_OFFER_TYPE_GIRF;", "Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType$AGGREGATED_OFFER_TYPE_HAPPY_HOUR;", "Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType$AGGREGATED_OFFER_TYPE_INVALID;", "Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType$AGGREGATED_OFFER_TYPE_LOYALTY;", "Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType$AGGREGATED_OFFER_TYPE_REGULAR;", "Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType$AGGREGATED_OFFER_TYPE_TODAYS;", "Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType$AGGREGATED_OFFER_TYPE_TOTAL;", "Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType$AGGREGATED_OFFER_TYPE_WELCOME;", "Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType$Unrecognized;", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class AggregatedOfferType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<AggregatedOfferType> ADAPTER = new a(kotlin.jvm.internal.q.a(AggregatedOfferType.class), Syntax.PROTO_3, AGGREGATED_OFFER_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26656a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType$AGGREGATED_OFFER_TYPE_BASE;", "Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class AGGREGATED_OFFER_TYPE_BASE extends AggregatedOfferType {

        @NotNull
        public static final AGGREGATED_OFFER_TYPE_BASE INSTANCE = new AGGREGATED_OFFER_TYPE_BASE();

        private AGGREGATED_OFFER_TYPE_BASE() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AGGREGATED_OFFER_TYPE_BASE);
        }

        public final int hashCode() {
            return -955333424;
        }

        public final String toString() {
            return "AGGREGATED_OFFER_TYPE_BASE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType$AGGREGATED_OFFER_TYPE_GIRF;", "Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class AGGREGATED_OFFER_TYPE_GIRF extends AggregatedOfferType {

        @NotNull
        public static final AGGREGATED_OFFER_TYPE_GIRF INSTANCE = new AGGREGATED_OFFER_TYPE_GIRF();

        private AGGREGATED_OFFER_TYPE_GIRF() {
            super(8, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AGGREGATED_OFFER_TYPE_GIRF);
        }

        public final int hashCode() {
            return -955176811;
        }

        public final String toString() {
            return "AGGREGATED_OFFER_TYPE_GIRF";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType$AGGREGATED_OFFER_TYPE_HAPPY_HOUR;", "Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class AGGREGATED_OFFER_TYPE_HAPPY_HOUR extends AggregatedOfferType {

        @NotNull
        public static final AGGREGATED_OFFER_TYPE_HAPPY_HOUR INSTANCE = new AGGREGATED_OFFER_TYPE_HAPPY_HOUR();

        private AGGREGATED_OFFER_TYPE_HAPPY_HOUR() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AGGREGATED_OFFER_TYPE_HAPPY_HOUR);
        }

        public final int hashCode() {
            return 1781631682;
        }

        public final String toString() {
            return "AGGREGATED_OFFER_TYPE_HAPPY_HOUR";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType$AGGREGATED_OFFER_TYPE_INVALID;", "Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class AGGREGATED_OFFER_TYPE_INVALID extends AggregatedOfferType {

        @NotNull
        public static final AGGREGATED_OFFER_TYPE_INVALID INSTANCE = new AGGREGATED_OFFER_TYPE_INVALID();

        private AGGREGATED_OFFER_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AGGREGATED_OFFER_TYPE_INVALID);
        }

        public final int hashCode() {
            return 407733112;
        }

        public final String toString() {
            return "AGGREGATED_OFFER_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType$AGGREGATED_OFFER_TYPE_LOYALTY;", "Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class AGGREGATED_OFFER_TYPE_LOYALTY extends AggregatedOfferType {

        @NotNull
        public static final AGGREGATED_OFFER_TYPE_LOYALTY INSTANCE = new AGGREGATED_OFFER_TYPE_LOYALTY();

        private AGGREGATED_OFFER_TYPE_LOYALTY() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AGGREGATED_OFFER_TYPE_LOYALTY);
        }

        public final int hashCode() {
            return -1193323065;
        }

        public final String toString() {
            return "AGGREGATED_OFFER_TYPE_LOYALTY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType$AGGREGATED_OFFER_TYPE_REGULAR;", "Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class AGGREGATED_OFFER_TYPE_REGULAR extends AggregatedOfferType {

        @NotNull
        public static final AGGREGATED_OFFER_TYPE_REGULAR INSTANCE = new AGGREGATED_OFFER_TYPE_REGULAR();

        private AGGREGATED_OFFER_TYPE_REGULAR() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AGGREGATED_OFFER_TYPE_REGULAR);
        }

        public final int hashCode() {
            return -465587939;
        }

        public final String toString() {
            return "AGGREGATED_OFFER_TYPE_REGULAR";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType$AGGREGATED_OFFER_TYPE_TODAYS;", "Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class AGGREGATED_OFFER_TYPE_TODAYS extends AggregatedOfferType {

        @NotNull
        public static final AGGREGATED_OFFER_TYPE_TODAYS INSTANCE = new AGGREGATED_OFFER_TYPE_TODAYS();

        private AGGREGATED_OFFER_TYPE_TODAYS() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AGGREGATED_OFFER_TYPE_TODAYS);
        }

        public final int hashCode() {
            return 1575387025;
        }

        public final String toString() {
            return "AGGREGATED_OFFER_TYPE_TODAYS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType$AGGREGATED_OFFER_TYPE_TOTAL;", "Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class AGGREGATED_OFFER_TYPE_TOTAL extends AggregatedOfferType {

        @NotNull
        public static final AGGREGATED_OFFER_TYPE_TOTAL INSTANCE = new AGGREGATED_OFFER_TYPE_TOTAL();

        private AGGREGATED_OFFER_TYPE_TOTAL() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AGGREGATED_OFFER_TYPE_TOTAL);
        }

        public final int hashCode() {
            return 466476293;
        }

        public final String toString() {
            return "AGGREGATED_OFFER_TYPE_TOTAL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType$AGGREGATED_OFFER_TYPE_WELCOME;", "Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class AGGREGATED_OFFER_TYPE_WELCOME extends AggregatedOfferType {

        @NotNull
        public static final AGGREGATED_OFFER_TYPE_WELCOME INSTANCE = new AGGREGATED_OFFER_TYPE_WELCOME();

        private AGGREGATED_OFFER_TYPE_WELCOME() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AGGREGATED_OFFER_TYPE_WELCOME);
        }

        public final int hashCode() {
            return -318952221;
        }

        public final String toString() {
            return "AGGREGATED_OFFER_TYPE_WELCOME";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static AggregatedOfferType a(int i2) {
            switch (i2) {
                case 0:
                    return AGGREGATED_OFFER_TYPE_INVALID.INSTANCE;
                case 1:
                    return AGGREGATED_OFFER_TYPE_WELCOME.INSTANCE;
                case 2:
                    return AGGREGATED_OFFER_TYPE_LOYALTY.INSTANCE;
                case 3:
                    return AGGREGATED_OFFER_TYPE_TOTAL.INSTANCE;
                case 4:
                    return AGGREGATED_OFFER_TYPE_HAPPY_HOUR.INSTANCE;
                case 5:
                    return AGGREGATED_OFFER_TYPE_TODAYS.INSTANCE;
                case 6:
                    return AGGREGATED_OFFER_TYPE_BASE.INSTANCE;
                case 7:
                    return AGGREGATED_OFFER_TYPE_REGULAR.INSTANCE;
                case 8:
                    return AGGREGATED_OFFER_TYPE_GIRF.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType$Unrecognized;", "Lcom/swiggy/dinersone/deals/v1/AggregatedOfferType;", "", "value", "<init>", "(I)V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends AggregatedOfferType {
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

        @Override // com.swiggy.dinersone.deals.v1.AggregatedOfferType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27025a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private AggregatedOfferType(int i2) {
        this.f26656a = i2;
    }

    @NotNull
    public static final AggregatedOfferType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27025a() {
        return this.f26656a;
    }

    public /* synthetic */ AggregatedOfferType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
