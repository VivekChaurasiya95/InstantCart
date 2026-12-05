package io.ktor.utils.io.jvm.javaio;

import io.ktor.utils.io.m;
import io.ktor.utils.io.n;
import java.io.InputStream;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f86405a;

    public a(m mVar) {
        this.f86405a = mVar;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        n.a(this.f86405a);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws Throwable {
        bArr.getClass();
        m mVar = this.f86405a;
        if (mVar.h()) {
            return -1;
        }
        if (mVar.f().g()) {
            kotlinx.coroutines.n.z(EmptyCoroutineContext.f87364a, new BlockingKt$toInputStream$1$blockingWait$1(mVar, null));
        }
        kotlinx.io.b bVarF = mVar.f();
        bVarF.getClass();
        int iD = mVar.f().d(i2, bArr, Math.min((int) bVarF.f88432c, i3) + i2);
        if (iD >= 0) {
            return iD;
        }
        return mVar.h() ? -1 : 0;
    }

    @Override // java.io.InputStream
    public final int read() throws Throwable {
        m mVar = this.f86405a;
        if (mVar.h()) {
            return -1;
        }
        if (mVar.f().g()) {
            kotlinx.coroutines.n.z(EmptyCoroutineContext.f87364a, new BlockingKt$toInputStream$1$blockingWait$1(mVar, null));
        }
        if (mVar.h()) {
            return -1;
        }
        return mVar.f().readByte() & 255;
    }
}
