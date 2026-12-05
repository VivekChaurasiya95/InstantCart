package androidx.databinding;

import android.os.Build;
import android.view.View;
import androidx.core.view.k2;
import androidx.core.view.p0;
import androidx.core.view.x0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class u implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10134a;

    public /* synthetic */ u(int i2) {
        this.f10134a = i2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f10134a) {
            case 0:
                z.l(view).b.run();
                view.removeOnAttachStateChangeListener(this);
                break;
            case 1:
                view.getClass();
                view.removeOnAttachStateChangeListener(this);
                if (Build.VERSION.SDK_INT > 27) {
                    view.requestApplyInsets();
                } else {
                    WeakHashMap weakHashMap = x0.f10008a;
                    k2 k2VarA = p0.a(view);
                    if (k2VarA == null) {
                        view.requestApplyInsets();
                    } else {
                        x0.d(view, k2VarA);
                    }
                }
                break;
            default:
                view.getClass();
                view.removeOnAttachStateChangeListener(this);
                if (Build.VERSION.SDK_INT > 27) {
                    view.requestApplyInsets();
                } else {
                    WeakHashMap weakHashMap2 = x0.f10008a;
                    k2 k2VarA2 = p0.a(view);
                    if (k2VarA2 == null) {
                        view.requestApplyInsets();
                    } else {
                        x0.d(view, k2VarA2);
                    }
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f10134a) {
            case 0:
                break;
            case 1:
                view.getClass();
                break;
            default:
                view.getClass();
                break;
        }
    }

    private final void a(View view) {
    }
}
