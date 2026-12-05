package in.swiggy.android.instamartcommons.fragments.splitPageOverlay;

import android.os.Bundle;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.discovery.usecases.h1;
import in.swiggy.android.discovery.usecases.k1;
import in.swiggy.android.discovery.usecases.q;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.instamart.models.PageContext;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.mvvm.services.k;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55098a;
    public final /* synthetic */ h b;

    public /* synthetic */ d(h hVar, int i2) {
        this.f55098a = i2;
        this.b = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        int i2 = this.f55098a;
        int i3 = 0;
        h hVar = this.b;
        switch (i2) {
            case 0:
                SplitPageOverlayBundle splitPageOverlayBundleR3 = hVar.R3();
                if (splitPageOverlayBundleR3 != null) {
                    return splitPageOverlayBundleR3.f55070g;
                }
                return null;
            case 1:
                SplitPageOverlayBundle splitPageOverlayBundleR4 = hVar.R3();
                return (splitPageOverlayBundleR4 == null || (str = splitPageOverlayBundleR4.f55072i) == null) ? "" : str;
            case 2:
                SplitPageOverlayBundle splitPageOverlayBundleR5 = hVar.R3();
                return (splitPageOverlayBundleR5 == null || (str2 = splitPageOverlayBundleR5.f55071h) == null) ? "" : str2;
            case 3:
                return new g(hVar);
            case 4:
                SplitPageOverlayBundle splitPageOverlayBundleR6 = hVar.R3();
                String str7 = (splitPageOverlayBundleR6 == null || (str3 = splitPageOverlayBundleR6.f55071h) == null) ? "" : str3;
                SplitPageOverlayBundle splitPageOverlayBundleR7 = hVar.R3();
                String str8 = splitPageOverlayBundleR7 != null ? splitPageOverlayBundleR7.f55067d : null;
                PageContext pageContext = PageContext.PAGE_CONTEXT_HALF_CARD;
                SplitPageOverlayBundle splitPageOverlayBundleR8 = hVar.R3();
                String str9 = splitPageOverlayBundleR8 != null ? splitPageOverlayBundleR8.f55066c : null;
                String strF = hVar.W3().f(StoreType.PRIMARY);
                String strF2 = hVar.W3().f(StoreType.SECONDARY);
                String strC = hVar.W3().c();
                SplitPageOverlayBundle splitPageOverlayBundleR9 = hVar.R3();
                return new in.swiggy.android.instamart.models.b(str7, str8, pageContext, str9, strF, strF2, strC, splitPageOverlayBundleR9 != null ? splitPageOverlayBundleR9.b : null);
            case 5:
                SplitPageOverlayBundle splitPageOverlayBundleR10 = hVar.R3();
                if (splitPageOverlayBundleR10 == null || (str4 = splitPageOverlayBundleR10.f55071h) == null) {
                    str4 = "store-menu-items-instamart-hc";
                }
                in.swiggy.android.viewmodelfactoryutils.error.j jVar = new in.swiggy.android.viewmodelfactoryutils.error.j(in.swiggy.android.commonsui.ui.h.connection_error, "", null, new d(hVar, 8), new e(i3, hVar, str4));
                dagger.b bVar = hVar.F;
                if (bVar != null) {
                    bVar.injectMembers(jVar);
                    return jVar;
                }
                Intrinsics.l("instamartErrorVmFactoryMembersInjector");
                throw null;
            case 6:
                dagger.a aVar = hVar.C;
                if (aVar != null) {
                    return ((h1) aVar.get()).a();
                }
                Intrinsics.l("instamartWrapperUseCase");
                throw null;
            case 7:
                return (ArrayList) hVar.p.getF87262a();
            case 8:
                ObservableBoolean observableBoolean = hVar.T;
                if (!observableBoolean.b) {
                    observableBoolean.f(true);
                }
                ObservableBoolean observableBoolean2 = hVar.S;
                if (observableBoolean2.b) {
                    observableBoolean2.f(false);
                }
                hVar.c4(ApiSource.Others);
                return Unit.f87273a;
            case 9:
                dagger.a aVar2 = hVar.B;
                if (aVar2 != null) {
                    return Float.valueOf(((k) aVar2.get()).n(in.swiggy.android.commonsui.ui.g.dimen_24dp));
                }
                Intrinsics.l("resourcesService");
                throw null;
            case 10:
                return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(hVar.f55107h).f69592a);
            case 11:
                return ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) hVar.f55104e.get())).f85010f.getValue()).f84864a;
            case 12:
                Bundle bundle = new Bundle();
                bundle.putString("layout_type", LayoutType.INSTAMART.getValue());
                bundle.putString("tags", "split_page");
                bundle.putString("screen_type", DiscoveryType.COLLECTION.getValue());
                q qVar = new q(bundle, false);
                ObservableArrayList observableArrayList = new ObservableArrayList();
                SplitPageOverlayBundle splitPageOverlayBundleR11 = hVar.R3();
                String str10 = (splitPageOverlayBundleR11 == null || (str5 = splitPageOverlayBundleR11.f55071h) == null) ? "" : str5;
                String strJ = qVar.j();
                dagger.a aVar3 = hVar.B;
                if (aVar3 == null) {
                    Intrinsics.l("resourcesService");
                    throw null;
                }
                Object obj = aVar3.get();
                obj.getClass();
                k kVar = (k) obj;
                in.swiggy.android.commons.utils.contextservice.c cVar = hVar.f55103d;
                in.swiggy.android.dosplitbill.presentation.ui.c cVar2 = new in.swiggy.android.dosplitbill.presentation.ui.c(14);
                in.swiggy.android.instamart_base.product.a aVar4 = new in.swiggy.android.instamart_base.product.a(27);
                f fVar = new f(hVar, i3);
                in.swiggy.android.analytics.interfaces.a aVar5 = hVar.E;
                if (aVar5 == null) {
                    Intrinsics.l("mSwiggyEventHandler");
                    throw null;
                }
                in.swiggy.android.repositories.listing.d dVar = hVar.x;
                if (dVar != null) {
                    return new k1(observableArrayList, str10, strJ, kVar, cVar, cVar2, null, aVar4, fVar, aVar5, dVar, qVar, null, null, null, null, hVar.f55106g, hVar.f55107h, ThemeType.DEFAULT);
                }
                Intrinsics.l("sortFilterContext");
                throw null;
            case 13:
                return Boolean.valueOf(Intrinsics.e(hVar.V3(), "view_similar_item_half_card"));
            case 14:
                j jVar2 = new j((String) hVar.u.getF87262a(), (String) hVar.q.getF87262a(), (ArrayList) hVar.p.getF87262a(), hVar.X3());
                dagger.b bVar2 = hVar.J;
                if (bVar2 == null) {
                    Intrinsics.l("viewSimilarListingVmMembersInjector");
                    throw null;
                }
                bVar2.injectMembers(jVar2);
                k1 k1VarU3 = hVar.U3();
                k1VarU3.getClass();
                ObservableArrayList observableArrayList2 = jVar2.f55123m;
                observableArrayList2.getClass();
                k1VarU3.u = observableArrayList2;
                k1 k1VarU4 = hVar.U3();
                k1VarU4.getClass();
                ObservableInt observableInt = jVar2.n;
                observableInt.getClass();
                k1VarU4.v = observableInt;
                k1 k1VarU5 = hVar.U3();
                k1VarU5.getClass();
                ObservableInt observableInt2 = jVar2.o;
                observableInt2.getClass();
                k1VarU5.w = observableInt2;
                return jVar2;
            case 15:
                SplitPageOverlayBundle splitPageOverlayBundleR12 = hVar.R3();
                if (splitPageOverlayBundleR12 != null) {
                    return splitPageOverlayBundleR12.f55069f;
                }
                return null;
            case 16:
                SplitPageOverlayBundle splitPageOverlayBundleR13 = hVar.R3();
                return (splitPageOverlayBundleR13 == null || (str6 = splitPageOverlayBundleR13.f55068e) == null) ? "" : str6;
            default:
                SplitPageOverlayBundle splitPageOverlayBundleR14 = hVar.R3();
                if (splitPageOverlayBundleR14 != null) {
                    return splitPageOverlayBundleR14.f55065a;
                }
                return null;
        }
    }
}
