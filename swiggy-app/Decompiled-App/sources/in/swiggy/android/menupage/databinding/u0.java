package in.swiggy.android.menupage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.menupage.view.CartFabV4;
import in.swiggy.android.view.SwiggyCardView;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function0;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class u0 extends t0 {
    public static final androidx.work.impl.model.z T;
    public static final SparseIntArray U;
    public long S;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(21);
        T = zVar;
        zVar.Q(0, new String[]{"menu_offer_nudge_view"}, new int[]{8}, new int[]{in.swiggy.android.foodcartcommons.d.menu_offer_nudge_view});
        SparseIntArray sparseIntArray = new SparseIntArray();
        U = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.cart_fab_container_toing_stub, 7);
        sparseIntArray.put(in.swiggy.android.menupage.i.confetti_view, 9);
        sparseIntArray.put(in.swiggy.android.menupage.i.nudge_horizontal_ll, 10);
        sparseIntArray.put(in.swiggy.android.menupage.i.circular_progress_bar_frame_layout, 11);
        sparseIntArray.put(in.swiggy.android.menupage.i.circle_1, 12);
        sparseIntArray.put(in.swiggy.android.menupage.i.unlock_animation, 13);
        sparseIntArray.put(in.swiggy.android.menupage.i.circle_2, 14);
        sparseIntArray.put(in.swiggy.android.menupage.i.unlock_animation_2, 15);
        sparseIntArray.put(in.swiggy.android.menupage.i.nudge_text_linear_layout, 16);
        sparseIntArray.put(in.swiggy.android.menupage.i.header_txt, 17);
        sparseIntArray.put(in.swiggy.android.menupage.i.header_txt_2, 18);
        sparseIntArray.put(in.swiggy.android.menupage.i.sub_header_text, 19);
        sparseIntArray.put(in.swiggy.android.menupage.i.content_nudge_stub, 20);
    }

    public u0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 21, T, U);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        CartFabV4 cartFabV4 = (CartFabV4) objArrX[6];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[7]);
        CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) objArrX[12];
        CircularProgressIndicator circularProgressIndicator2 = (CircularProgressIndicator) objArrX[14];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[9];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[20]);
        SwiggyCardView swiggyCardView = (SwiggyCardView) objArrX[5];
        DlsTextView dlsTextView = (DlsTextView) objArrX[17];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[18];
        in.swiggy.android.foodcartcommons.databinding.i iVar = (in.swiggy.android.foodcartcommons.databinding.i) objArrX[8];
        LinearLayout linearLayout = (LinearLayout) objArrX[10];
        super(gVar, view, frameLayout, cartFabV4, bVar, circularProgressIndicator, circularProgressIndicator2, dLSLottieAnimationView, bVar2, swiggyCardView, dlsTextView, dlsTextView2, iVar, linearLayout, (LinearLayout) objArrX[4], (LinearLayout) objArrX[1], (MaterialCardView) objArrX[3], (DlsTextView) objArrX[19], (View) objArrX[2], (DLSLottieAnimationView) objArrX[13], (DLSLottieAnimationView) objArrX[15]);
        this.S = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.f6555e = this;
        this.C.f6555e = this;
        this.D.setTag(null);
        in.swiggy.android.foodcartcommons.databinding.i iVar2 = this.G;
        if (iVar2 != null) {
            iVar2.f10148k = this;
        }
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        this.M.setTag(null);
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
                    this.S |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.S |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.S |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.S |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.S |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.S |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.S |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.S |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.S |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.S |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.S |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.S |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.S |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.S |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.S |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.S |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.S |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.S |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.S |= 262144;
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
        this.G.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.android.menupage.viewmodel.s) obj);
            return true;
        }
        if (26 != i2) {
            return false;
        }
        Z((Function0) obj);
        return true;
    }

    @Override // in.swiggy.android.menupage.databinding.t0
    public final void Z(Function0 function0) {
        this.Q = function0;
        synchronized (this) {
            this.S |= 524288;
        }
        c(26);
        C();
    }

    @Override // in.swiggy.android.menupage.databinding.t0
    public final void a0(in.swiggy.android.menupage.viewmodel.s sVar) {
        R(3, sVar);
        this.P = sVar;
        synchronized (this) {
            this.S |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:106:0x015d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x015f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0164  */
    /* JADX WARN: Code duplicated, block: B:112:0x016d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0170  */
    /* JADX WARN: Code duplicated, block: B:117:0x0179 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x017b  */
    /* JADX WARN: Code duplicated, block: B:120:0x0180  */
    /* JADX WARN: Code duplicated, block: B:123:0x0189  */
    /* JADX WARN: Code duplicated, block: B:124:0x018c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0195 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0197  */
    /* JADX WARN: Code duplicated, block: B:131:0x019c  */
    /* JADX WARN: Code duplicated, block: B:134:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:139:0x01b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:146:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:181:0x0283 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x0285  */
    /* JADX WARN: Code duplicated, block: B:183:0x0288  */
    /* JADX WARN: Code duplicated, block: B:185:0x028b  */
    /* JADX WARN: Code duplicated, block: B:187:0x0292  */
    /* JADX WARN: Code duplicated, block: B:190:0x0299  */
    /* JADX WARN: Code duplicated, block: B:192:0x029e  */
    /* JADX WARN: Code duplicated, block: B:194:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:197:0x02af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:199:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:201:0x02b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:202:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:203:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:204:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:208:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:211:0x02d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:212:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:214:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:217:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:219:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:222:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:223:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:225:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:230:0x030e  */
    /* JADX WARN: Code duplicated, block: B:232:0x0311  */
    /* JADX WARN: Code duplicated, block: B:233:0x0319  */
    /* JADX WARN: Code duplicated, block: B:236:0x0321  */
    /* JADX WARN: Code duplicated, block: B:238:0x032e  */
    /* JADX WARN: Code duplicated, block: B:241:0x0340  */
    /* JADX WARN: Code duplicated, block: B:243:0x0346  */
    /* JADX WARN: Code duplicated, block: B:245:0x034a  */
    /* JADX WARN: Code duplicated, block: B:252:0x035e  */
    /* JADX WARN: Code duplicated, block: B:258:0x036d  */
    /* JADX WARN: Code duplicated, block: B:259:0x036f  */
    /* JADX WARN: Code duplicated, block: B:267:0x037f  */
    /* JADX WARN: Code duplicated, block: B:276:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:279:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:281:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:282:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:285:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:287:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:290:0x040b  */
    /* JADX WARN: Code duplicated, block: B:291:0x0417  */
    /* JADX WARN: Code duplicated, block: B:294:0x042c  */
    /* JADX WARN: Code duplicated, block: B:297:0x043a  */
    /* JADX WARN: Code duplicated, block: B:300:0x045a  */
    /* JADX WARN: Code duplicated, block: B:302:0x0461  */
    /* JADX WARN: Code duplicated, block: B:305:0x046d  */
    /* JADX WARN: Code duplicated, block: B:308:0x0478  */
    /* JADX WARN: Code duplicated, block: B:311:0x0487  */
    /* JADX WARN: Code duplicated, block: B:314:0x0493  */
    /* JADX WARN: Code duplicated, block: B:317:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:320:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:327:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:77:0x0112  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i2;
        boolean z;
        in.swiggy.android.menu.componentviewmodel.pop.b bVar;
        int i3;
        int i4;
        in.swiggy.android.mvvm.viewmodels.k kVar;
        boolean z2;
        boolean z3;
        ObservableBoolean observableBoolean;
        boolean z4;
        boolean z5;
        int i5;
        androidx.databinding.n nVar;
        boolean z6;
        boolean z7;
        boolean z8;
        in.swiggy.android.feature.menuv2.viewmodel.d dVar;
        boolean z9;
        boolean z10;
        int i6;
        boolean z11;
        long j7;
        long j8;
        boolean z12;
        boolean z13;
        long j9;
        androidx.databinding.z zVar;
        androidx.databinding.z zVar2;
        SwiggyCardView swiggyCardView;
        WeakHashMap weakHashMap;
        Object aVar;
        in.swiggy.android.menupage.bindingadapters.a aVar2;
        SwiggyCardView swiggyCardView2;
        Boolean boolValueOf;
        CartFabV4 cartFabV4;
        in.swiggy.android.mvvm.viewmodels.k kVar2;
        boolean z14;
        ObservableBoolean observableBoolean2;
        boolean z15;
        ObservableBoolean observableBoolean3;
        ObservableBoolean observableBoolean4;
        in.swiggy.android.feature.menuv2.viewmodel.d dVarX4;
        ObservableBoolean observableBoolean5;
        in.swiggy.grouporder.m mVar;
        ObservableBoolean observableBoolean6;
        boolean z16;
        in.swiggy.android.feature.menuv2.viewmodel.d dVarX5;
        boolean z17;
        boolean z18;
        boolean z19;
        int i7;
        int i8;
        boolean z20;
        in.swiggy.android.menu.componentviewmodel.pop.b bVar2;
        in.swiggy.android.menu.componentviewmodel.pop.b bVar3;
        long j10;
        boolean z21;
        int i9;
        int i10;
        boolean z22;
        ObservableBoolean observableBoolean7;
        ObservableBoolean observableBoolean8;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableBoolean observableBoolean9;
        synchronized (this) {
            j2 = this.S;
            this.S = 0L;
        }
        in.swiggy.android.menupage.viewmodel.s sVar = this.P;
        Function0 function0 = this.Q;
        if ((2096639 & j2) != 0) {
            if ((j2 & 1656857) != 0) {
                if (sVar != null) {
                    dVarX5 = sVar.X4();
                    j3 = 1052680;
                    observableBoolean9 = sVar.u4;
                } else {
                    j3 = 1052680;
                    dVarX5 = null;
                    observableBoolean9 = null;
                }
                R(0, dVarX5);
                R(14, observableBoolean9);
                observableBoolean = dVarX5 != null ? dVarX5.A : null;
                R(4, observableBoolean);
                z3 = observableBoolean9 != null ? observableBoolean9.b : false;
                j4 = 1312776;
                z4 = observableBoolean != null ? observableBoolean.b : false;
            } else {
                j3 = 1052680;
                j4 = 1312776;
                z3 = false;
                z4 = false;
                dVarX5 = null;
                observableBoolean = null;
            }
            long j11 = j2 & 1048584;
            j5 = 1083400;
            if (j11 != 0) {
                boolean zBooleanValue = sVar != null ? ((Boolean) sVar.N4.getF87262a()).booleanValue() : false;
                if (j11 != 0) {
                    j2 |= zBooleanValue ? 16777216L : 8388608L;
                }
                z5 = !zBooleanValue;
                i5 = zBooleanValue ? 0 : 8;
            } else {
                z5 = false;
                i5 = 0;
            }
            long j12 = j2 & 1048985;
            if (j12 != 0) {
                ObservableBoolean observableBoolean10 = sVar != null ? sVar.s4 : null;
                R(7, observableBoolean10);
                z17 = observableBoolean10 != null ? observableBoolean10.b : false;
                if (j12 != 0) {
                    j2 = z17 ? j2 | 67108864 : j2 | 33554432;
                }
            } else {
                z17 = false;
            }
            if ((j2 & 1961087) != 0) {
                kVar = sVar != null ? sVar.D : null;
                R(11, kVar);
                if ((j2 & 1050636) == 0) {
                    z18 = false;
                } else {
                    ObservableBoolean observableBoolean11 = kVar != null ? kVar.H : null;
                    R(2, observableBoolean11);
                    if (observableBoolean11 != null) {
                        z18 = observableBoolean11.b;
                    } else {
                        z18 = false;
                    }
                }
                if ((j2 & 1050664) == 0) {
                    i2 = 0;
                } else {
                    ObservableInt observableInt3 = kVar != null ? kVar.W : null;
                    R(5, observableInt3);
                    if (observableInt3 != null) {
                        i2 = observableInt3.b;
                    } else {
                        i2 = 0;
                    }
                }
                long j13 = j2 & 1050698;
                long j14 = j2;
                if (j13 != 0) {
                    ObservableBoolean observableBoolean12 = kVar != null ? kVar.T : null;
                    R(6, observableBoolean12);
                    boolean z23 = observableBoolean12 != null ? observableBoolean12.b : false;
                    if (j13 != 0) {
                        j14 = z23 ? j14 | 268435456 : j14 | 134217728;
                    }
                    z6 = z23;
                    j2 = j14;
                } else {
                    z6 = false;
                }
                if ((j2 & 1051656) != 0) {
                    j10 = j2;
                    ObservableBoolean observableBoolean13 = kVar != null ? kVar.e2 : null;
                    R(10, observableBoolean13);
                    z21 = observableBoolean13 != null ? observableBoolean13.b : false;
                    if ((j10 & 1058824) != 0) {
                        if (kVar != null) {
                            observableInt2 = kVar.V;
                        } else {
                            observableInt2 = null;
                        }
                        z19 = z21;
                        R(13, observableInt2);
                        i9 = observableInt2 != null ? observableInt2.b : 0;
                        if ((j10 & 1083400) != 0) {
                            if (kVar != null) {
                                observableInt = kVar.Z;
                            } else {
                                observableInt = null;
                            }
                            i7 = i9;
                            R(15, observableInt);
                            i10 = observableInt != null ? observableInt.b : 0;
                            if ((j10 & 1656857) != 0) {
                                if (kVar != null) {
                                    observableBoolean8 = kVar.v;
                                } else {
                                    observableBoolean8 = null;
                                }
                                i8 = i10;
                                R(16, observableBoolean8);
                                z22 = observableBoolean8 != null ? observableBoolean8.b : false;
                                if ((j10 & j4) != 0) {
                                    if (kVar != null) {
                                        observableBoolean7 = kVar.S;
                                    } else {
                                        observableBoolean7 = null;
                                    }
                                    z20 = z22;
                                    R(18, observableBoolean7);
                                    if (observableBoolean7 != null) {
                                        long j15 = j10;
                                        z = observableBoolean7.b;
                                        j2 = j15;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j10;
                                z = false;
                            } else {
                                i8 = i10;
                            }
                            if ((j10 & j4) != 0) {
                                if (kVar != null) {
                                    observableBoolean7 = kVar.S;
                                } else {
                                    observableBoolean7 = null;
                                }
                                z20 = z22;
                                R(18, observableBoolean7);
                                if (observableBoolean7 != null) {
                                    long j16 = j10;
                                    z = observableBoolean7.b;
                                    j2 = j16;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j10;
                            z = false;
                        } else {
                            i7 = i9;
                        }
                        if ((j10 & 1656857) != 0) {
                            if (kVar != null) {
                                observableBoolean8 = kVar.v;
                            } else {
                                observableBoolean8 = null;
                            }
                            i8 = i10;
                            R(16, observableBoolean8);
                            if (observableBoolean8 != null) {
                            }
                            if ((j10 & j4) != 0) {
                                if (kVar != null) {
                                    observableBoolean7 = kVar.S;
                                } else {
                                    observableBoolean7 = null;
                                }
                                z20 = z22;
                                R(18, observableBoolean7);
                                if (observableBoolean7 != null) {
                                    long j17 = j10;
                                    z = observableBoolean7.b;
                                    j2 = j17;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j10;
                            z = false;
                        } else {
                            i8 = i10;
                        }
                        if ((j10 & j4) != 0) {
                            if (kVar != null) {
                                observableBoolean7 = kVar.S;
                            } else {
                                observableBoolean7 = null;
                            }
                            z20 = z22;
                            R(18, observableBoolean7);
                            if (observableBoolean7 != null) {
                                long j18 = j10;
                                z = observableBoolean7.b;
                                j2 = j18;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j10;
                        z = false;
                    } else {
                        z19 = z21;
                    }
                    if ((j10 & 1083400) != 0) {
                        if (kVar != null) {
                            observableInt = kVar.Z;
                        } else {
                            observableInt = null;
                        }
                        i7 = i9;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j10 & 1656857) != 0) {
                            if (kVar != null) {
                                observableBoolean8 = kVar.v;
                            } else {
                                observableBoolean8 = null;
                            }
                            i8 = i10;
                            R(16, observableBoolean8);
                            if (observableBoolean8 != null) {
                            }
                            if ((j10 & j4) != 0) {
                                if (kVar != null) {
                                    observableBoolean7 = kVar.S;
                                } else {
                                    observableBoolean7 = null;
                                }
                                z20 = z22;
                                R(18, observableBoolean7);
                                if (observableBoolean7 != null) {
                                    long j19 = j10;
                                    z = observableBoolean7.b;
                                    j2 = j19;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j10;
                            z = false;
                        } else {
                            i8 = i10;
                        }
                        if ((j10 & j4) != 0) {
                            if (kVar != null) {
                                observableBoolean7 = kVar.S;
                            } else {
                                observableBoolean7 = null;
                            }
                            z20 = z22;
                            R(18, observableBoolean7);
                            if (observableBoolean7 != null) {
                                long j110 = j10;
                                z = observableBoolean7.b;
                                j2 = j110;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j10;
                        z = false;
                    } else {
                        i7 = i9;
                    }
                    if ((j10 & 1656857) != 0) {
                        if (kVar != null) {
                            observableBoolean8 = kVar.v;
                        } else {
                            observableBoolean8 = null;
                        }
                        i8 = i10;
                        R(16, observableBoolean8);
                        if (observableBoolean8 != null) {
                        }
                        if ((j10 & j4) != 0) {
                            if (kVar != null) {
                                observableBoolean7 = kVar.S;
                            } else {
                                observableBoolean7 = null;
                            }
                            z20 = z22;
                            R(18, observableBoolean7);
                            if (observableBoolean7 != null) {
                                long j111 = j10;
                                z = observableBoolean7.b;
                                j2 = j111;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j10;
                        z = false;
                    } else {
                        i8 = i10;
                    }
                    if ((j10 & j4) != 0) {
                        if (kVar != null) {
                            observableBoolean7 = kVar.S;
                        } else {
                            observableBoolean7 = null;
                        }
                        z20 = z22;
                        R(18, observableBoolean7);
                        if (observableBoolean7 != null) {
                            long j112 = j10;
                            z = observableBoolean7.b;
                            j2 = j112;
                        }
                    } else {
                        z20 = z22;
                    }
                    j2 = j10;
                    z = false;
                } else {
                    j10 = j2;
                }
                if ((j10 & 1058824) != 0) {
                    if (kVar != null) {
                        observableInt2 = kVar.V;
                    } else {
                        observableInt2 = null;
                    }
                    z19 = z21;
                    R(13, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j10 & 1083400) != 0) {
                        if (kVar != null) {
                            observableInt = kVar.Z;
                        } else {
                            observableInt = null;
                        }
                        i7 = i9;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j10 & 1656857) != 0) {
                            if (kVar != null) {
                                observableBoolean8 = kVar.v;
                            } else {
                                observableBoolean8 = null;
                            }
                            i8 = i10;
                            R(16, observableBoolean8);
                            if (observableBoolean8 != null) {
                            }
                            if ((j10 & j4) != 0) {
                                if (kVar != null) {
                                    observableBoolean7 = kVar.S;
                                } else {
                                    observableBoolean7 = null;
                                }
                                z20 = z22;
                                R(18, observableBoolean7);
                                if (observableBoolean7 != null) {
                                    long j113 = j10;
                                    z = observableBoolean7.b;
                                    j2 = j113;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j10;
                            z = false;
                        } else {
                            i8 = i10;
                        }
                        if ((j10 & j4) != 0) {
                            if (kVar != null) {
                                observableBoolean7 = kVar.S;
                            } else {
                                observableBoolean7 = null;
                            }
                            z20 = z22;
                            R(18, observableBoolean7);
                            if (observableBoolean7 != null) {
                                long j114 = j10;
                                z = observableBoolean7.b;
                                j2 = j114;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j10;
                        z = false;
                    } else {
                        i7 = i9;
                    }
                    if ((j10 & 1656857) != 0) {
                        if (kVar != null) {
                            observableBoolean8 = kVar.v;
                        } else {
                            observableBoolean8 = null;
                        }
                        i8 = i10;
                        R(16, observableBoolean8);
                        if (observableBoolean8 != null) {
                        }
                        if ((j10 & j4) != 0) {
                            if (kVar != null) {
                                observableBoolean7 = kVar.S;
                            } else {
                                observableBoolean7 = null;
                            }
                            z20 = z22;
                            R(18, observableBoolean7);
                            if (observableBoolean7 != null) {
                                long j115 = j10;
                                z = observableBoolean7.b;
                                j2 = j115;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j10;
                        z = false;
                    } else {
                        i8 = i10;
                    }
                    if ((j10 & j4) != 0) {
                        if (kVar != null) {
                            observableBoolean7 = kVar.S;
                        } else {
                            observableBoolean7 = null;
                        }
                        z20 = z22;
                        R(18, observableBoolean7);
                        if (observableBoolean7 != null) {
                            long j116 = j10;
                            z = observableBoolean7.b;
                            j2 = j116;
                        }
                    } else {
                        z20 = z22;
                    }
                    j2 = j10;
                    z = false;
                } else {
                    z19 = z21;
                }
                if ((j10 & 1083400) != 0) {
                    if (kVar != null) {
                        observableInt = kVar.Z;
                    } else {
                        observableInt = null;
                    }
                    i7 = i9;
                    R(15, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j10 & 1656857) != 0) {
                        if (kVar != null) {
                            observableBoolean8 = kVar.v;
                        } else {
                            observableBoolean8 = null;
                        }
                        i8 = i10;
                        R(16, observableBoolean8);
                        if (observableBoolean8 != null) {
                        }
                        if ((j10 & j4) != 0) {
                            if (kVar != null) {
                                observableBoolean7 = kVar.S;
                            } else {
                                observableBoolean7 = null;
                            }
                            z20 = z22;
                            R(18, observableBoolean7);
                            if (observableBoolean7 != null) {
                                long j117 = j10;
                                z = observableBoolean7.b;
                                j2 = j117;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j10;
                        z = false;
                    } else {
                        i8 = i10;
                    }
                    if ((j10 & j4) != 0) {
                        if (kVar != null) {
                            observableBoolean7 = kVar.S;
                        } else {
                            observableBoolean7 = null;
                        }
                        z20 = z22;
                        R(18, observableBoolean7);
                        if (observableBoolean7 != null) {
                            long j118 = j10;
                            z = observableBoolean7.b;
                            j2 = j118;
                        }
                    } else {
                        z20 = z22;
                    }
                    j2 = j10;
                    z = false;
                } else {
                    i7 = i9;
                }
                if ((j10 & 1656857) != 0) {
                    if (kVar != null) {
                        observableBoolean8 = kVar.v;
                    } else {
                        observableBoolean8 = null;
                    }
                    i8 = i10;
                    R(16, observableBoolean8);
                    if (observableBoolean8 != null) {
                    }
                    if ((j10 & j4) != 0) {
                        if (kVar != null) {
                            observableBoolean7 = kVar.S;
                        } else {
                            observableBoolean7 = null;
                        }
                        z20 = z22;
                        R(18, observableBoolean7);
                        if (observableBoolean7 != null) {
                            long j119 = j10;
                            z = observableBoolean7.b;
                            j2 = j119;
                        }
                    } else {
                        z20 = z22;
                    }
                    j2 = j10;
                    z = false;
                } else {
                    i8 = i10;
                }
                if ((j10 & j4) != 0) {
                    if (kVar != null) {
                        observableBoolean7 = kVar.S;
                    } else {
                        observableBoolean7 = null;
                    }
                    z20 = z22;
                    R(18, observableBoolean7);
                    if (observableBoolean7 != null) {
                        long j1110 = j10;
                        z = observableBoolean7.b;
                        j2 = j1110;
                    }
                } else {
                    z20 = z22;
                }
                j2 = j10;
                z = false;
            } else {
                i2 = 0;
                kVar = null;
                z18 = false;
                z6 = false;
                z = false;
                z19 = false;
                i7 = 0;
                i8 = 0;
                z20 = false;
            }
            long j20 = j2;
            if ((j2 & j3) != 0) {
                bVar2 = sVar != null ? (in.swiggy.android.menu.componentviewmodel.pop.b) sVar.O4.getF87262a() : null;
                R(12, bVar2);
            } else {
                bVar2 = null;
            }
            if ((j20 & 1179656) != 0) {
                if (sVar != null) {
                    androidx.databinding.n nVar2 = sVar.D;
                    bVar3 = bVar2;
                    androidx.databinding.n nVar3 = nVar2 instanceof in.swiggy.android.mvvm.viewmodels.l ? (in.swiggy.android.mvvm.viewmodels.l) nVar2 : null;
                    R(17, nVar3);
                    nVar = nVar3;
                    bVar = bVar3;
                } else {
                    bVar3 = bVar2;
                }
                R(17, nVar3);
                nVar = nVar3;
                bVar = bVar3;
            } else {
                bVar = bVar2;
                nVar = null;
            }
            int i11 = i8;
            z8 = z17;
            i3 = i7;
            z7 = z19;
            j6 = j20;
            z9 = z18;
            z2 = z20;
            dVar = dVarX5;
            i4 = i11;
        } else {
            j3 = 1052680;
            j4 = 1312776;
            j5 = 1083400;
            j6 = j2;
            i2 = 0;
            z = false;
            bVar = null;
            i3 = 0;
            i4 = 0;
            kVar = null;
            z2 = false;
            z3 = false;
            observableBoolean = null;
            z4 = false;
            z5 = false;
            i5 = 0;
            nVar = null;
            z6 = false;
            z7 = false;
            z8 = false;
            dVar = null;
            z9 = false;
        }
        ObservableBoolean observableBoolean14 = observableBoolean;
        if ((j6 & 134217728) != 0) {
            ObservableInt observableInt4 = kVar != null ? kVar.c0 : null;
            z10 = z4;
            R(1, observableInt4);
            i6 = observableInt4 != null ? observableInt4.b : 0;
            if ((j6 & 67108864) != 0) {
                if (sVar != null) {
                    mVar = sVar.L;
                } else {
                    mVar = null;
                }
                if (mVar != null) {
                    observableBoolean6 = mVar.f84534j;
                } else {
                    observableBoolean6 = null;
                }
                R(8, observableBoolean6);
                if (observableBoolean6 != null) {
                    z16 = observableBoolean6.b;
                } else {
                    z16 = false;
                }
                z11 = !z16;
            } else {
                z11 = false;
            }
            j7 = j6 & 1048985;
            if (j7 != 0) {
                if (!z8) {
                    z11 = false;
                }
                if (j7 != 0) {
                    if (z11) {
                        j6 |= 4194304;
                    } else {
                        j6 |= 2097152;
                    }
                }
            } else {
                z11 = false;
            }
            j8 = j6 & 1050698;
            if (j8 != 0 || z6) {
                i6 = 0;
            }
            if ((j6 & 4194304) != 0) {
                if (sVar != 0) {
                    dVarX4 = sVar.X4();
                } else {
                    dVarX4 = dVar;
                }
                R(0, dVarX4);
                if (dVarX4 != null) {
                    observableBoolean5 = dVarX4.A;
                } else {
                    observableBoolean5 = observableBoolean14;
                }
                R(4, observableBoolean5);
                if (observableBoolean5 != null) {
                    z12 = observableBoolean5.b;
                } else {
                    z12 = z10;
                }
                z13 = !z12;
            } else {
                z11 = z11;
                z12 = z10;
                z13 = false;
            }
            j9 = j6 & 1048985;
            if (j9 != 0 || !z11) {
                z13 = false;
            }
            if (j9 != 0) {
                com.facebook.appevents.c.z0(this.w, z13);
            }
            if ((j6 & 1048584) != 0) {
                com.facebook.appevents.c.z0(this.x, z5);
                if (!this.y.m()) {
                    kotlin.jvm.internal.m.d((ViewStub) this.y.f6552a, i5);
                }
            }
            if ((j6 & 1050632) != 0) {
                cartFabV4 = this.x;
                kVar2 = cartFabV4.f56797c;
                if (kVar2 != kVar) {
                    if (cartFabV4.f56799e) {
                        if (kVar2 != null && (observableBoolean4 = kVar2.H) != null) {
                            observableBoolean4.y3(cartFabV4.f56800f);
                        }
                        cartFabV4.f56799e = false;
                    }
                    cartFabV4.f56797c = kVar;
                    if (!cartFabV4.f56799e) {
                        if (kVar != null && (observableBoolean3 = kVar.H) != null) {
                            observableBoolean3.z(cartFabV4.f56800f);
                        }
                        if (cartFabV4.f56797c != null) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        cartFabV4.f56799e = z15;
                    }
                }
                if (kVar == null && (observableBoolean2 = kVar.H) != null && observableBoolean2.b) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                cartFabV4.a(z14);
            }
            if ((j6 & 1179656) != 0 && this.y.m()) {
                ((androidx.databinding.z) this.y.b).N(27, nVar);
            }
            if ((j6 & 1050664) != 0) {
                float f2 = i2;
                kotlin.jvm.internal.m.i0(this.D, f2);
                kotlin.jvm.internal.m.f0(this.D, f2);
                kotlin.jvm.internal.m.j0(this.D, f2);
            }
            if ((j6 & 1051656) != 0) {
                swiggyCardView2 = this.D;
                boolValueOf = Boolean.valueOf(z7);
                int i12 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
                swiggyCardView2.getClass();
                if (boolValueOf.equals(Boolean.TRUE)) {
                    swiggyCardView2.post(new in.swiggy.android.mxn.bindingadapters.y(swiggyCardView2, 1));
                } else {
                    swiggyCardView2.post(new in.swiggy.android.mxn.bindingadapters.y(swiggyCardView2, 0));
                }
            }
            if ((j6 & 1050636) != 0) {
                swiggyCardView = this.D;
                WeakHashMap weakHashMap2 = in.swiggy.android.menupage.bindingadapters.b.f56192a;
                swiggyCardView.getClass();
                weakHashMap = in.swiggy.android.menupage.bindingadapters.b.f56192a;
                aVar = weakHashMap.get(swiggyCardView);
                if (aVar == null) {
                    aVar = new in.swiggy.android.menupage.bindingadapters.a(swiggyCardView.getCardElevation(), swiggyCardView.getMaxCardElevation(), swiggyCardView.getUseCompatPadding());
                    weakHashMap.put(swiggyCardView, aVar);
                }
                aVar2 = (in.swiggy.android.menupage.bindingadapters.a) aVar;
                if (z9) {
                    swiggyCardView.setCardElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    swiggyCardView.setMaxCardElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    swiggyCardView.setUseCompatPadding(false);
                } else {
                    swiggyCardView.setCardElevation(aVar2.f56190a);
                    swiggyCardView.setMaxCardElevation(aVar2.b);
                    swiggyCardView.setUseCompatPadding(aVar2.f56191c);
                }
            }
            if ((j6 & 1656857) != 0) {
                in.swiggy.android.menupage.bindingadapters.e.u0(this.D, z2, z3, z12, function0);
            }
            if ((j6 & FileUtils.ONE_MB) != 0) {
                SwiggyCardView swiggyCardView3 = this.D;
                swiggyCardView3.getClass();
                kotlin.jvm.internal.u.v(swiggyCardView3, new in.swiggy.android.mediabucketizer.video.a(8));
                in.swiggy.android.feature.egregiouscart.d.o0(this.J, null);
                com.facebook.appevents.c.o0(this.K, null);
            }
            if ((j6 & j3) != 0) {
                this.G.Z(bVar);
            }
            if (j8 != 0) {
                kotlin.jvm.internal.m.j0(this.I, i6);
            }
            if ((j6 & 1058824) != 0) {
                this.K.setCardBackgroundColor(i3);
            }
            if ((j6 & j5) != 0) {
                this.K.setCardElevation(i4);
            }
            if ((j6 & 1132569) != 0) {
                in.swiggy.android.menupage.bindingadapters.e.u0(this.K, z2, z3, z12, null);
            }
            if ((j6 & j4) != 0) {
                com.facebook.appevents.c.z0(this.M, z);
            }
            this.G.h();
            zVar = (androidx.databinding.z) this.y.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (androidx.databinding.z) this.C.b;
            if (zVar2 != null) {
                zVar2.h();
            }
        }
        z10 = z4;
        if ((j6 & 67108864) != 0) {
            if (sVar != null) {
                mVar = sVar.L;
            } else {
                mVar = null;
            }
            if (mVar != null) {
                observableBoolean6 = mVar.f84534j;
            } else {
                observableBoolean6 = null;
            }
            R(8, observableBoolean6);
            if (observableBoolean6 != null) {
                z16 = observableBoolean6.b;
            } else {
                z16 = false;
            }
            z11 = !z16;
        } else {
            z11 = false;
        }
        j7 = j6 & 1048985;
        if (j7 != 0) {
            if (!z8) {
                z11 = false;
            }
            if (j7 != 0) {
                if (z11) {
                    j6 |= 4194304;
                } else {
                    j6 |= 2097152;
                }
            }
        } else {
            z11 = false;
        }
        j8 = j6 & 1050698;
        if (j8 != 0) {
            i6 = 0;
        } else {
            i6 = 0;
        }
        if ((j6 & 4194304) != 0) {
            if (sVar != 0) {
                dVarX4 = sVar.X4();
            } else {
                dVarX4 = dVar;
            }
            R(0, dVarX4);
            if (dVarX4 != null) {
                observableBoolean5 = dVarX4.A;
            } else {
                observableBoolean5 = observableBoolean14;
            }
            R(4, observableBoolean5);
            if (observableBoolean5 != null) {
                z12 = observableBoolean5.b;
            } else {
                z12 = z10;
            }
            z13 = !z12;
        } else {
            z11 = z11;
            z12 = z10;
            z13 = false;
        }
        j9 = j6 & 1048985;
        if (j9 != 0) {
            z13 = false;
        } else {
            z13 = false;
        }
        if (j9 != 0) {
            com.facebook.appevents.c.z0(this.w, z13);
        }
        if ((j6 & 1048584) != 0) {
            com.facebook.appevents.c.z0(this.x, z5);
            if (!this.y.m()) {
                kotlin.jvm.internal.m.d((ViewStub) this.y.f6552a, i5);
            }
        }
        if ((j6 & 1050632) != 0) {
            cartFabV4 = this.x;
            kVar2 = cartFabV4.f56797c;
            if (kVar2 != kVar) {
                if (cartFabV4.f56799e) {
                    if (kVar2 != null) {
                        observableBoolean4.y3(cartFabV4.f56800f);
                    }
                    cartFabV4.f56799e = false;
                }
                cartFabV4.f56797c = kVar;
                if (!cartFabV4.f56799e) {
                    if (kVar != null) {
                        observableBoolean3.z(cartFabV4.f56800f);
                    }
                    if (cartFabV4.f56797c != null) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    cartFabV4.f56799e = z15;
                }
            }
            if (kVar == null) {
                z14 = false;
            } else {
                z14 = false;
            }
            cartFabV4.a(z14);
        }
        if ((j6 & 1179656) != 0) {
            ((androidx.databinding.z) this.y.b).N(27, nVar);
        }
        if ((j6 & 1050664) != 0) {
            float f3 = i2;
            kotlin.jvm.internal.m.i0(this.D, f3);
            kotlin.jvm.internal.m.f0(this.D, f3);
            kotlin.jvm.internal.m.j0(this.D, f3);
        }
        if ((j6 & 1051656) != 0) {
            swiggyCardView2 = this.D;
            boolValueOf = Boolean.valueOf(z7);
            int i13 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
            swiggyCardView2.getClass();
            if (boolValueOf.equals(Boolean.TRUE)) {
                swiggyCardView2.post(new in.swiggy.android.mxn.bindingadapters.y(swiggyCardView2, 1));
            } else {
                swiggyCardView2.post(new in.swiggy.android.mxn.bindingadapters.y(swiggyCardView2, 0));
            }
        }
        if ((j6 & 1050636) != 0) {
            swiggyCardView = this.D;
            WeakHashMap weakHashMap3 = in.swiggy.android.menupage.bindingadapters.b.f56192a;
            swiggyCardView.getClass();
            weakHashMap = in.swiggy.android.menupage.bindingadapters.b.f56192a;
            aVar = weakHashMap.get(swiggyCardView);
            if (aVar == null) {
                aVar = new in.swiggy.android.menupage.bindingadapters.a(swiggyCardView.getCardElevation(), swiggyCardView.getMaxCardElevation(), swiggyCardView.getUseCompatPadding());
                weakHashMap.put(swiggyCardView, aVar);
            }
            aVar2 = (in.swiggy.android.menupage.bindingadapters.a) aVar;
            if (z9) {
                swiggyCardView.setCardElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                swiggyCardView.setMaxCardElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                swiggyCardView.setUseCompatPadding(false);
            } else {
                swiggyCardView.setCardElevation(aVar2.f56190a);
                swiggyCardView.setMaxCardElevation(aVar2.b);
                swiggyCardView.setUseCompatPadding(aVar2.f56191c);
            }
        }
        if ((j6 & 1656857) != 0) {
            in.swiggy.android.menupage.bindingadapters.e.u0(this.D, z2, z3, z12, function0);
        }
        if ((j6 & FileUtils.ONE_MB) != 0) {
            SwiggyCardView swiggyCardView4 = this.D;
            swiggyCardView4.getClass();
            kotlin.jvm.internal.u.v(swiggyCardView4, new in.swiggy.android.mediabucketizer.video.a(8));
            in.swiggy.android.feature.egregiouscart.d.o0(this.J, null);
            com.facebook.appevents.c.o0(this.K, null);
        }
        if ((j6 & j3) != 0) {
            this.G.Z(bVar);
        }
        if (j8 != 0) {
            kotlin.jvm.internal.m.j0(this.I, i6);
        }
        if ((j6 & 1058824) != 0) {
            this.K.setCardBackgroundColor(i3);
        }
        if ((j6 & j5) != 0) {
            this.K.setCardElevation(i4);
        }
        if ((j6 & 1132569) != 0) {
            in.swiggy.android.menupage.bindingadapters.e.u0(this.K, z2, z3, z12, null);
        }
        if ((j6 & j4) != 0) {
            com.facebook.appevents.c.z0(this.M, z);
        }
        this.G.h();
        zVar = (androidx.databinding.z) this.y.b;
        if (zVar != null) {
            zVar.h();
        }
        zVar2 = (androidx.databinding.z) this.C.b;
        if (zVar2 != null) {
            zVar2.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.S != 0) {
                    return true;
                }
                return this.G.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.S = FileUtils.ONE_MB;
        }
        this.G.t();
        C();
    }
}
