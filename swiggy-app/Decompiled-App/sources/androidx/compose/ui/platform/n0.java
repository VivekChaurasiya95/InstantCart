package androidx.compose.ui.platform;

import android.view.Choreographer;
import kotlin.Result;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class n0 implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.m f8099a;
    public final /* synthetic */ Function1 b;

    public n0(kotlinx.coroutines.m mVar, o0 o0Var, Function1 function1) {
        this.f8099a = mVar;
        this.b = function1;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        Object failure;
        Function1 function1 = this.b;
        try {
            kotlin.k kVar = Result.b;
            failure = function1.invoke(Long.valueOf(j2));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        this.f8099a.resumeWith(failure);
    }
}
