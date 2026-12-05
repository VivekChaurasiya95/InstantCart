package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.util.ArrayMap;

/* JADX INFO: loaded from: classes3.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mndutils.n f1030a;
    public final ArrayMap b = new ArrayMap(4);

    public r(in.swiggy.android.mndutils.n nVar) {
        this.f1030a = nVar;
    }

    public static r a(Context context, Handler handler) {
        in.swiggy.android.mndutils.n sVar;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            sVar = new u(context, null);
        } else if (i2 >= 29) {
            sVar = new t(context, null);
        } else {
            sVar = i2 >= 28 ? new s(context, null) : new in.swiggy.android.mndutils.n(context, new v(handler));
        }
        return new r(sVar);
    }

    public final l b(String str) {
        l lVar;
        synchronized (this.b) {
            lVar = (l) this.b.get(str);
            if (lVar == null) {
                try {
                    l lVar2 = new l(this.f1030a.l(str), str);
                    this.b.put(str, lVar2);
                    lVar = lVar2;
                } catch (AssertionError e2) {
                    throw new CameraAccessExceptionCompat(e2.getMessage(), e2);
                }
            }
        }
        return lVar;
    }
}
