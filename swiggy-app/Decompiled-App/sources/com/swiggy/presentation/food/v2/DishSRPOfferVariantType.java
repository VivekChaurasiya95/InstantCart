package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "DISH_SRP_OFFER_VARIANT_TYPE_INVALID", "DISH_SRP_OFFER_VARIANT_TYPE_DEFAULT", "DISH_SRP_OFFER_VARIANT_TYPE_V1", "DISH_SRP_OFFER_VARIANT_TYPE_V2", "DISH_SRP_OFFER_VARIANT_TYPE_V3", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType$DISH_SRP_OFFER_VARIANT_TYPE_DEFAULT;", "Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType$DISH_SRP_OFFER_VARIANT_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType$DISH_SRP_OFFER_VARIANT_TYPE_V1;", "Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType$DISH_SRP_OFFER_VARIANT_TYPE_V2;", "Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType$DISH_SRP_OFFER_VARIANT_TYPE_V3;", "Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class DishSRPOfferVariantType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<DishSRPOfferVariantType> ADAPTER = new j3(kotlin.jvm.internal.q.a(DishSRPOfferVariantType.class), Syntax.PROTO_3, DISH_SRP_OFFER_VARIANT_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27093a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static DishSRPOfferVariantType a(int i2) {
            if (i2 == 0) {
                return DISH_SRP_OFFER_VARIANT_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return DISH_SRP_OFFER_VARIANT_TYPE_DEFAULT.INSTANCE;
            }
            if (i2 == 2) {
                return DISH_SRP_OFFER_VARIANT_TYPE_V1.INSTANCE;
            }
            if (i2 != 3) {
                return i2 != 4 ? new Unrecognized(i2) : DISH_SRP_OFFER_VARIANT_TYPE_V3.INSTANCE;
            }
            return DISH_SRP_OFFER_VARIANT_TYPE_V2.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType$DISH_SRP_OFFER_VARIANT_TYPE_DEFAULT;", "Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISH_SRP_OFFER_VARIANT_TYPE_DEFAULT extends DishSRPOfferVariantType {

        @NotNull
        public static final DISH_SRP_OFFER_VARIANT_TYPE_DEFAULT INSTANCE = new DISH_SRP_OFFER_VARIANT_TYPE_DEFAULT();

        private DISH_SRP_OFFER_VARIANT_TYPE_DEFAULT() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISH_SRP_OFFER_VARIANT_TYPE_DEFAULT);
        }

        public final int hashCode() {
            return -1738507697;
        }

        public final String toString() {
            return "DISH_SRP_OFFER_VARIANT_TYPE_DEFAULT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType$DISH_SRP_OFFER_VARIANT_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISH_SRP_OFFER_VARIANT_TYPE_INVALID extends DishSRPOfferVariantType {

        @NotNull
        public static final DISH_SRP_OFFER_VARIANT_TYPE_INVALID INSTANCE = new DISH_SRP_OFFER_VARIANT_TYPE_INVALID();

        private DISH_SRP_OFFER_VARIANT_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISH_SRP_OFFER_VARIANT_TYPE_INVALID);
        }

        public final int hashCode() {
            return -1323526651;
        }

        public final String toString() {
            return "DISH_SRP_OFFER_VARIANT_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType$DISH_SRP_OFFER_VARIANT_TYPE_V1;", "Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISH_SRP_OFFER_VARIANT_TYPE_V1 extends DishSRPOfferVariantType {

        @NotNull
        public static final DISH_SRP_OFFER_VARIANT_TYPE_V1 INSTANCE = new DISH_SRP_OFFER_VARIANT_TYPE_V1();

        private DISH_SRP_OFFER_VARIANT_TYPE_V1() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISH_SRP_OFFER_VARIANT_TYPE_V1);
        }

        public final int hashCode() {
            return -2084565587;
        }

        public final String toString() {
            return "DISH_SRP_OFFER_VARIANT_TYPE_V1";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType$DISH_SRP_OFFER_VARIANT_TYPE_V2;", "Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISH_SRP_OFFER_VARIANT_TYPE_V2 extends DishSRPOfferVariantType {

        @NotNull
        public static final DISH_SRP_OFFER_VARIANT_TYPE_V2 INSTANCE = new DISH_SRP_OFFER_VARIANT_TYPE_V2();

        private DISH_SRP_OFFER_VARIANT_TYPE_V2() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISH_SRP_OFFER_VARIANT_TYPE_V2);
        }

        public final int hashCode() {
            return -2084565586;
        }

        public final String toString() {
            return "DISH_SRP_OFFER_VARIANT_TYPE_V2";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType$DISH_SRP_OFFER_VARIANT_TYPE_V3;", "Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISH_SRP_OFFER_VARIANT_TYPE_V3 extends DishSRPOfferVariantType {

        @NotNull
        public static final DISH_SRP_OFFER_VARIANT_TYPE_V3 INSTANCE = new DISH_SRP_OFFER_VARIANT_TYPE_V3();

        private DISH_SRP_OFFER_VARIANT_TYPE_V3() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISH_SRP_OFFER_VARIANT_TYPE_V3);
        }

        public final int hashCode() {
            return -2084565585;
        }

        public final String toString() {
            return "DISH_SRP_OFFER_VARIANT_TYPE_V3";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends DishSRPOfferVariantType {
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

        @Override // com.swiggy.presentation.food.v2.DishSRPOfferVariantType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27078a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private DishSRPOfferVariantType(int i2) {
        this.f27093a = i2;
    }

    @NotNull
    public static final DishSRPOfferVariantType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27078a() {
        return this.f27093a;
    }

    public /* synthetic */ DishSRPOfferVariantType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
