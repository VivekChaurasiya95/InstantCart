package androidx.work;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class h0 {
    public abstract q a(Context context, String str, WorkerParameters workerParameters);

    public final q b(Context context, String str, WorkerParameters workerParameters) {
        context.getClass();
        str.getClass();
        workerParameters.getClass();
        q qVarA = a(context, str, workerParameters);
        if (qVarA == null) {
            try {
                Class<? extends U> clsAsSubclass = Class.forName(str).asSubclass(q.class);
                clsAsSubclass.getClass();
                try {
                    Object objNewInstance = clsAsSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
                    objNewInstance.getClass();
                    qVarA = (q) objNewInstance;
                } catch (Throwable th) {
                    r.e().d(i0.f12395a, "Could not instantiate ".concat(str), th);
                    throw th;
                }
            } catch (Throwable th2) {
                r.e().d(i0.f12395a, "Invalid class: ".concat(str), th2);
                throw th2;
            }
        }
        if (!qVarA.isUsed()) {
            return qVarA;
        }
        throw new IllegalStateException("WorkerFactory (" + getClass().getName() + ") returned an instance of a ListenableWorker (" + str + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
    }
}
