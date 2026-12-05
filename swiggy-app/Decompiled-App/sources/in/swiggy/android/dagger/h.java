package in.swiggy.android.dagger;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.google.common.collect.ImmutableMap;
import in.swiggy.swiggylytics.core.jobs.WorkManagerUtil;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class h extends androidx.work.h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f39692a;
    public final WorkManagerUtil.Factory b;

    public h(ImmutableMap immutableMap, WorkManagerUtil.Factory factory) {
        immutableMap.getClass();
        factory.getClass();
        this.f39692a = immutableMap;
        this.b = factory;
    }

    @Override // androidx.work.h0
    public final androidx.work.q a(Context context, String str, WorkerParameters workerParameters) {
        Object next;
        javax.inject.a aVar;
        in.swiggy.android.commons.dagger.a aVar2;
        context.getClass();
        str.getClass();
        workerParameters.getClass();
        try {
            if (!kotlin.text.x.x(str, "com.clevertap", false)) {
                if (str.equals(WorkManagerUtil.class.getName())) {
                    return this.b.a(context, workerParameters);
                }
                Iterator it = this.f39692a.entrySet().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Class.forName(str).isAssignableFrom((Class) ((Map.Entry) next).getKey()));
                Map.Entry entry = (Map.Entry) next;
                if (entry != null && (aVar = (javax.inject.a) entry.getValue()) != null && (aVar2 = (in.swiggy.android.commons.dagger.a) aVar.get()) != null) {
                    return aVar2.a(context, workerParameters);
                }
            }
            return null;
        } catch (ClassNotFoundException e2) {
            in.swiggy.android.commons.utils.w.l("CustomWorkerFactory", e2);
            return null;
        }
    }
}
