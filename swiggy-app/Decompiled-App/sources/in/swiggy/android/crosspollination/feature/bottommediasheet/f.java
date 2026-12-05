package in.swiggy.android.crosspollination.feature.bottommediasheet;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39142a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i2) {
        this.f39142a = i2;
        this.b = obj;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int i2 = this.f39142a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                g.a((g) obj);
                break;
            default:
                view.getClass();
                windowInsets.getClass();
                ((in.swiggy.android.feature.dbbpopup.provider.g) obj).a();
                break;
        }
        return windowInsets;
    }
}
