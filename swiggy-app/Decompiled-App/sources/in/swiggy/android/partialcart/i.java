package in.swiggy.android.partialcart;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.repositories.cart.services.MroUpdateCartInput;
import in.swiggy.android.swiggylynx.plugin.cart.changeWebViewHeight.ChangeWebViewHeightType;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ICartServiceProvider f61673a;
    public final IMroCartService b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.cart.interfaces.f f61674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f61675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f61676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.reactivex.s f61677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d0 f61678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f61679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f61680i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j f61681j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function0 f61682k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function0 f61683l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function0 f61684m;
    public final Function0 n;
    public final l o;
    public boolean p;
    public Boolean q;
    public Integer r;
    public LambdaSubscriber s;
    public u1 t;
    public u1 u;
    public boolean v;

    public i(ICartServiceProvider iCartServiceProvider, IMroCartService iMroCartService, in.swiggy.android.repositories.cart.interfaces.f fVar, IFeatureFlags iFeatureFlags, Function0 function0, io.reactivex.s sVar, d0 d0Var, j jVar, k kVar, j jVar2, Function0 function1, Function0 function2, Function0 function3, Function0 function4, l lVar) {
        iCartServiceProvider.getClass();
        iMroCartService.getClass();
        fVar.getClass();
        iFeatureFlags.getClass();
        sVar.getClass();
        d0Var.getClass();
        this.f61673a = iCartServiceProvider;
        this.b = iMroCartService;
        this.f61674c = fVar;
        this.f61675d = iFeatureFlags;
        this.f61676e = function0;
        this.f61677f = sVar;
        this.f61678g = d0Var;
        this.f61679h = jVar;
        this.f61680i = kVar;
        this.f61681j = jVar2;
        this.f61682k = function1;
        this.f61683l = function2;
        this.f61684m = function3;
        this.n = function4;
        this.o = lVar;
    }

    public static boolean d(List list) {
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        int iA0 = 0;
        while (it.hasNext()) {
            iA0 += ((MroCartEntry) it.next()).getCart().a0();
        }
        return iA0 <= 0;
    }

    public final String a() {
        String strNormalizeScopeValue;
        in.swiggy.android.menupage.utils.cart.c cVarJ;
        String strA;
        String scopeValue = MroCartScope.AIP.getScopeValue();
        in.swiggy.android.menupage.utils.cart.k kVar = (in.swiggy.android.menupage.utils.cart.k) this.f61674c;
        kVar.getClass();
        if (scopeValue == null || (strNormalizeScopeValue = MroCartScope.INSTANCE.normalizeScopeValue(scopeValue)) == null || !kVar.a(strNormalizeScopeValue) || (cVarJ = kVar.j(strNormalizeScopeValue)) == null || (strA = cVarJ.a()) == null || StringsKt.T(strA)) {
            return null;
        }
        return strA;
    }

    public final List b() {
        return this.f61673a.getActiveCartEntriesForScope(MroCartScope.AIP.getScopeValue());
    }

    public final boolean c() {
        return MroCartScope.INSTANCE.fromScopeValue((String) this.f61676e.invoke()) == MroCartScope.AIP;
    }

    public final void e() {
        Object next;
        int iS = com.facebook.appevents.j.S(20, "146");
        IFeatureFlags iFeatureFlags = this.f61675d;
        int iS2 = com.facebook.appevents.j.S(iS, iFeatureFlags.getValue("cart_webview_initial_height"));
        if (iS2 < 0) {
            iS2 = 0;
        }
        String value = iFeatureFlags.getValue("cart_webview_initial_height_type");
        if (value == null) {
            value = "DP";
        }
        Iterator<E> it = ChangeWebViewHeightType.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.text.x.q(((ChangeWebViewHeightType) next).name(), value, true));
        ChangeWebViewHeightType changeWebViewHeightType = (ChangeWebViewHeightType) next;
        if (changeWebViewHeightType == null) {
            changeWebViewHeightType = ChangeWebViewHeightType.PERCENT;
        }
        a0 a0Var = new a0(iS2, changeWebViewHeightType);
        if (this.p) {
            return;
        }
        this.p = true;
        this.v = false;
        this.f61679h.invoke(a0Var);
    }

    public final void f(boolean z, boolean z2) {
        if (c()) {
            List listB = b();
            boolean zD = d(listB);
            this.q = Boolean.valueOf(zD);
            Iterator it = listB.iterator();
            int iA0 = 0;
            while (it.hasNext()) {
                iA0 += ((MroCartEntry) it.next()).getCart().a0();
            }
            this.r = Integer.valueOf(iA0);
            if (zD) {
                ((AipPartialCartViewModelDelegate$controller$7) this.n).invoke();
            } else {
                if (z) {
                    ((in.swiggy.android.menupage.utils.cart.k) this.f61674c).h(MroCartScope.AIP.getScopeValue());
                    h(listB);
                }
                if (z2) {
                    e();
                }
            }
            LambdaSubscriber lambdaSubscriber = this.s;
            if (lambdaSubscriber == null || lambdaSubscriber.isDisposed()) {
                io.reactivex.d<List<MroCartEntry>> dVarSubscribeActiveCartEntriesForScope = this.f61673a.subscribeActiveCartEntriesForScope(MroCartScope.AIP.getScopeValue());
                g gVar = new g(0, new h(this, 1));
                dVarSubscribeActiveCartEntriesForScope.getClass();
                this.s = (LambdaSubscriber) new io.reactivex.internal.operators.flowable.k(new io.reactivex.internal.operators.flowable.z(dVarSubscribeActiveCartEntriesForScope, gVar)).i(this.f61677f).l(new g(1, new h(this, 0)), new g(2, new in.swiggy.android.mxn.feature.reels.analytics.a(25)));
            }
            u1 u1Var = this.u;
            if (u1Var == null || !u1Var.a()) {
                this.u = kotlinx.coroutines.n.w(this.f61678g, null, null, new AipPartialCartController$observeAipPrefetchForQuickCheckoutBridge$1(this, null), 3);
            }
        }
    }

    public final b0 g(in.swiggy.android.repositories.cart.data.f fVar) {
        if (Intrinsics.e(fVar, in.swiggy.android.repositories.cart.data.d.f62752a)) {
            return new b0("loading", null, a());
        }
        if (fVar instanceof in.swiggy.android.repositories.cart.data.e) {
            return new b0("success", ((in.swiggy.android.repositories.cart.data.e) fVar).b, a());
        }
        if (Intrinsics.e(fVar, in.swiggy.android.repositories.cart.data.b.f62750a)) {
            return new b0("failed", null, a());
        }
        if (Intrinsics.e(fVar, in.swiggy.android.repositories.cart.data.c.f62751a)) {
            return null;
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    public final void h(List list) {
        if (d(list)) {
            return;
        }
        String scopeValue = MroCartScope.AIP.getScopeValue();
        IMroCartService iMroCartService = this.b;
        ((in.swiggy.android.menupage.utils.cart.k) this.f61674c).n(new MroUpdateCartInput(scopeValue, list, false, iMroCartService.getCartSource(scopeValue), iMroCartService.getParentCartMetadata(scopeValue)));
    }
}
