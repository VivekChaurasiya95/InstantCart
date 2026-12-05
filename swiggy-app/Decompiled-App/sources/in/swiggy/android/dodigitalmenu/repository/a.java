package in.swiggy.android.dodigitalmenu.repository;

import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.dodigitalmenu.api.b;
import in.swiggy.android.dodigitalmenu.transformers.e;
import in.swiggy.android.dodigitalmenu.transformers.f;
import in.swiggy.android.tejas.api.c;
import in.swiggy.android.tejas.r;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f46044a;
    public final in.swiggy.android.commons.utils.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f46045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f46046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.transformers.b f46047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.transformers.c f46048f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.transformers.b f46049g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.transformers.c f46050h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f f46051i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.transformers.c f46052j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f f46053k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.transformers.c f46054l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final f f46055m;
    public final in.swiggy.android.dodigitalmenu.transformers.c n;
    public final f o;
    public final in.swiggy.android.dodigitalmenu.transformers.c p;
    public final f q;
    public final in.swiggy.android.dodigitalmenu.transformers.c r;
    public final in.swiggy.koordinates.compass.core.b s;

    public a(b bVar, in.swiggy.android.commons.utils.a aVar, c cVar, e eVar, in.swiggy.android.dodigitalmenu.transformers.b bVar2, in.swiggy.android.dodigitalmenu.transformers.c cVar2, in.swiggy.android.dodigitalmenu.transformers.b bVar3, in.swiggy.android.dodigitalmenu.transformers.c cVar3, f fVar, in.swiggy.android.dodigitalmenu.transformers.c cVar4, f fVar2, in.swiggy.android.dodigitalmenu.transformers.c cVar5, f fVar3, in.swiggy.android.dodigitalmenu.transformers.c cVar6, f fVar4, in.swiggy.android.dodigitalmenu.transformers.c cVar7, f fVar5, in.swiggy.android.dodigitalmenu.transformers.c cVar8, in.swiggy.koordinates.compass.core.b bVar4) {
        aVar.getClass();
        cVar.getClass();
        bVar4.getClass();
        this.f46044a = bVar;
        this.b = aVar;
        this.f46045c = cVar;
        this.f46046d = eVar;
        this.f46047e = bVar2;
        this.f46048f = cVar2;
        this.f46049g = bVar3;
        this.f46050h = cVar3;
        this.f46051i = fVar;
        this.f46052j = cVar4;
        this.f46053k = fVar2;
        this.f46054l = cVar5;
        this.f46055m = fVar3;
        this.n = cVar6;
        this.o = fVar4;
        this.p = cVar7;
        this.q = fVar5;
        this.r = cVar8;
        this.s = bVar4;
    }

    public final n a(Boolean bool, String str, String str2) {
        str.getClass();
        str2.getClass();
        boolean zG = ((d) this.b).g();
        b bVar = this.f46044a;
        return r.d(r.INSTANCE, zG ? bVar.l(str, str, str2, bool) : bVar.c(str, str, str2, bool), this.f46045c, this.f46047e, this.f46046d, this.f46048f, null, 66);
    }
}
