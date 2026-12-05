package in.swiggy.android.dogallery.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.tabs.TabLayout;
import in.swiggy.android.dogallery.views.DineoutToolbarV2;
import kotlin.jvm.internal.u;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends z {
    public static final androidx.work.impl.model.z K;
    public static final SparseIntArray L;
    public final ShimmerFrameLayout A;
    public final e B;
    public final LinearLayout C;
    public final TabLayout D;
    public final DineoutToolbarV2 E;
    public final ViewPager2 F;
    public in.swiggy.android.dogallery.viewmodel.c G;
    public in.swiggy.android.doutils.viewmodels.a H;
    public final LinearLayout I;
    public long J;
    public final c w;
    public final in.swiggy.android.mndutils.databinding.b x;
    public final f y;
    public final View z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(12);
        K = zVar;
        zVar.Q(0, new String[]{"dineout_error_layout_v2", "dineout_no_internet_error_layout"}, new int[]{6, 7}, new int[]{in.swiggy.android.dogallery.f.dineout_error_layout_v2, in.swiggy.android.mndutils.k.dineout_no_internet_error_layout});
        zVar.Q(4, new String[]{"dineout_scenes_error_layout_v2"}, new int[]{8}, new int[]{in.swiggy.android.dogallery.f.dineout_scenes_error_layout_v2});
        zVar.Q(5, new String[]{"dineout_gallery_page_shimmer_v2"}, new int[]{9}, new int[]{in.swiggy.android.dogallery.f.dineout_gallery_page_shimmer_v2});
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dogallery.e.tabLayout, 10);
        sparseIntArray.put(in.swiggy.android.dogallery.e.view_pager, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(androidx.databinding.g gVar, View view) {
        super(11, view, gVar);
        Object[] objArrX = z.x(gVar, view, 12, K, L);
        c cVar = (c) objArrX[6];
        in.swiggy.android.mndutils.databinding.b bVar = (in.swiggy.android.mndutils.databinding.b) objArrX[7];
        f fVar = (f) objArrX[8];
        View view2 = (View) objArrX[3];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        e eVar = (e) objArrX[9];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        TabLayout tabLayout = (TabLayout) objArrX[10];
        DineoutToolbarV2 dineoutToolbarV2 = (DineoutToolbarV2) objArrX[2];
        ViewPager2 viewPager2 = (ViewPager2) objArrX[11];
        this.w = cVar;
        this.x = bVar;
        this.y = fVar;
        this.z = view2;
        this.A = shimmerFrameLayout;
        this.B = eVar;
        this.C = linearLayout;
        this.D = tabLayout;
        this.E = dineoutToolbarV2;
        this.F = viewPager2;
        this.J = -1L;
        if (cVar != null) {
            cVar.f10148k = this;
        }
        if (bVar != null) {
            bVar.f10148k = this;
        }
        if (fVar != null) {
            fVar.f10148k = this;
        }
        view2.setTag(null);
        shimmerFrameLayout.setTag(null);
        constraintLayout.setTag(null);
        if (eVar != null) {
            eVar.f10148k = this;
        }
        LinearLayout linearLayout2 = (LinearLayout) objArrX[4];
        this.I = linearLayout2;
        linearLayout2.setTag(null);
        linearLayout.setTag(null);
        dineoutToolbarV2.setTag(null);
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
                    this.J |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= FileUtils.ONE_KB;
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
        this.w.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            if (56 != i2) {
                return false;
            }
            Z((in.swiggy.android.doutils.viewmodels.a) obj);
            return true;
        }
        this.G = (in.swiggy.android.dogallery.viewmodel.c) obj;
        synchronized (this) {
            this.J |= 2048;
        }
        c(225);
        C();
        return true;
    }

    public final void Z(in.swiggy.android.doutils.viewmodels.a aVar) {
        this.H = aVar;
        synchronized (this) {
            this.J |= 4096;
        }
        c(56);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:52:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x009f  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d5  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        String str2;
        in.swiggy.android.doutils.viewmodels.b bVar;
        long j6;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        ObservableBoolean observableBoolean;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        in.swiggy.android.dogallery.viewmodel.c cVar = this.G;
        in.swiggy.android.doutils.viewmodels.a aVar = this.H;
        if ((11226 & j2) != 0) {
            if ((j2 & 10242) == 0) {
                str = null;
            } else {
                ObservableField observableField2 = cVar != null ? cVar.f47155m : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    str = (String) observableField2.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 10776) != 0) {
                j4 = 10496;
                ObservableBoolean observableBoolean2 = cVar != null ? cVar.o : null;
                R(3, observableBoolean2);
                z = observableBoolean2 != null ? observableBoolean2.b : false;
                if ((j2 & 10264) != 0) {
                    j2 |= z ? 32768L : 16384L;
                }
                if ((j2 & 10776) != 0) {
                    j2 = z ? j2 | 2097152 : j2 | FileUtils.ONE_MB;
                }
            } else {
                j4 = 10496;
                z = false;
            }
            if ((j2 & 10304) != 0) {
                ObservableBoolean observableBoolean3 = cVar != null ? cVar.q : null;
                j5 = 10240;
                R(6, observableBoolean3);
                if (observableBoolean3 != null) {
                    z2 = observableBoolean3.b;
                }
                if ((j2 & 10368) == 0) {
                    str2 = null;
                } else {
                    if (cVar != null) {
                        observableField = cVar.n;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        str2 = (String) observableField.e();
                    } else {
                        str2 = null;
                    }
                }
                if ((j2 & j5) != 0 || cVar == null) {
                    bVar = null;
                } else {
                    bVar = cVar.p;
                }
                if ((j2 & j4) != 0) {
                    j3 = 10368;
                    if (cVar != null) {
                        observableBoolean = cVar.r;
                    } else {
                        observableBoolean = null;
                    }
                    R(8, observableBoolean);
                    if (observableBoolean != null) {
                        z3 = observableBoolean.b;
                    }
                } else {
                    j3 = 10368;
                }
                z3 = false;
            } else {
                j5 = 10240;
            }
            z2 = false;
            if ((j2 & 10368) == 0) {
                str2 = null;
            } else {
                if (cVar != null) {
                    observableField = cVar.n;
                } else {
                    observableField = null;
                }
                R(7, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & j5) != 0) {
                bVar = null;
            } else {
                bVar = null;
            }
            if ((j2 & j4) != 0) {
                j3 = 10368;
                if (cVar != null) {
                    observableBoolean = cVar.r;
                } else {
                    observableBoolean = null;
                }
                R(8, observableBoolean);
                if (observableBoolean != null) {
                    z3 = observableBoolean.b;
                }
            } else {
                j3 = 10368;
            }
            z3 = false;
        } else {
            j3 = 10368;
            j4 = 10496;
            j5 = 10240;
            z = false;
            z2 = false;
            z3 = false;
            str = null;
            str2 = null;
            bVar = null;
        }
        if ((j2 & 2129920) != 0) {
            ObservableBoolean observableBoolean4 = cVar != null ? cVar.z : null;
            j6 = 10304;
            R(4, observableBoolean4);
            z4 = observableBoolean4 != null ? observableBoolean4.b : false;
            z5 = (j2 & 2097152) != 0 ? !z4 : false;
        } else {
            j6 = 10304;
            z4 = false;
            z5 = false;
        }
        if ((j2 & 10264) == 0 || !z) {
            z4 = false;
        }
        long j7 = j2 & 10776;
        if (j7 != 0) {
            if (!z) {
                z5 = false;
            }
            if (j7 != 0) {
                j2 = z5 ? j2 | 655360 : j2 | 327680;
            }
        } else {
            z5 = false;
        }
        if ((j2 & 655360) != 0) {
            if (cVar != null) {
                bVar = cVar.p;
            }
            ObservableBoolean observableBoolean5 = bVar != null ? bVar.f47379d : null;
            R(9, observableBoolean5);
            z6 = observableBoolean5 != null ? observableBoolean5.b : false;
            z7 = (524288 & j2) != 0 ? !z6 : false;
        } else {
            z6 = false;
            z7 = false;
        }
        long j8 = j2 & 10776;
        if (j8 != 0) {
            if (!z5) {
                z6 = false;
            }
            if (!z5) {
                z7 = false;
            }
        } else {
            z6 = false;
            z7 = false;
        }
        if (j8 != 0) {
            com.facebook.appevents.c.z0(this.w.f10142e, z7);
            com.facebook.appevents.c.z0(this.x.f10142e, z6);
        }
        if ((12288 & j2) != 0) {
            this.w.Z(aVar);
            this.y.a0(aVar);
        }
        if ((j2 & j5) != 0) {
            this.x.Z(bVar);
        }
        if ((10248 & j2) != 0) {
            com.facebook.appevents.c.z0(this.y.f10142e, z);
            this.y.Z(Boolean.valueOf(z));
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.z0(this.z, z3);
            com.facebook.appevents.c.z0(this.C, z3);
        }
        if ((j2 & j6) != 0) {
            com.facebook.appevents.c.z0(this.A, z2);
            in.swiggy.android.discovery.b.S(this.A, z2);
        }
        if ((j2 & 10264) != 0) {
            com.facebook.appevents.c.z0(this.I, z4);
        }
        if ((8192 & j2) != 0) {
            u.f(this.C, true, false);
        }
        if ((j2 & 10242) != 0) {
            this.E.setTitle(str);
        }
        if ((j2 & j3) != 0) {
            this.E.setSubtitle(str2);
        }
        this.w.h();
        this.x.h();
        this.y.h();
        this.B.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.J != 0) {
                    return true;
                }
                return this.w.p() || this.x.p() || this.y.p() || this.B.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.J = 8192L;
        }
        this.w.t();
        this.x.t();
        this.y.t();
        this.B.t();
        C();
    }
}
