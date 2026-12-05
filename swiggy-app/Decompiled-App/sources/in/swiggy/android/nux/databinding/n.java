package in.swiggy.android.nux.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.x0;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.commonsui.view.SwiggyTextInputLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.SwiggyEditText;
import in.swiggy.android.view.SwiggyTextView;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends androidx.databinding.z {
    public static final androidx.work.impl.model.z R;
    public static final SparseIntArray S;
    public final SwiggyTextInputLayout A;
    public final SwiggyCommonRecyclerView B;
    public final AppCompatImageView C;
    public final DlsTextView D;
    public final SwiggyTextView E;
    public final SwiggyTextView F;
    public final SwiggyTextView G;
    public final FrameLayout H;
    public final CardView I;
    public final SwiggyEditText J;
    public final SwiggyTextView K;
    public final SwiggyTextInputLayout L;
    public in.swiggy.android.nux.login.f M;
    public final in.swiggy.android.logincommon.databinding.a N;
    public final in.swiggy.android.dochatbot.databinding.b O;
    public final in.swiggy.android.mxn.feature.dineout.entityTile.ui.g P;
    public long Q;
    public final View w;
    public final ConstraintLayout x;
    public final View y;
    public final SwiggyEditText z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(20);
        R = zVar;
        zVar.Q(2, new String[]{"policy_consent_layout"}, new int[]{14}, new int[]{in.swiggy.android.logincommon.c.policy_consent_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        S = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.nux.f.bottom_view1, 15);
        sparseIntArray.put(in.swiggy.android.nux.f.main_content, 16);
        sparseIntArray.put(in.swiggy.android.nux.f.login_layout, 17);
        sparseIntArray.put(in.swiggy.android.nux.f.drop_down, 18);
        sparseIntArray.put(in.swiggy.android.nux.f.loginCheckButtonContainer, 19);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(androidx.databinding.g gVar, View view) {
        super(11, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 20, R, S);
        View view2 = (View) objArrX[13];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[2];
        View view3 = (View) objArrX[15];
        SwiggyEditText swiggyEditText = (SwiggyEditText) objArrX[7];
        SwiggyTextInputLayout swiggyTextInputLayout = (SwiggyTextInputLayout) objArrX[6];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[12];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[18];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[10];
        SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX[11];
        SwiggyTextView swiggyTextView3 = (SwiggyTextView) objArrX[3];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        CardView cardView = (CardView) objArrX[1];
        SwiggyEditText swiggyEditText2 = (SwiggyEditText) objArrX[9];
        SwiggyTextView swiggyTextView4 = (SwiggyTextView) objArrX[4];
        SwiggyTextInputLayout swiggyTextInputLayout2 = (SwiggyTextInputLayout) objArrX[8];
        this.w = view2;
        this.x = constraintLayout;
        this.y = view3;
        this.z = swiggyEditText;
        this.A = swiggyTextInputLayout;
        this.B = swiggyCommonRecyclerView;
        this.C = appCompatImageView;
        this.D = dlsTextView;
        this.E = swiggyTextView;
        this.F = swiggyTextView2;
        this.G = swiggyTextView3;
        this.H = frameLayout;
        this.I = cardView;
        this.J = swiggyEditText2;
        this.K = swiggyTextView4;
        this.L = swiggyTextInputLayout2;
        this.O = new in.swiggy.android.dochatbot.databinding.b(this, 12);
        this.P = new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(this, 2);
        this.Q = -1L;
        view2.setTag(null);
        constraintLayout.setTag(null);
        swiggyEditText.setTag(null);
        swiggyTextInputLayout.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
        dlsTextView.setTag(null);
        swiggyTextView.setTag(null);
        swiggyTextView2.setTag(null);
        swiggyTextView3.setTag(null);
        frameLayout.setTag(null);
        cardView.setTag(null);
        swiggyEditText2.setTag(null);
        swiggyTextView4.setTag(null);
        swiggyTextInputLayout2.setTag(null);
        in.swiggy.android.logincommon.databinding.a aVar = (in.swiggy.android.logincommon.databinding.a) objArrX[14];
        this.N = aVar;
        if (aVar != null) {
            aVar.f10148k = this;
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
                    this.Q |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= FileUtils.ONE_KB;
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
        this.N.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.nux.login.f fVar = (in.swiggy.android.nux.login.f) obj;
        R(1, fVar);
        this.M = fVar;
        synchronized (this) {
            this.Q |= 2;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x013f  */
    /* JADX WARN: Code duplicated, block: B:102:0x0142 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0144  */
    /* JADX WARN: Code duplicated, block: B:105:0x0149  */
    /* JADX WARN: Code duplicated, block: B:107:0x014e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0152  */
    /* JADX WARN: Code duplicated, block: B:110:0x015c  */
    /* JADX WARN: Code duplicated, block: B:113:0x0169 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x016b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0170  */
    /* JADX WARN: Code duplicated, block: B:119:0x0179  */
    /* JADX WARN: Code duplicated, block: B:120:0x0180  */
    /* JADX WARN: Code duplicated, block: B:122:0x0183  */
    /* JADX WARN: Code duplicated, block: B:123:0x0188  */
    /* JADX WARN: Code duplicated, block: B:125:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:130:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:131:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:134:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:135:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:137:0x0200  */
    /* JADX WARN: Code duplicated, block: B:138:0x0287  */
    /* JADX WARN: Code duplicated, block: B:141:0x0291  */
    /* JADX WARN: Code duplicated, block: B:144:0x029c  */
    /* JADX WARN: Code duplicated, block: B:147:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:150:0x02de  */
    /* JADX WARN: Code duplicated, block: B:153:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:156:0x0323  */
    /* JADX WARN: Code duplicated, block: B:159:0x032e  */
    /* JADX WARN: Code duplicated, block: B:162:0x033c  */
    /* JADX WARN: Code duplicated, block: B:165:0x0347  */
    /* JADX WARN: Code duplicated, block: B:168:0x0354  */
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0098  */
    /* JADX WARN: Code duplicated, block: B:39:0x009b  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0100  */
    /* JADX WARN: Code duplicated, block: B:77:0x0103  */
    /* JADX WARN: Code duplicated, block: B:79:0x0109  */
    /* JADX WARN: Code duplicated, block: B:82:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0112  */
    /* JADX WARN: Code duplicated, block: B:85:0x0119  */
    /* JADX WARN: Code duplicated, block: B:88:0x0120  */
    /* JADX WARN: Code duplicated, block: B:89:0x0123  */
    /* JADX WARN: Code duplicated, block: B:93:0x012c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x012e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0133  */
    /* JADX WARN: Code duplicated, block: B:99:0x013c  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        boolean z;
        String str;
        boolean z2;
        boolean z3;
        boolean z4;
        float f2;
        String str2;
        String str3;
        boolean z5;
        boolean z6;
        androidx.databinding.q qVar;
        String str4;
        in.swiggy.android.logincommon.viewmodels.b bVar;
        int i2;
        boolean z7;
        in.swiggy.android.commonapp.search.compose.result.overlays.m mVar;
        boolean z8;
        boolean z9;
        long j6;
        HashMap map;
        boolean z10;
        boolean z11;
        boolean zBooleanValue;
        boolean z12;
        in.swiggy.android.logincommon.viewmodels.b bVar2;
        in.swiggy.android.commonapp.search.compose.result.overlays.m mVar2;
        String str5;
        String str6;
        String str7;
        int i3;
        boolean zG;
        androidx.databinding.q qVar2;
        long j7;
        boolean z13;
        long j8;
        long j9;
        boolean z14;
        float f3;
        ObservableField observableField;
        boolean zIsEmpty;
        ObservableBoolean observableBoolean;
        boolean z15;
        float f4;
        long j10;
        ObservableBoolean observableBoolean2;
        ObservableField observableField2;
        Boolean bool;
        ObservableInt observableInt;
        ObservableField observableField3;
        ObservableField observableField4;
        synchronized (this) {
            j2 = this.Q;
            this.Q = 0L;
        }
        in.swiggy.android.nux.login.f fVar = this.M;
        if ((4095 & j2) != 0) {
            if ((j2 & 2051) == 0) {
                z10 = false;
            } else {
                ObservableBoolean observableBoolean3 = fVar != null ? fVar.Q : null;
                R(0, observableBoolean3);
                if (observableBoolean3 != null) {
                    z10 = observableBoolean3.b;
                } else {
                    z10 = false;
                }
            }
            j4 = 2562;
            int i4 = 5;
            if ((j2 & 2050) != 0) {
                if (fVar != null) {
                    mVar2 = new in.swiggy.android.commonapp.search.compose.result.overlays.m(fVar, i4);
                    j5 = 2306;
                    z11 = fVar.X1;
                    zBooleanValue = ((Boolean) fVar.c1.getF87262a()).booleanValue();
                    bVar2 = fVar.p0;
                } else {
                    j5 = 2306;
                    z11 = false;
                    zBooleanValue = false;
                    bVar2 = null;
                    mVar2 = null;
                }
                z12 = !z11;
            } else {
                j5 = 2306;
                z11 = false;
                zBooleanValue = false;
                z12 = false;
                bVar2 = null;
                mVar2 = null;
            }
            if ((j2 & 2054) != 0) {
                z = true;
                ObservableField observableField5 = fVar != null ? fVar.e1 : null;
                R(2, observableField5);
                str5 = observableField5 != null ? (String) observableField5.e() : null;
                if ((j2 & 2058) == 0) {
                    str6 = null;
                } else {
                    if (fVar != null) {
                        observableField4 = fVar.g1;
                    } else {
                        observableField4 = null;
                    }
                    R(3, observableField4);
                    if (observableField4 != null) {
                        str6 = (String) observableField4.e();
                    } else {
                        str6 = null;
                    }
                }
                if ((j2 & 2066) == 0) {
                    str7 = null;
                } else {
                    if (fVar != null) {
                        observableField3 = fVar.S;
                    } else {
                        observableField3 = null;
                    }
                    R(4, observableField3);
                    if (observableField3 != null) {
                        str7 = (String) observableField3.e();
                    } else {
                        str7 = null;
                    }
                }
                if ((j2 & 2082) == 0) {
                    i3 = 0;
                } else {
                    if (fVar != null) {
                        observableInt = fVar.Y1;
                    } else {
                        observableInt = null;
                    }
                    R(5, observableInt);
                    if (observableInt != null) {
                        i3 = observableInt.b;
                    } else {
                        i3 = 0;
                    }
                }
                if ((j2 & 2114) != 0) {
                    if (fVar != null) {
                        observableField2 = fVar.U;
                    } else {
                        observableField2 = null;
                    }
                    R(6, observableField2);
                    if (observableField2 != null) {
                        bool = (Boolean) observableField2.e();
                    } else {
                        bool = null;
                    }
                    zG = androidx.databinding.z.G(bool);
                } else {
                    zG = false;
                }
                if ((j2 & 2178) != 0) {
                    if (fVar != null) {
                        qVar2 = fVar.p1;
                    } else {
                        qVar2 = null;
                    }
                    T(7, qVar2);
                } else {
                    qVar2 = null;
                }
                if ((j2 & j5) != 0) {
                    if (fVar != null) {
                        observableBoolean2 = fVar.X;
                    } else {
                        observableBoolean2 = null;
                    }
                    j7 = j2;
                    R(8, observableBoolean2);
                    z13 = observableBoolean2 != null ? observableBoolean2.b : false;
                    j8 = j7 & 2562;
                    if (j8 != 0) {
                        if (fVar != null) {
                            observableBoolean = fVar.P;
                        } else {
                            observableBoolean = null;
                        }
                        R(9, observableBoolean);
                        if (observableBoolean != null) {
                            z15 = observableBoolean.b;
                        } else {
                            z15 = false;
                        }
                        if (j8 != 0) {
                            if (z15) {
                                j10 = 4096;
                            } else {
                                j10 = 8192;
                            }
                            j7 |= j10;
                        }
                        if (z15) {
                            f4 = 1.0f;
                        } else {
                            f4 = 0.3f;
                        }
                        z14 = z15;
                        long j11 = j7;
                        f3 = f4;
                        j9 = j11;
                    } else {
                        j9 = j7;
                        z14 = false;
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j9 & 3074) != 0) {
                        if (fVar != null) {
                            observableField = fVar.T;
                        } else {
                            observableField = null;
                        }
                        long j12 = j9;
                        R(10, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            zIsEmpty = str.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        boolean z16 = z13;
                        z9 = !zIsEmpty;
                        z2 = z11;
                        z7 = zG;
                        bVar = bVar2;
                        qVar = qVar2;
                        z5 = z10;
                        str2 = str6;
                        z4 = z16;
                        z3 = zBooleanValue;
                        mVar = mVar2;
                        i2 = i3;
                        str4 = str7;
                        z6 = z12;
                        z8 = z14;
                        str3 = str5;
                        f2 = f3;
                        j3 = j12;
                    } else {
                        long j13 = j9;
                        z2 = z11;
                        z3 = zBooleanValue;
                        str = null;
                        z7 = zG;
                        mVar = mVar2;
                        bVar = bVar2;
                        i2 = i3;
                        qVar = qVar2;
                        str4 = str7;
                        z6 = z12;
                        z5 = z10;
                        z8 = z14;
                        str2 = str6;
                        str3 = str5;
                        f2 = f3;
                        z4 = z13;
                        j3 = j13;
                    }
                    j6 = j3 & 2048;
                    if (j6 != 0) {
                        map = (HashMap) in.swiggy.android.nux.login.g.f60611a.getF87262a();
                    } else {
                        map = null;
                    }
                    if ((j3 & 2051) != 0) {
                        com.facebook.appevents.c.u0(this.w, z5);
                    }
                    if (j6 != 0) {
                        ConstraintLayout constraintLayout = this.x;
                        constraintLayout.getClass();
                        constraintLayout.animate().alpha(1.0f).translationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).setListener(new in.swiggy.android.nux.bindingadapter.b(constraintLayout, 0)).start();
                        in.swiggy.android.discovery.b.I(this.z, z);
                        com.bumptech.glide.d.z0(this.z, null, this.O);
                        in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map, true, false, null, null, 0, 0, null, false, null);
                        com.facebook.appevents.c.Q(this.G, true);
                        SwiggyEditText swiggyEditText = this.J;
                        x0.o(swiggyEditText, new androidx.viewpager.widget.e(swiggyEditText.getResources().getString(in.swiggy.android.nux_kit.c.sign_in_phone_number_hint), 8));
                        com.bumptech.glide.d.z0(this.J, null, this.P);
                        com.facebook.appevents.c.Q(this.K, true);
                    }
                    if ((j3 & 2058) != 0) {
                        com.bumptech.glide.d.y0(this.z, str2);
                    }
                    if ((j3 & 2050) != 0) {
                        this.A.setEnabled(z3);
                        com.facebook.appevents.c.z0(this.E, z6);
                        SwiggyTextView swiggyTextView = this.E;
                        swiggyTextView.getClass();
                        int i5 = 6;
                        com.google.common.util.concurrent.c.B(1000, swiggyTextView, new in.swiggy.android.nux.loginsignup.ui.otp.a(mVar, i5));
                        com.facebook.appevents.c.z0(this.F, z2);
                        SwiggyTextView swiggyTextView2 = this.F;
                        swiggyTextView2.getClass();
                        com.google.common.util.concurrent.c.B(1000, swiggyTextView2, new in.swiggy.android.nux.loginsignup.ui.otp.a(mVar, i5));
                        this.N.Z(bVar);
                    }
                    if ((j3 & 2178) != 0) {
                        in.swiggy.android.mvvm.bindingadapters.b.M0(this.B, qVar);
                    }
                    if ((j3 & 2054) != 0) {
                        com.bumptech.glide.d.y0(this.D, str3);
                    }
                    if ((j3 & j4) != 0) {
                        this.E.setAlpha(f2);
                        SwiggyTextView swiggyTextView3 = this.E;
                        com.facebook.appevents.c.W(swiggyTextView3, null, swiggyTextView3.getResources().getString(in.swiggy.android.viewutils.h.accessibility_role_button), null, Boolean.valueOf(z8), null);
                        this.F.setAlpha(f2);
                        SwiggyTextView swiggyTextView4 = this.F;
                        com.facebook.appevents.c.W(swiggyTextView4, null, swiggyTextView4.getResources().getString(in.swiggy.android.viewutils.h.accessibility_role_button), null, Boolean.valueOf(z8), null);
                    }
                    if ((j3 & j5) != 0) {
                        com.facebook.appevents.c.z0(this.H, z4);
                    }
                    if ((j3 & 2082) != 0) {
                        this.I.setRadius(i2);
                    }
                    if ((j3 & 2066) != 0) {
                        com.bumptech.glide.d.y0(this.J, str4);
                    }
                    if ((j3 & 2114) != 0) {
                        in.swiggy.android.discovery.b.I(this.J, z7);
                    }
                    if ((j3 & 3074) != 0) {
                        this.L.setError(str);
                        SwiggyTextInputLayout swiggyTextInputLayout = this.L;
                        swiggyTextInputLayout.getClass();
                        swiggyTextInputLayout.setErrorEnabled(z9);
                    }
                    this.N.h();
                }
                j7 = j2;
                j8 = j7 & 2562;
                if (j8 != 0) {
                    if (fVar != null) {
                        observableBoolean = fVar.P;
                    } else {
                        observableBoolean = null;
                    }
                    R(9, observableBoolean);
                    if (observableBoolean != null) {
                        z15 = observableBoolean.b;
                    } else {
                        z15 = false;
                    }
                    if (j8 != 0) {
                        if (z15) {
                            j10 = 8192;
                        } else {
                            j10 = 4096;
                        }
                        j7 |= j10;
                    }
                    if (z15) {
                        f4 = 0.3f;
                    } else {
                        f4 = 1.0f;
                    }
                    z14 = z15;
                    long j14 = j7;
                    f3 = f4;
                    j9 = j14;
                } else {
                    j9 = j7;
                    z14 = false;
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j9 & 3074) != 0) {
                    if (fVar != null) {
                        observableField = fVar.T;
                    } else {
                        observableField = null;
                    }
                    long j15 = j9;
                    R(10, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        zIsEmpty = str.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    boolean z17 = z13;
                    z9 = !zIsEmpty;
                    z2 = z11;
                    z7 = zG;
                    bVar = bVar2;
                    qVar = qVar2;
                    z5 = z10;
                    str2 = str6;
                    z4 = z17;
                    z3 = zBooleanValue;
                    mVar = mVar2;
                    i2 = i3;
                    str4 = str7;
                    z6 = z12;
                    z8 = z14;
                    str3 = str5;
                    f2 = f3;
                    j3 = j15;
                } else {
                    long j16 = j9;
                    z2 = z11;
                    z3 = zBooleanValue;
                    str = null;
                    z7 = zG;
                    mVar = mVar2;
                    bVar = bVar2;
                    i2 = i3;
                    qVar = qVar2;
                    str4 = str7;
                    z6 = z12;
                    z5 = z10;
                    z8 = z14;
                    str2 = str6;
                    str3 = str5;
                    f2 = f3;
                    z4 = z13;
                    j3 = j16;
                }
                j6 = j3 & 2048;
                if (j6 != 0) {
                    map = (HashMap) in.swiggy.android.nux.login.g.f60611a.getF87262a();
                } else {
                    map = null;
                }
                if ((j3 & 2051) != 0) {
                    com.facebook.appevents.c.u0(this.w, z5);
                }
                if (j6 != 0) {
                    ConstraintLayout constraintLayout2 = this.x;
                    constraintLayout2.getClass();
                    constraintLayout2.animate().alpha(1.0f).translationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).setListener(new in.swiggy.android.nux.bindingadapter.b(constraintLayout2, 0)).start();
                    in.swiggy.android.discovery.b.I(this.z, z);
                    com.bumptech.glide.d.z0(this.z, null, this.O);
                    in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map, true, false, null, null, 0, 0, null, false, null);
                    com.facebook.appevents.c.Q(this.G, true);
                    SwiggyEditText swiggyEditText2 = this.J;
                    x0.o(swiggyEditText2, new androidx.viewpager.widget.e(swiggyEditText2.getResources().getString(in.swiggy.android.nux_kit.c.sign_in_phone_number_hint), 8));
                    com.bumptech.glide.d.z0(this.J, null, this.P);
                    com.facebook.appevents.c.Q(this.K, true);
                }
                if ((j3 & 2058) != 0) {
                    com.bumptech.glide.d.y0(this.z, str2);
                }
                if ((j3 & 2050) != 0) {
                    this.A.setEnabled(z3);
                    com.facebook.appevents.c.z0(this.E, z6);
                    SwiggyTextView swiggyTextView5 = this.E;
                    swiggyTextView5.getClass();
                    int i6 = 6;
                    com.google.common.util.concurrent.c.B(1000, swiggyTextView5, new in.swiggy.android.nux.loginsignup.ui.otp.a(mVar, i6));
                    com.facebook.appevents.c.z0(this.F, z2);
                    SwiggyTextView swiggyTextView6 = this.F;
                    swiggyTextView6.getClass();
                    com.google.common.util.concurrent.c.B(1000, swiggyTextView6, new in.swiggy.android.nux.loginsignup.ui.otp.a(mVar, i6));
                    this.N.Z(bVar);
                }
                if ((j3 & 2178) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0(this.B, qVar);
                }
                if ((j3 & 2054) != 0) {
                    com.bumptech.glide.d.y0(this.D, str3);
                }
                if ((j3 & j4) != 0) {
                    this.E.setAlpha(f2);
                    SwiggyTextView swiggyTextView7 = this.E;
                    com.facebook.appevents.c.W(swiggyTextView7, null, swiggyTextView7.getResources().getString(in.swiggy.android.viewutils.h.accessibility_role_button), null, Boolean.valueOf(z8), null);
                    this.F.setAlpha(f2);
                    SwiggyTextView swiggyTextView8 = this.F;
                    com.facebook.appevents.c.W(swiggyTextView8, null, swiggyTextView8.getResources().getString(in.swiggy.android.viewutils.h.accessibility_role_button), null, Boolean.valueOf(z8), null);
                }
                if ((j3 & j5) != 0) {
                    com.facebook.appevents.c.z0(this.H, z4);
                }
                if ((j3 & 2082) != 0) {
                    this.I.setRadius(i2);
                }
                if ((j3 & 2066) != 0) {
                    com.bumptech.glide.d.y0(this.J, str4);
                }
                if ((j3 & 2114) != 0) {
                    in.swiggy.android.discovery.b.I(this.J, z7);
                }
                if ((j3 & 3074) != 0) {
                    this.L.setError(str);
                    SwiggyTextInputLayout swiggyTextInputLayout2 = this.L;
                    swiggyTextInputLayout2.getClass();
                    swiggyTextInputLayout2.setErrorEnabled(z9);
                }
                this.N.h();
            }
            z = true;
            if ((j2 & 2058) == 0) {
                str6 = null;
            } else {
                if (fVar != null) {
                    observableField4 = fVar.g1;
                } else {
                    observableField4 = null;
                }
                R(3, observableField4);
                if (observableField4 != null) {
                    str6 = (String) observableField4.e();
                } else {
                    str6 = null;
                }
            }
            if ((j2 & 2066) == 0) {
                str7 = null;
            } else {
                if (fVar != null) {
                    observableField3 = fVar.S;
                } else {
                    observableField3 = null;
                }
                R(4, observableField3);
                if (observableField3 != null) {
                    str7 = (String) observableField3.e();
                } else {
                    str7 = null;
                }
            }
            if ((j2 & 2082) == 0) {
                i3 = 0;
            } else {
                if (fVar != null) {
                    observableInt = fVar.Y1;
                } else {
                    observableInt = null;
                }
                R(5, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & 2114) != 0) {
                if (fVar != null) {
                    observableField2 = fVar.U;
                } else {
                    observableField2 = null;
                }
                R(6, observableField2);
                if (observableField2 != null) {
                    bool = (Boolean) observableField2.e();
                } else {
                    bool = null;
                }
                zG = androidx.databinding.z.G(bool);
            } else {
                zG = false;
            }
            if ((j2 & 2178) != 0) {
                if (fVar != null) {
                    qVar2 = fVar.p1;
                } else {
                    qVar2 = null;
                }
                T(7, qVar2);
            } else {
                qVar2 = null;
            }
            if ((j2 & j5) != 0) {
                if (fVar != null) {
                    observableBoolean2 = fVar.X;
                } else {
                    observableBoolean2 = null;
                }
                j7 = j2;
                R(8, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                j8 = j7 & 2562;
                if (j8 != 0) {
                    if (fVar != null) {
                        observableBoolean = fVar.P;
                    } else {
                        observableBoolean = null;
                    }
                    R(9, observableBoolean);
                    if (observableBoolean != null) {
                        z15 = observableBoolean.b;
                    } else {
                        z15 = false;
                    }
                    if (j8 != 0) {
                        if (z15) {
                            j10 = 8192;
                        } else {
                            j10 = 4096;
                        }
                        j7 |= j10;
                    }
                    if (z15) {
                        f4 = 0.3f;
                    } else {
                        f4 = 1.0f;
                    }
                    z14 = z15;
                    long j17 = j7;
                    f3 = f4;
                    j9 = j17;
                } else {
                    j9 = j7;
                    z14 = false;
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j9 & 3074) != 0) {
                    if (fVar != null) {
                        observableField = fVar.T;
                    } else {
                        observableField = null;
                    }
                    long j18 = j9;
                    R(10, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        zIsEmpty = str.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    boolean z18 = z13;
                    z9 = !zIsEmpty;
                    z2 = z11;
                    z7 = zG;
                    bVar = bVar2;
                    qVar = qVar2;
                    z5 = z10;
                    str2 = str6;
                    z4 = z18;
                    z3 = zBooleanValue;
                    mVar = mVar2;
                    i2 = i3;
                    str4 = str7;
                    z6 = z12;
                    z8 = z14;
                    str3 = str5;
                    f2 = f3;
                    j3 = j18;
                } else {
                    long j19 = j9;
                    z2 = z11;
                    z3 = zBooleanValue;
                    str = null;
                    z7 = zG;
                    mVar = mVar2;
                    bVar = bVar2;
                    i2 = i3;
                    qVar = qVar2;
                    str4 = str7;
                    z6 = z12;
                    z5 = z10;
                    z8 = z14;
                    str2 = str6;
                    str3 = str5;
                    f2 = f3;
                    z4 = z13;
                    j3 = j19;
                }
                j6 = j3 & 2048;
                if (j6 != 0) {
                    map = (HashMap) in.swiggy.android.nux.login.g.f60611a.getF87262a();
                } else {
                    map = null;
                }
                if ((j3 & 2051) != 0) {
                    com.facebook.appevents.c.u0(this.w, z5);
                }
                if (j6 != 0) {
                    ConstraintLayout constraintLayout3 = this.x;
                    constraintLayout3.getClass();
                    constraintLayout3.animate().alpha(1.0f).translationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).setListener(new in.swiggy.android.nux.bindingadapter.b(constraintLayout3, 0)).start();
                    in.swiggy.android.discovery.b.I(this.z, z);
                    com.bumptech.glide.d.z0(this.z, null, this.O);
                    in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map, true, false, null, null, 0, 0, null, false, null);
                    com.facebook.appevents.c.Q(this.G, true);
                    SwiggyEditText swiggyEditText3 = this.J;
                    x0.o(swiggyEditText3, new androidx.viewpager.widget.e(swiggyEditText3.getResources().getString(in.swiggy.android.nux_kit.c.sign_in_phone_number_hint), 8));
                    com.bumptech.glide.d.z0(this.J, null, this.P);
                    com.facebook.appevents.c.Q(this.K, true);
                }
                if ((j3 & 2058) != 0) {
                    com.bumptech.glide.d.y0(this.z, str2);
                }
                if ((j3 & 2050) != 0) {
                    this.A.setEnabled(z3);
                    com.facebook.appevents.c.z0(this.E, z6);
                    SwiggyTextView swiggyTextView9 = this.E;
                    swiggyTextView9.getClass();
                    int i7 = 6;
                    com.google.common.util.concurrent.c.B(1000, swiggyTextView9, new in.swiggy.android.nux.loginsignup.ui.otp.a(mVar, i7));
                    com.facebook.appevents.c.z0(this.F, z2);
                    SwiggyTextView swiggyTextView10 = this.F;
                    swiggyTextView10.getClass();
                    com.google.common.util.concurrent.c.B(1000, swiggyTextView10, new in.swiggy.android.nux.loginsignup.ui.otp.a(mVar, i7));
                    this.N.Z(bVar);
                }
                if ((j3 & 2178) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0(this.B, qVar);
                }
                if ((j3 & 2054) != 0) {
                    com.bumptech.glide.d.y0(this.D, str3);
                }
                if ((j3 & j4) != 0) {
                    this.E.setAlpha(f2);
                    SwiggyTextView swiggyTextView11 = this.E;
                    com.facebook.appevents.c.W(swiggyTextView11, null, swiggyTextView11.getResources().getString(in.swiggy.android.viewutils.h.accessibility_role_button), null, Boolean.valueOf(z8), null);
                    this.F.setAlpha(f2);
                    SwiggyTextView swiggyTextView12 = this.F;
                    com.facebook.appevents.c.W(swiggyTextView12, null, swiggyTextView12.getResources().getString(in.swiggy.android.viewutils.h.accessibility_role_button), null, Boolean.valueOf(z8), null);
                }
                if ((j3 & j5) != 0) {
                    com.facebook.appevents.c.z0(this.H, z4);
                }
                if ((j3 & 2082) != 0) {
                    this.I.setRadius(i2);
                }
                if ((j3 & 2066) != 0) {
                    com.bumptech.glide.d.y0(this.J, str4);
                }
                if ((j3 & 2114) != 0) {
                    in.swiggy.android.discovery.b.I(this.J, z7);
                }
                if ((j3 & 3074) != 0) {
                    this.L.setError(str);
                    SwiggyTextInputLayout swiggyTextInputLayout3 = this.L;
                    swiggyTextInputLayout3.getClass();
                    swiggyTextInputLayout3.setErrorEnabled(z9);
                }
                this.N.h();
            }
            j7 = j2;
            j8 = j7 & 2562;
            if (j8 != 0) {
                if (fVar != null) {
                    observableBoolean = fVar.P;
                } else {
                    observableBoolean = null;
                }
                R(9, observableBoolean);
                if (observableBoolean != null) {
                    z15 = observableBoolean.b;
                } else {
                    z15 = false;
                }
                if (j8 != 0) {
                    if (z15) {
                        j10 = 8192;
                    } else {
                        j10 = 4096;
                    }
                    j7 |= j10;
                }
                if (z15) {
                    f4 = 0.3f;
                } else {
                    f4 = 1.0f;
                }
                z14 = z15;
                long j110 = j7;
                f3 = f4;
                j9 = j110;
            } else {
                j9 = j7;
                z14 = false;
                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j9 & 3074) != 0) {
                if (fVar != null) {
                    observableField = fVar.T;
                } else {
                    observableField = null;
                }
                long j111 = j9;
                R(10, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
                if (str != null) {
                    zIsEmpty = str.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                boolean z19 = z13;
                z9 = !zIsEmpty;
                z2 = z11;
                z7 = zG;
                bVar = bVar2;
                qVar = qVar2;
                z5 = z10;
                str2 = str6;
                z4 = z19;
                z3 = zBooleanValue;
                mVar = mVar2;
                i2 = i3;
                str4 = str7;
                z6 = z12;
                z8 = z14;
                str3 = str5;
                f2 = f3;
                j3 = j111;
            } else {
                long j112 = j9;
                z2 = z11;
                z3 = zBooleanValue;
                str = null;
                z7 = zG;
                mVar = mVar2;
                bVar = bVar2;
                i2 = i3;
                qVar = qVar2;
                str4 = str7;
                z6 = z12;
                z5 = z10;
                z8 = z14;
                str2 = str6;
                str3 = str5;
                f2 = f3;
                z4 = z13;
                j3 = j112;
            }
            j6 = j3 & 2048;
            if (j6 != 0) {
                map = (HashMap) in.swiggy.android.nux.login.g.f60611a.getF87262a();
            } else {
                map = null;
            }
            if ((j3 & 2051) != 0) {
                com.facebook.appevents.c.u0(this.w, z5);
            }
            if (j6 != 0) {
                ConstraintLayout constraintLayout4 = this.x;
                constraintLayout4.getClass();
                constraintLayout4.animate().alpha(1.0f).translationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).setListener(new in.swiggy.android.nux.bindingadapter.b(constraintLayout4, 0)).start();
                in.swiggy.android.discovery.b.I(this.z, z);
                com.bumptech.glide.d.z0(this.z, null, this.O);
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map, true, false, null, null, 0, 0, null, false, null);
                com.facebook.appevents.c.Q(this.G, true);
                SwiggyEditText swiggyEditText4 = this.J;
                x0.o(swiggyEditText4, new androidx.viewpager.widget.e(swiggyEditText4.getResources().getString(in.swiggy.android.nux_kit.c.sign_in_phone_number_hint), 8));
                com.bumptech.glide.d.z0(this.J, null, this.P);
                com.facebook.appevents.c.Q(this.K, true);
            }
            if ((j3 & 2058) != 0) {
                com.bumptech.glide.d.y0(this.z, str2);
            }
            if ((j3 & 2050) != 0) {
                this.A.setEnabled(z3);
                com.facebook.appevents.c.z0(this.E, z6);
                SwiggyTextView swiggyTextView13 = this.E;
                swiggyTextView13.getClass();
                int i8 = 6;
                com.google.common.util.concurrent.c.B(1000, swiggyTextView13, new in.swiggy.android.nux.loginsignup.ui.otp.a(mVar, i8));
                com.facebook.appevents.c.z0(this.F, z2);
                SwiggyTextView swiggyTextView14 = this.F;
                swiggyTextView14.getClass();
                com.google.common.util.concurrent.c.B(1000, swiggyTextView14, new in.swiggy.android.nux.loginsignup.ui.otp.a(mVar, i8));
                this.N.Z(bVar);
            }
            if ((j3 & 2178) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.B, qVar);
            }
            if ((j3 & 2054) != 0) {
                com.bumptech.glide.d.y0(this.D, str3);
            }
            if ((j3 & j4) != 0) {
                this.E.setAlpha(f2);
                SwiggyTextView swiggyTextView15 = this.E;
                com.facebook.appevents.c.W(swiggyTextView15, null, swiggyTextView15.getResources().getString(in.swiggy.android.viewutils.h.accessibility_role_button), null, Boolean.valueOf(z8), null);
                this.F.setAlpha(f2);
                SwiggyTextView swiggyTextView16 = this.F;
                com.facebook.appevents.c.W(swiggyTextView16, null, swiggyTextView16.getResources().getString(in.swiggy.android.viewutils.h.accessibility_role_button), null, Boolean.valueOf(z8), null);
            }
            if ((j3 & j5) != 0) {
                com.facebook.appevents.c.z0(this.H, z4);
            }
            if ((j3 & 2082) != 0) {
                this.I.setRadius(i2);
            }
            if ((j3 & 2066) != 0) {
                com.bumptech.glide.d.y0(this.J, str4);
            }
            if ((j3 & 2114) != 0) {
                in.swiggy.android.discovery.b.I(this.J, z7);
            }
            if ((j3 & 3074) != 0) {
                this.L.setError(str);
                SwiggyTextInputLayout swiggyTextInputLayout4 = this.L;
                swiggyTextInputLayout4.getClass();
                swiggyTextInputLayout4.setErrorEnabled(z9);
            }
            this.N.h();
        }
        j3 = j2;
        j4 = 2562;
        j5 = 2306;
        z = true;
        str = null;
        z2 = false;
        z3 = false;
        z4 = false;
        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        str2 = null;
        str3 = null;
        z5 = false;
        z6 = false;
        qVar = null;
        str4 = null;
        bVar = null;
        i2 = 0;
        z7 = false;
        mVar = null;
        z8 = false;
        z9 = false;
        j6 = j3 & 2048;
        if (j6 != 0) {
            map = (HashMap) in.swiggy.android.nux.login.g.f60611a.getF87262a();
        } else {
            map = null;
        }
        if ((j3 & 2051) != 0) {
            com.facebook.appevents.c.u0(this.w, z5);
        }
        if (j6 != 0) {
            ConstraintLayout constraintLayout5 = this.x;
            constraintLayout5.getClass();
            constraintLayout5.animate().alpha(1.0f).translationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).setListener(new in.swiggy.android.nux.bindingadapter.b(constraintLayout5, 0)).start();
            in.swiggy.android.discovery.b.I(this.z, z);
            com.bumptech.glide.d.z0(this.z, null, this.O);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map, true, false, null, null, 0, 0, null, false, null);
            com.facebook.appevents.c.Q(this.G, true);
            SwiggyEditText swiggyEditText5 = this.J;
            x0.o(swiggyEditText5, new androidx.viewpager.widget.e(swiggyEditText5.getResources().getString(in.swiggy.android.nux_kit.c.sign_in_phone_number_hint), 8));
            com.bumptech.glide.d.z0(this.J, null, this.P);
            com.facebook.appevents.c.Q(this.K, true);
        }
        if ((j3 & 2058) != 0) {
            com.bumptech.glide.d.y0(this.z, str2);
        }
        if ((j3 & 2050) != 0) {
            this.A.setEnabled(z3);
            com.facebook.appevents.c.z0(this.E, z6);
            SwiggyTextView swiggyTextView17 = this.E;
            swiggyTextView17.getClass();
            int i9 = 6;
            com.google.common.util.concurrent.c.B(1000, swiggyTextView17, new in.swiggy.android.nux.loginsignup.ui.otp.a(mVar, i9));
            com.facebook.appevents.c.z0(this.F, z2);
            SwiggyTextView swiggyTextView18 = this.F;
            swiggyTextView18.getClass();
            com.google.common.util.concurrent.c.B(1000, swiggyTextView18, new in.swiggy.android.nux.loginsignup.ui.otp.a(mVar, i9));
            this.N.Z(bVar);
        }
        if ((j3 & 2178) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.B, qVar);
        }
        if ((j3 & 2054) != 0) {
            com.bumptech.glide.d.y0(this.D, str3);
        }
        if ((j3 & j4) != 0) {
            this.E.setAlpha(f2);
            SwiggyTextView swiggyTextView19 = this.E;
            com.facebook.appevents.c.W(swiggyTextView19, null, swiggyTextView19.getResources().getString(in.swiggy.android.viewutils.h.accessibility_role_button), null, Boolean.valueOf(z8), null);
            this.F.setAlpha(f2);
            SwiggyTextView swiggyTextView110 = this.F;
            com.facebook.appevents.c.W(swiggyTextView110, null, swiggyTextView110.getResources().getString(in.swiggy.android.viewutils.h.accessibility_role_button), null, Boolean.valueOf(z8), null);
        }
        if ((j3 & j5) != 0) {
            com.facebook.appevents.c.z0(this.H, z4);
        }
        if ((j3 & 2082) != 0) {
            this.I.setRadius(i2);
        }
        if ((j3 & 2066) != 0) {
            com.bumptech.glide.d.y0(this.J, str4);
        }
        if ((j3 & 2114) != 0) {
            in.swiggy.android.discovery.b.I(this.J, z7);
        }
        if ((j3 & 3074) != 0) {
            this.L.setError(str);
            SwiggyTextInputLayout swiggyTextInputLayout5 = this.L;
            swiggyTextInputLayout5.getClass();
            swiggyTextInputLayout5.setErrorEnabled(z9);
        }
        this.N.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.Q != 0) {
                    return true;
                }
                return this.N.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.Q = 2048L;
        }
        this.N.t();
        C();
    }
}
