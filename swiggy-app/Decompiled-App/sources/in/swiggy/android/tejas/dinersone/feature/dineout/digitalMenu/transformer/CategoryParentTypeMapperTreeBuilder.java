package in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.transformer;

import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.CategoryItem;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.CategoryLevel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/transformer/CategoryParentTypeMapperTreeBuilder;", "", "<init>", "()V", "buildCategoryTree", "", "Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/CategoryItem;", "flatCategories", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CategoryParentTypeMapperTreeBuilder {

    @NotNull
    public static final CategoryParentTypeMapperTreeBuilder INSTANCE = new CategoryParentTypeMapperTreeBuilder();

    private CategoryParentTypeMapperTreeBuilder() {
    }

    @NotNull
    public final List<CategoryItem> buildCategoryTree(@NotNull List<CategoryItem> flatCategories) {
        flatCategories.getClass();
        if (flatCategories.isEmpty()) {
            return EmptyList.f87280a;
        }
        List<CategoryItem> list = flatCategories;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((CategoryItem) it.next()).getSubCategories().isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        String parentId = ((CategoryItem) obj).getParentId();
                        if (parentId == null || StringsKt.T(parentId)) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(CategoryItem.copy$default((CategoryItem) it2.next(), null, null, CategoryLevel.L2, null, null, null, null, null, 249, null));
                    }
                    return arrayList2;
                }
            }
        }
        ArrayList<CategoryItem> arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            String parentId2 = ((CategoryItem) obj2).getParentId();
            if (parentId2 == null || StringsKt.T(parentId2)) {
                arrayList3.add(obj2);
            }
        }
        if (arrayList3.isEmpty()) {
            ArrayList arrayList4 = new ArrayList(b0.q(list, 10));
            Iterator<T> it3 = list.iterator();
            while (it3.hasNext()) {
                arrayList4.add(CategoryItem.copy$default((CategoryItem) it3.next(), null, null, CategoryLevel.L2, null, null, null, null, null, 249, null));
            }
            return arrayList4;
        }
        ArrayList arrayList5 = new ArrayList(b0.q(arrayList3, 10));
        for (CategoryItem categoryItem : arrayList3) {
            ArrayList arrayList6 = new ArrayList();
            for (Object obj3 : list) {
                if (Intrinsics.e(((CategoryItem) obj3).getParentId(), categoryItem.getId())) {
                    arrayList6.add(obj3);
                }
            }
            ArrayList arrayList7 = new ArrayList(b0.q(arrayList6, 10));
            Iterator it4 = arrayList6.iterator();
            while (it4.hasNext()) {
                arrayList7.add(CategoryItem.copy$default((CategoryItem) it4.next(), null, categoryItem.getId(), CategoryLevel.L3, null, null, null, null, null, 249, null));
            }
            arrayList5.add(CategoryItem.copy$default(categoryItem, null, null, CategoryLevel.L2, null, null, null, null, arrayList7, 121, null));
        }
        return arrayList5;
    }
}
