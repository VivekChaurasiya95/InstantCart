package androidx.viewpager2.widget;

import androidx.recyclerview.widget.x0;
import androidx.work.impl.model.o;

/* JADX INFO: loaded from: classes.dex */
public final class f extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12313a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i2) {
        this.f12313a = i2;
        this.b = obj;
    }

    @Override // androidx.recyclerview.widget.x0
    public final void a() {
        int i2 = this.f12313a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) obj;
                viewPager2.f12279e = true;
                viewPager2.f12286l.f12311l = true;
                break;
            default:
                ((o) obj).m();
                break;
        }
    }

    @Override // androidx.recyclerview.widget.x0
    public final void b() {
        a();
    }

    @Override // androidx.recyclerview.widget.x0
    public final void c(int i2, int i3, Object obj) {
        a();
    }

    @Override // androidx.recyclerview.widget.x0
    public final void d(int i2, int i3) {
        a();
    }

    @Override // androidx.recyclerview.widget.x0
    public final void e(int i2, int i3) {
        a();
    }

    @Override // androidx.recyclerview.widget.x0
    public final void f(int i2, int i3) {
        a();
    }
}
