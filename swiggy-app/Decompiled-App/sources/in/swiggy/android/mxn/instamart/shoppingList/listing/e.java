package in.swiggy.android.mxn.instamart.shoppingList.listing;

import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements kotlinx.coroutines.flow.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59967a;
    public final /* synthetic */ d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IMProductWithAnalytics f59968c;

    public /* synthetic */ e(d0 d0Var, IMProductWithAnalytics iMProductWithAnalytics, int i2) {
        this.f59967a = i2;
        this.b = d0Var;
        this.f59968c = iMProductWithAnalytics;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(h hVar, kotlin.coroutines.d dVar) {
        int i2 = this.f59967a;
        IMProductWithAnalytics iMProductWithAnalytics = this.f59968c;
        d0 d0Var = this.b;
        switch (i2) {
            case 0:
                Object objCollect = d0Var.f87958a.collect(new d(hVar, iMProductWithAnalytics, 0), dVar);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
            default:
                Object objCollect2 = d0Var.f87958a.collect(new d(hVar, iMProductWithAnalytics, 1), dVar);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : Unit.f87273a;
        }
    }
}
