package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class WorkManagerInitializer implements androidx.startup.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f12339a = r.g("WrkMgrInitializer");

    @Override // androidx.startup.a
    public final Object create(Context context) {
        r.e().a(f12339a, "Initializing WorkManager with default configuration.");
        b bVar = new b(new androidx.work.impl.model.j());
        context.getClass();
        androidx.work.impl.q.g(context, bVar);
        androidx.work.impl.q qVarE = androidx.work.impl.q.e(context);
        qVarE.getClass();
        return qVarE;
    }

    @Override // androidx.startup.a
    public final List dependencies() {
        return Collections.EMPTY_LIST;
    }
}
