package in.swiggy.android.imCart;

import android.content.SharedPreferences;
import in.swiggy.android.imCart.models.discount.BxGyOfferStatus;
import in.swiggy.android.instamart_base.product.Cta;
import in.swiggy.android.instamart_base.product.OfferCallout;
import in.swiggy.android.instamart_base.product.OfferCalloutType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes6.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f52458a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.concurrent.futures.q f52459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f52460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i0 f52461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.flow.q0 f52462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.flow.q0 f52463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.flow.q0 f52464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.flow.q0 f52465i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Set f52466j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final kotlinx.coroutines.flow.p0 f52467k;

    public u(y yVar, SharedPreferences sharedPreferences) {
        yVar.getClass();
        sharedPreferences.getClass();
        this.f52458a = yVar;
        this.b = sharedPreferences;
        w1 w1VarD = kotlinx.coroutines.n.d();
        in.swiggy.android.commons.utils.s.h1.getClass();
        com.moengage.core.internal.initialisation.i iVar = in.swiggy.android.commons.utils.r.b;
        Object obj = iVar.f24149a;
        if (obj == null) {
            obj = in.swiggy.android.commons.utils.e.f31961a;
            iVar.f24149a = obj;
        }
        androidx.concurrent.futures.q qVarA = kotlinx.coroutines.n.a(kotlin.coroutines.g.c(w1VarD, ((in.swiggy.android.commons.utils.s) obj).getDefault()));
        this.f52459c = qVarA;
        this.f52460d = new Object();
        EmptySet emptySet = EmptySet.f87282a;
        kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(emptySet);
        this.f52462f = q0VarA;
        this.f52463g = q0VarA;
        kotlinx.coroutines.flow.q0 q0VarA2 = kotlinx.coroutines.flow.i.a(kotlin.collections.p0.c());
        this.f52464h = q0VarA2;
        this.f52465i = q0VarA2;
        this.f52466j = emptySet;
        this.f52467k = yVar.b();
        kotlinx.coroutines.n.w(qVarA, null, null, new DefaultBxGyStateHandler$1(this, null), 3);
        kotlinx.coroutines.n.w(qVarA, null, null, new DefaultBxGyStateHandler$2(this, null), 3);
        kotlinx.coroutines.n.w(qVarA, null, null, new DefaultBxGyStateHandler$3(this, null), 3);
    }

    public static Set d(e0 e0Var) {
        List list;
        c0 c0Var = e0Var instanceof c0 ? (c0) e0Var : null;
        if (c0Var == null || (list = c0Var.f52017a.b) == null) {
            return EmptySet.f87282a;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            in.swiggy.android.imCart.data.l lVar = (in.swiggy.android.imCart.data.l) obj;
            if (lVar.f52275d && Intrinsics.e(lVar.o, "BxGy")) {
                arrayList.add(obj);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String spinId = ((in.swiggy.android.imCart.data.l) it.next()).f52274c.getSpinId();
            if (spinId != null) {
                linkedHashSet.add(spinId);
            }
        }
        return linkedHashSet;
    }

    public final boolean a(String str, String str2, boolean z) {
        str2.getClass();
        h hVar = new h(str, str2);
        synchronized (this.f52460d) {
            i iVar = (i) ((Map) this.f52464h.getValue()).get(hVar);
            if (iVar != null && iVar.f52369a == z) {
                return false;
            }
            Map map = (Map) this.f52464h.getValue();
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    h hVar2 = (h) entry.getKey();
                    i iVar2 = (i) entry.getValue();
                    if (hVar2.f52338a.equals(str) && !hVar2.equals(hVar)) {
                        iVar2.getClass();
                        return false;
                    }
                }
            }
            boolean zContains = iVar != null ? iVar.b : d((e0) this.f52458a.F().getValue()).contains(str2);
            kotlinx.coroutines.flow.q0 q0Var = this.f52464h;
            q0Var.k(kotlin.collections.p0.l((Map) q0Var.getValue(), new Pair(hVar, new i(z, zContains))));
            return true;
        }
    }

    public final void b(String str, in.swiggy.android.imCart.operations.i iVar) {
        if (iVar instanceof in.swiggy.android.imCart.operations.d) {
            Set<String> setKeySet = this.b.getAll().keySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setKeySet) {
                String str2 = (String) obj;
                str2.getClass();
                if (kotlin.text.x.x(str2, "bxgy_navigated_", false)) {
                    arrayList.add(obj);
                }
            }
            h(arrayList);
        }
        synchronized (this.f52460d) {
            try {
                i0 i0Var = this.f52461e;
                if (i0Var == null) {
                    return;
                }
                if (iVar instanceof in.swiggy.android.imCart.operations.d) {
                    this.f52461e = null;
                } else if ((iVar instanceof in.swiggy.android.imCart.operations.e) && Intrinsics.e(i0Var.f52370a.b, ((in.swiggy.android.imCart.operations.e) iVar).f52418c) && (str == null || i0Var.f52370a.f52392a.equals(str))) {
                    this.f52461e = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(String str, OfferCallout offerCallout, Function2 function2) {
        Cta cta;
        str.getClass();
        if (offerCallout == null || offerCallout.getType() != OfferCalloutType.OFFER_CALLOUT_TYPE_BXGY) {
            offerCallout = null;
        }
        String offerId = offerCallout != null ? offerCallout.getOfferId() : null;
        String link = (offerCallout == null || (cta = offerCallout.getCta()) == null) ? null : cta.getLink();
        if (offerCallout == null || offerId == null || link == null) {
            f(null);
        } else {
            f(new in.swiggy.android.imCart.models.a(offerId, str, link, new in.swiggy.android.feature.collection.compose.b(17, function2, offerCallout, link)));
        }
    }

    public final void f(in.swiggy.android.imCart.models.a aVar) {
        in.swiggy.android.imCart.models.discount.a aVar2;
        synchronized (this.f52460d) {
            if (aVar != null) {
                try {
                    String str = aVar.f52392a;
                    String str2 = aVar.b;
                    str2.getClass();
                    if (!this.b.getBoolean("bxgy_navigated_" + str + ":" + str2, false)) {
                        Map map = (Map) this.f52467k.getValue();
                        if (((map == null || (aVar2 = (in.swiggy.android.imCart.models.discount.a) map.get(aVar.f52392a)) == null) ? null : aVar2.f52396a) == BxGyOfferStatus.CLAIMED) {
                            this.f52461e = null;
                            return;
                        } else {
                            this.f52461e = new i0(aVar);
                            kotlinx.coroutines.n.w(this.f52459c, null, null, new DefaultBxGyStateHandler$onItemAdded$2(this, null), 3);
                            return;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f52461e = null;
        }
    }

    public final Object g(Map map, kotlin.coroutines.d dVar) throws Throwable {
        in.swiggy.android.commons.utils.s.h1.getClass();
        com.moengage.core.internal.initialisation.i iVar = in.swiggy.android.commons.utils.r.b;
        Object obj = iVar.f24149a;
        if (obj == null) {
            obj = in.swiggy.android.commons.utils.e.f31961a;
            iVar.f24149a = obj;
        }
        Object objD = kotlinx.coroutines.n.D(((in.swiggy.android.commons.utils.s) obj).w2(), new DefaultBxGyStateHandler$processPendingNavigation$2(this, map, null), dVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }

    public final void h(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.b.edit();
        editorEdit.getClass();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            editorEdit.remove((String) it.next());
        }
        editorEdit.apply();
    }

    public final void i(String str) {
        Set<String> setKeySet = this.b.getAll().keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            String str2 = (String) obj;
            str2.getClass();
            if (kotlin.text.x.x(str2, "bxgy_navigated_", false)) {
                if (kotlin.text.x.p(str2, ":" + str, false)) {
                    arrayList.add(obj);
                }
            }
        }
        h(arrayList);
    }
}
