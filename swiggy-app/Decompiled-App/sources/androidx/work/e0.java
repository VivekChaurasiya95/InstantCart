package androidx.work;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class e0 {
    public final void a(g0 g0Var) {
        g0Var.getClass();
        List listC = kotlin.collections.z.c(g0Var);
        androidx.work.impl.q qVar = (androidx.work.impl.q) this;
        if (listC.isEmpty()) {
            com.google.gson.internal.c.t("enqueue needs at least one WorkRequest.");
        } else {
            new androidx.work.impl.n(qVar, null, ExistingWorkPolicy.KEEP, listC, null).a();
        }
    }

    public abstract y b(String str, ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, a0 a0Var);

    public final y c(String str, ExistingWorkPolicy existingWorkPolicy, u uVar) {
        str.getClass();
        existingWorkPolicy.getClass();
        uVar.getClass();
        return new androidx.work.impl.n((androidx.work.impl.q) this, str, existingWorkPolicy, kotlin.collections.z.c(uVar), null).a();
    }
}
