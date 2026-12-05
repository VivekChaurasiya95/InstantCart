package androidx.navigationevent;

import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f11249a;
    public List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f11250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f11251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f11254g;

    public e(g gVar, boolean z, int i2) {
        gVar.getClass();
        this.f11249a = gVar;
        EmptyList emptyList = EmptyList.f87280a;
        this.b = emptyList;
        this.f11250c = emptyList;
        this.f11251d = k.f11272a;
        this.f11252e = z;
        this.f11253f = false;
    }

    public abstract void a();

    public abstract void b();

    public abstract void c(b bVar);

    public abstract void d(b bVar);

    public void e() {
    }

    public final void f() {
        c cVar = this.f11254g;
        if (cVar == null || !cVar.f11221e.h(this)) {
            return;
        }
        j jVar = cVar.f11219c;
        jVar.getClass();
        if (equals(jVar.f11264f)) {
            int i2 = jVar.f11265g;
            k kVar = k.f11272a;
            if (i2 == -1) {
                this.f11251d = kVar;
                a();
            } else if (i2 == 1) {
                this.f11251d = kVar;
                e();
            }
            jVar.f11264f = null;
            jVar.f11265g = 0;
            jVar.f11266h = null;
        }
        jVar.f11262d.remove(this);
        jVar.f11263e.remove(this);
        this.f11254g = null;
        jVar.b();
    }

    public final void g(boolean z) {
        j jVar;
        if (this.f11252e == z) {
            return;
        }
        this.f11252e = z;
        c cVar = this.f11254g;
        if (cVar == null || (jVar = cVar.f11219c) == null) {
            return;
        }
        jVar.b();
    }
}
