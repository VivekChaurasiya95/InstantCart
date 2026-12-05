package androidx.camera.core.impl.utils;

import java.util.Enumeration;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements Enumeration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1606a;
    public int b;

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        switch (this.f1606a) {
            case 0:
                int i2 = this.b;
                n[] nVarArr = l.f1613c;
                return i2 < 4;
            default:
                int i3 = this.b;
                n[] nVarArr2 = l.f1613c;
                return i3 < 4;
        }
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        switch (this.f1606a) {
            case 0:
                HashMap map = new HashMap();
                for (n nVar : l.f1614d[this.b]) {
                    map.put(nVar.b, nVar);
                }
                this.b++;
                return map;
            default:
                this.b++;
                return new HashMap();
        }
    }
}
