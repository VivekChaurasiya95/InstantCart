package io.ktor.client.request;

import io.ktor.http.Url;
import io.ktor.http.q;
import io.ktor.http.r;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
public interface b extends q, d0 {
    io.ktor.client.call.a J2();

    io.ktor.util.e getAttributes();

    default CoroutineContext getCoroutineContext() {
        return J2().getCoroutineContext();
    }

    r getMethod();

    Url getUrl();
}
