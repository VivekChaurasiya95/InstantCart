package com.bumptech.glide.load.model;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class z implements com.bumptech.glide.load.data.d, com.bumptech.glide.load.data.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f15383a;
    public final androidx.core.util.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Priority f15385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.bumptech.glide.load.data.c f15386e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f15387f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15388g;

    public z(ArrayList arrayList, androidx.core.util.c cVar) {
        this.b = cVar;
        if (arrayList.isEmpty()) {
            com.google.gson.internal.c.t("Must not be empty.");
            throw null;
        }
        this.f15383a = arrayList;
        this.f15384c = 0;
    }

    @Override // com.bumptech.glide.load.data.d
    public final Class a() {
        return ((com.bumptech.glide.load.data.d) this.f15383a.get(0)).a();
    }

    @Override // com.bumptech.glide.load.data.c
    public final void b(Exception exc) {
        List list = this.f15387f;
        com.bumptech.glide.e.h(list, "Argument must not be null");
        list.add(exc);
        g();
    }

    @Override // com.bumptech.glide.load.data.d
    public final void c() {
        List list = this.f15387f;
        if (list != null) {
            this.b.a(list);
        }
        this.f15387f = null;
        Iterator it = this.f15383a.iterator();
        while (it.hasNext()) {
            ((com.bumptech.glide.load.data.d) it.next()).c();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
        this.f15388g = true;
        Iterator it = this.f15383a.iterator();
        while (it.hasNext()) {
            ((com.bumptech.glide.load.data.d) it.next()).cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final DataSource d() {
        return ((com.bumptech.glide.load.data.d) this.f15383a.get(0)).d();
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(Priority priority, com.bumptech.glide.load.data.c cVar) {
        this.f15385d = priority;
        this.f15386e = cVar;
        this.f15387f = (List) this.b.acquire();
        ((com.bumptech.glide.load.data.d) this.f15383a.get(this.f15384c)).e(priority, this);
        if (this.f15388g) {
            cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.c
    public final void f(Object obj) {
        if (obj != null) {
            this.f15386e.f(obj);
        } else {
            g();
        }
    }

    public final void g() {
        if (this.f15388g) {
            return;
        }
        if (this.f15384c < this.f15383a.size() - 1) {
            this.f15384c++;
            e(this.f15385d, this.f15386e);
        } else {
            com.bumptech.glide.e.g(this.f15387f);
            this.f15386e.b(new GlideException("Fetch failed", new ArrayList(this.f15387f)));
        }
    }
}
