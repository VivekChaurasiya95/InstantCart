package in.swiggy.android.menupage.databinding;

import android.content.Context;
import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.DlsIcon;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class e0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z K;
    public static final SparseIntArray L;
    public final MaterialCardView A;
    public final w B;
    public final LinearLayout C;
    public final View D;
    public final DlsIcon E;
    public final View F;
    public in.swiggy.android.menupage.widgetviewmodel.k G;
    public d0 H;
    public d0 I;
    public long J;
    public final AppCompatImageView w;
    public final x0 x;
    public final ConstraintLayout y;
    public final LinearLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(12);
        K = zVar;
        zVar.Q(0, new String[]{"menu_v4_filters_layout"}, new int[]{9}, new int[]{in.swiggy.android.menupage.j.menu_v4_filters_layout});
        zVar.Q(2, new String[]{"layout_toing_menu_search_bar"}, new int[]{8}, new int[]{in.swiggy.android.menupage.j.layout_toing_menu_search_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.search_query, 10);
        sparseIntArray.put(in.swiggy.android.menupage.i.search_icon, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(androidx.databinding.g gVar, View view) {
        super(10, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 12, K, L);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[4];
        x0 x0Var = (x0) objArrX[9];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        LinearLayout linearLayout = (LinearLayout) objArrX[3];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[2];
        w wVar = (w) objArrX[8];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[1];
        View view2 = (View) objArrX[5];
        DlsIcon dlsIcon = (DlsIcon) objArrX[6];
        View view3 = (View) objArrX[7];
        this.w = appCompatImageView;
        this.x = x0Var;
        this.y = constraintLayout;
        this.z = linearLayout;
        this.A = materialCardView;
        this.B = wVar;
        this.C = linearLayout2;
        this.D = view2;
        this.E = dlsIcon;
        this.F = view3;
        this.J = -1L;
        appCompatImageView.setTag(null);
        if (x0Var != null) {
            x0Var.f10148k = this;
        }
        constraintLayout.setTag(null);
        linearLayout.setTag(null);
        materialCardView.setTag(null);
        if (wVar != null) {
            wVar.f10148k = this;
        }
        linearLayout2.setTag(null);
        view2.setTag(null);
        dlsIcon.setTag(null);
        view3.setTag(null);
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.G = (in.swiggy.android.menupage.widgetviewmodel.k) obj;
        synchronized (this) {
            this.J |= FileUtils.ONE_KB;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0154  */
    /* JADX WARN: Code duplicated, block: B:103:0x015f  */
    /* JADX WARN: Code duplicated, block: B:106:0x016a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x016c  */
    /* JADX WARN: Code duplicated, block: B:108:0x016f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0177  */
    /* JADX WARN: Code duplicated, block: B:112:0x017a  */
    /* JADX WARN: Code duplicated, block: B:114:0x017d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x017f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0199  */
    /* JADX WARN: Code duplicated, block: B:118:0x019d  */
    /* JADX WARN: Code duplicated, block: B:120:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:72:0x0103  */
    /* JADX WARN: Code duplicated, block: B:73:0x0107  */
    /* JADX WARN: Code duplicated, block: B:76:0x010e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0110  */
    /* JADX WARN: Code duplicated, block: B:78:0x0113  */
    /* JADX WARN: Code duplicated, block: B:81:0x011b  */
    /* JADX WARN: Code duplicated, block: B:82:0x011e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0129  */
    /* JADX WARN: Code duplicated, block: B:87:0x012c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0134  */
    /* JADX WARN: Code duplicated, block: B:91:0x0137  */
    /* JADX WARN: Code duplicated, block: B:93:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x013c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0142  */
    /* JADX WARN: Code duplicated, block: B:99:0x014d  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        float f2;
        ObservableBoolean observableBoolean;
        in.swiggy.android.menupage.widgetviewmodel.r rVar;
        d0 d0Var;
        d0 d0Var2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        int i3;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean zH0;
        int i4;
        in.swiggy.android.menupage.widgetviewmodel.r rVar2;
        d0 d0Var3;
        d0 d0Var4;
        ObservableBoolean observableBoolean2;
        boolean z12;
        int i5;
        long j8;
        boolean z13;
        boolean z14;
        long j9;
        long j10;
        float f3;
        long j11;
        long j12;
        ObservableBoolean observableBoolean3;
        boolean z15;
        long j13;
        ObservableBoolean observableBoolean4;
        boolean z16;
        int i6;
        long j14;
        ObservableBoolean observableBoolean5;
        ObservableBoolean observableBoolean6;
        long j15;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        in.swiggy.android.menupage.widgetviewmodel.k kVar = this.G;
        long j16 = 3581 & j2;
        float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        boolean z17 = true;
        if (j16 != 0) {
            if ((j2 & 3073) == 0) {
                z11 = false;
            } else {
                ObservableBoolean observableBoolean7 = kVar != null ? kVar.E : null;
                R(0, observableBoolean7);
                if (observableBoolean7 != null) {
                    z11 = observableBoolean7.b;
                } else {
                    z11 = false;
                }
            }
            if ((j2 & 3072) != 0) {
                if (kVar != null) {
                    j4 = 3136;
                    rVar2 = kVar.C;
                    d0Var3 = this.H;
                    if (d0Var3 == null) {
                        d0Var3 = new d0(1);
                        this.H = d0Var3;
                    }
                    d0Var3.b = kVar;
                    in.swiggy.android.commons.utils.a aVar = kVar.f57034h;
                    if (aVar == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    zH0 = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar).a());
                    j5 = 3104;
                    d0Var4 = this.I;
                    if (d0Var4 == null) {
                        d0Var4 = new d0(0);
                        this.I = d0Var4;
                    }
                    d0Var4.b = kVar;
                    i4 = kVar.x;
                } else {
                    j4 = 3136;
                    j5 = 3104;
                    zH0 = false;
                    i4 = 0;
                    rVar2 = null;
                    d0Var3 = null;
                    d0Var4 = null;
                }
                z2 = !zH0;
            } else {
                z17 = true;
                j4 = 3136;
                j5 = 3104;
                zH0 = false;
                i4 = 0;
                z2 = false;
                rVar2 = null;
                d0Var3 = null;
                d0Var4 = null;
            }
            long j17 = j2 & 3092;
            if (j17 != 0) {
                observableBoolean2 = kVar != null ? kVar.B : null;
                R(2, observableBoolean2);
                j6 = 3080;
                z12 = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j17 != 0) {
                    j2 = z12 ? j2 | 2097152 : j2 | FileUtils.ONE_MB;
                }
            } else {
                j6 = 3080;
                observableBoolean2 = null;
                z12 = false;
            }
            if ((j2 & j6) != 0) {
                ObservableInt observableInt = kVar != null ? kVar.y : null;
                j3 = 2097152;
                R(3, observableInt);
                i5 = observableInt != null ? observableInt.b : 0;
                j8 = j2 & 3348;
                if (j8 != 0) {
                    if (kVar != null) {
                        observableBoolean6 = kVar.z;
                    } else {
                        observableBoolean6 = null;
                    }
                    R(4, observableBoolean6);
                    if (observableBoolean6 != null) {
                        z13 = observableBoolean6.b;
                    } else {
                        z13 = false;
                    }
                    if (j8 != 0) {
                        if (z13) {
                            j15 = 8388608;
                        } else {
                            j15 = 4194304;
                        }
                        j2 |= j15;
                    }
                } else {
                    z13 = false;
                }
                if ((j2 & j5) == 0) {
                    z14 = false;
                } else {
                    if (kVar != null) {
                        observableBoolean5 = kVar.D;
                    } else {
                        observableBoolean5 = null;
                    }
                    R(5, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z14 = observableBoolean5.b;
                    } else {
                        z14 = false;
                    }
                }
                j9 = j2 & j4;
                j10 = j2;
                if (j9 != 0) {
                    if (kVar != null) {
                        observableBoolean4 = kVar.F;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(6, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z16 = observableBoolean4.b;
                    } else {
                        z16 = false;
                    }
                    if (j9 != 0) {
                        if (z16) {
                            j14 = 32768;
                        } else {
                            j14 = 16384;
                        }
                        j10 |= j14;
                    }
                    Resources resources = this.w.getResources();
                    if (z16) {
                        i6 = in.swiggy.android.dls.h.spacing_x_large;
                    } else {
                        i6 = in.swiggy.android.dls.h.spacing_small;
                    }
                    float dimension2 = resources.getDimension(i6);
                    z = z16;
                    long j18 = j10;
                    f3 = dimension2;
                    j2 = j18;
                } else {
                    z = false;
                    f3 = 0.0f;
                }
                j11 = j2 & 3456;
                j12 = j2;
                if (j11 != 0) {
                    if (kVar != null) {
                        observableBoolean3 = kVar.G;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(7, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z15 = observableBoolean3.b;
                    } else {
                        z15 = false;
                    }
                    if (j11 != 0) {
                        if (z15) {
                            j13 = 524288;
                        } else {
                            j13 = 262144;
                        }
                        z2 = z2;
                        z8 = z15;
                        z = z;
                        z7 = z13;
                        z6 = z14;
                        i3 = i5;
                        z5 = z12;
                        i2 = i4;
                        d0Var2 = d0Var4;
                        d0Var = d0Var3;
                        rVar = rVar2;
                        z4 = z11;
                        observableBoolean = observableBoolean2;
                        z3 = zH0;
                        f2 = f3;
                        j7 = j12 | j13;
                    } else {
                        z8 = z15;
                    }
                } else {
                    z8 = false;
                }
                z7 = z13;
                z6 = z14;
                i3 = i5;
                z5 = z12;
                i2 = i4;
                d0Var2 = d0Var4;
                d0Var = d0Var3;
                rVar = rVar2;
                z4 = z11;
                observableBoolean = observableBoolean2;
                z3 = zH0;
                f2 = f3;
                j7 = j12;
            } else {
                j3 = 2097152;
            }
            j8 = j2 & 3348;
            if (j8 != 0) {
                if (kVar != null) {
                    observableBoolean6 = kVar.z;
                } else {
                    observableBoolean6 = null;
                }
                R(4, observableBoolean6);
                if (observableBoolean6 != null) {
                    z13 = observableBoolean6.b;
                } else {
                    z13 = false;
                }
                if (j8 != 0) {
                    if (z13) {
                        j15 = 8388608;
                    } else {
                        j15 = 4194304;
                    }
                    j2 |= j15;
                }
            } else {
                z13 = false;
            }
            if ((j2 & j5) == 0) {
                z14 = false;
            } else {
                if (kVar != null) {
                    observableBoolean5 = kVar.D;
                } else {
                    observableBoolean5 = null;
                }
                R(5, observableBoolean5);
                if (observableBoolean5 != null) {
                    z14 = observableBoolean5.b;
                } else {
                    z14 = false;
                }
            }
            j9 = j2 & j4;
            j10 = j2;
            if (j9 != 0) {
                if (kVar != null) {
                    observableBoolean4 = kVar.F;
                } else {
                    observableBoolean4 = null;
                }
                R(6, observableBoolean4);
                if (observableBoolean4 != null) {
                    z16 = observableBoolean4.b;
                } else {
                    z16 = false;
                }
                if (j9 != 0) {
                    if (z16) {
                        j14 = 32768;
                    } else {
                        j14 = 16384;
                    }
                    j10 |= j14;
                }
                Resources resources2 = this.w.getResources();
                if (z16) {
                    i6 = in.swiggy.android.dls.h.spacing_x_large;
                } else {
                    i6 = in.swiggy.android.dls.h.spacing_small;
                }
                float dimension3 = resources2.getDimension(i6);
                z = z16;
                long j19 = j10;
                f3 = dimension3;
                j2 = j19;
            } else {
                z = false;
                f3 = 0.0f;
            }
            j11 = j2 & 3456;
            j12 = j2;
            if (j11 != 0) {
                if (kVar != null) {
                    observableBoolean3 = kVar.G;
                } else {
                    observableBoolean3 = null;
                }
                R(7, observableBoolean3);
                if (observableBoolean3 != null) {
                    z15 = observableBoolean3.b;
                } else {
                    z15 = false;
                }
                if (j11 != 0) {
                    if (z15) {
                        j13 = 524288;
                    } else {
                        j13 = 262144;
                    }
                    z2 = z2;
                    z8 = z15;
                    z = z;
                    z7 = z13;
                    z6 = z14;
                    i3 = i5;
                    z5 = z12;
                    i2 = i4;
                    d0Var2 = d0Var4;
                    d0Var = d0Var3;
                    rVar = rVar2;
                    z4 = z11;
                    observableBoolean = observableBoolean2;
                    z3 = zH0;
                    f2 = f3;
                    j7 = j12 | j13;
                } else {
                    z8 = z15;
                }
            } else {
                z8 = false;
            }
            z7 = z13;
            z6 = z14;
            i3 = i5;
            z5 = z12;
            i2 = i4;
            d0Var2 = d0Var4;
            d0Var = d0Var3;
            rVar = rVar2;
            z4 = z11;
            observableBoolean = observableBoolean2;
            z3 = zH0;
            f2 = f3;
            j7 = j12;
        } else {
            z17 = true;
            j3 = 2097152;
            j4 = 3136;
            j5 = 3104;
            j6 = 3080;
            j7 = j2;
            f2 = 0.0f;
            observableBoolean = null;
            rVar = null;
            d0Var = null;
            d0Var2 = null;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            i2 = 0;
            z5 = false;
            i3 = 0;
            z6 = false;
            z7 = false;
            z8 = false;
        }
        if ((j7 & 8912896) != 0) {
            ObservableBoolean observableBoolean8 = kVar != null ? kVar.A : null;
            R(8, observableBoolean8);
            z9 = !(observableBoolean8 != null ? observableBoolean8.b : false);
        } else {
            z9 = false;
        }
        boolean z18 = ((j7 & 3456) == 0 || !z8) ? false : z9;
        long j20 = j7 & 3348;
        if (j20 != 0) {
            if (!z7) {
                z9 = false;
            }
            if (j20 != 0) {
                j7 = z9 ? j7 | 8192 : j7 | 4096;
            }
        } else {
            z9 = false;
        }
        if ((j7 & 8192) != 0) {
            ObservableBoolean observableBoolean9 = kVar != null ? kVar.B : observableBoolean;
            R(2, observableBoolean9);
            if (observableBoolean9 != null) {
                z5 = observableBoolean9.b;
            }
            if ((j7 & 3092) != 0) {
                j7 = z5 ? j7 | j3 : j7 | FileUtils.ONE_MB;
            }
            z10 = !z5;
        } else {
            z10 = false;
        }
        if ((j7 & 3348) == 0 || !z9) {
            z10 = false;
        }
        boolean z19 = (j7 & FileUtils.ONE_MB) != 0 ? !z7 : false;
        long j21 = j7 & 3092;
        if (j21 != 0) {
            if (z5) {
                z19 = z17;
            }
            if (j21 != 0) {
                j7 |= z19 ? 131072L : 65536L;
            }
            boolean z20 = z19;
            ConstraintLayout constraintLayout = this.y;
            dimension = z20 ? constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp) : constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_28dp);
        } else {
            z18 = z18;
        }
        float f4 = dimension;
        if ((j7 & j4) != 0) {
            in.swiggy.android.network.interceptors.v.E(this.w, f2);
            in.swiggy.android.network.interceptors.v.B(this.w, f2);
            com.facebook.appevents.c.z0(this.D, z);
            com.facebook.appevents.c.z0(this.E, z);
        }
        if ((j7 & 3072) != 0) {
            this.x.Z(rVar);
            com.facebook.appevents.c.z0(this.z, z2);
            MaterialCardView materialCardView = this.A;
            materialCardView.getClass();
            Context context = materialCardView.getContext();
            context.getClass();
            materialCardView.setRadius(kotlin.jvm.internal.m.T(context, i2));
            MaterialCardView materialCardView2 = this.A;
            materialCardView2.getClass();
            if (kVar != null) {
                kVar.U = new WeakReference(materialCardView2);
            }
            androidx.transition.h.S(this.A, Haptic.Strong, d0Var);
            com.facebook.appevents.c.z0(this.B.f10142e, z3);
            androidx.transition.h.S(this.E, Haptic.Weak, d0Var2);
        }
        if ((j7 & j5) != 0) {
            com.facebook.appevents.c.z0(this.x.f10142e, z6);
        }
        if ((j7 & 3092) != 0) {
            in.swiggy.android.network.interceptors.v.F(this.y, f4);
        }
        if ((j7 & j6) != 0) {
            this.A.setCardBackgroundColor(i3);
        }
        if ((j7 & 3073) != 0) {
            com.facebook.appevents.c.z0(this.A, z4);
        }
        if ((j7 & 3348) != 0) {
            com.facebook.appevents.c.z0(this.C, z10);
        }
        if ((j7 & 2048) != 0) {
            DlsIcon dlsIcon = this.E;
            com.facebook.appevents.c.W(dlsIcon, dlsIcon.getResources().getString(in.swiggy.android.foodcommons.i.action_go_to_voice_search_content_description), this.E.getResources().getString(in.swiggy.android.menu.h.accessibility_role_button), null, null, null);
        }
        if ((j7 & 3456) != 0) {
            com.facebook.appevents.c.z0(this.F, z18);
        }
        this.B.h();
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.J != 0) {
                    return true;
                }
                return this.B.p() || this.x.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.J = 2048L;
        }
        this.B.t();
        this.x.t();
        C();
    }
}
