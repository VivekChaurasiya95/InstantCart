package in.swiggy.android.mndutils;

import android.content.Context;
import com.bumptech.glide.manager.q;
import com.facebook.network.connectionclass.ConnectionQuality;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f57086a;

    public b(Context context) {
        context.getClass();
        this.f57086a = context;
    }

    public final ConnectionQuality a() {
        ConnectionQuality connectionQualityC = q.d().c(this.f57086a);
        connectionQualityC.getClass();
        return connectionQualityC;
    }

    public final boolean b() {
        if (a() == ConnectionQuality.POOR) {
            return true;
        }
        String strZ = kotlin.jvm.internal.m.z(this.f57086a);
        return strZ.equals("2G") || strZ.equals("3G");
    }

    public final kotlinx.coroutines.flow.g c() {
        return kotlinx.coroutines.flow.i.i(kotlinx.coroutines.flow.i.f(new ConnectionQualityServiceImpl$observeConnectionQuality$1(this, null)));
    }
}
