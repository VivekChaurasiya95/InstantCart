package coil.compose;

import android.content.Context;
import androidx.compose.runtime.i0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: loaded from: classes3.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f13115a;
    public static final /* synthetic */ int b = 0;

    static {
        if (!(true & true)) {
            androidx.compose.ui.unit.j.a("width and height must be >= 0");
        }
        f13115a = androidx.compose.ui.unit.c.h(0, 0, 0, 0);
    }

    public static final coil.request.k a(Object obj, androidx.compose.runtime.m mVar) {
        if (obj instanceof coil.request.k) {
            return (coil.request.k) obj;
        }
        coil.request.i iVar = new coil.request.i((Context) ((i0) mVar).k(AndroidCompositionLocals_androidKt.b));
        iVar.f13340c = obj;
        return iVar.b();
    }
}
