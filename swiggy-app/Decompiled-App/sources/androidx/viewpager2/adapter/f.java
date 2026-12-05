package androidx.viewpager2.adapter;

import androidx.recyclerview.widget.x0;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12261a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i2) {
        this.f12261a = i2;
        this.b = obj;
    }

    @Override // androidx.recyclerview.widget.x0
    public final void a() {
        int i2 = this.f12261a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((h) obj).d(true);
                break;
            case 1:
                ((androidx.browser.customtabs.d) obj).k();
                break;
            case 2:
                ((in.swiggy.android.feature.listing.decorations.c) obj).b = null;
                break;
            default:
                ViewPager2 viewPager2 = (ViewPager2) ((WeakReference) obj).get();
                if (viewPager2 != null) {
                    in.swiggy.android.dodineoutwidgets.di.a.U(viewPager2, 0);
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.x0
    public void b() {
        switch (this.f12261a) {
            case 0:
                a();
                break;
            case 1:
                ((androidx.browser.customtabs.d) this.b).k();
                break;
        }
    }

    @Override // androidx.recyclerview.widget.x0
    public void c(int i2, int i3, Object obj) {
        switch (this.f12261a) {
            case 0:
                a();
                break;
            case 1:
                ((androidx.browser.customtabs.d) this.b).k();
                break;
            default:
                super.c(i2, i3, obj);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.x0
    public void d(int i2, int i3) {
        switch (this.f12261a) {
            case 0:
                a();
                break;
            case 1:
                ((androidx.browser.customtabs.d) this.b).k();
                break;
        }
    }

    @Override // androidx.recyclerview.widget.x0
    public void e(int i2, int i3) {
        switch (this.f12261a) {
            case 0:
                a();
                break;
            case 1:
                ((androidx.browser.customtabs.d) this.b).k();
                break;
        }
    }

    @Override // androidx.recyclerview.widget.x0
    public void f(int i2, int i3) {
        switch (this.f12261a) {
            case 0:
                a();
                break;
            case 1:
                ((androidx.browser.customtabs.d) this.b).k();
                break;
        }
    }
}
