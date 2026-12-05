package in.swiggy.android.discovery.usecases;

import com.swiggy.presentation.food.v2.PageType;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;

/* JADX INFO: loaded from: classes6.dex */
public final class v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.apputils.relevance.interfaces.b f42995a;
    public dagger.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PageType f42996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f42997d;

    public v1(in.swiggy.android.apputils.relevance.interfaces.b bVar, dagger.b bVar2, kotlinx.coroutines.d0 d0Var, PageType pageType, String str) {
        bVar.getClass();
        d0Var.getClass();
        pageType.getClass();
        this.f42995a = bVar;
        this.b = bVar2;
        this.f42996c = pageType;
        this.f42997d = str;
    }

    public final void a(in.swiggy.android.mvvm.base.a aVar, ListingCardEntity listingCardEntity) {
        aVar.getClass();
        listingCardEntity.getClass();
        dagger.b bVar = this.b;
        if (bVar == null) {
            return;
        }
        boolean z = aVar instanceof in.swiggy.android.mxn.feature.stackedwidget.n;
        in.swiggy.android.apputils.relevance.interfaces.b bVar2 = this.f42995a;
        PageType pageType = this.f42996c;
        if (z) {
            in.swiggy.android.mxn.feature.stackedwidget.n nVar = (in.swiggy.android.mxn.feature.stackedwidget.n) aVar;
            nVar.s = pageType;
            nVar.r = bVar2;
            nVar.q = bVar;
            return;
        }
        if (listingCardEntity.getRelevance() == null) {
            return;
        }
        in.swiggy.android.mxn.relevance.d dVar = new in.swiggy.android.mxn.relevance.d(listingCardEntity.getRelevance(), aVar, this.f42995a, this.f42996c, this.f42997d);
        bVar.injectMembers(dVar);
        if (aVar instanceof in.swiggy.android.widget.commons.d) {
            ((in.swiggy.android.widget.commons.d) aVar).setOrchestratorProvider(dVar);
            return;
        }
        if (aVar instanceof in.swiggy.android.mxn.grid.nativemxn.o) {
            in.swiggy.android.mxn.grid.nativemxn.o oVar = (in.swiggy.android.mxn.grid.nativemxn.o) aVar;
            oVar.n3 = pageType;
            oVar.m3 = bVar2;
            oVar.o3 = bVar;
            return;
        }
        if (aVar instanceof in.swiggy.android.mxn.grid.nativemxn.u) {
            in.swiggy.android.mxn.grid.nativemxn.u uVar = (in.swiggy.android.mxn.grid.nativemxn.u) aVar;
            uVar.O3 = pageType;
            uVar.N3 = bVar2;
            uVar.T3 = bVar;
        }
    }
}
