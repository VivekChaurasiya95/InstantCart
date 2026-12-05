package okio;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f88833a;
    public c[] b;

    public final void a(c cVar, int i2) {
        while (true) {
            int i3 = i2 >> 1;
            if (i3 == 0) {
                break;
            }
            c cVar2 = this.b[i3];
            cVar2.getClass();
            if (Intrinsics.g(0L, cVar.getTimeoutAt$okio() - cVar2.getTimeoutAt$okio()) <= 0) {
                break;
            }
            cVar2.index = i2;
            this.b[i2] = cVar2;
            i2 = i3;
        }
        this.b[i2] = cVar;
        cVar.index = i2;
    }

    public final void b(c cVar) {
        c cVar2;
        int i2 = cVar.index;
        if (i2 == -1) {
            com.google.gson.internal.c.t("Failed requirement.");
            return;
        }
        int i3 = this.f88833a;
        c cVar3 = this.b[i3];
        cVar3.getClass();
        cVar.index = -1;
        this.b[i3] = null;
        this.f88833a = i3 - 1;
        if (cVar == cVar3) {
            return;
        }
        int iG = Intrinsics.g(0L, cVar3.getTimeoutAt$okio() - cVar.getTimeoutAt$okio());
        if (iG == 0) {
            this.b[i2] = cVar3;
            cVar3.index = i2;
            return;
        }
        if (iG >= 0) {
            a(cVar3, i2);
            return;
        }
        while (true) {
            int i4 = i2 << 1;
            int i5 = i4 + 1;
            int i6 = this.f88833a;
            if (i5 > i6) {
                if (i4 > i6) {
                    break;
                }
                cVar2 = this.b[i4];
                cVar2.getClass();
            } else {
                cVar2 = this.b[i4];
                cVar2.getClass();
                c cVar4 = this.b[i5];
                cVar4.getClass();
                if (Intrinsics.g(0L, cVar4.getTimeoutAt$okio() - cVar2.getTimeoutAt$okio()) >= 0) {
                    cVar2 = cVar4;
                }
            }
            if (Intrinsics.g(0L, cVar2.getTimeoutAt$okio() - cVar3.getTimeoutAt$okio()) <= 0) {
                break;
            }
            int i7 = cVar2.index;
            cVar2.index = i2;
            this.b[i2] = cVar2;
            i2 = i7;
        }
        this.b[i2] = cVar3;
        cVar3.index = i2;
    }
}
