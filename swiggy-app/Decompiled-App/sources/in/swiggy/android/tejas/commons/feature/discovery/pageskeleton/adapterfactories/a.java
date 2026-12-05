package in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.adapterfactories;

import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.ContextualTriggerGroupedEntity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.ShimmerCommsGroupedEntity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import in.swiggy.android.tejas.commons.feature.dropboxStore.typeadapters.b;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarEntity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    @NotNull
    public static final a INSTANCE = new a();

    private a() {
    }

    public static b a() {
        b bVar = new b();
        bVar.f(BottomBarEntity.class);
        bVar.f(SearchBarEntity.class);
        bVar.f(ContextualTriggerGroupedEntity.class);
        bVar.f(ShimmerCommsGroupedEntity.class);
        return bVar;
    }
}
