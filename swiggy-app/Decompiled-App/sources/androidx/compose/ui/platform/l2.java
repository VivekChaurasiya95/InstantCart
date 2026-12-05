package androidx.compose.ui.platform;

import android.view.View;
import android.view.ViewParent;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class l2 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8082a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l2(Object obj, int i2) {
        this.f8082a = i2;
        this.b = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i2 = this.f8082a;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean z;
        int i2 = this.f8082a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                a aVar = (a) obj;
                int i3 = androidx.customview.poolingcontainer.a.f10071a;
                Iterator it = androidx.core.view.c1.d(aVar).iterator();
                while (true) {
                    z = false;
                    if (it.hasNext()) {
                        Object obj2 = (ViewParent) it.next();
                        if (obj2 instanceof View) {
                            View view2 = (View) obj2;
                            view2.getClass();
                            Object tag = view2.getTag(androidx.customview.poolingcontainer.a.b);
                            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                            if (bool != null ? bool.booleanValue() : false) {
                                z = true;
                            }
                        }
                    }
                }
                if (!z) {
                    aVar.e();
                }
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((kotlinx.coroutines.u1) obj).e(null);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
