package in.swiggy.android.nux.databinding;

import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeType;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final class u extends androidx.databinding.z {
    public static final androidx.work.impl.model.z N;
    public static final SparseIntArray O;
    public final ImageView A;
    public final ImageView B;
    public final NormalButton C;
    public final ConstraintLayout D;
    public final ComposeView E;
    public final in.swiggy.android.logincommon.databinding.b F;
    public final View G;
    public final DlsTextView H;
    public in.swiggy.android.nux.loginsignup.phonenumber.k I;
    public t J;
    public t K;
    public t L;
    public long M;
    public final ImageView w;
    public final SwiggyCommonRecyclerView x;
    public final ConstraintLayout y;
    public final View z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(14);
        N = zVar;
        zVar.Q(9, new String[]{"policy_consent_layout_v2"}, new int[]{11}, new int[]{in.swiggy.android.logincommon.c.policy_consent_layout_v2});
        SparseIntArray sparseIntArray = new SparseIntArray();
        O = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.nux.f.tv_enter_number, 12);
        sparseIntArray.put(in.swiggy.android.nux.f.phoneNumberField, 13);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(androidx.databinding.g gVar, View view) {
        super(20, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 14, N, O);
        ImageView imageView = (ImageView) objArrX[3];
        LinearLayout linearLayout = (LinearLayout) objArrX[9];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[7];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[6];
        View view2 = (View) objArrX[8];
        ImageView imageView2 = (ImageView) objArrX[1];
        ImageView imageView3 = (ImageView) objArrX[2];
        NormalButton normalButton = (NormalButton) objArrX[10];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[0];
        ComposeView composeView = (ComposeView) objArrX[13];
        in.swiggy.android.logincommon.databinding.b bVar = (in.swiggy.android.logincommon.databinding.b) objArrX[11];
        View view3 = (View) objArrX[5];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        this.w = imageView;
        this.x = swiggyCommonRecyclerView;
        this.y = constraintLayout;
        this.z = view2;
        this.A = imageView2;
        this.B = imageView3;
        this.C = normalButton;
        this.D = constraintLayout2;
        this.E = composeView;
        this.F = bVar;
        this.G = view3;
        this.H = dlsTextView;
        this.M = -1L;
        imageView.setTag(null);
        linearLayout.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
        constraintLayout.setTag(null);
        view2.setTag(null);
        imageView2.setTag(null);
        imageView3.setTag(null);
        normalButton.setTag(null);
        constraintLayout2.setTag(null);
        if (bVar != null) {
            bVar.f10148k = this;
        }
        view3.setTag(null);
        dlsTextView.setTag(null);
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
                    this.M |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 524288;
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
        this.F.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.I = (in.swiggy.android.nux.loginsignup.phonenumber.k) obj;
        synchronized (this) {
            this.M |= FileUtils.ONE_MB;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:117:0x01be  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:121:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:123:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:126:0x01df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:129:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:132:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:133:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:137:0x01fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:140:0x0203  */
    /* JADX WARN: Code duplicated, block: B:143:0x020d  */
    /* JADX WARN: Code duplicated, block: B:144:0x0210  */
    /* JADX WARN: Code duplicated, block: B:148:0x0219 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x021b  */
    /* JADX WARN: Code duplicated, block: B:151:0x0220  */
    /* JADX WARN: Code duplicated, block: B:153:0x0229  */
    /* JADX WARN: Code duplicated, block: B:156:0x0233 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:157:0x0235  */
    /* JADX WARN: Code duplicated, block: B:159:0x023a  */
    /* JADX WARN: Code duplicated, block: B:162:0x0244  */
    /* JADX WARN: Code duplicated, block: B:163:0x0247  */
    /* JADX WARN: Code duplicated, block: B:167:0x0250 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:168:0x0252  */
    /* JADX WARN: Code duplicated, block: B:170:0x0257  */
    /* JADX WARN: Code duplicated, block: B:173:0x0261  */
    /* JADX WARN: Code duplicated, block: B:174:0x0264  */
    /* JADX WARN: Code duplicated, block: B:178:0x026d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x026f  */
    /* JADX WARN: Code duplicated, block: B:181:0x0276  */
    /* JADX WARN: Code duplicated, block: B:184:0x027e  */
    /* JADX WARN: Code duplicated, block: B:185:0x0285  */
    /* JADX WARN: Code duplicated, block: B:189:0x028f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:190:0x0291  */
    /* JADX WARN: Code duplicated, block: B:192:0x0296  */
    /* JADX WARN: Code duplicated, block: B:195:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:196:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:198:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:201:0x02b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:202:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:204:0x02be  */
    /* JADX WARN: Code duplicated, block: B:207:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:208:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:212:0x02d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:213:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:214:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:217:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:218:0x030f  */
    /* JADX WARN: Code duplicated, block: B:27:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:74:0x0114  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        androidx.databinding.q qVar;
        in.swiggy.android.logincommon.viewmodels.d dVar;
        Drawable drawable;
        ImageView.ScaleType scaleType;
        t tVar;
        Boolean bool;
        t tVar2;
        t tVar3;
        ThemeType themeType;
        in.swiggy.android.dls.button.a aVar;
        in.swiggy.android.nux.loginsignup.phonenumber.b bVar;
        Integer num;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        float fD;
        boolean z4;
        int i3;
        boolean z5;
        boolean z6;
        float f2;
        int i4;
        boolean z7;
        boolean z8;
        int i5;
        boolean z9;
        int i6;
        int i7;
        float f3;
        int iF;
        float f4;
        boolean z10;
        boolean z11;
        in.swiggy.android.nux.loginsignup.phonenumber.b bVar2;
        in.swiggy.android.logincommon.viewmodels.d dVar2;
        Drawable drawableZ3;
        ImageView.ScaleType scaleTypeV3;
        boolean z12;
        boolean z13;
        boolean zG;
        boolean z14;
        int iF2;
        int i8;
        boolean z15;
        boolean z16;
        boolean z17;
        androidx.databinding.q qVar2;
        androidx.databinding.q qVar3;
        boolean z18;
        int i9;
        int iF3;
        int i10;
        boolean z19;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        ObservableField observableField2;
        Integer num2;
        ObservableField observableField3;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        ObservableBoolean observableBoolean4;
        ObservableField observableField4;
        Integer num3;
        ObservableField observableField5;
        synchronized (this) {
            j2 = this.M;
            this.M = 0L;
        }
        in.swiggy.android.nux.loginsignup.phonenumber.k kVar = this.I;
        int i11 = 1;
        int i12 = 0;
        if ((4194301 & j2) != 0) {
            if ((j2 & 3145729) != 0) {
                ObservableField observableField6 = kVar != null ? kVar.b2 : null;
                R(0, observableField6);
                iF = androidx.databinding.z.F(observableField6 != null ? (Integer) observableField6.e() : null);
            } else {
                iF = 0;
            }
            j3 = 3407872;
            int i13 = 2;
            if ((j2 & 3145732) == 0) {
                bool = null;
            } else {
                ObservableField observableField7 = kVar != null ? kVar.c2 : null;
                R(2, observableField7);
                if (observableField7 != null) {
                    bool = (Boolean) observableField7.e();
                } else {
                    bool = null;
                }
            }
            j4 = 3276800;
            if ((j2 & 3145736) != 0) {
                ObservableField observableField8 = kVar != null ? kVar.g2 : null;
                R(3, observableField8);
                fD = androidx.databinding.z.D(observableField8 != null ? (Float) observableField8.e() : null);
            } else {
                fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j2 & 3145744) == 0) {
                f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                ObservableFloat observableFloat = kVar != null ? kVar.W1 : null;
                R(4, observableFloat);
                if (observableFloat != null) {
                    f4 = observableFloat.b;
                } else {
                    f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
            }
            j5 = 3211264;
            if ((j2 & 3145760) == 0) {
                z10 = false;
            } else {
                ObservableBoolean observableBoolean5 = kVar != null ? kVar.H : null;
                R(5, observableBoolean5);
                if (observableBoolean5 != null) {
                    z10 = observableBoolean5.b;
                } else {
                    z10 = false;
                }
            }
            if ((j2 & 3145792) == 0) {
                z11 = false;
            } else {
                ObservableBoolean observableBoolean6 = kVar != null ? kVar.U1 : null;
                R(6, observableBoolean6);
                if (observableBoolean6 != null) {
                    z11 = observableBoolean6.b;
                } else {
                    z11 = false;
                }
            }
            if ((j2 & 3145856) == 0) {
                bVar2 = null;
            } else {
                ObservableField observableField9 = kVar != null ? kVar.f2 : null;
                R(7, observableField9);
                if (observableField9 != null) {
                    bVar2 = (in.swiggy.android.nux.loginsignup.phonenumber.b) observableField9.e();
                } else {
                    bVar2 = null;
                }
            }
            if ((j2 & 3145728) == 0 || kVar == null) {
                dVar2 = null;
                tVar = null;
                tVar2 = null;
                tVar3 = null;
                drawableZ3 = null;
                scaleTypeV3 = null;
                z12 = false;
                z13 = false;
            } else {
                tVar3 = this.J;
                if (tVar3 == null) {
                    tVar3 = new t(i13);
                    this.J = tVar3;
                }
                tVar3.b = kVar;
                tVar = this.K;
                if (tVar == null) {
                    tVar = new t(i12);
                    this.K = tVar;
                }
                tVar.b = kVar;
                z12 = kVar instanceof in.swiggy.android.nux.loginsignup.phonenumber.p;
                z13 = !z12;
                tVar2 = this.L;
                if (tVar2 == null) {
                    tVar2 = new t(i11);
                    this.L = tVar2;
                }
                tVar2.b = kVar;
                drawableZ3 = kVar.Z3();
                dVar2 = kVar.T;
                scaleTypeV3 = kVar.V3();
            }
            if ((j2 & 3153920) != 0) {
                if (kVar != null) {
                    int i14 = kVar.p1;
                    observableField5 = kVar.e2;
                    i4 = i14;
                } else {
                    observableField5 = null;
                    i4 = 0;
                }
                R(13, observableField5);
                zG = androidx.databinding.z.G(observableField5 != null ? (Boolean) observableField5.e() : null);
            } else {
                zG = false;
                i4 = 0;
            }
            if ((j2 & 3145984) != 0) {
                ObservableField observableField10 = kVar != null ? kVar.j2 : null;
                z14 = zG;
                R(8, observableField10);
                if (observableField10 != null) {
                    aVar = (in.swiggy.android.dls.button.a) observableField10.e();
                }
                if ((j2 & 3146240) != 0) {
                    if (kVar != null) {
                        observableField4 = kVar.d2;
                    } else {
                        observableField4 = null;
                    }
                    R(9, observableField4);
                    if (observableField4 != null) {
                        num3 = (Integer) observableField4.e();
                    } else {
                        num3 = null;
                    }
                    iF2 = androidx.databinding.z.F(num3);
                } else {
                    iF2 = 0;
                }
                if ((j2 & 3146752) != 0) {
                    if (kVar != null) {
                        observableBoolean4 = kVar.z2;
                    } else {
                        observableBoolean4 = null;
                    }
                    i8 = iF2;
                    R(10, observableBoolean4);
                    z15 = observableBoolean4 != null ? observableBoolean4.b : false;
                    if ((j2 & 3147776) != 0) {
                        if (kVar != null) {
                            observableBoolean3 = kVar.y1;
                        } else {
                            observableBoolean3 = null;
                        }
                        z16 = z15;
                        R(11, observableBoolean3);
                        z17 = observableBoolean3 != null ? observableBoolean3.b : false;
                        if ((j2 & 3149824) != 0) {
                            if (kVar != null) {
                                qVar2 = kVar.p2;
                            } else {
                                qVar2 = null;
                            }
                            T(12, qVar2);
                        } else {
                            qVar2 = null;
                        }
                        if ((j2 & 3162112) != 0) {
                            if (kVar != null) {
                                observableBoolean2 = kVar.x1;
                            } else {
                                observableBoolean2 = null;
                            }
                            qVar3 = qVar2;
                            R(14, observableBoolean2);
                            z18 = observableBoolean2 != null ? observableBoolean2.b : false;
                            if ((j2 & 3178496) != 0) {
                                if (kVar != null) {
                                    observableInt = kVar.k2;
                                } else {
                                    observableInt = null;
                                }
                                z9 = z18;
                                R(15, observableInt);
                                i9 = observableInt != null ? observableInt.b : 0;
                                if ((j2 & 3211264) != 0) {
                                    if (kVar != null) {
                                        observableField3 = kVar.i2;
                                    } else {
                                        observableField3 = null;
                                    }
                                    i6 = i9;
                                    R(16, observableField3);
                                    if (observableField3 != null) {
                                        num = (Integer) observableField3.e();
                                    }
                                    if ((j2 & 3276800) != 0) {
                                        if (kVar != null) {
                                            observableField2 = kVar.a2;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(17, observableField2);
                                        if (observableField2 != null) {
                                            num2 = (Integer) observableField2.e();
                                        } else {
                                            num2 = null;
                                        }
                                        iF3 = androidx.databinding.z.F(num2);
                                    } else {
                                        iF3 = 0;
                                    }
                                    if ((j2 & 3407872) != 0) {
                                        if (kVar != null) {
                                            observableBoolean = kVar.V1;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        i10 = iF3;
                                        R(18, observableBoolean);
                                        z19 = observableBoolean != null ? observableBoolean.b : false;
                                        if ((j2 & 3670016) == 0) {
                                            boolean z20 = z13;
                                            z5 = z19;
                                            z = z20;
                                            z2 = z12;
                                            scaleType = scaleTypeV3;
                                            qVar = qVar3;
                                            bVar = bVar2;
                                            f2 = f4;
                                            drawable = drawableZ3;
                                            z4 = z17;
                                            i5 = iF;
                                            z6 = z10;
                                            i3 = i8;
                                            i2 = i10;
                                            z7 = z11;
                                            dVar = dVar2;
                                            z3 = z16;
                                            z8 = z14;
                                            themeType = null;
                                        } else {
                                            if (kVar != null) {
                                                observableField = kVar.l2;
                                            } else {
                                                observableField = null;
                                            }
                                            R(19, observableField);
                                            if (observableField != null) {
                                                boolean z21 = z14;
                                                themeType = (ThemeType) observableField.e();
                                                qVar = qVar3;
                                                bVar = bVar2;
                                                drawable = drawableZ3;
                                                z6 = z10;
                                                i3 = i8;
                                                z7 = z11;
                                                dVar = dVar2;
                                                z3 = z16;
                                                z8 = z21;
                                                boolean z22 = z13;
                                                z5 = z19;
                                                z = z22;
                                                z2 = z12;
                                                scaleType = scaleTypeV3;
                                                f2 = f4;
                                                z4 = z17;
                                                i5 = iF;
                                                i2 = i10;
                                            } else {
                                                boolean z23 = z13;
                                                z5 = z19;
                                                z = z23;
                                                z2 = z12;
                                                scaleType = scaleTypeV3;
                                                qVar = qVar3;
                                                bVar = bVar2;
                                                f2 = f4;
                                                drawable = drawableZ3;
                                                z4 = z17;
                                                i5 = iF;
                                                z6 = z10;
                                                i3 = i8;
                                                i2 = i10;
                                                z7 = z11;
                                                dVar = dVar2;
                                                z3 = z16;
                                                z8 = z14;
                                                themeType = null;
                                            }
                                        }
                                    } else {
                                        i10 = iF3;
                                    }
                                    if ((j2 & 3670016) == 0) {
                                        boolean z24 = z13;
                                        z5 = z19;
                                        z = z24;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    } else {
                                        if (kVar != null) {
                                            observableField = kVar.l2;
                                        } else {
                                            observableField = null;
                                        }
                                        R(19, observableField);
                                        if (observableField != null) {
                                            boolean z25 = z14;
                                            themeType = (ThemeType) observableField.e();
                                            qVar = qVar3;
                                            bVar = bVar2;
                                            drawable = drawableZ3;
                                            z6 = z10;
                                            i3 = i8;
                                            z7 = z11;
                                            dVar = dVar2;
                                            z3 = z16;
                                            z8 = z25;
                                            boolean z26 = z13;
                                            z5 = z19;
                                            z = z26;
                                            z2 = z12;
                                            scaleType = scaleTypeV3;
                                            f2 = f4;
                                            z4 = z17;
                                            i5 = iF;
                                            i2 = i10;
                                        } else {
                                            boolean z27 = z13;
                                            z5 = z19;
                                            z = z27;
                                            z2 = z12;
                                            scaleType = scaleTypeV3;
                                            qVar = qVar3;
                                            bVar = bVar2;
                                            f2 = f4;
                                            drawable = drawableZ3;
                                            z4 = z17;
                                            i5 = iF;
                                            z6 = z10;
                                            i3 = i8;
                                            i2 = i10;
                                            z7 = z11;
                                            dVar = dVar2;
                                            z3 = z16;
                                            z8 = z14;
                                            themeType = null;
                                        }
                                    }
                                } else {
                                    i6 = i9;
                                }
                                num = null;
                                if ((j2 & 3276800) != 0) {
                                    if (kVar != null) {
                                        observableField2 = kVar.a2;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(17, observableField2);
                                    if (observableField2 != null) {
                                        num2 = (Integer) observableField2.e();
                                    } else {
                                        num2 = null;
                                    }
                                    iF3 = androidx.databinding.z.F(num2);
                                } else {
                                    iF3 = 0;
                                }
                                if ((j2 & 3407872) != 0) {
                                    if (kVar != null) {
                                        observableBoolean = kVar.V1;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    i10 = iF3;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                    }
                                    if ((j2 & 3670016) == 0) {
                                        boolean z28 = z13;
                                        z5 = z19;
                                        z = z28;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    } else {
                                        if (kVar != null) {
                                            observableField = kVar.l2;
                                        } else {
                                            observableField = null;
                                        }
                                        R(19, observableField);
                                        if (observableField != null) {
                                            boolean z29 = z14;
                                            themeType = (ThemeType) observableField.e();
                                            qVar = qVar3;
                                            bVar = bVar2;
                                            drawable = drawableZ3;
                                            z6 = z10;
                                            i3 = i8;
                                            z7 = z11;
                                            dVar = dVar2;
                                            z3 = z16;
                                            z8 = z29;
                                            boolean z210 = z13;
                                            z5 = z19;
                                            z = z210;
                                            z2 = z12;
                                            scaleType = scaleTypeV3;
                                            f2 = f4;
                                            z4 = z17;
                                            i5 = iF;
                                            i2 = i10;
                                        } else {
                                            boolean z211 = z13;
                                            z5 = z19;
                                            z = z211;
                                            z2 = z12;
                                            scaleType = scaleTypeV3;
                                            qVar = qVar3;
                                            bVar = bVar2;
                                            f2 = f4;
                                            drawable = drawableZ3;
                                            z4 = z17;
                                            i5 = iF;
                                            z6 = z10;
                                            i3 = i8;
                                            i2 = i10;
                                            z7 = z11;
                                            dVar = dVar2;
                                            z3 = z16;
                                            z8 = z14;
                                            themeType = null;
                                        }
                                    }
                                } else {
                                    i10 = iF3;
                                }
                                if ((j2 & 3670016) == 0) {
                                    boolean z212 = z13;
                                    z5 = z19;
                                    z = z212;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                } else {
                                    if (kVar != null) {
                                        observableField = kVar.l2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(19, observableField);
                                    if (observableField != null) {
                                        boolean z213 = z14;
                                        themeType = (ThemeType) observableField.e();
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        drawable = drawableZ3;
                                        z6 = z10;
                                        i3 = i8;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z213;
                                        boolean z214 = z13;
                                        z5 = z19;
                                        z = z214;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        f2 = f4;
                                        z4 = z17;
                                        i5 = iF;
                                        i2 = i10;
                                    } else {
                                        boolean z215 = z13;
                                        z5 = z19;
                                        z = z215;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    }
                                }
                            } else {
                                z9 = z18;
                            }
                            if ((j2 & 3211264) != 0) {
                                if (kVar != null) {
                                    observableField3 = kVar.i2;
                                } else {
                                    observableField3 = null;
                                }
                                i6 = i9;
                                R(16, observableField3);
                                if (observableField3 != null) {
                                    num = (Integer) observableField3.e();
                                }
                                if ((j2 & 3276800) != 0) {
                                    if (kVar != null) {
                                        observableField2 = kVar.a2;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(17, observableField2);
                                    if (observableField2 != null) {
                                        num2 = (Integer) observableField2.e();
                                    } else {
                                        num2 = null;
                                    }
                                    iF3 = androidx.databinding.z.F(num2);
                                } else {
                                    iF3 = 0;
                                }
                                if ((j2 & 3407872) != 0) {
                                    if (kVar != null) {
                                        observableBoolean = kVar.V1;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    i10 = iF3;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                    }
                                    if ((j2 & 3670016) == 0) {
                                        boolean z216 = z13;
                                        z5 = z19;
                                        z = z216;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    } else {
                                        if (kVar != null) {
                                            observableField = kVar.l2;
                                        } else {
                                            observableField = null;
                                        }
                                        R(19, observableField);
                                        if (observableField != null) {
                                            boolean z217 = z14;
                                            themeType = (ThemeType) observableField.e();
                                            qVar = qVar3;
                                            bVar = bVar2;
                                            drawable = drawableZ3;
                                            z6 = z10;
                                            i3 = i8;
                                            z7 = z11;
                                            dVar = dVar2;
                                            z3 = z16;
                                            z8 = z217;
                                            boolean z218 = z13;
                                            z5 = z19;
                                            z = z218;
                                            z2 = z12;
                                            scaleType = scaleTypeV3;
                                            f2 = f4;
                                            z4 = z17;
                                            i5 = iF;
                                            i2 = i10;
                                        } else {
                                            boolean z219 = z13;
                                            z5 = z19;
                                            z = z219;
                                            z2 = z12;
                                            scaleType = scaleTypeV3;
                                            qVar = qVar3;
                                            bVar = bVar2;
                                            f2 = f4;
                                            drawable = drawableZ3;
                                            z4 = z17;
                                            i5 = iF;
                                            z6 = z10;
                                            i3 = i8;
                                            i2 = i10;
                                            z7 = z11;
                                            dVar = dVar2;
                                            z3 = z16;
                                            z8 = z14;
                                            themeType = null;
                                        }
                                    }
                                } else {
                                    i10 = iF3;
                                }
                                if ((j2 & 3670016) == 0) {
                                    boolean z2110 = z13;
                                    z5 = z19;
                                    z = z2110;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                } else {
                                    if (kVar != null) {
                                        observableField = kVar.l2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(19, observableField);
                                    if (observableField != null) {
                                        boolean z2111 = z14;
                                        themeType = (ThemeType) observableField.e();
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        drawable = drawableZ3;
                                        z6 = z10;
                                        i3 = i8;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z2111;
                                        boolean z2112 = z13;
                                        z5 = z19;
                                        z = z2112;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        f2 = f4;
                                        z4 = z17;
                                        i5 = iF;
                                        i2 = i10;
                                    } else {
                                        boolean z2113 = z13;
                                        z5 = z19;
                                        z = z2113;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    }
                                }
                            } else {
                                i6 = i9;
                            }
                            num = null;
                            if ((j2 & 3276800) != 0) {
                                if (kVar != null) {
                                    observableField2 = kVar.a2;
                                } else {
                                    observableField2 = null;
                                }
                                R(17, observableField2);
                                if (observableField2 != null) {
                                    num2 = (Integer) observableField2.e();
                                } else {
                                    num2 = null;
                                }
                                iF3 = androidx.databinding.z.F(num2);
                            } else {
                                iF3 = 0;
                            }
                            if ((j2 & 3407872) != 0) {
                                if (kVar != null) {
                                    observableBoolean = kVar.V1;
                                } else {
                                    observableBoolean = null;
                                }
                                i10 = iF3;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j2 & 3670016) == 0) {
                                    boolean z2114 = z13;
                                    z5 = z19;
                                    z = z2114;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                } else {
                                    if (kVar != null) {
                                        observableField = kVar.l2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(19, observableField);
                                    if (observableField != null) {
                                        boolean z2115 = z14;
                                        themeType = (ThemeType) observableField.e();
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        drawable = drawableZ3;
                                        z6 = z10;
                                        i3 = i8;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z2115;
                                        boolean z2116 = z13;
                                        z5 = z19;
                                        z = z2116;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        f2 = f4;
                                        z4 = z17;
                                        i5 = iF;
                                        i2 = i10;
                                    } else {
                                        boolean z2117 = z13;
                                        z5 = z19;
                                        z = z2117;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    }
                                }
                            } else {
                                i10 = iF3;
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z2118 = z13;
                                z5 = z19;
                                z = z2118;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z2119 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z2119;
                                    boolean z21110 = z13;
                                    z5 = z19;
                                    z = z21110;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z21111 = z13;
                                    z5 = z19;
                                    z = z21111;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            qVar3 = qVar2;
                        }
                        if ((j2 & 3178496) != 0) {
                            if (kVar != null) {
                                observableInt = kVar.k2;
                            } else {
                                observableInt = null;
                            }
                            z9 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j2 & 3211264) != 0) {
                                if (kVar != null) {
                                    observableField3 = kVar.i2;
                                } else {
                                    observableField3 = null;
                                }
                                i6 = i9;
                                R(16, observableField3);
                                if (observableField3 != null) {
                                    num = (Integer) observableField3.e();
                                }
                                if ((j2 & 3276800) != 0) {
                                    if (kVar != null) {
                                        observableField2 = kVar.a2;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(17, observableField2);
                                    if (observableField2 != null) {
                                        num2 = (Integer) observableField2.e();
                                    } else {
                                        num2 = null;
                                    }
                                    iF3 = androidx.databinding.z.F(num2);
                                } else {
                                    iF3 = 0;
                                }
                                if ((j2 & 3407872) != 0) {
                                    if (kVar != null) {
                                        observableBoolean = kVar.V1;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    i10 = iF3;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                    }
                                    if ((j2 & 3670016) == 0) {
                                        boolean z21112 = z13;
                                        z5 = z19;
                                        z = z21112;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    } else {
                                        if (kVar != null) {
                                            observableField = kVar.l2;
                                        } else {
                                            observableField = null;
                                        }
                                        R(19, observableField);
                                        if (observableField != null) {
                                            boolean z21113 = z14;
                                            themeType = (ThemeType) observableField.e();
                                            qVar = qVar3;
                                            bVar = bVar2;
                                            drawable = drawableZ3;
                                            z6 = z10;
                                            i3 = i8;
                                            z7 = z11;
                                            dVar = dVar2;
                                            z3 = z16;
                                            z8 = z21113;
                                            boolean z21114 = z13;
                                            z5 = z19;
                                            z = z21114;
                                            z2 = z12;
                                            scaleType = scaleTypeV3;
                                            f2 = f4;
                                            z4 = z17;
                                            i5 = iF;
                                            i2 = i10;
                                        } else {
                                            boolean z21115 = z13;
                                            z5 = z19;
                                            z = z21115;
                                            z2 = z12;
                                            scaleType = scaleTypeV3;
                                            qVar = qVar3;
                                            bVar = bVar2;
                                            f2 = f4;
                                            drawable = drawableZ3;
                                            z4 = z17;
                                            i5 = iF;
                                            z6 = z10;
                                            i3 = i8;
                                            i2 = i10;
                                            z7 = z11;
                                            dVar = dVar2;
                                            z3 = z16;
                                            z8 = z14;
                                            themeType = null;
                                        }
                                    }
                                } else {
                                    i10 = iF3;
                                }
                                if ((j2 & 3670016) == 0) {
                                    boolean z21116 = z13;
                                    z5 = z19;
                                    z = z21116;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                } else {
                                    if (kVar != null) {
                                        observableField = kVar.l2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(19, observableField);
                                    if (observableField != null) {
                                        boolean z21117 = z14;
                                        themeType = (ThemeType) observableField.e();
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        drawable = drawableZ3;
                                        z6 = z10;
                                        i3 = i8;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z21117;
                                        boolean z21118 = z13;
                                        z5 = z19;
                                        z = z21118;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        f2 = f4;
                                        z4 = z17;
                                        i5 = iF;
                                        i2 = i10;
                                    } else {
                                        boolean z21119 = z13;
                                        z5 = z19;
                                        z = z21119;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    }
                                }
                            } else {
                                i6 = i9;
                            }
                            num = null;
                            if ((j2 & 3276800) != 0) {
                                if (kVar != null) {
                                    observableField2 = kVar.a2;
                                } else {
                                    observableField2 = null;
                                }
                                R(17, observableField2);
                                if (observableField2 != null) {
                                    num2 = (Integer) observableField2.e();
                                } else {
                                    num2 = null;
                                }
                                iF3 = androidx.databinding.z.F(num2);
                            } else {
                                iF3 = 0;
                            }
                            if ((j2 & 3407872) != 0) {
                                if (kVar != null) {
                                    observableBoolean = kVar.V1;
                                } else {
                                    observableBoolean = null;
                                }
                                i10 = iF3;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j2 & 3670016) == 0) {
                                    boolean z211110 = z13;
                                    z5 = z19;
                                    z = z211110;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                } else {
                                    if (kVar != null) {
                                        observableField = kVar.l2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(19, observableField);
                                    if (observableField != null) {
                                        boolean z211111 = z14;
                                        themeType = (ThemeType) observableField.e();
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        drawable = drawableZ3;
                                        z6 = z10;
                                        i3 = i8;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z211111;
                                        boolean z211112 = z13;
                                        z5 = z19;
                                        z = z211112;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        f2 = f4;
                                        z4 = z17;
                                        i5 = iF;
                                        i2 = i10;
                                    } else {
                                        boolean z211113 = z13;
                                        z5 = z19;
                                        z = z211113;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    }
                                }
                            } else {
                                i10 = iF3;
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z211114 = z13;
                                z5 = z19;
                                z = z211114;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z211115 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z211115;
                                    boolean z211116 = z13;
                                    z5 = z19;
                                    z = z211116;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z211117 = z13;
                                    z5 = z19;
                                    z = z211117;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            z9 = z18;
                        }
                        if ((j2 & 3211264) != 0) {
                            if (kVar != null) {
                                observableField3 = kVar.i2;
                            } else {
                                observableField3 = null;
                            }
                            i6 = i9;
                            R(16, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            }
                            if ((j2 & 3276800) != 0) {
                                if (kVar != null) {
                                    observableField2 = kVar.a2;
                                } else {
                                    observableField2 = null;
                                }
                                R(17, observableField2);
                                if (observableField2 != null) {
                                    num2 = (Integer) observableField2.e();
                                } else {
                                    num2 = null;
                                }
                                iF3 = androidx.databinding.z.F(num2);
                            } else {
                                iF3 = 0;
                            }
                            if ((j2 & 3407872) != 0) {
                                if (kVar != null) {
                                    observableBoolean = kVar.V1;
                                } else {
                                    observableBoolean = null;
                                }
                                i10 = iF3;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j2 & 3670016) == 0) {
                                    boolean z211118 = z13;
                                    z5 = z19;
                                    z = z211118;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                } else {
                                    if (kVar != null) {
                                        observableField = kVar.l2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(19, observableField);
                                    if (observableField != null) {
                                        boolean z211119 = z14;
                                        themeType = (ThemeType) observableField.e();
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        drawable = drawableZ3;
                                        z6 = z10;
                                        i3 = i8;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z211119;
                                        boolean z2111110 = z13;
                                        z5 = z19;
                                        z = z2111110;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        f2 = f4;
                                        z4 = z17;
                                        i5 = iF;
                                        i2 = i10;
                                    } else {
                                        boolean z2111111 = z13;
                                        z5 = z19;
                                        z = z2111111;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    }
                                }
                            } else {
                                i10 = iF3;
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z2111112 = z13;
                                z5 = z19;
                                z = z2111112;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z2111113 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z2111113;
                                    boolean z2111114 = z13;
                                    z5 = z19;
                                    z = z2111114;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z2111115 = z13;
                                    z5 = z19;
                                    z = z2111115;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i6 = i9;
                        }
                        num = null;
                        if ((j2 & 3276800) != 0) {
                            if (kVar != null) {
                                observableField2 = kVar.a2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j2 & 3407872) != 0) {
                            if (kVar != null) {
                                observableBoolean = kVar.V1;
                            } else {
                                observableBoolean = null;
                            }
                            i10 = iF3;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z2111116 = z13;
                                z5 = z19;
                                z = z2111116;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z2111117 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z2111117;
                                    boolean z2111118 = z13;
                                    z5 = z19;
                                    z = z2111118;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z2111119 = z13;
                                    z5 = z19;
                                    z = z2111119;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i10 = iF3;
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z21111110 = z13;
                            z5 = z19;
                            z = z21111110;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z21111111 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z21111111;
                                boolean z21111112 = z13;
                                z5 = z19;
                                z = z21111112;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z21111113 = z13;
                                z5 = z19;
                                z = z21111113;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        z16 = z15;
                    }
                    if ((j2 & 3149824) != 0) {
                        if (kVar != null) {
                            qVar2 = kVar.p2;
                        } else {
                            qVar2 = null;
                        }
                        T(12, qVar2);
                    } else {
                        qVar2 = null;
                    }
                    if ((j2 & 3162112) != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.x1;
                        } else {
                            observableBoolean2 = null;
                        }
                        qVar3 = qVar2;
                        R(14, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & 3178496) != 0) {
                            if (kVar != null) {
                                observableInt = kVar.k2;
                            } else {
                                observableInt = null;
                            }
                            z9 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j2 & 3211264) != 0) {
                                if (kVar != null) {
                                    observableField3 = kVar.i2;
                                } else {
                                    observableField3 = null;
                                }
                                i6 = i9;
                                R(16, observableField3);
                                if (observableField3 != null) {
                                    num = (Integer) observableField3.e();
                                }
                                if ((j2 & 3276800) != 0) {
                                    if (kVar != null) {
                                        observableField2 = kVar.a2;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(17, observableField2);
                                    if (observableField2 != null) {
                                        num2 = (Integer) observableField2.e();
                                    } else {
                                        num2 = null;
                                    }
                                    iF3 = androidx.databinding.z.F(num2);
                                } else {
                                    iF3 = 0;
                                }
                                if ((j2 & 3407872) != 0) {
                                    if (kVar != null) {
                                        observableBoolean = kVar.V1;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    i10 = iF3;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                    }
                                    if ((j2 & 3670016) == 0) {
                                        boolean z21111114 = z13;
                                        z5 = z19;
                                        z = z21111114;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    } else {
                                        if (kVar != null) {
                                            observableField = kVar.l2;
                                        } else {
                                            observableField = null;
                                        }
                                        R(19, observableField);
                                        if (observableField != null) {
                                            boolean z21111115 = z14;
                                            themeType = (ThemeType) observableField.e();
                                            qVar = qVar3;
                                            bVar = bVar2;
                                            drawable = drawableZ3;
                                            z6 = z10;
                                            i3 = i8;
                                            z7 = z11;
                                            dVar = dVar2;
                                            z3 = z16;
                                            z8 = z21111115;
                                            boolean z21111116 = z13;
                                            z5 = z19;
                                            z = z21111116;
                                            z2 = z12;
                                            scaleType = scaleTypeV3;
                                            f2 = f4;
                                            z4 = z17;
                                            i5 = iF;
                                            i2 = i10;
                                        } else {
                                            boolean z21111117 = z13;
                                            z5 = z19;
                                            z = z21111117;
                                            z2 = z12;
                                            scaleType = scaleTypeV3;
                                            qVar = qVar3;
                                            bVar = bVar2;
                                            f2 = f4;
                                            drawable = drawableZ3;
                                            z4 = z17;
                                            i5 = iF;
                                            z6 = z10;
                                            i3 = i8;
                                            i2 = i10;
                                            z7 = z11;
                                            dVar = dVar2;
                                            z3 = z16;
                                            z8 = z14;
                                            themeType = null;
                                        }
                                    }
                                } else {
                                    i10 = iF3;
                                }
                                if ((j2 & 3670016) == 0) {
                                    boolean z21111118 = z13;
                                    z5 = z19;
                                    z = z21111118;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                } else {
                                    if (kVar != null) {
                                        observableField = kVar.l2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(19, observableField);
                                    if (observableField != null) {
                                        boolean z21111119 = z14;
                                        themeType = (ThemeType) observableField.e();
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        drawable = drawableZ3;
                                        z6 = z10;
                                        i3 = i8;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z21111119;
                                        boolean z211111110 = z13;
                                        z5 = z19;
                                        z = z211111110;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        f2 = f4;
                                        z4 = z17;
                                        i5 = iF;
                                        i2 = i10;
                                    } else {
                                        boolean z211111111 = z13;
                                        z5 = z19;
                                        z = z211111111;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    }
                                }
                            } else {
                                i6 = i9;
                            }
                            num = null;
                            if ((j2 & 3276800) != 0) {
                                if (kVar != null) {
                                    observableField2 = kVar.a2;
                                } else {
                                    observableField2 = null;
                                }
                                R(17, observableField2);
                                if (observableField2 != null) {
                                    num2 = (Integer) observableField2.e();
                                } else {
                                    num2 = null;
                                }
                                iF3 = androidx.databinding.z.F(num2);
                            } else {
                                iF3 = 0;
                            }
                            if ((j2 & 3407872) != 0) {
                                if (kVar != null) {
                                    observableBoolean = kVar.V1;
                                } else {
                                    observableBoolean = null;
                                }
                                i10 = iF3;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j2 & 3670016) == 0) {
                                    boolean z211111112 = z13;
                                    z5 = z19;
                                    z = z211111112;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                } else {
                                    if (kVar != null) {
                                        observableField = kVar.l2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(19, observableField);
                                    if (observableField != null) {
                                        boolean z211111113 = z14;
                                        themeType = (ThemeType) observableField.e();
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        drawable = drawableZ3;
                                        z6 = z10;
                                        i3 = i8;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z211111113;
                                        boolean z211111114 = z13;
                                        z5 = z19;
                                        z = z211111114;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        f2 = f4;
                                        z4 = z17;
                                        i5 = iF;
                                        i2 = i10;
                                    } else {
                                        boolean z211111115 = z13;
                                        z5 = z19;
                                        z = z211111115;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    }
                                }
                            } else {
                                i10 = iF3;
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z211111116 = z13;
                                z5 = z19;
                                z = z211111116;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z211111117 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z211111117;
                                    boolean z211111118 = z13;
                                    z5 = z19;
                                    z = z211111118;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z211111119 = z13;
                                    z5 = z19;
                                    z = z211111119;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            z9 = z18;
                        }
                        if ((j2 & 3211264) != 0) {
                            if (kVar != null) {
                                observableField3 = kVar.i2;
                            } else {
                                observableField3 = null;
                            }
                            i6 = i9;
                            R(16, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            }
                            if ((j2 & 3276800) != 0) {
                                if (kVar != null) {
                                    observableField2 = kVar.a2;
                                } else {
                                    observableField2 = null;
                                }
                                R(17, observableField2);
                                if (observableField2 != null) {
                                    num2 = (Integer) observableField2.e();
                                } else {
                                    num2 = null;
                                }
                                iF3 = androidx.databinding.z.F(num2);
                            } else {
                                iF3 = 0;
                            }
                            if ((j2 & 3407872) != 0) {
                                if (kVar != null) {
                                    observableBoolean = kVar.V1;
                                } else {
                                    observableBoolean = null;
                                }
                                i10 = iF3;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j2 & 3670016) == 0) {
                                    boolean z2111111110 = z13;
                                    z5 = z19;
                                    z = z2111111110;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                } else {
                                    if (kVar != null) {
                                        observableField = kVar.l2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(19, observableField);
                                    if (observableField != null) {
                                        boolean z2111111111 = z14;
                                        themeType = (ThemeType) observableField.e();
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        drawable = drawableZ3;
                                        z6 = z10;
                                        i3 = i8;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z2111111111;
                                        boolean z2111111112 = z13;
                                        z5 = z19;
                                        z = z2111111112;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        f2 = f4;
                                        z4 = z17;
                                        i5 = iF;
                                        i2 = i10;
                                    } else {
                                        boolean z2111111113 = z13;
                                        z5 = z19;
                                        z = z2111111113;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    }
                                }
                            } else {
                                i10 = iF3;
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z2111111114 = z13;
                                z5 = z19;
                                z = z2111111114;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z2111111115 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z2111111115;
                                    boolean z2111111116 = z13;
                                    z5 = z19;
                                    z = z2111111116;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z2111111117 = z13;
                                    z5 = z19;
                                    z = z2111111117;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i6 = i9;
                        }
                        num = null;
                        if ((j2 & 3276800) != 0) {
                            if (kVar != null) {
                                observableField2 = kVar.a2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j2 & 3407872) != 0) {
                            if (kVar != null) {
                                observableBoolean = kVar.V1;
                            } else {
                                observableBoolean = null;
                            }
                            i10 = iF3;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z2111111118 = z13;
                                z5 = z19;
                                z = z2111111118;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z2111111119 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z2111111119;
                                    boolean z21111111110 = z13;
                                    z5 = z19;
                                    z = z21111111110;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z21111111111 = z13;
                                    z5 = z19;
                                    z = z21111111111;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i10 = iF3;
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z21111111112 = z13;
                            z5 = z19;
                            z = z21111111112;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z21111111113 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z21111111113;
                                boolean z21111111114 = z13;
                                z5 = z19;
                                z = z21111111114;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z21111111115 = z13;
                                z5 = z19;
                                z = z21111111115;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        qVar3 = qVar2;
                    }
                    if ((j2 & 3178496) != 0) {
                        if (kVar != null) {
                            observableInt = kVar.k2;
                        } else {
                            observableInt = null;
                        }
                        z9 = z18;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & 3211264) != 0) {
                            if (kVar != null) {
                                observableField3 = kVar.i2;
                            } else {
                                observableField3 = null;
                            }
                            i6 = i9;
                            R(16, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            }
                            if ((j2 & 3276800) != 0) {
                                if (kVar != null) {
                                    observableField2 = kVar.a2;
                                } else {
                                    observableField2 = null;
                                }
                                R(17, observableField2);
                                if (observableField2 != null) {
                                    num2 = (Integer) observableField2.e();
                                } else {
                                    num2 = null;
                                }
                                iF3 = androidx.databinding.z.F(num2);
                            } else {
                                iF3 = 0;
                            }
                            if ((j2 & 3407872) != 0) {
                                if (kVar != null) {
                                    observableBoolean = kVar.V1;
                                } else {
                                    observableBoolean = null;
                                }
                                i10 = iF3;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j2 & 3670016) == 0) {
                                    boolean z21111111116 = z13;
                                    z5 = z19;
                                    z = z21111111116;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                } else {
                                    if (kVar != null) {
                                        observableField = kVar.l2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(19, observableField);
                                    if (observableField != null) {
                                        boolean z21111111117 = z14;
                                        themeType = (ThemeType) observableField.e();
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        drawable = drawableZ3;
                                        z6 = z10;
                                        i3 = i8;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z21111111117;
                                        boolean z21111111118 = z13;
                                        z5 = z19;
                                        z = z21111111118;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        f2 = f4;
                                        z4 = z17;
                                        i5 = iF;
                                        i2 = i10;
                                    } else {
                                        boolean z21111111119 = z13;
                                        z5 = z19;
                                        z = z21111111119;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    }
                                }
                            } else {
                                i10 = iF3;
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z211111111110 = z13;
                                z5 = z19;
                                z = z211111111110;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z211111111111 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z211111111111;
                                    boolean z211111111112 = z13;
                                    z5 = z19;
                                    z = z211111111112;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z211111111113 = z13;
                                    z5 = z19;
                                    z = z211111111113;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i6 = i9;
                        }
                        num = null;
                        if ((j2 & 3276800) != 0) {
                            if (kVar != null) {
                                observableField2 = kVar.a2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j2 & 3407872) != 0) {
                            if (kVar != null) {
                                observableBoolean = kVar.V1;
                            } else {
                                observableBoolean = null;
                            }
                            i10 = iF3;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z211111111114 = z13;
                                z5 = z19;
                                z = z211111111114;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z211111111115 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z211111111115;
                                    boolean z211111111116 = z13;
                                    z5 = z19;
                                    z = z211111111116;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z211111111117 = z13;
                                    z5 = z19;
                                    z = z211111111117;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i10 = iF3;
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z211111111118 = z13;
                            z5 = z19;
                            z = z211111111118;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z211111111119 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z211111111119;
                                boolean z2111111111110 = z13;
                                z5 = z19;
                                z = z2111111111110;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z2111111111111 = z13;
                                z5 = z19;
                                z = z2111111111111;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        z9 = z18;
                    }
                    if ((j2 & 3211264) != 0) {
                        if (kVar != null) {
                            observableField3 = kVar.i2;
                        } else {
                            observableField3 = null;
                        }
                        i6 = i9;
                        R(16, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        }
                        if ((j2 & 3276800) != 0) {
                            if (kVar != null) {
                                observableField2 = kVar.a2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j2 & 3407872) != 0) {
                            if (kVar != null) {
                                observableBoolean = kVar.V1;
                            } else {
                                observableBoolean = null;
                            }
                            i10 = iF3;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z2111111111112 = z13;
                                z5 = z19;
                                z = z2111111111112;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z2111111111113 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z2111111111113;
                                    boolean z2111111111114 = z13;
                                    z5 = z19;
                                    z = z2111111111114;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z2111111111115 = z13;
                                    z5 = z19;
                                    z = z2111111111115;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i10 = iF3;
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z2111111111116 = z13;
                            z5 = z19;
                            z = z2111111111116;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z2111111111117 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z2111111111117;
                                boolean z2111111111118 = z13;
                                z5 = z19;
                                z = z2111111111118;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z2111111111119 = z13;
                                z5 = z19;
                                z = z2111111111119;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i6 = i9;
                    }
                    num = null;
                    if ((j2 & 3276800) != 0) {
                        if (kVar != null) {
                            observableField2 = kVar.a2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j2 & 3407872) != 0) {
                        if (kVar != null) {
                            observableBoolean = kVar.V1;
                        } else {
                            observableBoolean = null;
                        }
                        i10 = iF3;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z21111111111110 = z13;
                            z5 = z19;
                            z = z21111111111110;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z21111111111111 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z21111111111111;
                                boolean z21111111111112 = z13;
                                z5 = z19;
                                z = z21111111111112;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z21111111111113 = z13;
                                z5 = z19;
                                z = z21111111111113;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i10 = iF3;
                    }
                    if ((j2 & 3670016) == 0) {
                        boolean z21111111111114 = z13;
                        z5 = z19;
                        z = z21111111111114;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    } else {
                        if (kVar != null) {
                            observableField = kVar.l2;
                        } else {
                            observableField = null;
                        }
                        R(19, observableField);
                        if (observableField != null) {
                            boolean z21111111111115 = z14;
                            themeType = (ThemeType) observableField.e();
                            qVar = qVar3;
                            bVar = bVar2;
                            drawable = drawableZ3;
                            z6 = z10;
                            i3 = i8;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z21111111111115;
                            boolean z21111111111116 = z13;
                            z5 = z19;
                            z = z21111111111116;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            f2 = f4;
                            z4 = z17;
                            i5 = iF;
                            i2 = i10;
                        } else {
                            boolean z21111111111117 = z13;
                            z5 = z19;
                            z = z21111111111117;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        }
                    }
                } else {
                    i8 = iF2;
                }
                if ((j2 & 3147776) != 0) {
                    if (kVar != null) {
                        observableBoolean3 = kVar.y1;
                    } else {
                        observableBoolean3 = null;
                    }
                    z16 = z15;
                    R(11, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j2 & 3149824) != 0) {
                        if (kVar != null) {
                            qVar2 = kVar.p2;
                        } else {
                            qVar2 = null;
                        }
                        T(12, qVar2);
                    } else {
                        qVar2 = null;
                    }
                    if ((j2 & 3162112) != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.x1;
                        } else {
                            observableBoolean2 = null;
                        }
                        qVar3 = qVar2;
                        R(14, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & 3178496) != 0) {
                            if (kVar != null) {
                                observableInt = kVar.k2;
                            } else {
                                observableInt = null;
                            }
                            z9 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j2 & 3211264) != 0) {
                                if (kVar != null) {
                                    observableField3 = kVar.i2;
                                } else {
                                    observableField3 = null;
                                }
                                i6 = i9;
                                R(16, observableField3);
                                if (observableField3 != null) {
                                    num = (Integer) observableField3.e();
                                }
                                if ((j2 & 3276800) != 0) {
                                    if (kVar != null) {
                                        observableField2 = kVar.a2;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(17, observableField2);
                                    if (observableField2 != null) {
                                        num2 = (Integer) observableField2.e();
                                    } else {
                                        num2 = null;
                                    }
                                    iF3 = androidx.databinding.z.F(num2);
                                } else {
                                    iF3 = 0;
                                }
                                if ((j2 & 3407872) != 0) {
                                    if (kVar != null) {
                                        observableBoolean = kVar.V1;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    i10 = iF3;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                    }
                                    if ((j2 & 3670016) == 0) {
                                        boolean z21111111111118 = z13;
                                        z5 = z19;
                                        z = z21111111111118;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    } else {
                                        if (kVar != null) {
                                            observableField = kVar.l2;
                                        } else {
                                            observableField = null;
                                        }
                                        R(19, observableField);
                                        if (observableField != null) {
                                            boolean z21111111111119 = z14;
                                            themeType = (ThemeType) observableField.e();
                                            qVar = qVar3;
                                            bVar = bVar2;
                                            drawable = drawableZ3;
                                            z6 = z10;
                                            i3 = i8;
                                            z7 = z11;
                                            dVar = dVar2;
                                            z3 = z16;
                                            z8 = z21111111111119;
                                            boolean z211111111111110 = z13;
                                            z5 = z19;
                                            z = z211111111111110;
                                            z2 = z12;
                                            scaleType = scaleTypeV3;
                                            f2 = f4;
                                            z4 = z17;
                                            i5 = iF;
                                            i2 = i10;
                                        } else {
                                            boolean z211111111111111 = z13;
                                            z5 = z19;
                                            z = z211111111111111;
                                            z2 = z12;
                                            scaleType = scaleTypeV3;
                                            qVar = qVar3;
                                            bVar = bVar2;
                                            f2 = f4;
                                            drawable = drawableZ3;
                                            z4 = z17;
                                            i5 = iF;
                                            z6 = z10;
                                            i3 = i8;
                                            i2 = i10;
                                            z7 = z11;
                                            dVar = dVar2;
                                            z3 = z16;
                                            z8 = z14;
                                            themeType = null;
                                        }
                                    }
                                } else {
                                    i10 = iF3;
                                }
                                if ((j2 & 3670016) == 0) {
                                    boolean z211111111111112 = z13;
                                    z5 = z19;
                                    z = z211111111111112;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                } else {
                                    if (kVar != null) {
                                        observableField = kVar.l2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(19, observableField);
                                    if (observableField != null) {
                                        boolean z211111111111113 = z14;
                                        themeType = (ThemeType) observableField.e();
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        drawable = drawableZ3;
                                        z6 = z10;
                                        i3 = i8;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z211111111111113;
                                        boolean z211111111111114 = z13;
                                        z5 = z19;
                                        z = z211111111111114;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        f2 = f4;
                                        z4 = z17;
                                        i5 = iF;
                                        i2 = i10;
                                    } else {
                                        boolean z211111111111115 = z13;
                                        z5 = z19;
                                        z = z211111111111115;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    }
                                }
                            } else {
                                i6 = i9;
                            }
                            num = null;
                            if ((j2 & 3276800) != 0) {
                                if (kVar != null) {
                                    observableField2 = kVar.a2;
                                } else {
                                    observableField2 = null;
                                }
                                R(17, observableField2);
                                if (observableField2 != null) {
                                    num2 = (Integer) observableField2.e();
                                } else {
                                    num2 = null;
                                }
                                iF3 = androidx.databinding.z.F(num2);
                            } else {
                                iF3 = 0;
                            }
                            if ((j2 & 3407872) != 0) {
                                if (kVar != null) {
                                    observableBoolean = kVar.V1;
                                } else {
                                    observableBoolean = null;
                                }
                                i10 = iF3;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j2 & 3670016) == 0) {
                                    boolean z211111111111116 = z13;
                                    z5 = z19;
                                    z = z211111111111116;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                } else {
                                    if (kVar != null) {
                                        observableField = kVar.l2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(19, observableField);
                                    if (observableField != null) {
                                        boolean z211111111111117 = z14;
                                        themeType = (ThemeType) observableField.e();
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        drawable = drawableZ3;
                                        z6 = z10;
                                        i3 = i8;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z211111111111117;
                                        boolean z211111111111118 = z13;
                                        z5 = z19;
                                        z = z211111111111118;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        f2 = f4;
                                        z4 = z17;
                                        i5 = iF;
                                        i2 = i10;
                                    } else {
                                        boolean z211111111111119 = z13;
                                        z5 = z19;
                                        z = z211111111111119;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    }
                                }
                            } else {
                                i10 = iF3;
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z2111111111111110 = z13;
                                z5 = z19;
                                z = z2111111111111110;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z2111111111111111 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z2111111111111111;
                                    boolean z2111111111111112 = z13;
                                    z5 = z19;
                                    z = z2111111111111112;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z2111111111111113 = z13;
                                    z5 = z19;
                                    z = z2111111111111113;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            z9 = z18;
                        }
                        if ((j2 & 3211264) != 0) {
                            if (kVar != null) {
                                observableField3 = kVar.i2;
                            } else {
                                observableField3 = null;
                            }
                            i6 = i9;
                            R(16, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            }
                            if ((j2 & 3276800) != 0) {
                                if (kVar != null) {
                                    observableField2 = kVar.a2;
                                } else {
                                    observableField2 = null;
                                }
                                R(17, observableField2);
                                if (observableField2 != null) {
                                    num2 = (Integer) observableField2.e();
                                } else {
                                    num2 = null;
                                }
                                iF3 = androidx.databinding.z.F(num2);
                            } else {
                                iF3 = 0;
                            }
                            if ((j2 & 3407872) != 0) {
                                if (kVar != null) {
                                    observableBoolean = kVar.V1;
                                } else {
                                    observableBoolean = null;
                                }
                                i10 = iF3;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j2 & 3670016) == 0) {
                                    boolean z2111111111111114 = z13;
                                    z5 = z19;
                                    z = z2111111111111114;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                } else {
                                    if (kVar != null) {
                                        observableField = kVar.l2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(19, observableField);
                                    if (observableField != null) {
                                        boolean z2111111111111115 = z14;
                                        themeType = (ThemeType) observableField.e();
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        drawable = drawableZ3;
                                        z6 = z10;
                                        i3 = i8;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z2111111111111115;
                                        boolean z2111111111111116 = z13;
                                        z5 = z19;
                                        z = z2111111111111116;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        f2 = f4;
                                        z4 = z17;
                                        i5 = iF;
                                        i2 = i10;
                                    } else {
                                        boolean z2111111111111117 = z13;
                                        z5 = z19;
                                        z = z2111111111111117;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    }
                                }
                            } else {
                                i10 = iF3;
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z2111111111111118 = z13;
                                z5 = z19;
                                z = z2111111111111118;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z2111111111111119 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z2111111111111119;
                                    boolean z21111111111111110 = z13;
                                    z5 = z19;
                                    z = z21111111111111110;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z21111111111111111 = z13;
                                    z5 = z19;
                                    z = z21111111111111111;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i6 = i9;
                        }
                        num = null;
                        if ((j2 & 3276800) != 0) {
                            if (kVar != null) {
                                observableField2 = kVar.a2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j2 & 3407872) != 0) {
                            if (kVar != null) {
                                observableBoolean = kVar.V1;
                            } else {
                                observableBoolean = null;
                            }
                            i10 = iF3;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z21111111111111112 = z13;
                                z5 = z19;
                                z = z21111111111111112;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z21111111111111113 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z21111111111111113;
                                    boolean z21111111111111114 = z13;
                                    z5 = z19;
                                    z = z21111111111111114;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z21111111111111115 = z13;
                                    z5 = z19;
                                    z = z21111111111111115;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i10 = iF3;
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z21111111111111116 = z13;
                            z5 = z19;
                            z = z21111111111111116;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z21111111111111117 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z21111111111111117;
                                boolean z21111111111111118 = z13;
                                z5 = z19;
                                z = z21111111111111118;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z21111111111111119 = z13;
                                z5 = z19;
                                z = z21111111111111119;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        qVar3 = qVar2;
                    }
                    if ((j2 & 3178496) != 0) {
                        if (kVar != null) {
                            observableInt = kVar.k2;
                        } else {
                            observableInt = null;
                        }
                        z9 = z18;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & 3211264) != 0) {
                            if (kVar != null) {
                                observableField3 = kVar.i2;
                            } else {
                                observableField3 = null;
                            }
                            i6 = i9;
                            R(16, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            }
                            if ((j2 & 3276800) != 0) {
                                if (kVar != null) {
                                    observableField2 = kVar.a2;
                                } else {
                                    observableField2 = null;
                                }
                                R(17, observableField2);
                                if (observableField2 != null) {
                                    num2 = (Integer) observableField2.e();
                                } else {
                                    num2 = null;
                                }
                                iF3 = androidx.databinding.z.F(num2);
                            } else {
                                iF3 = 0;
                            }
                            if ((j2 & 3407872) != 0) {
                                if (kVar != null) {
                                    observableBoolean = kVar.V1;
                                } else {
                                    observableBoolean = null;
                                }
                                i10 = iF3;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j2 & 3670016) == 0) {
                                    boolean z211111111111111110 = z13;
                                    z5 = z19;
                                    z = z211111111111111110;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                } else {
                                    if (kVar != null) {
                                        observableField = kVar.l2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(19, observableField);
                                    if (observableField != null) {
                                        boolean z211111111111111111 = z14;
                                        themeType = (ThemeType) observableField.e();
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        drawable = drawableZ3;
                                        z6 = z10;
                                        i3 = i8;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z211111111111111111;
                                        boolean z211111111111111112 = z13;
                                        z5 = z19;
                                        z = z211111111111111112;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        f2 = f4;
                                        z4 = z17;
                                        i5 = iF;
                                        i2 = i10;
                                    } else {
                                        boolean z211111111111111113 = z13;
                                        z5 = z19;
                                        z = z211111111111111113;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    }
                                }
                            } else {
                                i10 = iF3;
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z211111111111111114 = z13;
                                z5 = z19;
                                z = z211111111111111114;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z211111111111111115 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z211111111111111115;
                                    boolean z211111111111111116 = z13;
                                    z5 = z19;
                                    z = z211111111111111116;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z211111111111111117 = z13;
                                    z5 = z19;
                                    z = z211111111111111117;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i6 = i9;
                        }
                        num = null;
                        if ((j2 & 3276800) != 0) {
                            if (kVar != null) {
                                observableField2 = kVar.a2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j2 & 3407872) != 0) {
                            if (kVar != null) {
                                observableBoolean = kVar.V1;
                            } else {
                                observableBoolean = null;
                            }
                            i10 = iF3;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z211111111111111118 = z13;
                                z5 = z19;
                                z = z211111111111111118;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z211111111111111119 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z211111111111111119;
                                    boolean z2111111111111111110 = z13;
                                    z5 = z19;
                                    z = z2111111111111111110;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z2111111111111111111 = z13;
                                    z5 = z19;
                                    z = z2111111111111111111;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i10 = iF3;
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z2111111111111111112 = z13;
                            z5 = z19;
                            z = z2111111111111111112;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z2111111111111111113 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z2111111111111111113;
                                boolean z2111111111111111114 = z13;
                                z5 = z19;
                                z = z2111111111111111114;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z2111111111111111115 = z13;
                                z5 = z19;
                                z = z2111111111111111115;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        z9 = z18;
                    }
                    if ((j2 & 3211264) != 0) {
                        if (kVar != null) {
                            observableField3 = kVar.i2;
                        } else {
                            observableField3 = null;
                        }
                        i6 = i9;
                        R(16, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        }
                        if ((j2 & 3276800) != 0) {
                            if (kVar != null) {
                                observableField2 = kVar.a2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j2 & 3407872) != 0) {
                            if (kVar != null) {
                                observableBoolean = kVar.V1;
                            } else {
                                observableBoolean = null;
                            }
                            i10 = iF3;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z2111111111111111116 = z13;
                                z5 = z19;
                                z = z2111111111111111116;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z2111111111111111117 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z2111111111111111117;
                                    boolean z2111111111111111118 = z13;
                                    z5 = z19;
                                    z = z2111111111111111118;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z2111111111111111119 = z13;
                                    z5 = z19;
                                    z = z2111111111111111119;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i10 = iF3;
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z21111111111111111110 = z13;
                            z5 = z19;
                            z = z21111111111111111110;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z21111111111111111111 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z21111111111111111111;
                                boolean z21111111111111111112 = z13;
                                z5 = z19;
                                z = z21111111111111111112;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z21111111111111111113 = z13;
                                z5 = z19;
                                z = z21111111111111111113;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i6 = i9;
                    }
                    num = null;
                    if ((j2 & 3276800) != 0) {
                        if (kVar != null) {
                            observableField2 = kVar.a2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j2 & 3407872) != 0) {
                        if (kVar != null) {
                            observableBoolean = kVar.V1;
                        } else {
                            observableBoolean = null;
                        }
                        i10 = iF3;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z21111111111111111114 = z13;
                            z5 = z19;
                            z = z21111111111111111114;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z21111111111111111115 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z21111111111111111115;
                                boolean z21111111111111111116 = z13;
                                z5 = z19;
                                z = z21111111111111111116;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z21111111111111111117 = z13;
                                z5 = z19;
                                z = z21111111111111111117;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i10 = iF3;
                    }
                    if ((j2 & 3670016) == 0) {
                        boolean z21111111111111111118 = z13;
                        z5 = z19;
                        z = z21111111111111111118;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    } else {
                        if (kVar != null) {
                            observableField = kVar.l2;
                        } else {
                            observableField = null;
                        }
                        R(19, observableField);
                        if (observableField != null) {
                            boolean z21111111111111111119 = z14;
                            themeType = (ThemeType) observableField.e();
                            qVar = qVar3;
                            bVar = bVar2;
                            drawable = drawableZ3;
                            z6 = z10;
                            i3 = i8;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z21111111111111111119;
                            boolean z211111111111111111110 = z13;
                            z5 = z19;
                            z = z211111111111111111110;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            f2 = f4;
                            z4 = z17;
                            i5 = iF;
                            i2 = i10;
                        } else {
                            boolean z211111111111111111111 = z13;
                            z5 = z19;
                            z = z211111111111111111111;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        }
                    }
                } else {
                    z16 = z15;
                }
                if ((j2 & 3149824) != 0) {
                    if (kVar != null) {
                        qVar2 = kVar.p2;
                    } else {
                        qVar2 = null;
                    }
                    T(12, qVar2);
                } else {
                    qVar2 = null;
                }
                if ((j2 & 3162112) != 0) {
                    if (kVar != null) {
                        observableBoolean2 = kVar.x1;
                    } else {
                        observableBoolean2 = null;
                    }
                    qVar3 = qVar2;
                    R(14, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j2 & 3178496) != 0) {
                        if (kVar != null) {
                            observableInt = kVar.k2;
                        } else {
                            observableInt = null;
                        }
                        z9 = z18;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & 3211264) != 0) {
                            if (kVar != null) {
                                observableField3 = kVar.i2;
                            } else {
                                observableField3 = null;
                            }
                            i6 = i9;
                            R(16, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            }
                            if ((j2 & 3276800) != 0) {
                                if (kVar != null) {
                                    observableField2 = kVar.a2;
                                } else {
                                    observableField2 = null;
                                }
                                R(17, observableField2);
                                if (observableField2 != null) {
                                    num2 = (Integer) observableField2.e();
                                } else {
                                    num2 = null;
                                }
                                iF3 = androidx.databinding.z.F(num2);
                            } else {
                                iF3 = 0;
                            }
                            if ((j2 & 3407872) != 0) {
                                if (kVar != null) {
                                    observableBoolean = kVar.V1;
                                } else {
                                    observableBoolean = null;
                                }
                                i10 = iF3;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j2 & 3670016) == 0) {
                                    boolean z211111111111111111112 = z13;
                                    z5 = z19;
                                    z = z211111111111111111112;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                } else {
                                    if (kVar != null) {
                                        observableField = kVar.l2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(19, observableField);
                                    if (observableField != null) {
                                        boolean z211111111111111111113 = z14;
                                        themeType = (ThemeType) observableField.e();
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        drawable = drawableZ3;
                                        z6 = z10;
                                        i3 = i8;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z211111111111111111113;
                                        boolean z211111111111111111114 = z13;
                                        z5 = z19;
                                        z = z211111111111111111114;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        f2 = f4;
                                        z4 = z17;
                                        i5 = iF;
                                        i2 = i10;
                                    } else {
                                        boolean z211111111111111111115 = z13;
                                        z5 = z19;
                                        z = z211111111111111111115;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    }
                                }
                            } else {
                                i10 = iF3;
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z211111111111111111116 = z13;
                                z5 = z19;
                                z = z211111111111111111116;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z211111111111111111117 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z211111111111111111117;
                                    boolean z211111111111111111118 = z13;
                                    z5 = z19;
                                    z = z211111111111111111118;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z211111111111111111119 = z13;
                                    z5 = z19;
                                    z = z211111111111111111119;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i6 = i9;
                        }
                        num = null;
                        if ((j2 & 3276800) != 0) {
                            if (kVar != null) {
                                observableField2 = kVar.a2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j2 & 3407872) != 0) {
                            if (kVar != null) {
                                observableBoolean = kVar.V1;
                            } else {
                                observableBoolean = null;
                            }
                            i10 = iF3;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z2111111111111111111110 = z13;
                                z5 = z19;
                                z = z2111111111111111111110;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z2111111111111111111111 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z2111111111111111111111;
                                    boolean z2111111111111111111112 = z13;
                                    z5 = z19;
                                    z = z2111111111111111111112;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z2111111111111111111113 = z13;
                                    z5 = z19;
                                    z = z2111111111111111111113;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i10 = iF3;
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z2111111111111111111114 = z13;
                            z5 = z19;
                            z = z2111111111111111111114;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z2111111111111111111115 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z2111111111111111111115;
                                boolean z2111111111111111111116 = z13;
                                z5 = z19;
                                z = z2111111111111111111116;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z2111111111111111111117 = z13;
                                z5 = z19;
                                z = z2111111111111111111117;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        z9 = z18;
                    }
                    if ((j2 & 3211264) != 0) {
                        if (kVar != null) {
                            observableField3 = kVar.i2;
                        } else {
                            observableField3 = null;
                        }
                        i6 = i9;
                        R(16, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        }
                        if ((j2 & 3276800) != 0) {
                            if (kVar != null) {
                                observableField2 = kVar.a2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j2 & 3407872) != 0) {
                            if (kVar != null) {
                                observableBoolean = kVar.V1;
                            } else {
                                observableBoolean = null;
                            }
                            i10 = iF3;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z2111111111111111111118 = z13;
                                z5 = z19;
                                z = z2111111111111111111118;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z2111111111111111111119 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z2111111111111111111119;
                                    boolean z21111111111111111111110 = z13;
                                    z5 = z19;
                                    z = z21111111111111111111110;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z21111111111111111111111 = z13;
                                    z5 = z19;
                                    z = z21111111111111111111111;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i10 = iF3;
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z21111111111111111111112 = z13;
                            z5 = z19;
                            z = z21111111111111111111112;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z21111111111111111111113 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z21111111111111111111113;
                                boolean z21111111111111111111114 = z13;
                                z5 = z19;
                                z = z21111111111111111111114;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z21111111111111111111115 = z13;
                                z5 = z19;
                                z = z21111111111111111111115;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i6 = i9;
                    }
                    num = null;
                    if ((j2 & 3276800) != 0) {
                        if (kVar != null) {
                            observableField2 = kVar.a2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j2 & 3407872) != 0) {
                        if (kVar != null) {
                            observableBoolean = kVar.V1;
                        } else {
                            observableBoolean = null;
                        }
                        i10 = iF3;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z21111111111111111111116 = z13;
                            z5 = z19;
                            z = z21111111111111111111116;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z21111111111111111111117 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z21111111111111111111117;
                                boolean z21111111111111111111118 = z13;
                                z5 = z19;
                                z = z21111111111111111111118;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z21111111111111111111119 = z13;
                                z5 = z19;
                                z = z21111111111111111111119;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i10 = iF3;
                    }
                    if ((j2 & 3670016) == 0) {
                        boolean z211111111111111111111110 = z13;
                        z5 = z19;
                        z = z211111111111111111111110;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    } else {
                        if (kVar != null) {
                            observableField = kVar.l2;
                        } else {
                            observableField = null;
                        }
                        R(19, observableField);
                        if (observableField != null) {
                            boolean z211111111111111111111111 = z14;
                            themeType = (ThemeType) observableField.e();
                            qVar = qVar3;
                            bVar = bVar2;
                            drawable = drawableZ3;
                            z6 = z10;
                            i3 = i8;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z211111111111111111111111;
                            boolean z211111111111111111111112 = z13;
                            z5 = z19;
                            z = z211111111111111111111112;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            f2 = f4;
                            z4 = z17;
                            i5 = iF;
                            i2 = i10;
                        } else {
                            boolean z211111111111111111111113 = z13;
                            z5 = z19;
                            z = z211111111111111111111113;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        }
                    }
                } else {
                    qVar3 = qVar2;
                }
                if ((j2 & 3178496) != 0) {
                    if (kVar != null) {
                        observableInt = kVar.k2;
                    } else {
                        observableInt = null;
                    }
                    z9 = z18;
                    R(15, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & 3211264) != 0) {
                        if (kVar != null) {
                            observableField3 = kVar.i2;
                        } else {
                            observableField3 = null;
                        }
                        i6 = i9;
                        R(16, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        }
                        if ((j2 & 3276800) != 0) {
                            if (kVar != null) {
                                observableField2 = kVar.a2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j2 & 3407872) != 0) {
                            if (kVar != null) {
                                observableBoolean = kVar.V1;
                            } else {
                                observableBoolean = null;
                            }
                            i10 = iF3;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z211111111111111111111114 = z13;
                                z5 = z19;
                                z = z211111111111111111111114;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z211111111111111111111115 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z211111111111111111111115;
                                    boolean z211111111111111111111116 = z13;
                                    z5 = z19;
                                    z = z211111111111111111111116;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z211111111111111111111117 = z13;
                                    z5 = z19;
                                    z = z211111111111111111111117;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i10 = iF3;
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z211111111111111111111118 = z13;
                            z5 = z19;
                            z = z211111111111111111111118;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z211111111111111111111119 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z211111111111111111111119;
                                boolean z2111111111111111111111110 = z13;
                                z5 = z19;
                                z = z2111111111111111111111110;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z2111111111111111111111111 = z13;
                                z5 = z19;
                                z = z2111111111111111111111111;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i6 = i9;
                    }
                    num = null;
                    if ((j2 & 3276800) != 0) {
                        if (kVar != null) {
                            observableField2 = kVar.a2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j2 & 3407872) != 0) {
                        if (kVar != null) {
                            observableBoolean = kVar.V1;
                        } else {
                            observableBoolean = null;
                        }
                        i10 = iF3;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z2111111111111111111111112 = z13;
                            z5 = z19;
                            z = z2111111111111111111111112;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z2111111111111111111111113 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z2111111111111111111111113;
                                boolean z2111111111111111111111114 = z13;
                                z5 = z19;
                                z = z2111111111111111111111114;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z2111111111111111111111115 = z13;
                                z5 = z19;
                                z = z2111111111111111111111115;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i10 = iF3;
                    }
                    if ((j2 & 3670016) == 0) {
                        boolean z2111111111111111111111116 = z13;
                        z5 = z19;
                        z = z2111111111111111111111116;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    } else {
                        if (kVar != null) {
                            observableField = kVar.l2;
                        } else {
                            observableField = null;
                        }
                        R(19, observableField);
                        if (observableField != null) {
                            boolean z2111111111111111111111117 = z14;
                            themeType = (ThemeType) observableField.e();
                            qVar = qVar3;
                            bVar = bVar2;
                            drawable = drawableZ3;
                            z6 = z10;
                            i3 = i8;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z2111111111111111111111117;
                            boolean z2111111111111111111111118 = z13;
                            z5 = z19;
                            z = z2111111111111111111111118;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            f2 = f4;
                            z4 = z17;
                            i5 = iF;
                            i2 = i10;
                        } else {
                            boolean z2111111111111111111111119 = z13;
                            z5 = z19;
                            z = z2111111111111111111111119;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        }
                    }
                } else {
                    z9 = z18;
                }
                if ((j2 & 3211264) != 0) {
                    if (kVar != null) {
                        observableField3 = kVar.i2;
                    } else {
                        observableField3 = null;
                    }
                    i6 = i9;
                    R(16, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    }
                    if ((j2 & 3276800) != 0) {
                        if (kVar != null) {
                            observableField2 = kVar.a2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j2 & 3407872) != 0) {
                        if (kVar != null) {
                            observableBoolean = kVar.V1;
                        } else {
                            observableBoolean = null;
                        }
                        i10 = iF3;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z21111111111111111111111110 = z13;
                            z5 = z19;
                            z = z21111111111111111111111110;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z21111111111111111111111111 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z21111111111111111111111111;
                                boolean z21111111111111111111111112 = z13;
                                z5 = z19;
                                z = z21111111111111111111111112;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z21111111111111111111111113 = z13;
                                z5 = z19;
                                z = z21111111111111111111111113;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i10 = iF3;
                    }
                    if ((j2 & 3670016) == 0) {
                        boolean z21111111111111111111111114 = z13;
                        z5 = z19;
                        z = z21111111111111111111111114;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    } else {
                        if (kVar != null) {
                            observableField = kVar.l2;
                        } else {
                            observableField = null;
                        }
                        R(19, observableField);
                        if (observableField != null) {
                            boolean z21111111111111111111111115 = z14;
                            themeType = (ThemeType) observableField.e();
                            qVar = qVar3;
                            bVar = bVar2;
                            drawable = drawableZ3;
                            z6 = z10;
                            i3 = i8;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z21111111111111111111111115;
                            boolean z21111111111111111111111116 = z13;
                            z5 = z19;
                            z = z21111111111111111111111116;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            f2 = f4;
                            z4 = z17;
                            i5 = iF;
                            i2 = i10;
                        } else {
                            boolean z21111111111111111111111117 = z13;
                            z5 = z19;
                            z = z21111111111111111111111117;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        }
                    }
                } else {
                    i6 = i9;
                }
                num = null;
                if ((j2 & 3276800) != 0) {
                    if (kVar != null) {
                        observableField2 = kVar.a2;
                    } else {
                        observableField2 = null;
                    }
                    R(17, observableField2);
                    if (observableField2 != null) {
                        num2 = (Integer) observableField2.e();
                    } else {
                        num2 = null;
                    }
                    iF3 = androidx.databinding.z.F(num2);
                } else {
                    iF3 = 0;
                }
                if ((j2 & 3407872) != 0) {
                    if (kVar != null) {
                        observableBoolean = kVar.V1;
                    } else {
                        observableBoolean = null;
                    }
                    i10 = iF3;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & 3670016) == 0) {
                        boolean z21111111111111111111111118 = z13;
                        z5 = z19;
                        z = z21111111111111111111111118;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    } else {
                        if (kVar != null) {
                            observableField = kVar.l2;
                        } else {
                            observableField = null;
                        }
                        R(19, observableField);
                        if (observableField != null) {
                            boolean z21111111111111111111111119 = z14;
                            themeType = (ThemeType) observableField.e();
                            qVar = qVar3;
                            bVar = bVar2;
                            drawable = drawableZ3;
                            z6 = z10;
                            i3 = i8;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z21111111111111111111111119;
                            boolean z211111111111111111111111110 = z13;
                            z5 = z19;
                            z = z211111111111111111111111110;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            f2 = f4;
                            z4 = z17;
                            i5 = iF;
                            i2 = i10;
                        } else {
                            boolean z211111111111111111111111111 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        }
                    }
                } else {
                    i10 = iF3;
                }
                if ((j2 & 3670016) == 0) {
                    boolean z211111111111111111111111112 = z13;
                    z5 = z19;
                    z = z211111111111111111111111112;
                    z2 = z12;
                    scaleType = scaleTypeV3;
                    qVar = qVar3;
                    bVar = bVar2;
                    f2 = f4;
                    drawable = drawableZ3;
                    z4 = z17;
                    i5 = iF;
                    z6 = z10;
                    i3 = i8;
                    i2 = i10;
                    z7 = z11;
                    dVar = dVar2;
                    z3 = z16;
                    z8 = z14;
                    themeType = null;
                } else {
                    if (kVar != null) {
                        observableField = kVar.l2;
                    } else {
                        observableField = null;
                    }
                    R(19, observableField);
                    if (observableField != null) {
                        boolean z211111111111111111111111113 = z14;
                        themeType = (ThemeType) observableField.e();
                        qVar = qVar3;
                        bVar = bVar2;
                        drawable = drawableZ3;
                        z6 = z10;
                        i3 = i8;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z211111111111111111111111113;
                        boolean z211111111111111111111111114 = z13;
                        z5 = z19;
                        z = z211111111111111111111111114;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        f2 = f4;
                        z4 = z17;
                        i5 = iF;
                        i2 = i10;
                    } else {
                        boolean z211111111111111111111111115 = z13;
                        z5 = z19;
                        z = z211111111111111111111111115;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    }
                }
            } else {
                z14 = zG;
            }
            aVar = null;
            if ((j2 & 3146240) != 0) {
                if (kVar != null) {
                    observableField4 = kVar.d2;
                } else {
                    observableField4 = null;
                }
                R(9, observableField4);
                if (observableField4 != null) {
                    num3 = (Integer) observableField4.e();
                } else {
                    num3 = null;
                }
                iF2 = androidx.databinding.z.F(num3);
            } else {
                iF2 = 0;
            }
            if ((j2 & 3146752) != 0) {
                if (kVar != null) {
                    observableBoolean4 = kVar.z2;
                } else {
                    observableBoolean4 = null;
                }
                i8 = iF2;
                R(10, observableBoolean4);
                if (observableBoolean4 != null) {
                }
                if ((j2 & 3147776) != 0) {
                    if (kVar != null) {
                        observableBoolean3 = kVar.y1;
                    } else {
                        observableBoolean3 = null;
                    }
                    z16 = z15;
                    R(11, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j2 & 3149824) != 0) {
                        if (kVar != null) {
                            qVar2 = kVar.p2;
                        } else {
                            qVar2 = null;
                        }
                        T(12, qVar2);
                    } else {
                        qVar2 = null;
                    }
                    if ((j2 & 3162112) != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.x1;
                        } else {
                            observableBoolean2 = null;
                        }
                        qVar3 = qVar2;
                        R(14, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & 3178496) != 0) {
                            if (kVar != null) {
                                observableInt = kVar.k2;
                            } else {
                                observableInt = null;
                            }
                            z9 = z18;
                            R(15, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j2 & 3211264) != 0) {
                                if (kVar != null) {
                                    observableField3 = kVar.i2;
                                } else {
                                    observableField3 = null;
                                }
                                i6 = i9;
                                R(16, observableField3);
                                if (observableField3 != null) {
                                    num = (Integer) observableField3.e();
                                }
                                if ((j2 & 3276800) != 0) {
                                    if (kVar != null) {
                                        observableField2 = kVar.a2;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(17, observableField2);
                                    if (observableField2 != null) {
                                        num2 = (Integer) observableField2.e();
                                    } else {
                                        num2 = null;
                                    }
                                    iF3 = androidx.databinding.z.F(num2);
                                } else {
                                    iF3 = 0;
                                }
                                if ((j2 & 3407872) != 0) {
                                    if (kVar != null) {
                                        observableBoolean = kVar.V1;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    i10 = iF3;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                    }
                                    if ((j2 & 3670016) == 0) {
                                        boolean z211111111111111111111111116 = z13;
                                        z5 = z19;
                                        z = z211111111111111111111111116;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    } else {
                                        if (kVar != null) {
                                            observableField = kVar.l2;
                                        } else {
                                            observableField = null;
                                        }
                                        R(19, observableField);
                                        if (observableField != null) {
                                            boolean z211111111111111111111111117 = z14;
                                            themeType = (ThemeType) observableField.e();
                                            qVar = qVar3;
                                            bVar = bVar2;
                                            drawable = drawableZ3;
                                            z6 = z10;
                                            i3 = i8;
                                            z7 = z11;
                                            dVar = dVar2;
                                            z3 = z16;
                                            z8 = z211111111111111111111111117;
                                            boolean z211111111111111111111111118 = z13;
                                            z5 = z19;
                                            z = z211111111111111111111111118;
                                            z2 = z12;
                                            scaleType = scaleTypeV3;
                                            f2 = f4;
                                            z4 = z17;
                                            i5 = iF;
                                            i2 = i10;
                                        } else {
                                            boolean z211111111111111111111111119 = z13;
                                            z5 = z19;
                                            z = z211111111111111111111111119;
                                            z2 = z12;
                                            scaleType = scaleTypeV3;
                                            qVar = qVar3;
                                            bVar = bVar2;
                                            f2 = f4;
                                            drawable = drawableZ3;
                                            z4 = z17;
                                            i5 = iF;
                                            z6 = z10;
                                            i3 = i8;
                                            i2 = i10;
                                            z7 = z11;
                                            dVar = dVar2;
                                            z3 = z16;
                                            z8 = z14;
                                            themeType = null;
                                        }
                                    }
                                } else {
                                    i10 = iF3;
                                }
                                if ((j2 & 3670016) == 0) {
                                    boolean z2111111111111111111111111110 = z13;
                                    z5 = z19;
                                    z = z2111111111111111111111111110;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                } else {
                                    if (kVar != null) {
                                        observableField = kVar.l2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(19, observableField);
                                    if (observableField != null) {
                                        boolean z2111111111111111111111111111 = z14;
                                        themeType = (ThemeType) observableField.e();
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        drawable = drawableZ3;
                                        z6 = z10;
                                        i3 = i8;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z2111111111111111111111111111;
                                        boolean z2111111111111111111111111112 = z13;
                                        z5 = z19;
                                        z = z2111111111111111111111111112;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        f2 = f4;
                                        z4 = z17;
                                        i5 = iF;
                                        i2 = i10;
                                    } else {
                                        boolean z2111111111111111111111111113 = z13;
                                        z5 = z19;
                                        z = z2111111111111111111111111113;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    }
                                }
                            } else {
                                i6 = i9;
                            }
                            num = null;
                            if ((j2 & 3276800) != 0) {
                                if (kVar != null) {
                                    observableField2 = kVar.a2;
                                } else {
                                    observableField2 = null;
                                }
                                R(17, observableField2);
                                if (observableField2 != null) {
                                    num2 = (Integer) observableField2.e();
                                } else {
                                    num2 = null;
                                }
                                iF3 = androidx.databinding.z.F(num2);
                            } else {
                                iF3 = 0;
                            }
                            if ((j2 & 3407872) != 0) {
                                if (kVar != null) {
                                    observableBoolean = kVar.V1;
                                } else {
                                    observableBoolean = null;
                                }
                                i10 = iF3;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j2 & 3670016) == 0) {
                                    boolean z2111111111111111111111111114 = z13;
                                    z5 = z19;
                                    z = z2111111111111111111111111114;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                } else {
                                    if (kVar != null) {
                                        observableField = kVar.l2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(19, observableField);
                                    if (observableField != null) {
                                        boolean z2111111111111111111111111115 = z14;
                                        themeType = (ThemeType) observableField.e();
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        drawable = drawableZ3;
                                        z6 = z10;
                                        i3 = i8;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z2111111111111111111111111115;
                                        boolean z2111111111111111111111111116 = z13;
                                        z5 = z19;
                                        z = z2111111111111111111111111116;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        f2 = f4;
                                        z4 = z17;
                                        i5 = iF;
                                        i2 = i10;
                                    } else {
                                        boolean z2111111111111111111111111117 = z13;
                                        z5 = z19;
                                        z = z2111111111111111111111111117;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    }
                                }
                            } else {
                                i10 = iF3;
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z2111111111111111111111111118 = z13;
                                z5 = z19;
                                z = z2111111111111111111111111118;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z2111111111111111111111111119 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z2111111111111111111111111119;
                                    boolean z21111111111111111111111111110 = z13;
                                    z5 = z19;
                                    z = z21111111111111111111111111110;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z21111111111111111111111111111 = z13;
                                    z5 = z19;
                                    z = z21111111111111111111111111111;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            z9 = z18;
                        }
                        if ((j2 & 3211264) != 0) {
                            if (kVar != null) {
                                observableField3 = kVar.i2;
                            } else {
                                observableField3 = null;
                            }
                            i6 = i9;
                            R(16, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            }
                            if ((j2 & 3276800) != 0) {
                                if (kVar != null) {
                                    observableField2 = kVar.a2;
                                } else {
                                    observableField2 = null;
                                }
                                R(17, observableField2);
                                if (observableField2 != null) {
                                    num2 = (Integer) observableField2.e();
                                } else {
                                    num2 = null;
                                }
                                iF3 = androidx.databinding.z.F(num2);
                            } else {
                                iF3 = 0;
                            }
                            if ((j2 & 3407872) != 0) {
                                if (kVar != null) {
                                    observableBoolean = kVar.V1;
                                } else {
                                    observableBoolean = null;
                                }
                                i10 = iF3;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j2 & 3670016) == 0) {
                                    boolean z21111111111111111111111111112 = z13;
                                    z5 = z19;
                                    z = z21111111111111111111111111112;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                } else {
                                    if (kVar != null) {
                                        observableField = kVar.l2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(19, observableField);
                                    if (observableField != null) {
                                        boolean z21111111111111111111111111113 = z14;
                                        themeType = (ThemeType) observableField.e();
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        drawable = drawableZ3;
                                        z6 = z10;
                                        i3 = i8;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z21111111111111111111111111113;
                                        boolean z21111111111111111111111111114 = z13;
                                        z5 = z19;
                                        z = z21111111111111111111111111114;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        f2 = f4;
                                        z4 = z17;
                                        i5 = iF;
                                        i2 = i10;
                                    } else {
                                        boolean z21111111111111111111111111115 = z13;
                                        z5 = z19;
                                        z = z21111111111111111111111111115;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    }
                                }
                            } else {
                                i10 = iF3;
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z21111111111111111111111111116 = z13;
                                z5 = z19;
                                z = z21111111111111111111111111116;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z21111111111111111111111111117 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z21111111111111111111111111117;
                                    boolean z21111111111111111111111111118 = z13;
                                    z5 = z19;
                                    z = z21111111111111111111111111118;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z21111111111111111111111111119 = z13;
                                    z5 = z19;
                                    z = z21111111111111111111111111119;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i6 = i9;
                        }
                        num = null;
                        if ((j2 & 3276800) != 0) {
                            if (kVar != null) {
                                observableField2 = kVar.a2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j2 & 3407872) != 0) {
                            if (kVar != null) {
                                observableBoolean = kVar.V1;
                            } else {
                                observableBoolean = null;
                            }
                            i10 = iF3;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z211111111111111111111111111110 = z13;
                                z5 = z19;
                                z = z211111111111111111111111111110;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z211111111111111111111111111111 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z211111111111111111111111111111;
                                    boolean z211111111111111111111111111112 = z13;
                                    z5 = z19;
                                    z = z211111111111111111111111111112;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z211111111111111111111111111113 = z13;
                                    z5 = z19;
                                    z = z211111111111111111111111111113;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i10 = iF3;
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z211111111111111111111111111114 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111114;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z211111111111111111111111111115 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z211111111111111111111111111115;
                                boolean z211111111111111111111111111116 = z13;
                                z5 = z19;
                                z = z211111111111111111111111111116;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z211111111111111111111111111117 = z13;
                                z5 = z19;
                                z = z211111111111111111111111111117;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        qVar3 = qVar2;
                    }
                    if ((j2 & 3178496) != 0) {
                        if (kVar != null) {
                            observableInt = kVar.k2;
                        } else {
                            observableInt = null;
                        }
                        z9 = z18;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & 3211264) != 0) {
                            if (kVar != null) {
                                observableField3 = kVar.i2;
                            } else {
                                observableField3 = null;
                            }
                            i6 = i9;
                            R(16, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            }
                            if ((j2 & 3276800) != 0) {
                                if (kVar != null) {
                                    observableField2 = kVar.a2;
                                } else {
                                    observableField2 = null;
                                }
                                R(17, observableField2);
                                if (observableField2 != null) {
                                    num2 = (Integer) observableField2.e();
                                } else {
                                    num2 = null;
                                }
                                iF3 = androidx.databinding.z.F(num2);
                            } else {
                                iF3 = 0;
                            }
                            if ((j2 & 3407872) != 0) {
                                if (kVar != null) {
                                    observableBoolean = kVar.V1;
                                } else {
                                    observableBoolean = null;
                                }
                                i10 = iF3;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j2 & 3670016) == 0) {
                                    boolean z211111111111111111111111111118 = z13;
                                    z5 = z19;
                                    z = z211111111111111111111111111118;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                } else {
                                    if (kVar != null) {
                                        observableField = kVar.l2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(19, observableField);
                                    if (observableField != null) {
                                        boolean z211111111111111111111111111119 = z14;
                                        themeType = (ThemeType) observableField.e();
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        drawable = drawableZ3;
                                        z6 = z10;
                                        i3 = i8;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z211111111111111111111111111119;
                                        boolean z2111111111111111111111111111110 = z13;
                                        z5 = z19;
                                        z = z2111111111111111111111111111110;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        f2 = f4;
                                        z4 = z17;
                                        i5 = iF;
                                        i2 = i10;
                                    } else {
                                        boolean z2111111111111111111111111111111 = z13;
                                        z5 = z19;
                                        z = z2111111111111111111111111111111;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    }
                                }
                            } else {
                                i10 = iF3;
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z2111111111111111111111111111112 = z13;
                                z5 = z19;
                                z = z2111111111111111111111111111112;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z2111111111111111111111111111113 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z2111111111111111111111111111113;
                                    boolean z2111111111111111111111111111114 = z13;
                                    z5 = z19;
                                    z = z2111111111111111111111111111114;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z2111111111111111111111111111115 = z13;
                                    z5 = z19;
                                    z = z2111111111111111111111111111115;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i6 = i9;
                        }
                        num = null;
                        if ((j2 & 3276800) != 0) {
                            if (kVar != null) {
                                observableField2 = kVar.a2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j2 & 3407872) != 0) {
                            if (kVar != null) {
                                observableBoolean = kVar.V1;
                            } else {
                                observableBoolean = null;
                            }
                            i10 = iF3;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z2111111111111111111111111111116 = z13;
                                z5 = z19;
                                z = z2111111111111111111111111111116;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z2111111111111111111111111111117 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z2111111111111111111111111111117;
                                    boolean z2111111111111111111111111111118 = z13;
                                    z5 = z19;
                                    z = z2111111111111111111111111111118;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z2111111111111111111111111111119 = z13;
                                    z5 = z19;
                                    z = z2111111111111111111111111111119;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i10 = iF3;
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z21111111111111111111111111111110 = z13;
                            z5 = z19;
                            z = z21111111111111111111111111111110;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z21111111111111111111111111111111 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z21111111111111111111111111111111;
                                boolean z21111111111111111111111111111112 = z13;
                                z5 = z19;
                                z = z21111111111111111111111111111112;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z21111111111111111111111111111113 = z13;
                                z5 = z19;
                                z = z21111111111111111111111111111113;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        z9 = z18;
                    }
                    if ((j2 & 3211264) != 0) {
                        if (kVar != null) {
                            observableField3 = kVar.i2;
                        } else {
                            observableField3 = null;
                        }
                        i6 = i9;
                        R(16, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        }
                        if ((j2 & 3276800) != 0) {
                            if (kVar != null) {
                                observableField2 = kVar.a2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j2 & 3407872) != 0) {
                            if (kVar != null) {
                                observableBoolean = kVar.V1;
                            } else {
                                observableBoolean = null;
                            }
                            i10 = iF3;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z21111111111111111111111111111114 = z13;
                                z5 = z19;
                                z = z21111111111111111111111111111114;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z21111111111111111111111111111115 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z21111111111111111111111111111115;
                                    boolean z21111111111111111111111111111116 = z13;
                                    z5 = z19;
                                    z = z21111111111111111111111111111116;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z21111111111111111111111111111117 = z13;
                                    z5 = z19;
                                    z = z21111111111111111111111111111117;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i10 = iF3;
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z21111111111111111111111111111118 = z13;
                            z5 = z19;
                            z = z21111111111111111111111111111118;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z21111111111111111111111111111119 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z21111111111111111111111111111119;
                                boolean z211111111111111111111111111111110 = z13;
                                z5 = z19;
                                z = z211111111111111111111111111111110;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z211111111111111111111111111111111 = z13;
                                z5 = z19;
                                z = z211111111111111111111111111111111;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i6 = i9;
                    }
                    num = null;
                    if ((j2 & 3276800) != 0) {
                        if (kVar != null) {
                            observableField2 = kVar.a2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j2 & 3407872) != 0) {
                        if (kVar != null) {
                            observableBoolean = kVar.V1;
                        } else {
                            observableBoolean = null;
                        }
                        i10 = iF3;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z211111111111111111111111111111112 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111111112;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z211111111111111111111111111111113 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z211111111111111111111111111111113;
                                boolean z211111111111111111111111111111114 = z13;
                                z5 = z19;
                                z = z211111111111111111111111111111114;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z211111111111111111111111111111115 = z13;
                                z5 = z19;
                                z = z211111111111111111111111111111115;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i10 = iF3;
                    }
                    if ((j2 & 3670016) == 0) {
                        boolean z211111111111111111111111111111116 = z13;
                        z5 = z19;
                        z = z211111111111111111111111111111116;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    } else {
                        if (kVar != null) {
                            observableField = kVar.l2;
                        } else {
                            observableField = null;
                        }
                        R(19, observableField);
                        if (observableField != null) {
                            boolean z211111111111111111111111111111117 = z14;
                            themeType = (ThemeType) observableField.e();
                            qVar = qVar3;
                            bVar = bVar2;
                            drawable = drawableZ3;
                            z6 = z10;
                            i3 = i8;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z211111111111111111111111111111117;
                            boolean z211111111111111111111111111111118 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111111118;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            f2 = f4;
                            z4 = z17;
                            i5 = iF;
                            i2 = i10;
                        } else {
                            boolean z211111111111111111111111111111119 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111111119;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        }
                    }
                } else {
                    z16 = z15;
                }
                if ((j2 & 3149824) != 0) {
                    if (kVar != null) {
                        qVar2 = kVar.p2;
                    } else {
                        qVar2 = null;
                    }
                    T(12, qVar2);
                } else {
                    qVar2 = null;
                }
                if ((j2 & 3162112) != 0) {
                    if (kVar != null) {
                        observableBoolean2 = kVar.x1;
                    } else {
                        observableBoolean2 = null;
                    }
                    qVar3 = qVar2;
                    R(14, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j2 & 3178496) != 0) {
                        if (kVar != null) {
                            observableInt = kVar.k2;
                        } else {
                            observableInt = null;
                        }
                        z9 = z18;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & 3211264) != 0) {
                            if (kVar != null) {
                                observableField3 = kVar.i2;
                            } else {
                                observableField3 = null;
                            }
                            i6 = i9;
                            R(16, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            }
                            if ((j2 & 3276800) != 0) {
                                if (kVar != null) {
                                    observableField2 = kVar.a2;
                                } else {
                                    observableField2 = null;
                                }
                                R(17, observableField2);
                                if (observableField2 != null) {
                                    num2 = (Integer) observableField2.e();
                                } else {
                                    num2 = null;
                                }
                                iF3 = androidx.databinding.z.F(num2);
                            } else {
                                iF3 = 0;
                            }
                            if ((j2 & 3407872) != 0) {
                                if (kVar != null) {
                                    observableBoolean = kVar.V1;
                                } else {
                                    observableBoolean = null;
                                }
                                i10 = iF3;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j2 & 3670016) == 0) {
                                    boolean z2111111111111111111111111111111110 = z13;
                                    z5 = z19;
                                    z = z2111111111111111111111111111111110;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                } else {
                                    if (kVar != null) {
                                        observableField = kVar.l2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(19, observableField);
                                    if (observableField != null) {
                                        boolean z2111111111111111111111111111111111 = z14;
                                        themeType = (ThemeType) observableField.e();
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        drawable = drawableZ3;
                                        z6 = z10;
                                        i3 = i8;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z2111111111111111111111111111111111;
                                        boolean z2111111111111111111111111111111112 = z13;
                                        z5 = z19;
                                        z = z2111111111111111111111111111111112;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        f2 = f4;
                                        z4 = z17;
                                        i5 = iF;
                                        i2 = i10;
                                    } else {
                                        boolean z2111111111111111111111111111111113 = z13;
                                        z5 = z19;
                                        z = z2111111111111111111111111111111113;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    }
                                }
                            } else {
                                i10 = iF3;
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z2111111111111111111111111111111114 = z13;
                                z5 = z19;
                                z = z2111111111111111111111111111111114;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z2111111111111111111111111111111115 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z2111111111111111111111111111111115;
                                    boolean z2111111111111111111111111111111116 = z13;
                                    z5 = z19;
                                    z = z2111111111111111111111111111111116;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z2111111111111111111111111111111117 = z13;
                                    z5 = z19;
                                    z = z2111111111111111111111111111111117;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i6 = i9;
                        }
                        num = null;
                        if ((j2 & 3276800) != 0) {
                            if (kVar != null) {
                                observableField2 = kVar.a2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j2 & 3407872) != 0) {
                            if (kVar != null) {
                                observableBoolean = kVar.V1;
                            } else {
                                observableBoolean = null;
                            }
                            i10 = iF3;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z2111111111111111111111111111111118 = z13;
                                z5 = z19;
                                z = z2111111111111111111111111111111118;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z2111111111111111111111111111111119 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z2111111111111111111111111111111119;
                                    boolean z21111111111111111111111111111111110 = z13;
                                    z5 = z19;
                                    z = z21111111111111111111111111111111110;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z21111111111111111111111111111111111 = z13;
                                    z5 = z19;
                                    z = z21111111111111111111111111111111111;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i10 = iF3;
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z21111111111111111111111111111111112 = z13;
                            z5 = z19;
                            z = z21111111111111111111111111111111112;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z21111111111111111111111111111111113 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z21111111111111111111111111111111113;
                                boolean z21111111111111111111111111111111114 = z13;
                                z5 = z19;
                                z = z21111111111111111111111111111111114;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z21111111111111111111111111111111115 = z13;
                                z5 = z19;
                                z = z21111111111111111111111111111111115;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        z9 = z18;
                    }
                    if ((j2 & 3211264) != 0) {
                        if (kVar != null) {
                            observableField3 = kVar.i2;
                        } else {
                            observableField3 = null;
                        }
                        i6 = i9;
                        R(16, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        }
                        if ((j2 & 3276800) != 0) {
                            if (kVar != null) {
                                observableField2 = kVar.a2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j2 & 3407872) != 0) {
                            if (kVar != null) {
                                observableBoolean = kVar.V1;
                            } else {
                                observableBoolean = null;
                            }
                            i10 = iF3;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z21111111111111111111111111111111116 = z13;
                                z5 = z19;
                                z = z21111111111111111111111111111111116;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z21111111111111111111111111111111117 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z21111111111111111111111111111111117;
                                    boolean z21111111111111111111111111111111118 = z13;
                                    z5 = z19;
                                    z = z21111111111111111111111111111111118;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z21111111111111111111111111111111119 = z13;
                                    z5 = z19;
                                    z = z21111111111111111111111111111111119;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i10 = iF3;
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z211111111111111111111111111111111110 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111111111110;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z211111111111111111111111111111111111 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z211111111111111111111111111111111111;
                                boolean z211111111111111111111111111111111112 = z13;
                                z5 = z19;
                                z = z211111111111111111111111111111111112;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z211111111111111111111111111111111113 = z13;
                                z5 = z19;
                                z = z211111111111111111111111111111111113;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i6 = i9;
                    }
                    num = null;
                    if ((j2 & 3276800) != 0) {
                        if (kVar != null) {
                            observableField2 = kVar.a2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j2 & 3407872) != 0) {
                        if (kVar != null) {
                            observableBoolean = kVar.V1;
                        } else {
                            observableBoolean = null;
                        }
                        i10 = iF3;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z211111111111111111111111111111111114 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111111111114;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z211111111111111111111111111111111115 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z211111111111111111111111111111111115;
                                boolean z211111111111111111111111111111111116 = z13;
                                z5 = z19;
                                z = z211111111111111111111111111111111116;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z211111111111111111111111111111111117 = z13;
                                z5 = z19;
                                z = z211111111111111111111111111111111117;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i10 = iF3;
                    }
                    if ((j2 & 3670016) == 0) {
                        boolean z211111111111111111111111111111111118 = z13;
                        z5 = z19;
                        z = z211111111111111111111111111111111118;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    } else {
                        if (kVar != null) {
                            observableField = kVar.l2;
                        } else {
                            observableField = null;
                        }
                        R(19, observableField);
                        if (observableField != null) {
                            boolean z211111111111111111111111111111111119 = z14;
                            themeType = (ThemeType) observableField.e();
                            qVar = qVar3;
                            bVar = bVar2;
                            drawable = drawableZ3;
                            z6 = z10;
                            i3 = i8;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z211111111111111111111111111111111119;
                            boolean z2111111111111111111111111111111111110 = z13;
                            z5 = z19;
                            z = z2111111111111111111111111111111111110;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            f2 = f4;
                            z4 = z17;
                            i5 = iF;
                            i2 = i10;
                        } else {
                            boolean z2111111111111111111111111111111111111 = z13;
                            z5 = z19;
                            z = z2111111111111111111111111111111111111;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        }
                    }
                } else {
                    qVar3 = qVar2;
                }
                if ((j2 & 3178496) != 0) {
                    if (kVar != null) {
                        observableInt = kVar.k2;
                    } else {
                        observableInt = null;
                    }
                    z9 = z18;
                    R(15, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & 3211264) != 0) {
                        if (kVar != null) {
                            observableField3 = kVar.i2;
                        } else {
                            observableField3 = null;
                        }
                        i6 = i9;
                        R(16, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        }
                        if ((j2 & 3276800) != 0) {
                            if (kVar != null) {
                                observableField2 = kVar.a2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j2 & 3407872) != 0) {
                            if (kVar != null) {
                                observableBoolean = kVar.V1;
                            } else {
                                observableBoolean = null;
                            }
                            i10 = iF3;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z2111111111111111111111111111111111112 = z13;
                                z5 = z19;
                                z = z2111111111111111111111111111111111112;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z2111111111111111111111111111111111113 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z2111111111111111111111111111111111113;
                                    boolean z2111111111111111111111111111111111114 = z13;
                                    z5 = z19;
                                    z = z2111111111111111111111111111111111114;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z2111111111111111111111111111111111115 = z13;
                                    z5 = z19;
                                    z = z2111111111111111111111111111111111115;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i10 = iF3;
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z2111111111111111111111111111111111116 = z13;
                            z5 = z19;
                            z = z2111111111111111111111111111111111116;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z2111111111111111111111111111111111117 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z2111111111111111111111111111111111117;
                                boolean z2111111111111111111111111111111111118 = z13;
                                z5 = z19;
                                z = z2111111111111111111111111111111111118;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z2111111111111111111111111111111111119 = z13;
                                z5 = z19;
                                z = z2111111111111111111111111111111111119;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i6 = i9;
                    }
                    num = null;
                    if ((j2 & 3276800) != 0) {
                        if (kVar != null) {
                            observableField2 = kVar.a2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j2 & 3407872) != 0) {
                        if (kVar != null) {
                            observableBoolean = kVar.V1;
                        } else {
                            observableBoolean = null;
                        }
                        i10 = iF3;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z21111111111111111111111111111111111110 = z13;
                            z5 = z19;
                            z = z21111111111111111111111111111111111110;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z21111111111111111111111111111111111111 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z21111111111111111111111111111111111111;
                                boolean z21111111111111111111111111111111111112 = z13;
                                z5 = z19;
                                z = z21111111111111111111111111111111111112;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z21111111111111111111111111111111111113 = z13;
                                z5 = z19;
                                z = z21111111111111111111111111111111111113;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i10 = iF3;
                    }
                    if ((j2 & 3670016) == 0) {
                        boolean z21111111111111111111111111111111111114 = z13;
                        z5 = z19;
                        z = z21111111111111111111111111111111111114;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    } else {
                        if (kVar != null) {
                            observableField = kVar.l2;
                        } else {
                            observableField = null;
                        }
                        R(19, observableField);
                        if (observableField != null) {
                            boolean z21111111111111111111111111111111111115 = z14;
                            themeType = (ThemeType) observableField.e();
                            qVar = qVar3;
                            bVar = bVar2;
                            drawable = drawableZ3;
                            z6 = z10;
                            i3 = i8;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z21111111111111111111111111111111111115;
                            boolean z21111111111111111111111111111111111116 = z13;
                            z5 = z19;
                            z = z21111111111111111111111111111111111116;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            f2 = f4;
                            z4 = z17;
                            i5 = iF;
                            i2 = i10;
                        } else {
                            boolean z21111111111111111111111111111111111117 = z13;
                            z5 = z19;
                            z = z21111111111111111111111111111111111117;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        }
                    }
                } else {
                    z9 = z18;
                }
                if ((j2 & 3211264) != 0) {
                    if (kVar != null) {
                        observableField3 = kVar.i2;
                    } else {
                        observableField3 = null;
                    }
                    i6 = i9;
                    R(16, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    }
                    if ((j2 & 3276800) != 0) {
                        if (kVar != null) {
                            observableField2 = kVar.a2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j2 & 3407872) != 0) {
                        if (kVar != null) {
                            observableBoolean = kVar.V1;
                        } else {
                            observableBoolean = null;
                        }
                        i10 = iF3;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z21111111111111111111111111111111111118 = z13;
                            z5 = z19;
                            z = z21111111111111111111111111111111111118;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z21111111111111111111111111111111111119 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z21111111111111111111111111111111111119;
                                boolean z211111111111111111111111111111111111110 = z13;
                                z5 = z19;
                                z = z211111111111111111111111111111111111110;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z211111111111111111111111111111111111111 = z13;
                                z5 = z19;
                                z = z211111111111111111111111111111111111111;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i10 = iF3;
                    }
                    if ((j2 & 3670016) == 0) {
                        boolean z211111111111111111111111111111111111112 = z13;
                        z5 = z19;
                        z = z211111111111111111111111111111111111112;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    } else {
                        if (kVar != null) {
                            observableField = kVar.l2;
                        } else {
                            observableField = null;
                        }
                        R(19, observableField);
                        if (observableField != null) {
                            boolean z211111111111111111111111111111111111113 = z14;
                            themeType = (ThemeType) observableField.e();
                            qVar = qVar3;
                            bVar = bVar2;
                            drawable = drawableZ3;
                            z6 = z10;
                            i3 = i8;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z211111111111111111111111111111111111113;
                            boolean z211111111111111111111111111111111111114 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111111111111114;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            f2 = f4;
                            z4 = z17;
                            i5 = iF;
                            i2 = i10;
                        } else {
                            boolean z211111111111111111111111111111111111115 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111111111111115;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        }
                    }
                } else {
                    i6 = i9;
                }
                num = null;
                if ((j2 & 3276800) != 0) {
                    if (kVar != null) {
                        observableField2 = kVar.a2;
                    } else {
                        observableField2 = null;
                    }
                    R(17, observableField2);
                    if (observableField2 != null) {
                        num2 = (Integer) observableField2.e();
                    } else {
                        num2 = null;
                    }
                    iF3 = androidx.databinding.z.F(num2);
                } else {
                    iF3 = 0;
                }
                if ((j2 & 3407872) != 0) {
                    if (kVar != null) {
                        observableBoolean = kVar.V1;
                    } else {
                        observableBoolean = null;
                    }
                    i10 = iF3;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & 3670016) == 0) {
                        boolean z211111111111111111111111111111111111116 = z13;
                        z5 = z19;
                        z = z211111111111111111111111111111111111116;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    } else {
                        if (kVar != null) {
                            observableField = kVar.l2;
                        } else {
                            observableField = null;
                        }
                        R(19, observableField);
                        if (observableField != null) {
                            boolean z211111111111111111111111111111111111117 = z14;
                            themeType = (ThemeType) observableField.e();
                            qVar = qVar3;
                            bVar = bVar2;
                            drawable = drawableZ3;
                            z6 = z10;
                            i3 = i8;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z211111111111111111111111111111111111117;
                            boolean z211111111111111111111111111111111111118 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111111111111118;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            f2 = f4;
                            z4 = z17;
                            i5 = iF;
                            i2 = i10;
                        } else {
                            boolean z211111111111111111111111111111111111119 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111111111111119;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        }
                    }
                } else {
                    i10 = iF3;
                }
                if ((j2 & 3670016) == 0) {
                    boolean z2111111111111111111111111111111111111110 = z13;
                    z5 = z19;
                    z = z2111111111111111111111111111111111111110;
                    z2 = z12;
                    scaleType = scaleTypeV3;
                    qVar = qVar3;
                    bVar = bVar2;
                    f2 = f4;
                    drawable = drawableZ3;
                    z4 = z17;
                    i5 = iF;
                    z6 = z10;
                    i3 = i8;
                    i2 = i10;
                    z7 = z11;
                    dVar = dVar2;
                    z3 = z16;
                    z8 = z14;
                    themeType = null;
                } else {
                    if (kVar != null) {
                        observableField = kVar.l2;
                    } else {
                        observableField = null;
                    }
                    R(19, observableField);
                    if (observableField != null) {
                        boolean z2111111111111111111111111111111111111111 = z14;
                        themeType = (ThemeType) observableField.e();
                        qVar = qVar3;
                        bVar = bVar2;
                        drawable = drawableZ3;
                        z6 = z10;
                        i3 = i8;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z2111111111111111111111111111111111111111;
                        boolean z2111111111111111111111111111111111111112 = z13;
                        z5 = z19;
                        z = z2111111111111111111111111111111111111112;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        f2 = f4;
                        z4 = z17;
                        i5 = iF;
                        i2 = i10;
                    } else {
                        boolean z2111111111111111111111111111111111111113 = z13;
                        z5 = z19;
                        z = z2111111111111111111111111111111111111113;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    }
                }
            } else {
                i8 = iF2;
            }
            if ((j2 & 3147776) != 0) {
                if (kVar != null) {
                    observableBoolean3 = kVar.y1;
                } else {
                    observableBoolean3 = null;
                }
                z16 = z15;
                R(11, observableBoolean3);
                if (observableBoolean3 != null) {
                }
                if ((j2 & 3149824) != 0) {
                    if (kVar != null) {
                        qVar2 = kVar.p2;
                    } else {
                        qVar2 = null;
                    }
                    T(12, qVar2);
                } else {
                    qVar2 = null;
                }
                if ((j2 & 3162112) != 0) {
                    if (kVar != null) {
                        observableBoolean2 = kVar.x1;
                    } else {
                        observableBoolean2 = null;
                    }
                    qVar3 = qVar2;
                    R(14, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j2 & 3178496) != 0) {
                        if (kVar != null) {
                            observableInt = kVar.k2;
                        } else {
                            observableInt = null;
                        }
                        z9 = z18;
                        R(15, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j2 & 3211264) != 0) {
                            if (kVar != null) {
                                observableField3 = kVar.i2;
                            } else {
                                observableField3 = null;
                            }
                            i6 = i9;
                            R(16, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            }
                            if ((j2 & 3276800) != 0) {
                                if (kVar != null) {
                                    observableField2 = kVar.a2;
                                } else {
                                    observableField2 = null;
                                }
                                R(17, observableField2);
                                if (observableField2 != null) {
                                    num2 = (Integer) observableField2.e();
                                } else {
                                    num2 = null;
                                }
                                iF3 = androidx.databinding.z.F(num2);
                            } else {
                                iF3 = 0;
                            }
                            if ((j2 & 3407872) != 0) {
                                if (kVar != null) {
                                    observableBoolean = kVar.V1;
                                } else {
                                    observableBoolean = null;
                                }
                                i10 = iF3;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j2 & 3670016) == 0) {
                                    boolean z2111111111111111111111111111111111111114 = z13;
                                    z5 = z19;
                                    z = z2111111111111111111111111111111111111114;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                } else {
                                    if (kVar != null) {
                                        observableField = kVar.l2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(19, observableField);
                                    if (observableField != null) {
                                        boolean z2111111111111111111111111111111111111115 = z14;
                                        themeType = (ThemeType) observableField.e();
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        drawable = drawableZ3;
                                        z6 = z10;
                                        i3 = i8;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z2111111111111111111111111111111111111115;
                                        boolean z2111111111111111111111111111111111111116 = z13;
                                        z5 = z19;
                                        z = z2111111111111111111111111111111111111116;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        f2 = f4;
                                        z4 = z17;
                                        i5 = iF;
                                        i2 = i10;
                                    } else {
                                        boolean z2111111111111111111111111111111111111117 = z13;
                                        z5 = z19;
                                        z = z2111111111111111111111111111111111111117;
                                        z2 = z12;
                                        scaleType = scaleTypeV3;
                                        qVar = qVar3;
                                        bVar = bVar2;
                                        f2 = f4;
                                        drawable = drawableZ3;
                                        z4 = z17;
                                        i5 = iF;
                                        z6 = z10;
                                        i3 = i8;
                                        i2 = i10;
                                        z7 = z11;
                                        dVar = dVar2;
                                        z3 = z16;
                                        z8 = z14;
                                        themeType = null;
                                    }
                                }
                            } else {
                                i10 = iF3;
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z2111111111111111111111111111111111111118 = z13;
                                z5 = z19;
                                z = z2111111111111111111111111111111111111118;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z2111111111111111111111111111111111111119 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z2111111111111111111111111111111111111119;
                                    boolean z21111111111111111111111111111111111111110 = z13;
                                    z5 = z19;
                                    z = z21111111111111111111111111111111111111110;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z21111111111111111111111111111111111111111 = z13;
                                    z5 = z19;
                                    z = z21111111111111111111111111111111111111111;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i6 = i9;
                        }
                        num = null;
                        if ((j2 & 3276800) != 0) {
                            if (kVar != null) {
                                observableField2 = kVar.a2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j2 & 3407872) != 0) {
                            if (kVar != null) {
                                observableBoolean = kVar.V1;
                            } else {
                                observableBoolean = null;
                            }
                            i10 = iF3;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z21111111111111111111111111111111111111112 = z13;
                                z5 = z19;
                                z = z21111111111111111111111111111111111111112;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z21111111111111111111111111111111111111113 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z21111111111111111111111111111111111111113;
                                    boolean z21111111111111111111111111111111111111114 = z13;
                                    z5 = z19;
                                    z = z21111111111111111111111111111111111111114;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z21111111111111111111111111111111111111115 = z13;
                                    z5 = z19;
                                    z = z21111111111111111111111111111111111111115;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i10 = iF3;
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z21111111111111111111111111111111111111116 = z13;
                            z5 = z19;
                            z = z21111111111111111111111111111111111111116;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z21111111111111111111111111111111111111117 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z21111111111111111111111111111111111111117;
                                boolean z21111111111111111111111111111111111111118 = z13;
                                z5 = z19;
                                z = z21111111111111111111111111111111111111118;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z21111111111111111111111111111111111111119 = z13;
                                z5 = z19;
                                z = z21111111111111111111111111111111111111119;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        z9 = z18;
                    }
                    if ((j2 & 3211264) != 0) {
                        if (kVar != null) {
                            observableField3 = kVar.i2;
                        } else {
                            observableField3 = null;
                        }
                        i6 = i9;
                        R(16, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        }
                        if ((j2 & 3276800) != 0) {
                            if (kVar != null) {
                                observableField2 = kVar.a2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j2 & 3407872) != 0) {
                            if (kVar != null) {
                                observableBoolean = kVar.V1;
                            } else {
                                observableBoolean = null;
                            }
                            i10 = iF3;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z211111111111111111111111111111111111111110 = z13;
                                z5 = z19;
                                z = z211111111111111111111111111111111111111110;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z211111111111111111111111111111111111111111 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z211111111111111111111111111111111111111111;
                                    boolean z211111111111111111111111111111111111111112 = z13;
                                    z5 = z19;
                                    z = z211111111111111111111111111111111111111112;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z211111111111111111111111111111111111111113 = z13;
                                    z5 = z19;
                                    z = z211111111111111111111111111111111111111113;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i10 = iF3;
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z211111111111111111111111111111111111111114 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111111111111111114;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z211111111111111111111111111111111111111115 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z211111111111111111111111111111111111111115;
                                boolean z211111111111111111111111111111111111111116 = z13;
                                z5 = z19;
                                z = z211111111111111111111111111111111111111116;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z211111111111111111111111111111111111111117 = z13;
                                z5 = z19;
                                z = z211111111111111111111111111111111111111117;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i6 = i9;
                    }
                    num = null;
                    if ((j2 & 3276800) != 0) {
                        if (kVar != null) {
                            observableField2 = kVar.a2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j2 & 3407872) != 0) {
                        if (kVar != null) {
                            observableBoolean = kVar.V1;
                        } else {
                            observableBoolean = null;
                        }
                        i10 = iF3;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z211111111111111111111111111111111111111118 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111111111111111118;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z211111111111111111111111111111111111111119 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z211111111111111111111111111111111111111119;
                                boolean z2111111111111111111111111111111111111111110 = z13;
                                z5 = z19;
                                z = z2111111111111111111111111111111111111111110;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z2111111111111111111111111111111111111111111 = z13;
                                z5 = z19;
                                z = z2111111111111111111111111111111111111111111;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i10 = iF3;
                    }
                    if ((j2 & 3670016) == 0) {
                        boolean z2111111111111111111111111111111111111111112 = z13;
                        z5 = z19;
                        z = z2111111111111111111111111111111111111111112;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    } else {
                        if (kVar != null) {
                            observableField = kVar.l2;
                        } else {
                            observableField = null;
                        }
                        R(19, observableField);
                        if (observableField != null) {
                            boolean z2111111111111111111111111111111111111111113 = z14;
                            themeType = (ThemeType) observableField.e();
                            qVar = qVar3;
                            bVar = bVar2;
                            drawable = drawableZ3;
                            z6 = z10;
                            i3 = i8;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z2111111111111111111111111111111111111111113;
                            boolean z2111111111111111111111111111111111111111114 = z13;
                            z5 = z19;
                            z = z2111111111111111111111111111111111111111114;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            f2 = f4;
                            z4 = z17;
                            i5 = iF;
                            i2 = i10;
                        } else {
                            boolean z2111111111111111111111111111111111111111115 = z13;
                            z5 = z19;
                            z = z2111111111111111111111111111111111111111115;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        }
                    }
                } else {
                    qVar3 = qVar2;
                }
                if ((j2 & 3178496) != 0) {
                    if (kVar != null) {
                        observableInt = kVar.k2;
                    } else {
                        observableInt = null;
                    }
                    z9 = z18;
                    R(15, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & 3211264) != 0) {
                        if (kVar != null) {
                            observableField3 = kVar.i2;
                        } else {
                            observableField3 = null;
                        }
                        i6 = i9;
                        R(16, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        }
                        if ((j2 & 3276800) != 0) {
                            if (kVar != null) {
                                observableField2 = kVar.a2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j2 & 3407872) != 0) {
                            if (kVar != null) {
                                observableBoolean = kVar.V1;
                            } else {
                                observableBoolean = null;
                            }
                            i10 = iF3;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z2111111111111111111111111111111111111111116 = z13;
                                z5 = z19;
                                z = z2111111111111111111111111111111111111111116;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z2111111111111111111111111111111111111111117 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z2111111111111111111111111111111111111111117;
                                    boolean z2111111111111111111111111111111111111111118 = z13;
                                    z5 = z19;
                                    z = z2111111111111111111111111111111111111111118;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z2111111111111111111111111111111111111111119 = z13;
                                    z5 = z19;
                                    z = z2111111111111111111111111111111111111111119;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i10 = iF3;
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z21111111111111111111111111111111111111111110 = z13;
                            z5 = z19;
                            z = z21111111111111111111111111111111111111111110;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z21111111111111111111111111111111111111111111 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z21111111111111111111111111111111111111111111;
                                boolean z21111111111111111111111111111111111111111112 = z13;
                                z5 = z19;
                                z = z21111111111111111111111111111111111111111112;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z21111111111111111111111111111111111111111113 = z13;
                                z5 = z19;
                                z = z21111111111111111111111111111111111111111113;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i6 = i9;
                    }
                    num = null;
                    if ((j2 & 3276800) != 0) {
                        if (kVar != null) {
                            observableField2 = kVar.a2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j2 & 3407872) != 0) {
                        if (kVar != null) {
                            observableBoolean = kVar.V1;
                        } else {
                            observableBoolean = null;
                        }
                        i10 = iF3;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z21111111111111111111111111111111111111111114 = z13;
                            z5 = z19;
                            z = z21111111111111111111111111111111111111111114;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z21111111111111111111111111111111111111111115 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z21111111111111111111111111111111111111111115;
                                boolean z21111111111111111111111111111111111111111116 = z13;
                                z5 = z19;
                                z = z21111111111111111111111111111111111111111116;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z21111111111111111111111111111111111111111117 = z13;
                                z5 = z19;
                                z = z21111111111111111111111111111111111111111117;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i10 = iF3;
                    }
                    if ((j2 & 3670016) == 0) {
                        boolean z21111111111111111111111111111111111111111118 = z13;
                        z5 = z19;
                        z = z21111111111111111111111111111111111111111118;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    } else {
                        if (kVar != null) {
                            observableField = kVar.l2;
                        } else {
                            observableField = null;
                        }
                        R(19, observableField);
                        if (observableField != null) {
                            boolean z21111111111111111111111111111111111111111119 = z14;
                            themeType = (ThemeType) observableField.e();
                            qVar = qVar3;
                            bVar = bVar2;
                            drawable = drawableZ3;
                            z6 = z10;
                            i3 = i8;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z21111111111111111111111111111111111111111119;
                            boolean z211111111111111111111111111111111111111111110 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111111111111111111110;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            f2 = f4;
                            z4 = z17;
                            i5 = iF;
                            i2 = i10;
                        } else {
                            boolean z211111111111111111111111111111111111111111111 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111111111111111111111;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        }
                    }
                } else {
                    z9 = z18;
                }
                if ((j2 & 3211264) != 0) {
                    if (kVar != null) {
                        observableField3 = kVar.i2;
                    } else {
                        observableField3 = null;
                    }
                    i6 = i9;
                    R(16, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    }
                    if ((j2 & 3276800) != 0) {
                        if (kVar != null) {
                            observableField2 = kVar.a2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j2 & 3407872) != 0) {
                        if (kVar != null) {
                            observableBoolean = kVar.V1;
                        } else {
                            observableBoolean = null;
                        }
                        i10 = iF3;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z211111111111111111111111111111111111111111112 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111111111111111111112;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z211111111111111111111111111111111111111111113 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z211111111111111111111111111111111111111111113;
                                boolean z211111111111111111111111111111111111111111114 = z13;
                                z5 = z19;
                                z = z211111111111111111111111111111111111111111114;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z211111111111111111111111111111111111111111115 = z13;
                                z5 = z19;
                                z = z211111111111111111111111111111111111111111115;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i10 = iF3;
                    }
                    if ((j2 & 3670016) == 0) {
                        boolean z211111111111111111111111111111111111111111116 = z13;
                        z5 = z19;
                        z = z211111111111111111111111111111111111111111116;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    } else {
                        if (kVar != null) {
                            observableField = kVar.l2;
                        } else {
                            observableField = null;
                        }
                        R(19, observableField);
                        if (observableField != null) {
                            boolean z211111111111111111111111111111111111111111117 = z14;
                            themeType = (ThemeType) observableField.e();
                            qVar = qVar3;
                            bVar = bVar2;
                            drawable = drawableZ3;
                            z6 = z10;
                            i3 = i8;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z211111111111111111111111111111111111111111117;
                            boolean z211111111111111111111111111111111111111111118 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111111111111111111118;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            f2 = f4;
                            z4 = z17;
                            i5 = iF;
                            i2 = i10;
                        } else {
                            boolean z211111111111111111111111111111111111111111119 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111111111111111111119;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        }
                    }
                } else {
                    i6 = i9;
                }
                num = null;
                if ((j2 & 3276800) != 0) {
                    if (kVar != null) {
                        observableField2 = kVar.a2;
                    } else {
                        observableField2 = null;
                    }
                    R(17, observableField2);
                    if (observableField2 != null) {
                        num2 = (Integer) observableField2.e();
                    } else {
                        num2 = null;
                    }
                    iF3 = androidx.databinding.z.F(num2);
                } else {
                    iF3 = 0;
                }
                if ((j2 & 3407872) != 0) {
                    if (kVar != null) {
                        observableBoolean = kVar.V1;
                    } else {
                        observableBoolean = null;
                    }
                    i10 = iF3;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & 3670016) == 0) {
                        boolean z2111111111111111111111111111111111111111111110 = z13;
                        z5 = z19;
                        z = z2111111111111111111111111111111111111111111110;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    } else {
                        if (kVar != null) {
                            observableField = kVar.l2;
                        } else {
                            observableField = null;
                        }
                        R(19, observableField);
                        if (observableField != null) {
                            boolean z2111111111111111111111111111111111111111111111 = z14;
                            themeType = (ThemeType) observableField.e();
                            qVar = qVar3;
                            bVar = bVar2;
                            drawable = drawableZ3;
                            z6 = z10;
                            i3 = i8;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z2111111111111111111111111111111111111111111111;
                            boolean z2111111111111111111111111111111111111111111112 = z13;
                            z5 = z19;
                            z = z2111111111111111111111111111111111111111111112;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            f2 = f4;
                            z4 = z17;
                            i5 = iF;
                            i2 = i10;
                        } else {
                            boolean z2111111111111111111111111111111111111111111113 = z13;
                            z5 = z19;
                            z = z2111111111111111111111111111111111111111111113;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        }
                    }
                } else {
                    i10 = iF3;
                }
                if ((j2 & 3670016) == 0) {
                    boolean z2111111111111111111111111111111111111111111114 = z13;
                    z5 = z19;
                    z = z2111111111111111111111111111111111111111111114;
                    z2 = z12;
                    scaleType = scaleTypeV3;
                    qVar = qVar3;
                    bVar = bVar2;
                    f2 = f4;
                    drawable = drawableZ3;
                    z4 = z17;
                    i5 = iF;
                    z6 = z10;
                    i3 = i8;
                    i2 = i10;
                    z7 = z11;
                    dVar = dVar2;
                    z3 = z16;
                    z8 = z14;
                    themeType = null;
                } else {
                    if (kVar != null) {
                        observableField = kVar.l2;
                    } else {
                        observableField = null;
                    }
                    R(19, observableField);
                    if (observableField != null) {
                        boolean z2111111111111111111111111111111111111111111115 = z14;
                        themeType = (ThemeType) observableField.e();
                        qVar = qVar3;
                        bVar = bVar2;
                        drawable = drawableZ3;
                        z6 = z10;
                        i3 = i8;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z2111111111111111111111111111111111111111111115;
                        boolean z2111111111111111111111111111111111111111111116 = z13;
                        z5 = z19;
                        z = z2111111111111111111111111111111111111111111116;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        f2 = f4;
                        z4 = z17;
                        i5 = iF;
                        i2 = i10;
                    } else {
                        boolean z2111111111111111111111111111111111111111111117 = z13;
                        z5 = z19;
                        z = z2111111111111111111111111111111111111111111117;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    }
                }
            } else {
                z16 = z15;
            }
            if ((j2 & 3149824) != 0) {
                if (kVar != null) {
                    qVar2 = kVar.p2;
                } else {
                    qVar2 = null;
                }
                T(12, qVar2);
            } else {
                qVar2 = null;
            }
            if ((j2 & 3162112) != 0) {
                if (kVar != null) {
                    observableBoolean2 = kVar.x1;
                } else {
                    observableBoolean2 = null;
                }
                qVar3 = qVar2;
                R(14, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j2 & 3178496) != 0) {
                    if (kVar != null) {
                        observableInt = kVar.k2;
                    } else {
                        observableInt = null;
                    }
                    z9 = z18;
                    R(15, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & 3211264) != 0) {
                        if (kVar != null) {
                            observableField3 = kVar.i2;
                        } else {
                            observableField3 = null;
                        }
                        i6 = i9;
                        R(16, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        }
                        if ((j2 & 3276800) != 0) {
                            if (kVar != null) {
                                observableField2 = kVar.a2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                num2 = (Integer) observableField2.e();
                            } else {
                                num2 = null;
                            }
                            iF3 = androidx.databinding.z.F(num2);
                        } else {
                            iF3 = 0;
                        }
                        if ((j2 & 3407872) != 0) {
                            if (kVar != null) {
                                observableBoolean = kVar.V1;
                            } else {
                                observableBoolean = null;
                            }
                            i10 = iF3;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j2 & 3670016) == 0) {
                                boolean z2111111111111111111111111111111111111111111118 = z13;
                                z5 = z19;
                                z = z2111111111111111111111111111111111111111111118;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            } else {
                                if (kVar != null) {
                                    observableField = kVar.l2;
                                } else {
                                    observableField = null;
                                }
                                R(19, observableField);
                                if (observableField != null) {
                                    boolean z2111111111111111111111111111111111111111111119 = z14;
                                    themeType = (ThemeType) observableField.e();
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    drawable = drawableZ3;
                                    z6 = z10;
                                    i3 = i8;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z2111111111111111111111111111111111111111111119;
                                    boolean z21111111111111111111111111111111111111111111110 = z13;
                                    z5 = z19;
                                    z = z21111111111111111111111111111111111111111111110;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    f2 = f4;
                                    z4 = z17;
                                    i5 = iF;
                                    i2 = i10;
                                } else {
                                    boolean z21111111111111111111111111111111111111111111111 = z13;
                                    z5 = z19;
                                    z = z21111111111111111111111111111111111111111111111;
                                    z2 = z12;
                                    scaleType = scaleTypeV3;
                                    qVar = qVar3;
                                    bVar = bVar2;
                                    f2 = f4;
                                    drawable = drawableZ3;
                                    z4 = z17;
                                    i5 = iF;
                                    z6 = z10;
                                    i3 = i8;
                                    i2 = i10;
                                    z7 = z11;
                                    dVar = dVar2;
                                    z3 = z16;
                                    z8 = z14;
                                    themeType = null;
                                }
                            }
                        } else {
                            i10 = iF3;
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z21111111111111111111111111111111111111111111112 = z13;
                            z5 = z19;
                            z = z21111111111111111111111111111111111111111111112;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z21111111111111111111111111111111111111111111113 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z21111111111111111111111111111111111111111111113;
                                boolean z21111111111111111111111111111111111111111111114 = z13;
                                z5 = z19;
                                z = z21111111111111111111111111111111111111111111114;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z21111111111111111111111111111111111111111111115 = z13;
                                z5 = z19;
                                z = z21111111111111111111111111111111111111111111115;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i6 = i9;
                    }
                    num = null;
                    if ((j2 & 3276800) != 0) {
                        if (kVar != null) {
                            observableField2 = kVar.a2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j2 & 3407872) != 0) {
                        if (kVar != null) {
                            observableBoolean = kVar.V1;
                        } else {
                            observableBoolean = null;
                        }
                        i10 = iF3;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z21111111111111111111111111111111111111111111116 = z13;
                            z5 = z19;
                            z = z21111111111111111111111111111111111111111111116;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z21111111111111111111111111111111111111111111117 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z21111111111111111111111111111111111111111111117;
                                boolean z21111111111111111111111111111111111111111111118 = z13;
                                z5 = z19;
                                z = z21111111111111111111111111111111111111111111118;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z21111111111111111111111111111111111111111111119 = z13;
                                z5 = z19;
                                z = z21111111111111111111111111111111111111111111119;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i10 = iF3;
                    }
                    if ((j2 & 3670016) == 0) {
                        boolean z211111111111111111111111111111111111111111111110 = z13;
                        z5 = z19;
                        z = z211111111111111111111111111111111111111111111110;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    } else {
                        if (kVar != null) {
                            observableField = kVar.l2;
                        } else {
                            observableField = null;
                        }
                        R(19, observableField);
                        if (observableField != null) {
                            boolean z211111111111111111111111111111111111111111111111 = z14;
                            themeType = (ThemeType) observableField.e();
                            qVar = qVar3;
                            bVar = bVar2;
                            drawable = drawableZ3;
                            z6 = z10;
                            i3 = i8;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z211111111111111111111111111111111111111111111111;
                            boolean z211111111111111111111111111111111111111111111112 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111111111111111111111112;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            f2 = f4;
                            z4 = z17;
                            i5 = iF;
                            i2 = i10;
                        } else {
                            boolean z211111111111111111111111111111111111111111111113 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111111111111111111111113;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        }
                    }
                } else {
                    z9 = z18;
                }
                if ((j2 & 3211264) != 0) {
                    if (kVar != null) {
                        observableField3 = kVar.i2;
                    } else {
                        observableField3 = null;
                    }
                    i6 = i9;
                    R(16, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    }
                    if ((j2 & 3276800) != 0) {
                        if (kVar != null) {
                            observableField2 = kVar.a2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j2 & 3407872) != 0) {
                        if (kVar != null) {
                            observableBoolean = kVar.V1;
                        } else {
                            observableBoolean = null;
                        }
                        i10 = iF3;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z211111111111111111111111111111111111111111111114 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111111111111111111111114;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z211111111111111111111111111111111111111111111115 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z211111111111111111111111111111111111111111111115;
                                boolean z211111111111111111111111111111111111111111111116 = z13;
                                z5 = z19;
                                z = z211111111111111111111111111111111111111111111116;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z211111111111111111111111111111111111111111111117 = z13;
                                z5 = z19;
                                z = z211111111111111111111111111111111111111111111117;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i10 = iF3;
                    }
                    if ((j2 & 3670016) == 0) {
                        boolean z211111111111111111111111111111111111111111111118 = z13;
                        z5 = z19;
                        z = z211111111111111111111111111111111111111111111118;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    } else {
                        if (kVar != null) {
                            observableField = kVar.l2;
                        } else {
                            observableField = null;
                        }
                        R(19, observableField);
                        if (observableField != null) {
                            boolean z211111111111111111111111111111111111111111111119 = z14;
                            themeType = (ThemeType) observableField.e();
                            qVar = qVar3;
                            bVar = bVar2;
                            drawable = drawableZ3;
                            z6 = z10;
                            i3 = i8;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z211111111111111111111111111111111111111111111119;
                            boolean z2111111111111111111111111111111111111111111111110 = z13;
                            z5 = z19;
                            z = z2111111111111111111111111111111111111111111111110;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            f2 = f4;
                            z4 = z17;
                            i5 = iF;
                            i2 = i10;
                        } else {
                            boolean z2111111111111111111111111111111111111111111111111 = z13;
                            z5 = z19;
                            z = z2111111111111111111111111111111111111111111111111;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        }
                    }
                } else {
                    i6 = i9;
                }
                num = null;
                if ((j2 & 3276800) != 0) {
                    if (kVar != null) {
                        observableField2 = kVar.a2;
                    } else {
                        observableField2 = null;
                    }
                    R(17, observableField2);
                    if (observableField2 != null) {
                        num2 = (Integer) observableField2.e();
                    } else {
                        num2 = null;
                    }
                    iF3 = androidx.databinding.z.F(num2);
                } else {
                    iF3 = 0;
                }
                if ((j2 & 3407872) != 0) {
                    if (kVar != null) {
                        observableBoolean = kVar.V1;
                    } else {
                        observableBoolean = null;
                    }
                    i10 = iF3;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & 3670016) == 0) {
                        boolean z2111111111111111111111111111111111111111111111112 = z13;
                        z5 = z19;
                        z = z2111111111111111111111111111111111111111111111112;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    } else {
                        if (kVar != null) {
                            observableField = kVar.l2;
                        } else {
                            observableField = null;
                        }
                        R(19, observableField);
                        if (observableField != null) {
                            boolean z2111111111111111111111111111111111111111111111113 = z14;
                            themeType = (ThemeType) observableField.e();
                            qVar = qVar3;
                            bVar = bVar2;
                            drawable = drawableZ3;
                            z6 = z10;
                            i3 = i8;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z2111111111111111111111111111111111111111111111113;
                            boolean z2111111111111111111111111111111111111111111111114 = z13;
                            z5 = z19;
                            z = z2111111111111111111111111111111111111111111111114;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            f2 = f4;
                            z4 = z17;
                            i5 = iF;
                            i2 = i10;
                        } else {
                            boolean z2111111111111111111111111111111111111111111111115 = z13;
                            z5 = z19;
                            z = z2111111111111111111111111111111111111111111111115;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        }
                    }
                } else {
                    i10 = iF3;
                }
                if ((j2 & 3670016) == 0) {
                    boolean z2111111111111111111111111111111111111111111111116 = z13;
                    z5 = z19;
                    z = z2111111111111111111111111111111111111111111111116;
                    z2 = z12;
                    scaleType = scaleTypeV3;
                    qVar = qVar3;
                    bVar = bVar2;
                    f2 = f4;
                    drawable = drawableZ3;
                    z4 = z17;
                    i5 = iF;
                    z6 = z10;
                    i3 = i8;
                    i2 = i10;
                    z7 = z11;
                    dVar = dVar2;
                    z3 = z16;
                    z8 = z14;
                    themeType = null;
                } else {
                    if (kVar != null) {
                        observableField = kVar.l2;
                    } else {
                        observableField = null;
                    }
                    R(19, observableField);
                    if (observableField != null) {
                        boolean z2111111111111111111111111111111111111111111111117 = z14;
                        themeType = (ThemeType) observableField.e();
                        qVar = qVar3;
                        bVar = bVar2;
                        drawable = drawableZ3;
                        z6 = z10;
                        i3 = i8;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z2111111111111111111111111111111111111111111111117;
                        boolean z2111111111111111111111111111111111111111111111118 = z13;
                        z5 = z19;
                        z = z2111111111111111111111111111111111111111111111118;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        f2 = f4;
                        z4 = z17;
                        i5 = iF;
                        i2 = i10;
                    } else {
                        boolean z2111111111111111111111111111111111111111111111119 = z13;
                        z5 = z19;
                        z = z2111111111111111111111111111111111111111111111119;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    }
                }
            } else {
                qVar3 = qVar2;
            }
            if ((j2 & 3178496) != 0) {
                if (kVar != null) {
                    observableInt = kVar.k2;
                } else {
                    observableInt = null;
                }
                z9 = z18;
                R(15, observableInt);
                if (observableInt != null) {
                }
                if ((j2 & 3211264) != 0) {
                    if (kVar != null) {
                        observableField3 = kVar.i2;
                    } else {
                        observableField3 = null;
                    }
                    i6 = i9;
                    R(16, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    }
                    if ((j2 & 3276800) != 0) {
                        if (kVar != null) {
                            observableField2 = kVar.a2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                            num2 = (Integer) observableField2.e();
                        } else {
                            num2 = null;
                        }
                        iF3 = androidx.databinding.z.F(num2);
                    } else {
                        iF3 = 0;
                    }
                    if ((j2 & 3407872) != 0) {
                        if (kVar != null) {
                            observableBoolean = kVar.V1;
                        } else {
                            observableBoolean = null;
                        }
                        i10 = iF3;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & 3670016) == 0) {
                            boolean z21111111111111111111111111111111111111111111111110 = z13;
                            z5 = z19;
                            z = z21111111111111111111111111111111111111111111111110;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        } else {
                            if (kVar != null) {
                                observableField = kVar.l2;
                            } else {
                                observableField = null;
                            }
                            R(19, observableField);
                            if (observableField != null) {
                                boolean z21111111111111111111111111111111111111111111111111 = z14;
                                themeType = (ThemeType) observableField.e();
                                qVar = qVar3;
                                bVar = bVar2;
                                drawable = drawableZ3;
                                z6 = z10;
                                i3 = i8;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z21111111111111111111111111111111111111111111111111;
                                boolean z21111111111111111111111111111111111111111111111112 = z13;
                                z5 = z19;
                                z = z21111111111111111111111111111111111111111111111112;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                f2 = f4;
                                z4 = z17;
                                i5 = iF;
                                i2 = i10;
                            } else {
                                boolean z21111111111111111111111111111111111111111111111113 = z13;
                                z5 = z19;
                                z = z21111111111111111111111111111111111111111111111113;
                                z2 = z12;
                                scaleType = scaleTypeV3;
                                qVar = qVar3;
                                bVar = bVar2;
                                f2 = f4;
                                drawable = drawableZ3;
                                z4 = z17;
                                i5 = iF;
                                z6 = z10;
                                i3 = i8;
                                i2 = i10;
                                z7 = z11;
                                dVar = dVar2;
                                z3 = z16;
                                z8 = z14;
                                themeType = null;
                            }
                        }
                    } else {
                        i10 = iF3;
                    }
                    if ((j2 & 3670016) == 0) {
                        boolean z21111111111111111111111111111111111111111111111114 = z13;
                        z5 = z19;
                        z = z21111111111111111111111111111111111111111111111114;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    } else {
                        if (kVar != null) {
                            observableField = kVar.l2;
                        } else {
                            observableField = null;
                        }
                        R(19, observableField);
                        if (observableField != null) {
                            boolean z21111111111111111111111111111111111111111111111115 = z14;
                            themeType = (ThemeType) observableField.e();
                            qVar = qVar3;
                            bVar = bVar2;
                            drawable = drawableZ3;
                            z6 = z10;
                            i3 = i8;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z21111111111111111111111111111111111111111111111115;
                            boolean z21111111111111111111111111111111111111111111111116 = z13;
                            z5 = z19;
                            z = z21111111111111111111111111111111111111111111111116;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            f2 = f4;
                            z4 = z17;
                            i5 = iF;
                            i2 = i10;
                        } else {
                            boolean z21111111111111111111111111111111111111111111111117 = z13;
                            z5 = z19;
                            z = z21111111111111111111111111111111111111111111111117;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        }
                    }
                } else {
                    i6 = i9;
                }
                num = null;
                if ((j2 & 3276800) != 0) {
                    if (kVar != null) {
                        observableField2 = kVar.a2;
                    } else {
                        observableField2 = null;
                    }
                    R(17, observableField2);
                    if (observableField2 != null) {
                        num2 = (Integer) observableField2.e();
                    } else {
                        num2 = null;
                    }
                    iF3 = androidx.databinding.z.F(num2);
                } else {
                    iF3 = 0;
                }
                if ((j2 & 3407872) != 0) {
                    if (kVar != null) {
                        observableBoolean = kVar.V1;
                    } else {
                        observableBoolean = null;
                    }
                    i10 = iF3;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & 3670016) == 0) {
                        boolean z21111111111111111111111111111111111111111111111118 = z13;
                        z5 = z19;
                        z = z21111111111111111111111111111111111111111111111118;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    } else {
                        if (kVar != null) {
                            observableField = kVar.l2;
                        } else {
                            observableField = null;
                        }
                        R(19, observableField);
                        if (observableField != null) {
                            boolean z21111111111111111111111111111111111111111111111119 = z14;
                            themeType = (ThemeType) observableField.e();
                            qVar = qVar3;
                            bVar = bVar2;
                            drawable = drawableZ3;
                            z6 = z10;
                            i3 = i8;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z21111111111111111111111111111111111111111111111119;
                            boolean z211111111111111111111111111111111111111111111111110 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111111111111111111111111110;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            f2 = f4;
                            z4 = z17;
                            i5 = iF;
                            i2 = i10;
                        } else {
                            boolean z211111111111111111111111111111111111111111111111111 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111111111111111111111111111;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        }
                    }
                } else {
                    i10 = iF3;
                }
                if ((j2 & 3670016) == 0) {
                    boolean z211111111111111111111111111111111111111111111111112 = z13;
                    z5 = z19;
                    z = z211111111111111111111111111111111111111111111111112;
                    z2 = z12;
                    scaleType = scaleTypeV3;
                    qVar = qVar3;
                    bVar = bVar2;
                    f2 = f4;
                    drawable = drawableZ3;
                    z4 = z17;
                    i5 = iF;
                    z6 = z10;
                    i3 = i8;
                    i2 = i10;
                    z7 = z11;
                    dVar = dVar2;
                    z3 = z16;
                    z8 = z14;
                    themeType = null;
                } else {
                    if (kVar != null) {
                        observableField = kVar.l2;
                    } else {
                        observableField = null;
                    }
                    R(19, observableField);
                    if (observableField != null) {
                        boolean z211111111111111111111111111111111111111111111111113 = z14;
                        themeType = (ThemeType) observableField.e();
                        qVar = qVar3;
                        bVar = bVar2;
                        drawable = drawableZ3;
                        z6 = z10;
                        i3 = i8;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z211111111111111111111111111111111111111111111111113;
                        boolean z211111111111111111111111111111111111111111111111114 = z13;
                        z5 = z19;
                        z = z211111111111111111111111111111111111111111111111114;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        f2 = f4;
                        z4 = z17;
                        i5 = iF;
                        i2 = i10;
                    } else {
                        boolean z211111111111111111111111111111111111111111111111115 = z13;
                        z5 = z19;
                        z = z211111111111111111111111111111111111111111111111115;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    }
                }
            } else {
                z9 = z18;
            }
            if ((j2 & 3211264) != 0) {
                if (kVar != null) {
                    observableField3 = kVar.i2;
                } else {
                    observableField3 = null;
                }
                i6 = i9;
                R(16, observableField3);
                if (observableField3 != null) {
                    num = (Integer) observableField3.e();
                }
                if ((j2 & 3276800) != 0) {
                    if (kVar != null) {
                        observableField2 = kVar.a2;
                    } else {
                        observableField2 = null;
                    }
                    R(17, observableField2);
                    if (observableField2 != null) {
                        num2 = (Integer) observableField2.e();
                    } else {
                        num2 = null;
                    }
                    iF3 = androidx.databinding.z.F(num2);
                } else {
                    iF3 = 0;
                }
                if ((j2 & 3407872) != 0) {
                    if (kVar != null) {
                        observableBoolean = kVar.V1;
                    } else {
                        observableBoolean = null;
                    }
                    i10 = iF3;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & 3670016) == 0) {
                        boolean z211111111111111111111111111111111111111111111111116 = z13;
                        z5 = z19;
                        z = z211111111111111111111111111111111111111111111111116;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    } else {
                        if (kVar != null) {
                            observableField = kVar.l2;
                        } else {
                            observableField = null;
                        }
                        R(19, observableField);
                        if (observableField != null) {
                            boolean z211111111111111111111111111111111111111111111111117 = z14;
                            themeType = (ThemeType) observableField.e();
                            qVar = qVar3;
                            bVar = bVar2;
                            drawable = drawableZ3;
                            z6 = z10;
                            i3 = i8;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z211111111111111111111111111111111111111111111111117;
                            boolean z211111111111111111111111111111111111111111111111118 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111111111111111111111111118;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            f2 = f4;
                            z4 = z17;
                            i5 = iF;
                            i2 = i10;
                        } else {
                            boolean z211111111111111111111111111111111111111111111111119 = z13;
                            z5 = z19;
                            z = z211111111111111111111111111111111111111111111111119;
                            z2 = z12;
                            scaleType = scaleTypeV3;
                            qVar = qVar3;
                            bVar = bVar2;
                            f2 = f4;
                            drawable = drawableZ3;
                            z4 = z17;
                            i5 = iF;
                            z6 = z10;
                            i3 = i8;
                            i2 = i10;
                            z7 = z11;
                            dVar = dVar2;
                            z3 = z16;
                            z8 = z14;
                            themeType = null;
                        }
                    }
                } else {
                    i10 = iF3;
                }
                if ((j2 & 3670016) == 0) {
                    boolean z2111111111111111111111111111111111111111111111111110 = z13;
                    z5 = z19;
                    z = z2111111111111111111111111111111111111111111111111110;
                    z2 = z12;
                    scaleType = scaleTypeV3;
                    qVar = qVar3;
                    bVar = bVar2;
                    f2 = f4;
                    drawable = drawableZ3;
                    z4 = z17;
                    i5 = iF;
                    z6 = z10;
                    i3 = i8;
                    i2 = i10;
                    z7 = z11;
                    dVar = dVar2;
                    z3 = z16;
                    z8 = z14;
                    themeType = null;
                } else {
                    if (kVar != null) {
                        observableField = kVar.l2;
                    } else {
                        observableField = null;
                    }
                    R(19, observableField);
                    if (observableField != null) {
                        boolean z2111111111111111111111111111111111111111111111111111 = z14;
                        themeType = (ThemeType) observableField.e();
                        qVar = qVar3;
                        bVar = bVar2;
                        drawable = drawableZ3;
                        z6 = z10;
                        i3 = i8;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z2111111111111111111111111111111111111111111111111111;
                        boolean z2111111111111111111111111111111111111111111111111112 = z13;
                        z5 = z19;
                        z = z2111111111111111111111111111111111111111111111111112;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        f2 = f4;
                        z4 = z17;
                        i5 = iF;
                        i2 = i10;
                    } else {
                        boolean z2111111111111111111111111111111111111111111111111113 = z13;
                        z5 = z19;
                        z = z2111111111111111111111111111111111111111111111111113;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    }
                }
            } else {
                i6 = i9;
            }
            num = null;
            if ((j2 & 3276800) != 0) {
                if (kVar != null) {
                    observableField2 = kVar.a2;
                } else {
                    observableField2 = null;
                }
                R(17, observableField2);
                if (observableField2 != null) {
                    num2 = (Integer) observableField2.e();
                } else {
                    num2 = null;
                }
                iF3 = androidx.databinding.z.F(num2);
            } else {
                iF3 = 0;
            }
            if ((j2 & 3407872) != 0) {
                if (kVar != null) {
                    observableBoolean = kVar.V1;
                } else {
                    observableBoolean = null;
                }
                i10 = iF3;
                R(18, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j2 & 3670016) == 0) {
                    boolean z2111111111111111111111111111111111111111111111111114 = z13;
                    z5 = z19;
                    z = z2111111111111111111111111111111111111111111111111114;
                    z2 = z12;
                    scaleType = scaleTypeV3;
                    qVar = qVar3;
                    bVar = bVar2;
                    f2 = f4;
                    drawable = drawableZ3;
                    z4 = z17;
                    i5 = iF;
                    z6 = z10;
                    i3 = i8;
                    i2 = i10;
                    z7 = z11;
                    dVar = dVar2;
                    z3 = z16;
                    z8 = z14;
                    themeType = null;
                } else {
                    if (kVar != null) {
                        observableField = kVar.l2;
                    } else {
                        observableField = null;
                    }
                    R(19, observableField);
                    if (observableField != null) {
                        boolean z2111111111111111111111111111111111111111111111111115 = z14;
                        themeType = (ThemeType) observableField.e();
                        qVar = qVar3;
                        bVar = bVar2;
                        drawable = drawableZ3;
                        z6 = z10;
                        i3 = i8;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z2111111111111111111111111111111111111111111111111115;
                        boolean z2111111111111111111111111111111111111111111111111116 = z13;
                        z5 = z19;
                        z = z2111111111111111111111111111111111111111111111111116;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        f2 = f4;
                        z4 = z17;
                        i5 = iF;
                        i2 = i10;
                    } else {
                        boolean z2111111111111111111111111111111111111111111111111117 = z13;
                        z5 = z19;
                        z = z2111111111111111111111111111111111111111111111111117;
                        z2 = z12;
                        scaleType = scaleTypeV3;
                        qVar = qVar3;
                        bVar = bVar2;
                        f2 = f4;
                        drawable = drawableZ3;
                        z4 = z17;
                        i5 = iF;
                        z6 = z10;
                        i3 = i8;
                        i2 = i10;
                        z7 = z11;
                        dVar = dVar2;
                        z3 = z16;
                        z8 = z14;
                        themeType = null;
                    }
                }
            } else {
                i10 = iF3;
            }
            if ((j2 & 3670016) == 0) {
                boolean z2111111111111111111111111111111111111111111111111118 = z13;
                z5 = z19;
                z = z2111111111111111111111111111111111111111111111111118;
                z2 = z12;
                scaleType = scaleTypeV3;
                qVar = qVar3;
                bVar = bVar2;
                f2 = f4;
                drawable = drawableZ3;
                z4 = z17;
                i5 = iF;
                z6 = z10;
                i3 = i8;
                i2 = i10;
                z7 = z11;
                dVar = dVar2;
                z3 = z16;
                z8 = z14;
                themeType = null;
            } else {
                if (kVar != null) {
                    observableField = kVar.l2;
                } else {
                    observableField = null;
                }
                R(19, observableField);
                if (observableField != null) {
                    boolean z2111111111111111111111111111111111111111111111111119 = z14;
                    themeType = (ThemeType) observableField.e();
                    qVar = qVar3;
                    bVar = bVar2;
                    drawable = drawableZ3;
                    z6 = z10;
                    i3 = i8;
                    z7 = z11;
                    dVar = dVar2;
                    z3 = z16;
                    z8 = z2111111111111111111111111111111111111111111111111119;
                    boolean z21111111111111111111111111111111111111111111111111110 = z13;
                    z5 = z19;
                    z = z21111111111111111111111111111111111111111111111111110;
                    z2 = z12;
                    scaleType = scaleTypeV3;
                    f2 = f4;
                    z4 = z17;
                    i5 = iF;
                    i2 = i10;
                } else {
                    boolean z21111111111111111111111111111111111111111111111111111 = z13;
                    z5 = z19;
                    z = z21111111111111111111111111111111111111111111111111111;
                    z2 = z12;
                    scaleType = scaleTypeV3;
                    qVar = qVar3;
                    bVar = bVar2;
                    f2 = f4;
                    drawable = drawableZ3;
                    z4 = z17;
                    i5 = iF;
                    z6 = z10;
                    i3 = i8;
                    i2 = i10;
                    z7 = z11;
                    dVar = dVar2;
                    z3 = z16;
                    z8 = z14;
                    themeType = null;
                }
            }
        } else {
            j2 = j2;
            j3 = 3407872;
            j4 = 3276800;
            j5 = 3211264;
            qVar = null;
            dVar = null;
            drawable = null;
            scaleType = null;
            tVar = null;
            bool = null;
            tVar2 = null;
            tVar3 = null;
            themeType = null;
            aVar = null;
            bVar = null;
            num = null;
            z = false;
            z2 = false;
            z3 = false;
            i2 = 0;
            fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            z4 = false;
            i3 = 0;
            z5 = false;
            z6 = false;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i4 = 0;
            z7 = false;
            z8 = false;
            i5 = 0;
            z9 = false;
            i6 = 0;
        }
        long j6 = j2 & 2097152;
        HashMap map = j6 != 0 ? (HashMap) in.swiggy.android.nux.login.g.f60611a.getF87262a() : null;
        if ((j2 & 3178496) != 0) {
            i7 = i2;
            f3 = fD;
            if (androidx.databinding.z.p >= 21) {
                this.w.setImageTintList(ColorStateList.valueOf(i6));
            }
        } else {
            i7 = i2;
            f3 = fD;
        }
        if ((j2 & 3145732) != 0) {
            kotlin.jvm.internal.m.e(this.w, bool);
        }
        if (j6 != 0) {
            ImageView imageView = this.w;
            com.facebook.appevents.c.W(imageView, imageView.getResources().getString(in.swiggy.android.viewutils.h.home_back_button_content_description), this.w.getResources().getString(in.swiggy.android.viewutils.h.accessibility_role_button), null, null, null);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.x, map, true, false, null, null, 0, 0, null, false, null);
            this.C.setButtonSize(NormalButtonSize.Large);
            this.C.setButtonType(ButtonType.Primary);
        }
        if ((j2 & 3146752) != 0) {
            com.facebook.appevents.c.z0(this.x, z3);
        }
        if ((j2 & 3149824) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, qVar);
        }
        if ((j2 & 3146240) != 0) {
            kotlin.jvm.internal.m.j0(this.y, i3);
            com.facebook.appevents.c.k0(this.G, i3);
        }
        if ((j2 & 3147776) != 0) {
            com.facebook.appevents.c.z0(this.y, z4);
        }
        if ((j2 & 3162112) != 0) {
            ConstraintLayout constraintLayout = this.y;
            constraintLayout.getClass();
            if (z9) {
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(constraintLayout.getContext(), in.swiggy.android.commonsui.ui.b.slide_up_in_from_bottom);
                animationLoadAnimation.setAnimationListener(new androidx.swiperefreshlayout.widget.f(constraintLayout, 1));
                constraintLayout.startAnimation(animationLoadAnimation);
            }
        }
        if ((j2 & 3145728) != 0) {
            com.facebook.appevents.c.o0(this.z, tVar2);
            this.A.setScaleType(scaleType);
            ImageView imageView2 = this.A;
            imageView2.getClass();
            if (i4 != 0) {
                com.bumptech.glide.c.e(imageView2).s(Integer.valueOf(i4)).P(imageView2);
            }
            com.facebook.appevents.c.o0(this.C, tVar);
            kotlin.jvm.internal.u.h(this.D, z, false, false);
            this.F.Z(dVar);
            this.H.setBackground(drawable);
            com.facebook.appevents.c.o0(this.H, tVar3);
            kotlin.jvm.internal.u.g(this.H, z2, false);
        }
        if ((j2 & 3145736) != 0) {
            this.A.setAlpha(f3);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.k0(this.A, i7);
        }
        if ((j2 & 3153920) != 0) {
            final ImageView imageView3 = this.A;
            imageView3.getClass();
            if (z8) {
                try {
                    imageView3.setAlpha(1.0f);
                    final int i15 = 0;
                    imageView3.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(500L).withEndAction(new Runnable() { // from class: in.swiggy.android.nux.bindingadapter.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i16 = i15;
                            ImageView imageView4 = imageView3;
                            switch (i16) {
                                case 0:
                                    imageView4.setVisibility(8);
                                    break;
                                default:
                                    imageView4.setVisibility(0);
                                    break;
                            }
                        }
                    }).start();
                    com.bumptech.glide.c.e(imageView3).s(Integer.valueOf(i4)).P(imageView3);
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("LoginActivityV2", e2);
                }
            }
        }
        if ((j2 & 3145856) != 0) {
            final ImageView imageView4 = this.B;
            imageView4.getClass();
            bVar.getClass();
            in.swiggy.android.nux.loginsignup.phonenumber.b bVar3 = bVar;
            try {
                int i16 = bVar3.b ? bVar3.f60776c : bVar3.f60777d;
                int i17 = bVar3.f60775a;
                if (i17 == 1) {
                    imageView4.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    com.bumptech.glide.c.e(imageView4).s(Integer.valueOf(i16)).P(imageView4);
                    final int i18 = 1;
                    imageView4.animate().alpha(1.0f).setDuration(500L).withEndAction(new Runnable() { // from class: in.swiggy.android.nux.bindingadapter.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i19 = i18;
                            ImageView imageView5 = imageView4;
                            switch (i19) {
                                case 0:
                                    imageView5.setVisibility(8);
                                    break;
                                default:
                                    imageView5.setVisibility(0);
                                    break;
                            }
                        }
                    }).start();
                } else if (i17 == 0) {
                    imageView4.setAlpha(1.0f);
                    imageView4.setVisibility(0);
                    com.bumptech.glide.c.e(imageView4).s(Integer.valueOf(i16)).P(imageView4);
                }
            } catch (Exception e3) {
                in.swiggy.android.commons.utils.w.l("LoginActivityV2", e3);
            }
        }
        if ((j2 & 3145729) != 0) {
            com.facebook.appevents.c.k0(this.B, i5);
        }
        if ((j2 & 3145792) != 0) {
            this.C.setEnabled(z7);
        }
        if ((j2 & 3145984) != 0) {
            com.bumptech.glide.e.R(this.C, aVar);
        }
        if ((j2 & 3670016) != 0) {
            com.bumptech.glide.e.S(this.C, themeType);
        }
        if ((j2 & 3145760) != 0) {
            NormalButton normalButton = this.C;
            com.facebook.appevents.c.W(normalButton, normalButton.getResources().getString(in.swiggy.android.nux_kit.c.action_get_otp), null, null, Boolean.valueOf(z6), null);
        }
        if ((j2 & j5) != 0 && androidx.databinding.z.p >= 16) {
            this.D.setBackground(new ColorDrawable(num.intValue()));
        }
        if ((j2 & 3145744) != 0) {
            this.H.setAlpha(f2);
        }
        if ((j2 & j3) != 0) {
            DlsTextView dlsTextView = this.H;
            dlsTextView.getClass();
            if (z5) {
                dlsTextView.setVisibility(0);
                dlsTextView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                dlsTextView.animate().alpha(1.0f).setDuration(600L).start();
            } else {
                dlsTextView.setVisibility(4);
            }
        }
        this.F.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.M != 0) {
                    return true;
                }
                return this.F.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.M = 2097152L;
        }
        this.F.t();
        C();
    }
}
