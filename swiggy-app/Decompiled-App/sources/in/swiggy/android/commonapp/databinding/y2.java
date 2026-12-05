package in.swiggy.android.commonapp.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableFloat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.SwiggyImageView;
import in.swiggy.dls.componentkit.ratingbar.SwiggyRatingBar;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class y2 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z H;
    public final FrameLayout A;
    public final ConstraintLayout B;
    public final in.swiggy.android.overlays.databinding.d C;
    public in.swiggy.android.mvvm.home.viewmodel.w D;
    public j0 E;
    public final com.google.android.material.snackbar.e F;
    public long G;
    public final SwiggyImageView w;
    public final SwiggyRatingBar x;
    public final DlsTextView y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(7);
        H = zVar;
        zVar.Q(0, new String[]{"rating_crouton_layout"}, new int[]{6}, new int[]{in.swiggy.android.overlays.g.rating_crouton_layout});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(androidx.databinding.g gVar, View view) {
        super(12, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, H, null);
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[5];
        SwiggyRatingBar swiggyRatingBar = (SwiggyRatingBar) objArrX[4];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        in.swiggy.android.overlays.databinding.d dVar = (in.swiggy.android.overlays.databinding.d) objArrX[6];
        this.w = swiggyImageView;
        this.x = swiggyRatingBar;
        this.y = dlsTextView;
        this.z = dlsTextView2;
        this.A = frameLayout;
        this.B = constraintLayout;
        this.C = dVar;
        this.F = new com.google.android.material.snackbar.e(this, 13);
        this.G = -1L;
        swiggyImageView.setTag(null);
        swiggyRatingBar.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        frameLayout.setTag(null);
        constraintLayout.setTag(null);
        if (dVar != null) {
            dVar.f10148k = this;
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
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 2048;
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
        this.C.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            if (22 != i2) {
                return false;
            }
            return true;
        }
        in.swiggy.android.mvvm.home.viewmodel.w wVar = (in.swiggy.android.mvvm.home.viewmodel.w) obj;
        R(1, wVar);
        this.D = wVar;
        synchronized (this) {
            this.G |= 2;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0159 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x015b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0160  */
    /* JADX WARN: Code duplicated, block: B:107:0x0168  */
    /* JADX WARN: Code duplicated, block: B:108:0x016b  */
    /* JADX WARN: Code duplicated, block: B:112:0x0177 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x017a  */
    /* JADX WARN: Code duplicated, block: B:116:0x017d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x017f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0185  */
    /* JADX WARN: Code duplicated, block: B:120:0x018b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0194 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x0196  */
    /* JADX WARN: Code duplicated, block: B:126:0x019d  */
    /* JADX WARN: Code duplicated, block: B:129:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:130:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:134:0x01b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:138:0x01b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:141:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:142:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:145:0x01d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:149:0x01da  */
    /* JADX WARN: Code duplicated, block: B:152:0x01e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:154:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:157:0x01ef A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:159:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:162:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:165:0x0211  */
    /* JADX WARN: Code duplicated, block: B:168:0x025a  */
    /* JADX WARN: Code duplicated, block: B:171:0x0267  */
    /* JADX WARN: Code duplicated, block: B:174:0x0272  */
    /* JADX WARN: Code duplicated, block: B:176:0x0279  */
    /* JADX WARN: Code duplicated, block: B:179:0x0284  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a1  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        float f2;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        String str2;
        in.swiggy.android.overlays.imRatingCrouton.ui.a aVarC;
        boolean z4;
        in.swiggy.android.mvvm.home.viewmodel.g gVar;
        j0 j0Var;
        ObservableBoolean observableBoolean;
        long j6;
        boolean z5;
        long j7;
        long j8;
        boolean z6;
        long j9;
        boolean z7;
        long j10;
        long j11;
        boolean z8;
        long j12;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        ObservableBoolean observableBoolean4;
        ObservableBoolean observableBoolean5;
        ObservableBoolean observableBoolean6;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        in.swiggy.android.mvvm.home.viewmodel.w wVar = this.D;
        long j13 = 6139 & j2;
        long j14 = 5122;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j13 != 0) {
            long j15 = j2 & 5043;
            if (j15 != 0) {
                if (wVar != null) {
                    observableBoolean4 = wVar.x3;
                    j3 = 8192;
                    observableBoolean5 = wVar.A3;
                    observableBoolean6 = wVar.y3;
                } else {
                    j3 = 8192;
                    observableBoolean4 = null;
                    observableBoolean5 = null;
                    observableBoolean6 = null;
                }
                R(0, observableBoolean4);
                j4 = 16384;
                R(5, observableBoolean5);
                R(9, observableBoolean6);
                z = observableBoolean4 != null ? observableBoolean4.b : false;
                if (j15 != 0) {
                    j2 = z ? j2 | FileUtils.ONE_MB : j2 | 524288;
                }
                z2 = observableBoolean5 != null ? observableBoolean5.b : false;
                z3 = observableBoolean6 != null ? observableBoolean6.b : false;
            } else {
                j3 = 8192;
                j4 = 16384;
                z = false;
                z2 = false;
                z3 = false;
            }
            if ((5130 & j2) != 0) {
                dagger.a aVarM4 = wVar != null ? wVar.M4() : null;
                in.swiggy.android.launchApi.consumers.b bVar = aVarM4 != null ? (in.swiggy.android.launchApi.consumers.b) aVarM4.get() : null;
                if ((j2 & 4106) == 0) {
                    str2 = null;
                } else {
                    MutableLiveData mutableLiveData = bVar != null ? bVar.f55406l : null;
                    O(3, mutableLiveData);
                    if (mutableLiveData != null) {
                        str2 = (String) mutableLiveData.getValue();
                    } else {
                        str2 = null;
                    }
                }
                aVarC = ((j2 & 4098) == 0 || bVar == null) ? null : bVar.c();
                if ((j2 & 5122) != 0) {
                    MutableLiveData mutableLiveData2 = bVar != null ? bVar.t : null;
                    j5 = 4162;
                    O(10, mutableLiveData2);
                    if (mutableLiveData2 != null) {
                        str = (String) mutableLiveData2.getValue();
                    }
                } else {
                    j5 = 4162;
                }
                str = null;
            } else {
                j5 = 4162;
                str = null;
                str2 = null;
                aVarC = null;
            }
            if ((j2 & 4098) == 0 || wVar == null) {
                j14 = 5122;
                gVar = null;
                j0Var = null;
            } else {
                gVar = new in.swiggy.android.mvvm.home.viewmodel.g(wVar);
                j0Var = this.E;
                if (j0Var == null) {
                    j0Var = new j0(2);
                    this.E = j0Var;
                }
                j0Var.b = wVar;
            }
            if ((j2 & j5) != 0) {
                ObservableFloat observableFloat = wVar != null ? wVar.G3 : null;
                R(6, observableFloat);
                if (observableFloat != null) {
                    f3 = observableFloat.b;
                }
            }
            long j16 = j2 & 4226;
            if (j16 != 0) {
                observableBoolean = wVar != null ? wVar.H3 : null;
                R(7, observableBoolean);
                z4 = observableBoolean != null ? observableBoolean.b : false;
                if (j16 != 0) {
                    j2 = z4 ? j2 | j4 : j2 | j3;
                }
                i2 = z4 ? 0 : 8;
                f2 = f3;
            } else {
                f2 = f3;
                i2 = 0;
                z4 = false;
            }
            if ((j2 & FileUtils.ONE_MB) != 0) {
                if (wVar != null) {
                    observableBoolean3 = wVar.B3;
                } else {
                    observableBoolean3 = null;
                }
                j6 = j2;
                R(4, observableBoolean3);
                z5 = observableBoolean3 != null ? observableBoolean3.b : false;
                j7 = j6 & 5043;
                if (j7 != 0) {
                    if (!z) {
                        z5 = false;
                    }
                    if (j7 != 0) {
                        if (z5) {
                            j6 |= 262144;
                        } else {
                            j6 |= 131072;
                        }
                    }
                    z6 = z5;
                    j8 = j6;
                } else {
                    j8 = j6;
                    z6 = false;
                }
                if ((j8 & 262144) != 0) {
                    if (wVar != null) {
                        observableBoolean2 = wVar.v3;
                    } else {
                        observableBoolean2 = null;
                    }
                    j9 = j8;
                    R(8, observableBoolean2);
                    z7 = observableBoolean2 != null ? observableBoolean2.b : false;
                    j10 = j9 & 5043;
                    if (j10 != 0) {
                        if (!z6) {
                            z7 = false;
                        }
                        if (j10 != 0) {
                            if (z7) {
                                j9 |= 65536;
                            } else {
                                j9 |= 32768;
                            }
                        }
                        z8 = z7;
                        j11 = j9;
                    } else {
                        j11 = j9;
                        z8 = false;
                    }
                    if ((j11 & 65536) != 0) {
                        if (wVar != null) {
                            observableBoolean = wVar.H3;
                        }
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                            z4 = observableBoolean.b;
                        }
                        if ((j11 & 4226) != 0) {
                            if (z4) {
                                j11 |= j4;
                            } else {
                                j11 |= j3;
                            }
                        }
                    }
                    j12 = j11 & 5043;
                    if (j12 != 0 || !z8) {
                        z4 = false;
                    }
                    if ((j11 & 4098) != 0) {
                        kotlin.jvm.internal.m.m0(this.w, gVar);
                        androidx.transition.h.S(this.B, Haptic.Weak, j0Var);
                        this.C.Z(aVarC);
                    }
                    if ((4096 & j11) != 0) {
                        SwiggyImageView swiggyImageView = this.w;
                        com.facebook.appevents.c.W(swiggyImageView, swiggyImageView.getResources().getString(in.swiggy.android.commonapp.m.close_crouton), this.w.getResources().getString(in.swiggy.android.commonsui.ui.n.button), null, null, null);
                        SwiggyRatingBar.i(this.x, this.F);
                        in.swiggy.android.commonapp.bindingadapters.c.m0(this.B, false);
                        ConstraintLayout constraintLayout = this.B;
                        com.facebook.appevents.c.W(constraintLayout, constraintLayout.getResources().getString(in.swiggy.android.commonapp.m.accessibility_go_to_order_rating_page), null, null, null, null);
                    }
                    if ((j11 & j5) != 0) {
                        SwiggyRatingBar.j(this.x, f2);
                    }
                    if ((j11 & j14) != 0) {
                        com.bumptech.glide.d.y0(this.y, str);
                    }
                    if ((j11 & 4106) != 0) {
                        com.bumptech.glide.d.y0(this.z, str2);
                    }
                    if (j12 != 0) {
                        in.swiggy.android.mvvm.bindingadapters.b.v0(this.A, z4, z3, z2);
                    }
                    if ((j11 & 4226) != 0) {
                        kotlin.jvm.internal.m.d(this.C.f10142e, i2);
                    }
                    this.C.h();
                }
                j9 = j8;
                j10 = j9 & 5043;
                if (j10 != 0) {
                    if (!z6) {
                        z7 = false;
                    }
                    if (j10 != 0) {
                        if (z7) {
                            j9 |= 65536;
                        } else {
                            j9 |= 32768;
                        }
                    }
                    z8 = z7;
                    j11 = j9;
                } else {
                    j11 = j9;
                    z8 = false;
                }
                if ((j11 & 65536) != 0) {
                    if (wVar != null) {
                        observableBoolean = wVar.H3;
                    }
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    }
                    if ((j11 & 4226) != 0) {
                        if (z4) {
                            j11 |= j4;
                        } else {
                            j11 |= j3;
                        }
                    }
                }
                j12 = j11 & 5043;
                if (j12 != 0) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                if ((j11 & 4098) != 0) {
                    kotlin.jvm.internal.m.m0(this.w, gVar);
                    androidx.transition.h.S(this.B, Haptic.Weak, j0Var);
                    this.C.Z(aVarC);
                }
                if ((4096 & j11) != 0) {
                    SwiggyImageView swiggyImageView2 = this.w;
                    com.facebook.appevents.c.W(swiggyImageView2, swiggyImageView2.getResources().getString(in.swiggy.android.commonapp.m.close_crouton), this.w.getResources().getString(in.swiggy.android.commonsui.ui.n.button), null, null, null);
                    SwiggyRatingBar.i(this.x, this.F);
                    in.swiggy.android.commonapp.bindingadapters.c.m0(this.B, false);
                    ConstraintLayout constraintLayout2 = this.B;
                    com.facebook.appevents.c.W(constraintLayout2, constraintLayout2.getResources().getString(in.swiggy.android.commonapp.m.accessibility_go_to_order_rating_page), null, null, null, null);
                }
                if ((j11 & j5) != 0) {
                    SwiggyRatingBar.j(this.x, f2);
                }
                if ((j11 & j14) != 0) {
                    com.bumptech.glide.d.y0(this.y, str);
                }
                if ((j11 & 4106) != 0) {
                    com.bumptech.glide.d.y0(this.z, str2);
                }
                if (j12 != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.v0(this.A, z4, z3, z2);
                }
                if ((j11 & 4226) != 0) {
                    kotlin.jvm.internal.m.d(this.C.f10142e, i2);
                }
                this.C.h();
            }
            j6 = j2;
            j7 = j6 & 5043;
            if (j7 != 0) {
                if (!z) {
                    z5 = false;
                }
                if (j7 != 0) {
                    if (z5) {
                        j6 |= 262144;
                    } else {
                        j6 |= 131072;
                    }
                }
                z6 = z5;
                j8 = j6;
            } else {
                j8 = j6;
                z6 = false;
            }
            if ((j8 & 262144) != 0) {
                if (wVar != null) {
                    observableBoolean2 = wVar.v3;
                } else {
                    observableBoolean2 = null;
                }
                j9 = j8;
                R(8, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                j10 = j9 & 5043;
                if (j10 != 0) {
                    if (!z6) {
                        z7 = false;
                    }
                    if (j10 != 0) {
                        if (z7) {
                            j9 |= 65536;
                        } else {
                            j9 |= 32768;
                        }
                    }
                    z8 = z7;
                    j11 = j9;
                } else {
                    j11 = j9;
                    z8 = false;
                }
                if ((j11 & 65536) != 0) {
                    if (wVar != null) {
                        observableBoolean = wVar.H3;
                    }
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    }
                    if ((j11 & 4226) != 0) {
                        if (z4) {
                            j11 |= j4;
                        } else {
                            j11 |= j3;
                        }
                    }
                }
                j12 = j11 & 5043;
                if (j12 != 0) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                if ((j11 & 4098) != 0) {
                    kotlin.jvm.internal.m.m0(this.w, gVar);
                    androidx.transition.h.S(this.B, Haptic.Weak, j0Var);
                    this.C.Z(aVarC);
                }
                if ((4096 & j11) != 0) {
                    SwiggyImageView swiggyImageView3 = this.w;
                    com.facebook.appevents.c.W(swiggyImageView3, swiggyImageView3.getResources().getString(in.swiggy.android.commonapp.m.close_crouton), this.w.getResources().getString(in.swiggy.android.commonsui.ui.n.button), null, null, null);
                    SwiggyRatingBar.i(this.x, this.F);
                    in.swiggy.android.commonapp.bindingadapters.c.m0(this.B, false);
                    ConstraintLayout constraintLayout3 = this.B;
                    com.facebook.appevents.c.W(constraintLayout3, constraintLayout3.getResources().getString(in.swiggy.android.commonapp.m.accessibility_go_to_order_rating_page), null, null, null, null);
                }
                if ((j11 & j5) != 0) {
                    SwiggyRatingBar.j(this.x, f2);
                }
                if ((j11 & j14) != 0) {
                    com.bumptech.glide.d.y0(this.y, str);
                }
                if ((j11 & 4106) != 0) {
                    com.bumptech.glide.d.y0(this.z, str2);
                }
                if (j12 != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.v0(this.A, z4, z3, z2);
                }
                if ((j11 & 4226) != 0) {
                    kotlin.jvm.internal.m.d(this.C.f10142e, i2);
                }
                this.C.h();
            }
            j9 = j8;
            j10 = j9 & 5043;
            if (j10 != 0) {
                if (!z6) {
                    z7 = false;
                }
                if (j10 != 0) {
                    if (z7) {
                        j9 |= 65536;
                    } else {
                        j9 |= 32768;
                    }
                }
                z8 = z7;
                j11 = j9;
            } else {
                j11 = j9;
                z8 = false;
            }
            if ((j11 & 65536) != 0) {
                if (wVar != null) {
                    observableBoolean = wVar.H3;
                }
                R(7, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                }
                if ((j11 & 4226) != 0) {
                    if (z4) {
                        j11 |= j4;
                    } else {
                        j11 |= j3;
                    }
                }
            }
            j12 = j11 & 5043;
            if (j12 != 0) {
                z4 = false;
            } else {
                z4 = false;
            }
            if ((j11 & 4098) != 0) {
                kotlin.jvm.internal.m.m0(this.w, gVar);
                androidx.transition.h.S(this.B, Haptic.Weak, j0Var);
                this.C.Z(aVarC);
            }
            if ((4096 & j11) != 0) {
                SwiggyImageView swiggyImageView4 = this.w;
                com.facebook.appevents.c.W(swiggyImageView4, swiggyImageView4.getResources().getString(in.swiggy.android.commonapp.m.close_crouton), this.w.getResources().getString(in.swiggy.android.commonsui.ui.n.button), null, null, null);
                SwiggyRatingBar.i(this.x, this.F);
                in.swiggy.android.commonapp.bindingadapters.c.m0(this.B, false);
                ConstraintLayout constraintLayout4 = this.B;
                com.facebook.appevents.c.W(constraintLayout4, constraintLayout4.getResources().getString(in.swiggy.android.commonapp.m.accessibility_go_to_order_rating_page), null, null, null, null);
            }
            if ((j11 & j5) != 0) {
                SwiggyRatingBar.j(this.x, f2);
            }
            if ((j11 & j14) != 0) {
                com.bumptech.glide.d.y0(this.y, str);
            }
            if ((j11 & 4106) != 0) {
                com.bumptech.glide.d.y0(this.z, str2);
            }
            if (j12 != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.v0(this.A, z4, z3, z2);
            }
            if ((j11 & 4226) != 0) {
                kotlin.jvm.internal.m.d(this.C.f10142e, i2);
            }
            this.C.h();
        }
        j14 = 5122;
        j3 = 8192;
        j4 = 16384;
        j5 = 4162;
        f2 = 0.0f;
        i2 = 0;
        z = false;
        z2 = false;
        z3 = false;
        str = null;
        str2 = null;
        aVarC = null;
        z4 = false;
        gVar = null;
        j0Var = null;
        observableBoolean = null;
        if ((j2 & FileUtils.ONE_MB) != 0) {
            if (wVar != null) {
                observableBoolean3 = wVar.B3;
            } else {
                observableBoolean3 = null;
            }
            j6 = j2;
            R(4, observableBoolean3);
            if (observableBoolean3 != null) {
            }
            j7 = j6 & 5043;
            if (j7 != 0) {
                if (!z) {
                    z5 = false;
                }
                if (j7 != 0) {
                    if (z5) {
                        j6 |= 262144;
                    } else {
                        j6 |= 131072;
                    }
                }
                z6 = z5;
                j8 = j6;
            } else {
                j8 = j6;
                z6 = false;
            }
            if ((j8 & 262144) != 0) {
                if (wVar != null) {
                    observableBoolean2 = wVar.v3;
                } else {
                    observableBoolean2 = null;
                }
                j9 = j8;
                R(8, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                j10 = j9 & 5043;
                if (j10 != 0) {
                    if (!z6) {
                        z7 = false;
                    }
                    if (j10 != 0) {
                        if (z7) {
                            j9 |= 65536;
                        } else {
                            j9 |= 32768;
                        }
                    }
                    z8 = z7;
                    j11 = j9;
                } else {
                    j11 = j9;
                    z8 = false;
                }
                if ((j11 & 65536) != 0) {
                    if (wVar != null) {
                        observableBoolean = wVar.H3;
                    }
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    }
                    if ((j11 & 4226) != 0) {
                        if (z4) {
                            j11 |= j4;
                        } else {
                            j11 |= j3;
                        }
                    }
                }
                j12 = j11 & 5043;
                if (j12 != 0) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                if ((j11 & 4098) != 0) {
                    kotlin.jvm.internal.m.m0(this.w, gVar);
                    androidx.transition.h.S(this.B, Haptic.Weak, j0Var);
                    this.C.Z(aVarC);
                }
                if ((4096 & j11) != 0) {
                    SwiggyImageView swiggyImageView5 = this.w;
                    com.facebook.appevents.c.W(swiggyImageView5, swiggyImageView5.getResources().getString(in.swiggy.android.commonapp.m.close_crouton), this.w.getResources().getString(in.swiggy.android.commonsui.ui.n.button), null, null, null);
                    SwiggyRatingBar.i(this.x, this.F);
                    in.swiggy.android.commonapp.bindingadapters.c.m0(this.B, false);
                    ConstraintLayout constraintLayout5 = this.B;
                    com.facebook.appevents.c.W(constraintLayout5, constraintLayout5.getResources().getString(in.swiggy.android.commonapp.m.accessibility_go_to_order_rating_page), null, null, null, null);
                }
                if ((j11 & j5) != 0) {
                    SwiggyRatingBar.j(this.x, f2);
                }
                if ((j11 & j14) != 0) {
                    com.bumptech.glide.d.y0(this.y, str);
                }
                if ((j11 & 4106) != 0) {
                    com.bumptech.glide.d.y0(this.z, str2);
                }
                if (j12 != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.v0(this.A, z4, z3, z2);
                }
                if ((j11 & 4226) != 0) {
                    kotlin.jvm.internal.m.d(this.C.f10142e, i2);
                }
                this.C.h();
            }
            j9 = j8;
            j10 = j9 & 5043;
            if (j10 != 0) {
                if (!z6) {
                    z7 = false;
                }
                if (j10 != 0) {
                    if (z7) {
                        j9 |= 65536;
                    } else {
                        j9 |= 32768;
                    }
                }
                z8 = z7;
                j11 = j9;
            } else {
                j11 = j9;
                z8 = false;
            }
            if ((j11 & 65536) != 0) {
                if (wVar != null) {
                    observableBoolean = wVar.H3;
                }
                R(7, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                }
                if ((j11 & 4226) != 0) {
                    if (z4) {
                        j11 |= j4;
                    } else {
                        j11 |= j3;
                    }
                }
            }
            j12 = j11 & 5043;
            if (j12 != 0) {
                z4 = false;
            } else {
                z4 = false;
            }
            if ((j11 & 4098) != 0) {
                kotlin.jvm.internal.m.m0(this.w, gVar);
                androidx.transition.h.S(this.B, Haptic.Weak, j0Var);
                this.C.Z(aVarC);
            }
            if ((4096 & j11) != 0) {
                SwiggyImageView swiggyImageView6 = this.w;
                com.facebook.appevents.c.W(swiggyImageView6, swiggyImageView6.getResources().getString(in.swiggy.android.commonapp.m.close_crouton), this.w.getResources().getString(in.swiggy.android.commonsui.ui.n.button), null, null, null);
                SwiggyRatingBar.i(this.x, this.F);
                in.swiggy.android.commonapp.bindingadapters.c.m0(this.B, false);
                ConstraintLayout constraintLayout6 = this.B;
                com.facebook.appevents.c.W(constraintLayout6, constraintLayout6.getResources().getString(in.swiggy.android.commonapp.m.accessibility_go_to_order_rating_page), null, null, null, null);
            }
            if ((j11 & j5) != 0) {
                SwiggyRatingBar.j(this.x, f2);
            }
            if ((j11 & j14) != 0) {
                com.bumptech.glide.d.y0(this.y, str);
            }
            if ((j11 & 4106) != 0) {
                com.bumptech.glide.d.y0(this.z, str2);
            }
            if (j12 != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.v0(this.A, z4, z3, z2);
            }
            if ((j11 & 4226) != 0) {
                kotlin.jvm.internal.m.d(this.C.f10142e, i2);
            }
            this.C.h();
        }
        j6 = j2;
        j7 = j6 & 5043;
        if (j7 != 0) {
            if (!z) {
                z5 = false;
            }
            if (j7 != 0) {
                if (z5) {
                    j6 |= 262144;
                } else {
                    j6 |= 131072;
                }
            }
            z6 = z5;
            j8 = j6;
        } else {
            j8 = j6;
            z6 = false;
        }
        if ((j8 & 262144) != 0) {
            if (wVar != null) {
                observableBoolean2 = wVar.v3;
            } else {
                observableBoolean2 = null;
            }
            j9 = j8;
            R(8, observableBoolean2);
            if (observableBoolean2 != null) {
            }
            j10 = j9 & 5043;
            if (j10 != 0) {
                if (!z6) {
                    z7 = false;
                }
                if (j10 != 0) {
                    if (z7) {
                        j9 |= 65536;
                    } else {
                        j9 |= 32768;
                    }
                }
                z8 = z7;
                j11 = j9;
            } else {
                j11 = j9;
                z8 = false;
            }
            if ((j11 & 65536) != 0) {
                if (wVar != null) {
                    observableBoolean = wVar.H3;
                }
                R(7, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                }
                if ((j11 & 4226) != 0) {
                    if (z4) {
                        j11 |= j4;
                    } else {
                        j11 |= j3;
                    }
                }
            }
            j12 = j11 & 5043;
            if (j12 != 0) {
                z4 = false;
            } else {
                z4 = false;
            }
            if ((j11 & 4098) != 0) {
                kotlin.jvm.internal.m.m0(this.w, gVar);
                androidx.transition.h.S(this.B, Haptic.Weak, j0Var);
                this.C.Z(aVarC);
            }
            if ((4096 & j11) != 0) {
                SwiggyImageView swiggyImageView7 = this.w;
                com.facebook.appevents.c.W(swiggyImageView7, swiggyImageView7.getResources().getString(in.swiggy.android.commonapp.m.close_crouton), this.w.getResources().getString(in.swiggy.android.commonsui.ui.n.button), null, null, null);
                SwiggyRatingBar.i(this.x, this.F);
                in.swiggy.android.commonapp.bindingadapters.c.m0(this.B, false);
                ConstraintLayout constraintLayout7 = this.B;
                com.facebook.appevents.c.W(constraintLayout7, constraintLayout7.getResources().getString(in.swiggy.android.commonapp.m.accessibility_go_to_order_rating_page), null, null, null, null);
            }
            if ((j11 & j5) != 0) {
                SwiggyRatingBar.j(this.x, f2);
            }
            if ((j11 & j14) != 0) {
                com.bumptech.glide.d.y0(this.y, str);
            }
            if ((j11 & 4106) != 0) {
                com.bumptech.glide.d.y0(this.z, str2);
            }
            if (j12 != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.v0(this.A, z4, z3, z2);
            }
            if ((j11 & 4226) != 0) {
                kotlin.jvm.internal.m.d(this.C.f10142e, i2);
            }
            this.C.h();
        }
        j9 = j8;
        j10 = j9 & 5043;
        if (j10 != 0) {
            if (!z6) {
                z7 = false;
            }
            if (j10 != 0) {
                if (z7) {
                    j9 |= 65536;
                } else {
                    j9 |= 32768;
                }
            }
            z8 = z7;
            j11 = j9;
        } else {
            j11 = j9;
            z8 = false;
        }
        if ((j11 & 65536) != 0) {
            if (wVar != null) {
                observableBoolean = wVar.H3;
            }
            R(7, observableBoolean);
            if (observableBoolean != null) {
                z4 = observableBoolean.b;
            }
            if ((j11 & 4226) != 0) {
                if (z4) {
                    j11 |= j4;
                } else {
                    j11 |= j3;
                }
            }
        }
        j12 = j11 & 5043;
        if (j12 != 0) {
            z4 = false;
        } else {
            z4 = false;
        }
        if ((j11 & 4098) != 0) {
            kotlin.jvm.internal.m.m0(this.w, gVar);
            androidx.transition.h.S(this.B, Haptic.Weak, j0Var);
            this.C.Z(aVarC);
        }
        if ((4096 & j11) != 0) {
            SwiggyImageView swiggyImageView8 = this.w;
            com.facebook.appevents.c.W(swiggyImageView8, swiggyImageView8.getResources().getString(in.swiggy.android.commonapp.m.close_crouton), this.w.getResources().getString(in.swiggy.android.commonsui.ui.n.button), null, null, null);
            SwiggyRatingBar.i(this.x, this.F);
            in.swiggy.android.commonapp.bindingadapters.c.m0(this.B, false);
            ConstraintLayout constraintLayout8 = this.B;
            com.facebook.appevents.c.W(constraintLayout8, constraintLayout8.getResources().getString(in.swiggy.android.commonapp.m.accessibility_go_to_order_rating_page), null, null, null, null);
        }
        if ((j11 & j5) != 0) {
            SwiggyRatingBar.j(this.x, f2);
        }
        if ((j11 & j14) != 0) {
            com.bumptech.glide.d.y0(this.y, str);
        }
        if ((j11 & 4106) != 0) {
            com.bumptech.glide.d.y0(this.z, str2);
        }
        if (j12 != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.v0(this.A, z4, z3, z2);
        }
        if ((j11 & 4226) != 0) {
            kotlin.jvm.internal.m.d(this.C.f10142e, i2);
        }
        this.C.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.G != 0) {
                    return true;
                }
                return this.C.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 4096L;
        }
        this.C.t();
        C();
    }
}
