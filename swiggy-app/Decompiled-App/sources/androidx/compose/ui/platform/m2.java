package androidx.compose.ui.platform;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
public final class m2 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8096a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8097c;

    public /* synthetic */ m2(int i2, View view, Object obj) {
        this.f8096a = i2;
        this.b = view;
        this.f8097c = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f8096a) {
            case 0:
                a aVar = (a) this.b;
                LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(aVar);
                if (lifecycleOwner == null) {
                    androidx.compose.ui.internal.a.d("View tree for " + aVar + " has no ViewTreeLifecycleOwner");
                    androidx.work.impl.model.p.e();
                } else {
                    ((Ref$ObjectRef) this.f8097c).f87429a = q2.a(aVar, lifecycleOwner.getLifecycle());
                    aVar.removeOnAttachStateChangeListener(this);
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f8096a) {
            case 0:
                break;
            default:
                this.b.removeOnAttachStateChangeListener(this);
                ((androidx.compose.runtime.d2) this.f8097c).A();
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
