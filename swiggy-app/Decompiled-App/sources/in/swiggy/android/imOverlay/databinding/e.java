package in.swiggy.android.imOverlay.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.o;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.imCart.crouton.l;
import in.swiggy.android.imCart.n0;
import in.swiggy.android.imOverlay.viewmodels.MiniMxnFragmentViewModel;
import in.swiggy.android.network.interceptors.v;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends z {
    public static final androidx.work.impl.model.z G;
    public static final SparseIntArray H;
    public final androidx.compose.runtime.internal.b A;
    public final in.swiggy.android.imCart.databinding.d B;
    public final androidx.compose.runtime.internal.b C;
    public final DlsTextView D;
    public MiniMxnFragmentViewModel E;
    public long F;
    public final androidx.compose.runtime.internal.b w;
    public final androidx.compose.runtime.internal.b x;
    public final AppCompatImageView y;
    public final RecyclerView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(10);
        G = zVar;
        zVar.Q(0, new String[]{"instamart_cart_offer_toast_layout"}, new int[]{8}, new int[]{n0.instamart_cart_offer_toast_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imOverlay.e.sticky_header, 3);
        sparseIntArray.put(in.swiggy.android.imOverlay.e.shimmer_layout_stub, 5);
        sparseIntArray.put(in.swiggy.android.imOverlay.e.crouton_view_stub, 6);
        sparseIntArray.put(in.swiggy.android.imOverlay.e.error_layout_stub, 7);
        sparseIntArray.put(in.swiggy.android.imOverlay.e.toast_barrier, 9);
    }

    public e(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 10, G, H);
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[6]);
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[7]);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        RecyclerView recyclerView = (RecyclerView) objArrX[4];
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[5]);
        in.swiggy.android.imCart.databinding.d dVar = (in.swiggy.android.imCart.databinding.d) objArrX[8];
        androidx.compose.runtime.internal.b bVar4 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        super(8, view, gVar);
        this.w = bVar;
        this.x = bVar2;
        this.y = appCompatImageView;
        this.z = recyclerView;
        this.A = bVar3;
        this.B = dVar;
        this.C = bVar4;
        this.D = dlsTextView;
        this.F = -1L;
        bVar.f6555e = this;
        bVar2.f6555e = this;
        appCompatImageView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        recyclerView.setTag(null);
        bVar3.f6555e = this;
        if (dVar != null) {
            dVar.f10148k = this;
        }
        bVar4.f6555e = this;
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
                    this.F |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 128;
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
        this.E = (MiniMxnFragmentViewModel) obj;
        synchronized (this) {
            this.F |= 256;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x019f  */
    /* JADX WARN: Code duplicated, block: B:102:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:108:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:109:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:112:0x01c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:118:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:125:0x01f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:128:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:130:0x0207  */
    /* JADX WARN: Code duplicated, block: B:135:0x0224  */
    /* JADX WARN: Code duplicated, block: B:138:0x0230 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x0232  */
    /* JADX WARN: Code duplicated, block: B:142:0x0242  */
    /* JADX WARN: Code duplicated, block: B:144:0x026c  */
    /* JADX WARN: Code duplicated, block: B:145:0x028b  */
    /* JADX WARN: Code duplicated, block: B:146:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:54:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0104  */
    /* JADX WARN: Code duplicated, block: B:57:0x0109  */
    /* JADX WARN: Code duplicated, block: B:58:0x010d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0117  */
    /* JADX WARN: Code duplicated, block: B:63:0x011c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0124 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0126  */
    /* JADX WARN: Code duplicated, block: B:69:0x012e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0135  */
    /* JADX WARN: Code duplicated, block: B:74:0x0140 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0142  */
    /* JADX WARN: Code duplicated, block: B:77:0x014b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0154  */
    /* JADX WARN: Code duplicated, block: B:81:0x015b  */
    /* JADX WARN: Code duplicated, block: B:83:0x015f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0164  */
    /* JADX WARN: Code duplicated, block: B:87:0x0169 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x016b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0175  */
    /* JADX WARN: Code duplicated, block: B:92:0x0179  */
    /* JADX WARN: Code duplicated, block: B:95:0x0185 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0187  */
    /* JADX WARN: Code duplicated, block: B:98:0x0195  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        TextStyleV2 textStyleV2;
        in.swiggy.android.imOverlay.multivariant.viewmodel.e eVar;
        in.swiggy.android.dls.imageloading.g gVar;
        in.swiggy.android.dls.imageloading.h hVar;
        in.swiggy.android.viewmodelfactoryutils.d dVarC;
        String str;
        in.swiggy.android.mvvm.base.a aVarD;
        TextColor textColor;
        l lVar;
        q qVarK;
        ObservableBoolean observableBooleanF;
        ObservableBoolean observableBooleanI;
        HashMap map;
        String str2;
        in.swiggy.android.imOverlay.multivariant.viewmodel.c cVar;
        int iH;
        int iG;
        boolean z;
        int i2;
        boolean zBooleanValue;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        q qVar;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        HashMap map2;
        in.swiggy.android.imOverlay.multivariant.viewmodel.e eVarT3;
        long j8;
        long j9;
        long j10;
        boolean z18;
        long j11;
        String str3;
        ObservableField observableFieldA;
        long j12;
        boolean zIsEmpty;
        long j13;
        long j14;
        boolean z19;
        ObservableField observableFieldC;
        long j15;
        boolean zIsEmpty2;
        long j16;
        ObservableBoolean observableBoolean;
        long j17;
        in.swiggy.android.viewmodelfactoryutils.error.j jVar;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        MiniMxnFragmentViewModel miniMxnFragmentViewModel = this.E;
        in.swiggy.android.instamart_overlay_kit.minimxn.b bVarS3 = null;
        bVarS3 = null;
        if ((895 & j2) != 0) {
            if ((j2 & 784) == 0 || miniMxnFragmentViewModel == null) {
                gVar = null;
                hVar = null;
            } else {
                gVar = (in.swiggy.android.dls.imageloading.g) miniMxnFragmentViewModel.B.getF87262a();
                hVar = (in.swiggy.android.dls.imageloading.h) miniMxnFragmentViewModel.G.getF87262a();
            }
            long j18 = j2 & 836;
            j3 = 832;
            if (j18 != 0) {
                zBooleanValue = miniMxnFragmentViewModel != null ? ((Boolean) miniMxnFragmentViewModel.C.getF87262a()).booleanValue() : false;
                if (j18 != 0) {
                    j2 |= zBooleanValue ? 33554432L : 16777216L;
                }
            } else {
                zBooleanValue = false;
            }
            if ((j2 & 768) != 0) {
                if (miniMxnFragmentViewModel != null) {
                    textStyleV2 = (TextStyleV2) miniMxnFragmentViewModel.D.getF87262a();
                    j4 = 4096;
                    jVar = (in.swiggy.android.viewmodelfactoryutils.error.j) miniMxnFragmentViewModel.M.getF87262a();
                    map2 = (HashMap) miniMxnFragmentViewModel.A.getF87262a();
                    j5 = 8192;
                    textColor = (TextColor) miniMxnFragmentViewModel.E.getF87262a();
                    lVar = (l) miniMxnFragmentViewModel.H.getF87262a();
                    i2 = in.swiggy.android.viewmodelfactoryutils.j.home_error_instamart_layout;
                    eVarT3 = miniMxnFragmentViewModel.T3();
                } else {
                    j4 = 4096;
                    j5 = 8192;
                    textStyleV2 = null;
                    jVar = null;
                    map2 = null;
                    textColor = null;
                    lVar = null;
                    eVarT3 = null;
                    i2 = 0;
                }
                dVarC = jVar != null ? jVar.c() : null;
            } else {
                j4 = 4096;
                j5 = 8192;
                textStyleV2 = null;
                dVarC = null;
                map2 = null;
                textColor = null;
                lVar = null;
                eVarT3 = null;
                i2 = 0;
            }
            if ((j2 & 776) != 0) {
                j6 = 769;
                ObservableField observableField = miniMxnFragmentViewModel != null ? miniMxnFragmentViewModel.u : null;
                R(3, observableField);
                if (observableField != null) {
                    cVar = (in.swiggy.android.imOverlay.multivariant.viewmodel.c) observableField.e();
                }
                j8 = j2 & 868;
                if (j8 != 0) {
                    if (miniMxnFragmentViewModel != null) {
                        observableBoolean = miniMxnFragmentViewModel.t;
                    } else {
                        observableBoolean = null;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                    if (j8 != 0) {
                        if (z) {
                            j17 = 131072;
                        } else {
                            j17 = 65536;
                        }
                        j2 |= j17;
                    }
                } else {
                    z = false;
                }
                if ((855 & j2) != 0) {
                    if (miniMxnFragmentViewModel != null) {
                        bVarS3 = miniMxnFragmentViewModel.S3();
                    } else {
                        bVarS3 = null;
                    }
                    if ((j2 & j6) != 0) {
                        if (bVarS3 != null) {
                            qVarK = bVarS3.k();
                        } else {
                            qVarK = null;
                        }
                        T(0, qVarK);
                    } else {
                        qVarK = null;
                    }
                    j9 = j2 & 838;
                    if (j9 != 0) {
                        if (bVarS3 != null) {
                            observableFieldC = bVarS3.c();
                        } else {
                            observableFieldC = null;
                        }
                        j15 = j2;
                        R(1, observableFieldC);
                        if (observableFieldC != null) {
                            str2 = (String) observableFieldC.e();
                        } else {
                            str2 = null;
                        }
                        if (str2 != null) {
                            zIsEmpty2 = str2.isEmpty();
                        } else {
                            zIsEmpty2 = false;
                        }
                        boolean z20 = !zIsEmpty2;
                        if (j9 != 0) {
                            if (zIsEmpty2) {
                                j16 = 4194304;
                            } else {
                                j16 = 8388608;
                            }
                            j15 |= j16;
                        }
                        z3 = z20;
                        j2 = j15;
                    } else {
                        str2 = null;
                        z3 = false;
                    }
                    j10 = j2 & 836;
                    if (j10 != 0) {
                        if (bVarS3 != null) {
                            observableBooleanI = bVarS3.i();
                        } else {
                            observableBooleanI = null;
                        }
                        j14 = j2;
                        R(2, observableBooleanI);
                        if (observableBooleanI != null) {
                            z19 = observableBooleanI.b;
                        } else {
                            z19 = false;
                        }
                        boolean z21 = !z19;
                        if (j10 != 0) {
                            if (z19) {
                                j14 |= j4;
                            } else {
                                j14 |= j5;
                            }
                        }
                        z18 = z19;
                        long j19 = j14;
                        z5 = z21;
                        j2 = j19;
                    } else {
                        str2 = str2;
                        observableBooleanI = null;
                        z18 = false;
                        z5 = false;
                    }
                    j11 = j2 & 852;
                    if (j11 != 0) {
                        if (bVarS3 != null) {
                            observableFieldA = bVarS3.a();
                        } else {
                            observableFieldA = null;
                        }
                        j12 = j2;
                        R(4, observableFieldA);
                        if (observableFieldA != null) {
                            str3 = (String) observableFieldA.e();
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            zIsEmpty = str3.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        boolean z22 = !zIsEmpty;
                        if (j11 != 0) {
                            if (zIsEmpty) {
                                j13 = 67108864;
                            } else {
                                j13 = 134217728;
                            }
                            j12 |= j13;
                        }
                        z6 = z22;
                        j2 = j12;
                    } else {
                        observableBooleanI = observableBooleanI;
                        str3 = null;
                        z6 = false;
                    }
                    if ((j2 & 768) != 0 || bVarS3 == null) {
                        aVarD = null;
                        iG = 0;
                        iH = 0;
                    } else {
                        iG = bVarS3.g();
                        aVarD = bVarS3.d();
                        iH = bVarS3.h();
                    }
                    if ((j2 & 832) != 0) {
                        String str4 = str3;
                        long j20 = j2;
                        observableBooleanF = bVarS3 != null ? bVarS3.f() : null;
                        R(6, observableBooleanF);
                        if (observableBooleanF != null) {
                            eVar = eVarT3;
                            z2 = observableBooleanF.b;
                        } else {
                            eVar = eVarT3;
                            z2 = false;
                        }
                        map = map2;
                        z4 = z18;
                        str = str4;
                        j7 = j20;
                    } else {
                        String str5 = str3;
                        long j21 = j2;
                        cVar = cVar;
                        textStyleV2 = textStyleV2;
                        str2 = str2;
                        iG = iG;
                        iH = iH;
                        gVar = gVar;
                        hVar = hVar;
                        i2 = i2;
                        eVar = eVarT3;
                        z6 = z6;
                        z2 = false;
                        observableBooleanF = null;
                        z5 = z5;
                        bVarS3 = bVarS3;
                        z4 = z18;
                        j7 = j21;
                        lVar = lVar;
                        textColor = textColor;
                        aVarD = aVarD;
                        map = map2;
                        str = str5;
                    }
                } else {
                    miniMxnFragmentViewModel = miniMxnFragmentViewModel;
                    j7 = j2;
                    cVar = cVar;
                    textStyleV2 = textStyleV2;
                    map = map2;
                    lVar = lVar;
                    str = null;
                    qVarK = null;
                    observableBooleanI = null;
                    str2 = null;
                    iH = 0;
                    iG = 0;
                    z3 = false;
                    z4 = false;
                    z5 = false;
                    z6 = false;
                    gVar = gVar;
                    hVar = hVar;
                    textColor = textColor;
                    aVarD = null;
                    i2 = i2;
                    eVar = eVarT3;
                    z2 = false;
                    observableBooleanF = null;
                }
            } else {
                j6 = 769;
            }
            cVar = null;
            j8 = j2 & 868;
            if (j8 != 0) {
                if (miniMxnFragmentViewModel != null) {
                    observableBoolean = miniMxnFragmentViewModel.t;
                } else {
                    observableBoolean = null;
                }
                R(5, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
                if (j8 != 0) {
                    if (z) {
                        j17 = 131072;
                    } else {
                        j17 = 65536;
                    }
                    j2 |= j17;
                }
            } else {
                z = false;
            }
            if ((855 & j2) != 0) {
                if (miniMxnFragmentViewModel != null) {
                    bVarS3 = miniMxnFragmentViewModel.S3();
                } else {
                    bVarS3 = null;
                }
                if ((j2 & j6) != 0) {
                    if (bVarS3 != null) {
                        qVarK = bVarS3.k();
                    } else {
                        qVarK = null;
                    }
                    T(0, qVarK);
                } else {
                    qVarK = null;
                }
                j9 = j2 & 838;
                if (j9 != 0) {
                    if (bVarS3 != null) {
                        observableFieldC = bVarS3.c();
                    } else {
                        observableFieldC = null;
                    }
                    j15 = j2;
                    R(1, observableFieldC);
                    if (observableFieldC != null) {
                        str2 = (String) observableFieldC.e();
                    } else {
                        str2 = null;
                    }
                    if (str2 != null) {
                        zIsEmpty2 = str2.isEmpty();
                    } else {
                        zIsEmpty2 = false;
                    }
                    boolean z23 = !zIsEmpty2;
                    if (j9 != 0) {
                        if (zIsEmpty2) {
                            j16 = 8388608;
                        } else {
                            j16 = 4194304;
                        }
                        j15 |= j16;
                    }
                    z3 = z23;
                    j2 = j15;
                } else {
                    str2 = null;
                    z3 = false;
                }
                j10 = j2 & 836;
                if (j10 != 0) {
                    if (bVarS3 != null) {
                        observableBooleanI = bVarS3.i();
                    } else {
                        observableBooleanI = null;
                    }
                    j14 = j2;
                    R(2, observableBooleanI);
                    if (observableBooleanI != null) {
                        z19 = observableBooleanI.b;
                    } else {
                        z19 = false;
                    }
                    boolean z24 = !z19;
                    if (j10 != 0) {
                        if (z19) {
                            j14 |= j5;
                        } else {
                            j14 |= j4;
                        }
                    }
                    z18 = z19;
                    long j110 = j14;
                    z5 = z24;
                    j2 = j110;
                } else {
                    str2 = str2;
                    observableBooleanI = null;
                    z18 = false;
                    z5 = false;
                }
                j11 = j2 & 852;
                if (j11 != 0) {
                    if (bVarS3 != null) {
                        observableFieldA = bVarS3.a();
                    } else {
                        observableFieldA = null;
                    }
                    j12 = j2;
                    R(4, observableFieldA);
                    if (observableFieldA != null) {
                        str3 = (String) observableFieldA.e();
                    } else {
                        str3 = null;
                    }
                    if (str3 != null) {
                        zIsEmpty = str3.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    boolean z25 = !zIsEmpty;
                    if (j11 != 0) {
                        if (zIsEmpty) {
                            j13 = 134217728;
                        } else {
                            j13 = 67108864;
                        }
                        j12 |= j13;
                    }
                    z6 = z25;
                    j2 = j12;
                } else {
                    observableBooleanI = observableBooleanI;
                    str3 = null;
                    z6 = false;
                }
                if ((j2 & 768) != 0) {
                    aVarD = null;
                    iG = 0;
                    iH = 0;
                } else {
                    aVarD = null;
                    iG = 0;
                    iH = 0;
                }
                if ((j2 & 832) != 0) {
                    String str6 = str3;
                    long j22 = j2;
                    observableBooleanF = bVarS3 != null ? bVarS3.f() : null;
                    R(6, observableBooleanF);
                    if (observableBooleanF != null) {
                        eVar = eVarT3;
                        z2 = observableBooleanF.b;
                    } else {
                        eVar = eVarT3;
                        z2 = false;
                    }
                    map = map2;
                    z4 = z18;
                    str = str6;
                    j7 = j22;
                } else {
                    String str7 = str3;
                    long j23 = j2;
                    cVar = cVar;
                    textStyleV2 = textStyleV2;
                    str2 = str2;
                    iG = iG;
                    iH = iH;
                    gVar = gVar;
                    hVar = hVar;
                    i2 = i2;
                    eVar = eVarT3;
                    z6 = z6;
                    z2 = false;
                    observableBooleanF = null;
                    z5 = z5;
                    bVarS3 = bVarS3;
                    z4 = z18;
                    j7 = j23;
                    lVar = lVar;
                    textColor = textColor;
                    aVarD = aVarD;
                    map = map2;
                    str = str7;
                }
            } else {
                miniMxnFragmentViewModel = miniMxnFragmentViewModel;
                j7 = j2;
                cVar = cVar;
                textStyleV2 = textStyleV2;
                map = map2;
                lVar = lVar;
                str = null;
                qVarK = null;
                observableBooleanI = null;
                str2 = null;
                iH = 0;
                iG = 0;
                z3 = false;
                z4 = false;
                z5 = false;
                z6 = false;
                gVar = gVar;
                hVar = hVar;
                textColor = textColor;
                aVarD = null;
                i2 = i2;
                eVar = eVarT3;
                z2 = false;
                observableBooleanF = null;
            }
        } else {
            miniMxnFragmentViewModel = miniMxnFragmentViewModel;
            j3 = 832;
            j4 = 4096;
            j5 = 8192;
            j6 = 769;
            j7 = j2;
            textStyleV2 = null;
            eVar = null;
            gVar = null;
            hVar = null;
            dVarC = null;
            str = null;
            aVarD = null;
            textColor = null;
            lVar = null;
            qVarK = null;
            observableBooleanF = null;
            observableBooleanI = null;
            map = null;
            str2 = null;
            cVar = null;
            iH = 0;
            iG = 0;
            z = false;
            i2 = 0;
            zBooleanValue = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
        }
        if ((j7 & 176291840) != 0) {
            if (miniMxnFragmentViewModel != null) {
                bVarS3 = miniMxnFragmentViewModel.S3();
            }
            if (bVarS3 != null) {
                observableBooleanI = bVarS3.i();
            }
            z7 = z;
            qVar = qVarK;
            ObservableBoolean observableBoolean2 = observableBooleanI;
            R(2, observableBoolean2);
            if (observableBoolean2 != null) {
                z4 = observableBoolean2.b;
            }
            z5 = !z4;
            if ((j7 & 836) != 0) {
                j7 = !z4 ? j7 | j5 : j7 | j4;
            }
        } else {
            z7 = z;
            qVar = qVarK;
        }
        boolean z26 = z4;
        long j24 = j7 & 868;
        if (j24 != 0) {
            z8 = z7 ? z5 : false;
            if (j24 != 0) {
                j7 |= z8 ? 524288L : 262144L;
            }
        } else {
            z8 = false;
        }
        long j25 = j7 & 838;
        if (j25 != 0) {
            z9 = z3 ? z5 : false;
            if (j25 != 0) {
                j7 |= z9 ? 32768L : 16384L;
            }
        } else {
            z9 = false;
        }
        long j26 = j7 & 836;
        if (j26 != 0) {
            z10 = zBooleanValue ? z5 : false;
            if (j26 != 0) {
                j7 |= z10 ? 2048L : FileUtils.ONE_KB;
            }
        } else {
            z10 = false;
        }
        long j27 = j7 & 852;
        if (j27 != 0) {
            z11 = z6 ? z5 : false;
            if (j27 != 0) {
                j7 |= z11 ? 2097152L : FileUtils.ONE_MB;
            }
        } else {
            z11 = false;
        }
        if ((j7 & 2664448) != 0) {
            if (miniMxnFragmentViewModel != null) {
                bVarS3 = miniMxnFragmentViewModel.S3();
            }
            ObservableBoolean observableBooleanF2 = bVarS3 != null ? bVarS3.f() : observableBooleanF;
            R(6, observableBooleanF2);
            if (observableBooleanF2 != null) {
                z2 = observableBooleanF2.b;
            }
            z12 = !z2;
        } else {
            z12 = false;
        }
        boolean z27 = z2;
        long j28 = j7 & 836;
        if (j28 != 0) {
            z14 = z10 ? z12 : false;
            z13 = z5 ? z12 : false;
        } else {
            z13 = false;
            z14 = false;
        }
        long j29 = j7 & 838;
        if (j29 != 0) {
            z15 = z9 ? z12 : false;
        } else {
            z15 = false;
        }
        long j30 = j7 & 868;
        boolean z28 = (j30 == 0 || !z8) ? false : z12;
        long j31 = j7 & 852;
        if (j31 != 0) {
            if (!z11) {
                z12 = false;
            }
            z16 = z12;
        } else {
            z16 = false;
        }
        in.swiggy.android.dls.imageloading.h hVar2 = hVar;
        if ((j7 & 768) != 0) {
            if (!this.w.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, zBooleanValue);
            }
            if (this.w.m()) {
                ((z) this.w.b).N(225, eVar);
            }
            if (!this.x.m()) {
                ((ViewStub) this.x.f6552a).setLayoutResource(i2);
            }
            if (this.x.m()) {
                ((z) this.x.b).N(225, dVarC);
            }
            v.A(this.z, iH);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.z, map, true, false, null, null, 0, 0, null, false, null);
            if (!this.A.m()) {
                ((ViewStub) this.A.f6552a).setLayoutResource(iG);
            }
            if (this.A.m()) {
                ((z) this.A.b).N(225, aVarD);
            }
            this.B.a0(lVar);
            in.swiggy.android.commons.utils.c.X(this.D, textStyleV2);
            com.facebook.appevents.c.e0(this.D, textColor);
        }
        if (j28 != 0) {
            if (this.w.m()) {
                ((z) this.w.b).N(96, Boolean.valueOf(z14));
            }
            com.facebook.appevents.c.z0(this.z, z13);
        }
        if ((j7 & j3) != 0) {
            if (!this.x.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z27);
            }
            if (this.x.m()) {
                ((z) this.x.b).N(96, Boolean.valueOf(z27));
            }
        }
        if (j31 != 0) {
            com.facebook.appevents.c.z0(this.y, z16);
        }
        if ((j7 & 784) != 0) {
            o.B(this.y, str, hVar2, gVar);
        }
        if ((j7 & j6) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.z, qVar);
        }
        if ((j7 & 772) != 0) {
            if (this.A.m()) {
                z17 = z26;
            } else {
                z17 = z26;
                com.facebook.appevents.c.z0((ViewStub) this.A.f6552a, z17);
            }
            if (this.A.m()) {
                ((z) this.A.b).N(96, Boolean.valueOf(z17));
            }
        }
        if ((j7 & 512) != 0) {
            this.B.Z(Boolean.FALSE);
        }
        if ((j7 & 800) != 0 && !this.C.m()) {
            com.facebook.appevents.c.z0((ViewStub) this.C.f6552a, z7);
        }
        if ((j7 & 776) != 0 && this.C.m()) {
            ((z) this.C.b).N(225, cVar);
        }
        if (j30 != 0 && this.C.m()) {
            ((z) this.C.b).N(96, Boolean.valueOf(z28));
        }
        if ((j7 & 770) != 0) {
            com.bumptech.glide.d.y0(this.D, str2);
        }
        if (j29 != 0) {
            com.facebook.appevents.c.z0(this.D, z15);
        }
        this.B.h();
        z zVar = (z) this.w.b;
        if (zVar != null) {
            zVar.h();
        }
        z zVar2 = (z) this.x.b;
        if (zVar2 != null) {
            zVar2.h();
        }
        z zVar3 = (z) this.A.b;
        if (zVar3 != null) {
            zVar3.h();
        }
        z zVar4 = (z) this.C.b;
        if (zVar4 != null) {
            zVar4.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.F != 0) {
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
            this.F = 512L;
        }
        this.B.t();
        C();
    }
}
