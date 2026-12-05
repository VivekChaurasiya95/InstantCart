package in.swiggy.android.splashrevamped.fragment;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.splashrevamped.helper.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64620a;
    public final /* synthetic */ SplashLocationFragmentRevamped b;

    public /* synthetic */ b(SplashLocationFragmentRevamped splashLocationFragmentRevamped, int i2) {
        this.f64620a = i2;
        this.b = splashLocationFragmentRevamped;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f64620a;
        SplashLocationFragmentRevamped splashLocationFragmentRevamped = this.b;
        switch (i2) {
            case 0:
                int i3 = SplashLocationFragmentRevamped.C1;
                FragmentActivity activity = splashLocationFragmentRevamped.getActivity();
                return new in.swiggy.android.splashcommon.service.a(splashLocationFragmentRevamped, activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null, splashLocationFragmentRevamped.A1());
            case 1:
                int i4 = SplashLocationFragmentRevamped.C1;
                return new g(splashLocationFragmentRevamped, new b(splashLocationFragmentRevamped, 3));
            case 2:
                int i5 = SplashLocationFragmentRevamped.C1;
                return new in.swiggy.android.splashrevamped.helper.c(splashLocationFragmentRevamped);
            default:
                int i6 = SplashLocationFragmentRevamped.C1;
                dagger.a aVar = splashLocationFragmentRevamped.e1;
                if (aVar != null) {
                    return Boolean.valueOf(((c0) aVar.get()).h());
                }
                Intrinsics.l("swiggyDataSourceHandler");
                throw null;
        }
    }
}
