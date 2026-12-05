package in.swiggy.android.compose.navigation;

import androidx.compose.foundation.lazy.layout.r1;
import in.swiggy.android.compose.screen.host.v2;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f33836a;
    public final v2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f33837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f33838d;

    public d(h hVar, v2 v2Var, in.swiggy.android.analytics.interfaces.a aVar) {
        hVar.getClass();
        v2Var.getClass();
        aVar.getClass();
        this.f33836a = hVar;
        this.b = v2Var;
        this.f33837c = aVar;
        this.f33838d = new LinkedHashMap();
    }

    public final void a(Object obj) {
        c cVar;
        obj.getClass();
        this.f33838d.remove(obj);
        r1 r1Var = this.f33836a.a().f33844a;
        r1Var.getClass();
        com.payu.crashlogger.e.p();
        if (r1Var.b || (cVar = (c) ((LinkedHashMap) r1Var.f4070d).remove(obj)) == null) {
            return;
        }
        String str = cVar.b;
        if (str != null) {
            ((LinkedHashMap) r1Var.f4071e).remove(str);
        }
        cVar.f33835a.e(null);
        r1Var.t();
    }
}
