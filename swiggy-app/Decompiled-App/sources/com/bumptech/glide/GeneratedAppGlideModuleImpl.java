package com.bumptech.glide;

import android.content.Context;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.commonsui.glide.GlideModuleConfiguration;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GlideModuleConfiguration f14977a = new GlideModuleConfiguration();

    public GeneratedAppGlideModuleImpl(Context context) {
        if (Log.isLoggable("Glide", 3)) {
            LogInstrumentation.d("Glide", "Discovered AppGlideModule from annotation: in.swiggy.android.commonsui.glide.GlideModuleConfiguration");
            LogInstrumentation.d("Glide", "Discovered LibraryGlideModule from annotation: com.bumptech.glide.integration.avif.AvifGlideModule");
            LogInstrumentation.d("Glide", "Discovered LibraryGlideModule from annotation: com.bumptech.glide.integration.okhttp3.OkHttpLibraryGlideModule");
        }
    }

    @Override // kotlin.jvm.internal.u
    public final boolean I() {
        this.f14977a.getClass();
        return false;
    }

    @Override // kotlin.jvm.internal.u
    public final void X(Context context, c cVar, j jVar) {
        com.bumptech.glide.integration.avif.a aVar = new com.bumptech.glide.integration.avif.a(cVar.f14980a);
        jVar.h(ByteBuffer.class, aVar);
        jVar.h(InputStream.class, new com.bumptech.glide.integration.avif.b(jVar.e(), aVar, cVar.f14982d));
        jVar.k(new com.bumptech.glide.integration.okhttp3.b());
        this.f14977a.X(context, cVar, jVar);
    }

    @Override // kotlin.jvm.internal.u
    public final void e(Context context, g gVar) {
        this.f14977a.e(context, gVar);
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    public final Set l0() {
        return Collections.EMPTY_SET;
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    public final com.google.android.material.shape.e m0() {
        return new com.google.android.material.shape.e(10);
    }
}
