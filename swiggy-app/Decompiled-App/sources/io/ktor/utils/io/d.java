package io.ktor.utils.io;

import kotlin.text.CharsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements e {
    public final kotlinx.coroutines.m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f86382c;

    public d(kotlinx.coroutines.m mVar) {
        this.b = mVar;
        String property = System.getProperty("io.ktor.development");
        if (property == null || !Boolean.parseBoolean(property)) {
            return;
        }
        String string = Integer.toString(mVar.hashCode(), CharsKt.checkRadix(16));
        string.getClass();
        Throwable th = new Throwable("ReadTask 0x".concat(string));
        kotlin.e.b(th);
        this.f86382c = th;
    }

    @Override // io.ktor.utils.io.e
    public final Throwable b() {
        return this.f86382c;
    }

    @Override // io.ktor.utils.io.e
    public final kotlin.coroutines.d c() {
        return this.b;
    }
}
