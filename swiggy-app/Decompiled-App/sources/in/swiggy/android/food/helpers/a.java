package in.swiggy.android.food.helpers;

import in.swiggy.android.discovery.datamanager.c;
import in.swiggy.android.discovery.pageskeleton.request.SkeletonTrigger;
import in.swiggy.android.discovery.pageskeleton.request.b;
import in.swiggy.android.discovery.pageskeleton.request.f;
import in.swiggy.koordinates.core.e;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u1 f50836a;
    public b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.discovery.pageskeleton.datamanager.b f50837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.analytics.newrelic.b f50838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.discovery.pageskeleton.datamanager.a f50839e;

    public final void a(int i2, boolean z, e eVar, d0 d0Var) {
        eVar.getClass();
        d0Var.getClass();
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.f50837c;
        if (bVar == null) {
            Intrinsics.l("pageSkeletonDataManager");
            throw null;
        }
        this.f50839e = ((c) bVar).c();
        if (!z || i2 <= 0) {
            return;
        }
        b bVar2 = this.b;
        if (bVar2 != null) {
            this.f50836a = i.o(new q(((f) bVar2).c(new in.swiggy.android.discovery.pageskeleton.request.c(eVar, SkeletonTrigger.BOTTOM_BAR_REFRESH, null, null), new in.swiggy.android.discovery.fragment.c(3)), new PageSkeletonApiHelper$callPageSkeletonAgain$1(this, i2, eVar, d0Var, null), 3), d0Var);
        } else {
            Intrinsics.l("skeletonRequester");
            throw null;
        }
    }
}
