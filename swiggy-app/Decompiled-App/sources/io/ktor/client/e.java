package io.ktor.client;

import io.ktor.client.engine.okhttp.OkHttpEngineContainer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import kotlin.sequences.q;
import kotlin.sequences.s;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final io.ktor.client.engine.okhttp.a f85827a;

    static {
        try {
            Iterator it = Arrays.asList(new OkHttpEngineContainer()).iterator();
            it.getClass();
            if (((d) s.h(q.b(it))) != null) {
                f85827a = io.ktor.client.engine.okhttp.a.f85867a;
            } else {
                defpackage.e.f("Failed to find HTTP client engine implementation: consider adding client engine dependency. See https://ktor.io/docs/http-client-engines.html");
            }
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
