package in.swiggy.android.mvvm.home.viewmodel;

import android.app.Application;
import android.os.Build;
import androidx.lifecycle.ViewModelKt;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.discovery.utils.cache.DineoutDiscoveryCacheManager$earlyFetchHomeResponse$$inlined$ioScope$1;
import in.swiggy.android.discovery.utils.cache.FoodDiscoveryCacheManager$cacheFoodResponse$$inlined$ioScope$1;
import in.swiggy.android.discovery.utils.cache.GiftingDiscoveryCacheManager$earlyFetchHomeResponse$$inlined$ioScope$1;
import in.swiggy.android.discovery.utils.cache.HomeDiscoveryCacheManager$cacheHomeV2Response$$inlined$ioScope$1;
import in.swiggy.android.discovery.utils.cache.InstamartDiscoveryCacheManager$cacheInstamartResponse$$inlined$ioScope$1;
import in.swiggy.android.instamart.utils.InstamartPrecacheTriggerStatus;
import in.swiggy.android.mvvm.home.g1;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModelHelperKt$callSkeleton$3", f = "HomeActivityViewModelHelper.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/discovery/pageskeleton/request/i;", APIConstants.PAYMENT_API_RESULT, "", "<anonymous>", "(Lin/swiggy/android/discovery/pageskeleton/request/i;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityViewModelHelperKt$callSkeleton$3 extends SuspendLambda implements Function2<in.swiggy.android.discovery.pageskeleton.request.i, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f57804a;
    public final /* synthetic */ w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f57805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f57806d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModelHelperKt$callSkeleton$3(w wVar, in.swiggy.koordinates.core.e eVar, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = wVar;
        this.f57805c = eVar;
        this.f57806d = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        HomeActivityViewModelHelperKt$callSkeleton$3 homeActivityViewModelHelperKt$callSkeleton$3 = new HomeActivityViewModelHelperKt$callSkeleton$3(this.b, this.f57805c, this.f57806d, dVar);
        homeActivityViewModelHelperKt$callSkeleton$3.f57804a = obj;
        return homeActivityViewModelHelperKt$callSkeleton$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModelHelperKt$callSkeleton$3) create((in.swiggy.android.discovery.pageskeleton.request.i) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    /* JADX WARN: Code duplicated, block: B:29:0x0085  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean imShell;
        int i2;
        BottomBarInfo bottomBarInfoA;
        CTA cta;
        String link;
        ArrayList arrayListH;
        BottomBarInfo data;
        BottomBarEntity bottomBarEntity;
        Object next;
        in.swiggy.android.discovery.pageskeleton.request.i iVar = (in.swiggy.android.discovery.pageskeleton.request.i) this.f57804a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        w wVar = this.b;
        in.swiggy.koordinates.core.e eVar = this.f57805c;
        boolean z = this.f57806d;
        if (iVar instanceof in.swiggy.android.discovery.pageskeleton.request.h) {
            in.swiggy.android.discovery.pageskeleton.request.h hVar = (in.swiggy.android.discovery.pageskeleton.request.h) iVar;
            String str = hVar.f42071d;
            if (str != null) {
                wVar.N4().f43142e = str;
            }
            in.swiggy.android.tejas.feature.discovery.pageskeleton.model.j jVar = hVar.b;
            if (jVar != null) {
                String str2 = hVar.f42070c;
                ArrayList arrayListH2 = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) wVar.h5().get())).h();
                if (arrayListH2 != null) {
                    Iterator it = arrayListH2.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!((BottomBarEntity) next).getData().getPreSelectedTab());
                    BottomBarEntity bottomBarEntity2 = (BottomBarEntity) next;
                    if (bottomBarEntity2 == null || (data = bottomBarEntity2.getData()) == null) {
                        arrayListH = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) wVar.h5().get())).h();
                        if (arrayListH != null || (bottomBarEntity = (BottomBarEntity) CollectionsKt.firstOrNull(arrayListH)) == null) {
                            data = null;
                        } else {
                            data = bottomBarEntity.getData();
                        }
                    }
                } else {
                    arrayListH = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) wVar.h5().get())).h();
                    if (arrayListH != null) {
                        data = null;
                    } else {
                        data = null;
                    }
                }
                if (Intrinsics.e(str2, data != null ? data.getBlIdentifier() : null)) {
                    kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(wVar);
                    kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                    kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new HomeActivityViewModelHelperKt$seedPreferredBl$1(wVar, jVar, str2, eVar, null), 2);
                    in.swiggy.android.tejas.f data2 = jVar.getData();
                    if (data2 instanceof in.swiggy.android.tejas.g) {
                        in.swiggy.android.analytics.newrelic.b bVarE5 = wVar.e5();
                        String blIdentifier = data != null ? data.getBlIdentifier() : null;
                        if (blIdentifier == null) {
                            blIdentifier = "";
                        }
                        bVarE5.h("AGGREGATED_API_L0_FAILURE", p0.g(new Pair("selected_tab", blIdentifier), new Pair("message", String.valueOf(((in.swiggy.android.tejas.g) data2).b()))));
                    }
                } else {
                    in.swiggy.android.apputils.discovery.a.f30318a = false;
                }
            }
        }
        wVar.Q4().a();
        wVar.s4.setValue(new in.swiggy.android.commons.utils.l(new g1(z)));
        if (com.facebook.appevents.j.O(wVar.L4().getValue("android_feature_flag_segmented_asset_aggregator_instamart"), true)) {
            if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) wVar.m4().get())).a())) {
                com.facebook.appevents.internal.e.P(wVar.Z4(), "instamart_available", "true");
            }
            if (Intrinsics.e(wVar.Z4().getString("instamart_available", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "true")) {
                wVar.R4().a(new in.swiggy.android.mvvm.home.c0(((in.swiggy.android.commons.utils.contextservice.b) wVar.D4()).D(), true));
            }
        }
        if (!wVar.z2) {
            in.swiggy.android.commons.utils.w.e("DISCOVERY_CACHING", "caching started: " + System.currentTimeMillis());
            in.swiggy.android.apputils.bottombar.d dVarW4 = wVar.w4();
            Application application = wVar.f57862h;
            if (dVarW4.e() && !wVar.S4().f57126e) {
                wVar.S4().f57126e = true;
                dagger.a aVar = wVar.T4;
                if (aVar == null) {
                    Intrinsics.l("homeDiscoveryCacheManager");
                    throw null;
                }
                in.swiggy.android.discovery.utils.cache.i iVar2 = (in.swiggy.android.discovery.utils.cache.i) aVar.get();
                iVar2.getClass();
                application.getClass();
                in.swiggy.koordinates.core.e eVar3 = iVar2.f43154d.b;
                if (eVar3 != null) {
                    in.swiggy.android.mndutils.locationintelligence.a aVar2 = iVar2.f43159i;
                    if (aVar2 == null) {
                        Intrinsics.l("locationIntelligenceUseCase");
                        throw null;
                    }
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(iVar2), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new HomeDiscoveryCacheManager$cacheHomeV2Response$$inlined$ioScope$1(null, iVar2, eVar3, aVar2.a(), Build.VERSION.SDK_INT < 33 || androidx.compose.ui.graphics.b.a(application, "android.permission.POST_NOTIFICATIONS") == 0), 2);
                }
            }
            dagger.a aVar3 = wVar.Y;
            if (aVar3 == null) {
                Intrinsics.l("prefetchUtils");
                throw null;
            }
            in.swiggy.android.discovery.utils.i iVarA = ((in.swiggy.android.discovery.utils.cache.n) aVar3.get()).a();
            boolean z2 = wVar.e4;
            boolean zB = iVarA.b();
            if (!com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) iVarA.f43191d.get())).a()) ? !(!iVarA.a() ? ((Boolean) iVarA.f43195h.getF87262a()).booleanValue() && !iVarA.f43193f && zB : !((!z2 && com.facebook.appevents.cloudbridge.c.C(((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) iVarA.f43190c.get())).b)) || !zB)) : !(iVarA.f43193f || !((in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) iVarA.f43196i.getF87262a()).getToingEarlyFetchEnable())) {
                dagger.a aVar4 = wVar.X;
                if (aVar4 == null) {
                    Intrinsics.l("foodDiscoveryCacheManager");
                    throw null;
                }
                ((in.swiggy.android.discovery.utils.cache.d) aVar4.get()).getClass();
                in.swiggy.android.discovery.utils.cache.d.R3();
            } else {
                wVar.N4().f43143f = false;
                dagger.a aVar5 = wVar.Y;
                if (aVar5 == null) {
                    Intrinsics.l("prefetchUtils");
                    throw null;
                }
                ((in.swiggy.android.discovery.utils.cache.n) aVar5.get()).a().f43193f = true;
                wVar.e4 = false;
                dagger.a aVar6 = wVar.X;
                if (aVar6 == null) {
                    Intrinsics.l("foodDiscoveryCacheManager");
                    throw null;
                }
                in.swiggy.android.discovery.utils.cache.d dVar = (in.swiggy.android.discovery.utils.cache.d) aVar6.get();
                dVar.getClass();
                application.getClass();
                in.swiggy.koordinates.core.e eVar4 = dVar.f43129d.b;
                if (eVar4 != null) {
                    in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.INSTANCE.getClass();
                    in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.a();
                    if (dVar.f43133h.a().b()) {
                        if (in.swiggy.android.widget.list.label.di.a.f74606a) {
                            in.swiggy.android.commons.utils.w.e("DISCOVERY_CACHING", "external deeplink flow");
                        } else if (((in.swiggy.android.apputils.c0) dVar.f43135j.get()).h()) {
                            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.p("aggregated");
                        } else {
                            Boolean boolA = dVar.f43132g.a();
                            boolean z3 = Build.VERSION.SDK_INT < 33 || androidx.compose.ui.graphics.b.a(application, "android.permission.POST_NOTIFICATIONS") == 0;
                            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.j(eVar4);
                            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(dVar), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new FoodDiscoveryCacheManager$cacheFoodResponse$$inlined$ioScope$1(null, dVar, eVar4, z3, boolA), 2);
                        }
                    }
                }
            }
            dagger.a aVar7 = wVar.Y;
            if (aVar7 == null) {
                Intrinsics.l("prefetchUtils");
                throw null;
            }
            in.swiggy.android.discovery.utils.cache.n nVar = (in.swiggy.android.discovery.utils.cache.n) aVar7.get();
            nVar.getClass();
            if (in.swiggy.android.widget.list.label.di.a.f74606a) {
                in.swiggy.android.commons.utils.w.e("DISCOVERY_CACHING", "external deeplink flow");
            } else if (com.bumptech.glide.e.A((String) nVar.f43181f.getF87262a())) {
                in.swiggy.android.commons.utils.w.e("DISCOVERY_CACHING", "dineout early fetch initiated: " + System.currentTimeMillis());
                dagger.a aVar8 = wVar.p0;
                if (aVar8 == null) {
                    Intrinsics.l("dineoutDiscoveryCacheManager");
                    throw null;
                }
                in.swiggy.android.discovery.utils.cache.b bVar = (in.swiggy.android.discovery.utils.cache.b) aVar8.get();
                if (((in.swiggy.android.apputils.c0) bVar.f43124j.get()).h()) {
                    in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                    in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.n("aggregated");
                } else {
                    in.swiggy.koordinates.core.e eVar5 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) bVar.f43121g.get())).f85010f.getValue()).f84864a;
                    if (((Boolean) bVar.n.getF87262a()).booleanValue() && !bVar.f43125k) {
                        bVar.f43125k = true;
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(bVar), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new DineoutDiscoveryCacheManager$earlyFetchHomeResponse$$inlined$ioScope$1(null, bVar, eVar5), 2);
                    }
                }
            } else if (com.bumptech.glide.e.E((String) nVar.f43181f.getF87262a())) {
                in.swiggy.android.commons.utils.w.e("DISCOVERY_CACHING", "gifting early fetch initiated: " + System.currentTimeMillis());
                dagger.a aVar9 = wVar.A0;
                if (aVar9 == null) {
                    Intrinsics.l("giftingDiscoveryCacheManager");
                    throw null;
                }
                in.swiggy.android.discovery.utils.cache.h hVar2 = (in.swiggy.android.discovery.utils.cache.h) aVar9.get();
                if (((in.swiggy.android.apputils.c0) hVar2.f43150h.get()).h()) {
                    in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                    in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.s("aggregated");
                } else {
                    in.swiggy.koordinates.core.e eVar6 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) hVar2.f43148f.get())).f85010f.getValue()).f84864a;
                    if (((in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) hVar2.f43153k.getF87262a()).getGiftingEarlyFetchEnable() && !hVar2.f43152j) {
                        hVar2.f43152j = true;
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(hVar2), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new GiftingDiscoveryCacheManager$earlyFetchHomeResponse$$inlined$ioScope$1(null, hVar2, eVar6), 2);
                    }
                }
            }
            AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) wVar.m4().get())).a();
            dagger.a aVar10 = wVar.h5;
            if (aVar10 == null) {
                Intrinsics.l("instamartPrefetchUtils");
                throw null;
            }
            in.swiggy.android.instamart.store.f fVar = (in.swiggy.android.instamart.store.f) aVar10.get();
            in.swiggy.android.apputils.bottombar.d dVar2 = fVar.b;
            appTypeA.getClass();
            in.swiggy.android.instamart.store.c enabled = ((in.swiggy.android.instamart.store.i) fVar.f54137c.getF87262a()).getEnabled();
            int[] iArr = in.swiggy.android.instamart.store.e.f54135a;
            int i3 = iArr[appTypeA.ordinal()];
            if (i3 != 1) {
                imShell = i3 != 2 ? false : enabled.getSwiggy();
            } else {
                imShell = enabled.getImShell();
            }
            boolean z4 = imShell && ((i2 = iArr[appTypeA.ordinal()]) == 1 || (i2 == 2 && (bottomBarInfoA = dVar2.a()) != null && (cta = bottomBarInfoA.getCta()) != null && (link = cta.getLink()) != null && dVar2.g() && kotlin.text.x.x(link, "swiggy://stores/instamart", false)));
            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c cVar = in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE;
            cVar.getClass();
            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.t(z4);
            if (z4) {
                in.swiggy.android.feature.egregiouscart.d.f48648a = false;
                dagger.a aVar11 = wVar.c0;
                if (aVar11 == null) {
                    Intrinsics.l("instamartDiscoveryCacheManager");
                    throw null;
                }
                in.swiggy.android.discovery.utils.cache.j jVar2 = (in.swiggy.android.discovery.utils.cache.j) aVar11.get();
                in.swiggy.koordinates.core.e eVar7 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) wVar.X4().get())).f85010f.getValue()).f84864a;
                jVar2.getClass();
                eVar7.getClass();
                if (((in.swiggy.android.apputils.c0) jVar2.f43165h.get()).h()) {
                    cVar.getClass();
                    in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.u("aggregated");
                    in.swiggy.android.discovery.utils.cache.j.f43160j = InstamartPrecacheTriggerStatus.SKIPPED_AGGREGATED_SKELETON;
                } else {
                    in.swiggy.android.instamart.utils.f fVar2 = (in.swiggy.android.instamart.utils.f) jVar2.f43162e.get();
                    fVar2.b = null;
                    fVar2.f54192c = null;
                    j0 j0Var = fVar2.f54191a;
                    if (j0Var != null) {
                        in.swiggy.android.commons.utils.p.c(j0Var);
                    }
                    fVar2.f54191a = null;
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(jVar2), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new InstamartDiscoveryCacheManager$cacheInstamartResponse$$inlined$ioScope$1(null, eVar7, jVar2), 2);
                }
                wVar.e4 = false;
            } else {
                dagger.a aVar12 = wVar.c0;
                if (aVar12 == null) {
                    Intrinsics.l("instamartDiscoveryCacheManager");
                    throw null;
                }
                in.swiggy.android.discovery.utils.cache.j jVar3 = (in.swiggy.android.discovery.utils.cache.j) aVar12.get();
                jVar3.getClass();
                in.swiggy.android.discovery.utils.cache.j.f43160j = InstamartPrecacheTriggerStatus.NOT_ATTEMPTED_PREFETCH_DISABLED;
                in.swiggy.android.instamart.utils.f fVar3 = (in.swiggy.android.instamart.utils.f) jVar3.f43162e.get();
                fVar3.b = null;
                fVar3.f54192c = null;
                j0 j0Var2 = fVar3.f54191a;
                if (j0Var2 != null) {
                    in.swiggy.android.commons.utils.p.c(j0Var2);
                }
                fVar3.f54191a = null;
            }
        }
        dagger.a aVar13 = wVar.a5;
        if (aVar13 == null) {
            Intrinsics.l("eventPauseResumeUseCase");
            throw null;
        }
        ((in.swiggy.android.eventMigration.b) aVar13.get()).a(true);
        dagger.a aVar14 = wVar.F2;
        if (aVar14 == null) {
            Intrinsics.l("aggregatedLaunchLogger");
            throw null;
        }
        in.swiggy.android.feature.launch.a aVar15 = (in.swiggy.android.feature.launch.a) aVar14.get();
        if (!aVar15.f49477d) {
            aVar15.a("skeleton_api_completion");
            aVar15.f49477d = true;
        }
        dagger.a aVar16 = wVar.Q;
        if (aVar16 != null) {
            ((in.swiggy.android.feature.home.helpers.c) aVar16.get()).a();
            return Unit.f87273a;
        }
        Intrinsics.l("locationBasedFeaturesHandler");
        throw null;
    }
}
