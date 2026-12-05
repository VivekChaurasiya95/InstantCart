package androidx.viewpager2.widget;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class g extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12314a;
    public final Object b;

    public g() {
        this.f12314a = 2;
        this.b = new ArrayList(3);
    }

    @Override // androidx.viewpager2.widget.j
    public void a(int i2) {
        int i3 = this.f12314a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                if (i2 == 0) {
                    ((ViewPager2) obj).l();
                }
                break;
            case 2:
                try {
                    Iterator it = ((ArrayList) obj).iterator();
                    while (it.hasNext()) {
                        ((j) it.next()).a(i2);
                    }
                } catch (ConcurrentModificationException e2) {
                    kotlinx.io.a.l("Adding and removing callbacks during dispatch to callbacks is not supported", e2);
                    return;
                }
                break;
        }
    }

    @Override // androidx.viewpager2.widget.j
    public void b(int i2, float f2, int i3) {
        switch (this.f12314a) {
            case 2:
                try {
                    Iterator it = ((ArrayList) this.b).iterator();
                    while (it.hasNext()) {
                        ((j) it.next()).b(i2, f2, i3);
                    }
                } catch (ConcurrentModificationException e2) {
                    kotlinx.io.a.l("Adding and removing callbacks during dispatch to callbacks is not supported", e2);
                    return;
                }
                break;
        }
    }

    @Override // androidx.viewpager2.widget.j
    public final void c(int i2) {
        int i3 = this.f12314a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) obj;
                if (viewPager2.f12278d != i2) {
                    viewPager2.f12278d = i2;
                    viewPager2.t.m();
                }
                break;
            case 1:
                ViewPager2 viewPager3 = (ViewPager2) obj;
                viewPager3.clearFocus();
                if (viewPager3.hasFocus()) {
                    viewPager3.f12284j.requestFocus(2);
                }
                break;
            default:
                try {
                    Iterator it = ((ArrayList) obj).iterator();
                    while (it.hasNext()) {
                        ((j) it.next()).c(i2);
                    }
                } catch (ConcurrentModificationException e2) {
                    kotlinx.io.a.l("Adding and removing callbacks during dispatch to callbacks is not supported", e2);
                    return;
                }
                break;
        }
    }

    public /* synthetic */ g(ViewPager2 viewPager2, int i2) {
        this.f12314a = i2;
        this.b = viewPager2;
    }
}
