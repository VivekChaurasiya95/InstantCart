package io.ktor.util.pipeline;

import kotlin.Result;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements kotlin.coroutines.d, kotlin.coroutines.jvm.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f86297a = Integer.MIN_VALUE;
    public final /* synthetic */ k b;

    public j(k kVar) {
        this.b = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.b
    public final kotlin.coroutines.jvm.internal.b getCallerFrame() {
        kotlin.coroutines.d dVar = i.f86296a;
        int i2 = this.f86297a;
        k kVar = this.b;
        if (i2 == Integer.MIN_VALUE) {
            this.f86297a = kVar.f86301f;
        }
        int i3 = this.f86297a;
        if (i3 < 0) {
            this.f86297a = Integer.MIN_VALUE;
            dVar = null;
        } else {
            try {
                kotlin.coroutines.d dVar2 = kVar.f86300e[i3];
                if (dVar2 != null) {
                    this.f86297a = i3 - 1;
                    dVar = dVar2;
                }
            } catch (Throwable unused) {
            }
        }
        if (dVar instanceof kotlin.coroutines.jvm.internal.b) {
            return (kotlin.coroutines.jvm.internal.b) dVar;
        }
        return null;
    }

    @Override // kotlin.coroutines.d
    public final CoroutineContext getContext() {
        k kVar = this.b;
        for (int i2 = kVar.f86301f; -1 < i2; i2--) {
            kotlin.coroutines.d dVar = kVar.f86300e[i2];
            if (dVar != this && dVar != null) {
                return dVar.getContext();
            }
        }
        defpackage.e.f("Not started");
        return null;
    }

    @Override // kotlin.coroutines.d
    public final void resumeWith(Object obj) {
        Throwable thA = Result.a(obj);
        k kVar = this.b;
        if (thA != null) {
            kVar.f(new Result.Failure(thA));
        } else {
            kVar.e(false);
        }
    }
}
