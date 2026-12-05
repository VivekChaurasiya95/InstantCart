package in.swiggy.android.splashrevamped.helper;

import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwnerKt;
import com.airbnb.lottie.j;
import com.airbnb.lottie.z;
import defpackage.w;
import in.swiggy.android.splashrevamped.fragment.SplashLocationFragmentRevamped;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64630a = 0;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(SplashLocationFragmentRevamped splashLocationFragmentRevamped) {
        this.b = splashLocationFragmentRevamped;
    }

    @Override // com.airbnb.lottie.z
    public final void onResult(Object obj) {
        String name;
        int i2 = this.f64630a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                SplashLocationFragmentRevamped splashLocationFragmentRevamped = (SplashLocationFragmentRevamped) obj2;
                j jVar = (j) obj;
                if (splashLocationFragmentRevamped.isAdded() && splashLocationFragmentRevamped.getView() != null) {
                    ((in.swiggy.android.splash_revamped.databinding.d) splashLocationFragmentRevamped.t1()).E.setComposition(jVar);
                    String strG = w.g(jVar.f14299k.width(), jVar.f14299k.height(), "H,", ":");
                    ViewGroup.LayoutParams layoutParams = ((in.swiggy.android.splash_revamped.databinding.d) splashLocationFragmentRevamped.t1()).E.getLayoutParams();
                    layoutParams.getClass();
                    ((androidx.constraintlayout.widget.e) layoutParams).G = strG;
                    ((in.swiggy.android.splash_revamped.databinding.d) splashLocationFragmentRevamped.t1()).E.j();
                    ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).O = true;
                    ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).P = true;
                    n.w(LifecycleOwnerKt.getLifecycleScope(splashLocationFragmentRevamped), null, null, new SplashAssetHelper$showDynamicLottie$1$1$1((long) jVar.b(), splashLocationFragmentRevamped, null), 3);
                    ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).n4();
                    break;
                }
                break;
            default:
                c cVar = (c) obj2;
                Throwable th = (Throwable) obj;
                if (SplashLocationFragmentRevamped.class.isAnonymousClass()) {
                    name = SplashLocationFragmentRevamped.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = "SplashLocationFragmentR";
                }
                in.swiggy.android.commons.utils.w.l(name, th);
                cVar.b();
                break;
        }
    }

    public /* synthetic */ a(SplashLocationFragmentRevamped splashLocationFragmentRevamped, c cVar) {
        this.b = cVar;
    }
}
