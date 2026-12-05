package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishCollectionType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "DISH_COLLECTION_TYPE_INVALID", "DISH_COLLECTION_TYPE_REORDER", "DISH_COLLECTION_TYPE_EATLIST", "DISH_COLLECTION_TYPE_TOPPICKS", "DISH_COLLECTION_TYPE_RECOMMENDED", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/DishCollectionType$DISH_COLLECTION_TYPE_EATLIST;", "Lcom/swiggy/presentation/food/v2/DishCollectionType$DISH_COLLECTION_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/DishCollectionType$DISH_COLLECTION_TYPE_RECOMMENDED;", "Lcom/swiggy/presentation/food/v2/DishCollectionType$DISH_COLLECTION_TYPE_REORDER;", "Lcom/swiggy/presentation/food/v2/DishCollectionType$DISH_COLLECTION_TYPE_TOPPICKS;", "Lcom/swiggy/presentation/food/v2/DishCollectionType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class DishCollectionType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<DishCollectionType> ADAPTER = new a3(kotlin.jvm.internal.q.a(DishCollectionType.class), Syntax.PROTO_3, DISH_COLLECTION_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27091a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishCollectionType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/DishCollectionType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static DishCollectionType a(int i2) {
            if (i2 == 0) {
                return DISH_COLLECTION_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return DISH_COLLECTION_TYPE_REORDER.INSTANCE;
            }
            if (i2 == 2) {
                return DISH_COLLECTION_TYPE_EATLIST.INSTANCE;
            }
            if (i2 != 3) {
                return i2 != 4 ? new Unrecognized(i2) : DISH_COLLECTION_TYPE_RECOMMENDED.INSTANCE;
            }
            return DISH_COLLECTION_TYPE_TOPPICKS.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishCollectionType$DISH_COLLECTION_TYPE_EATLIST;", "Lcom/swiggy/presentation/food/v2/DishCollectionType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISH_COLLECTION_TYPE_EATLIST extends DishCollectionType {

        @NotNull
        public static final DISH_COLLECTION_TYPE_EATLIST INSTANCE = new DISH_COLLECTION_TYPE_EATLIST();

        private DISH_COLLECTION_TYPE_EATLIST() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISH_COLLECTION_TYPE_EATLIST);
        }

        public final int hashCode() {
            return 74220640;
        }

        public final String toString() {
            return "DISH_COLLECTION_TYPE_EATLIST";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishCollectionType$DISH_COLLECTION_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/DishCollectionType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISH_COLLECTION_TYPE_INVALID extends DishCollectionType {

        @NotNull
        public static final DISH_COLLECTION_TYPE_INVALID INSTANCE = new DISH_COLLECTION_TYPE_INVALID();

        private DISH_COLLECTION_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISH_COLLECTION_TYPE_INVALID);
        }

        public final int hashCode() {
            return -297031071;
        }

        public final String toString() {
            return "DISH_COLLECTION_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishCollectionType$DISH_COLLECTION_TYPE_RECOMMENDED;", "Lcom/swiggy/presentation/food/v2/DishCollectionType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISH_COLLECTION_TYPE_RECOMMENDED extends DishCollectionType {

        @NotNull
        public static final DISH_COLLECTION_TYPE_RECOMMENDED INSTANCE = new DISH_COLLECTION_TYPE_RECOMMENDED();

        private DISH_COLLECTION_TYPE_RECOMMENDED() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISH_COLLECTION_TYPE_RECOMMENDED);
        }

        public final int hashCode() {
            return -1067759163;
        }

        public final String toString() {
            return "DISH_COLLECTION_TYPE_RECOMMENDED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishCollectionType$DISH_COLLECTION_TYPE_REORDER;", "Lcom/swiggy/presentation/food/v2/DishCollectionType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISH_COLLECTION_TYPE_REORDER extends DishCollectionType {

        @NotNull
        public static final DISH_COLLECTION_TYPE_REORDER INSTANCE = new DISH_COLLECTION_TYPE_REORDER();

        private DISH_COLLECTION_TYPE_REORDER() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISH_COLLECTION_TYPE_REORDER);
        }

        public final int hashCode() {
            return -1163060891;
        }

        public final String toString() {
            return "DISH_COLLECTION_TYPE_REORDER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishCollectionType$DISH_COLLECTION_TYPE_TOPPICKS;", "Lcom/swiggy/presentation/food/v2/DishCollectionType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DISH_COLLECTION_TYPE_TOPPICKS extends DishCollectionType {

        @NotNull
        public static final DISH_COLLECTION_TYPE_TOPPICKS INSTANCE = new DISH_COLLECTION_TYPE_TOPPICKS();

        private DISH_COLLECTION_TYPE_TOPPICKS() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DISH_COLLECTION_TYPE_TOPPICKS);
        }

        public final int hashCode() {
            return 2102502643;
        }

        public final String toString() {
            return "DISH_COLLECTION_TYPE_TOPPICKS";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishCollectionType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/DishCollectionType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends DishCollectionType {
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

        @Override // com.swiggy.presentation.food.v2.DishCollectionType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27091a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private DishCollectionType(int i2) {
        this.f27091a = i2;
    }

    @NotNull
    public static final DishCollectionType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27091a() {
        return this.f27091a;
    }

    public /* synthetic */ DishCollectionType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
