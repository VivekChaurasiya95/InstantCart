package androidx.camera.core.impl;

import androidx.lifecycle.LiveData;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public interface u {
    int a();

    String b();

    int c();

    f1 d();

    List e(int i2);

    void f(j jVar);

    LiveData g();

    default u getImplementation() {
        return this;
    }

    String h();

    int i(int i2);

    void j(Executor executor, androidx.camera.camera2.internal.n nVar);
}
