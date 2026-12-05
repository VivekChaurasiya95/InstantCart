package com.google.android.exoplayer2.upstream.cache;

import defpackage.w;
import java.util.ArrayList;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19530a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TreeSet f19531c = new TreeSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f19532d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f19533e;

    public h(int i2, String str, l lVar) {
        this.f19530a = i2;
        this.b = str;
        this.f19533e = lVar;
    }

    public final long a(long j2, long j3) {
        com.google.android.exoplayer2.util.c.e(j2 >= 0);
        com.google.android.exoplayer2.util.c.e(j3 >= 0);
        q qVarB = b(j2, j3);
        long j4 = qVarB.f19557c;
        if (!qVarB.f19558d) {
            if (j4 == -1) {
                j4 = Long.MAX_VALUE;
            }
            return -Math.min(j4, j3);
        }
        long j5 = j2 + j3;
        long j6 = j5 >= 0 ? j5 : Long.MAX_VALUE;
        long jMax = qVarB.b + j4;
        if (jMax < j6) {
            for (q qVar : this.f19531c.tailSet(qVarB, false)) {
                long j7 = qVar.b;
                if (j7 > jMax) {
                    break;
                }
                jMax = Math.max(jMax, j7 + qVar.f19557c);
                if (jMax >= j6) {
                    break;
                }
            }
        }
        return Math.min(jMax - j2, j3);
    }

    public final q b(long j2, long j3) {
        long jMin = j3;
        q qVar = new q(this.b, j2, -1L, -9223372036854775807L, null);
        TreeSet treeSet = this.f19531c;
        q qVar2 = (q) treeSet.floor(qVar);
        if (qVar2 != null && qVar2.b + qVar2.f19557c > j2) {
            return qVar2;
        }
        q qVar3 = (q) treeSet.ceiling(qVar);
        if (qVar3 != null) {
            long j4 = qVar3.b - j2;
            jMin = jMin == -1 ? j4 : Math.min(j4, jMin);
        }
        return new q(this.b, j2, jMin, -9223372036854775807L, null);
    }

    public final boolean c(long j2, long j3) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f19532d;
            if (i2 >= arrayList.size()) {
                return false;
            }
            g gVar = (g) arrayList.get(i2);
            long j4 = gVar.f19529a;
            long j5 = gVar.b;
            if (j5 == -1) {
                if (j2 >= j4) {
                    return true;
                }
            } else if (j3 != -1 && j4 <= j2 && j2 + j3 <= j4 + j5) {
                return true;
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && h.class == obj.getClass()) {
            h hVar = (h) obj;
            if (this.f19530a == hVar.f19530a && this.b.equals(hVar.b) && this.f19531c.equals(hVar.f19531c) && this.f19533e.equals(hVar.f19533e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f19533e.hashCode() + w.b(this.f19530a * 31, 31, this.b);
    }
}
