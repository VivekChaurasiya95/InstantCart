package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.view.snowfall.SnowCollectionView;

/* JADX INFO: loaded from: classes4.dex */
public final class r6 extends androidx.databinding.z {
    public final SnowCollectionView w;
    public in.swiggy.android.mvvm.home.viewmodel.w x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r6(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        SnowCollectionView snowCollectionView = (SnowCollectionView) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = snowCollectionView;
        this.y = -1L;
        snowCollectionView.setTag(null);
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
                this.y |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.y |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.mvvm.home.viewmodel.w wVar = (in.swiggy.android.mvvm.home.viewmodel.w) obj;
        R(1, wVar);
        this.x = wVar;
        synchronized (this) {
            this.y |= 2;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:34:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x005b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.mvvm.home.viewmodel.w wVar = this.x;
        boolean z4 = false;
        if ((31 & j2) != 0) {
            in.swiggy.android.view.snowfall.d dVarS5 = wVar != null ? wVar.s5() : null;
            if ((j2 & 19) == 0) {
                z3 = false;
            } else {
                ObservableBoolean observableBoolean2 = dVarS5 != null ? dVarS5.f68335g : null;
                R(0, observableBoolean2);
                if (observableBoolean2 != null) {
                    z3 = observableBoolean2.b;
                } else {
                    z3 = false;
                }
            }
            if ((j2 & 22) != 0) {
                ObservableBoolean observableBoolean3 = dVarS5 != null ? dVarS5.f68333e : null;
                j3 = 0;
                R(2, observableBoolean3);
                if (observableBoolean3 != null) {
                    z2 = observableBoolean3.b;
                }
                if ((j2 & 26) != j3) {
                    observableBoolean = dVarS5 != null ? dVarS5.f68334f : null;
                    R(3, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    }
                }
                z = z4;
                z4 = z3;
            } else {
                j3 = 0;
            }
            z2 = false;
            if ((j2 & 26) != j3) {
                if (dVarS5 != null) {
                }
                R(3, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                }
            }
            z = z4;
            z4 = z3;
        } else {
            j3 = 0;
            z = false;
            z2 = false;
        }
        if ((j2 & 19) != j3) {
            SnowCollectionView snowCollectionView = this.w;
            float[] fArr = in.swiggy.android.mvvm.bindingadapters.d.f57529a;
            snowCollectionView.getClass();
            if (z4) {
                snowCollectionView.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(1000L).withEndAction(new in.swiggy.android.imOverlay.ui.b(snowCollectionView, 6)).start();
            }
        }
        if ((j2 & 22) != j3) {
            SnowCollectionView snowCollectionView2 = this.w;
            float[] fArr2 = in.swiggy.android.mvvm.bindingadapters.d.f57529a;
            snowCollectionView2.getClass();
            if (z2) {
                snowCollectionView2.f68302a.clear();
                snowCollectionView2.invalidate();
            }
        }
        if ((j2 & 26) != j3) {
            com.facebook.appevents.c.z0(this.w, z);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 16L;
        }
        C();
    }
}
