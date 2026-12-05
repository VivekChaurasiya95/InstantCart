package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.i1;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class e extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f12301a;
    public final ViewPager2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f12302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayoutManager f12303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12305f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f12306g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12307h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12308i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f12309j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f12310k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f12311l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f12312m;

    public e(ViewPager2 viewPager2) {
        this.b = viewPager2;
        m mVar = viewPager2.f12284j;
        this.f12302c = mVar;
        this.f12303d = (LinearLayoutManager) mVar.getLayoutManager();
        this.f12306g = new d();
        g();
    }

    @Override // androidx.recyclerview.widget.i1
    public final void c(RecyclerView recyclerView, int i2) {
        g gVar;
        int i3 = this.f12304e;
        if (!(i3 == 1 && this.f12305f == 1) && i2 == 1) {
            h(false);
            return;
        }
        if ((i3 == 1 || i3 == 4) && i2 == 2) {
            if (this.f12310k) {
                f(2);
                this.f12309j = true;
                return;
            }
            return;
        }
        d dVar = this.f12306g;
        if ((i3 == 1 || i3 == 4) && i2 == 0) {
            i();
            if (!this.f12310k) {
                int i4 = dVar.f12299a;
                if (i4 != -1 && (gVar = this.f12301a) != null) {
                    gVar.b(i4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0);
                }
            } else if (dVar.f12300c == 0) {
                int i5 = this.f12307h;
                int i6 = dVar.f12299a;
                if (i5 != i6) {
                    e(i6);
                }
            }
            f(0);
            g();
        }
        if (this.f12304e == 2 && i2 == 0 && this.f12311l) {
            i();
            if (dVar.f12300c == 0) {
                int i7 = this.f12308i;
                int i8 = dVar.f12299a;
                if (i7 != i8) {
                    if (i8 == -1) {
                        i8 = 0;
                    }
                    e(i8);
                }
                f(0);
                g();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    @Override // androidx.recyclerview.widget.i1
    public final void d(RecyclerView recyclerView, int i2, int i3) {
        int i4;
        this.f12310k = true;
        i();
        boolean z = this.f12309j;
        d dVar = this.f12306g;
        if (z) {
            this.f12309j = false;
            if (i3 <= 0) {
                if (i3 == 0) {
                    if ((i2 < 0) == (this.b.f12281g.R() == 1)) {
                        if (dVar.f12300c != 0) {
                            i4 = dVar.f12299a + 1;
                        }
                    }
                }
                i4 = dVar.f12299a;
            } else if (dVar.f12300c != 0) {
                i4 = dVar.f12299a + 1;
            } else {
                i4 = dVar.f12299a;
            }
            this.f12308i = i4;
            if (this.f12307h != i4) {
                e(i4);
            }
        } else if (this.f12304e == 0) {
            int i5 = dVar.f12299a;
            if (i5 == -1) {
                i5 = 0;
            }
            e(i5);
        }
        int i6 = dVar.f12299a;
        if (i6 == -1) {
            i6 = 0;
        }
        float f2 = dVar.b;
        int i7 = dVar.f12300c;
        g gVar = this.f12301a;
        if (gVar != null) {
            gVar.b(i6, f2, i7);
        }
        int i8 = dVar.f12299a;
        int i9 = this.f12308i;
        if ((i8 == i9 || i9 == -1) && dVar.f12300c == 0 && this.f12305f != 1) {
            f(0);
            g();
        }
    }

    public final void e(int i2) {
        g gVar = this.f12301a;
        if (gVar != null) {
            gVar.c(i2);
        }
    }

    public final void f(int i2) {
        if ((this.f12304e == 3 && this.f12305f == 0) || this.f12305f == i2) {
            return;
        }
        this.f12305f = i2;
        g gVar = this.f12301a;
        if (gVar != null) {
            gVar.a(i2);
        }
    }

    public final void g() {
        this.f12304e = 0;
        this.f12305f = 0;
        d dVar = this.f12306g;
        dVar.f12299a = -1;
        dVar.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        dVar.f12300c = 0;
        this.f12307h = -1;
        this.f12308i = -1;
        this.f12309j = false;
        this.f12310k = false;
        this.f12312m = false;
        this.f12311l = false;
    }

    public final void h(boolean z) {
        this.f12312m = z;
        this.f12304e = z ? 4 : 1;
        int i2 = this.f12308i;
        if (i2 != -1) {
            this.f12307h = i2;
            this.f12308i = -1;
        } else if (this.f12307h == -1) {
            this.f12307h = this.f12303d.b1();
        }
        f(1);
    }

    public final void i() {
        int top;
        LinearLayoutManager linearLayoutManager = this.f12303d;
        int iB1 = linearLayoutManager.b1();
        d dVar = this.f12306g;
        dVar.f12299a = iB1;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (iB1 == -1) {
            dVar.f12299a = -1;
            dVar.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            dVar.f12300c = 0;
            return;
        }
        View viewC = linearLayoutManager.C(iB1);
        if (viewC == null) {
            dVar.f12299a = -1;
            dVar.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            dVar.f12300c = 0;
            return;
        }
        int i2 = ((e1) viewC.getLayoutParams()).b.left;
        int i3 = ((e1) viewC.getLayoutParams()).b.right;
        int i4 = ((e1) viewC.getLayoutParams()).b.top;
        int i5 = ((e1) viewC.getLayoutParams()).b.bottom;
        ViewGroup.LayoutParams layoutParams = viewC.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            i2 += marginLayoutParams.leftMargin;
            i3 += marginLayoutParams.rightMargin;
            i4 += marginLayoutParams.topMargin;
            i5 += marginLayoutParams.bottomMargin;
        }
        int height = viewC.getHeight() + i4 + i5;
        int width = viewC.getWidth() + i2 + i3;
        int i6 = linearLayoutManager.p;
        m mVar = this.f12302c;
        if (i6 == 0) {
            top = (viewC.getLeft() - i2) - mVar.getPaddingLeft();
            if (this.b.f12281g.R() == 1) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewC.getTop() - i4) - mVar.getPaddingTop();
        }
        int i7 = -top;
        dVar.f12300c = i7;
        if (i7 >= 0) {
            if (height != 0) {
                f2 = i7 / height;
            }
            dVar.b = f2;
        } else if (new a(linearLayoutManager).b()) {
            defpackage.e.f("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        } else {
            Locale locale = Locale.US;
            defpackage.e.f(androidx.camera.camera2.internal.l.i(dVar.f12300c, "Page can only be offset by a positive amount, not by "));
        }
    }
}
