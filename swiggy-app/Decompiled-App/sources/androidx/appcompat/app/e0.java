package androidx.appcompat.app;

import android.window.OnBackInvokedCallback;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e0 implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f244a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e0(Object obj, int i2) {
        this.f244a = i2;
        this.b = obj;
    }

    public final void onBackInvoked() {
        int i2 = this.f244a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((n0) obj).D();
                break;
            case 1:
                ((Runnable) obj).run();
                break;
            default:
                Function0 function0 = (Function0) obj;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
        }
    }
}
