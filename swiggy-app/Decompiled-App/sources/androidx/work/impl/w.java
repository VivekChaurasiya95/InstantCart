package androidx.work.impl;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.work.b f12785a;
    public final androidx.work.impl.utils.taskexecutor.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f12786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WorkDatabase f12787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.work.impl.model.s f12788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f12789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f12790g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.work.impl.model.z f12791h;

    public w(Context context, androidx.work.b bVar, androidx.work.impl.utils.taskexecutor.c cVar, e eVar, WorkDatabase workDatabase, androidx.work.impl.model.s sVar, ArrayList arrayList) {
        context.getClass();
        this.f12785a = bVar;
        this.b = cVar;
        this.f12786c = eVar;
        this.f12787d = workDatabase;
        this.f12788e = sVar;
        this.f12789f = arrayList;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.f12790g = applicationContext;
        this.f12791h = new androidx.work.impl.model.z((byte) 0, 9);
    }
}
