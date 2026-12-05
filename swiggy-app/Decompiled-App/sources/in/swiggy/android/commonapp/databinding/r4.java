package in.swiggy.android.commonapp.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.bottombar.DynamicBottomBar;
import in.swiggy.android.mndutils.enums.L1BottomBarState;

/* JADX INFO: loaded from: classes4.dex */
public final class r4 extends androidx.databinding.z {
    public long A;
    public final View w;
    public final DynamicBottomBar x;
    public in.swiggy.android.feature.bottombar.a y;
    public final FrameLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, null);
        View view2 = (View) objArrX[1];
        DynamicBottomBar dynamicBottomBar = (DynamicBottomBar) objArrX[2];
        this.w = view2;
        this.x = dynamicBottomBar;
        this.A = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.z = frameLayout;
        frameLayout.setTag(null);
        K(view);
        t();
    }

    public static r4 Z(View view) {
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
        return (r4) androidx.databinding.z.e(in.swiggy.android.commonapp.i.layout_dynamic_bottom_bar_async_item, view, null);
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 8;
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
            this.A |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        a0((in.swiggy.android.feature.bottombar.a) obj);
        return true;
    }

    public final void a0(in.swiggy.android.feature.bottombar.a aVar) {
        this.y = aVar;
        synchronized (this) {
            this.A |= 32;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0081  */
    /* JADX WARN: Code duplicated, block: B:55:0x00aa  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        boolean z4;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.feature.bottombar.a aVar = this.y;
        if ((127 & j2) != 0) {
            long j4 = j2 & 109;
            if (j4 != 0) {
                if (aVar != null) {
                    observableBoolean = aVar.f47762d;
                    j3 = 112;
                    observableBoolean2 = aVar.f47760a;
                } else {
                    j3 = 112;
                    observableBoolean = null;
                    observableBoolean2 = null;
                }
                R(0, observableBoolean);
                R(2, observableBoolean2);
                z2 = observableBoolean != null ? observableBoolean.b : false;
                z3 = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j4 != 0) {
                    j2 = z3 ? j2 | 256 : j2 | 128;
                }
            } else {
                j3 = 112;
                z2 = false;
                z3 = false;
            }
            if ((j2 & 98) == 0) {
                i2 = 0;
            } else {
                ObservableInt observableInt = aVar != null ? aVar.f47761c : null;
                R(1, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
            if ((j2 & j3) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean3 = aVar != null ? aVar.b : null;
                R(4, observableBoolean3);
                if (observableBoolean3 != null) {
                    z = observableBoolean3.b;
                } else {
                    z = false;
                }
            }
        } else {
            j3 = 112;
            z = false;
            i2 = 0;
            z2 = false;
            z3 = false;
        }
        if ((256 & j2) != 0) {
            ObservableField observableField = aVar != null ? aVar.f47763e : null;
            R(3, observableField);
            z4 = (observableField != null ? (L1BottomBarState) observableField.e() : null) == L1BottomBarState.Activated;
        }
        long j5 = j2 & 109;
        if (j5 == 0 || !z3) {
            z4 = false;
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
        }
        if ((j2 & 98) != 0) {
            kotlin.jvm.internal.m.j0(this.x, i2);
        }
        if (j5 != 0) {
            DynamicBottomBar dynamicBottomBar = this.x;
            float[] fArr = in.swiggy.android.mvvm.bindingadapters.d.f57529a;
            dynamicBottomBar.getClass();
            if (z2) {
                dynamicBottomBar.setVisibilityToVisibleWithTabsAnimation(z4);
            } else {
                dynamicBottomBar.setVisibility(z4 ? 0 : 8);
            }
        }
        if ((j2 & 108) != 0) {
            com.facebook.appevents.c.z0(this.z, z4);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 64L;
        }
        C();
    }
}
