package com.swiggy.android.dw.schema.mutator.property;

import androidx.work.impl.model.p;
import com.airbnb.lottie.network.f;
import com.swiggy.android.dw.schema.model.v2.a1;
import com.swiggy.android.dw.schema.model.v2.b0;
import com.swiggy.android.dw.schema.model.v2.e0;
import com.swiggy.android.dw.schema.model.v2.g1;
import com.swiggy.android.dw.schema.model.v2.h0;
import com.swiggy.android.dw.schema.model.v2.i;
import com.swiggy.android.dw.schema.model.v2.k0;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.model.v2.o;
import com.swiggy.android.dw.schema.model.v2.r;
import com.swiggy.android.dw.schema.model.v2.t0;
import com.swiggy.android.dw.schema.model.v2.w0;
import in.swiggy.android.mndutils.m;
import in.swiggy.android.mndutils.n;
import in.swiggy.android.web.intentChooser.b;
import in.swiggy.android.widget.compact.item.compose.factory.j;
import io.ktor.client.plugins.api.c;
import java.util.LinkedHashMap;
import org.jose4j.jwa.e;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f26127a;

    public a(LinkedHashMap linkedHashMap) {
        this.f26127a = linkedHashMap;
    }

    public final com.swiggy.android.dw.schema.mutator.a a(m1 m1Var) {
        m1Var.getClass();
        boolean z = m1Var instanceof o;
        LinkedHashMap linkedHashMap = this.f26127a;
        if (z) {
            o oVar = (o) m1Var;
            Object obj = linkedHashMap.get(oVar.b);
            return new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(oVar, obj instanceof o ? (o) obj : null);
        }
        if (m1Var instanceof w0) {
            w0 w0Var = (w0) m1Var;
            Object obj2 = linkedHashMap.get(w0Var.b);
            return new in.swiggy.android.web.intentChooser.a(w0Var, obj2 instanceof w0 ? (w0) obj2 : null);
        }
        if (m1Var instanceof r) {
            r rVar = (r) m1Var;
            Object obj3 = linkedHashMap.get(rVar.b);
            r rVar2 = obj3 instanceof r ? (r) obj3 : null;
            rVar.getClass();
            in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
            aVar.f73254a = rVar;
            aVar.b = rVar2;
            return aVar;
        }
        if (m1Var instanceof h0) {
            h0 h0Var = (h0) m1Var;
            Object obj4 = linkedHashMap.get(h0Var.b);
            return new m(h0Var, obj4 instanceof h0 ? (h0) obj4 : null);
        }
        if (m1Var instanceof a1) {
            a1 a1Var = (a1) m1Var;
            Object obj5 = linkedHashMap.get(a1Var.b);
            return new b(a1Var, obj5 instanceof a1 ? (a1) obj5 : null);
        }
        if (m1Var instanceof g1) {
            g1 g1Var = (g1) m1Var;
            Object obj6 = linkedHashMap.get(g1Var.b);
            return new j(g1Var, obj6 instanceof g1 ? (g1) obj6 : null);
        }
        if (m1Var instanceof b0) {
            b0 b0Var = (b0) m1Var;
            Object obj7 = linkedHashMap.get(b0Var.b);
            return new f(b0Var, obj7 instanceof b0 ? (b0) obj7 : null);
        }
        if (m1Var instanceof e0) {
            e0 e0Var = (e0) m1Var;
            Object obj8 = linkedHashMap.get(e0Var.b);
            e0 e0Var2 = obj8 instanceof e0 ? (e0) obj8 : null;
            e0Var.getClass();
            com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
            bVar.f23455a = e0Var;
            bVar.b = e0Var2;
            return bVar;
        }
        if (m1Var instanceof k0) {
            k0 k0Var = (k0) m1Var;
            Object obj9 = linkedHashMap.get(k0Var.b);
            return new n(k0Var, obj9 instanceof k0 ? (k0) obj9 : null);
        }
        if (m1Var instanceof i) {
            i iVar = (i) m1Var;
            Object obj10 = linkedHashMap.get(iVar.f26043c);
            return new c(iVar, obj10 instanceof i ? (i) obj10 : null, new PropertyMutatorMapperImpl$getMutator$1(1, this, a.class, "mutateChild", "mutateChild(Lcom/swiggy/android/dw/schema/model/v2/ViewDataModel;)Lcom/swiggy/android/dw/schema/model/v2/ViewDataModel;", 0));
        }
        if (!(m1Var instanceof t0)) {
            p.j();
            return null;
        }
        t0 t0Var = (t0) m1Var;
        Object obj11 = linkedHashMap.get(t0Var.f26112c);
        return new e(t0Var, obj11 instanceof t0 ? (t0) obj11 : null, new PropertyMutatorMapperImpl$getMutator$2(1, this, a.class, "mutateChild", "mutateChild(Lcom/swiggy/android/dw/schema/model/v2/ViewDataModel;)Lcom/swiggy/android/dw/schema/model/v2/ViewDataModel;", 0));
    }
}
