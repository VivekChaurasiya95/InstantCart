package androidx.navigation;

import android.os.Bundle;
import androidx.collection.a1;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@r0("navigation")
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/navigation/d0;", "Landroidx/navigation/s0;", "Landroidx/navigation/c0;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class d0 extends s0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t0 f10951c;

    public d0(t0 t0Var) {
        t0Var.getClass();
        this.f10951c = t0Var;
    }

    @Override // androidx.navigation.s0
    public final a0 a() {
        return new c0(this);
    }

    @Override // androidx.navigation.s0
    public final void d(List list, h0 h0Var) {
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            l lVar = (l) it.next();
            a0 a0Var = lVar.b;
            a0Var.getClass();
            c0 c0Var = (c0) a0Var;
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.f87429a = lVar.f11055h.a();
            com.google.android.gms.cloudmessaging.l lVar2 = c0Var.f10950g;
            int i2 = lVar2.b;
            if (i2 == 0) {
                androidx.navigation.internal.j jVar = c0Var.b;
                String strValueOf = jVar.b;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(jVar.f11041e);
                }
                strValueOf.getClass();
                if (((c0) lVar2.f20558c).b.f11041e == 0) {
                    strValueOf = "the root navigation";
                }
                androidx.work.impl.model.p.g("no start destination defined via app:startDestination for ".concat(strValueOf));
                return;
            }
            a0 a0Var2 = (a0) ((a1) lVar2.f20559d).b(i2);
            if (a0Var2 == null) {
                if (((String) lVar2.f20560e) == null) {
                    lVar2.f20560e = String.valueOf(lVar2.b);
                }
                String str = (String) lVar2.f20560e;
                str.getClass();
                com.google.gson.internal.c.t(defpackage.w.D("navigation destination ", str, " is not a direct child of this NavGraph"));
                return;
            }
            this.f10951c.b(a0Var2.f10943a).d(kotlin.collections.z.c(b().b(a0Var2, a0Var2.a((Bundle) ref$ObjectRef.f87429a))), h0Var);
        }
    }
}
