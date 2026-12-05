package in.swiggy.android.discovery.splitpage;

import android.content.SharedPreferences;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.feature.landing.viewmodel.v;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.mxn.grid.viewmodels.w;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42572a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f42573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f42574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f42575e;

    public /* synthetic */ n(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, int i2) {
        this.f42572a = i2;
        this.b = eVar;
        this.f42573c = eVar2;
        this.f42574d = eVar3;
        this.f42575e = eVar4;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f42572a;
        dagger.internal.e eVar = this.f42575e;
        dagger.internal.e eVar2 = this.f42574d;
        dagger.internal.e eVar3 = this.f42573c;
        dagger.internal.e eVar4 = this.b;
        switch (i2) {
            case 0:
                l lVar = (l) obj;
                lVar.r = (in.swiggy.android.commons.utils.contextservice.c) eVar4.get();
                lVar.s = (in.swiggy.android.mvvm.services.k) eVar3.get();
                lVar.t = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                break;
            case 1:
                in.swiggy.android.dish.crouton.b bVar = (in.swiggy.android.dish.crouton.b) obj;
                bVar.f43384i = (in.swiggy.android.mvvm.services.k) eVar4.get();
                bVar.f43385j = (in.swiggy.android.commons.utils.a) eVar3.get();
                bVar.f43386k = (in.swiggy.android.differentialapps.b) eVar2.get();
                bVar.f43387l = (IFeatureFlags) eVar.get();
                break;
            case 2:
                in.swiggy.android.dish.reorder.a aVar = (in.swiggy.android.dish.reorder.a) obj;
                aVar.f43797g = (in.swiggy.android.mvvm.services.k) eVar4.get();
                aVar.f43798h = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                aVar.f43799i = (h1) eVar2.get();
                aVar.f43796f = (in.swiggy.android.listingkit.handlers.a) eVar.get();
                break;
            case 3:
                in.swiggy.android.docamerapaybill.viewmodels.h hVar = (in.swiggy.android.docamerapaybill.viewmodels.h) obj;
                hVar.f45469d = (in.swiggy.android.commonsui.utils.dls.j) eVar4.get();
                hVar.f45470e = (in.swiggy.android.commonsui.utils.dls.i) eVar3.get();
                hVar.f45471f = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                hVar.f45472g = (in.swiggy.android.commons.utils.gson.c) eVar.get();
                break;
            case 4:
                in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.d dVar = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.d) obj;
                dVar.b = (in.swiggy.android.analytics.interfaces.a) eVar4.get();
                dVar.f45760c = (in.swiggy.android.analytics.newrelic.b) eVar3.get();
                dVar.f45768i = (dagger.b) eVar2.get();
                dVar.f45769j = (dagger.b) eVar.get();
                break;
            case 5:
                in.swiggy.android.dodineoutwidgets.viewmodels.a aVar2 = (in.swiggy.android.dodineoutwidgets.viewmodels.a) obj;
                aVar2.f46676c = (in.swiggy.android.commonsui.utils.dls.j) eVar4.get();
                aVar2.f46677d = (in.swiggy.android.commonsui.utils.dls.i) eVar3.get();
                aVar2.f46678e = (in.swiggy.android.listingkit.interfaces.k) eVar2.get();
                aVar2.f46679f = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                break;
            case 6:
                in.swiggy.android.dodineoutwidgets.viewmodels.rdp.c cVar = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.c) obj;
                cVar.f46870c = (in.swiggy.android.commonsui.utils.dls.j) eVar4.get();
                cVar.f46871d = (in.swiggy.android.commonsui.utils.dls.i) eVar3.get();
                cVar.f46872e = (in.swiggy.android.commons.utils.contextservice.c) eVar2.get();
                cVar.f46873f = (d0) eVar.get();
                break;
            case 7:
                in.swiggy.android.dodineoutwidgets.viewmodels.rdp.b bVar2 = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.b) obj;
                bVar2.b = (in.swiggy.android.mvvm.services.k) eVar4.get();
                bVar2.f46866c = (d0) eVar3.get();
                bVar2.f46867d = (in.swiggy.android.commonsui.utils.dls.j) eVar2.get();
                bVar2.f46868e = (in.swiggy.android.commonsui.utils.dls.i) eVar.get();
                break;
            case 8:
                in.swiggy.android.doutils.factories.a aVar3 = (in.swiggy.android.doutils.factories.a) obj;
                aVar3.f47366c = (in.swiggy.android.commons.utils.contextservice.c) eVar4.get();
                aVar3.f47367d = (in.swiggy.android.mvvm.services.k) eVar3.get();
                aVar3.f47368e = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                break;
            case 9:
                in.swiggy.android.feature.collection.viewmodel.b bVar3 = (in.swiggy.android.feature.collection.viewmodel.b) obj;
                bVar3.f48253d = (in.swiggy.android.mvvm.services.k) eVar4.get();
                bVar3.f48254e = (in.swiggy.android.commons.utils.contextservice.c) eVar3.get();
                bVar3.f48255f = (d0) eVar2.get();
                break;
            case 10:
                v vVar = (v) obj;
                vVar.f49435c = (in.swiggy.android.analytics.interfaces.a) eVar4.get();
                vVar.f49436d = (in.swiggy.android.commonsui.view.fonts.d) eVar3.get();
                vVar.f49437e = (in.swiggy.android.mvvm.services.k) eVar2.get();
                vVar.f49438f = (in.swiggy.android.commons.utils.contextservice.c) eVar.get();
                break;
            case 11:
                in.swiggy.android.feature.print.viewmodels.d dVar2 = (in.swiggy.android.feature.print.viewmodels.d) obj;
                dVar2.getClass();
                dVar2.f49789h = (in.swiggy.android.feature.print.c) eVar3.get();
                dVar2.f49790i = (in.swiggy.android.feature.print.b) eVar2.get();
                dVar2.f49791j = (in.swiggy.android.commons.utils.a) eVar.get();
                break;
            case 12:
                in.swiggy.android.feature.search.collections.f fVar = (in.swiggy.android.feature.search.collections.f) obj;
                fVar.b = (in.swiggy.android.analytics.interfaces.a) eVar4.get();
                fVar.f50210c = (in.swiggy.android.commons.utils.contextservice.c) eVar3.get();
                fVar.f50211d = (in.swiggy.android.mvvm.services.k) eVar2.get();
                fVar.f50212e = (in.swiggy.android.feature.search.collections.e) eVar.get();
                break;
            case 13:
                in.swiggy.android.feature.search.instamart.f fVar2 = (in.swiggy.android.feature.search.instamart.f) obj;
                fVar2.f50394d = (in.swiggy.android.repositories.interfaces.b) eVar4.get();
                fVar2.f50395e = (SharedPreferences) eVar3.get();
                fVar2.f50396f = (io.reactivex.processors.c) eVar2.get();
                fVar2.f50397g = (in.swiggy.android.feature.search.screenname.a) eVar.get();
                break;
            case 14:
                in.swiggy.android.instamart_widgets.infowidget.a aVar4 = (in.swiggy.android.instamart_widgets.infowidget.a) obj;
                aVar4.f54623h = (in.swiggy.android.commonsui.utils.dls.j) eVar4.get();
                aVar4.f54624i = (in.swiggy.android.commons.utils.contextservice.c) eVar3.get();
                aVar4.f54625j = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                aVar4.f54626k = dagger.internal.b.a(eVar);
                break;
            case 15:
                in.swiggy.android.instamart_widgets.multivariant.viewmodel.f fVar3 = (in.swiggy.android.instamart_widgets.multivariant.viewmodel.f) obj;
                fVar3.s = dagger.internal.b.a(eVar4);
                fVar3.t = dagger.internal.b.a(eVar3);
                fVar3.u = dagger.internal.b.a(eVar2);
                fVar3.v = dagger.internal.b.a(eVar);
                break;
            case 16:
                in.swiggy.android.locationhalfcard.viewmodels.f fVar4 = (in.swiggy.android.locationhalfcard.viewmodels.f) obj;
                fVar4.getClass();
                fVar4.f55562j = (in.swiggy.android.compass.defaulting.d) eVar3.get();
                fVar4.f55563k = (in.swiggy.android.mvvm.services.k) eVar2.get();
                fVar4.f55564l = (in.swiggy.android.commons.utils.a) eVar.get();
                break;
            case 17:
                in.swiggy.android.menu.category.m mVar = (in.swiggy.android.menu.category.m) obj;
                mVar.f55716h = (in.swiggy.android.mvvm.services.k) eVar4.get();
                mVar.f55717i = (in.swiggy.android.commons.utils.contextservice.c) eVar3.get();
                mVar.f55718j = (in.swiggy.android.repositories.interfaces.b) eVar2.get();
                mVar.t = (in.swiggy.android.listingkit.handlers.a) eVar.get();
                break;
            case 18:
                in.swiggy.android.menu.header.o oVar = (in.swiggy.android.menu.header.o) obj;
                oVar.f55950h = (in.swiggy.android.commonsui.utils.dls.i) eVar4.get();
                oVar.f55951i = (in.swiggy.android.commons.utils.contextservice.c) eVar2.get();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.mxn.feature.dineout.viewModels.genericsection.a aVar5 = (in.swiggy.android.mxn.feature.dineout.viewModels.genericsection.a) obj;
                aVar5.f58649d = (dagger.b) eVar4.get();
                aVar5.f58650e = (in.swiggy.android.listingkit.interfaces.k) eVar.get();
                break;
            case 20:
                w wVar = (w) obj;
                wVar.C = (d0) eVar4.get();
                wVar.D = (io.reactivex.processors.b) eVar3.get();
                wVar.E = (in.swiggy.android.apputils.interfaces.c) eVar2.get();
                wVar.F = (com.google.android.exoplayer2.r) eVar.get();
                break;
            case 21:
                in.swiggy.android.mxn.instamart.grid.viewModel.marker.d dVar3 = (in.swiggy.android.mxn.instamart.grid.viewModel.marker.d) obj;
                dVar3.p = (in.swiggy.android.commonsui.utils.dls.j) eVar4.get();
                dVar3.q = (in.swiggy.android.commonsui.utils.dls.i) eVar3.get();
                dVar3.r = (in.swiggy.android.mvvm.services.k) eVar2.get();
                dVar3.s = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                break;
            case 22:
                in.swiggy.android.mxn.instamart.pathways.g gVar = (in.swiggy.android.mxn.instamart.pathways.g) obj;
                gVar.f59914g = (in.swiggy.android.mvvm.services.k) eVar4.get();
                gVar.f59915h = (in.swiggy.android.commons.utils.contextservice.c) eVar3.get();
                gVar.f59916i = (in.swiggy.android.mxn.grid.nativemxn.j) eVar2.get();
                gVar.f59917j = (in.swiggy.android.discovery.pageskeleton.datamanager.b) eVar.get();
                break;
            case 23:
                in.swiggy.android.orderdetails.controllerservices.impl.b bVar4 = (in.swiggy.android.orderdetails.controllerservices.impl.b) obj;
                bVar4.getClass();
                bVar4.f61175c = (in.swiggy.android.commoninterfaces.l) eVar3.get();
                bVar4.f61176d = (in.swiggy.android.listingkit.interfaces.k) eVar.get();
                break;
            case 24:
                in.swiggy.android.pagination.d dVar4 = (in.swiggy.android.pagination.d) obj;
                dVar4.f61609f = (in.swiggy.android.mvvm.services.k) eVar4.get();
                dVar4.f61610g = (in.swiggy.android.commons.utils.contextservice.c) eVar3.get();
                dVar4.f61611h = dagger.internal.b.a(eVar2);
                dVar4.f61612i = (IFeatureFlags) eVar.get();
                break;
            case 25:
                in.swiggy.android.reels.viewmodel.b bVar5 = (in.swiggy.android.reels.viewmodel.b) obj;
                bVar5.f59116a = dagger.internal.b.a(eVar4);
                bVar5.b = dagger.internal.b.a(eVar3);
                bVar5.u = (in.swiggy.android.repositories.interfaces.a) eVar2.get();
                bVar5.v = (in.swiggy.android.mvvm.services.k) eVar.get();
                break;
            case 26:
                in.swiggy.android.searchcommons.tabs.k kVar = (in.swiggy.android.searchcommons.tabs.k) obj;
                kVar.o = (in.swiggy.android.analytics.interfaces.a) eVar4.get();
                kVar.p = (in.swiggy.android.mvvm.services.k) eVar3.get();
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.searchresults.instamartfeedback.b bVar6 = (in.swiggy.android.searchresults.instamartfeedback.b) obj;
                bVar6.f64039g = (in.swiggy.android.commonsui.utils.dls.j) eVar4.get();
                bVar6.f64040h = dagger.internal.b.a(eVar3);
                bVar6.f64041i = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                bVar6.f64042j = (in.swiggy.android.instamart.repository.k) eVar.get();
                break;
            case 28:
                in.swiggy.android.searchresults.removefilter.a aVar6 = (in.swiggy.android.searchresults.removefilter.a) obj;
                aVar6.f64098c = (in.swiggy.android.commonsui.view.fonts.d) eVar4.get();
                aVar6.f64099d = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                aVar6.f64100e = (in.swiggy.android.mvvm.services.k) eVar2.get();
                aVar6.f64101f = (in.swiggy.android.listingkit.interfaces.k) eVar.get();
                break;
            default:
                in.swiggy.android.viewmodelfactoryutils.error.c cVar2 = (in.swiggy.android.viewmodelfactoryutils.error.c) obj;
                cVar2.f68393d = (in.swiggy.android.commons.utils.contextservice.c) eVar4.get();
                cVar2.f68394e = (in.swiggy.android.mvvm.services.k) eVar3.get();
                cVar2.f68395f = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                break;
        }
    }
}
