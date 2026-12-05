package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferAvailability;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "OFFER_AVAILABILITY_INVALID", "OFFER_AVAILABILITY_AVAILABLE_LATER", "OFFER_AVAILABILITY_AVAILABLE_TODAY", "OFFER_AVAILABILITY_FILLING_FAST", "OFFER_AVAILABILITY_PRE_BOOK_NOW", "OFFER_AVAILABILITY_SOLD_FOR_TODAY", "Unrecognized", "Companion", "Lcom/swiggy/dinersone/deals/v1/OfferAvailability$OFFER_AVAILABILITY_AVAILABLE_LATER;", "Lcom/swiggy/dinersone/deals/v1/OfferAvailability$OFFER_AVAILABILITY_AVAILABLE_TODAY;", "Lcom/swiggy/dinersone/deals/v1/OfferAvailability$OFFER_AVAILABILITY_FILLING_FAST;", "Lcom/swiggy/dinersone/deals/v1/OfferAvailability$OFFER_AVAILABILITY_INVALID;", "Lcom/swiggy/dinersone/deals/v1/OfferAvailability$OFFER_AVAILABILITY_PRE_BOOK_NOW;", "Lcom/swiggy/dinersone/deals/v1/OfferAvailability$OFFER_AVAILABILITY_SOLD_FOR_TODAY;", "Lcom/swiggy/dinersone/deals/v1/OfferAvailability$Unrecognized;", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class OfferAvailability implements WireEnum {

    @NotNull
    public static final ProtoAdapter<OfferAvailability> ADAPTER = new q(kotlin.jvm.internal.q.a(OfferAvailability.class), Syntax.PROTO_3, OFFER_AVAILABILITY_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26661a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferAvailability$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/dinersone/deals/v1/OfferAvailability;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static OfferAvailability a(int i2) {
            if (i2 == 0) {
                return OFFER_AVAILABILITY_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return OFFER_AVAILABILITY_AVAILABLE_LATER.INSTANCE;
            }
            if (i2 == 2) {
                return OFFER_AVAILABILITY_AVAILABLE_TODAY.INSTANCE;
            }
            if (i2 == 3) {
                return OFFER_AVAILABILITY_FILLING_FAST.INSTANCE;
            }
            if (i2 != 4) {
                return i2 != 5 ? new Unrecognized(i2) : OFFER_AVAILABILITY_SOLD_FOR_TODAY.INSTANCE;
            }
            return OFFER_AVAILABILITY_PRE_BOOK_NOW.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferAvailability$OFFER_AVAILABILITY_AVAILABLE_LATER;", "Lcom/swiggy/dinersone/deals/v1/OfferAvailability;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_AVAILABILITY_AVAILABLE_LATER extends OfferAvailability {

        @NotNull
        public static final OFFER_AVAILABILITY_AVAILABLE_LATER INSTANCE = new OFFER_AVAILABILITY_AVAILABLE_LATER();

        private OFFER_AVAILABILITY_AVAILABLE_LATER() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_AVAILABILITY_AVAILABLE_LATER);
        }

        public final int hashCode() {
            return 2118717510;
        }

        public final String toString() {
            return "OFFER_AVAILABILITY_AVAILABLE_LATER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferAvailability$OFFER_AVAILABILITY_AVAILABLE_TODAY;", "Lcom/swiggy/dinersone/deals/v1/OfferAvailability;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_AVAILABILITY_AVAILABLE_TODAY extends OfferAvailability {

        @NotNull
        public static final OFFER_AVAILABILITY_AVAILABLE_TODAY INSTANCE = new OFFER_AVAILABILITY_AVAILABLE_TODAY();

        private OFFER_AVAILABILITY_AVAILABLE_TODAY() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_AVAILABILITY_AVAILABLE_TODAY);
        }

        public final int hashCode() {
            return 2126507259;
        }

        public final String toString() {
            return "OFFER_AVAILABILITY_AVAILABLE_TODAY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferAvailability$OFFER_AVAILABILITY_FILLING_FAST;", "Lcom/swiggy/dinersone/deals/v1/OfferAvailability;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_AVAILABILITY_FILLING_FAST extends OfferAvailability {

        @NotNull
        public static final OFFER_AVAILABILITY_FILLING_FAST INSTANCE = new OFFER_AVAILABILITY_FILLING_FAST();

        private OFFER_AVAILABILITY_FILLING_FAST() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_AVAILABILITY_FILLING_FAST);
        }

        public final int hashCode() {
            return -267522996;
        }

        public final String toString() {
            return "OFFER_AVAILABILITY_FILLING_FAST";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferAvailability$OFFER_AVAILABILITY_INVALID;", "Lcom/swiggy/dinersone/deals/v1/OfferAvailability;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_AVAILABILITY_INVALID extends OfferAvailability {

        @NotNull
        public static final OFFER_AVAILABILITY_INVALID INSTANCE = new OFFER_AVAILABILITY_INVALID();

        private OFFER_AVAILABILITY_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_AVAILABILITY_INVALID);
        }

        public final int hashCode() {
            return -766437177;
        }

        public final String toString() {
            return "OFFER_AVAILABILITY_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferAvailability$OFFER_AVAILABILITY_PRE_BOOK_NOW;", "Lcom/swiggy/dinersone/deals/v1/OfferAvailability;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_AVAILABILITY_PRE_BOOK_NOW extends OfferAvailability {

        @NotNull
        public static final OFFER_AVAILABILITY_PRE_BOOK_NOW INSTANCE = new OFFER_AVAILABILITY_PRE_BOOK_NOW();

        private OFFER_AVAILABILITY_PRE_BOOK_NOW() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_AVAILABILITY_PRE_BOOK_NOW);
        }

        public final int hashCode() {
            return 913395116;
        }

        public final String toString() {
            return "OFFER_AVAILABILITY_PRE_BOOK_NOW";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferAvailability$OFFER_AVAILABILITY_SOLD_FOR_TODAY;", "Lcom/swiggy/dinersone/deals/v1/OfferAvailability;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_AVAILABILITY_SOLD_FOR_TODAY extends OfferAvailability {

        @NotNull
        public static final OFFER_AVAILABILITY_SOLD_FOR_TODAY INSTANCE = new OFFER_AVAILABILITY_SOLD_FOR_TODAY();

        private OFFER_AVAILABILITY_SOLD_FOR_TODAY() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_AVAILABILITY_SOLD_FOR_TODAY);
        }

        public final int hashCode() {
            return -1549050512;
        }

        public final String toString() {
            return "OFFER_AVAILABILITY_SOLD_FOR_TODAY";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferAvailability$Unrecognized;", "Lcom/swiggy/dinersone/deals/v1/OfferAvailability;", "", "value", "<init>", "(I)V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends OfferAvailability {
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

        @Override // com.swiggy.dinersone.deals.v1.OfferAvailability, com.squareup.wire.WireEnum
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

    private OfferAvailability(int i2) {
        this.f26661a = i2;
    }

    @NotNull
    public static final OfferAvailability fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26663a() {
        return this.f26661a;
    }

    public /* synthetic */ OfferAvailability(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
