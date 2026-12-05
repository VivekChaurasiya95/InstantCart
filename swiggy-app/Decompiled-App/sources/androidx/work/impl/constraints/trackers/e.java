package androidx.work.impl.constraints.trackers;

import android.content.Context;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.work.impl.utils.taskexecutor.c f12558a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f12559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f12560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f12561e;

    public e(Context context, androidx.work.impl.utils.taskexecutor.c cVar) {
        this.f12558a = cVar;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.b = applicationContext;
        this.f12559c = new Object();
        this.f12560d = new LinkedHashSet();
    }

    public abstract Object a();

    public final void b(Object obj) {
        synchronized (this.f12559c) {
            Object obj2 = this.f12561e;
            if (obj2 == null || !obj2.equals(obj)) {
                this.f12561e = obj;
                this.f12558a.f12778d.execute(new androidx.activity.d(4, CollectionsKt.E0(this.f12560d), this));
            }
        }
    }

    public abstract void c();

    public abstract void d();
}
