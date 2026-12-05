package androidx.compose.ui.text.android;

import in.swiggy.android.dish.dishviewmodels.s;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f8313a;
    public int b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f8314c;

    public d(n nVar) {
        this.f8313a = nVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    public final float a(int i2, boolean z, boolean z2, boolean z3) {
        boolean z4;
        int i3 = 1;
        n nVar = this.f8313a;
        if (z) {
            int iV = s.v(nVar.f8332f, i2, z);
            int lineStart = nVar.f8332f.getLineStart(iV);
            int iF = nVar.f(iV);
            if (i2 == lineStart || i2 == iF) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        int i4 = i2 * 4;
        if (!z3) {
            i3 = z4 ? 2 : 3;
        } else if (z4) {
            i3 = 0;
        }
        int i5 = i4 + i3;
        if (this.b == i5) {
            return this.f8314c;
        }
        float fH = z3 ? nVar.h(i2, z) : nVar.i(i2, z);
        if (z2) {
            this.b = i5;
            this.f8314c = fH;
        }
        return fH;
    }
}
