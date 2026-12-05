package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/CategoryType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CATEGORY_TYPE_INVALID", "CATEGORY_TYPE_ITEM", "CATEGORY_TYPE_RECOMMENDED", "CATEGORY_TYPE_SUGGESTED", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/CategoryType$CATEGORY_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/CategoryType$CATEGORY_TYPE_ITEM;", "Lcom/swiggy/presentation/food/v2/CategoryType$CATEGORY_TYPE_RECOMMENDED;", "Lcom/swiggy/presentation/food/v2/CategoryType$CATEGORY_TYPE_SUGGESTED;", "Lcom/swiggy/presentation/food/v2/CategoryType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class CategoryType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<CategoryType> ADAPTER = new y0(kotlin.jvm.internal.q.a(CategoryType.class), Syntax.PROTO_3, CATEGORY_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27084a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/CategoryType$CATEGORY_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/CategoryType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CATEGORY_TYPE_INVALID extends CategoryType {

        @NotNull
        public static final CATEGORY_TYPE_INVALID INSTANCE = new CATEGORY_TYPE_INVALID();

        private CATEGORY_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CATEGORY_TYPE_INVALID);
        }

        public final int hashCode() {
            return 2580230;
        }

        public final String toString() {
            return "CATEGORY_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/CategoryType$CATEGORY_TYPE_ITEM;", "Lcom/swiggy/presentation/food/v2/CategoryType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CATEGORY_TYPE_ITEM extends CategoryType {

        @NotNull
        public static final CATEGORY_TYPE_ITEM INSTANCE = new CATEGORY_TYPE_ITEM();

        private CATEGORY_TYPE_ITEM() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CATEGORY_TYPE_ITEM);
        }

        public final int hashCode() {
            return 369801284;
        }

        public final String toString() {
            return "CATEGORY_TYPE_ITEM";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/CategoryType$CATEGORY_TYPE_RECOMMENDED;", "Lcom/swiggy/presentation/food/v2/CategoryType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CATEGORY_TYPE_RECOMMENDED extends CategoryType {

        @NotNull
        public static final CATEGORY_TYPE_RECOMMENDED INSTANCE = new CATEGORY_TYPE_RECOMMENDED();

        private CATEGORY_TYPE_RECOMMENDED() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CATEGORY_TYPE_RECOMMENDED);
        }

        public final int hashCode() {
            return 1582441450;
        }

        public final String toString() {
            return "CATEGORY_TYPE_RECOMMENDED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/CategoryType$CATEGORY_TYPE_SUGGESTED;", "Lcom/swiggy/presentation/food/v2/CategoryType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CATEGORY_TYPE_SUGGESTED extends CategoryType {

        @NotNull
        public static final CATEGORY_TYPE_SUGGESTED INSTANCE = new CATEGORY_TYPE_SUGGESTED();

        private CATEGORY_TYPE_SUGGESTED() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CATEGORY_TYPE_SUGGESTED);
        }

        public final int hashCode() {
            return 637668466;
        }

        public final String toString() {
            return "CATEGORY_TYPE_SUGGESTED";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/CategoryType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/CategoryType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static CategoryType a(int i2) {
            if (i2 == 0) {
                return CATEGORY_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return CATEGORY_TYPE_ITEM.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : CATEGORY_TYPE_SUGGESTED.INSTANCE;
            }
            return CATEGORY_TYPE_RECOMMENDED.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/CategoryType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/CategoryType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends CategoryType {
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

        @Override // com.swiggy.presentation.food.v2.CategoryType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27084a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private CategoryType(int i2) {
        this.f27084a = i2;
    }

    @NotNull
    public static final CategoryType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27084a() {
        return this.f27084a;
    }

    public /* synthetic */ CategoryType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
