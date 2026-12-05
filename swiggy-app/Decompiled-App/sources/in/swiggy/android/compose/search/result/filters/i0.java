package in.swiggy.android.compose.search.result.filters;

import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.web.utility.c f36740a;
    public final androidx.camera.core.imagecapture.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f36741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f36742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.flow.q0 f36743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e0 f36744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h0 f36745g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.flow.q0 f36746h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e0 f36747i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final kotlinx.coroutines.flow.q0 f36748j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e0 f36749k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f36750l;

    public i0(h0 h0Var, in.swiggy.android.web.utility.c cVar, androidx.camera.core.imagecapture.k kVar, Map map, boolean z) {
        map.getClass();
        this.f36740a = cVar;
        this.b = kVar;
        this.f36741c = map;
        this.f36742d = z;
        kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.discovery.facets.compose.kit.i());
        this.f36743e = q0VarA;
        this.f36744f = kotlinx.coroutines.flow.i.d(q0VarA);
        this.f36745g = h0Var;
        kotlinx.coroutines.flow.q0 q0VarA2 = kotlinx.coroutines.flow.i.a(e(h0Var));
        this.f36746h = q0VarA2;
        this.f36747i = kotlinx.coroutines.flow.i.d(q0VarA2);
        kotlinx.coroutines.flow.q0 q0VarA3 = kotlinx.coroutines.flow.i.a(null);
        this.f36748j = q0VarA3;
        this.f36749k = kotlinx.coroutines.flow.i.d(q0VarA3);
    }

    public final void a() {
        kotlinx.coroutines.flow.q0 q0Var = this.f36748j;
        c cVar = (c) q0Var.getValue();
        if (cVar != null) {
            cVar.close();
        }
        q0Var.k(null);
    }

    public final void b() {
        c cVar = (c) this.f36748j.getValue();
        if (cVar != null) {
            cVar.e();
        }
        d(h0.a((h0) this.f36746h.getValue(), null, null, null, null, null, null, null, false, 767));
    }

    public final void c() {
        h0 h0VarE = e(this.f36745g);
        kotlinx.coroutines.flow.q0 q0Var = this.f36746h;
        q0Var.getClass();
        q0Var.l(null, h0VarE);
        this.f36750l = null;
        c cVar = (c) this.f36748j.getValue();
        if (cVar == null || cVar.f36692m) {
            return;
        }
        cVar.e();
        List list = cVar.f36682c;
        cVar.f36690k = list;
        in.swiggy.android.commonapp.search.compose.result.filters.h hVar = cVar.b;
        if (hVar != null) {
            hVar.d(list);
        }
        kotlinx.coroutines.flow.q0 q0Var2 = cVar.q;
        d dVar = new d();
        q0Var2.getClass();
        q0Var2.l(null, dVar);
    }

    public final void d(h0 h0Var) {
        h0 h0VarE = e(h0Var);
        kotlinx.coroutines.flow.q0 q0Var = this.f36746h;
        q0Var.getClass();
        q0Var.l(null, h0VarE);
    }

    public final h0 e(h0 h0Var) {
        in.swiggy.android.widget.discovery.facets.compose.kit.l lVar = h0Var.f36726a;
        in.swiggy.android.widget.discovery.facets.compose.kit.k kVar = lVar.f70692e;
        return h0.a(h0Var, in.swiggy.android.widget.discovery.facets.compose.kit.l.n(lVar, null, kVar != null ? in.swiggy.android.widget.discovery.facets.compose.kit.k.a(kVar, null, this.f36744f, 111) : null, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU), null, null, null, null, null, null, false, 1022);
    }
}
