package in.swiggy.android.dash.timeline.list.viewModel;

import android.content.SharedPreferences;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.searchsuggestion.j0;
import in.swiggy.android.searchsuggestion.m0;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40990a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f40991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f40992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f40993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f40994f;

    public /* synthetic */ c(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, int i2) {
        this.f40990a = i2;
        this.b = eVar;
        this.f40991c = eVar2;
        this.f40992d = eVar3;
        this.f40993e = eVar4;
        this.f40994f = eVar5;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f40990a;
        dagger.internal.e eVar = this.f40994f;
        dagger.internal.e eVar2 = this.f40993e;
        dagger.internal.e eVar3 = this.f40992d;
        dagger.internal.e eVar4 = this.f40991c;
        dagger.internal.e eVar5 = this.b;
        switch (i2) {
            case 0:
                b bVar = (b) obj;
                bVar.f40978a = (in.swiggy.android.mvvm.services.k) eVar5.get();
                bVar.b = (in.swiggy.android.commons.utils.contextservice.c) eVar3.get();
                bVar.f40979c = (in.swiggy.android.commonsFeature.utils.a) eVar2.get();
                bVar.f40980d = (in.swiggy.android.commonsui.view.fonts.d) eVar.get();
                break;
            case 1:
                in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f fVar = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f) obj;
                fVar.b = (in.swiggy.android.analytics.interfaces.a) eVar5.get();
                fVar.f45760c = (in.swiggy.android.analytics.newrelic.b) eVar4.get();
                fVar.f45779i = (in.swiggy.android.commonsui.utils.dls.j) eVar3.get();
                fVar.f45780j = (in.swiggy.android.commonsui.utils.dls.i) eVar2.get();
                fVar.f45781k = (d0) eVar.get();
                break;
            case 2:
                in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k kVar = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k) obj;
                kVar.f45809f = (in.swiggy.android.dovoucher.utils.b) eVar5.get();
                kVar.f45810g = (in.swiggy.android.repositories.interfaces.a) eVar4.get();
                kVar.f45811h = (in.swiggy.android.mvvm.services.k) eVar3.get();
                kVar.f45812i = (in.swiggy.android.listingkit.interfaces.k) eVar2.get();
                kVar.f45813j = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                break;
            case 3:
                in.swiggy.android.instamart_widgets.featuredproducts.l lVar = (in.swiggy.android.instamart_widgets.featuredproducts.l) obj;
                lVar.q = (in.swiggy.android.analytics.interfaces.a) eVar5.get();
                lVar.B = (in.swiggy.android.mvvm.services.k) eVar4.get();
                lVar.r = (in.swiggy.android.commonsui.lifecycle.a) eVar3.get();
                lVar.s = (in.swiggy.android.listingkit.handlers.c) eVar2.get();
                lVar.C = (dagger.b) eVar.get();
                break;
            case 4:
                in.swiggy.android.instamart_widgets.pdp.actioncard.b bVar2 = (in.swiggy.android.instamart_widgets.pdp.actioncard.b) obj;
                bVar2.f54749k = (in.swiggy.android.commonsui.utils.dls.j) eVar5.get();
                bVar2.f54750l = (in.swiggy.android.analytics.interfaces.a) eVar4.get();
                bVar2.f54751m = (in.swiggy.android.mvvm.services.k) eVar2.get();
                bVar2.n = (in.swiggy.android.listingkit.interfaces.k) eVar.get();
                break;
            case 5:
                in.swiggy.android.instamart_widgets.searchresults.nofilter.a aVar = (in.swiggy.android.instamart_widgets.searchresults.nofilter.a) obj;
                aVar.f54894h = (in.swiggy.android.analytics.interfaces.a) eVar5.get();
                aVar.f54895i = dagger.internal.b.a(eVar4);
                aVar.f54896j = (in.swiggy.android.instamart.repository.k) eVar3.get();
                aVar.f54897k = (in.swiggy.android.mvvm.services.k) eVar2.get();
                aVar.f54898l = (in.swiggy.android.repositories.listing.d) eVar.get();
                break;
            case 6:
                in.swiggy.android.itemcollection.quicks.viewmodel.d dVar = (in.swiggy.android.itemcollection.quicks.viewmodel.d) obj;
                dVar.q = dagger.internal.b.a(eVar5);
                dVar.r = (in.swiggy.android.mvvm.services.k) eVar4.get();
                dVar.u = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                dVar.v = (in.swiggy.android.dish.impl.a) eVar2.get();
                dVar.w = (in.swiggy.android.dishkit.interfaces.a) eVar.get();
                break;
            case 7:
                in.swiggy.android.menu.category.j jVar = (in.swiggy.android.menu.category.j) obj;
                jVar.f55707k = (in.swiggy.android.analytics.interfaces.a) eVar5.get();
                jVar.f55708l = (in.swiggy.android.mvvm.services.k) eVar4.get();
                jVar.f55709m = (in.swiggy.android.commons.utils.contextservice.c) eVar3.get();
                jVar.n = (in.swiggy.android.commons.utils.a) eVar2.get();
                jVar.f55706j = (in.swiggy.android.listingkit.handlers.a) eVar.get();
                break;
            case 8:
                in.swiggy.android.menucommons.viewmodel.d dVar2 = (in.swiggy.android.menucommons.viewmodel.d) obj;
                dVar2.b = (in.swiggy.android.mvvm.services.k) eVar5.get();
                dVar2.f56170c = (in.swiggy.android.commons.utils.contextservice.c) eVar4.get();
                dVar2.f56171d = (IMroCartService) eVar3.get();
                dVar2.f56173f = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                dVar2.f56174g = (h1) eVar.get();
                break;
            case 9:
                in.swiggy.android.menupage.viewmodel.x xVar = (in.swiggy.android.menupage.viewmodel.x) obj;
                xVar.s = (in.swiggy.android.mvvm.services.k) eVar5.get();
                xVar.t = (in.swiggy.android.commons.utils.contextservice.c) eVar4.get();
                xVar.u = (io.reactivex.internal.disposables.a) eVar3.get();
                xVar.v = (in.swiggy.android.menu.impl.a) eVar2.get();
                xVar.w = (ICartServiceProvider) eVar.get();
                break;
            case 10:
                in.swiggy.android.mxn.feature.habitforming.b bVar3 = (in.swiggy.android.mxn.feature.habitforming.b) obj;
                bVar3.n = (in.swiggy.android.listingkit.interfaces.k) eVar5.get();
                bVar3.o = (in.swiggy.android.commons.utils.contextservice.c) eVar4.get();
                bVar3.p = (in.swiggy.android.mvvm.services.k) eVar3.get();
                bVar3.q = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                bVar3.r = (SharedPreferences) eVar.get();
                break;
            case 11:
                in.swiggy.android.mxn.gifting.grid.viewmodel.items.b bVar4 = (in.swiggy.android.mxn.gifting.grid.viewmodel.items.b) obj;
                bVar4.f59338m = (in.swiggy.android.commonsui.utils.dls.j) eVar5.get();
                bVar4.n = (in.swiggy.android.exoplayer.b) eVar4.get();
                bVar4.o = (in.swiggy.android.commonsui.utils.dls.i) eVar3.get();
                bVar4.p = (in.swiggy.android.mvvm.services.k) eVar2.get();
                bVar4.q = (SharedPreferences) eVar.get();
                break;
            case 12:
                in.swiggy.android.mxn.grid.nativemxn.o oVar = (in.swiggy.android.mxn.grid.nativemxn.o) obj;
                oVar.A = (io.reactivex.d) eVar5.get();
                oVar.B = (in.swiggy.android.mxn.grid.nativemxn.j) eVar4.get();
                oVar.C = ((Boolean) eVar3.get()).booleanValue();
                oVar.D = new WeakReference((in.swiggy.android.listingkit.handlers.c) eVar2.get());
                oVar.l3 = (in.swiggy.android.widget.commons.relevance.b) eVar.get();
                break;
            case 13:
                in.swiggy.android.mxn.instamart.shoppingList.search.a aVar2 = (in.swiggy.android.mxn.instamart.shoppingList.search.a) obj;
                aVar2.f59942e = dagger.internal.b.a(eVar5);
                aVar2.p = dagger.internal.b.a(eVar4);
                aVar2.q = dagger.internal.b.a(eVar3);
                aVar2.r = (String) eVar2.get();
                aVar2.s = dagger.internal.b.a(eVar);
                break;
            case 14:
                in.swiggy.android.orderdetails.controllerservices.impl.a aVar3 = (in.swiggy.android.orderdetails.controllerservices.impl.a) obj;
                aVar3.f61171c = (in.swiggy.android.commoninterfaces.l) eVar5.get();
                aVar3.f61172d = (in.swiggy.android.differentialapps.b) eVar2.get();
                aVar3.f61173e = (in.swiggy.android.mvvm.services.k) eVar.get();
                break;
            case 15:
                in.swiggy.android.searchresults.categories.b bVar5 = (in.swiggy.android.searchresults.categories.b) obj;
                bVar5.f63974f = (in.swiggy.android.analytics.interfaces.a) eVar5.get();
                bVar5.f63975g = (in.swiggy.android.mvvm.services.k) eVar4.get();
                bVar5.f63976h = (in.swiggy.android.commonsui.view.fonts.d) eVar3.get();
                bVar5.f63977i = (in.swiggy.android.searchcommons.f) eVar2.get();
                bVar5.f63978j = (in.swiggy.android.feature.search.modular.provider.a) eVar.get();
                break;
            case 16:
                j0 j0Var = (j0) obj;
                j0Var.b = (in.swiggy.android.mvvm.services.k) eVar5.get();
                j0Var.f64186c = (in.swiggy.android.commonsui.view.fonts.d) eVar3.get();
                j0Var.f64187d = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                j0Var.f64188e = (in.swiggy.android.listingkit.interfaces.k) eVar.get();
                break;
            case 17:
                m0 m0Var = (m0) obj;
                m0Var.b = (in.swiggy.android.mvvm.services.k) eVar5.get();
                m0Var.f64199c = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                m0Var.f64200d = (in.swiggy.android.listingkit.interfaces.k) eVar.get();
                break;
            default:
                in.swiggy.android.viewmodelfactoryutils.error.g gVar = (in.swiggy.android.viewmodelfactoryutils.error.g) obj;
                gVar.f68410e = (in.swiggy.android.commons.utils.contextservice.c) eVar5.get();
                gVar.f68411f = (in.swiggy.android.mvvm.services.k) eVar4.get();
                gVar.f68412g = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                gVar.f68413h = (SharedPreferences) eVar2.get();
                gVar.f68414i = (in.swiggy.android.commonsui.view.illustration.o) eVar.get();
                break;
        }
    }
}
