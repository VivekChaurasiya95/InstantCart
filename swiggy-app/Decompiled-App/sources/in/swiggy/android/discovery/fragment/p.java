package in.swiggy.android.discovery.fragment;

import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.google.common.collect.ImmutableSet;
import in.swiggy.android.commonapp.databinding.s1;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.discovery.usecases.h1;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class p implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41928a;
    public final /* synthetic */ BaseFragment b;

    public /* synthetic */ p(BaseFragment baseFragment, int i2) {
        this.f41928a = i2;
        this.b = baseFragment;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [in.swiggy.android.discovery.fragment.r] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        h1 h1Var;
        in.swiggy.android.overlays.trackCrouton.e eVarD;
        String string;
        Object next;
        BottomBarInfo bottomBarInfo;
        String title;
        in.swiggy.android.deeplink.interfaces.b bVar;
        String link;
        int i2 = this.f41928a;
        boolean z = false;
        BaseFragment baseFragment = this.b;
        switch (i2) {
            case 0:
                int i3 = DiscoveryWrapperFragment.g2;
                dagger.a aVar = ((in.swiggy.android.discovery.pageviewmodels.m) ((DiscoveryWrapperFragment) baseFragment).u1()).f42256f;
                if (aVar != null && (h1Var = (h1) aVar.get()) != null && (eVarD = h1Var.d()) != null && eVarD.g()) {
                    z = true;
                }
                return Boolean.valueOf(!z);
            case 1:
                dagger.a aVar2 = ((DiscoveryWrapperFragment) baseFragment).V1;
                if (aVar2 != null) {
                    ((in.swiggy.android.imCart.y) aVar2.get()).o(new in.swiggy.android.imCart.operations.d(false));
                    return Unit.f87273a;
                }
                Intrinsics.l("imCart");
                throw null;
            case 2:
                DiscoveryWrapperFragment discoveryWrapperFragment = (DiscoveryWrapperFragment) baseFragment;
                int i4 = DiscoveryWrapperFragment.g2;
                ConstraintLayout constraintLayout = ((s1) discoveryWrapperFragment.t1()).z;
                constraintLayout.getClass();
                LinearLayout linearLayout = ((s1) discoveryWrapperFragment.t1()).x;
                linearLayout.getClass();
                return new in.swiggy.android.discovery.dynamicbottombar.a(constraintLayout, linearLayout, ((Boolean) discoveryWrapperFragment.c1.getF87262a()).booleanValue(), new in.swiggy.android.cappingsdk.periodic.module.b(15));
            case 3:
                final DiscoveryWrapperFragment discoveryWrapperFragment2 = (DiscoveryWrapperFragment) baseFragment;
                dagger.a aVar3 = discoveryWrapperFragment2.A1;
                if (aVar3 == null) {
                    Intrinsics.l("transformer");
                    throw null;
                }
                ImmutableSet immutableSet = discoveryWrapperFragment2.C1;
                if (immutableSet == null) {
                    Intrinsics.l("mappers");
                    throw null;
                }
                dagger.a aVarD1 = discoveryWrapperFragment2.D1();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar2 = discoveryWrapperFragment2.c2;
                if (bVar2 != null) {
                    return new in.swiggy.android.feature.bottombar.l1bottombar.b(aVar3, immutableSet, aVarD1, bVar2, new dagger.a() { // from class: in.swiggy.android.discovery.fragment.r
                        @Override // dagger.a
                        public final Object get() {
                            int i5 = DiscoveryWrapperFragment.g2;
                            return discoveryWrapperFragment2.v1();
                        }
                    });
                }
                Intrinsics.l("pageSkeletonDataManager");
                throw null;
            case 4:
                DiscoveryWrapperFragment discoveryWrapperFragment3 = (DiscoveryWrapperFragment) baseFragment;
                int i5 = DiscoveryWrapperFragment.g2;
                in.swiggy.android.analytics.interfaces.a aVar4 = discoveryWrapperFragment3.p1;
                if (aVar4 == null) {
                    Intrinsics.l("mSwiggyEventHandler");
                    throw null;
                }
                String strB4 = ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment3.u1()).b4();
                in.swiggy.android.discovery.services.a aVar5 = discoveryWrapperFragment3.g1;
                if (aVar5 == null) {
                    Intrinsics.l("clickNavigatorService");
                    throw null;
                }
                in.swiggy.android.discovery.pageviewmodels.m mVar = (in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment3.u1();
                Bundle bundle = mVar.f57508a;
                String str = "";
                if (bundle == null || (string = bundle.getString("deeplink")) == null) {
                    string = "";
                }
                if (!StringsKt.T(string)) {
                    in.swiggy.android.apputils.bottombar.d dVar = mVar.f42262l;
                    if (dVar == null) {
                        Intrinsics.l("bottomBarHelper");
                        throw null;
                    }
                    Iterator it = dVar.b().iterator();
                    do {
                        if (it.hasNext()) {
                            next = it.next();
                            BottomBarInfo bottomBarInfo2 = (BottomBarInfo) next;
                            bVar = mVar.n;
                            if (bVar == null) {
                                Intrinsics.l("deeplinkPreProcessor");
                                throw null;
                            }
                            link = bottomBarInfo2.getCta().getLink();
                            if (link == null) {
                                link = "";
                            }
                        } else {
                            next = null;
                        }
                        bottomBarInfo = (BottomBarInfo) next;
                        if (bottomBarInfo != null && (title = bottomBarInfo.getTitle()) != null) {
                            str = title;
                        }
                    } while (!Intrinsics.e(((in.swiggy.android.deeplinks.a) bVar).e(link), string));
                    bottomBarInfo = (BottomBarInfo) next;
                    if (bottomBarInfo != null) {
                        str = title;
                    }
                }
                in.swiggy.android.feature.bottombar.l1bottombar.b bVar3 = (in.swiggy.android.feature.bottombar.l1bottombar.b) discoveryWrapperFragment3.U1.getF87262a();
                in.swiggy.android.discovery.services.y yVarH1 = discoveryWrapperFragment3.H1();
                in.swiggy.android.deeplink.interfaces.b bVar4 = discoveryWrapperFragment3.x1;
                if (bVar4 == null) {
                    Intrinsics.l("deeplinkPreProcessor");
                    throw null;
                }
                boolean zG4 = ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment3.u1()).g4();
                dagger.a aVar6 = discoveryWrapperFragment3.X1;
                if (aVar6 == null) {
                    Intrinsics.l("resourcesService");
                    throw null;
                }
                dagger.a aVar7 = discoveryWrapperFragment3.Y1;
                if (aVar7 == null) {
                    Intrinsics.l("bottomBarImageUtils");
                    throw null;
                }
                BusinessLine businessLineV3 = ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment3.u1()).V3();
                dagger.a aVarD2 = discoveryWrapperFragment3.D1();
                d0 viewModelScope = ViewModelKt.getViewModelScope(discoveryWrapperFragment3.u1());
                dagger.a aVar8 = discoveryWrapperFragment3.Z1;
                if (aVar8 == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                Object obj = aVar8.get();
                obj.getClass();
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) obj;
                ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment3.u1()).e4();
                AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) discoveryWrapperFragment3.v1()).a();
                in.swiggy.android.apputils.d0 d0Var = discoveryWrapperFragment3.p0;
                if (d0Var != null) {
                    return new in.swiggy.android.feature.bottombar.l1bottombar.e(aVar4, strB4, yVarH1, aVar5, str, bVar3, bVar4, zG4, aVar6, aVar7, aVarD2, cVar, viewModelScope, businessLineV3, appTypeA, d0Var);
                }
                Intrinsics.l("themeManager");
                throw null;
            default:
                int i6 = DiscoveryFragment.v2;
                return new in.swiggy.android.commonsui.lifecycle.a((DiscoveryFragment) baseFragment);
        }
    }
}
