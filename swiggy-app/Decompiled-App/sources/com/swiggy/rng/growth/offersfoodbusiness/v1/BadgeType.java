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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "BADGE_TYPE_INVALID", "BADGE_TYPE_NOW_ON_ONE", "BADGE_TYPE_ONE_LITE", "BADGE_TYPE_OFFER_PACK", "BADGE_TYPE_ONE_BLACK", "Unrecognized", "Companion", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType$BADGE_TYPE_INVALID;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType$BADGE_TYPE_NOW_ON_ONE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType$BADGE_TYPE_OFFER_PACK;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType$BADGE_TYPE_ONE_BLACK;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType$BADGE_TYPE_ONE_LITE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType$Unrecognized;", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class BadgeType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<BadgeType> ADAPTER = new c(q.a(BadgeType.class), Syntax.PROTO_3, BADGE_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27146a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType$BADGE_TYPE_INVALID;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_TYPE_INVALID extends BadgeType {

        @NotNull
        public static final BADGE_TYPE_INVALID INSTANCE = new BADGE_TYPE_INVALID();

        private BADGE_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_TYPE_INVALID);
        }

        public final int hashCode() {
            return -288134416;
        }

        public final String toString() {
            return "BADGE_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType$BADGE_TYPE_NOW_ON_ONE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_TYPE_NOW_ON_ONE extends BadgeType {

        @NotNull
        public static final BADGE_TYPE_NOW_ON_ONE INSTANCE = new BADGE_TYPE_NOW_ON_ONE();

        private BADGE_TYPE_NOW_ON_ONE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_TYPE_NOW_ON_ONE);
        }

        public final int hashCode() {
            return 1726720470;
        }

        public final String toString() {
            return "BADGE_TYPE_NOW_ON_ONE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType$BADGE_TYPE_OFFER_PACK;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_TYPE_OFFER_PACK extends BadgeType {

        @NotNull
        public static final BADGE_TYPE_OFFER_PACK INSTANCE = new BADGE_TYPE_OFFER_PACK();

        private BADGE_TYPE_OFFER_PACK() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_TYPE_OFFER_PACK);
        }

        public final int hashCode() {
            return -444709245;
        }

        public final String toString() {
            return "BADGE_TYPE_OFFER_PACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType$BADGE_TYPE_ONE_BLACK;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_TYPE_ONE_BLACK extends BadgeType {

        @NotNull
        public static final BADGE_TYPE_ONE_BLACK INSTANCE = new BADGE_TYPE_ONE_BLACK();

        private BADGE_TYPE_ONE_BLACK() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_TYPE_ONE_BLACK);
        }

        public final int hashCode() {
            return -1332024449;
        }

        public final String toString() {
            return "BADGE_TYPE_ONE_BLACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType$BADGE_TYPE_ONE_LITE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_TYPE_ONE_LITE extends BadgeType {

        @NotNull
        public static final BADGE_TYPE_ONE_LITE INSTANCE = new BADGE_TYPE_ONE_LITE();

        private BADGE_TYPE_ONE_LITE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_TYPE_ONE_LITE);
        }

        public final int hashCode() {
            return 1065705742;
        }

        public final String toString() {
            return "BADGE_TYPE_ONE_LITE";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static BadgeType a(int i2) {
            if (i2 == 0) {
                return BADGE_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return BADGE_TYPE_NOW_ON_ONE.INSTANCE;
            }
            if (i2 == 2) {
                return BADGE_TYPE_ONE_LITE.INSTANCE;
            }
            if (i2 != 3) {
                return i2 != 4 ? new Unrecognized(i2) : BADGE_TYPE_ONE_BLACK.INSTANCE;
            }
            return BADGE_TYPE_OFFER_PACK.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType$Unrecognized;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/BadgeType;", "", "value", "<init>", "(I)V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends BadgeType {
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

        @Override // com.swiggy.rng.growth.offersfoodbusiness.v1.BadgeType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27096a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private BadgeType(int i2) {
        this.f27146a = i2;
    }

    @NotNull
    public static final BadgeType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27096a() {
        return this.f27146a;
    }

    public /* synthetic */ BadgeType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
