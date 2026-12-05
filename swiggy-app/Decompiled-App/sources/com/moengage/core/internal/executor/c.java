package com.moengage.core.internal.executor;

import androidx.compose.foundation.w;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24082a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f24083c;

    public /* synthetic */ c(e eVar, w wVar, int i2) {
        this.f24082a = i2;
        this.b = eVar;
        this.f24083c = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f24082a;
        Function1 function1 = this.f24083c;
        e eVar = this.b;
        switch (i2) {
            case 0:
                eVar.f24086c.run();
                function1.invoke(eVar);
                break;
            default:
                eVar.f24086c.run();
                function1.invoke(eVar);
                break;
        }
    }
}
