package io.ktor.utils.io;

import kotlin.text.CharsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements e {
    public final kotlinx.coroutines.m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f86383c;

    public f(kotlinx.coroutines.m mVar) {
        this.b = mVar;
        String property = System.getProperty("io.ktor.development");
        if (property == null || !Boolean.parseBoolean(property)) {
            return;
        }
        String string = Integer.toString(mVar.hashCode(), CharsKt.checkRadix(16));
        string.getClass();
        Throwable th = new Throwable("WriteTask 0x".concat(string));
        kotlin.e.b(th);
        this.f86383c = th;
    }

    @Override // io.ktor.utils.io.e
    public final Throwable b() {
        return this.f86383c;
    }

    @Override // io.ktor.utils.io.e
    public final kotlin.coroutines.d c() {
        return this.b;
    }
}
