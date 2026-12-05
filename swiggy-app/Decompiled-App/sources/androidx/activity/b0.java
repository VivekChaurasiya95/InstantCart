package androidx.activity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f119a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f121d;

    public b0(Executor executor, e eVar) {
        executor.getClass();
        this.f119a = executor;
        this.b = new Object();
        this.f121d = new ArrayList();
    }

    public final void a() {
        synchronized (this.b) {
            try {
                this.f120c = true;
                Iterator it = this.f121d.iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                this.f121d.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        boolean z;
        synchronized (this.b) {
            z = this.f120c;
        }
        return z;
    }
}
