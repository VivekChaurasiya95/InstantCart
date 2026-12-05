package io.ktor.client.plugins;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final org.slf4j.b f86008a = org.slf4j.d.c("io.ktor.client.plugins.defaultTransformers");

    public static final void a(io.ktor.client.a aVar) {
        aVar.getClass();
        aVar.f85793d.f(io.ktor.client.request.e.f86057j, new DefaultTransformKt$defaultTransformers$1(3, null));
        io.ktor.client.statement.b bVar = aVar.f85794e;
        androidx.camera.camera2.internal.compat.workaround.b bVar2 = io.ktor.client.statement.b.f86092k;
        bVar.f(bVar2, new DefaultTransformKt$defaultTransformers$2(aVar, null));
        bVar.f(bVar2, new DefaultTransformersJvmKt$platformResponseDefaultTransformers$1(3, null));
    }
}
