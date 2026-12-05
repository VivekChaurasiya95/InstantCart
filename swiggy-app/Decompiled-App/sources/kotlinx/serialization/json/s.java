package kotlinx.serialization.json;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class s {
    public static r a(Function1 function1) {
        a aVar = b.f88604d;
        aVar.getClass();
        g gVar = new g();
        i iVar = aVar.f88605a;
        gVar.f88614a = iVar.f88623a;
        gVar.b = iVar.f88625d;
        gVar.f88615c = iVar.b;
        gVar.f88616d = iVar.f88624c;
        String str = iVar.f88626e;
        gVar.f88617e = str;
        gVar.f88618f = iVar.f88627f;
        gVar.f88619g = iVar.f88629h;
        gVar.f88620h = iVar.f88628g;
        gVar.f88621i = aVar.b;
        gVar.f88622j = iVar.f88630i;
        function1.invoke(gVar);
        if (gVar.f88616d) {
            if (!Intrinsics.e(str, "    ")) {
                for (int i2 = 0; i2 < str.length(); i2++) {
                    char cCharAt = str.charAt(i2);
                    if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\r' && cCharAt != '\n') {
                        kotlinx.io.a.q("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had ".concat(str));
                        return null;
                    }
                }
            }
        } else if (!Intrinsics.e(str, "    ")) {
            com.google.gson.internal.c.t("Indent should not be specified when default printing mode is used");
            return null;
        }
        i iVar2 = new i(gVar.f88614a, gVar.f88615c, gVar.f88616d, gVar.b, gVar.f88617e, gVar.f88618f, gVar.f88620h, gVar.f88619g, gVar.f88622j);
        com.google.android.gms.common.api.internal.e0 e0Var = gVar.f88621i;
        e0Var.getClass();
        r rVar = new r(iVar2, e0Var);
        if (e0Var != kotlinx.serialization.modules.f.f88713a) {
            e0Var.a(new androidx.camera.camera2.internal.compat.workaround.f(iVar2));
        }
        return rVar;
    }

    public static final Object b(Task task, ContinuationImpl continuationImpl) throws Exception {
        if (!task.q()) {
            kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(continuationImpl));
            mVar.t();
            task.b(kotlinx.coroutines.tasks.a.f88279a, new com.google.android.play.core.integrity.d(mVar));
            Object objS = mVar.s();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            return objS;
        }
        Exception excM = task.m();
        if (excM != null) {
            throw excM;
        }
        if (!task.p()) {
            return task.n();
        }
        throw new CancellationException("Task " + task + " was cancelled normally.");
    }
}
