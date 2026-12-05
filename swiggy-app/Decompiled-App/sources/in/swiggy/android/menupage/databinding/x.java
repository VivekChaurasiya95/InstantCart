package in.swiggy.android.menupage.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class x extends androidx.databinding.z {
    public static final androidx.work.impl.model.z D;
    public final FrameLayout A;
    public in.swiggy.android.imshoppinglist.shoppingListV2.popup.g B;
    public long C;
    public final in.swiggy.android.foodcommons.databinding.a w;
    public Boolean x;
    public Boolean y;
    public in.swiggy.android.menupage.viewmodel.s z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(2);
        D = zVar;
        zVar.Q(0, new String[]{"back_to_top"}, new int[]{1}, new int[]{in.swiggy.android.foodcommons.f.back_to_top});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(androidx.databinding.g gVar, View view) {
        super(9, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, D, null);
        in.swiggy.android.foodcommons.databinding.a aVar = (in.swiggy.android.foodcommons.databinding.a) objArrX[1];
        this.w = aVar;
        this.C = -1L;
        if (aVar != null) {
            aVar.f10148k = this;
        }
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.A = frameLayout;
        frameLayout.setTag(null);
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
                    this.C |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 256;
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
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (28 == i2) {
            this.x = (Boolean) obj;
            synchronized (this) {
                this.C |= 512;
            }
            c(28);
            C();
            return true;
        }
        if (74 == i2) {
            this.y = (Boolean) obj;
            synchronized (this) {
                this.C |= FileUtils.ONE_KB;
            }
            c(74);
            C();
            return true;
        }
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.menupage.viewmodel.s sVar = (in.swiggy.android.menupage.viewmodel.s) obj;
        R(3, sVar);
        this.z = sVar;
        synchronized (this) {
            this.C |= 8;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00db  */
    /* JADX WARN: Code duplicated, block: B:62:0x00de  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:85:0x0135 A[PHI: r14
  0x0135: PHI (r14v2 in.swiggy.android.mvvm.viewmodels.k) = (r14v1 in.swiggy.android.mvvm.viewmodels.k), (r14v15 in.swiggy.android.mvvm.viewmodels.k) binds: [B:75:0x011c, B:83:0x0130] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar;
        in.swiggy.android.discovery.backToTop.c cVarY4;
        in.swiggy.android.mvvm.viewmodels.k kVar;
        boolean z;
        boolean z2;
        float f2;
        float fD;
        boolean z3;
        boolean z4;
        float dimension;
        float dimension2;
        long j6;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        Boolean bool = this.x;
        Boolean bool2 = this.y;
        in.swiggy.android.menupage.viewmodel.s sVar = this.z;
        long j7 = 2312;
        if ((3967 & j2) != 0) {
            if ((j2 & 2056) == 0 || sVar == null) {
                j4 = 4194304;
                gVar = null;
            } else {
                gVar = this.B;
                if (gVar == null) {
                    j4 = 4194304;
                    gVar = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(14);
                    this.B = gVar;
                } else {
                    j4 = 4194304;
                }
                gVar.b = sVar;
            }
            if ((2328 & j2) != 0) {
                cVarY4 = sVar != null ? sVar.y4() : null;
                if ((j2 & 2072) != 0) {
                    if (cVarY4 != null) {
                        observableBoolean2 = cVarY4.n;
                        j5 = 131072;
                        f2 = cVarY4.f41652j;
                    } else {
                        j5 = 131072;
                        observableBoolean2 = null;
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    R(4, observableBoolean2);
                    z2 = observableBoolean2 != null ? observableBoolean2.b : false;
                } else {
                    j5 = 131072;
                    z2 = false;
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j2 & 2312) != 0) {
                    ObservableField observableField = cVarY4 != null ? cVarY4.f41655m : null;
                    j7 = 2312;
                    R(8, observableField);
                    fD = androidx.databinding.z.D(observableField != null ? (Float) observableField.e() : null);
                }
                j6 = j2 & 3695;
                if (j6 != 0) {
                    if (sVar != null) {
                        kVar = sVar.D;
                    } else {
                        kVar = null;
                    }
                    R(5, kVar);
                    j3 = 2072;
                    if (kVar != null) {
                        observableBoolean = kVar.v;
                    } else {
                        observableBoolean = null;
                    }
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                    if (j6 != 0) {
                        if (z) {
                            j2 |= j5;
                        } else {
                            j2 |= 65536;
                        }
                    }
                    if ((j2 & 16777216) != 0) {
                        if (z) {
                            j2 |= 8388608;
                        } else {
                            j2 |= j4;
                        }
                    }
                } else {
                    j3 = 2072;
                    kVar = null;
                    z = false;
                }
            } else {
                j5 = 131072;
                cVarY4 = null;
                z2 = false;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            j6 = j2 & 3695;
            if (j6 != 0) {
                if (sVar != null) {
                    kVar = sVar.D;
                } else {
                    kVar = null;
                }
                R(5, kVar);
                j3 = 2072;
                if (kVar != null) {
                    observableBoolean = kVar.v;
                } else {
                    observableBoolean = null;
                }
                R(6, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
                if (j6 != 0) {
                    if (z) {
                        j2 |= j5;
                    } else {
                        j2 |= 65536;
                    }
                }
                if ((j2 & 16777216) != 0) {
                    if (z) {
                        j2 |= 8388608;
                    } else {
                        j2 |= j4;
                    }
                }
            } else {
                j3 = 2072;
                kVar = null;
                z = false;
            }
        } else {
            j7 = 2312;
            j3 = 2072;
            j4 = 4194304;
            j5 = 131072;
            gVar = null;
            cVarY4 = null;
            kVar = null;
            z = false;
            z2 = false;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        boolean zG = (j2 & j4) != 0 ? androidx.databinding.z.G(bool) : false;
        if ((j2 & j5) == 0) {
            z3 = false;
        } else {
            if (sVar != null) {
                kVar = sVar.D;
            }
            R(5, kVar);
            ObservableBoolean observableBoolean3 = kVar != null ? kVar.H : null;
            R(2, observableBoolean3);
            if (observableBoolean3 != null) {
                z3 = observableBoolean3.b;
            } else {
                z3 = false;
            }
        }
        long j8 = j2 & 3695;
        if (j8 != 0) {
            if (!z) {
                z3 = false;
            }
            if (j8 != 0) {
                j2 = z3 ? j2 | 33554432 : j2 | 16777216;
            }
        } else {
            z3 = false;
        }
        long j9 = j2 & 33554432;
        if (j9 != 0) {
            if (sVar != null) {
                kVar = sVar.D;
            }
            R(5, kVar);
            ObservableBoolean observableBoolean4 = kVar != null ? kVar.C0 : null;
            R(1, observableBoolean4);
            z4 = observableBoolean4 != null ? observableBoolean4.b : false;
            if (j9 != 0) {
                j2 = z4 ? j2 | 8192 : j2 | 4096;
            }
        } else {
            z4 = false;
        }
        long j10 = j2 & 16777216;
        if (j10 != 0) {
            if (z) {
                zG = true;
            }
            if (j10 != 0) {
                j2 = zG ? j2 | 2097152 : j2 | FileUtils.ONE_MB;
            }
        } else {
            zG = false;
        }
        long j11 = j2 & 4096;
        if (j11 != 0) {
            ObservableBoolean observableBoolean5 = kVar != null ? kVar.Q : null;
            R(0, observableBoolean5);
            boolean z5 = observableBoolean5 != null ? observableBoolean5.b : false;
            if (j11 != 0) {
                j2 |= z5 ? 524288L : 262144L;
            }
            dimension = this.A.getResources().getDimension(z5 ? in.swiggy.android.menupage.g.dimen_135dp : in.swiggy.android.commonsui.ui.g.dimen_125dp);
        } else {
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        boolean zG2 = (j2 & FileUtils.ONE_MB) != 0 ? androidx.databinding.z.G(bool2) : false;
        if ((j2 & 33554432) == 0) {
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else if (z4) {
            dimension = this.A.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_170dp);
        }
        long j12 = j2 & 16777216;
        if (j12 != 0) {
            boolean z6 = zG ? true : zG2;
            if (j12 != 0) {
                j2 |= z6 ? 32768L : 16384L;
            }
            dimension2 = this.A.getResources().getDimension(z6 ? in.swiggy.android.commonsui.ui.g.dimen_125dp : in.swiggy.android.commonsui.ui.g.dimen_30dp);
        } else {
            dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        long j13 = j2 & 3695;
        if (j13 == 0) {
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else if (!z3) {
            dimension = dimension2;
        }
        if ((j2 & 2056) != 0) {
            com.facebook.appevents.c.o0(this.w.f10142e, gVar);
            this.w.Z(cVarY4);
        }
        if (j13 != 0) {
            kotlin.jvm.internal.m.e0(this.A, dimension);
        }
        if ((j2 & j7) != 0 && androidx.databinding.z.p >= 11) {
            this.A.setTranslationY(fD);
        }
        if ((j2 & j3) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.w0(this.A, z2, f2, false);
        }
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.C != 0) {
                    return true;
                }
                return this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 2048L;
        }
        this.w.t();
        C();
    }
}
