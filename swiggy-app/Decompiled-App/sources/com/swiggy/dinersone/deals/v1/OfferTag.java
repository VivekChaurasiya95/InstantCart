package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\n\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\t\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferTag;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "OFFER_TAG_INVALID", "OFFER_TAG_WEEKDAY", "OFFER_TAG_WEEKEND", "OFFER_TAG_CURRENT", "OFFER_TAG_BASE_WALK_IN", "OFFER_TAG_INVENTORY_WALK_IN", "OFFER_TAG_TIMESLOT_WALK_IN", "OFFER_TAG_EXCLUSIVE", "Unrecognized", "Companion", "Lcom/swiggy/dinersone/deals/v1/OfferTag$OFFER_TAG_BASE_WALK_IN;", "Lcom/swiggy/dinersone/deals/v1/OfferTag$OFFER_TAG_CURRENT;", "Lcom/swiggy/dinersone/deals/v1/OfferTag$OFFER_TAG_EXCLUSIVE;", "Lcom/swiggy/dinersone/deals/v1/OfferTag$OFFER_TAG_INVALID;", "Lcom/swiggy/dinersone/deals/v1/OfferTag$OFFER_TAG_INVENTORY_WALK_IN;", "Lcom/swiggy/dinersone/deals/v1/OfferTag$OFFER_TAG_TIMESLOT_WALK_IN;", "Lcom/swiggy/dinersone/deals/v1/OfferTag$OFFER_TAG_WEEKDAY;", "Lcom/swiggy/dinersone/deals/v1/OfferTag$OFFER_TAG_WEEKEND;", "Lcom/swiggy/dinersone/deals/v1/OfferTag$Unrecognized;", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class OfferTag implements WireEnum {

    @NotNull
    public static final ProtoAdapter<OfferTag> ADAPTER = new t(kotlin.jvm.internal.q.a(OfferTag.class), Syntax.PROTO_3, OFFER_TAG_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26663a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferTag$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/dinersone/deals/v1/OfferTag;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static OfferTag a(int i2) {
            switch (i2) {
                case 0:
                    return OFFER_TAG_INVALID.INSTANCE;
                case 1:
                    return OFFER_TAG_WEEKDAY.INSTANCE;
                case 2:
                    return OFFER_TAG_WEEKEND.INSTANCE;
                case 3:
                    return OFFER_TAG_CURRENT.INSTANCE;
                case 4:
                    return OFFER_TAG_BASE_WALK_IN.INSTANCE;
                case 5:
                    return OFFER_TAG_INVENTORY_WALK_IN.INSTANCE;
                case 6:
                    return OFFER_TAG_TIMESLOT_WALK_IN.INSTANCE;
                case 7:
                    return OFFER_TAG_EXCLUSIVE.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferTag$OFFER_TAG_BASE_WALK_IN;", "Lcom/swiggy/dinersone/deals/v1/OfferTag;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TAG_BASE_WALK_IN extends OfferTag {

        @NotNull
        public static final OFFER_TAG_BASE_WALK_IN INSTANCE = new OFFER_TAG_BASE_WALK_IN();

        private OFFER_TAG_BASE_WALK_IN() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TAG_BASE_WALK_IN);
        }

        public final int hashCode() {
            return -242985717;
        }

        public final String toString() {
            return "OFFER_TAG_BASE_WALK_IN";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferTag$OFFER_TAG_CURRENT;", "Lcom/swiggy/dinersone/deals/v1/OfferTag;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TAG_CURRENT extends OfferTag {

        @NotNull
        public static final OFFER_TAG_CURRENT INSTANCE = new OFFER_TAG_CURRENT();

        private OFFER_TAG_CURRENT() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TAG_CURRENT);
        }

        public final int hashCode() {
            return 2086248827;
        }

        public final String toString() {
            return "OFFER_TAG_CURRENT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferTag$OFFER_TAG_EXCLUSIVE;", "Lcom/swiggy/dinersone/deals/v1/OfferTag;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TAG_EXCLUSIVE extends OfferTag {

        @NotNull
        public static final OFFER_TAG_EXCLUSIVE INSTANCE = new OFFER_TAG_EXCLUSIVE();

        private OFFER_TAG_EXCLUSIVE() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TAG_EXCLUSIVE);
        }

        public final int hashCode() {
            return 164406816;
        }

        public final String toString() {
            return "OFFER_TAG_EXCLUSIVE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferTag$OFFER_TAG_INVALID;", "Lcom/swiggy/dinersone/deals/v1/OfferTag;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TAG_INVALID extends OfferTag {

        @NotNull
        public static final OFFER_TAG_INVALID INSTANCE = new OFFER_TAG_INVALID();

        private OFFER_TAG_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TAG_INVALID);
        }

        public final int hashCode() {
            return -1375873543;
        }

        public final String toString() {
            return "OFFER_TAG_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferTag$OFFER_TAG_INVENTORY_WALK_IN;", "Lcom/swiggy/dinersone/deals/v1/OfferTag;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TAG_INVENTORY_WALK_IN extends OfferTag {

        @NotNull
        public static final OFFER_TAG_INVENTORY_WALK_IN INSTANCE = new OFFER_TAG_INVENTORY_WALK_IN();

        private OFFER_TAG_INVENTORY_WALK_IN() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TAG_INVENTORY_WALK_IN);
        }

        public final int hashCode() {
            return 356027642;
        }

        public final String toString() {
            return "OFFER_TAG_INVENTORY_WALK_IN";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferTag$OFFER_TAG_TIMESLOT_WALK_IN;", "Lcom/swiggy/dinersone/deals/v1/OfferTag;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TAG_TIMESLOT_WALK_IN extends OfferTag {

        @NotNull
        public static final OFFER_TAG_TIMESLOT_WALK_IN INSTANCE = new OFFER_TAG_TIMESLOT_WALK_IN();

        private OFFER_TAG_TIMESLOT_WALK_IN() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TAG_TIMESLOT_WALK_IN);
        }

        public final int hashCode() {
            return 1117617029;
        }

        public final String toString() {
            return "OFFER_TAG_TIMESLOT_WALK_IN";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferTag$OFFER_TAG_WEEKDAY;", "Lcom/swiggy/dinersone/deals/v1/OfferTag;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TAG_WEEKDAY extends OfferTag {

        @NotNull
        public static final OFFER_TAG_WEEKDAY INSTANCE = new OFFER_TAG_WEEKDAY();

        private OFFER_TAG_WEEKDAY() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TAG_WEEKDAY);
        }

        public final int hashCode() {
            return -2108796118;
        }

        public final String toString() {
            return "OFFER_TAG_WEEKDAY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferTag$OFFER_TAG_WEEKEND;", "Lcom/swiggy/dinersone/deals/v1/OfferTag;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TAG_WEEKEND extends OfferTag {

        @NotNull
        public static final OFFER_TAG_WEEKEND INSTANCE = new OFFER_TAG_WEEKEND();

        private OFFER_TAG_WEEKEND() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TAG_WEEKEND);
        }

        public final int hashCode() {
            return -2108794775;
        }

        public final String toString() {
            return "OFFER_TAG_WEEKEND";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferTag$Unrecognized;", "Lcom/swiggy/dinersone/deals/v1/OfferTag;", "", "value", "<init>", "(I)V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends OfferTag {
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

        @Override // com.swiggy.dinersone.deals.v1.OfferTag, com.squareup.wire.WireEnum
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

    private OfferTag(int i2) {
        this.f26663a = i2;
    }

    @NotNull
    public static final OfferTag fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26663a() {
        return this.f26663a;
    }

    public /* synthetic */ OfferTag(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
