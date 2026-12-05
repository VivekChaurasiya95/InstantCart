package in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.model;

import androidx.activity.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/parentcategory/model/CategoryInfo;", "", "info", "", "Lin/swiggy/android/tejas/dinersone/feature/dineout/parentcategory/model/ParentCategoryItem;", "<init>", "(Ljava/util/List;)V", "getInfo", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CategoryInfo {

    @NotNull
    private final List<ParentCategoryItem> info;

    public CategoryInfo(@NotNull List<ParentCategoryItem> list) {
        list.getClass();
        this.info = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CategoryInfo copy$default(CategoryInfo categoryInfo, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = categoryInfo.info;
        }
        return categoryInfo.copy(list);
    }

    @NotNull
    public final List<ParentCategoryItem> component1() {
        return this.info;
    }

    @NotNull
    public final CategoryInfo copy(@NotNull List<ParentCategoryItem> info) {
        info.getClass();
        return new CategoryInfo(info);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CategoryInfo) && Intrinsics.e(this.info, ((CategoryInfo) other).info);
    }

    @NotNull
    public final List<ParentCategoryItem> getInfo() {
        return this.info;
    }

    public int hashCode() {
        return this.info.hashCode();
    }

    @NotNull
    public String toString() {
        return a.k("CategoryInfo(info=", ")", this.info);
    }
}
