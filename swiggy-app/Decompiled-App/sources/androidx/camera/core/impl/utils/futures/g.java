package androidx.camera.core.impl.utils.futures;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements androidx.concurrent.futures.k, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1586a;
    public final /* synthetic */ com.google.common.util.concurrent.j b;

    public /* synthetic */ g(com.google.common.util.concurrent.j jVar, int i2) {
        this.f1586a = i2;
        this.b = jVar;
    }

    @Override // androidx.camera.core.impl.utils.futures.a
    public com.google.common.util.concurrent.j apply(Object obj) {
        int i2 = this.f1586a;
        com.google.common.util.concurrent.j jVar = this.b;
        switch (i2) {
            case 2:
                return ((androidx.camera.core.imagecapture.h) jVar.get()).a();
            default:
                return ((androidx.camera.core.imagecapture.h) jVar.get()).b();
        }
    }

    @Override // androidx.concurrent.futures.k
    public Object attachCompleter(androidx.concurrent.futures.j jVar) {
        int i2 = this.f1586a;
        com.google.common.util.concurrent.j jVar2 = this.b;
        switch (i2) {
            case 0:
                jVar2.addListener(new i(jVar, 0), in.swiggy.android.dodineoutwidgets.di.a.m());
                return "transformVoidFuture [" + jVar2 + "]";
            default:
                k.e(false, jVar2, jVar, in.swiggy.android.dodineoutwidgets.di.a.m());
                return "nonCancellationPropagating[" + jVar2 + "]";
        }
    }
}
