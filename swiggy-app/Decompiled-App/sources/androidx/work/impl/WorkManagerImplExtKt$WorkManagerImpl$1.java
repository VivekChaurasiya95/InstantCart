package androidx.work.impl;

import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class WorkManagerImplExtKt$WorkManagerImpl$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.f {
    public static final WorkManagerImplExtKt$WorkManagerImpl$1 b = new WorkManagerImplExtKt$WorkManagerImpl$1(6, r.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);

    @Override // kotlin.jvm.functions.f
    public final Object z(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Context context = (Context) obj;
        androidx.work.b bVar = (androidx.work.b) obj2;
        androidx.work.impl.utils.taskexecutor.a aVar = (androidx.work.impl.utils.taskexecutor.a) obj3;
        WorkDatabase workDatabase = (WorkDatabase) obj4;
        androidx.work.impl.constraints.trackers.k kVar = (androidx.work.impl.constraints.trackers.k) obj5;
        e eVar = (e) obj6;
        context.getClass();
        bVar.getClass();
        aVar.getClass();
        workDatabase.getClass();
        kVar.getClass();
        String str = j.f12609a;
        androidx.work.impl.background.systemjob.d dVar = new androidx.work.impl.background.systemjob.d(context, workDatabase, bVar);
        androidx.work.impl.utils.l.a(context, SystemJobService.class, true);
        androidx.work.r.e().a(j.f12609a, "Created SystemJobScheduler and enabled SystemJobService");
        return kotlin.collections.a0.j(dVar, new androidx.work.impl.background.greedy.c(context, bVar, kVar, eVar, new androidx.work.impl.model.m(eVar, aVar), aVar));
    }
}
