package io.ktor.client.engine.okhttp;

import io.ktor.utils.io.m;
import java.io.IOException;
import kotlin.coroutines.CoroutineContext;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.x;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends RequestBody {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineContext f85878a;
    public final Long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget_item_textbanner.c f85879c;

    public g(CoroutineContext coroutineContext, Long l2, in.swiggy.android.widget_item_textbanner.c cVar) {
        coroutineContext.getClass();
        this.f85878a = coroutineContext;
        this.b = l2;
        this.f85879c = cVar;
    }

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        Long l2 = this.b;
        if (l2 != null) {
            return l2.longValue();
        }
        return -1L;
    }

    @Override // okhttp3.RequestBody
    /* JADX INFO: renamed from: contentType */
    public final MediaType getContentType() {
        return null;
    }

    @Override // okhttp3.RequestBody
    public final boolean isDuplex() {
        return false;
    }

    @Override // okhttp3.RequestBody
    public final boolean isOneShot() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // okhttp3.RequestBody
    public final void writeTo(okio.g gVar) throws IOException {
        ?? r5;
        gVar.getClass();
        try {
            m mVar = (m) this.f85879c.invoke();
            mVar.getClass();
            x xVarG0 = com.facebook.internal.x.G0(new io.ktor.utils.io.jvm.javaio.a(mVar));
            Long th = null;
            try {
                Long lValueOf = Long.valueOf(gVar.T(xVarG0));
                try {
                    xVarG0.close();
                } catch (Throwable th2) {
                    th = th2;
                }
                Long l2 = th;
                th = lValueOf;
                r5 = l2;
            } catch (Throwable th3) {
                try {
                    xVarG0.close();
                    r5 = th3;
                } catch (Throwable th4) {
                    kotlin.e.a(th3, th4);
                    r5 = th3;
                }
            }
            if (r5 != 0) {
                throw r5;
            }
            th.getClass();
        } catch (IOException e2) {
            throw e2;
        } catch (Throwable th5) {
            throw new StreamAdapterIOException(th5);
        }
    }
}
