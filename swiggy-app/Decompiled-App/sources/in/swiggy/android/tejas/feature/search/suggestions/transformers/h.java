package in.swiggy.android.tejas.feature.search.suggestions.transformers;

import androidx.work.impl.model.p;
import com.swiggy.gandalf.widgets.v2.SubCategoryIcon;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SubCategoryIcon subCategoryIcon = (SubCategoryIcon) obj;
        subCategoryIcon.getClass();
        if (Intrinsics.e(subCategoryIcon, SubCategoryIcon.SUB_CATEGORY_ICON_ARROW.INSTANCE)) {
            return in.swiggy.android.tejas.feature.search.suggestions.model.SubCategoryIcon.Arrow;
        }
        if (Intrinsics.e(subCategoryIcon, SubCategoryIcon.SUB_CATEGORY_ICON_NONE.INSTANCE)) {
            return in.swiggy.android.tejas.feature.search.suggestions.model.SubCategoryIcon.None;
        }
        if (Intrinsics.e(subCategoryIcon, SubCategoryIcon.SUB_CATEGORY_ICON_INVALID.INSTANCE)) {
            return in.swiggy.android.tejas.feature.search.suggestions.model.SubCategoryIcon.None;
        }
        if (subCategoryIcon instanceof SubCategoryIcon.Unrecognized) {
            return in.swiggy.android.tejas.feature.search.suggestions.model.SubCategoryIcon.None;
        }
        p.j();
        return null;
    }
}
