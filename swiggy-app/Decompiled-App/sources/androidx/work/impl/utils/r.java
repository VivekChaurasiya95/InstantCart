package androidx.work.impl.utils;

import android.content.Context;
import android.os.Build;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f12770a = androidx.work.r.g("WorkForegroundRunnable");

    public static final Object a(Context context, androidx.work.impl.model.s sVar, androidx.work.q qVar, s sVar2, androidx.work.impl.utils.taskexecutor.c cVar, kotlin.coroutines.d dVar) throws Throwable {
        if (!sVar.q || Build.VERSION.SDK_INT >= 31) {
            return Unit.f87273a;
        }
        androidx.work.impl.utils.taskexecutor.b bVar = cVar.f12778d;
        bVar.getClass();
        Object objD = kotlinx.coroutines.n.D(kotlinx.coroutines.n.p(bVar), new WorkForegroundKt$workForeground$2(qVar, sVar, sVar2, context, null), dVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }
}
