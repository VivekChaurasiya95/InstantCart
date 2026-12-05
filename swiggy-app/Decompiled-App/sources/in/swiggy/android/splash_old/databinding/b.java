package in.swiggy.android.splash_old.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commonsui.view.PunchHoleFrameLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.listingkit.e;
import in.swiggy.android.splash_old.d;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends z {
    public static final androidx.work.impl.model.z H;
    public static final SparseIntArray I;
    public final View A;
    public final c B;
    public in.swiggy.android.splashold.viewmodel.b C;
    public final FrameLayout D;
    public final PunchHoleFrameLayout E;
    public final LinearLayout F;
    public long G;
    public final DlsTextView w;
    public final DlsTextView x;
    public final FrameLayout y;
    public final View z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(11);
        H = zVar;
        zVar.Q(0, new String[]{"swiggy_splash_view_item"}, new int[]{6}, new int[]{d.swiggy_splash_view_item});
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.splash_old.c.delivering_to_textview, 7);
        sparseIntArray.put(in.swiggy.android.splash_old.c.dark_peach_30_background_view, 8);
        sparseIntArray.put(in.swiggy.android.splash_old.c.dark_peach_background_view, 9);
        sparseIntArray.put(in.swiggy.android.splash_old.c.location_marker_imageview, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(10, view, gVar);
        Object[] objArrX = z.x(gVar, view, 11, H, I);
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        FrameLayout frameLayout = (FrameLayout) objArrX[5];
        View view2 = (View) objArrX[8];
        View view3 = (View) objArrX[9];
        c cVar = (c) objArrX[6];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = frameLayout;
        this.z = view2;
        this.A = view3;
        this.B = cVar;
        this.G = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        frameLayout.setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArrX[0];
        this.D = frameLayout2;
        frameLayout2.setTag(null);
        PunchHoleFrameLayout punchHoleFrameLayout = (PunchHoleFrameLayout) objArrX[1];
        this.E = punchHoleFrameLayout;
        punchHoleFrameLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[2];
        this.F = linearLayout;
        linearLayout.setTag(null);
        if (cVar != null) {
            cVar.f10148k = this;
        }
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
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 512;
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
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.C = (in.swiggy.android.splashold.viewmodel.b) obj;
        synchronized (this) {
            this.G |= FileUtils.ONE_KB;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x013b  */
    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0082  */
    /* JADX WARN: Code duplicated, block: B:43:0x0089  */
    /* JADX WARN: Code duplicated, block: B:46:0x0092  */
    /* JADX WARN: Code duplicated, block: B:47:0x0095  */
    /* JADX WARN: Code duplicated, block: B:48:0x0097  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00be  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:81:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:84:0x0100  */
    /* JADX WARN: Code duplicated, block: B:85:0x0103  */
    /* JADX WARN: Code duplicated, block: B:86:0x0105  */
    /* JADX WARN: Code duplicated, block: B:89:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0111  */
    /* JADX WARN: Code duplicated, block: B:91:0x0114  */
    /* JADX WARN: Code duplicated, block: B:94:0x011c  */
    /* JADX WARN: Code duplicated, block: B:95:0x011f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0126 A[ADDED_TO_REGION] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        float f2;
        in.swiggy.android.splashold.viewmodel.a aVar;
        int i2;
        String str;
        in.swiggy.android.splashcommon.viewmodels.location.base.c cVar;
        int i3;
        String str2;
        boolean z;
        in.swiggy.android.splashold.viewmodel.a aVar2;
        boolean z2;
        int i4;
        int i5;
        boolean z3;
        int i6;
        boolean z4;
        in.swiggy.android.splashold.viewmodel.a aVar3;
        boolean z5;
        int i7;
        String str3;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableBoolean observableBoolean;
        ObservableField observableField;
        ObservableInt observableInt3;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        in.swiggy.android.splashold.viewmodel.b bVar = this.C;
        long j8 = 3967 & j2;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j8 != 0) {
            if ((j2 & 3073) == 0) {
                i6 = 0;
            } else {
                ObservableInt observableInt4 = bVar != null ? bVar.G : null;
                R(0, observableInt4);
                if (observableInt4 != null) {
                    i6 = observableInt4.b;
                } else {
                    i6 = 0;
                }
            }
            if ((j2 & 3074) != 0) {
                if (bVar != null) {
                    aVar3 = bVar.J;
                    j5 = 3072;
                    observableBoolean3 = bVar.f64596g;
                } else {
                    j5 = 3072;
                    aVar3 = null;
                    observableBoolean3 = null;
                }
                R(1, observableBoolean3);
                z4 = observableBoolean3 != null ? observableBoolean3.b : false;
            } else {
                j5 = 3072;
                z4 = false;
                aVar3 = null;
            }
            if ((j2 & 3076) != 0) {
                ObservableField observableField2 = bVar != null ? bVar.f64598i : null;
                j6 = 3584;
                R(2, observableField2);
                str2 = observableField2 != null ? (String) observableField2.e() : null;
                if ((j2 & 3080) != 0) {
                    if (bVar != null) {
                        observableBoolean2 = bVar.E;
                        aVar2 = bVar.K;
                    } else {
                        observableBoolean2 = null;
                        aVar2 = null;
                    }
                    j7 = 3392;
                    R(3, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    } else {
                        z5 = false;
                    }
                } else {
                    j7 = 3392;
                    z5 = false;
                    aVar2 = null;
                }
                if ((j2 & 3088) == 0) {
                    i7 = 0;
                } else {
                    if (bVar != null) {
                        observableInt3 = bVar.f64601l;
                    } else {
                        observableInt3 = null;
                    }
                    R(4, observableInt3);
                    if (observableInt3 != null) {
                        i7 = observableInt3.b;
                    } else {
                        i7 = 0;
                    }
                }
                if ((j2 & 3104) != 0) {
                    if (bVar != null) {
                        observableField = bVar.f64597h;
                    } else {
                        observableField = null;
                    }
                    j3 = 3104;
                    R(5, observableField);
                    str3 = observableField != null ? (String) observableField.e() : null;
                    if ((3082 & j2) != 0 && bVar != null) {
                        f3 = bVar.n;
                    }
                    if ((j2 & j7) != 0) {
                        if (bVar != null) {
                            observableInt2 = bVar.f64600k;
                            observableBoolean = bVar.f64599j;
                        } else {
                            observableInt2 = null;
                            observableBoolean = null;
                        }
                        j4 = 3088;
                        R(6, observableInt2);
                        R(8, observableBoolean);
                        if (observableInt2 != null) {
                            i5 = observableInt2.b;
                        } else {
                            i5 = 0;
                        }
                        if (observableBoolean != null) {
                            z3 = observableBoolean.b;
                        } else {
                            z3 = false;
                        }
                    } else {
                        j4 = 3088;
                        i5 = 0;
                        z3 = false;
                    }
                    if ((j2 & j6) == 0) {
                        i2 = 0;
                    } else {
                        if (bVar != null) {
                            observableInt = bVar.F;
                        } else {
                            observableInt = null;
                        }
                        R(9, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                        } else {
                            i2 = 0;
                        }
                    }
                    if ((j2 & j5) != 0 || bVar == null) {
                        aVar = aVar3;
                        str = str3;
                        f2 = f3;
                        i4 = i7;
                        z2 = z5;
                        z = z4;
                        i3 = i6;
                        cVar = null;
                    } else {
                        int i8 = i6;
                        cVar = (in.swiggy.android.splashcommon.viewmodels.location.base.c) bVar.o.getF87262a();
                        aVar = aVar3;
                        str = str3;
                        i4 = i7;
                        z2 = z5;
                        z = z4;
                        i3 = i8;
                        f2 = f3;
                    }
                } else {
                    j3 = 3104;
                }
                if ((3082 & j2) != 0) {
                    f3 = bVar.n;
                }
                if ((j2 & j7) != 0) {
                    if (bVar != null) {
                        observableInt2 = bVar.f64600k;
                        observableBoolean = bVar.f64599j;
                    } else {
                        observableInt2 = null;
                        observableBoolean = null;
                    }
                    j4 = 3088;
                    R(6, observableInt2);
                    R(8, observableBoolean);
                    if (observableInt2 != null) {
                        i5 = observableInt2.b;
                    } else {
                        i5 = 0;
                    }
                    if (observableBoolean != null) {
                        z3 = observableBoolean.b;
                    } else {
                        z3 = false;
                    }
                } else {
                    j4 = 3088;
                    i5 = 0;
                    z3 = false;
                }
                if ((j2 & j6) == 0) {
                    i2 = 0;
                } else {
                    if (bVar != null) {
                        observableInt = bVar.F;
                    } else {
                        observableInt = null;
                    }
                    R(9, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    } else {
                        i2 = 0;
                    }
                }
                if ((j2 & j5) != 0) {
                    aVar = aVar3;
                    str = str3;
                    f2 = f3;
                    i4 = i7;
                    z2 = z5;
                    z = z4;
                    i3 = i6;
                    cVar = null;
                } else {
                    aVar = aVar3;
                    str = str3;
                    f2 = f3;
                    i4 = i7;
                    z2 = z5;
                    z = z4;
                    i3 = i6;
                    cVar = null;
                }
            } else {
                j6 = 3584;
            }
            if ((j2 & 3080) != 0) {
                if (bVar != null) {
                    observableBoolean2 = bVar.E;
                    aVar2 = bVar.K;
                } else {
                    observableBoolean2 = null;
                    aVar2 = null;
                }
                j7 = 3392;
                R(3, observableBoolean2);
                if (observableBoolean2 != null) {
                    z5 = observableBoolean2.b;
                } else {
                    z5 = false;
                }
            } else {
                j7 = 3392;
                z5 = false;
                aVar2 = null;
            }
            if ((j2 & 3088) == 0) {
                i7 = 0;
            } else {
                if (bVar != null) {
                    observableInt3 = bVar.f64601l;
                } else {
                    observableInt3 = null;
                }
                R(4, observableInt3);
                if (observableInt3 != null) {
                    i7 = observableInt3.b;
                } else {
                    i7 = 0;
                }
            }
            if ((j2 & 3104) != 0) {
                if (bVar != null) {
                    observableField = bVar.f64597h;
                } else {
                    observableField = null;
                }
                j3 = 3104;
                R(5, observableField);
                if (observableField != null) {
                }
                if ((3082 & j2) != 0) {
                    f3 = bVar.n;
                }
                if ((j2 & j7) != 0) {
                    if (bVar != null) {
                        observableInt2 = bVar.f64600k;
                        observableBoolean = bVar.f64599j;
                    } else {
                        observableInt2 = null;
                        observableBoolean = null;
                    }
                    j4 = 3088;
                    R(6, observableInt2);
                    R(8, observableBoolean);
                    if (observableInt2 != null) {
                        i5 = observableInt2.b;
                    } else {
                        i5 = 0;
                    }
                    if (observableBoolean != null) {
                        z3 = observableBoolean.b;
                    } else {
                        z3 = false;
                    }
                } else {
                    j4 = 3088;
                    i5 = 0;
                    z3 = false;
                }
                if ((j2 & j6) == 0) {
                    i2 = 0;
                } else {
                    if (bVar != null) {
                        observableInt = bVar.F;
                    } else {
                        observableInt = null;
                    }
                    R(9, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    } else {
                        i2 = 0;
                    }
                }
                if ((j2 & j5) != 0) {
                    aVar = aVar3;
                    str = str3;
                    f2 = f3;
                    i4 = i7;
                    z2 = z5;
                    z = z4;
                    i3 = i6;
                    cVar = null;
                } else {
                    aVar = aVar3;
                    str = str3;
                    f2 = f3;
                    i4 = i7;
                    z2 = z5;
                    z = z4;
                    i3 = i6;
                    cVar = null;
                }
            } else {
                j3 = 3104;
            }
            if ((3082 & j2) != 0) {
                f3 = bVar.n;
            }
            if ((j2 & j7) != 0) {
                if (bVar != null) {
                    observableInt2 = bVar.f64600k;
                    observableBoolean = bVar.f64599j;
                } else {
                    observableInt2 = null;
                    observableBoolean = null;
                }
                j4 = 3088;
                R(6, observableInt2);
                R(8, observableBoolean);
                if (observableInt2 != null) {
                    i5 = observableInt2.b;
                } else {
                    i5 = 0;
                }
                if (observableBoolean != null) {
                    z3 = observableBoolean.b;
                } else {
                    z3 = false;
                }
            } else {
                j4 = 3088;
                i5 = 0;
                z3 = false;
            }
            if ((j2 & j6) == 0) {
                i2 = 0;
            } else {
                if (bVar != null) {
                    observableInt = bVar.F;
                } else {
                    observableInt = null;
                }
                R(9, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
            if ((j2 & j5) != 0) {
                aVar = aVar3;
                str = str3;
                f2 = f3;
                i4 = i7;
                z2 = z5;
                z = z4;
                i3 = i6;
                cVar = null;
            } else {
                aVar = aVar3;
                str = str3;
                f2 = f3;
                i4 = i7;
                z2 = z5;
                z = z4;
                i3 = i6;
                cVar = null;
            }
        } else {
            j3 = 3104;
            j4 = 3088;
            j5 = 3072;
            j6 = 3584;
            j7 = 3392;
            f2 = 0.0f;
            aVar = null;
            i2 = 0;
            str = null;
            cVar = null;
            i3 = 0;
            str2 = null;
            z = false;
            aVar2 = null;
            z2 = false;
            i4 = 0;
            i5 = 0;
            z3 = false;
        }
        if ((j2 & j3) != 0) {
            com.bumptech.glide.d.y0(this.w, str);
        }
        if ((j2 & j7) != 0) {
            DlsTextView dlsTextView = this.w;
            dlsTextView.getClass();
            if (z3) {
                dlsTextView.setCompoundDrawablesWithIntrinsicBounds(i5, 0, 0, 0);
            }
        }
        if ((j2 & 3076) != 0) {
            com.bumptech.glide.d.y0(this.x, str2);
        }
        if ((j2 & j4) != 0) {
            m.d(this.x, i4);
        }
        if ((j2 & 3074) != 0) {
            e.N(this.y, z, f2, aVar);
            LinearLayout linearLayout = this.F;
            e.R(linearLayout, z, linearLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_neg_130dp), this.F.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_neg_160dp), f2);
        }
        if ((j2 & 3080) != 0) {
            e.G(this.D, z2, f2, aVar2);
        }
        if ((j2 & j6) != 0) {
            m.X(this.E, i2);
        }
        if ((j2 & 3073) != 0) {
            m.d(this.E, i3);
        }
        if ((j2 & j5) != 0) {
            this.B.Z(cVar);
        }
        this.B.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.G != 0) {
                    return true;
                }
                return this.B.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 2048L;
        }
        this.B.t();
        C();
    }
}
