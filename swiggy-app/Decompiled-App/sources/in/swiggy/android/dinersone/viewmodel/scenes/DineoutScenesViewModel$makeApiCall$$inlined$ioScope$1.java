package in.swiggy.android.dinersone.viewmodel.scenes;

import android.net.Uri;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.discovery.usecases.q;
import in.swiggy.android.discovery.viewmodels.r;
import in.swiggy.android.discovery.viewmodels.y;
import in.swiggy.android.discovery_kit.CollectionType;
import in.swiggy.android.doutils.DineoutMnDPage;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dinersone.viewmodel.scenes.DineoutScenesViewModel$makeApiCall$$inlined$ioScope$1", f = "DineoutScenesViewModel.kt", l = {163, 166}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DineoutScenesViewModel$makeApiCall$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41591a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f41592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ApiSource f41593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Ref$BooleanRef f41594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.tejas.f f41595f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f41596g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutScenesViewModel$makeApiCall$$inlined$ioScope$1(kotlin.coroutines.d dVar, i iVar, ApiSource apiSource) {
        super(2, dVar);
        this.f41592c = iVar;
        this.f41593d = apiSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DineoutScenesViewModel$makeApiCall$$inlined$ioScope$1 dineoutScenesViewModel$makeApiCall$$inlined$ioScope$1 = new DineoutScenesViewModel$makeApiCall$$inlined$ioScope$1(dVar, this.f41592c, this.f41593d);
        dineoutScenesViewModel$makeApiCall$$inlined$ioScope$1.b = obj;
        return dineoutScenesViewModel$makeApiCall$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutScenesViewModel$makeApiCall$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:96:0x0224  */
    /* JADX WARN: Code duplicated, block: B:99:0x023e  */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0217, code lost:
    
        if (r1 == r3) goto L98;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Ref$BooleanRef ref$BooleanRef;
        int i2;
        Object objK;
        HashMap map;
        HashMap map2;
        String strI;
        String host;
        Object next;
        in.swiggy.android.tejas.f fVar;
        String lowerCase;
        Object objW;
        Ref$BooleanRef ref$BooleanRef2;
        i iVar = this.f41592c;
        q qVar = iVar.f41621f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f41591a;
        if (i3 != 0) {
            if (i3 == 1) {
                int i4 = this.f41596g;
                ref$BooleanRef = this.f41594e;
                l.b(obj);
                i2 = i4;
                objK = obj;
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fVar = this.f41595f;
                ref$BooleanRef2 = this.f41594e;
                l.b(obj);
            }
            ref$BooleanRef = ref$BooleanRef2;
            n.w(ViewModelKt.getViewModelScope(iVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DineoutScenesViewModel$makeApiCall$lambda$0$$inlined$uiScope$1(null, iVar, fVar, ref$BooleanRef, this.f41593d), 2);
            return Unit.f87273a;
        }
        l.b(obj);
        ref$BooleanRef = new Ref$BooleanRef();
        i2 = 0;
        if (iVar.r2 && (strI = qVar.i()) != null && (host = Uri.parse(strI).getHost()) != null) {
            String lowerCase2 = host.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            dagger.a aVar = iVar.Z1;
            if (aVar == null) {
                Intrinsics.l("dynamicBottomBarHelper");
                throw null;
            }
            Iterator it = ((in.swiggy.android.apputils.bottombar.d) aVar.get()).b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                BottomBarInfo bottomBarInfo = (BottomBarInfo) next;
                in.swiggy.android.deeplink.interfaces.b bVar = iVar.Y1;
                if (bVar == null) {
                    Intrinsics.l("deeplinkPreProcessor");
                    throw null;
                }
                String link = bottomBarInfo.getCta().getLink();
                if (link == null) {
                    link = "";
                }
                String strE = ((in.swiggy.android.deeplinks.a) bVar).e(link);
                String host2 = Uri.parse(strE).getHost();
                if (host2 != null) {
                    lowerCase = host2.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                } else {
                    lowerCase = null;
                }
                if (Intrinsics.e(lowerCase, lowerCase2)) {
                    IFeatureFlags iFeatureFlags = iVar.f41626k;
                    in.swiggy.android.discovery.pageskeleton.datamanager.b bVarK4 = iVar.k4();
                    dagger.a aVar2 = iVar.a2;
                    if (aVar2 == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    if (in.swiggy.android.widget.grid.meals.view.di.a.r(strE, strI, iFeatureFlags, bVarK4, aVar2)) {
                        break;
                    }
                }
            }
            BottomBarInfo bottomBarInfo2 = (BottomBarInfo) next;
            if (Intrinsics.e(bottomBarInfo2 != null ? bottomBarInfo2.getBlIdentifier() : null, in.swiggy.android.apputils.discovery.a.f30319c) && in.swiggy.android.apputils.discovery.a.f30318a && in.swiggy.android.apputils.discovery.a.b != null && in.swiggy.android.apputils.discovery.a.f30320d != null) {
                ref$BooleanRef.f87424a = true;
                in.swiggy.android.tejas.f fVarA = in.swiggy.android.apputils.discovery.a.b;
                in.swiggy.android.apputils.discovery.a.b = null;
                in.swiggy.android.apputils.discovery.a.f30318a = false;
                if (fVarA == null) {
                    fVarA = in.swiggy.android.tejas.f.a.a(in.swiggy.android.tejas.f.Companion, new in.swiggy.android.tejas.commons.error.g(3, 500, null, null), null, 500, 22);
                }
                fVar = fVarA;
                if (iVar.p4().f64514f) {
                    t tVar = iVar.p4().f64511c;
                    this.b = null;
                    this.f41594e = ref$BooleanRef;
                    this.f41595f = fVar;
                    this.f41596g = i2;
                    this.f41591a = 2;
                    objW = tVar.w(this);
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (objW != coroutineSingletons) {
                        ref$BooleanRef2 = ref$BooleanRef;
                        ref$BooleanRef = ref$BooleanRef2;
                    }
                }
                n.w(ViewModelKt.getViewModelScope(iVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DineoutScenesViewModel$makeApiCall$lambda$0$$inlined$uiScope$1(null, iVar, fVar, ref$BooleanRef, this.f41593d), 2);
                return Unit.f87273a;
            }
            return coroutineSingletons;
        }
        a aVar3 = iVar.f41620e;
        DiscoveryType discoveryTypeK = qVar.k();
        qVar.e();
        in.swiggy.android.pagination.d dVar = iVar.z2;
        ApiSource apiSource = ApiSource.PullToRefresh;
        ApiSource apiSource2 = this.f41593d;
        String str = (apiSource2 == apiSource || apiSource2 == ApiSource.Filters) ? null : dVar.f61615l;
        Map map3 = (iVar.r2 || apiSource2 == apiSource || apiSource2 == ApiSource.Filters) ? null : dVar.n;
        HashMap map4 = new HashMap();
        r rVar = (r) iVar.t.b;
        if (rVar != null && (map2 = rVar.h3) != null) {
            map4.putAll(map2);
        }
        y yVar = (y) iVar.J.b;
        if (yVar != null && (map = yVar.d3) != null) {
            map4.putAll(map);
        }
        in.swiggy.android.tejas.feature.restaurant.model.d dVar2 = new in.swiggy.android.tejas.feature.restaurant.model.d(str, null, map3, null, null, map4, null, apiSource2 == ApiSource.Filters, iVar.v, "", null, null, null, null, null, null, null, null, iVar.p2, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, -263078, 15);
        CollectionType collectionTypeG = qVar.g();
        LayoutType layoutTypeO = qVar.o();
        qVar.m();
        String strT = qVar.t();
        discoveryTypeK.getClass();
        collectionTypeG.getClass();
        layoutTypeO.getClass();
        strT.getClass();
        aVar3.getClass();
        in.swiggy.android.dosceneshome.repository.a aVar4 = aVar3.f41609d;
        String pageName = DineoutMnDPage.DINEOUT_MND_EVENTS_HOME.getPageName();
        in.swiggy.koordinates.compass.impl.c cVar = (in.swiggy.koordinates.compass.impl.c) aVar3.f41610e;
        kotlinx.coroutines.flow.n nVarA = aVar4.a(pageName, null, ((j) cVar.f85010f.getValue()).f84864a.f85061a, ((j) cVar.f85010f.getValue()).f84864a.b, dVar2, true, null);
        this.b = null;
        this.f41594e = ref$BooleanRef;
        this.f41596g = 0;
        this.f41591a = 1;
        objK = kotlinx.coroutines.flow.i.k(nVarA, this);
        fVar = (in.swiggy.android.tejas.f) objK;
        if (iVar.p4().f64514f) {
            t tVar2 = iVar.p4().f64511c;
            this.b = null;
            this.f41594e = ref$BooleanRef;
            this.f41595f = fVar;
            this.f41596g = i2;
            this.f41591a = 2;
            objW = tVar2.w(this);
            CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objW != coroutineSingletons) {
                ref$BooleanRef2 = ref$BooleanRef;
                ref$BooleanRef = ref$BooleanRef2;
            }
            return coroutineSingletons;
        }
        n.w(ViewModelKt.getViewModelScope(iVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DineoutScenesViewModel$makeApiCall$lambda$0$$inlined$uiScope$1(null, iVar, fVar, ref$BooleanRef, this.f41593d), 2);
        return Unit.f87273a;
    }
}
