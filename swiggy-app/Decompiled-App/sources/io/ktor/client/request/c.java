package io.ktor.client.request;

import io.ktor.http.n;
import io.ktor.http.r;
import io.ktor.http.y;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f86048a = new y();
    public r b = r.b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f86049c = new n(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f86050d = io.ktor.client.utils.b.f86103a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public w1 f86051e = kotlinx.coroutines.n.d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.ktor.util.e f86052f = new io.ktor.util.e();

    public final void a(io.ktor.util.reflect.a aVar) {
        io.ktor.util.e eVar = this.f86052f;
        if (aVar != null) {
            eVar.e(g.f86069a, aVar);
            return;
        }
        io.ktor.util.a aVar2 = g.f86069a;
        eVar.getClass();
        aVar2.getClass();
        eVar.c().remove(aVar2);
    }

    public final void b(c cVar) {
        cVar.getClass();
        this.b = cVar.b;
        this.f86050d = cVar.f86050d;
        io.ktor.util.e eVar = cVar.f86052f;
        a((io.ktor.util.reflect.a) eVar.d(g.f86069a));
        y yVar = cVar.f86048a;
        y yVar2 = this.f86048a;
        yVar2.getClass();
        yVar.getClass();
        yVar2.f86234d = yVar.f86234d;
        String str = yVar.f86232a;
        str.getClass();
        yVar2.f86232a = str;
        yVar2.e(yVar.f86233c);
        List list = yVar.f86238h;
        list.getClass();
        yVar2.f86238h = list;
        yVar2.f86235e = yVar.f86235e;
        yVar2.f86236f = yVar.f86236f;
        n nVar = new n(1);
        in.swiggy.android.nux.fragments.b.q(nVar, yVar.f86239i);
        yVar2.f86239i = nVar;
        yVar2.f86240j = new in.swiggy.dls.do_component_kit.offerwidget.v3.d(nVar, 4);
        String str2 = yVar.f86237g;
        str2.getClass();
        yVar2.f86237g = str2;
        yVar2.b = yVar.b;
        List list2 = yVar2.f86238h;
        list2.getClass();
        yVar2.f86238h = list2;
        in.swiggy.android.nux.fragments.b.q(this.f86049c, cVar.f86049c);
        io.ktor.util.e eVar2 = this.f86052f;
        eVar2.getClass();
        for (io.ktor.util.a aVar : CollectionsKt.E0(eVar.c().keySet())) {
            aVar.getClass();
            eVar2.e(aVar, eVar.b(aVar));
        }
    }
}
