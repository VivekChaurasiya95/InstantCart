package in.swiggy.android.reels.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.g;
import androidx.databinding.n;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.mndutils.k;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends z {
    public static final androidx.work.impl.model.z H;
    public static final SparseIntArray I;
    public final androidx.compose.runtime.internal.b A;
    public final ConstraintLayout B;
    public final DlsIcon C;
    public final ViewPager2 D;
    public final View E;
    public in.swiggy.android.reels.fragment.e F;
    public long G;
    public final DlsIcon w;
    public final e x;
    public final FrameLayout y;
    public final in.swiggy.android.mndutils.databinding.b z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(9);
        H = zVar;
        zVar.Q(0, new String[]{"layout_food_reel_education"}, new int[]{5}, new int[]{in.swiggy.android.reels.d.layout_food_reel_education});
        zVar.Q(1, new String[]{"dineout_no_internet_error_layout"}, new int[]{6}, new int[]{k.dineout_no_internet_error_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.reels.c.shimmerLayout, 4);
        sparseIntArray.put(in.swiggy.android.reels.c.include_food_error_layout, 2);
        sparseIntArray.put(in.swiggy.android.reels.c.reels_view_pager, 7);
        sparseIntArray.put(in.swiggy.android.reels.c.play_pause_icon, 8);
    }

    public b(g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 9, H, I);
        DlsIcon dlsIcon = (DlsIcon) objArrX[3];
        e eVar = (e) objArrX[5];
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        in.swiggy.android.mndutils.databinding.b bVar = (in.swiggy.android.mndutils.databinding.b) objArrX[6];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsIcon dlsIcon2 = (DlsIcon) objArrX[8];
        ViewPager2 viewPager2 = (ViewPager2) objArrX[7];
        View view2 = (View) objArrX[4];
        super(7, view, gVar);
        this.w = dlsIcon;
        this.x = eVar;
        this.y = frameLayout;
        this.z = bVar;
        this.A = bVar2;
        this.B = constraintLayout;
        this.C = dlsIcon2;
        this.D = viewPager2;
        this.E = view2;
        this.G = -1L;
        dlsIcon.setTag(null);
        if (eVar != null) {
            eVar.f10148k = this;
        }
        frameLayout.setTag(null);
        if (bVar != null) {
            bVar.f10148k = this;
        }
        bVar2.f6555e = this;
        constraintLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (i2) {
            case 0:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 64;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.F = (in.swiggy.android.reels.fragment.e) obj;
        synchronized (this) {
            this.G |= 128;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ac  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        in.swiggy.android.reels.fragment.c cVar;
        n nVar;
        in.swiggy.android.doutils.viewmodels.b bVar;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.G;
            j3 = 0;
            this.G = 0L;
        }
        in.swiggy.android.reels.fragment.e eVar = this.F;
        if ((478 & j2) != 0) {
            if ((j2 & 386) != 0) {
                nVar = eVar != null ? (in.swiggy.android.viewmodelfactoryutils.f) eVar.C.getF87262a() : null;
                R(1, nVar);
            } else {
                nVar = null;
            }
            long j6 = j2 & 452;
            if (j6 != j3) {
                ObservableBoolean observableBoolean2 = eVar != null ? eVar.E : null;
                j5 = 400;
                R(2, observableBoolean2);
                z = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j6 != j3) {
                    j2 = z ? j2 | 5120 : j2 | 2560;
                }
            } else {
                j5 = 400;
                z = false;
            }
            if ((j2 & 384) == j3 || eVar == null) {
                cVar = null;
                bVar = null;
            } else {
                cVar = eVar.L;
                bVar = eVar.F;
            }
            if ((j2 & 392) != j3) {
                ObservableBoolean observableBoolean3 = eVar != null ? eVar.G : null;
                j4 = 392;
                R(3, observableBoolean3);
                if (observableBoolean3 != null) {
                    z2 = observableBoolean3.b;
                }
                if ((j2 & j5) == j3) {
                    z3 = false;
                } else {
                    if (eVar != null) {
                        observableBoolean = eVar.H;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z3 = observableBoolean.b;
                    } else {
                        z3 = false;
                    }
                }
            } else {
                j4 = 392;
            }
            z2 = false;
            if ((j2 & j5) == j3) {
                z3 = false;
            } else {
                if (eVar != null) {
                    observableBoolean = eVar.H;
                } else {
                    observableBoolean = null;
                }
                R(4, observableBoolean);
                if (observableBoolean != null) {
                    z3 = observableBoolean.b;
                } else {
                    z3 = false;
                }
            }
        } else {
            j3 = 0;
            j4 = 392;
            j5 = 400;
            cVar = null;
            nVar = null;
            bVar = null;
            z = false;
            z2 = false;
            z3 = false;
        }
        if ((5120 & j2) != j3) {
            if (eVar != null) {
                bVar = eVar.F;
            }
            ObservableBoolean observableBoolean4 = bVar != null ? bVar.f47379d : null;
            R(6, observableBoolean4);
            z4 = observableBoolean4 != null ? observableBoolean4.b : false;
            z5 = (FileUtils.ONE_KB & j2) != j3 ? !z4 : false;
        } else {
            z4 = false;
            z5 = false;
        }
        long j7 = j2 & 452;
        if (j7 != j3) {
            if (!z) {
                z5 = false;
            }
            z6 = z ? z4 : false;
        } else {
            z6 = false;
            z5 = false;
        }
        if ((384 & j2) != j3) {
            com.facebook.appevents.c.o0(this.w, cVar);
            this.z.Z(bVar);
        }
        if ((j2 & j5) != j3) {
            com.facebook.appevents.c.z0(this.x.f10142e, z3);
        }
        if ((388 & j2) != j3) {
            com.facebook.appevents.c.z0(this.y, z);
        }
        if (j7 != j3) {
            com.facebook.appevents.c.z0(this.z.f10142e, z6);
            if (!this.A.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.A.f6552a, z5);
            }
            if (this.A.m()) {
                ((z) this.A.b).N(96, Boolean.valueOf(z5));
            }
        }
        if ((j2 & 386) != j3 && this.A.m()) {
            ((z) this.A.b).N(225, nVar);
        }
        if ((j2 & j4) != j3) {
            com.facebook.appevents.c.z0(this.E, z2);
        }
        this.x.h();
        this.z.h();
        z zVar = (z) this.A.b;
        if (zVar != null) {
            zVar.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.G != 0) {
                    return true;
                }
                return this.x.p() || this.z.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 256L;
        }
        this.x.t();
        this.z.t();
        C();
    }
}
