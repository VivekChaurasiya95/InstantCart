package androidx.concurrent.futures;

import java.util.concurrent.ExecutionException;
import kotlin.Result;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8888a;
    public final com.google.common.util.concurrent.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.m f8889c;

    public s(com.google.common.util.concurrent.j jVar, kotlinx.coroutines.m mVar, int i2) {
        this.f8888a = i2;
        switch (i2) {
            case 1:
                jVar.getClass();
                this.b = jVar;
                this.f8889c = mVar;
                break;
            default:
                this.b = jVar;
                this.f8889c = mVar;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f8888a;
        kotlinx.coroutines.m mVar = this.f8889c;
        com.google.common.util.concurrent.j jVar = this.b;
        switch (i2) {
            case 0:
                if (jVar.isCancelled()) {
                    mVar.b(null);
                    return;
                }
                try {
                    kotlin.k kVar = Result.b;
                    mVar.resumeWith(i.getUninterruptibly(jVar));
                    return;
                } catch (ExecutionException e2) {
                    kotlin.k kVar2 = Result.b;
                    Throwable cause = e2.getCause();
                    cause.getClass();
                    mVar.resumeWith(new Result.Failure(cause));
                    return;
                }
            default:
                if (jVar.isCancelled()) {
                    mVar.b(null);
                    return;
                }
                try {
                    kotlin.k kVar3 = Result.b;
                    boolean z = false;
                    while (true) {
                        try {
                            Object obj = jVar.get();
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                            mVar.resumeWith(obj);
                            return;
                        } catch (InterruptedException unused) {
                            z = true;
                        } catch (Throwable th) {
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    }
                } catch (ExecutionException e3) {
                    kotlin.k kVar4 = Result.b;
                    Throwable cause2 = e3.getCause();
                    cause2.getClass();
                    mVar.resumeWith(new Result.Failure(cause2));
                    return;
                }
                break;
        }
    }
}
