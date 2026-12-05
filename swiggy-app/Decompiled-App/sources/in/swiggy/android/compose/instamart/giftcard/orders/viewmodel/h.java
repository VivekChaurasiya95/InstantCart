package in.swiggy.android.compose.instamart.giftcard.orders.viewmodel;

import androidx.compose.foundation.lazy.staggeredgrid.t;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.compose.screen.host.GiftCardOrdersRoute;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GiftCardOrdersRoute f33471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.compose.instamart.giftcard.orders.data.b f33472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.compose.instamart.giftcard.orders.data.d f33473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t f33474g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.a f33475h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.services.f f33476i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l f33477j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.b f33478k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q0 f33479l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e0 f33480m;
    public final Lazy n;
    public final Lazy o;
    public String p;
    public boolean q;
    public boolean r;

    public h(GiftCardOrdersRoute giftCardOrdersRoute, in.swiggy.android.compose.instamart.giftcard.orders.data.b bVar, in.swiggy.android.compose.instamart.giftcard.orders.data.d dVar, in.swiggy.android.analytics.interfaces.a aVar, t tVar, dagger.a aVar2, in.swiggy.android.services.f fVar, l lVar, dagger.b bVar2) {
        giftCardOrdersRoute.getClass();
        aVar.getClass();
        aVar2.getClass();
        lVar.getClass();
        bVar2.getClass();
        this.f33471d = giftCardOrdersRoute;
        this.f33472e = bVar;
        this.f33473f = dVar;
        this.f33474g = tVar;
        this.f33475h = aVar2;
        this.f33476i = fVar;
        this.f33477j = lVar;
        this.f33478k = bVar2;
        q0 q0VarA = i.a(d.f33468a);
        this.f33479l = q0VarA;
        this.f33480m = i.d(q0VarA);
        this.n = LazyKt.lazy(new f(this, 0));
        this.o = LazyKt.lazy(new f(this, 1));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object R3(h hVar, String str, ContinuationImpl continuationImpl) throws Throwable {
        GiftCardOrdersViewModel$downloadImage$1 giftCardOrdersViewModel$downloadImage$1;
        kotlinx.coroutines.t tVar;
        if (continuationImpl instanceof GiftCardOrdersViewModel$downloadImage$1) {
            giftCardOrdersViewModel$downloadImage$1 = (GiftCardOrdersViewModel$downloadImage$1) continuationImpl;
            int i2 = giftCardOrdersViewModel$downloadImage$1.f33457d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                giftCardOrdersViewModel$downloadImage$1.f33457d = i2 - Integer.MIN_VALUE;
            } else {
                giftCardOrdersViewModel$downloadImage$1 = new GiftCardOrdersViewModel$downloadImage$1(hVar, continuationImpl);
            }
        } else {
            giftCardOrdersViewModel$downloadImage$1 = new GiftCardOrdersViewModel$downloadImage$1(hVar, continuationImpl);
        }
        Object obj = giftCardOrdersViewModel$downloadImage$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = giftCardOrdersViewModel$downloadImage$1.f33457d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            final kotlinx.coroutines.t tVar2 = new kotlinx.coroutines.t();
            in.swiggy.android.services.f fVar = hVar.f33476i;
            Function1 function1 = new Function1() { // from class: in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    String str2 = (String) obj2;
                    str2.getClass();
                    tVar2.W(str2);
                    return Unit.f87273a;
                }
            };
            giftCardOrdersViewModel$downloadImage$1.f33455a = tVar2;
            giftCardOrdersViewModel$downloadImage$1.f33457d = 1;
            if (fVar.a(str, function1, giftCardOrdersViewModel$downloadImage$1) != coroutineSingletons) {
                tVar = tVar2;
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        tVar = giftCardOrdersViewModel$downloadImage$1.f33455a;
        kotlin.l.b(obj);
        giftCardOrdersViewModel$downloadImage$1.f33455a = null;
        giftCardOrdersViewModel$downloadImage$1.f33457d = 2;
        Object objW = tVar.w(giftCardOrdersViewModel$downloadImage$1);
        return objW == coroutineSingletons ? coroutineSingletons : objW;
    }

    public final void S3(String str) {
        n.w(ViewModelKt.getViewModelScope(this), null, null, new GiftCardOrdersViewModel$fetch$1(this, str, null), 3);
    }

    public final void T3() {
        if (this.q) {
            return;
        }
        this.q = true;
        q0 q0Var = this.f33479l;
        q0Var.getClass();
        q0Var.l(null, d.f33468a);
        S3(null);
    }

    public final void U3(in.swiggy.android.compose.instamart.giftcard.orders.data.g gVar) {
        gVar.getClass();
        if (this.r) {
            return;
        }
        this.r = true;
        n.w(ViewModelKt.getViewModelScope(this), null, null, new GiftCardOrdersViewModel$shareGiftCard$1(gVar, this, null), 3);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        T3();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Lazy lazy = this.o;
        if (lazy.isInitialized()) {
            in.swiggy.android.compose.instamart.error.b bVar = (in.swiggy.android.compose.instamart.error.b) lazy.getF87262a();
            bVar.d();
            bVar.f33143a.a();
        }
    }
}
