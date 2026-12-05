package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/OfferCategory;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "OFFER_CATEGORY_INVALID", "OFFER_CATEGORY_DEAL_RUSH", "OFFER_CATEGORY_LOOT_PRICE", "Unrecognized", "Lcom/swiggy/presentation/food/v2/OfferCategory$OFFER_CATEGORY_DEAL_RUSH;", "Lcom/swiggy/presentation/food/v2/OfferCategory$OFFER_CATEGORY_INVALID;", "Lcom/swiggy/presentation/food/v2/OfferCategory$OFFER_CATEGORY_LOOT_PRICE;", "Lcom/swiggy/presentation/food/v2/OfferCategory$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class OfferCategory implements WireEnum {

    @NotNull
    public static final ProtoAdapter<OfferCategory> ADAPTER = new w7(kotlin.jvm.internal.q.a(OfferCategory.class), Syntax.PROTO_3, OFFER_CATEGORY_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27113a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/OfferCategory$OFFER_CATEGORY_DEAL_RUSH;", "Lcom/swiggy/presentation/food/v2/OfferCategory;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_CATEGORY_DEAL_RUSH extends OfferCategory {

        @NotNull
        public static final OFFER_CATEGORY_DEAL_RUSH INSTANCE = new OFFER_CATEGORY_DEAL_RUSH();

        private OFFER_CATEGORY_DEAL_RUSH() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_CATEGORY_DEAL_RUSH);
        }

        public final int hashCode() {
            return 696143818;
        }

        public final String toString() {
            return "OFFER_CATEGORY_DEAL_RUSH";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/OfferCategory$OFFER_CATEGORY_INVALID;", "Lcom/swiggy/presentation/food/v2/OfferCategory;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_CATEGORY_INVALID extends OfferCategory {

        @NotNull
        public static final OFFER_CATEGORY_INVALID INSTANCE = new OFFER_CATEGORY_INVALID();

        private OFFER_CATEGORY_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_CATEGORY_INVALID);
        }

        public final int hashCode() {
            return 147360150;
        }

        public final String toString() {
            return "OFFER_CATEGORY_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/OfferCategory$OFFER_CATEGORY_LOOT_PRICE;", "Lcom/swiggy/presentation/food/v2/OfferCategory;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_CATEGORY_LOOT_PRICE extends OfferCategory {

        @NotNull
        public static final OFFER_CATEGORY_LOOT_PRICE INSTANCE = new OFFER_CATEGORY_LOOT_PRICE();

        private OFFER_CATEGORY_LOOT_PRICE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_CATEGORY_LOOT_PRICE);
        }

        public final int hashCode() {
            return -928504653;
        }

        public final String toString() {
            return "OFFER_CATEGORY_LOOT_PRICE";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/OfferCategory$Unrecognized;", "Lcom/swiggy/presentation/food/v2/OfferCategory;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends OfferCategory {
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

        @Override // com.swiggy.presentation.food.v2.OfferCategory, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27113a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private OfferCategory(int i2) {
        this.f27113a = i2;
    }

    @NotNull
    public static final OfferCategory fromValue(int i2) {
        if (i2 == 0) {
            return OFFER_CATEGORY_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : OFFER_CATEGORY_LOOT_PRICE.INSTANCE;
        }
        return OFFER_CATEGORY_DEAL_RUSH.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27113a() {
        return this.f27113a;
    }

    public /* synthetic */ OfferCategory(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
