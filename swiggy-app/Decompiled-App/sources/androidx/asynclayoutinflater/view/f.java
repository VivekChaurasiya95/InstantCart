package androidx.asynclayoutinflater.view;

import android.content.Context;
import android.os.Handler;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f892a;
    public final Handler b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f893c;

    public f(Context context) {
        a aVar = new a(this, 0);
        this.f892a = new b(context);
        this.b = new Handler(aVar);
        this.f893c = d.f890c;
    }

    public final void a(int i2, ViewGroup viewGroup, e eVar) {
        d dVar = this.f893c;
        c cVar = (c) dVar.b.acquire();
        if (cVar == null) {
            cVar = new c();
        }
        cVar.f886a = this;
        cVar.f887c = i2;
        cVar.b = viewGroup;
        cVar.f889e = eVar;
        try {
            dVar.f891a.put(cVar);
        } catch (InterruptedException e2) {
            retrofit2.b.c("Failed to enqueue async inflate request", e2);
        }
    }
}
