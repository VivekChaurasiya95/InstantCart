package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 implements androidx.camera.core.impl.utils.futures.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1483a;
    public final /* synthetic */ androidx.concurrent.futures.j b;

    public /* synthetic */ j0(androidx.concurrent.futures.j jVar, int i2) {
        this.f1483a = i2;
        this.b = jVar;
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public final void onFailure(Throwable th) {
        int i2 = this.f1483a;
        androidx.concurrent.futures.j jVar = this.b;
        switch (i2) {
            case 0:
                if (!(th instanceof TimeoutException)) {
                    jVar.b(Collections.EMPTY_LIST);
                } else {
                    jVar.d(th);
                }
                break;
            default:
                jVar.d(th);
                break;
        }
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public final void onSuccess(Object obj) {
        int i2 = this.f1483a;
        androidx.concurrent.futures.j jVar = this.b;
        switch (i2) {
            case 0:
                List list = (List) obj;
                list.getClass();
                jVar.b(new ArrayList(list));
                break;
            default:
                try {
                    jVar.b(obj);
                } catch (Throwable th) {
                    jVar.d(th);
                    return;
                }
                break;
        }
    }
}
