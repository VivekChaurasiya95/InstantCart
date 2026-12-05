package in.swiggy.android.systemcheck.tools;

import android.content.Context;
import androidx.appcompat.app.t0;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dish.dishviewmodels.s;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends a {
    public final t0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, in.swiggy.android.analytics.newrelic.b bVar) {
        super(bVar);
        context.getClass();
        bVar.getClass();
        t0 t0Var = new t0();
        t0Var.f317a = true;
        t0Var.b = context;
        t0Var.f317a = false;
        s.f43684a = 0;
        this.b = t0Var;
    }

    @Override // in.swiggy.android.systemcheck.tools.a
    public final boolean a() {
        boolean zEquals = false;
        try {
            Boolean boolValueOf = Boolean.valueOf(this.b.o());
            Boolean bool = Boolean.TRUE;
            zEquals = boolValueOf.equals(bool);
            if (zEquals) {
                this.f66133a.a("system_health_monitor", p0.i(new Pair("is_system_device", bool)));
            }
            return zEquals;
        } catch (Exception e2) {
            w.l("SystemCheckTool", e2);
            return zEquals;
        }
    }
}
