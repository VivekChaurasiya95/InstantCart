package androidx.camera.camera2.internal;

import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1056a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1058d;

    public e0(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z) {
        this.f1056a = 1;
        this.f1058d = swipeDismissBehavior;
        this.f1057c = view;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.dynamic.d dVar;
        int i2 = this.f1056a;
        Object obj = this.f1057c;
        switch (i2) {
            case 0:
                ((Executor) obj).execute(new x(this, 1));
                break;
            default:
                View view = (View) obj;
                SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.f1058d;
                androidx.customview.widget.e eVar = swipeDismissBehavior.f21922a;
                if (eVar != null && eVar.f()) {
                    WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                    view.postOnAnimation(this);
                    break;
                } else if (this.b && (dVar = swipeDismissBehavior.b) != null) {
                    dVar.o(view);
                    break;
                }
                break;
        }
    }

    public e0(f0 f0Var, androidx.camera.core.impl.utils.executor.k kVar) {
        this.f1056a = 0;
        this.f1058d = f0Var;
        this.b = false;
        this.f1057c = kVar;
    }
}
