package androidx.work.impl;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    public static final q a(Context context, androidx.work.b bVar) {
        androidx.room.t tVarD;
        context.getClass();
        androidx.work.impl.utils.taskexecutor.c cVar = new androidx.work.impl.utils.taskexecutor.c(bVar.f12352c);
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        androidx.appcompat.app.r rVar = cVar.f12776a;
        rVar.getClass();
        androidx.work.s sVar = bVar.f12353d;
        boolean z = context.getResources().getBoolean(androidx.work.b0.workmanager_test_configuration);
        sVar.getClass();
        if (z) {
            tVarD = new androidx.room.t(applicationContext, WorkDatabase.class, null);
            tVarD.f11852i = true;
        } else {
            tVarD = androidx.room.b.d(applicationContext, WorkDatabase.class, "androidx.work.workdb");
            tVarD.f11851h = new o(applicationContext);
        }
        tVarD.f11849f = rVar;
        tVarD.f11847d.add(new androidx.room.r(sVar));
        tVarD.a(b.f12422h);
        tVarD.a(new f(applicationContext, 2, 3));
        tVarD.a(b.f12423i);
        tVarD.a(b.f12424j);
        tVarD.a(new f(applicationContext, 5, 6));
        tVarD.a(b.f12425k);
        tVarD.a(b.f12426l);
        tVarD.a(b.f12427m);
        tVarD.a(new f(applicationContext));
        tVarD.a(new f(applicationContext, 10, 11));
        tVarD.a(b.f12418d);
        tVarD.a(b.f12419e);
        tVarD.a(b.f12420f);
        tVarD.a(b.f12421g);
        tVarD.a(new f(applicationContext, 21, 22));
        tVarD.p = false;
        tVarD.q = true;
        WorkDatabase workDatabase = (WorkDatabase) tVarD.b();
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        androidx.work.impl.constraints.trackers.k kVar = new androidx.work.impl.constraints.trackers.k(applicationContext2, cVar);
        e eVar = new e(context.getApplicationContext(), bVar, cVar, workDatabase);
        return new q(context.getApplicationContext(), bVar, cVar, workDatabase, (List) WorkManagerImplExtKt$WorkManagerImpl$1.b.z(context, bVar, cVar, workDatabase, kVar, eVar), eVar, kVar);
    }
}
