package io.ktor.client.plugins.api;

import java.io.Closeable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.ktor.util.a f85985a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f85986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Function0 f85987d;

    public d(io.ktor.util.a aVar, Object obj, Function1 function1) {
        aVar.getClass();
        obj.getClass();
        this.f85985a = aVar;
        this.b = obj;
        this.f85986c = function1;
        this.f85987d = new in.swiggy.klytics.transformer.b(24);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f85987d.invoke();
    }
}
