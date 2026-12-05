package in.swiggy.android.instamart.discovery.landing.compose.screen;

import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.couponless_offers_kit.data.discount.CouponLessCroutonData;
import in.swiggy.android.dagger.j9;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes6.dex */
public final class c1 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53642a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f53643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f53644d;

    public c1(FragmentManager fragmentManager, g2 g2Var, j9 j9Var) {
        this.f53642a = 2;
        this.f53643c = fragmentManager;
        this.b = g2Var;
        this.f53644d = j9Var;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0080  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0099, code lost:
    
        if (androidx.compose.foundation.gestures.d0.j(r0, -r8, r1) == r2) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(in.swiggy.android.widget.compose.kit.h0 h0Var, kotlin.coroutines.d dVar) {
        InstamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1$1$emit$1 instamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1$1$emit$1;
        int i2;
        float f2;
        androidx.compose.foundation.lazy.grid.y yVar = (androidx.compose.foundation.lazy.grid.y) this.b;
        if (dVar instanceof InstamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1$1$emit$1) {
            instamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1$1$emit$1 = (InstamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1$1$emit$1) dVar;
            int i3 = instamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1$1$emit$1.f53599d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                instamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1$1$emit$1.f53599d = i3 - Integer.MIN_VALUE;
            } else {
                instamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1$1$emit$1 = new InstamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1$1$emit$1(this, dVar);
            }
        } else {
            instamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1$1$emit$1 = new InstamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1$1$emit$1(this, dVar);
        }
        Object obj = instamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1$1$emit$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = instamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1$1$emit$1.f53599d;
        if (i4 != 0) {
            if (i4 == 1) {
                i2 = instamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1$1$emit$1.f53597a;
                kotlin.l.b(obj);
            } else {
                if (i4 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) this.f53644d;
        Lazy lazy = t1.f53896a;
        Iterator it = ((List) h1Var.getValue()).iterator();
        int i5 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (((in.swiggy.android.widget.compose.kit.h0) it.next()) == h0Var) {
                i2 = i5;
                break;
            }
            i5++;
        }
        if (i2 < 0) {
            return Unit.f87273a;
        }
        instamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1$1$emit$1.f53597a = i2;
        instamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1$1$emit$1.f53599d = 1;
        androidx.work.impl.model.e eVar = androidx.compose.foundation.lazy.grid.y.w;
        if (yVar.j(i2, 0, instamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1$1$emit$1) != coroutineSingletons) {
        }
        return coroutineSingletons;
        c0 c0Var = (c0) this.f53643c;
        androidx.compose.ui.geometry.c cVar = c0Var.b;
        if (cVar == null) {
            f2 = 0.0f;
        } else {
            f2 = c0Var.f53640c - cVar.b;
            if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f2 = 0.0f;
            }
        }
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return Unit.f87273a;
        }
        instamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1$1$emit$1.f53597a = i2;
        instamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1$1$emit$1.f53599d = 2;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f53642a;
        Object obj2 = this.f53644d;
        Object obj3 = this.b;
        Object obj4 = this.f53643c;
        switch (i2) {
            case 0:
                if (((in.swiggy.android.apputils.network.d) obj) instanceof in.swiggy.android.apputils.network.a) {
                    g2 g2Var = (g2) obj3;
                    e1 e1Var = (e1) obj4;
                    in.swiggy.android.searchresults.f fVar = e1Var.f53670e;
                    in.swiggy.android.analytics.interfaces.a aVar = e1Var.f53672g;
                    InstamartDiscoveryLandingNavEntry$Content$13$1$1$1$1 instamartDiscoveryLandingNavEntry$Content$13$1$1$1$1 = new InstamartDiscoveryLandingNavEntry$Content$13$1$1$1$1(0, (AtomicBoolean) obj2, AtomicBoolean.class, "get", "get()Z", 0);
                    fVar.getClass();
                    aVar.getClass();
                    if (g2Var.E && (g2Var.U.getValue() instanceof u1)) {
                        g2Var.E = false;
                        fVar.a(new b2(0, instamartDiscoveryLandingNavEntry$Content$13$1$1$1$1, g2Var), aVar, g2Var.f53716d.f33945h, ViewModelKt.getViewModelScope(g2Var), false);
                    }
                }
                return Unit.f87273a;
            case 1:
                return b((in.swiggy.android.widget.compose.kit.h0) obj, dVar);
            default:
                CouponLessCroutonData couponLessCroutonData = (CouponLessCroutonData) ((in.swiggy.android.commons.utils.l) obj).a();
                if (couponLessCroutonData == null) {
                    return Unit.f87273a;
                }
                in.swiggy.android.widget.clustercard.di.a.w((FragmentManager) obj4, couponLessCroutonData, ((g2) obj3).f53716d.f33945h, (j9) obj2);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ c1(int i2, Object obj, Object obj2, Object obj3) {
        this.f53642a = i2;
        this.b = obj;
        this.f53643c = obj2;
        this.f53644d = obj3;
    }
}
