package org.bouncycastle.math.field;

import in.swiggy.android.widget.multisizemxn.item.n;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f89789a;
    public final c b;

    public d(a aVar, c cVar) {
        this.f89789a = aVar;
        this.b = cVar;
    }

    @Override // org.bouncycastle.math.field.a
    public final int a() {
        int iA = this.f89789a.a();
        int[] iArr = this.b.f89788a;
        return iA * iArr[iArr.length - 1];
    }

    @Override // org.bouncycastle.math.field.a
    public final BigInteger b() {
        return this.f89789a.b();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f89789a.equals(dVar.f89789a) && this.b.equals(dVar.b);
    }

    public final int hashCode() {
        return Integer.rotateLeft(n.y(this.b.f89788a), 16) ^ this.f89789a.hashCode();
    }
}
