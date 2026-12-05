package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/swiggy/presentation/food/v2/Category;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/Category$CategoryType;", "type", "Lcom/swiggy/presentation/food/v2/VegClassifier;", "veg_classifier", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/Category$CategoryType;Lcom/swiggy/presentation/food/v2/VegClassifier;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/Category$CategoryType;", "getType", "()Lcom/swiggy/presentation/food/v2/Category$CategoryType;", "Lcom/swiggy/presentation/food/v2/VegClassifier;", "getVeg_classifier", "()Lcom/swiggy/presentation/food/v2/VegClassifier;", "CategoryType", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Category extends Message {

    @NotNull
    public static final ProtoAdapter<Category> ADAPTER = new v0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Category.class), "type.googleapis.com/swiggy.presentation.food.v2.Category", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/voucher.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Category$CategoryType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final CategoryType type;

    @WireField(adapter = "com.swiggy.presentation.food.v2.VegClassifier#ADAPTER", jsonName = "vegClassifier", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final VegClassifier veg_classifier;

    public /* synthetic */ Category(CategoryType categoryType, VegClassifier vegClassifier, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? CategoryType.CATEGORY_TYPE_INVALID.INSTANCE : categoryType, (i2 & 2) != 0 ? VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE : vegClassifier, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static Category a(Category category, ByteString byteString) {
        CategoryType categoryType = category.type;
        VegClassifier vegClassifier = category.veg_classifier;
        category.getClass();
        return new Category(categoryType, vegClassifier, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Category)) {
            return false;
        }
        Category category = (Category) obj;
        return Intrinsics.e(unknownFields(), category.unknownFields()) && Intrinsics.e(this.type, category.type) && Intrinsics.e(this.veg_classifier, category.veg_classifier);
    }

    @NotNull
    public final CategoryType getType() {
        return this.type;
    }

    @NotNull
    public final VegClassifier getVeg_classifier() {
        return this.veg_classifier;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.veg_classifier.hashCode() + ((this.type.hashCode() + (unknownFields().hashCode() * 37)) * 37);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("type=" + this.type);
        arrayList.add("veg_classifier=" + this.veg_classifier);
        return CollectionsKt.b0(arrayList, ", ", "Category{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/Category$CategoryType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CATEGORY_TYPE_INVALID", "CATEGORY_TYPE_FOOD", "CATEGORY_TYPE_DINECASH_OFFER", "Unrecognized", "Lcom/swiggy/presentation/food/v2/Category$CategoryType$CATEGORY_TYPE_DINECASH_OFFER;", "Lcom/swiggy/presentation/food/v2/Category$CategoryType$CATEGORY_TYPE_FOOD;", "Lcom/swiggy/presentation/food/v2/Category$CategoryType$CATEGORY_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/Category$CategoryType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class CategoryType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<CategoryType> ADAPTER = new u0(kotlin.jvm.internal.q.a(CategoryType.class), Syntax.PROTO_3, CATEGORY_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27083a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Category$CategoryType$CATEGORY_TYPE_DINECASH_OFFER;", "Lcom/swiggy/presentation/food/v2/Category$CategoryType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CATEGORY_TYPE_DINECASH_OFFER extends CategoryType {

            @NotNull
            public static final CATEGORY_TYPE_DINECASH_OFFER INSTANCE = new CATEGORY_TYPE_DINECASH_OFFER();

            private CATEGORY_TYPE_DINECASH_OFFER() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CATEGORY_TYPE_DINECASH_OFFER);
            }

            public final int hashCode() {
                return 342838399;
            }

            public final String toString() {
                return "CATEGORY_TYPE_DINECASH_OFFER";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Category$CategoryType$CATEGORY_TYPE_FOOD;", "Lcom/swiggy/presentation/food/v2/Category$CategoryType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CATEGORY_TYPE_FOOD extends CategoryType {

            @NotNull
            public static final CATEGORY_TYPE_FOOD INSTANCE = new CATEGORY_TYPE_FOOD();

            private CATEGORY_TYPE_FOOD() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CATEGORY_TYPE_FOOD);
            }

            public final int hashCode() {
                return -94073743;
            }

            public final String toString() {
                return "CATEGORY_TYPE_FOOD";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Category$CategoryType$CATEGORY_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/Category$CategoryType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return 408131812;
            }

            public final String toString() {
                return "CATEGORY_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/Category$CategoryType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/Category$CategoryType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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

            @Override // com.swiggy.presentation.food.v2.Category.CategoryType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27070a() {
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
            this.f27083a = i2;
        }

        @NotNull
        public static final CategoryType fromValue(int i2) {
            if (i2 == 0) {
                return CATEGORY_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : CATEGORY_TYPE_DINECASH_OFFER.INSTANCE;
            }
            return CATEGORY_TYPE_FOOD.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27070a() {
            return this.f27083a;
        }

        public /* synthetic */ CategoryType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public Category() {
        this(null, null, null, 7, null);
    }

    public Category(@NotNull CategoryType categoryType, @NotNull VegClassifier vegClassifier, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = categoryType;
        this.veg_classifier = vegClassifier;
    }
}
