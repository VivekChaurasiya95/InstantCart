package androidx.compose.foundation.lazy.layout;

import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements androidx.compose.ui.layout.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f4078a;
    public final /* synthetic */ Ref$ObjectRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4079c;

    public v(w wVar, Ref$ObjectRef ref$ObjectRef, int i2) {
        this.f4078a = wVar;
        this.b = ref$ObjectRef;
        this.f4079c = i2;
    }

    @Override // androidx.compose.ui.layout.j
    public final boolean a() {
        return this.f4078a.a1((p) this.b.f87429a, this.f4079c);
    }
}
