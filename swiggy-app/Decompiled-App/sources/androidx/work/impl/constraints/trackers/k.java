package androidx.work.impl.constraints.trackers;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12568a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f12569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f12570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f12571e;

    public k(Context context, androidx.work.impl.utils.taskexecutor.c cVar) {
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        a aVar = new a(applicationContext, cVar, 0);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        a aVar2 = new a(applicationContext2, cVar, 1);
        Context applicationContext3 = context.getApplicationContext();
        applicationContext3.getClass();
        String str = i.f12566a;
        h hVar = new h(applicationContext3, cVar);
        Context applicationContext4 = context.getApplicationContext();
        applicationContext4.getClass();
        a aVar3 = new a(applicationContext4, cVar, 2);
        context.getClass();
        this.f12568a = context;
        this.b = aVar;
        this.f12569c = aVar2;
        this.f12570d = hVar;
        this.f12571e = aVar3;
    }
}
