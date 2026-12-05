package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/OfferBannerType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "OFFER_BANNER_TYPE_INVALID", "OFFER_BANNER_TYPE_SMALL", "OFFER_BANNER_TYPE_BIG", "Unrecognized", "Lcom/swiggy/presentation/food/v2/OfferBannerType$OFFER_BANNER_TYPE_BIG;", "Lcom/swiggy/presentation/food/v2/OfferBannerType$OFFER_BANNER_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/OfferBannerType$OFFER_BANNER_TYPE_SMALL;", "Lcom/swiggy/presentation/food/v2/OfferBannerType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class OfferBannerType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<OfferBannerType> ADAPTER = new v7(kotlin.jvm.internal.q.a(OfferBannerType.class), Syntax.PROTO_3, OFFER_BANNER_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27112a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/OfferBannerType$OFFER_BANNER_TYPE_BIG;", "Lcom/swiggy/presentation/food/v2/OfferBannerType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_BANNER_TYPE_BIG extends OfferBannerType {

        @NotNull
        public static final OFFER_BANNER_TYPE_BIG INSTANCE = new OFFER_BANNER_TYPE_BIG();

        private OFFER_BANNER_TYPE_BIG() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_BANNER_TYPE_BIG);
        }

        public final int hashCode() {
            return 1208700118;
        }

        public final String toString() {
            return "OFFER_BANNER_TYPE_BIG";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/OfferBannerType$OFFER_BANNER_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/OfferBannerType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_BANNER_TYPE_INVALID extends OfferBannerType {

        @NotNull
        public static final OFFER_BANNER_TYPE_INVALID INSTANCE = new OFFER_BANNER_TYPE_INVALID();

        private OFFER_BANNER_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_BANNER_TYPE_INVALID);
        }

        public final int hashCode() {
            return 18013901;
        }

        public final String toString() {
            return "OFFER_BANNER_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/OfferBannerType$OFFER_BANNER_TYPE_SMALL;", "Lcom/swiggy/presentation/food/v2/OfferBannerType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_BANNER_TYPE_SMALL extends OfferBannerType {

        @NotNull
        public static final OFFER_BANNER_TYPE_SMALL INSTANCE = new OFFER_BANNER_TYPE_SMALL();

        private OFFER_BANNER_TYPE_SMALL() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_BANNER_TYPE_SMALL);
        }

        public final int hashCode() {
            return 1935459165;
        }

        public final String toString() {
            return "OFFER_BANNER_TYPE_SMALL";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/OfferBannerType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/OfferBannerType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends OfferBannerType {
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

        @Override // com.swiggy.presentation.food.v2.OfferBannerType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27112a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private OfferBannerType(int i2) {
        this.f27112a = i2;
    }

    @NotNull
    public static final OfferBannerType fromValue(int i2) {
        if (i2 == 0) {
            return OFFER_BANNER_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : OFFER_BANNER_TYPE_BIG.INSTANCE;
        }
        return OFFER_BANNER_TYPE_SMALL.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27112a() {
        return this.f27112a;
    }

    public /* synthetic */ OfferBannerType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
