package in.swiggy.android.foodcart.fragments;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.widget.background.layout.compose.kit.m;
import in.swiggy.android.widget.compose.kit.a2;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.g1;
import in.swiggy.android.widget.compose.kit.m1;
import in.swiggy.android.widget.instamart.grid.viewModel.section.g;
import in.swiggy.android.widget.menu.filter.badge.compose.kit.MenuFilterChipKind;
import in.swiggy.android.widget.menu.filter.badge.compose.kit.j;
import in.swiggy.android.widget.menu.filter.badge.compose.kit.k;
import in.swiggy.android.widget.menu.filter.badge.compose.kit.l;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.q0;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51150a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i2) {
        this.f51150a = i2;
        this.b = obj;
    }

    private final Object b(Object obj, kotlin.coroutines.d dVar) throws JSONException {
        in.swiggy.dls.im.componentkit.croutons.cart.a aVar = (in.swiggy.dls.im.componentkit.croutons.cart.a) obj;
        in.swiggy.android.imCart.crouton.b bVar = ((in.swiggy.android.track.v4.viewmodels.crosssell.a) this.b).f67488i;
        bVar.getClass();
        bVar.x = aVar != null ? aVar.f83480a : null;
        bVar.y = aVar != null ? aVar.b : null;
        bVar.b(null);
        return Unit.f87273a;
    }

    private final Object c(Object obj, kotlin.coroutines.d dVar) {
        a2 a2Var = (a2) obj;
        in.swiggy.android.widget.background.layout.compose.factory.d dVar2 = (in.swiggy.android.widget.background.layout.compose.factory.d) this.b;
        if (a2Var instanceof g1) {
            String str = ((g1) a2Var).f69876a;
            in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar = dVar2.f68986a;
            q0 q0Var = dVar2.z;
            if (str.equals(bVar.a().t())) {
                dVar2.u = !dVar2.u;
                Object value = q0Var.getValue();
                value.getClass();
                m mVarN = m.n((m) value, dVar2.u ? dVar2.f68987c : dVar2.b, null, null, 4093);
                q0Var.getClass();
                q0Var.l(null, mVarN);
            }
        }
        return Unit.f87273a;
    }

    private final Object d(Object obj, kotlin.coroutines.d dVar) {
        Set set = (Set) obj;
        ArrayList<in.swiggy.android.widget.instamart.item.grid.viewModel.reels.d> arrayList = ((g) this.b).n;
        if (set.isEmpty() || arrayList.isEmpty()) {
            return Unit.f87273a;
        }
        for (in.swiggy.android.widget.instamart.item.grid.viewModel.reels.d dVar2 : arrayList) {
            dVar2.getClass();
            if (!set.isEmpty()) {
                in.swiggy.android.tejas.im.reels.models.c cVarD = dVar2.f74298a.d();
                if (!Intrinsics.e(cVarD.f(), Boolean.TRUE)) {
                    String strD = cVarD.d();
                    String str = null;
                    if (strD == null || StringsKt.T(strD)) {
                        strD = null;
                    }
                    String strB = cVarD.b();
                    if (strB != null && !StringsKt.T(strB)) {
                        str = strB;
                    }
                    if ((strD != null && set.contains(strD)) || (str != null && set.contains(str))) {
                        in.swiggy.android.tejas.im.analytics.a aVarA = in.swiggy.android.tejas.im.analytics.a.a(dVar2.f74298a, in.swiggy.android.tejas.im.reels.models.c.a(cVarD));
                        dVar2.f74298a = aVarA;
                        in.swiggy.android.discovery.b.y(dVar2.B, Integer.valueOf(in.swiggy.android.widget.instamart.item.grid.viewModel.reels.d.Q0(aVarA.d())));
                        in.swiggy.android.discovery.b.y(dVar2.C, dVar2.K0(aVarA.d().e()));
                        ObservableBoolean observableBoolean = dVar2.A;
                        String strB2 = aVarA.d().b();
                        in.swiggy.android.discovery.b.x(observableBoolean, !(strB2 == null || StringsKt.T(strB2)));
                    }
                }
            }
        }
        return Unit.f87273a;
    }

    private final Object f(Object obj, kotlin.coroutines.d dVar) {
        a2 a2Var = (a2) obj;
        if (a2Var instanceof m1) {
            in.swiggy.android.widget.menu.filter.badge.compose.factory.b bVar = (in.swiggy.android.widget.menu.filter.badge.compose.factory.b) this.b;
            Set<String> set = ((m1) a2Var).f69936a;
            q0 q0Var = bVar.s;
            Object value = q0Var.getValue();
            k kVar = value instanceof k ? (k) value : null;
            if (kVar != null) {
                j jVar = kVar.f75267f;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (String str : set) {
                    Locale locale = Locale.getDefault();
                    locale.getClass();
                    String upperCase = str.toUpperCase(locale);
                    upperCase.getClass();
                    linkedHashSet.add(upperCase);
                }
                List<l> list = jVar.f75262f;
                ArrayList arrayList = new ArrayList(b0.q(list, 10));
                for (l lVarA : list) {
                    if (lVarA.f75274g != MenuFilterChipKind.PURE_VEG) {
                        String str2 = lVarA.f75269a;
                        Locale locale2 = Locale.getDefault();
                        locale2.getClass();
                        String upperCase2 = str2.toUpperCase(locale2);
                        upperCase2.getClass();
                        lVarA = l.a(lVarA, null, linkedHashSet.contains(upperCase2), 119);
                    }
                    arrayList.add(lVarA);
                }
                if (!arrayList.equals(jVar.f75262f)) {
                    q0Var.l(null, k.n(kVar, j.a(jVar, arrayList, null, 95)));
                }
            }
        }
        return Unit.f87273a;
    }

    private final Object g(Object obj, kotlin.coroutines.d dVar) {
        ((q0) this.b).k((c2) obj);
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:217:0x0498  */
    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r13v5 java.lang.Object, still in use, count: 2, list:
          (r13v5 java.lang.Object) from 0x0896: PHI (r13 I:??) = (r13v2 java.lang.Object), (r13v5 java.lang.Object) binds: [B:374:0x0895, B:505:0x0896] A[DONT_GENERATE, DONT_INLINE]
          (r13v5 java.lang.Object) from 0x0888: CHECK_CAST (in.swiggy.android.instamart_base.product.MediaItem) (r13v5 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // kotlinx.coroutines.flow.h
    public final java.lang.Object emit(java.lang.Object r25, kotlin.coroutines.d r26) {
        /*
            Method dump skipped, instruction units count: 2784
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.foodcart.fragments.d.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
    }
}
