package androidx.compose.animation.graphics.vector;

import androidx.collection.p0;
import androidx.compose.animation.core.RepeatMode;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2764a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RepeatMode f2766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f2767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2768f;

    public l(int i2, int i3, int i4, RepeatMode repeatMode, ArrayList arrayList) {
        this.f2764a = i2;
        this.b = i3;
        this.f2765c = i4;
        this.f2766d = repeatMode;
        this.f2767e = arrayList;
        this.f2768f = i4 == -1 ? Integer.MAX_VALUE : ((i4 + 1) * i2) + i3;
    }

    @Override // androidx.compose.animation.graphics.vector.e
    public final void b(p0 p0Var, int i2, int i3) {
        ArrayList arrayList = this.f2767e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            r rVar = (r) arrayList.get(i4);
            if (!(rVar instanceof q)) {
                boolean z = rVar instanceof t;
                int i5 = this.b;
                if (z) {
                    Object obj = ((t) rVar).f2772a;
                    j jVar = (j) p0Var.g(obj);
                    if (jVar == null) {
                        jVar = new j();
                    }
                    jVar.f2771a.add(new y(i3 + i5, this.f2764a, this.f2765c, this.f2766d, (p) rVar));
                    p0Var.m(obj, jVar);
                } else if (rVar instanceof s) {
                    Object obj2 = ((s) rVar).f2772a;
                    h hVar = (h) p0Var.g(obj2);
                    if (hVar == null) {
                        hVar = new h();
                    }
                    hVar.f2771a.add(new y(i3 + i5, this.f2764a, this.f2765c, this.f2766d, (p) rVar));
                    p0Var.m(obj2, hVar);
                } else if (rVar instanceof v) {
                    Object obj3 = ((v) rVar).f2772a;
                    m mVar = (m) p0Var.g(obj3);
                    if (mVar == null) {
                        mVar = new m();
                    }
                    mVar.f2771a.add(new y(i3 + i5, this.f2764a, this.f2765c, this.f2766d, (p) rVar));
                    p0Var.m(obj3, mVar);
                } else if (!(rVar instanceof u)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
            }
        }
    }

    @Override // androidx.compose.animation.graphics.vector.e
    public final int c() {
        return this.f2768f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f2764a == lVar.f2764a && this.b == lVar.b && this.f2765c == lVar.f2765c && this.f2766d == lVar.f2766d && this.f2767e.equals(lVar.f2767e);
    }

    public final int hashCode() {
        return this.f2767e.hashCode() + ((this.f2766d.hashCode() + androidx.camera.camera2.internal.l.b(this.f2765c, androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f2764a) * 31, 31), 31)) * 31);
    }

    public final String toString() {
        return "ObjectAnimator(duration=" + this.f2764a + ", startDelay=" + this.b + ", repeatCount=" + this.f2765c + ", repeatMode=" + this.f2766d + ", holders=" + this.f2767e + ')';
    }
}
