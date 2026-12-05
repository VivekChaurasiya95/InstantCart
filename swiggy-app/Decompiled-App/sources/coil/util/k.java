package coil.util;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends in.swiggy.android.foodcartcommons.services.c {
    @Override // in.swiggy.android.foodcartcommons.services.c
    public final boolean d(coil.size.f fVar) {
        in.swiggy.android.discovery.viewmodels.l lVar = fVar.f13400a;
        if ((lVar instanceof coil.size.a ? ((coil.size.a) lVar).f13397c : Integer.MAX_VALUE) <= 100) {
            return false;
        }
        in.swiggy.android.discovery.viewmodels.l lVar2 = fVar.b;
        return (lVar2 instanceof coil.size.a ? ((coil.size.a) lVar2).f13397c : Integer.MAX_VALUE) > 100;
    }

    @Override // in.swiggy.android.foodcartcommons.services.c
    public final boolean e() {
        boolean z;
        synchronized (i.f13424a) {
            try {
                int i2 = i.f13425c;
                i.f13425c = i2 + 1;
                if (i2 >= 30 || SystemClock.uptimeMillis() > i.f13426d + 30000) {
                    i.f13425c = 0;
                    i.f13426d = SystemClock.uptimeMillis();
                    String[] list = i.b.list();
                    if (list == null) {
                        list = new String[0];
                    }
                    i.f13427e = list.length < 800;
                }
                z = i.f13427e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
