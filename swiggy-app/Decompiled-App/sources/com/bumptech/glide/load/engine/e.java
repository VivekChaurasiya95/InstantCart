package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e implements h, com.bumptech.glide.load.data.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f15206a;
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f15207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15208d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.bumptech.glide.load.d f15209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f15210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile com.bumptech.glide.load.model.u f15212h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public File f15213i;

    public e(List list, i iVar, g gVar) {
        this.f15206a = list;
        this.b = iVar;
        this.f15207c = gVar;
    }

    @Override // com.bumptech.glide.load.data.c
    public final void b(Exception exc) {
        this.f15207c.a(this.f15209e, exc, this.f15212h.f15380c, DataSource.DATA_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.h
    public final boolean c() {
        while (true) {
            List list = this.f15210f;
            boolean z = false;
            if (list != null && this.f15211g < list.size()) {
                this.f15212h = null;
                while (!z && this.f15211g < this.f15210f.size()) {
                    List list2 = this.f15210f;
                    int i2 = this.f15211g;
                    this.f15211g = i2 + 1;
                    com.bumptech.glide.load.model.v vVar = (com.bumptech.glide.load.model.v) list2.get(i2);
                    File file = this.f15213i;
                    i iVar = this.b;
                    this.f15212h = vVar.b(file, iVar.f15238e, iVar.f15239f, iVar.f15242i);
                    if (this.f15212h != null && this.b.c(this.f15212h.f15380c.a()) != null) {
                        this.f15212h.f15380c.e(this.b.o, this);
                        z = true;
                    }
                }
                return z;
            }
            int i3 = this.f15208d + 1;
            this.f15208d = i3;
            if (i3 >= this.f15206a.size()) {
                return false;
            }
            com.bumptech.glide.load.d dVar = (com.bumptech.glide.load.d) this.f15206a.get(this.f15208d);
            i iVar2 = this.b;
            File fileL = iVar2.f15241h.a().l(new f(dVar, iVar2.n));
            this.f15213i = fileL;
            if (fileL != null) {
                this.f15209e = dVar;
                this.f15210f = this.b.f15236c.a().f(fileL);
                this.f15211g = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.engine.h
    public final void cancel() {
        com.bumptech.glide.load.model.u uVar = this.f15212h;
        if (uVar != null) {
            uVar.f15380c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.c
    public final void f(Object obj) {
        this.f15207c.d(this.f15209e, obj, this.f15212h.f15380c, DataSource.DATA_DISK_CACHE, this.f15209e);
    }
}
