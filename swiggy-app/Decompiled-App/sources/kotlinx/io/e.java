package kotlinx.io;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f88438a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f88439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f88440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f88441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f88442f;

    public e(k kVar) {
        this.f88438a = kVar;
        b bVarC = kVar.c();
        this.b = bVarC;
        i iVar = bVarC.f88431a;
        this.f88439c = iVar;
        this.f88440d = iVar != null ? iVar.b : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
    
        if (r3 == r5.b) goto L15;
     */
    @Override // kotlinx.io.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long A0(b bVar, long j2) {
        i iVar;
        if (this.f88441e) {
            defpackage.e.f("Source is closed.");
            return 0L;
        }
        if (j2 < 0) {
            a.q(w.h(j2, "byteCount (", ") < 0"));
            return 0L;
        }
        i iVar2 = this.f88439c;
        b bVar2 = this.b;
        if (iVar2 != null) {
            i iVar3 = bVar2.f88431a;
            if (iVar2 == iVar3) {
                int i2 = this.f88440d;
                iVar3.getClass();
            }
            defpackage.e.f("Peek source is invalid because upstream source was used");
            return 0L;
        }
        if (j2 == 0) {
            return 0L;
        }
        if (!this.f88438a.request(this.f88442f + 1)) {
            return -1L;
        }
        if (this.f88439c == null && (iVar = bVar2.f88431a) != null) {
            this.f88439c = iVar;
            this.f88440d = iVar.b;
        }
        long jMin = Math.min(j2, bVar2.f88432c - this.f88442f);
        long j3 = this.f88442f;
        long j4 = j3 + jMin;
        l.a(bVar2.f88432c, j3, j4);
        if (j3 != j4) {
            long j5 = j4 - j3;
            bVar.f88432c += j5;
            i iVar4 = bVar2.f88431a;
            while (true) {
                iVar4.getClass();
                long j6 = iVar4.f88447c - iVar4.b;
                if (j3 < j6) {
                    break;
                }
                j3 -= j6;
                iVar4 = iVar4.f88450f;
            }
            while (j5 > 0) {
                iVar4.getClass();
                i iVarF = iVar4.f();
                int i3 = iVarF.b + ((int) j3);
                iVarF.b = i3;
                iVarF.f88447c = Math.min(i3 + ((int) j5), iVarF.f88447c);
                if (bVar.f88431a == null) {
                    bVar.f88431a = iVarF;
                    bVar.b = iVarF;
                } else {
                    i iVar5 = bVar.b;
                    iVar5.getClass();
                    iVar5.e(iVarF);
                    bVar.b = iVarF;
                }
                j5 -= (long) (iVarF.f88447c - iVarF.b);
                iVar4 = iVar4.f88450f;
                j3 = 0;
            }
        }
        this.f88442f += jMin;
        return jMin;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f88441e = true;
    }
}
