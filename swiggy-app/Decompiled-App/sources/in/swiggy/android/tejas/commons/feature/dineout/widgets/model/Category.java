package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Category;", "Landroid/os/Parcelable;", "categoryType", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/CategoryType;", "vegClassifier", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VegClassifier;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/CategoryType;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VegClassifier;)V", "getCategoryType", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/CategoryType;", "getVegClassifier", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VegClassifier;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Category implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<Category> CREATOR = new Creator();
    private final CategoryType categoryType;

    @NotNull
    private final VegClassifier vegClassifier;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<Category> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Category createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Category(parcel.readInt() == 0 ? null : CategoryType.valueOf(parcel.readString()), VegClassifier.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Category[] newArray(int i2) {
            return new Category[i2];
        }
    }

    public Category(CategoryType categoryType, @NotNull VegClassifier vegClassifier) {
        vegClassifier.getClass();
        this.categoryType = categoryType;
        this.vegClassifier = vegClassifier;
    }

    public static /* synthetic */ Category copy$default(Category category, CategoryType categoryType, VegClassifier vegClassifier, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            categoryType = category.categoryType;
        }
        if ((i2 & 2) != 0) {
            vegClassifier = category.vegClassifier;
        }
        return category.copy(categoryType, vegClassifier);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CategoryType getCategoryType() {
        return this.categoryType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VegClassifier getVegClassifier() {
        return this.vegClassifier;
    }

    @NotNull
    public final Category copy(CategoryType categoryType, @NotNull VegClassifier vegClassifier) {
        vegClassifier.getClass();
        return new Category(categoryType, vegClassifier);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Category)) {
            return false;
        }
        Category category = (Category) other;
        return this.categoryType == category.categoryType && this.vegClassifier == category.vegClassifier;
    }

    public final CategoryType getCategoryType() {
        return this.categoryType;
    }

    @NotNull
    public final VegClassifier getVegClassifier() {
        return this.vegClassifier;
    }

    public int hashCode() {
        CategoryType categoryType = this.categoryType;
        return this.vegClassifier.hashCode() + ((categoryType == null ? 0 : categoryType.hashCode()) * 31);
    }

    @NotNull
    public String toString() {
        return "Category(categoryType=" + this.categoryType + ", vegClassifier=" + this.vegClassifier + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        CategoryType categoryType = this.categoryType;
        if (categoryType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(categoryType.name());
        }
        dest.writeString(this.vegClassifier.name());
    }
}
