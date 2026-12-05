package in.swiggy.android.tejas.feature.menu;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements IMeuItemCollectionResultAPI {

    @NotNull
    private final in.swiggy.android.commons.utils.a appBuildDetails;

    @NotNull
    private final IMenuItemCollection itemCollection;

    public d(IMenuItemCollection iMenuItemCollection, in.swiggy.android.commons.utils.a aVar) {
        iMenuItemCollection.getClass();
        aVar.getClass();
        this.itemCollection = iMenuItemCollection;
        this.appBuildDetails = aVar;
    }

    @Override // in.swiggy.android.tejas.feature.menu.IMeuItemCollectionResultAPI
    public final Object getItemCollection(String str, String str2, double d2, double d3, kotlin.coroutines.d dVar) {
        boolean zG = ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g();
        IMenuItemCollection iMenuItemCollection = this.itemCollection;
        return zG ? iMenuItemCollection.getItemCollection(str, str2, d2, d3, dVar) : iMenuItemCollection.getItemCollectionJson(str, str2, d2, d3, dVar);
    }
}
