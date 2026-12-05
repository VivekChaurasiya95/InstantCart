package androidx.compose.material.ripple;

import androidx.compose.animation.core.a0;
import androidx.compose.animation.core.w1;
import androidx.compose.foundation.interaction.i;
import androidx.compose.foundation.interaction.j;
import androidx.compose.foundation.interaction.k;
import androidx.compose.foundation.interaction.p;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f5959a;
    public final /* synthetic */ d0 b;

    public g(a aVar, d0 d0Var) {
        this.f5959a = aVar;
        this.b = d0Var;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        float f2;
        k kVar = (k) obj;
        boolean z = kVar instanceof p;
        a aVar = this.f5959a;
        if (!z) {
            androidx.browser.customtabs.d dVar2 = aVar.t;
            if (dVar2 == null) {
                dVar2 = new androidx.browser.customtabs.d(aVar.p, aVar.s);
                androidx.compose.ui.node.k.f(aVar);
                aVar.t = dVar2;
            }
            ArrayList arrayList = (ArrayList) dVar2.f898e;
            if (kVar instanceof i) {
                arrayList.add(kVar);
            } else if (kVar instanceof j) {
                arrayList.remove(((j) kVar).f3507a);
            } else if (kVar instanceof androidx.compose.foundation.interaction.f) {
                arrayList.add(kVar);
            } else if (kVar instanceof androidx.compose.foundation.interaction.g) {
                arrayList.remove(((androidx.compose.foundation.interaction.g) kVar).f3506a);
            } else if (kVar instanceof androidx.compose.foundation.interaction.b) {
                arrayList.add(kVar);
            } else if (kVar instanceof androidx.compose.foundation.interaction.c) {
                arrayList.remove(((androidx.compose.foundation.interaction.c) kVar).f3503a);
            } else if (kVar instanceof androidx.compose.foundation.interaction.a) {
                arrayList.remove(((androidx.compose.foundation.interaction.a) kVar).f3502a);
            }
            k kVar2 = (k) CollectionsKt.d0(arrayList);
            if (!Intrinsics.e((k) dVar2.f899f, kVar2)) {
                d0 d0Var = this.b;
                if (kVar2 != null) {
                    b bVar = (b) ((Function0) dVar2.f896c).invoke();
                    boolean z2 = kVar2 instanceof i;
                    if (z2) {
                        f2 = bVar.f5945c;
                    } else if (kVar2 instanceof androidx.compose.foundation.interaction.f) {
                        f2 = bVar.b;
                    } else {
                        f2 = kVar2 instanceof androidx.compose.foundation.interaction.b ? bVar.f5944a : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    w1 w1Var = f.f5958a;
                    if (!z2 && ((kVar2 instanceof androidx.compose.foundation.interaction.f) || (kVar2 instanceof androidx.compose.foundation.interaction.b))) {
                        w1Var = new w1(45, a0.f2464d, 2);
                    }
                    n.w(d0Var, null, null, new StateLayer$handleInteraction$1(dVar2, f2, w1Var, null), 3);
                } else {
                    k kVar3 = (k) dVar2.f899f;
                    w1 w1Var2 = f.f5958a;
                    if (!(kVar3 instanceof i) && !(kVar3 instanceof androidx.compose.foundation.interaction.f) && (kVar3 instanceof androidx.compose.foundation.interaction.b)) {
                        w1Var2 = new w1(150, a0.f2464d, 2);
                    }
                    n.w(d0Var, null, null, new StateLayer$handleInteraction$2(dVar2, w1Var2, null), 3);
                }
                dVar2.f899f = kVar2;
            }
        } else if (aVar.w) {
            aVar.a1((p) kVar);
        } else {
            aVar.x.a(kVar);
        }
        return Unit.f87273a;
    }
}
