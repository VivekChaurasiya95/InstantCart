package androidx.work.multiprocess;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ExistingWorkPolicy;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {
    public static p c(Context context) {
        androidx.work.impl.q qVarE = androidx.work.impl.q.e(context);
        if (qVarE.f12708j == null) {
            synchronized (androidx.work.impl.q.o) {
                try {
                    if (qVarE.f12708j == null) {
                        qVarE.j();
                        if (qVarE.f12708j == null && !TextUtils.isEmpty(qVarE.b.f12359j)) {
                            throw new IllegalStateException("Invalid multiprocess configuration. Define an `implementation` dependency on :work:work-multiprocess library");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        p pVar = qVarE.f12708j;
        if (pVar != null) {
            return pVar;
        }
        defpackage.e.f("Unable to initialize RemoteWorkManager");
        return null;
    }

    public abstract androidx.concurrent.futures.p a(String str);

    public final void b(String str, ExistingWorkPolicy existingWorkPolicy, androidx.work.u uVar) {
        List listSingletonList = Collections.singletonList(uVar);
        RemoteWorkManagerClient remoteWorkManagerClient = (RemoteWorkManagerClient) this;
        androidx.work.impl.q qVar = remoteWorkManagerClient.f12852c;
        qVar.getClass();
        if (listSingletonList.isEmpty()) {
            com.google.gson.internal.c.t("beginUniqueWork needs at least one OneTimeWorkRequest.");
        } else {
            remoteWorkManagerClient.e(new androidx.work.impl.n(qVar, str, existingWorkPolicy, listSingletonList, null));
        }
    }
}
