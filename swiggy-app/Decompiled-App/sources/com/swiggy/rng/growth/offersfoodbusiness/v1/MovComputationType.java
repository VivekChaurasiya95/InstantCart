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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/MovComputationType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "MOV_COMPUTATION_TYPE_INVALID", "MOV_COMPUTATION_TYPE_BASE_ITEM_TOTAL", "MOV_COMPUTATION_TYPE_DISCOUNTED_PRICE", "Unrecognized", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/MovComputationType$MOV_COMPUTATION_TYPE_BASE_ITEM_TOTAL;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/MovComputationType$MOV_COMPUTATION_TYPE_DISCOUNTED_PRICE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/MovComputationType$MOV_COMPUTATION_TYPE_INVALID;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/MovComputationType$Unrecognized;", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class MovComputationType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<MovComputationType> ADAPTER = new k(q.a(MovComputationType.class), Syntax.PROTO_3, MOV_COMPUTATION_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27151a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/MovComputationType$MOV_COMPUTATION_TYPE_BASE_ITEM_TOTAL;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/MovComputationType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MOV_COMPUTATION_TYPE_BASE_ITEM_TOTAL extends MovComputationType {

        @NotNull
        public static final MOV_COMPUTATION_TYPE_BASE_ITEM_TOTAL INSTANCE = new MOV_COMPUTATION_TYPE_BASE_ITEM_TOTAL();

        private MOV_COMPUTATION_TYPE_BASE_ITEM_TOTAL() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MOV_COMPUTATION_TYPE_BASE_ITEM_TOTAL);
        }

        public final int hashCode() {
            return 1080161940;
        }

        public final String toString() {
            return "MOV_COMPUTATION_TYPE_BASE_ITEM_TOTAL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/MovComputationType$MOV_COMPUTATION_TYPE_DISCOUNTED_PRICE;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/MovComputationType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MOV_COMPUTATION_TYPE_DISCOUNTED_PRICE extends MovComputationType {

        @NotNull
        public static final MOV_COMPUTATION_TYPE_DISCOUNTED_PRICE INSTANCE = new MOV_COMPUTATION_TYPE_DISCOUNTED_PRICE();

        private MOV_COMPUTATION_TYPE_DISCOUNTED_PRICE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MOV_COMPUTATION_TYPE_DISCOUNTED_PRICE);
        }

        public final int hashCode() {
            return 910079516;
        }

        public final String toString() {
            return "MOV_COMPUTATION_TYPE_DISCOUNTED_PRICE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/MovComputationType$MOV_COMPUTATION_TYPE_INVALID;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/MovComputationType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MOV_COMPUTATION_TYPE_INVALID extends MovComputationType {

        @NotNull
        public static final MOV_COMPUTATION_TYPE_INVALID INSTANCE = new MOV_COMPUTATION_TYPE_INVALID();

        private MOV_COMPUTATION_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MOV_COMPUTATION_TYPE_INVALID);
        }

        public final int hashCode() {
            return 2067548485;
        }

        public final String toString() {
            return "MOV_COMPUTATION_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/MovComputationType$Unrecognized;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/MovComputationType;", "", "value", "<init>", "(I)V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends MovComputationType {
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

        @Override // com.swiggy.rng.growth.offersfoodbusiness.v1.MovComputationType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27098a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private MovComputationType(int i2) {
        this.f27151a = i2;
    }

    @NotNull
    public static final MovComputationType fromValue(int i2) {
        if (i2 == 0) {
            return MOV_COMPUTATION_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : MOV_COMPUTATION_TYPE_DISCOUNTED_PRICE.INSTANCE;
        }
        return MOV_COMPUTATION_TYPE_BASE_ITEM_TOTAL.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27098a() {
        return this.f27151a;
    }

    public /* synthetic */ MovComputationType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
