package androidx.work.impl.constraints;

import androidx.work.impl.model.s;
import androidx.work.r;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f12551a = r.g("WorkConstraintsTracker");

    public static final u1 a(j jVar, s sVar, z zVar, g gVar) {
        jVar.getClass();
        zVar.getClass();
        gVar.getClass();
        return n.w(n.a(zVar), null, null, new WorkConstraintsTrackerKt$listen$1(jVar, sVar, gVar, null), 3);
    }
}
