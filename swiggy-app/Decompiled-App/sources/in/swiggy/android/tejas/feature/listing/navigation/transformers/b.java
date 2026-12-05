package in.swiggy.android.tejas.feature.listing.navigation.transformers;

import com.swiggy.gandalf.widgets.v2.CategorySelection;
import com.swiggy.gandalf.widgets.v2.Navigation;
import com.swiggy.gandalf.widgets.v2.Tab;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import in.swiggy.android.tejas.commons.listing.navigation.transformers.TabEntityTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.navigation.model.NavigationViewType;
import in.swiggy.android.tejas.feature.listing.navigation.model.d;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final c categoryEntityTransformer;

    @NotNull
    private final c tabTransformer;

    public b(TabEntityTransformer tabEntityTransformer, a aVar) {
        this.tabTransformer = tabEntityTransformer;
        this.categoryEntityTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        NavigationViewType navigationViewType;
        Navigation navigation = (Navigation) obj;
        navigation.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = navigation.getTab().iterator();
        while (it.hasNext()) {
            TabEntity tabEntity = (TabEntity) this.tabTransformer.transform((Tab) it.next());
            if (tabEntity != null) {
                arrayList.add(tabEntity);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = navigation.getCategories().iterator();
        while (it2.hasNext()) {
            in.swiggy.android.tejas.feature.listing.navigation.model.b bVar = (in.swiggy.android.tejas.feature.listing.navigation.model.b) this.categoryEntityTransformer.transform((CategorySelection) it2.next());
            if (bVar != null) {
                arrayList2.add(bVar);
            }
        }
        com.swiggy.gandalf.widgets.v2.NavigationViewType navigation_view_type = navigation.getNavigation_view_type();
        if (Intrinsics.e(navigation_view_type, com.swiggy.gandalf.widgets.v2.NavigationViewType.NAVIGATION_VIEW_TYPE_HORIZONTAL_TABS.INSTANCE)) {
            navigationViewType = NavigationViewType.NAVIGATION_VIEW_TYPE_HORIZONTAL_TABS;
        } else {
            navigationViewType = (!Intrinsics.e(navigation_view_type, com.swiggy.gandalf.widgets.v2.NavigationViewType.NAVIGATION_VIEW_TYPE_INVALID.INSTANCE) && Intrinsics.e(navigation_view_type, com.swiggy.gandalf.widgets.v2.NavigationViewType.NAVIGATION_VIEW_TYPE_VERTICAL_TABS.INSTANCE)) ? NavigationViewType.NAVIGATION_VIEW_TYPE_VERTICAL_TABS : NavigationViewType.NAVIGATION_VIEW_TYPE_INVALID_TABS;
        }
        return new d(new in.swiggy.android.tejas.feature.listing.navigation.model.c(arrayList, arrayList2, navigation.getHide_tab(), navigation.getMeta(), navigationViewType));
    }
}
