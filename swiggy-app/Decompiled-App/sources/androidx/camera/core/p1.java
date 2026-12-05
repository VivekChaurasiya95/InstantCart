package androidx.camera.core;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.OutputStream;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class p1 implements androidx.camera.core.impl.utils.futures.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1733a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f1735d;

    public p1(File file, ByteArrayOutputStream byteArrayOutputStream) {
        this.f1733a = 1;
        this.b = file;
        this.f1734c = byteArrayOutputStream;
        this.f1735d = new z0(2);
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public void onFailure(Throwable th) {
        boolean z = th instanceof CancellationException;
        androidx.concurrent.futures.j jVar = (androidx.concurrent.futures.j) this.f1734c;
        if (z) {
            in.swiggy.android.feature.logout.a.o(jVar.d(new SurfaceRequest$RequestCancelledException(((String) this.f1735d).concat(" cancelled."), th)), null);
        } else {
            jVar.b(null);
        }
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public void onSuccess(Object obj) {
        androidx.camera.core.impl.utils.futures.k.e(true, (com.google.common.util.concurrent.j) this.b, (androidx.concurrent.futures.j) this.f1734c, in.swiggy.android.dodineoutwidgets.di.a.m());
    }

    public String toString() {
        switch (this.f1733a) {
            case 1:
                return "OutputFileOptions{mFile=" + ((File) this.b) + ", mContentResolver=null, mSaveCollection=null, mContentValues=null, mOutputStream=" + ((OutputStream) this.f1734c) + ", mMetadata=" + ((z0) this.f1735d) + "}";
            default:
                return super.toString();
        }
    }

    public p1(com.google.common.util.concurrent.j jVar, androidx.concurrent.futures.j jVar2, String str) {
        this.f1733a = 0;
        this.b = jVar;
        this.f1734c = jVar2;
        this.f1735d = str;
    }
}
