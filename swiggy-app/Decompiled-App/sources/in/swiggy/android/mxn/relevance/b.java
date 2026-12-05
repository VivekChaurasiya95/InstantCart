package in.swiggy.android.mxn.relevance;

import com.swiggy.presentation.food.v2.PageType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {
    public static final String a(a aVar, PageType pageType) {
        if (Intrinsics.e(pageType, PageType.PAGE_TYPE_HOME.INSTANCE)) {
            return "ux4-home-page";
        }
        if (Intrinsics.e(pageType, PageType.PAGE_TYPE_FOOD.INSTANCE)) {
            return "food-page";
        }
        return Intrinsics.e(pageType, PageType.PAGE_TYPE_COLLECTION.INSTANCE) ? "collection" : "";
    }
}
