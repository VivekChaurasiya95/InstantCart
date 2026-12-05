package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000e\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\r\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f ¨\u0006!"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishGroupViewType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "DISH_GROUP_VIEW_TYPE_INVALID", "DISH_GROUP_VIEW_TYPE_DEFAULT", "DISH_GROUP_VIEW_TYPE_WITH_THUMBNAIL", "DISH_GROUP_VIEW_TYPE_WITHOUT_THUMBNAIL", "DISH_GROUP_VIEW_TYPE_TOING", "DISH_GROUP_VIEW_TYPE_ENLARGED_WITH_THUMBNAIL", "DISH_GROUP_VIEW_TYPE_ENLARGED_WITHOUT_THUMBNAIL", "DISH_GROUP_VIEW_TYPE_REVAMPED", "DISH_GROUP_VIEW_TYPE_WITHOUT_RX_COLLECTION", "DISH_GROUP_VIEW_TYPE_BIG_RESTAURANT_CARD", "DISH_GROUP_VIEW_TYPE_TOING_V2", "DISH_GROUP_VIEW_TYPE_TOING_V4", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_BIG_RESTAURANT_CARD;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_DEFAULT;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_ENLARGED_WITHOUT_THUMBNAIL;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_ENLARGED_WITH_THUMBNAIL;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_REVAMPED;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_TOING;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_TOING_V2;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_TOING_V4;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_WITHOUT_RX_COLLECTION;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_WITHOUT_THUMBNAIL;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_WITH_THUMBNAIL;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class DishGroupViewType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<DishGroupViewType> ADAPTER = new e3(kotlin.jvm.internal.q.a(DishGroupViewType.class), Syntax.PROTO_3, DISH_GROUP_VIEW_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27092a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishGroupViewType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static DishGroupViewType a(int i2) {
            switch (i2) {
                case 0:
                    return DISH_GROUP_VIEW_TYPE_INVALID.INSTANCE;
                case 1:
                    return DISH_GROUP_VIEW_TYPE_DEFAULT.INSTANCE;
                case 2:
                    return DISH_GROUP_VIEW_TYPE_WITH_THUMBNAIL.INSTANCE;
                case 3:
                    return DISH_GROUP_VIEW_TYPE_WITHOUT_THUMBNAIL.INSTANCE;
                case 4:
                    return DISH_GROUP_VIEW_TYPE_TOING.INSTANCE;
                case 5:
                    return DISH_GROUP_VIEW_TYPE_ENLARGED_WITH_THUMBNAIL.INSTANCE;
                case 6:
                    return DISH_GROUP_VIEW_TYPE_ENLARGED_WITHOUT_THUMBNAIL.INSTANCE;
                case 7:
                    return DISH_GROUP_VIEW_TYPE_REVAMPED.INSTANCE;
                case 8:
                    return DISH_GROUP_VIEW_TYPE_WITHOUT_RX_COLLECTION.INSTANCE;
                case 9:
                    return DISH_GROUP_VIEW_TYPE_BIG_RESTAURANT_CARD.INSTANCE;
                case 10:
                    return DISH_GROUP_VIEW_TYPE_TOING_V2.INSTANCE;
                case 11:
                    return DISH_GROUP_VIEW_TYPE_TOING_V4.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_BIG_RESTAURANT_CARD;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISH_GROUP_VIEW_TYPE_BIG_RESTAURANT_CARD extends DishGroupViewType {

        @NotNull
        public static final DISH_GROUP_VIEW_TYPE_BIG_RESTAURANT_CARD INSTANCE = new DISH_GROUP_VIEW_TYPE_BIG_RESTAURANT_CARD();

        private DISH_GROUP_VIEW_TYPE_BIG_RESTAURANT_CARD() {
            super(9, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISH_GROUP_VIEW_TYPE_BIG_RESTAURANT_CARD);
        }

        public final int hashCode() {
            return 1534292726;
        }

        public final String toString() {
            return "DISH_GROUP_VIEW_TYPE_BIG_RESTAURANT_CARD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_DEFAULT;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISH_GROUP_VIEW_TYPE_DEFAULT extends DishGroupViewType {

        @NotNull
        public static final DISH_GROUP_VIEW_TYPE_DEFAULT INSTANCE = new DISH_GROUP_VIEW_TYPE_DEFAULT();

        private DISH_GROUP_VIEW_TYPE_DEFAULT() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISH_GROUP_VIEW_TYPE_DEFAULT);
        }

        public final int hashCode() {
            return 895367204;
        }

        public final String toString() {
            return "DISH_GROUP_VIEW_TYPE_DEFAULT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_ENLARGED_WITHOUT_THUMBNAIL;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISH_GROUP_VIEW_TYPE_ENLARGED_WITHOUT_THUMBNAIL extends DishGroupViewType {

        @NotNull
        public static final DISH_GROUP_VIEW_TYPE_ENLARGED_WITHOUT_THUMBNAIL INSTANCE = new DISH_GROUP_VIEW_TYPE_ENLARGED_WITHOUT_THUMBNAIL();

        private DISH_GROUP_VIEW_TYPE_ENLARGED_WITHOUT_THUMBNAIL() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISH_GROUP_VIEW_TYPE_ENLARGED_WITHOUT_THUMBNAIL);
        }

        public final int hashCode() {
            return 2018040453;
        }

        public final String toString() {
            return "DISH_GROUP_VIEW_TYPE_ENLARGED_WITHOUT_THUMBNAIL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_ENLARGED_WITH_THUMBNAIL;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISH_GROUP_VIEW_TYPE_ENLARGED_WITH_THUMBNAIL extends DishGroupViewType {

        @NotNull
        public static final DISH_GROUP_VIEW_TYPE_ENLARGED_WITH_THUMBNAIL INSTANCE = new DISH_GROUP_VIEW_TYPE_ENLARGED_WITH_THUMBNAIL();

        private DISH_GROUP_VIEW_TYPE_ENLARGED_WITH_THUMBNAIL() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISH_GROUP_VIEW_TYPE_ENLARGED_WITH_THUMBNAIL);
        }

        public final int hashCode() {
            return -1666487805;
        }

        public final String toString() {
            return "DISH_GROUP_VIEW_TYPE_ENLARGED_WITH_THUMBNAIL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISH_GROUP_VIEW_TYPE_INVALID extends DishGroupViewType {

        @NotNull
        public static final DISH_GROUP_VIEW_TYPE_INVALID INSTANCE = new DISH_GROUP_VIEW_TYPE_INVALID();

        private DISH_GROUP_VIEW_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISH_GROUP_VIEW_TYPE_INVALID);
        }

        public final int hashCode() {
            return 1310348250;
        }

        public final String toString() {
            return "DISH_GROUP_VIEW_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_REVAMPED;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISH_GROUP_VIEW_TYPE_REVAMPED extends DishGroupViewType {

        @NotNull
        public static final DISH_GROUP_VIEW_TYPE_REVAMPED INSTANCE = new DISH_GROUP_VIEW_TYPE_REVAMPED();

        private DISH_GROUP_VIEW_TYPE_REVAMPED() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISH_GROUP_VIEW_TYPE_REVAMPED);
        }

        public final int hashCode() {
            return 1073951997;
        }

        public final String toString() {
            return "DISH_GROUP_VIEW_TYPE_REVAMPED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_TOING;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISH_GROUP_VIEW_TYPE_TOING extends DishGroupViewType {

        @NotNull
        public static final DISH_GROUP_VIEW_TYPE_TOING INSTANCE = new DISH_GROUP_VIEW_TYPE_TOING();

        private DISH_GROUP_VIEW_TYPE_TOING() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISH_GROUP_VIEW_TYPE_TOING);
        }

        public final int hashCode() {
            return 905393706;
        }

        public final String toString() {
            return "DISH_GROUP_VIEW_TYPE_TOING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_TOING_V2;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISH_GROUP_VIEW_TYPE_TOING_V2 extends DishGroupViewType {

        @NotNull
        public static final DISH_GROUP_VIEW_TYPE_TOING_V2 INSTANCE = new DISH_GROUP_VIEW_TYPE_TOING_V2();

        private DISH_GROUP_VIEW_TYPE_TOING_V2() {
            super(10, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISH_GROUP_VIEW_TYPE_TOING_V2);
        }

        public final int hashCode() {
            return 189370577;
        }

        public final String toString() {
            return "DISH_GROUP_VIEW_TYPE_TOING_V2";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_TOING_V4;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISH_GROUP_VIEW_TYPE_TOING_V4 extends DishGroupViewType {

        @NotNull
        public static final DISH_GROUP_VIEW_TYPE_TOING_V4 INSTANCE = new DISH_GROUP_VIEW_TYPE_TOING_V4();

        private DISH_GROUP_VIEW_TYPE_TOING_V4() {
            super(11, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISH_GROUP_VIEW_TYPE_TOING_V4);
        }

        public final int hashCode() {
            return 189370579;
        }

        public final String toString() {
            return "DISH_GROUP_VIEW_TYPE_TOING_V4";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_WITHOUT_RX_COLLECTION;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISH_GROUP_VIEW_TYPE_WITHOUT_RX_COLLECTION extends DishGroupViewType {

        @NotNull
        public static final DISH_GROUP_VIEW_TYPE_WITHOUT_RX_COLLECTION INSTANCE = new DISH_GROUP_VIEW_TYPE_WITHOUT_RX_COLLECTION();

        private DISH_GROUP_VIEW_TYPE_WITHOUT_RX_COLLECTION() {
            super(8, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISH_GROUP_VIEW_TYPE_WITHOUT_RX_COLLECTION);
        }

        public final int hashCode() {
            return 614566819;
        }

        public final String toString() {
            return "DISH_GROUP_VIEW_TYPE_WITHOUT_RX_COLLECTION";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_WITHOUT_THUMBNAIL;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISH_GROUP_VIEW_TYPE_WITHOUT_THUMBNAIL extends DishGroupViewType {

        @NotNull
        public static final DISH_GROUP_VIEW_TYPE_WITHOUT_THUMBNAIL INSTANCE = new DISH_GROUP_VIEW_TYPE_WITHOUT_THUMBNAIL();

        private DISH_GROUP_VIEW_TYPE_WITHOUT_THUMBNAIL() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISH_GROUP_VIEW_TYPE_WITHOUT_THUMBNAIL);
        }

        public final int hashCode() {
            return 1944626232;
        }

        public final String toString() {
            return "DISH_GROUP_VIEW_TYPE_WITHOUT_THUMBNAIL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishGroupViewType$DISH_GROUP_VIEW_TYPE_WITH_THUMBNAIL;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISH_GROUP_VIEW_TYPE_WITH_THUMBNAIL extends DishGroupViewType {

        @NotNull
        public static final DISH_GROUP_VIEW_TYPE_WITH_THUMBNAIL INSTANCE = new DISH_GROUP_VIEW_TYPE_WITH_THUMBNAIL();

        private DISH_GROUP_VIEW_TYPE_WITH_THUMBNAIL() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISH_GROUP_VIEW_TYPE_WITH_THUMBNAIL);
        }

        public final int hashCode() {
            return -471321296;
        }

        public final String toString() {
            return "DISH_GROUP_VIEW_TYPE_WITH_THUMBNAIL";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishGroupViewType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends DishGroupViewType {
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

        @Override // com.swiggy.presentation.food.v2.DishGroupViewType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27092a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private DishGroupViewType(int i2) {
        this.f27092a = i2;
    }

    @NotNull
    public static final DishGroupViewType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27092a() {
        return this.f27092a;
    }

    public /* synthetic */ DishGroupViewType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
