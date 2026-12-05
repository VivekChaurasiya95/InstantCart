package in.swiggy.android.overlays.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.foundation.w;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.overlays.f;
import in.swiggy.android.overlays.imRatingCrouton.ui.e;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends z {
    public static final SparseIntArray H;
    public final View A;
    public final ViewPager2 B;
    public final DlsTextView C;
    public in.swiggy.android.overlays.imRatingCrouton.ui.a D;
    public c E;
    public c F;
    public long G;
    public final DlsIcon w;
    public final DotIndicator x;
    public final FrameLayout y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(f.fake_shadow, 6);
        sparseIntArray.put(f.container, 7);
        sparseIntArray.put(f.rightArrowIcon, 8);
        sparseIntArray.put(f.dotted_line, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = z.x(gVar, view, 10, null, H);
        DlsIcon dlsIcon = (DlsIcon) objArrX[2];
        DotIndicator dotIndicator = (DotIndicator) objArrX[5];
        FrameLayout frameLayout = (FrameLayout) objArrX[4];
        View view2 = (View) objArrX[9];
        View view3 = (View) objArrX[6];
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrX[0];
        ViewPager2 viewPager2 = (ViewPager2) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = dlsIcon;
        this.x = dotIndicator;
        this.y = frameLayout;
        this.z = view2;
        this.A = view3;
        this.B = viewPager2;
        this.C = dlsTextView;
        this.G = -1L;
        dlsIcon.setTag(null);
        dotIndicator.setTag(null);
        frameLayout.setTag(null);
        coordinatorLayout.setTag(null);
        viewPager2.setTag(null);
        dlsTextView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 8;
            }
            return true;
        }
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.G |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (36 == i2) {
            Z((in.swiggy.android.overlays.imRatingCrouton.ui.a) obj);
            return true;
        }
        if (30 != i2) {
            return false;
        }
        return true;
    }

    public final void Z(in.swiggy.android.overlays.imRatingCrouton.ui.a aVar) {
        this.D = aVar;
        synchronized (this) {
            this.G |= 32;
        }
        c(36);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00da  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e8  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        boolean z;
        int i2;
        int size;
        String str;
        in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar;
        w wVar;
        List list;
        c cVar;
        c cVar2;
        long j6;
        ObservableField observableField;
        ObservableInt observableInt;
        MutableLiveData mutableLiveData;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        in.swiggy.android.overlays.imRatingCrouton.ui.a aVar = this.D;
        long j7 = 166 & j2;
        HashMap map = j7 != 0 ? (HashMap) in.swiggy.android.overlays.imRatingCrouton.ui.d.f61412a.getF87262a() : null;
        if ((191 & j2) != 0) {
            if (j7 != 0) {
                if (aVar != null) {
                    wVar = aVar.p;
                    observableInt = aVar.f61392j;
                    j4 = 168;
                    mutableLiveData = aVar.f61387e;
                } else {
                    j4 = 168;
                    wVar = null;
                    observableInt = null;
                    mutableLiveData = null;
                }
                R(1, observableInt);
                O(2, mutableLiveData);
                i2 = observableInt != null ? observableInt.b : 0;
                list = mutableLiveData != null ? (List) mutableLiveData.getValue() : null;
                size = ((j2 & 164) == 0 || list == null) ? 0 : list.size();
            } else {
                j4 = 168;
                i2 = 0;
                size = 0;
                wVar = null;
                list = null;
            }
            if ((j2 & 160) == 0 || aVar == null) {
                j5 = 169;
                cVar = null;
                cVar2 = null;
            } else {
                j5 = 169;
                cVar = this.E;
                if (cVar == null) {
                    cVar = new c(1);
                    this.E = cVar;
                }
                cVar.b = aVar;
                cVar2 = this.F;
                if (cVar2 == null) {
                    cVar2 = new c(0);
                    this.F = cVar2;
                }
                cVar2.b = aVar;
            }
            if ((j2 & j5) != 0) {
                j3 = 0;
                ObservableField observableField2 = aVar != null ? aVar.o : null;
                R(3, observableField2);
                e eVar = observableField2 != null ? (e) observableField2.e() : null;
                ObservableBoolean observableBoolean = eVar != null ? eVar.f61413a : null;
                R(0, observableBoolean);
                z = observableBoolean != null ? observableBoolean.b : false;
                if ((j2 & j4) != 0 && eVar != null) {
                    fVar = eVar.b;
                }
                if ((j2 & 176) == j3) {
                    str = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.f61388f;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                    } else {
                        str = null;
                    }
                }
            } else {
                j3 = 0;
                z = false;
            }
            fVar = null;
            if ((j2 & 176) == j3) {
                str = null;
            } else {
                if (aVar != null) {
                    observableField = aVar.f61388f;
                } else {
                    observableField = null;
                }
                R(4, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
        } else {
            j3 = 0;
            j4 = 168;
            j5 = 169;
            z = false;
            i2 = 0;
            size = 0;
            str = null;
            fVar = null;
            wVar = null;
            list = null;
            cVar = null;
            cVar2 = null;
        }
        if ((j2 & 160) != j3) {
            com.facebook.appevents.c.o0(this.w, cVar2);
            com.facebook.appevents.c.o0(this.C, cVar);
        }
        if ((j2 & j4) != j3) {
            this.x.setDataModel(fVar);
        }
        if ((162 & j2) != j3) {
            DotIndicator dotIndicator = this.x;
            dotIndicator.getClass();
            dotIndicator.f(i2, false);
            ViewPager2 viewPager2 = this.B;
            viewPager2.getClass();
            int i3 = i2 + 1;
            if (viewPager2.getCurrentItem() != i3) {
                viewPager2.i(i3, true);
            }
        }
        if ((j2 & j5) != j3) {
            com.google.android.gms.common.wrappers.b.e(this.y, z);
            ViewPager2 viewPager3 = this.B;
            viewPager3.getClass();
            int dimensionPixelSize = z ? viewPager3.getContext().getResources().getDimensionPixelSize(h.dimen_0dp) : viewPager3.getContext().getResources().getDimensionPixelSize(h.dimen_16dp);
            ViewGroup.LayoutParams layoutParams = viewPager3.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginEnd(dimensionPixelSize);
            }
            viewPager3.setLayoutParams(marginLayoutParams);
        }
        if ((j2 & 164) != j3) {
            ViewPager2 viewPager4 = this.B;
            viewPager4.getClass();
            if (size > 0) {
                viewPager4.setOffscreenPageLimit(size);
            }
        }
        if (j7 != 0) {
            u.r(this.B, map, list, wVar, Integer.valueOf(i2));
        }
        if ((128 & j2) != j3) {
            j6 = j3;
            u.C(this.B, false, j6);
        } else {
            j6 = j3;
        }
        if ((j2 & 176) != j6) {
            com.bumptech.glide.d.y0(this.C, str);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 128L;
        }
        C();
    }
}
