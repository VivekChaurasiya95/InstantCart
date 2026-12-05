package io.ktor.client.plugins;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final io.ktor.util.a f85993a;
    public static final io.ktor.util.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final io.ktor.client.plugins.api.c f85994c;

    static {
        kotlin.jvm.internal.a0 a0VarC;
        kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(io.ktor.client.content.a.class);
        kotlin.jvm.internal.a0 a0VarC2 = null;
        try {
            a0VarC = kotlin.jvm.internal.q.c(io.ktor.client.content.a.class);
        } catch (Throwable unused) {
            a0VarC = null;
        }
        f85993a = new io.ktor.util.a("UploadProgressListenerAttributeKey", new io.ktor.util.reflect.a(fVarA, a0VarC));
        kotlin.jvm.internal.f fVarA2 = kotlin.jvm.internal.q.a(io.ktor.client.content.a.class);
        try {
            a0VarC2 = kotlin.jvm.internal.q.c(io.ktor.client.content.a.class);
        } catch (Throwable unused2) {
        }
        b = new io.ktor.util.a("DownloadProgressListenerAttributeKey", new io.ktor.util.reflect.a(fVarA2, a0VarC2));
        f85994c = new io.ktor.client.plugins.api.c("BodyProgress", new in.swiggy.klytics.transformer.b(25), new a(0));
    }
}
