package androidx.compose.ui.platform;

import android.os.Looper;
import android.view.Choreographer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends ThreadLocal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8075a;

    public /* synthetic */ k0(int i2) {
        this.f8075a = i2;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f8075a) {
            case 0:
                Choreographer choreographer = Choreographer.getInstance();
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper != null) {
                    m0 m0Var = new m0(choreographer, com.facebook.appevents.internal.e.k(looperMyLooper));
                    return m0Var.plus(m0Var.f8094j);
                }
                defpackage.e.f("no Looper on this thread");
                return null;
            case 1:
                return Charset.forName("UTF-8").newDecoder();
            case 2:
                return Charset.forName("UTF-8");
            default:
                return 0L;
        }
    }
}
