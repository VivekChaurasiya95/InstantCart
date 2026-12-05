package com.oplus.flashbacksdk;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f25079a;

    public i(m mVar) {
        this.f25079a = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f25079a.b) {
            while (this.f25079a.f25085d) {
                this.f25079a.b.wait();
                if (this.f25079a.f25086e) {
                    Iterator it = this.f25079a.f25084c.iterator();
                    it.getClass();
                    while (it.hasNext()) {
                        ((Function0) it.next()).invoke();
                        it.remove();
                    }
                }
            }
        }
    }
}
