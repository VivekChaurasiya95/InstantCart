package com.swiggy.platform.shared.marketplace.v1;

import androidx.camera.camera2.internal.l;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000e\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\r\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f ¨\u0006!"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/Category;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CATEGORY_INVALID", "CATEGORY_FOOD", "CATEGORY_GROCERY", "CATEGORY_PHARMACY", "CATEGORY_MEAT", "CATEGORY_PET_CARE", "CATEGORY_FRUITS_VEGETABLE", "CATEGORY_BOOKS", "CATEGORY_LIQUOR", "CATEGORY_GOURMET_ORGANIC", "CATEGORY_DINING", "CATEGORY_DIGITAL_PRODUCT_GIFT_CARD", "Unrecognized", "Companion", "Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_BOOKS;", "Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_DIGITAL_PRODUCT_GIFT_CARD;", "Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_DINING;", "Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_FOOD;", "Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_FRUITS_VEGETABLE;", "Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_GOURMET_ORGANIC;", "Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_GROCERY;", "Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_INVALID;", "Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_LIQUOR;", "Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_MEAT;", "Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_PET_CARE;", "Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_PHARMACY;", "Lcom/swiggy/platform/shared/marketplace/v1/Category$Unrecognized;", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class Category implements WireEnum {

    @NotNull
    public static final ProtoAdapter<Category> ADAPTER = new b(q.a(Category.class), Syntax.PROTO_3, CATEGORY_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27025a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_BOOKS;", "Lcom/swiggy/platform/shared/marketplace/v1/Category;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class CATEGORY_BOOKS extends Category {

        @NotNull
        public static final CATEGORY_BOOKS INSTANCE = new CATEGORY_BOOKS();

        private CATEGORY_BOOKS() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CATEGORY_BOOKS);
        }

        public final int hashCode() {
            return 2030749156;
        }

        public final String toString() {
            return "CATEGORY_BOOKS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_DIGITAL_PRODUCT_GIFT_CARD;", "Lcom/swiggy/platform/shared/marketplace/v1/Category;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CATEGORY_DIGITAL_PRODUCT_GIFT_CARD extends Category {

        @NotNull
        public static final CATEGORY_DIGITAL_PRODUCT_GIFT_CARD INSTANCE = new CATEGORY_DIGITAL_PRODUCT_GIFT_CARD();

        private CATEGORY_DIGITAL_PRODUCT_GIFT_CARD() {
            super(11, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CATEGORY_DIGITAL_PRODUCT_GIFT_CARD);
        }

        public final int hashCode() {
            return -857266910;
        }

        public final String toString() {
            return "CATEGORY_DIGITAL_PRODUCT_GIFT_CARD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_DINING;", "Lcom/swiggy/platform/shared/marketplace/v1/Category;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class CATEGORY_DINING extends Category {

        @NotNull
        public static final CATEGORY_DINING INSTANCE = new CATEGORY_DINING();

        private CATEGORY_DINING() {
            super(10, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CATEGORY_DINING);
        }

        public final int hashCode() {
            return -1419600225;
        }

        public final String toString() {
            return "CATEGORY_DINING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_FOOD;", "Lcom/swiggy/platform/shared/marketplace/v1/Category;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class CATEGORY_FOOD extends Category {

        @NotNull
        public static final CATEGORY_FOOD INSTANCE = new CATEGORY_FOOD();

        private CATEGORY_FOOD() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CATEGORY_FOOD);
        }

        public final int hashCode() {
            return 481269188;
        }

        public final String toString() {
            return "CATEGORY_FOOD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_FRUITS_VEGETABLE;", "Lcom/swiggy/platform/shared/marketplace/v1/Category;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class CATEGORY_FRUITS_VEGETABLE extends Category {

        @NotNull
        public static final CATEGORY_FRUITS_VEGETABLE INSTANCE = new CATEGORY_FRUITS_VEGETABLE();

        private CATEGORY_FRUITS_VEGETABLE() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CATEGORY_FRUITS_VEGETABLE);
        }

        public final int hashCode() {
            return -682372345;
        }

        public final String toString() {
            return "CATEGORY_FRUITS_VEGETABLE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_GOURMET_ORGANIC;", "Lcom/swiggy/platform/shared/marketplace/v1/Category;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class CATEGORY_GOURMET_ORGANIC extends Category {

        @NotNull
        public static final CATEGORY_GOURMET_ORGANIC INSTANCE = new CATEGORY_GOURMET_ORGANIC();

        private CATEGORY_GOURMET_ORGANIC() {
            super(9, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CATEGORY_GOURMET_ORGANIC);
        }

        public final int hashCode() {
            return -864894083;
        }

        public final String toString() {
            return "CATEGORY_GOURMET_ORGANIC";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_GROCERY;", "Lcom/swiggy/platform/shared/marketplace/v1/Category;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class CATEGORY_GROCERY extends Category {

        @NotNull
        public static final CATEGORY_GROCERY INSTANCE = new CATEGORY_GROCERY();

        private CATEGORY_GROCERY() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CATEGORY_GROCERY);
        }

        public final int hashCode() {
            return 1862975943;
        }

        public final String toString() {
            return "CATEGORY_GROCERY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_INVALID;", "Lcom/swiggy/platform/shared/marketplace/v1/Category;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CATEGORY_INVALID extends Category {

        @NotNull
        public static final CATEGORY_INVALID INSTANCE = new CATEGORY_INVALID();

        private CATEGORY_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CATEGORY_INVALID);
        }

        public final int hashCode() {
            return -765089103;
        }

        public final String toString() {
            return "CATEGORY_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_LIQUOR;", "Lcom/swiggy/platform/shared/marketplace/v1/Category;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class CATEGORY_LIQUOR extends Category {

        @NotNull
        public static final CATEGORY_LIQUOR INSTANCE = new CATEGORY_LIQUOR();

        private CATEGORY_LIQUOR() {
            super(8, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CATEGORY_LIQUOR);
        }

        public final int hashCode() {
            return -1190466070;
        }

        public final String toString() {
            return "CATEGORY_LIQUOR";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_MEAT;", "Lcom/swiggy/platform/shared/marketplace/v1/Category;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class CATEGORY_MEAT extends Category {

        @NotNull
        public static final CATEGORY_MEAT INSTANCE = new CATEGORY_MEAT();

        private CATEGORY_MEAT() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CATEGORY_MEAT);
        }

        public final int hashCode() {
            return 481467697;
        }

        public final String toString() {
            return "CATEGORY_MEAT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_PET_CARE;", "Lcom/swiggy/platform/shared/marketplace/v1/Category;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class CATEGORY_PET_CARE extends Category {

        @NotNull
        public static final CATEGORY_PET_CARE INSTANCE = new CATEGORY_PET_CARE();

        private CATEGORY_PET_CARE() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CATEGORY_PET_CARE);
        }

        public final int hashCode() {
            return 1939385527;
        }

        public final String toString() {
            return "CATEGORY_PET_CARE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/Category$CATEGORY_PHARMACY;", "Lcom/swiggy/platform/shared/marketplace/v1/Category;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class CATEGORY_PHARMACY extends Category {

        @NotNull
        public static final CATEGORY_PHARMACY INSTANCE = new CATEGORY_PHARMACY();

        private CATEGORY_PHARMACY() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CATEGORY_PHARMACY);
        }

        public final int hashCode() {
            return -248732903;
        }

        public final String toString() {
            return "CATEGORY_PHARMACY";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/Category$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/platform/shared/marketplace/v1/Category;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static Category a(int i2) {
            switch (i2) {
                case 0:
                    return CATEGORY_INVALID.INSTANCE;
                case 1:
                    return CATEGORY_FOOD.INSTANCE;
                case 2:
                    return CATEGORY_GROCERY.INSTANCE;
                case 3:
                    return CATEGORY_PHARMACY.INSTANCE;
                case 4:
                    return CATEGORY_MEAT.INSTANCE;
                case 5:
                    return CATEGORY_PET_CARE.INSTANCE;
                case 6:
                    return CATEGORY_FRUITS_VEGETABLE.INSTANCE;
                case 7:
                    return CATEGORY_BOOKS.INSTANCE;
                case 8:
                    return CATEGORY_LIQUOR.INSTANCE;
                case 9:
                    return CATEGORY_GOURMET_ORGANIC.INSTANCE;
                case 10:
                    return CATEGORY_DINING.INSTANCE;
                case 11:
                    return CATEGORY_DIGITAL_PRODUCT_GIFT_CARD.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/Category$Unrecognized;", "Lcom/swiggy/platform/shared/marketplace/v1/Category;", "", "value", "<init>", "(I)V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends Category {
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

        @Override // com.swiggy.platform.shared.marketplace.v1.Category, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27025a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private Category(int i2) {
        this.f27025a = i2;
    }

    @NotNull
    public static final Category fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27025a() {
        return this.f27025a;
    }

    public /* synthetic */ Category(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
