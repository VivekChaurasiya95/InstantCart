package in.swiggy.address.utils;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.runtime.h1;
import androidx.constraintlayout.motion.widget.u;
import androidx.core.view.k2;
import androidx.core.view.p0;
import androidx.core.view.x0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28930a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28931c;

    public /* synthetic */ e(int i2, Object obj, Object obj2) {
        this.f28930a = i2;
        this.b = obj;
        this.f28931c = obj2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        int i2 = this.f28930a;
        Object obj = this.f28931c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                h1 h1Var = (h1) obj;
                WeakHashMap weakHashMap = x0.f10008a;
                k2 k2VarA = p0.a((View) obj2);
                boolean z = false;
                if (k2VarA != null && k2VarA.f9964a.q(8)) {
                    z = true;
                }
                h1Var.setValue(Boolean.valueOf(z));
                break;
            default:
                ((u) obj2).k();
                ((in.swiggy.android.feature.home.b) obj).invoke();
                break;
        }
        return true;
    }
}
