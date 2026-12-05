package kotlinx.io;

import kotlin.collections.u;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f88446a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f88447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f88448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f88449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i f88450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i f88451g;

    public i() {
        this.f88446a = new byte[8192];
        this.f88449e = true;
        this.f88448d = null;
    }

    public final int a() {
        return this.f88446a.length - this.f88447c;
    }

    public final int b() {
        return this.f88447c - this.b;
    }

    public final byte c(int i2) {
        return this.f88446a[this.b + i2];
    }

    public final i d() {
        i iVar = this.f88450f;
        i iVar2 = this.f88451g;
        if (iVar2 != null) {
            iVar2.getClass();
            iVar2.f88450f = this.f88450f;
        }
        i iVar3 = this.f88450f;
        if (iVar3 != null) {
            iVar3.getClass();
            iVar3.f88451g = this.f88451g;
        }
        this.f88450f = null;
        this.f88451g = null;
        return iVar;
    }

    public final void e(i iVar) {
        iVar.getClass();
        iVar.f88451g = this;
        iVar.f88450f = this.f88450f;
        i iVar2 = this.f88450f;
        if (iVar2 != null) {
            iVar2.f88451g = iVar;
        }
        this.f88450f = iVar;
    }

    public final i f() {
        h hVar = this.f88448d;
        if (hVar == null) {
            i iVar = j.f88452a;
            hVar = new h();
            this.f88448d = hVar;
        }
        int i2 = this.b;
        int i3 = this.f88447c;
        h.b.incrementAndGet(hVar);
        return new i(this.f88446a, i2, i3, hVar);
    }

    public final void g(i iVar, int i2) {
        iVar.getClass();
        if (!iVar.f88449e) {
            defpackage.e.f("only owner can write");
            return;
        }
        if (iVar.f88447c + i2 > 8192) {
            h hVar = iVar.f88448d;
            if (hVar != null && hVar.f88445a > 0) {
                a.w();
                return;
            }
            int i3 = iVar.f88447c;
            int i4 = iVar.b;
            if ((i3 + i2) - i4 > 8192) {
                a.w();
                return;
            }
            byte[] bArr = iVar.f88446a;
            u.f(bArr, 0, i4, i3, bArr);
            iVar.f88447c -= iVar.b;
            iVar.b = 0;
        }
        byte[] bArr2 = this.f88446a;
        byte[] bArr3 = iVar.f88446a;
        int i5 = iVar.f88447c;
        int i6 = this.b;
        u.f(bArr2, i5, i6, i6 + i2, bArr3);
        iVar.f88447c += i2;
        this.b += i2;
    }

    public i(byte[] bArr, int i2, int i3, h hVar) {
        this.f88446a = bArr;
        this.b = i2;
        this.f88447c = i3;
        this.f88448d = hVar;
        this.f88449e = false;
    }
}
