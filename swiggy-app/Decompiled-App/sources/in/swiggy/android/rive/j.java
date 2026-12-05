package in.swiggy.android.rive;

import in.swiggy.android.tejas.commons.feature.home.grid.model.remoterive.RiveEventAction;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f62922a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f62923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u1 f62924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f62925e;

    public j(boolean z, List list, g gVar) {
        list.getClass();
        this.f62922a = z;
        this.b = gVar;
        List list2 = list;
        int iA = o0.a(b0.q(list2, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Object obj : list2) {
            linkedHashMap.put(((RiveEventAction) obj).getKey(), obj);
        }
        this.f62923c = linkedHashMap;
        this.f62925e = new h(this);
    }

    public static final void a(j jVar, String str, boolean z) {
        g gVar = jVar.b;
        boolean z2 = jVar.f62922a;
        RiveEventAction riveEventAction = (RiveEventAction) jVar.f62923c.get(str);
        if (riveEventAction != null) {
            if (z2) {
                gVar.Q(riveEventAction);
            }
        } else {
            if (Intrinsics.e(str, "click")) {
                if (z2 || z == z2) {
                    gVar.n();
                    return;
                }
                return;
            }
            if (Intrinsics.e(str, "tap")) {
                if (z2 || z == z2) {
                    gVar.l();
                }
            }
        }
    }

    public final void b() {
        u1 u1Var = this.f62924d;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f62924d = null;
    }
}
