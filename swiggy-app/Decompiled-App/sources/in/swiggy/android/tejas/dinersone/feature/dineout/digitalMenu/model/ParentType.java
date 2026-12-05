package in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model;

import androidx.appcompat.widget.a1;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/ParentType;", "", "id", "", "parentName", "Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/NameInfo;", g.CATEGORIES_XP_KEY, "", "Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/CategoryItem;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/NameInfo;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getParentName", "()Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/NameInfo;", "getCategories", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ParentType {

    @NotNull
    private final List<CategoryItem> categories;

    @NotNull
    private final String id;

    @NotNull
    private final NameInfo parentName;

    public ParentType(@NotNull String str, @NotNull NameInfo nameInfo, @NotNull List<CategoryItem> list) {
        str.getClass();
        nameInfo.getClass();
        list.getClass();
        this.id = str;
        this.parentName = nameInfo;
        this.categories = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParentType copy$default(ParentType parentType, String str, NameInfo nameInfo, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = parentType.id;
        }
        if ((i2 & 2) != 0) {
            nameInfo = parentType.parentName;
        }
        if ((i2 & 4) != 0) {
            list = parentType.categories;
        }
        return parentType.copy(str, nameInfo, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NameInfo getParentName() {
        return this.parentName;
    }

    @NotNull
    public final List<CategoryItem> component3() {
        return this.categories;
    }

    @NotNull
    public final ParentType copy(@NotNull String id, @NotNull NameInfo parentName, @NotNull List<CategoryItem> categories) {
        id.getClass();
        parentName.getClass();
        categories.getClass();
        return new ParentType(id, parentName, categories);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParentType)) {
            return false;
        }
        ParentType parentType = (ParentType) other;
        return Intrinsics.e(this.id, parentType.id) && Intrinsics.e(this.parentName, parentType.parentName) && Intrinsics.e(this.categories, parentType.categories);
    }

    @NotNull
    public final List<CategoryItem> getCategories() {
        return this.categories;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final NameInfo getParentName() {
        return this.parentName;
    }

    public int hashCode() {
        return this.categories.hashCode() + ((this.parentName.hashCode() + (this.id.hashCode() * 31)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.id;
        NameInfo nameInfo = this.parentName;
        List<CategoryItem> list = this.categories;
        StringBuilder sb = new StringBuilder("ParentType(id=");
        sb.append(str);
        sb.append(", parentName=");
        sb.append(nameInfo);
        sb.append(", categories=");
        return a1.m(sb, list, ")");
    }
}
