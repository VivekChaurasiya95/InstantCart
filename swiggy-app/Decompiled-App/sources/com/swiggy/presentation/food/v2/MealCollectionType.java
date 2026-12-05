package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/food/v2/MealCollectionType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "MEAL_COLLECTION_TYPE_INVALID", "MEAL_COLLECTION_TYPE_MASTHEAD", "MEAL_COLLECTION_TYPE_INLINE", "MEAL_COLLECTION_TYPE_IMMERSIVE_INLINE", "MEAL_COLLECTION_TYPE_VERTICAL_LISTING", "MEAL_COLLECTION_TYPE_SORTD_INLINE", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/MealCollectionType$MEAL_COLLECTION_TYPE_IMMERSIVE_INLINE;", "Lcom/swiggy/presentation/food/v2/MealCollectionType$MEAL_COLLECTION_TYPE_INLINE;", "Lcom/swiggy/presentation/food/v2/MealCollectionType$MEAL_COLLECTION_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/MealCollectionType$MEAL_COLLECTION_TYPE_MASTHEAD;", "Lcom/swiggy/presentation/food/v2/MealCollectionType$MEAL_COLLECTION_TYPE_SORTD_INLINE;", "Lcom/swiggy/presentation/food/v2/MealCollectionType$MEAL_COLLECTION_TYPE_VERTICAL_LISTING;", "Lcom/swiggy/presentation/food/v2/MealCollectionType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class MealCollectionType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<MealCollectionType> ADAPTER = new t6(kotlin.jvm.internal.q.a(MealCollectionType.class), Syntax.PROTO_3, MEAL_COLLECTION_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27109a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/MealCollectionType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/MealCollectionType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static MealCollectionType a(int i2) {
            if (i2 == 0) {
                return MEAL_COLLECTION_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return MEAL_COLLECTION_TYPE_MASTHEAD.INSTANCE;
            }
            if (i2 == 2) {
                return MEAL_COLLECTION_TYPE_INLINE.INSTANCE;
            }
            if (i2 == 3) {
                return MEAL_COLLECTION_TYPE_IMMERSIVE_INLINE.INSTANCE;
            }
            if (i2 != 4) {
                return i2 != 5 ? new Unrecognized(i2) : MEAL_COLLECTION_TYPE_SORTD_INLINE.INSTANCE;
            }
            return MEAL_COLLECTION_TYPE_VERTICAL_LISTING.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/MealCollectionType$MEAL_COLLECTION_TYPE_IMMERSIVE_INLINE;", "Lcom/swiggy/presentation/food/v2/MealCollectionType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MEAL_COLLECTION_TYPE_IMMERSIVE_INLINE extends MealCollectionType {

        @NotNull
        public static final MEAL_COLLECTION_TYPE_IMMERSIVE_INLINE INSTANCE = new MEAL_COLLECTION_TYPE_IMMERSIVE_INLINE();

        private MEAL_COLLECTION_TYPE_IMMERSIVE_INLINE() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MEAL_COLLECTION_TYPE_IMMERSIVE_INLINE);
        }

        public final int hashCode() {
            return -841897453;
        }

        public final String toString() {
            return "MEAL_COLLECTION_TYPE_IMMERSIVE_INLINE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/MealCollectionType$MEAL_COLLECTION_TYPE_INLINE;", "Lcom/swiggy/presentation/food/v2/MealCollectionType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MEAL_COLLECTION_TYPE_INLINE extends MealCollectionType {

        @NotNull
        public static final MEAL_COLLECTION_TYPE_INLINE INSTANCE = new MEAL_COLLECTION_TYPE_INLINE();

        private MEAL_COLLECTION_TYPE_INLINE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MEAL_COLLECTION_TYPE_INLINE);
        }

        public final int hashCode() {
            return -991948945;
        }

        public final String toString() {
            return "MEAL_COLLECTION_TYPE_INLINE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/MealCollectionType$MEAL_COLLECTION_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/MealCollectionType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MEAL_COLLECTION_TYPE_INVALID extends MealCollectionType {

        @NotNull
        public static final MEAL_COLLECTION_TYPE_INVALID INSTANCE = new MEAL_COLLECTION_TYPE_INVALID();

        private MEAL_COLLECTION_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MEAL_COLLECTION_TYPE_INVALID);
        }

        public final int hashCode() {
            return -676651071;
        }

        public final String toString() {
            return "MEAL_COLLECTION_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/MealCollectionType$MEAL_COLLECTION_TYPE_MASTHEAD;", "Lcom/swiggy/presentation/food/v2/MealCollectionType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MEAL_COLLECTION_TYPE_MASTHEAD extends MealCollectionType {

        @NotNull
        public static final MEAL_COLLECTION_TYPE_MASTHEAD INSTANCE = new MEAL_COLLECTION_TYPE_MASTHEAD();

        private MEAL_COLLECTION_TYPE_MASTHEAD() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MEAL_COLLECTION_TYPE_MASTHEAD);
        }

        public final int hashCode() {
            return 158850475;
        }

        public final String toString() {
            return "MEAL_COLLECTION_TYPE_MASTHEAD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/MealCollectionType$MEAL_COLLECTION_TYPE_SORTD_INLINE;", "Lcom/swiggy/presentation/food/v2/MealCollectionType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MEAL_COLLECTION_TYPE_SORTD_INLINE extends MealCollectionType {

        @NotNull
        public static final MEAL_COLLECTION_TYPE_SORTD_INLINE INSTANCE = new MEAL_COLLECTION_TYPE_SORTD_INLINE();

        private MEAL_COLLECTION_TYPE_SORTD_INLINE() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MEAL_COLLECTION_TYPE_SORTD_INLINE);
        }

        public final int hashCode() {
            return -700322072;
        }

        public final String toString() {
            return "MEAL_COLLECTION_TYPE_SORTD_INLINE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/MealCollectionType$MEAL_COLLECTION_TYPE_VERTICAL_LISTING;", "Lcom/swiggy/presentation/food/v2/MealCollectionType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MEAL_COLLECTION_TYPE_VERTICAL_LISTING extends MealCollectionType {

        @NotNull
        public static final MEAL_COLLECTION_TYPE_VERTICAL_LISTING INSTANCE = new MEAL_COLLECTION_TYPE_VERTICAL_LISTING();

        private MEAL_COLLECTION_TYPE_VERTICAL_LISTING() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MEAL_COLLECTION_TYPE_VERTICAL_LISTING);
        }

        public final int hashCode() {
            return 1978749937;
        }

        public final String toString() {
            return "MEAL_COLLECTION_TYPE_VERTICAL_LISTING";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/MealCollectionType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/MealCollectionType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends MealCollectionType {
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

        @Override // com.swiggy.presentation.food.v2.MealCollectionType, com.squareup.wire.WireEnum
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

    private MealCollectionType(int i2) {
        this.f27109a = i2;
    }

    @NotNull
    public static final MealCollectionType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getB() {
        return this.f27109a;
    }

    public /* synthetic */ MealCollectionType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
