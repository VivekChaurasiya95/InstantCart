package androidx.camera.core.internal;

import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.d2;
import androidx.camera.core.impl.p0;
import androidx.camera.core.impl.u;
import java.io.Serializable;
import java.util.TreeSet;
import org.bouncycastle.crypto.digests.Blake2xsDigest;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1681a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Serializable f1683d;

    public k(u uVar, Rational rational) {
        this.f1681a = uVar.a();
        this.b = uVar.c();
        this.f1683d = rational;
        boolean z = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z = false;
        }
        this.f1682c = z;
    }

    public static int b(int i2, int i3) {
        int iMin;
        int i4 = i2 - i3;
        if (Math.abs(i4) <= 1000 || (iMin = (Math.min(i2, i3) - Math.max(i2, i3)) + Blake2xsDigest.UNKNOWN_DIGEST_LENGTH) >= 1000) {
            return i4;
        }
        return i2 < i3 ? iMin : -iMin;
    }

    public synchronized void a(com.google.android.exoplayer2.source.rtsp.j jVar) {
        this.f1681a = jVar.f18749a.f18745c;
        ((TreeSet) this.f1683d).add(jVar);
    }

    public Size c(p0 p0Var) {
        int iO = p0Var.o();
        Size size = (Size) p0Var.i(p0.o0, null);
        int i2 = this.b;
        int i3 = this.f1681a;
        if (size != null) {
            int iS = in.swiggy.android.accounts.utils.b.s(in.swiggy.android.accounts.utils.b.E(iO), i3, 1 == i2);
            if (iS == 90 || iS == 270) {
                return new Size(size.getHeight(), size.getWidth());
            }
        }
        return size;
    }

    public synchronized com.google.android.exoplayer2.source.rtsp.i d(long j2) {
        if (((TreeSet) this.f1683d).isEmpty()) {
            return null;
        }
        com.google.android.exoplayer2.source.rtsp.j jVar = (com.google.android.exoplayer2.source.rtsp.j) ((TreeSet) this.f1683d).first();
        int i2 = jVar.f18749a.f18745c;
        if (i2 != com.bumptech.glide.e.N(this.b + 1) && j2 < jVar.b) {
            return null;
        }
        ((TreeSet) this.f1683d).pollFirst();
        this.b = i2;
        return jVar.f18749a;
    }

    public synchronized void e() {
        ((TreeSet) this.f1683d).clear();
        this.f1682c = false;
        this.b = -1;
        this.f1681a = -1;
    }

    public k() {
        this.f1683d = new TreeSet(new d2(8));
        e();
    }
}
