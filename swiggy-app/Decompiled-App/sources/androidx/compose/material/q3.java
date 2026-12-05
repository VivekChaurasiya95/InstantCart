package androidx.compose.material;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes3.dex */
public final class q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.sync.c f5878a = kotlinx.coroutines.sync.d.a();
    public final androidx.compose.runtime.h1 b = androidx.compose.runtime.t.p(null);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007e, code lost:
    
        if (r11 == r1) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [androidx.compose.material.q3] */
    /* JADX WARN: Type inference failed for: r7v1, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r7v4, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, String str2, SnackbarDuration snackbarDuration, kotlin.coroutines.d dVar) {
        SnackbarHostState$showSnackbar$1 snackbarHostState$showSnackbar$1;
        kotlinx.coroutines.sync.a aVar;
        if (dVar instanceof SnackbarHostState$showSnackbar$1) {
            snackbarHostState$showSnackbar$1 = (SnackbarHostState$showSnackbar$1) dVar;
            int i2 = snackbarHostState$showSnackbar$1.f5414h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                snackbarHostState$showSnackbar$1.f5414h = i2 - Integer.MIN_VALUE;
            } else {
                snackbarHostState$showSnackbar$1 = new SnackbarHostState$showSnackbar$1(this, dVar);
            }
        } else {
            snackbarHostState$showSnackbar$1 = new SnackbarHostState$showSnackbar$1(this, dVar);
        }
        Object objS = snackbarHostState$showSnackbar$1.f5412f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = snackbarHostState$showSnackbar$1.f5414h;
        androidx.compose.runtime.h1 h1Var = this.b;
        try {
            try {
                if (i3 == 0) {
                    kotlin.l.b(objS);
                    snackbarHostState$showSnackbar$1.f5408a = str;
                    snackbarHostState$showSnackbar$1.b = str2;
                    snackbarHostState$showSnackbar$1.f5409c = snackbarDuration;
                    kotlinx.coroutines.sync.c cVar = this.f5878a;
                    snackbarHostState$showSnackbar$1.f5410d = cVar;
                    snackbarHostState$showSnackbar$1.f5414h = 1;
                    Object objA = cVar.a(snackbarHostState$showSnackbar$1);
                    aVar = cVar;
                    if (objA != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i3 == 1) {
                    kotlinx.coroutines.sync.a aVar2 = snackbarHostState$showSnackbar$1.f5410d;
                    snackbarDuration = snackbarHostState$showSnackbar$1.f5409c;
                    str2 = snackbarHostState$showSnackbar$1.b;
                    str = snackbarHostState$showSnackbar$1.f5408a;
                    kotlin.l.b(objS);
                    aVar = aVar2;
                } else {
                    if (i3 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlinx.coroutines.sync.a aVar3 = snackbarHostState$showSnackbar$1.f5410d;
                    kotlin.l.b(objS);
                    this = aVar3;
                }
                h1Var = (androidx.compose.runtime.w2) h1Var;
                h1Var.setValue(null);
                this.e(null);
                return objS;
                snackbarHostState$showSnackbar$1.f5408a = str;
                snackbarHostState$showSnackbar$1.b = str2;
                snackbarHostState$showSnackbar$1.f5409c = snackbarDuration;
                snackbarHostState$showSnackbar$1.f5410d = aVar;
                snackbarHostState$showSnackbar$1.f5414h = 2;
                kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(snackbarHostState$showSnackbar$1));
                mVar.t();
                ((androidx.compose.runtime.w2) h1Var).setValue(new p3(str, str2, snackbarDuration, mVar));
                objS = mVar.s();
                this = aVar;
            } catch (Throwable th) {
                ((androidx.compose.runtime.w2) h1Var).setValue(null);
                throw th;
            }
        } catch (Throwable th2) {
            this.e(null);
            throw th2;
        }
    }
}
