package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.e1;
import com.google.android.exoplayer2.util.x;
import java.util.ArrayList;
import java.util.Iterator;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18486a;
    public final r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18487c = -1;

    public n(r rVar, int i2) {
        this.b = rVar;
        this.f18486a = i2;
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final void a() throws DrmSession$DrmSessionException, SampleQueueMappingException {
        int i2 = this.f18487c;
        r rVar = this.b;
        if (i2 == -2) {
            rVar.a();
            String str = rVar.I.a(this.f18486a).f18630c[0].f18089l;
            StringBuilder sb = new StringBuilder(com.appsflyer.internal.k.b(60, str));
            sb.append("Unable to bind a sample queue to TrackGroup with mime type ");
            sb.append(str);
            sb.append(CLConstants.DOT_SALT_DELIMETER);
            throw new SampleQueueMappingException(sb.toString());
        }
        if (i2 == -1) {
            rVar.E();
        } else if (i2 != -3) {
            rVar.E();
            rVar.v[i2].u();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
    public final void b() {
        com.google.android.exoplayer2.util.c.e(this.f18487c == -1);
        r rVar = this.b;
        rVar.a();
        rVar.K.getClass();
        int[] iArr = rVar.K;
        int i2 = this.f18486a;
        int i3 = iArr[i2];
        if (i3 != -1) {
            boolean[] zArr = rVar.N;
            if (zArr[i3]) {
                i3 = -2;
            } else {
                zArr[i3] = true;
            }
        } else if (rVar.J.contains(rVar.I.a(i2))) {
            i3 = -3;
        } else {
            i3 = -2;
        }
        this.f18487c = i3;
    }

    public final boolean c() {
        int i2 = this.f18487c;
        return (i2 == -1 || i2 == -3 || i2 == -2) ? false : true;
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final boolean isReady() {
        if (this.f18487c == -3) {
            return true;
        }
        if (!c()) {
            return false;
        }
        int i2 = this.f18487c;
        r rVar = this.b;
        return !rVar.C() && rVar.v[i2].s(rVar.T);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    @Override // com.google.android.exoplayer2.source.e1
    public final int l(long j2) {
        Object next;
        Object objG;
        if (!c()) {
            return 0;
        }
        int i2 = this.f18487c;
        r rVar = this.b;
        if (rVar.C()) {
            return 0;
        }
        q qVar = rVar.v[i2];
        int iQ = qVar.q(j2, rVar.T);
        ArrayList arrayList = rVar.n;
        if (arrayList == null) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                do {
                    next = it.next();
                } while (it.hasNext());
                objG = next;
            } else {
                objG = null;
            }
        } else if (arrayList.isEmpty()) {
            objG = null;
        } else {
            objG = androidx.camera.camera2.internal.l.g(1, arrayList);
        }
        k kVar = (k) objG;
        if (kVar != null && !kVar.K) {
            iQ = Math.min(iQ, kVar.e(i2) - qVar.o());
        }
        qVar.B(iQ);
        return iQ;
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final int q(in.swiggy.android.widget.compact.item.compose.factory.j jVar, com.google.android.exoplayer2.decoder.e eVar, int i2) {
        o0 o0Var;
        if (this.f18487c == -3) {
            eVar.a(4);
            return -4;
        }
        if (c()) {
            int i3 = this.f18487c;
            r rVar = this.b;
            ArrayList arrayList = rVar.n;
            if (!rVar.C()) {
                int i4 = 0;
                if (!arrayList.isEmpty()) {
                    int i5 = 0;
                    loop0: while (i5 < arrayList.size() - 1) {
                        int i6 = ((k) arrayList.get(i5)).f18465k;
                        int length = rVar.v.length;
                        for (int i7 = 0; i7 < length; i7++) {
                            if (rVar.N[i7] && rVar.v[i7].w() == i6) {
                                break loop0;
                            }
                        }
                        i5++;
                    }
                    x.I(arrayList, 0, i5);
                    k kVar = (k) arrayList.get(0);
                    o0 o0Var2 = kVar.f18211d;
                    if (!o0Var2.equals(rVar.G)) {
                        rVar.f18588k.b(rVar.b, o0Var2, kVar.f18212e, kVar.f18213f, kVar.f18214g);
                    }
                    rVar.G = o0Var2;
                }
                if (arrayList.isEmpty() || ((k) arrayList.get(0)).K) {
                    int iX = rVar.v[i3].x(jVar, eVar, i2, rVar.T);
                    if (iX == -5) {
                        o0 o0VarC = (o0) jVar.f69688c;
                        o0VarC.getClass();
                        if (i3 == rVar.B) {
                            int iW = rVar.v[i3].w();
                            while (i4 < arrayList.size() && ((k) arrayList.get(i4)).f18465k != iW) {
                                i4++;
                            }
                            if (i4 < arrayList.size()) {
                                o0Var = ((k) arrayList.get(i4)).f18211d;
                            } else {
                                o0Var = rVar.F;
                                o0Var.getClass();
                            }
                            o0VarC = o0VarC.c(o0Var);
                        }
                        jVar.f69688c = o0VarC;
                    }
                    return iX;
                }
            }
        }
        return -3;
    }
}
