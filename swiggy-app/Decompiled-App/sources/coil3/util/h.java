package coil3.util;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements e {
    @Override // coil3.util.e
    public final boolean a(coil3.size.f fVar) {
        coil3.size.c cVar = fVar.f13849a;
        if ((cVar instanceof coil3.size.a ? ((coil3.size.a) cVar).f13846a : Integer.MAX_VALUE) <= 100) {
            return false;
        }
        coil3.size.c cVar2 = fVar.b;
        return (cVar2 instanceof coil3.size.a ? ((coil3.size.a) cVar2).f13846a : Integer.MAX_VALUE) > 100;
    }

    @Override // coil3.util.e
    public final boolean c() {
        boolean z;
        synchronized (c.f13883a) {
            try {
                int i2 = c.f13884c;
                c.f13884c = i2 + 1;
                if (i2 >= 30 || SystemClock.uptimeMillis() > c.f13885d + 30000) {
                    c.f13884c = 0;
                    c.f13885d = SystemClock.uptimeMillis();
                    String[] list = c.b.list();
                    if (list == null) {
                        list = new String[0];
                    }
                    c.f13886e = list.length < 800;
                }
                z = c.f13886e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
