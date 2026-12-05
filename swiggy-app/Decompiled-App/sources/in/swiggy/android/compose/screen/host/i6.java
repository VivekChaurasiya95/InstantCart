package in.swiggy.android.compose.screen.host;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final class i6 implements androidx.compose.runtime.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35046a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i6(Object obj, int i2) {
        this.f35046a = i2;
        this.b = obj;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() {
        ViewTreeObserver viewTreeObserver;
        int i2 = this.f35046a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                x7 x7Var = (x7) obj;
                kotlinx.coroutines.n.h(x7Var.f35871g, null);
                x7Var.f35872h.c();
                x7Var.b();
                x7Var.f35875k = null;
                x7Var.r = false;
                x7Var.p = false;
                FragmentManager fragmentManager = x7Var.f35877m;
                if (fragmentManager != null) {
                    fragmentManager.unregisterFragmentLifecycleCallbacks(x7Var.q);
                }
                x7Var.f35877m = null;
                x7Var.n.clear();
                x7Var.o = false;
                x7Var.f35874j = null;
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                in.swiggy.android.instamart_tooltip_kit.u.D();
                break;
            case 1:
                ((lc) obj).invoke();
                break;
            case 2:
                ((androidx.compose.runtime.h1) obj).setValue(Boolean.FALSE);
                break;
            case 3:
                ((Function0) obj).invoke();
                break;
            default:
                ig igVar = (ig) obj;
                igVar.f35076h.c();
                igVar.f();
                igVar.f35077i.clear();
                igVar.f35078j.clear();
                igVar.f35079k.clear();
                igVar.x = false;
                igVar.f35075g.invoke(Boolean.FALSE);
                View view = igVar.f35080l;
                if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
                    if (!viewTreeObserver.isAlive()) {
                        viewTreeObserver = null;
                    }
                    if (viewTreeObserver != null) {
                        viewTreeObserver.removeOnWindowFocusChangeListener(igVar.y);
                    }
                }
                igVar.f35080l = null;
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                in.swiggy.android.instamart_tooltip_kit.u.D();
                break;
        }
    }
}
