package in.swiggy.android.imPdp.viewmodels;

import android.os.Bundle;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threedsui.constants.UIConstant;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.usecases.h1;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.handlers.c, in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a {
    public dagger.a A;
    public final Lazy A0;
    public final Lazy A1;
    public dagger.a B;
    public dagger.a C;
    public final Lazy C0;
    public final ObservableBoolean C1;
    public dagger.a D;
    public in.swiggy.android.analytics.interfaces.a E;
    public in.swiggy.android.instamart.repository.k F;
    public in.swiggy.android.imCart.y G;
    public dagger.a H;
    public in.swiggy.android.mxn.grid.nativemxn.j I;
    public dagger.a J;
    public dagger.a K;
    public dagger.a L;
    public IFeatureFlags M;
    public dagger.a N;
    public dagger.a O;
    public final ObservableBoolean P;
    public final ObservableField Q;
    public final com.google.android.gms.dynamic.d R;
    public final ObservableBoolean S;
    public boolean T;
    public boolean T1;
    public final ObservableBoolean U;
    public final Lazy U1;
    public final ObservableArrayList V;
    public final Lazy V1;
    public final ObservableBoolean W;
    public final Lazy W1;
    public u1 X;
    public final ObservableField X1;
    public u1 Y;
    public final g Y1;
    public in.swiggy.android.widget.instamart.item.kit.pdp.b Z;
    public final ObservableBoolean c0;
    public final Lazy c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.lifecycle.a f52866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableArrayList f52867e;
    public final Lazy e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f52868f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableArrayList f52869g;
    public final Lazy g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableArrayList f52870h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableInt f52871i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f52872j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f52873k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f52874l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f52875m;
    public final ObservableInt n;
    public final MutableLiveData o;
    public final MutableLiveData p;
    public final Lazy p0;
    public final Lazy p1;
    public final MutableLiveData q;
    public final MutableLiveData r;
    public in.swiggy.android.mxn.instamart.pdp.a s;
    public in.swiggy.android.commons.utils.contextservice.c t;
    public in.swiggy.android.mvvm.services.k u;
    public dagger.b v;
    public dagger.b w;
    public in.swiggy.android.commonsui.utils.dls.j x;
    public final Lazy x1;
    public in.swiggy.android.commonsui.utils.dls.i y;
    public final Lazy y1;
    public in.swiggy.android.widget.instamart.item.kit.pdp.a z;

    /* JADX WARN: Type inference failed for: r4v47, types: [in.swiggy.android.imPdp.viewmodels.g] */
    public h(in.swiggy.android.commonsui.lifecycle.a aVar) {
        aVar.getClass();
        this.f52866d = aVar;
        this.f52867e = new ObservableArrayList();
        this.f52868f = LazyKt.lazy(new f(this, 1));
        this.f52869g = new ObservableArrayList();
        this.f52870h = new ObservableArrayList();
        this.f52871i = new ObservableInt(0);
        this.f52875m = new ObservableInt(0);
        this.n = new ObservableInt(0);
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.o = mutableLiveData;
        this.p = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.q = mutableLiveData2;
        this.r = mutableLiveData2;
        this.P = new ObservableBoolean(false);
        this.Q = new ObservableField();
        this.R = new com.google.android.gms.dynamic.d((byte) 0, 17);
        this.S = new ObservableBoolean(true);
        this.U = new ObservableBoolean(false);
        this.V = new ObservableArrayList();
        this.W = new ObservableBoolean(false);
        this.c0 = new ObservableBoolean(false);
        this.p0 = LazyKt.lazy(new f(this, 12));
        this.A0 = LazyKt.lazy(new f(this, 13));
        this.C0 = LazyKt.lazy(new f(this, 14));
        this.c1 = LazyKt.lazy(new f(this, 15));
        this.e1 = LazyKt.lazy(new f(this, 2));
        this.g1 = LazyKt.lazy(new f(this, 3));
        this.p1 = LazyKt.lazy(new f(this, 4));
        this.x1 = LazyKt.lazy(new f(this, 5));
        this.y1 = LazyKt.lazy(new f(this, 6));
        this.A1 = LazyKt.lazy(new in.swiggy.android.imOverlay.multivariant.viewmodel.j(11));
        this.C1 = new ObservableBoolean(false);
        this.U1 = LazyKt.lazy(new f(this, 9));
        this.V1 = LazyKt.lazy(new f(this, 10));
        this.W1 = LazyKt.lazy(new f(this, 11));
        this.X1 = new ObservableField("");
        this.Y1 = new in.swiggy.android.mvvm.recyclerview.adapter.d() { // from class: in.swiggy.android.imPdp.viewmodels.g
            @Override // in.swiggy.android.mvvm.recyclerview.adapter.d
            public final void a(int i2, Object obj) {
                this.f52864a.o.setValue(Integer.valueOf(i2));
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0153, code lost:
    
        if (r1 == r11) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01bb, code lost:
    
        if (r1 == r11) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01cf, code lost:
    
        if (kotlinx.coroutines.n.D(r2, r3, r10) == r11) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object R3(h hVar, String str, String str2, String str3, Boolean bool, ContinuationImpl continuationImpl) {
        IMPdpFragmentViewModel$handleFrontPdpApi$1 iMPdpFragmentViewModel$handleFrontPdpApi$1;
        in.swiggy.android.instamart_base.store.l lVar;
        in.swiggy.android.instamart_base.store.l lVar2;
        in.swiggy.android.instamart_base.store.l lVar3;
        in.swiggy.android.tejas.f fVar;
        if (continuationImpl instanceof IMPdpFragmentViewModel$handleFrontPdpApi$1) {
            iMPdpFragmentViewModel$handleFrontPdpApi$1 = (IMPdpFragmentViewModel$handleFrontPdpApi$1) continuationImpl;
            int i2 = iMPdpFragmentViewModel$handleFrontPdpApi$1.f52768c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iMPdpFragmentViewModel$handleFrontPdpApi$1.f52768c = i2 - Integer.MIN_VALUE;
            } else {
                iMPdpFragmentViewModel$handleFrontPdpApi$1 = new IMPdpFragmentViewModel$handleFrontPdpApi$1(hVar, continuationImpl);
            }
        } else {
            iMPdpFragmentViewModel$handleFrontPdpApi$1 = new IMPdpFragmentViewModel$handleFrontPdpApi$1(hVar, continuationImpl);
        }
        IMPdpFragmentViewModel$handleFrontPdpApi$1 iMPdpFragmentViewModel$handleFrontPdpApi$2 = iMPdpFragmentViewModel$handleFrontPdpApi$1;
        Object objK = iMPdpFragmentViewModel$handleFrontPdpApi$2.f52767a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = iMPdpFragmentViewModel$handleFrontPdpApi$2.f52768c;
        if (i3 != 0) {
            if (i3 == 1) {
                kotlin.l.b(objK);
                fVar = (in.swiggy.android.tejas.f) objK;
            } else if (i3 == 2) {
                kotlin.l.b(objK);
                fVar = (in.swiggy.android.tejas.f) objK;
            } else {
                if (i3 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(objK);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(objK);
        hVar.U.f(true);
        in.swiggy.android.instamart.repository.k kVarF4 = hVar.f4();
        StoreType storeType = StoreType.PRIMARY;
        String strF = kVarF4.f(storeType);
        if (strF == null) {
            in.swiggy.android.imCart.y yVarA4 = hVar.a4();
            storeType.getClass();
            in.swiggy.android.imCart.e0 cart = yVarA4.getCart();
            if (!(cart instanceof in.swiggy.android.imCart.c0) || (lVar3 = (in.swiggy.android.instamart_base.store.l) CollectionsKt.firstOrNull(((in.swiggy.android.imCart.c0) cart).f52017a.f52260a)) == null || (strF = lVar3.f54244a) == null) {
                strF = "";
            }
        }
        String str4 = strF;
        in.swiggy.android.instamart.repository.k kVarF5 = hVar.f4();
        StoreType storeType2 = StoreType.SECONDARY;
        String strF2 = kVarF5.f(storeType2);
        if (strF2 == null) {
            in.swiggy.android.imCart.e0 cart2 = hVar.a4().getCart();
            if (!(cart2 instanceof in.swiggy.android.imCart.c0) || (storeType2 != storeType ? (lVar = (in.swiggy.android.instamart_base.store.l) CollectionsKt.W(1, ((in.swiggy.android.imCart.c0) cart2).f52017a.f52260a)) == null || (strF2 = lVar.f54244a) == null : (lVar2 = (in.swiggy.android.instamart_base.store.l) CollectionsKt.firstOrNull(((in.swiggy.android.imCart.c0) cart2).f52017a.f52260a)) == null || (strF2 = lVar2.f54244a) == null)) {
                strF2 = "";
            }
        }
        String str5 = strF2;
        int length = str.length();
        dagger.a aVar = hVar.J;
        if (length > 0) {
            if (aVar == null) {
                Intrinsics.l("repository");
                throw null;
            }
            Object obj = aVar.get();
            obj.getClass();
            kotlinx.coroutines.flow.n nVarB = in.swiggy.android.instamart.repository.f.b((in.swiggy.android.instamart.repository.f) obj, ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) hVar.c4().get())).f85010f.getValue()).f84864a.f85061a, ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) hVar.c4().get())).f85010f.getValue()).f84864a.b, new in.swiggy.android.tejas.im.feature.k(str, str2, str3, null, null, null, new in.swiggy.android.tejas.im.feature.l(str3, bool != null ? String.valueOf(bool.booleanValue()) : null, StringsKt.toIntOrNull(str4)), 56), str4, str5, hVar.f4().c(), str, null, str2, null, 1408);
            iMPdpFragmentViewModel$handleFrontPdpApi$2.f52768c = 1;
            objK = kotlinx.coroutines.flow.i.k(nVarB, iMPdpFragmentViewModel$handleFrontPdpApi$2);
        } else {
            if (aVar == null) {
                Intrinsics.l("repository");
                throw null;
            }
            Object obj2 = aVar.get();
            obj2.getClass();
            kotlinx.coroutines.flow.n nVarA = in.swiggy.android.instamart.repository.f.a((in.swiggy.android.instamart.repository.f) obj2, ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) hVar.c4().get())).f85010f.getValue()).f84864a.f85061a, ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) hVar.c4().get())).f85010f.getValue()).f84864a.b, str4, str5, hVar.f4().c(), str3 == null ? "" : str3, null, 192);
            iMPdpFragmentViewModel$handleFrontPdpApi$2.f52768c = 2;
            objK = kotlinx.coroutines.flow.i.k(nVarA, iMPdpFragmentViewModel$handleFrontPdpApi$2);
        }
        return coroutineSingletons;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
        IMPdpFragmentViewModel$handleFrontPdpApi$2 iMPdpFragmentViewModel$handleFrontPdpApi$3 = new IMPdpFragmentViewModel$handleFrontPdpApi$2(fVar, hVar, null);
        iMPdpFragmentViewModel$handleFrontPdpApi$2.f52768c = 3;
    }

    public static void n4(h hVar, int i2) {
        boolean z = (i2 & 1) == 0;
        boolean z2 = (i2 & 2) == 0;
        u1 u1Var = hVar.X;
        if (u1Var == null || u1Var.a() || z2) {
            long j2 = z ? 4500L : UIConstant.DOUBLE_CLICK_TIME_INTERVAL;
            u1 u1Var2 = hVar.X;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            hVar.X = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(hVar), null, null, new IMPdpFragmentViewModel$updateCroutonVisibilityTimer$1(j2, hVar, null), 3);
        }
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void D3(String str, String str2, String str3, String str4, ArrayList arrayList) {
        str2.getClass();
        in.swiggy.android.imPdp.clicknavigation.b bVar = (in.swiggy.android.imPdp.clicknavigation.b) Z3().get();
        in.swiggy.android.instamart.pdp.k kVar = new in.swiggy.android.instamart.pdp.k(str, str2, str3, str4, arrayList);
        bVar.getClass();
        bVar.f52738a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.instamart.pdp.i(kVar)));
    }

    @Override // in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a
    public final ObservableField H3() {
        return this.Q;
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void I2(in.swiggy.android.listingkit.actions.c cVar, in.swiggy.android.mvvm.base.a aVar) {
        cVar.getClass();
        aVar.getClass();
        if (cVar instanceof in.swiggy.android.mxn.feature.stackedwidget.lazyload.a) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new IMPdpFragmentViewModel$onItemAction$1(this, cVar, aVar, null), 3);
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void M3() {
        for (in.swiggy.android.mvvm.base.a aVar : this.f52867e) {
            u uVar = aVar instanceof u ? (u) aVar : null;
            if (uVar != null) {
                uVar.releasePlayer();
            }
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        ((h1) b4().get()).h();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        ((h1) b4().get()).i(ViewModelKt.getViewModelScope(this));
    }

    public final void S3() {
        int i2 = 0;
        for (Object obj : this.f52867e) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
            if (i2 == this.f52872j) {
                u uVar = aVar instanceof u ? (u) aVar : null;
                if (uVar != null) {
                    if (uVar.P4) {
                        uVar.P4 = false;
                        g0 g0Var = uVar.O4;
                        uVar.O4 = null;
                        if (g0Var != null) {
                            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(uVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new IMPdpItemViewModel$animationCompleted$lambda$0$$inlined$uiScope$1(null, uVar, g0Var), 2);
                        }
                    } else {
                        u.F4(uVar, 7);
                    }
                }
            }
            i2 = i3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair T3(int i2, int i3) {
        u uVar;
        Variation variationP4;
        String itemId;
        Variation variationP5;
        String itemId2;
        String str = "";
        if (i2 == i3) {
            return new Pair("", "");
        }
        ObservableArrayList observableArrayList = this.f52867e;
        if (i3 > i2) {
            if (i2 >= 0) {
                T t = observableArrayList.get(i2);
                uVar = t instanceof u ? (u) t : null;
                if (uVar != null && (variationP5 = uVar.p4()) != null && (itemId2 = variationP5.getItemId()) != null) {
                    str = itemId2;
                }
            }
            return new Pair("left", str);
        }
        if (i2 < observableArrayList.size()) {
            T t2 = observableArrayList.get(i2);
            uVar = t2 instanceof u ? (u) t2 : null;
            if (uVar != null && (variationP4 = uVar.p4()) != null && (itemId = variationP4.getItemId()) != null) {
                str = itemId;
            }
        }
        return new Pair(ComposeSessionReplayConstants.CSS.RIGHT, str);
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void U1(List list, boolean z, int i2, int i3, ObservableInt observableInt, int[] iArr, ObservableInt observableInt2, boolean z2) {
        list.getClass();
        observableInt.getClass();
        if (i2 >= list.size() || i2 < 0) {
            return;
        }
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) list.get(i2);
        in.swiggy.android.mxn.instamart.pdp.a aVar2 = this.s;
        if (aVar2 != null) {
            aVar2.j();
        }
        in.swiggy.android.mxn.instamart.pdp.a aVar3 = new in.swiggy.android.mxn.instamart.pdp.a(list);
        dagger.a aVar4 = this.C;
        if (aVar4 == null) {
            Intrinsics.l("imPdpRendererMembersInjector");
            throw null;
        }
        ((dagger.b) aVar4.get()).injectMembers(aVar3);
        this.s = aVar3;
        aVar3.h(observableInt, new ObservableInt(), iArr, i2, aVar, observableInt2, z2);
    }

    @Override // in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a
    public final ObservableBoolean U2() {
        return this.P;
    }

    public final in.swiggy.android.commons.utils.contextservice.c U3() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.t;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final in.swiggy.android.commonsui.utils.dls.i V3() {
        in.swiggy.android.commonsui.utils.dls.i iVar = this.y;
        if (iVar != null) {
            return iVar;
        }
        Intrinsics.l("dlsImageLoader");
        throw null;
    }

    public final in.swiggy.android.commonsui.utils.dls.j W3() {
        in.swiggy.android.commonsui.utils.dls.j jVar = this.x;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.l("dlsImageUrlBuilder");
        throw null;
    }

    public final IFeatureFlags X3() {
        IFeatureFlags iFeatureFlags = this.M;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final in.swiggy.android.imCart.crouton.f Y3() {
        return (in.swiggy.android.imCart.crouton.f) this.U1.getF87262a();
    }

    public final dagger.a Z3() {
        dagger.a aVar = this.A;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("imIPdpClickNavigationService");
        throw null;
    }

    public final in.swiggy.android.imCart.y a4() {
        in.swiggy.android.imCart.y yVar = this.G;
        if (yVar != null) {
            return yVar;
        }
        Intrinsics.l("instamartNativeCart");
        throw null;
    }

    public final dagger.a b4() {
        dagger.a aVar = this.D;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("instamartWrapperUseCase");
        throw null;
    }

    public final dagger.a c4() {
        dagger.a aVar = this.K;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("locationContext");
        throw null;
    }

    public final int d4() {
        ObservableField observableField;
        Object objW = CollectionsKt.W(this.f52872j, this.f52867e);
        u uVar = objW instanceof u ? (u) objW : null;
        int iN = 0;
        int iN2 = ((uVar == null || (observableField = uVar.T3) == null) ? false : Intrinsics.e(observableField.b, Boolean.TRUE)) && !uVar.W3.b && uVar.e3.b == 8 ? e4().n(in.swiggy.android.commonsui.ui.g.dimen_90dp) : e4().n(in.swiggy.android.commonsui.ui.g.dimen_82dp);
        if (uVar != null && uVar.k4 && uVar.Q2.b) {
            iN = uVar.f52935d.n(in.swiggy.android.commonsui.ui.g.dimen_48dp);
        }
        return iN2 + iN;
    }

    public final in.swiggy.android.mvvm.services.k e4() {
        in.swiggy.android.mvvm.services.k kVar = this.u;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final in.swiggy.android.instamart.repository.k f4() {
        in.swiggy.android.instamart.repository.k kVar = this.F;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("storeIdRepository");
        throw null;
    }

    public final in.swiggy.android.analytics.interfaces.a g4() {
        in.swiggy.android.analytics.interfaces.a aVar = this.E;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }

    public final void h4(in.swiggy.android.tejas.commons.error.s sVar, Integer num) {
        this.U.f(false);
        in.swiggy.android.viewmodelfactoryutils.d dVarD = ((in.swiggy.android.viewmodelfactoryutils.error.j) this.V1.getF87262a()).d(sVar, new in.swiggy.android.logging.error.a("store-item-view-instamart", "mReferrer", null), num);
        if (dVarD != null) {
            this.W.f(true);
            ObservableArrayList observableArrayList = this.V;
            observableArrayList.clear();
            observableArrayList.add(dVarD);
        }
    }

    public final boolean i4() {
        return ((Boolean) this.p0.getF87262a()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:233:0x0422  */
    /* JADX WARN: Code duplicated, block: B:234:0x0424  */
    /* JADX WARN: Code duplicated, block: B:237:0x0437  */
    /* JADX WARN: Code duplicated, block: B:239:0x0443  */
    /* JADX WARN: Code duplicated, block: B:240:0x0446  */
    /* JADX WARN: Code duplicated, block: B:243:0x044a  */
    /* JADX WARN: Code duplicated, block: B:246:0x0478  */
    /* JADX WARN: Code duplicated, block: B:249:0x048e  */
    /* JADX WARN: Code duplicated, block: B:251:0x0498  */
    /* JADX WARN: Code duplicated, block: B:253:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:255:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:73:0x0123  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v33, types: [kotlinx.coroutines.m1, kotlinx.coroutines.u1] */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v44, types: [in.swiggy.android.imPdp.viewmodels.u] */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v52, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v63, types: [in.swiggy.android.widget.instamart.item.kit.helpers.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v70 */
    /* JADX WARN: Type inference failed for: r0v71, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v76, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v78 */
    /* JADX WARN: Type inference failed for: r0v82 */
    /* JADX WARN: Type inference failed for: r0v88 */
    /* JADX WARN: Type inference failed for: r0v89 */
    /* JADX WARN: Type inference failed for: r0v90 */
    /* JADX WARN: Type inference failed for: r0v91 */
    /* JADX WARN: Type inference failed for: r11v1, types: [androidx.databinding.ObservableArrayList] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29, types: [in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics] */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37, types: [in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData] */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v40, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r12v42, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v5, types: [in.swiggy.android.instamart_base.product.InstamartProduct] */
    /* JADX WARN: Type inference failed for: r12v51 */
    /* JADX WARN: Type inference failed for: r12v52 */
    /* JADX WARN: Type inference failed for: r12v53 */
    /* JADX WARN: Type inference failed for: r12v60 */
    /* JADX WARN: Type inference failed for: r12v62 */
    /* JADX WARN: Type inference failed for: r12v63 */
    /* JADX WARN: Type inference failed for: r12v64 */
    /* JADX WARN: Type inference failed for: r12v65 */
    /* JADX WARN: Type inference failed for: r12v66 */
    /* JADX WARN: Type inference failed for: r12v67 */
    /* JADX WARN: Type inference failed for: r12v68 */
    /* JADX WARN: Type inference failed for: r12v69 */
    /* JADX WARN: Type inference failed for: r12v70 */
    /* JADX WARN: Type inference failed for: r12v71 */
    /* JADX WARN: Type inference failed for: r12v72 */
    /* JADX WARN: Type inference failed for: r12v73 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r23v6, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r32v1 */
    /* JADX WARN: Type inference failed for: r32v2 */
    /* JADX WARN: Type inference failed for: r32v3 */
    /* JADX WARN: Type inference failed for: r32v4 */
    /* JADX WARN: Type inference failed for: r32v5 */
    /* JADX WARN: Type inference failed for: r32v6 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Integer, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Throwable, java.util.concurrent.CancellationException, kotlin.coroutines.CoroutineContext, kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r8v13, types: [in.swiggy.android.imPdp.viewmodels.u, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String string;
        ?? r23;
        ?? r7;
        int i2;
        ?? r32;
        int iN;
        ?? r0;
        dagger.a aVar;
        io.reactivex.internal.disposables.a aVar2;
        dagger.a aVar3;
        Object objW;
        ?? r1;
        ?? r33;
        ?? ValueOf;
        int i3;
        u uVar;
        String screenName;
        Variation variationP4;
        char c2;
        String productId;
        String spinId;
        InstamartProduct item;
        List<Variation> variations;
        Object next;
        String spinId2;
        IMProductWithAnalytics iMProductWithAnalytics;
        AnalyticsData analyticsData;
        ?? r12;
        ?? r13;
        AnalyticsData analyticsData2;
        List listG;
        in.swiggy.android.widget.instamart.item.kit.pdp.b bVar;
        String string2;
        String strF = f4().f(StoreType.PRIMARY);
        boolean z = true;
        this.S.f(!this.T);
        ?? r3 = 0;
        if (!this.T) {
            in.swiggy.android.widget.instamart.item.kit.pdp.a aVar4 = this.z;
            if (aVar4 == null) {
                Intrinsics.l("imPdpCallbacksObservable");
                throw null;
            }
            this.Z = (in.swiggy.android.widget.instamart.item.kit.pdp.b) aVar4.f74444a;
        }
        in.swiggy.android.widget.instamart.item.kit.pdp.b bVar2 = this.Z;
        List listG2 = bVar2 != null ? bVar2.g() : null;
        List list = listG2;
        String str = "KEY_ITEM";
        if (list == null || list.isEmpty()) {
            Bundle bundle = this.f57508a;
            Object obj = bundle != null ? bundle.get("KEY_ITEM") : null;
            IMProductWithAnalytics iMProductWithAnalytics2 = obj instanceof IMProductWithAnalytics ? (IMProductWithAnalytics) obj : null;
            listG2 = iMProductWithAnalytics2 != null ? kotlin.collections.z.c(iMProductWithAnalytics2) : null;
        }
        Bundle bundle2 = this.f57508a;
        String str2 = "product_id";
        if (bundle2 == null || (string = bundle2.getString("product_id")) == null) {
            string = "";
        }
        Bundle bundle3 = this.f57508a;
        String string3 = bundle3 != null ? bundle3.getString("parentProductId") : null;
        Bundle bundle4 = this.f57508a;
        String string4 = bundle4 != null ? bundle4.getString("spinId") : null;
        Bundle bundle5 = this.f57508a;
        Boolean boolQ0 = (bundle5 == null || (string2 = bundle5.getString("inStock")) == null) ? null : StringsKt.q0(string2);
        List list2 = listG2;
        ObservableArrayList observableArrayList = this.f52867e;
        boolean z2 = false;
        if (list2 == null || list2.isEmpty()) {
            r23 = 0;
            ObservableArrayList observableArrayList2 = observableArrayList;
            if (string.length() == 0 && (string4 == null || string4.length() == 0)) {
                ((in.swiggy.android.imPdp.clicknavigation.b) Z3().get()).f52738a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.instamart.pdp.d.f54032a));
                r33 = observableArrayList2;
            } else {
                r7 = 0;
                i2 = 3;
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new IMPdpFragmentViewModel$init$1(this, string, string3, string4, boolQ0, null), 3);
                r32 = observableArrayList2;
            }
            if (this.T) {
                iN = 0;
            } else {
                iN = e4().n(in.swiggy.android.commonsui.ui.g.dimen_84dp);
            }
            this.n.f(iN);
            if (this.T) {
                objW = CollectionsKt.W(this.f52872j, r32);
                if (objW instanceof u) {
                    r1 = (u) objW;
                } else {
                    r1 = r7;
                }
                if (r1 != 0) {
                    r1.X4();
                    o4();
                }
            }
            ((h1) b4().get()).P = this;
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r7, r7, new IMPdpFragmentViewModel$listenCartUpdates$1(this, r7), i2);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r7, r7, new IMPdpFragmentViewModel$listenCartUpdates$2(this, r7), i2);
            r0 = this.Y;
            if (r0 != 0) {
                r0.e(r7);
            }
            this.Y = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r7, r7, new IMPdpFragmentViewModel$listenMaxSaverUpdate$1(this, r7), i2);
            aVar = this.H;
            if (aVar != null) {
                Intrinsics.l("disposableContainer");
                throw r7;
            }
            aVar2 = (io.reactivex.internal.disposables.a) aVar.get();
            aVar3 = this.N;
            if (aVar3 != null) {
                Intrinsics.l(LogSubCategory.Action.USER);
                throw r7;
            }
            io.reactivex.internal.operators.flowable.m0 m0VarP = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) aVar3.get())).O.i(io.reactivex.schedulers.f.f86927c).p(io.reactivex.android.schedulers.b.a());
            final d dVar = new d(this, 0);
            aVar2.b(m0VarP.k(new io.reactivex.functions.b() { // from class: in.swiggy.android.imPdp.viewmodels.e
                @Override // io.reactivex.functions.b
                public final void accept(Object obj2) {
                    dVar.invoke(obj2);
                }
            }));
        }
        Bundle bundle6 = this.f57508a;
        int iD = kotlin.ranges.r.d(bundle6 != null ? bundle6.getInt("KEY_SELECTED_POSITION", 0) : 0, 0, kotlin.collections.a0.i(listG2));
        this.f52872j = iD;
        ObservableInt observableInt = this.f52871i;
        observableInt.f(iD);
        c cVar = new c(W3(), V3(), BusinessLine.Instamart, g4(), U3(), e4());
        ObservableArrayList observableArrayList3 = this.f52869g;
        observableArrayList3.add(cVar);
        int i4 = 0;
        ?? r11 = observableArrayList;
        for (Object obj2 : listG2) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                ?? r24 = r3;
                kotlin.collections.a0.p();
                throw r24;
            }
            IMProductWithAnalytics iMProductWithAnalytics3 = (IMProductWithAnalytics) obj2;
            in.swiggy.android.widget.instamart.item.kit.pdp.b bVar3 = this.Z;
            if (bVar3 == null || (listG = bVar3.g()) == null) {
                ValueOf = r3;
            } else {
                boolean zIsEmpty = listG.isEmpty();
                ?? r2 = listG;
                if (zIsEmpty) {
                    r2 = r3;
                }
                if (r2 == 0 || (bVar = this.Z) == null) {
                    ValueOf = r3;
                } else {
                    ValueOf = Integer.valueOf(bVar.e());
                }
            }
            if (ValueOf == 0) {
                ValueOf = Integer.valueOf(iD);
            }
            boolean z3 = i4 == ValueOf.intValue() ? z : z2;
            if (z3) {
                observableInt.f(i4);
            }
            boolean zI4 = i4();
            Lazy lazy = this.f52868f;
            if (zI4) {
                i3 = i4;
                uVar = new w(e4(), W3(), V3(), U3(), z3, this.f52871i, i3, this.f52866d, this.T);
                dagger.b bVar4 = this.w;
                if (bVar4 == null) {
                    Intrinsics.l("memberInjectItemV2");
                    throw r3;
                }
                bVar4.injectMembers(uVar);
                e0 e0Var = (e0) lazy.getF87262a();
                e0Var.getClass();
                uVar.f52944m = e0Var;
                uVar.V1 = Boolean.valueOf(j4());
                p4(uVar);
            } else {
                i3 = i4;
                uVar = new u(e4(), W3(), V3(), U3(), z3, this.f52871i, i3, this.f52866d, this.T);
                dagger.b bVar5 = this.v;
                if (bVar5 == null) {
                    ?? r25 = r3;
                    Intrinsics.l("memberInjectItem");
                    throw r25;
                }
                bVar5.injectMembers(uVar);
                e0 e0Var2 = (e0) lazy.getF87262a();
                e0Var2.getClass();
                uVar.f52944m = e0Var2;
                uVar.V1 = Boolean.valueOf(j4());
                p4(uVar);
            }
            ?? r8 = uVar;
            r11.add(r8);
            Bundle bundle7 = this.f57508a;
            if (bundle7 != null) {
                try {
                    r12 = bundle7.get("parentWidgetData");
                } catch (Throwable th) {
                    in.swiggy.android.commons.utils.w.k(th);
                }
            } else {
                r12 = r3;
            }
            ?? r14 = r12 instanceof HashMap ? (HashMap) r12 : r3;
            r8.X1 = r14;
            r8.X1 = r8.a4(r14);
            ?? r15 = bundle7 != null ? bundle7.get("parentData") : r3;
            r8.Y1 = r15 instanceof ArrayList ? (ArrayList) r15 : r3;
            if (iMProductWithAnalytics3 == null) {
                ?? r16 = bundle7 != null ? bundle7.get(str) : r3;
                r13 = r16 instanceof IMProductWithAnalytics ? (IMProductWithAnalytics) r16 : r3;
            } else {
                r13 = iMProductWithAnalytics3;
            }
            r8.Z1 = r13;
            r8.a2 = r13 != 0 ? r13.getFrontSpinId() : r3;
            IMProductWithAnalytics iMProductWithAnalytics4 = r8.Z1;
            r8.c2 = (iMProductWithAnalytics4 == null || (analyticsData2 = iMProductWithAnalytics4.getAnalyticsData()) == null) ? r3 : analyticsData2.getContext();
            IMProductWithAnalytics iMProductWithAnalytics5 = r8.Z1;
            r8.d2 = iMProductWithAnalytics5 != null ? iMProductWithAnalytics5.getAnalyticsData() : r3;
            IMProductWithAnalytics iMProductWithAnalytics6 = r8.Z1;
            r8.b2 = iMProductWithAnalytics6 != null ? iMProductWithAnalytics6.getVariantsWishlistMap() : r3;
            r8.e2 = bundle7 != null ? bundle7.getString(str2) : r3;
            ?? string5 = bundle7 != null ? bundle7.getString("orignal_deeplink") : r3;
            if (string5 != 0 && string5.length() != 0) {
                r8.K4 = string5;
            }
            if (z3) {
                r8.U4();
            }
            ?? r4 = (in.swiggy.android.widget.instamart.item.kit.helpers.d) r8.g4().get();
            r4.getClass();
            IMProductWithAnalytics iMProductWithAnalytics7 = r8.Z1;
            ?? item2 = iMProductWithAnalytics7 != null ? iMProductWithAnalytics7.getItem() : r3;
            IMProductWithAnalytics iMProductWithAnalytics8 = r8.Z1;
            if (iMProductWithAnalytics8 == null || (analyticsData = iMProductWithAnalytics8.getAnalyticsData()) == null || (screenName = analyticsData.getScreenName()) == null) {
                screenName = "";
            }
            r4.d(item2, screenName, r3);
            if (r8.B4()) {
                IMProductWithAnalytics iMProductWithAnalytics9 = r8.Z1;
                if (iMProductWithAnalytics9 == null || (item = iMProductWithAnalytics9.getItem()) == null || (variations = item.getVariations()) == null) {
                    variationP4 = null;
                } else {
                    Iterator it = variations.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            spinId2 = ((Variation) next).getSpinId();
                            iMProductWithAnalytics = r8.Z1;
                        }
                    } while (!Intrinsics.e(spinId2, iMProductWithAnalytics != null ? iMProductWithAnalytics.getFrontSpinId() : null));
                    variationP4 = (Variation) next;
                }
            } else {
                variationP4 = r8.p4();
            }
            if (variationP4 != null && (spinId = variationP4.getSpinId()) != null) {
                Map map = r8.b2;
                r4.g(variationP4, map != null ? (Boolean) map.get(spinId) : null);
            }
            if (r8.f52940i.b == r8.f52941j && z3) {
                r8.P4 = z;
                c2 = 3;
                u.F4(r8, 3);
            } else {
                c2 = 3;
            }
            r8.A4();
            Variation variationP5 = r8.p4();
            String strF2 = variationP5 == null ? "" : in.swiggy.android.instamart.utils.b.f(variationP5);
            Variation variationP6 = r8.p4();
            if (variationP6 == null || (productId = variationP6.getItemId()) == null) {
                productId = iMProductWithAnalytics3.getItem().getProductId();
            }
            ObservableInt observableInt2 = observableInt;
            ObservableArrayList observableArrayList4 = observableArrayList3;
            ?? r26 = r11;
            String str3 = str;
            int i6 = iD;
            String str4 = str2;
            int i7 = i3;
            observableArrayList4.add(new c(strF2, productId, i7, W3(), V3(), BusinessLine.Instamart, g4(), U3(), e4(), false, strF, iMProductWithAnalytics3.getItem().getBadges(), iMProductWithAnalytics3.getAnalyticsData(), r8.b4(false), r8.d2));
            if (z3) {
                m4(i7, true);
            }
            observableArrayList3 = observableArrayList4;
            z = true;
            iD = i6;
            str2 = str4;
            r3 = 0;
            str = str3;
            observableInt = observableInt2;
            i4 = i5;
            r11 = r26;
            z2 = false;
        }
        r23 = r3;
        r33 = r11;
        observableArrayList3.add(new c(W3(), V3(), BusinessLine.Instamart, g4(), U3(), e4()));
        r7 = r23;
        i2 = 3;
        r32 = r33;
        if (this.T) {
            iN = 0;
        } else {
            iN = e4().n(in.swiggy.android.commonsui.ui.g.dimen_84dp);
        }
        this.n.f(iN);
        if (this.T) {
            objW = CollectionsKt.W(this.f52872j, r32);
            if (objW instanceof u) {
                r1 = (u) objW;
            } else {
                r1 = r7;
            }
            if (r1 != 0) {
                r1.X4();
                o4();
            }
        }
        ((h1) b4().get()).P = this;
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r7, r7, new IMPdpFragmentViewModel$listenCartUpdates$1(this, r7), i2);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r7, r7, new IMPdpFragmentViewModel$listenCartUpdates$2(this, r7), i2);
        r0 = this.Y;
        if (r0 != 0) {
            r0.e(r7);
        }
        this.Y = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r7, r7, new IMPdpFragmentViewModel$listenMaxSaverUpdate$1(this, r7), i2);
        aVar = this.H;
        if (aVar != null) {
            Intrinsics.l("disposableContainer");
            throw r7;
        }
        aVar2 = (io.reactivex.internal.disposables.a) aVar.get();
        aVar3 = this.N;
        if (aVar3 != null) {
            Intrinsics.l(LogSubCategory.Action.USER);
            throw r7;
        }
        io.reactivex.internal.operators.flowable.m0 m0VarP2 = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) aVar3.get())).O.i(io.reactivex.schedulers.f.f86927c).p(io.reactivex.android.schedulers.b.a());
        final d dVar2 = new d(this, 0);
        aVar2.b(m0VarP2.k(new io.reactivex.functions.b() { // from class: in.swiggy.android.imPdp.viewmodels.e
            @Override // io.reactivex.functions.b
            public final void accept(Object obj3) {
                dVar2.invoke(obj3);
            }
        }));
    }

    public final boolean j4() {
        return ((Boolean) this.y1.getF87262a()).booleanValue();
    }

    public final void k4() {
        String string;
        String string2;
        this.W.f(false);
        Bundle bundle = this.f57508a;
        if (bundle == null || (string = bundle.getString("product_id")) == null) {
            string = "";
        }
        String str = string;
        Bundle bundle2 = this.f57508a;
        String string3 = bundle2 != null ? bundle2.getString("parentProductId") : null;
        Bundle bundle3 = this.f57508a;
        String string4 = bundle3 != null ? bundle3.getString("spinId") : null;
        Bundle bundle4 = this.f57508a;
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new IMPdpFragmentViewModel$retryDataHandler$1(this, str, string3, string4, (bundle4 == null || (string2 = bundle4.getString("inStock")) == null) ? null : StringsKt.q0(string2), null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    public final void l4(u uVar, String str, String str2, String str3) {
        boolean z;
        String str4;
        Variation variationP4;
        Object failure;
        String impressionObjectName;
        String str5 = uVar.c2;
        if (str5 == null) {
            str5 = "";
        }
        AnalyticsData analyticsData = uVar.d2;
        if (analyticsData != null && (impressionObjectName = analyticsData.getImpressionObjectName()) != null) {
            z = StringsKt.K(impressionObjectName, "-ad", true);
        }
        String itemId = null;
        if (!z || StringsKt.T(str5)) {
            str4 = null;
        } else {
            try {
                kotlin.k kVar = Result.b;
                failure = new JSONObject(str5).optString("adTrackingId");
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            str4 = (String) failure;
            if (str4 == null || StringsKt.T(str4)) {
                str4 = null;
            }
        }
        Object objW = CollectionsKt.W(this.f52873k, this.f52867e);
        u uVar2 = objW instanceof u ? (u) objW : null;
        if (uVar2 != null && (variationP4 = uVar2.p4()) != null) {
            itemId = variationP4.getItemId();
        }
        if (itemId == null) {
            itemId = "";
        }
        Pair pair = new Pair("itemId", itemId);
        String strF = f4().f(StoreType.PRIMARY);
        LinkedHashMap linkedHashMapI = p0.i(pair, new Pair("storeId", strF != null ? strF : ""));
        if (str4 != null) {
            linkedHashMapI.put("adTrackingId", str4);
        }
        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(linkedHashMapI);
        LinkedHashMap linkedHashMapB4 = uVar.b4(false);
        linkedHashMapB4.put("nextItemId", str2);
        linkedHashMapB4.put("action", str);
        linkedHashMapB4.put("position", String.valueOf(this.f52873k));
        linkedHashMapB4.put("next_item_position", String.valueOf(this.f52874l));
        String strConcat = z ? str3.concat("-ad") : str3;
        linkedHashMapB4.remove("itemId");
        g4().a(g4().s("store-item-view-instamart", strConcat, "-", 9999, strC, linkedHashMapB4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m4(int i2, boolean z) {
        String displayName;
        InstamartProduct item;
        int i3 = this.f52872j;
        this.f52873k = i3;
        this.f52874l = i2;
        Pair pairT3 = T3(i2, i3);
        String str = (String) pairT3.f87263a;
        String str2 = (String) pairT3.b;
        this.f52872j = i2;
        this.f52871i.f(i2);
        int i4 = this.f52872j;
        ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList = this.f52867e;
        T t = observableArrayList.get(i4);
        u uVar = t instanceof u ? (u) t : null;
        if (uVar != null) {
            ((in.swiggy.android.widget.instamart.item.kit.helpers.d) uVar.g4().get()).f74389c.f(null);
            ((z) uVar.M4.getF87262a()).f52973e.f(uVar.g4().get());
        }
        for (in.swiggy.android.mvvm.base.a aVar : observableArrayList) {
            u uVar2 = aVar instanceof u ? (u) aVar : null;
            if (uVar2 != null) {
                boolean zC4 = uVar2.C4();
                f0 f0Var = uVar2.L4;
                if (f0Var.f52861a != zC4) {
                    f0Var.f52861a = zC4;
                    f0Var.a();
                }
                Variation variation = uVar2.h2;
                boolean z2 = variation != null && variation.isSwitchItem();
                uVar2.o3.f(zC4 && z2);
                if (!zC4 || !z2) {
                    uVar2.W3(false);
                }
                if (!uVar2.f52939h) {
                    uVar2.g5();
                    if (uVar2.f52940i.b == uVar2.f52941j) {
                        if (uVar2.P4) {
                            uVar2.P4 = false;
                            g0 g0Var = uVar2.O4;
                            if (g0Var != null) {
                                uVar2.x4(g0Var.f52865a, g0Var.b);
                                uVar2.O4 = null;
                            }
                        } else {
                            in.swiggy.android.tejas.feature.listing.l lVar = uVar2.O3;
                            if (lVar != null) {
                                uVar2.U4();
                                uVar2.Z4(lVar);
                            } else {
                                uVar2.U4();
                                u.F4(uVar2, 7);
                            }
                        }
                    } else if (!uVar2.u4().isEmpty()) {
                        uVar2.u4().clear();
                        uVar2.n4().clear();
                        uVar2.g5();
                        in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarM4 = uVar2.m4();
                        if (aVarM4 == null) {
                            aVarM4 = null;
                        }
                        if (aVarM4 != null) {
                            aVarM4.b();
                        }
                    }
                }
            }
        }
        T t2 = observableArrayList.get(i2);
        u uVar3 = t2 instanceof u ? (u) t2 : null;
        if (uVar3 != null) {
            IMProductWithAnalytics iMProductWithAnalytics = uVar3.Z1;
            if (iMProductWithAnalytics == null || (item = iMProductWithAnalytics.getItem()) == null || (displayName = item.getDisplayName()) == null) {
                displayName = "";
            }
            this.X1.f(displayName);
            this.C1.f(uVar3.Q2.b);
            if (!z) {
                l4(uVar3, str, str2, "pdp-floating-halfcard-swipe");
            }
        }
        o4();
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new IMPdpFragmentViewModel$prefetchRightItems$1(this, ((Number) this.W1.getF87262a()).intValue(), null), 3);
    }

    @Override // in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a
    public final com.google.android.gms.dynamic.d o3() {
        return this.R;
    }

    public final void o4() {
        if (i4()) {
            int iD4 = this.S.b ? 0 : d4();
            h1 h1Var = (h1) b4().get();
            if (h1Var.a().f52115m.b != iD4) {
                h1Var.a().f52115m.f(iD4);
            }
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList = this.f52867e;
        in.swiggy.android.mxn.instamart.pdp.a aVar = this.s;
        if (aVar != null) {
            aVar.j();
        }
        this.s = null;
        this.Z = null;
        try {
            for (in.swiggy.android.mvvm.base.a aVar2 : observableArrayList) {
                if (aVar2 instanceof in.swiggy.android.mvvm.aarch.a) {
                    ((in.swiggy.android.mvvm.aarch.a) aVar2).onCleared();
                }
                aVar2.onRelease();
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.i("IMPdpFragmentViewModel", "Error during ExoPlayer reference cleanup", e2);
        }
        observableArrayList.clear();
        this.f52869g.clear();
        this.f52870h.clear();
        ((h1) b4().get()).P = null;
        dagger.a aVar3 = this.H;
        if (aVar3 == null) {
            Intrinsics.l("disposableContainer");
            throw null;
        }
        Object obj = aVar3.get();
        io.reactivex.disposables.a aVar4 = obj instanceof io.reactivex.disposables.a ? (io.reactivex.disposables.a) obj : null;
        if (aVar4 != null) {
            aVar4.dispose();
        }
        ((in.swiggy.android.viewmodelfactoryutils.error.j) this.V1.getF87262a()).a();
    }

    public final void p4(u uVar) {
        uVar.h4 = new d(this, 1);
        uVar.i4 = new in.swiggy.android.dls.span.d(19, uVar, this);
    }
}
