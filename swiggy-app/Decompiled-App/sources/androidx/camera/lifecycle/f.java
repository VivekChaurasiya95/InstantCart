package androidx.camera.lifecycle;

import com.google.common.util.concurrent.j;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements androidx.camera.core.impl.utils.futures.a, androidx.arch.core.util.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f1968a;

    @Override // androidx.camera.core.impl.utils.futures.a
    public j apply(Object obj) {
        h hVar = h.f1969g;
        return (j) ((ProcessCameraProvider$getOrCreateCameraXInstance$1$1$1$future$1) this.f1968a).invoke(obj);
    }

    @Override // androidx.arch.core.util.a
    /* JADX INFO: renamed from: apply, reason: collision with other method in class */
    public Object mo2apply(Object obj) {
        return (h) ((ProcessCameraProvider$Companion$getInstance$1) this.f1968a).invoke(obj);
    }
}
