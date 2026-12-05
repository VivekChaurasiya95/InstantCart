package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonsui.view.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dls.titleBar.DlsTitleBar;
import in.swiggy.android.view.SwiggyRecyclerView;
import in.swiggy.android.view.SwiggyToolbar;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class q1 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z R;
    public static final SparseIntArray S;
    public final n A;
    public final FrameLayout B;
    public in.swiggy.android.mvvm.viewmodels.account.i C;
    public Boolean D;
    public final FrameLayout E;
    public final FrameLayout F;
    public final l G;
    public final FrameLayout H;
    public final l I;
    public final SwiggyRecyclerView J;
    public final FrameLayout K;
    public final in.swiggy.android.orderdetails.databinding.g L;
    public final FrameLayout M;
    public final in.swiggy.android.orderdetails.databinding.f N;
    public final FrameLayout O;
    public final i1 P;
    public long Q;
    public final SwiggyToolbar w;
    public final ShimmerFrameLayout x;
    public final DlsTitleBar y;
    public final ComposeView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(20);
        R = zVar;
        zVar.Q(1, new String[]{"address_search_bar_layout"}, new int[]{13}, new int[]{in.swiggy.android.commonapp.i.address_search_bar_layout});
        zVar.Q(7, new String[]{"v2_item_illustration_details"}, new int[]{14}, new int[]{in.swiggy.android.orderdetails.g.v2_item_illustration_details});
        zVar.Q(8, new String[]{"toing_error_layout"}, new int[]{15}, new int[]{in.swiggy.android.orderdetails.g.toing_error_layout});
        zVar.Q(9, new String[]{"empty_search_address_layout"}, new int[]{16}, new int[]{in.swiggy.android.commonapp.i.empty_search_address_layout});
        zVar.Q(10, new String[]{"add_new_address_button_layout"}, new int[]{17}, new int[]{in.swiggy.android.commonapp.i.add_new_address_button_layout});
        zVar.Q(11, new String[]{"add_new_address_button_layout"}, new int[]{18}, new int[]{in.swiggy.android.commonapp.i.add_new_address_button_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        S = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.share_address_pb, 19);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(androidx.databinding.g gVar, View view) {
        super(12, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 20, R, S);
        SwiggyToolbar swiggyToolbar = (SwiggyToolbar) objArrX[2];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[5];
        DlsTitleBar dlsTitleBar = (DlsTitleBar) objArrX[3];
        ComposeView composeView = (ComposeView) objArrX[4];
        n nVar = (n) objArrX[13];
        FrameLayout frameLayout = (FrameLayout) objArrX[12];
        this.w = swiggyToolbar;
        this.x = shimmerFrameLayout;
        this.y = dlsTitleBar;
        this.z = composeView;
        this.A = nVar;
        this.B = frameLayout;
        this.Q = -1L;
        swiggyToolbar.setTag(null);
        shimmerFrameLayout.setTag(null);
        dlsTitleBar.setTag(null);
        composeView.setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArrX[0];
        this.E = frameLayout2;
        frameLayout2.setTag(null);
        ((LinearLayout) objArrX[1]).setTag(null);
        FrameLayout frameLayout3 = (FrameLayout) objArrX[10];
        this.F = frameLayout3;
        frameLayout3.setTag(null);
        l lVar = (l) objArrX[17];
        this.G = lVar;
        if (lVar != null) {
            lVar.f10148k = this;
        }
        FrameLayout frameLayout4 = (FrameLayout) objArrX[11];
        this.H = frameLayout4;
        frameLayout4.setTag(null);
        l lVar2 = (l) objArrX[18];
        this.I = lVar2;
        if (lVar2 != null) {
            lVar2.f10148k = this;
        }
        SwiggyRecyclerView swiggyRecyclerView = (SwiggyRecyclerView) objArrX[6];
        this.J = swiggyRecyclerView;
        swiggyRecyclerView.setTag(null);
        FrameLayout frameLayout5 = (FrameLayout) objArrX[7];
        this.K = frameLayout5;
        frameLayout5.setTag(null);
        in.swiggy.android.orderdetails.databinding.g gVar2 = (in.swiggy.android.orderdetails.databinding.g) objArrX[14];
        this.L = gVar2;
        if (gVar2 != null) {
            gVar2.f10148k = this;
        }
        FrameLayout frameLayout6 = (FrameLayout) objArrX[8];
        this.M = frameLayout6;
        frameLayout6.setTag(null);
        in.swiggy.android.orderdetails.databinding.f fVar = (in.swiggy.android.orderdetails.databinding.f) objArrX[15];
        this.N = fVar;
        if (fVar != null) {
            fVar.f10148k = this;
        }
        FrameLayout frameLayout7 = (FrameLayout) objArrX[9];
        this.O = frameLayout7;
        frameLayout7.setTag(null);
        i1 i1Var = (i1) objArrX[16];
        this.P = i1Var;
        if (i1Var != null) {
            i1Var.f10148k = this;
        }
        if (nVar != null) {
            nVar.f10148k = this;
        }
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
                if (i3 == 0) {
                    synchronized (this) {
                        this.Q |= 8;
                        break;
                    }
                    return true;
                }
                if (i3 == 87) {
                    synchronized (this) {
                        this.Q |= 8192;
                        break;
                    }
                    return true;
                }
                if (i3 != 210) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 16384;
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
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 2048;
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
        this.A.J(lifecycleOwner);
        this.L.J(lifecycleOwner);
        this.N.J(lifecycleOwner);
        this.P.J(lifecycleOwner);
        this.G.J(lifecycleOwner);
        this.I.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            in.swiggy.android.mvvm.viewmodels.account.i iVar = (in.swiggy.android.mvvm.viewmodels.account.i) obj;
            R(3, iVar);
            this.C = iVar;
            synchronized (this) {
                this.Q |= 8;
            }
            c(225);
            C();
            return true;
        }
        if (108 != i2) {
            return false;
        }
        this.D = (Boolean) obj;
        synchronized (this) {
            this.Q |= 4096;
        }
        c(PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:201:0x02dc A[PHI: r15 r65
  0x02dc: PHI (r15v2 boolean) = (r15v1 boolean), (r15v11 boolean) binds: [B:193:0x02c6, B:197:0x02d2] A[DONT_GENERATE, DONT_INLINE]
  0x02dc: PHI (r65v2 boolean) = (r65v1 boolean), (r65v8 boolean) binds: [B:193:0x02c6, B:197:0x02d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        int i2;
        boolean z;
        boolean z2;
        boolean zG;
        in.swiggy.android.dish.customisation.viewmodels.n nVar;
        ObservableBoolean observableBoolean;
        in.swiggy.android.dls.titleBar.delegate.f fVar;
        androidx.databinding.n nVar2;
        boolean z3;
        boolean z4;
        androidx.databinding.n nVar3;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        androidx.databinding.q qVar;
        long j5;
        int i3;
        int i4;
        boolean z10;
        long j6;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        in.swiggy.android.dls.titleBar.delegate.f fVar2;
        androidx.databinding.n nVar4;
        boolean z18;
        ObservableBoolean observableBoolean2;
        in.swiggy.android.dls.titleBar.delegate.f fVar3;
        boolean z19;
        boolean zG2;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        int iF;
        boolean z24;
        MutableLiveData mutableLiveData;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.Q;
            this.Q = 0L;
        }
        in.swiggy.android.mvvm.viewmodels.account.i iVar = this.C;
        Boolean bool = this.D;
        HashMap map = (j2 & 32768) != 0 ? (HashMap) in.swiggy.android.commonapp.a.f31306j.getF87262a() : null;
        if ((61183 & j2) != 0) {
            if ((j2 & 32777) != 0) {
                nVar4 = iVar != null ? iVar.W : null;
                R(0, nVar4);
            } else {
                nVar4 = null;
            }
            if ((j2 & 32778) != 0) {
                observableBoolean2 = iVar != null ? iVar.w : null;
                R(1, observableBoolean2);
                z18 = observableBoolean2 != null ? observableBoolean2.b : false;
            } else {
                z18 = false;
                observableBoolean2 = null;
            }
            long j7 = j2 & 40968;
            if (j7 != 0) {
                z2 = iVar != null ? iVar.P : false;
                if (j7 != 0) {
                    j2 = z2 ? j2 | 131072 : j2 | 65536;
                }
            } else {
                z2 = false;
            }
            if ((j2 & 32780) != 0) {
                if (iVar != null) {
                    observableField = iVar.V1;
                    fVar3 = iVar.a2;
                } else {
                    observableField = null;
                    fVar3 = null;
                }
                j3 = 16777216;
                R(2, observableField);
                zG = androidx.databinding.z.G(observableField != null ? (Boolean) observableField.e() : null);
            } else {
                j3 = 16777216;
                zG = false;
                fVar3 = null;
            }
            long j8 = j2 & 57370;
            if (j8 != 0) {
                ObservableBoolean observableBoolean3 = iVar != null ? iVar.V : null;
                j4 = 32776;
                R(4, observableBoolean3);
                z19 = observableBoolean3 != null ? observableBoolean3.b : false;
                if (j8 != 0) {
                    j2 = z19 ? j2 | 524288 : j2 | 262144;
                }
            } else {
                j4 = 32776;
                z19 = false;
            }
            long j9 = j2 & 32808;
            if (j9 != 0) {
                MutableLiveData mutableLiveData2 = iVar != null ? iVar.S : null;
                O(5, mutableLiveData2);
                zG2 = androidx.databinding.z.G(mutableLiveData2 != null ? (Boolean) mutableLiveData2.getValue() : null);
                if (j9 != 0) {
                    j2 |= zG2 ? 8589934592L : 4294967296L;
                }
            } else {
                zG2 = false;
            }
            long j10 = j2 & 32840;
            if (j10 != 0) {
                if (iVar != null) {
                    mutableLiveData = iVar.A1;
                    z24 = iVar.U;
                } else {
                    z24 = false;
                    mutableLiveData = null;
                }
                O(6, mutableLiveData);
                Boolean bool2 = mutableLiveData != null ? (Boolean) mutableLiveData.getValue() : null;
                boolean z25 = !z24;
                if (j10 != 0) {
                    j2 = !z24 ? j2 | 2097152 : j2 | FileUtils.ONE_MB;
                }
                boolean zG3 = androidx.databinding.z.G(bool2);
                if ((j2 & 32840) != 0) {
                    j2 |= zG3 ? 2147483648L : FileUtils.ONE_GB;
                }
                z20 = z24;
                z21 = zG3;
                j2 = j2;
                z22 = z25;
            } else {
                z20 = false;
                z21 = false;
                z22 = false;
            }
            long j11 = j2 & 32904;
            long j12 = j2;
            if (j11 != 0) {
                ObservableBoolean observableBoolean4 = iVar != null ? iVar.O : null;
                R(7, observableBoolean4);
                boolean z26 = observableBoolean4 != null ? observableBoolean4.b : false;
                if (j11 != 0) {
                    z23 = z26;
                    j2 = j12 | (z26 ? 134217728L : 67108864L);
                } else {
                    z23 = z26;
                    j2 = j12;
                }
            } else {
                z23 = false;
            }
            in.swiggy.android.dish.customisation.viewmodels.n nVar5 = ((j2 & j4) == 0 || iVar == null) ? null : iVar.Z;
            if ((j2 & 33288) != 0) {
                ObservableField observableField2 = iVar != null ? iVar.C1 : null;
                R(9, observableField2);
                iF = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
            } else {
                iF = 0;
            }
            if ((j2 & 33800) != 0) {
                qVar = iVar != null ? iVar.c0 : null;
                T(10, qVar);
            } else {
                qVar = null;
            }
            long j13 = j2 & 49160;
            if (j13 != 0) {
                z9 = iVar != null ? iVar.Q : false;
                if (j13 != 0) {
                    j2 = z9 ? j2 | 33554432 : j2 | j3;
                }
            } else {
                z9 = false;
            }
            if ((j2 & 34824) != 0) {
                androidx.databinding.n nVar6 = iVar != null ? iVar.U1 : null;
                R(11, nVar6);
                nVar3 = nVar6;
            } else {
                nVar3 = null;
            }
            z7 = z22;
            z8 = z23;
            z5 = z19;
            z6 = z21;
            z3 = zG2;
            z4 = z20;
            nVar2 = nVar4;
            fVar = fVar3;
            z = z18;
            observableBoolean = observableBoolean2;
            nVar = nVar5;
            i2 = iF;
        } else {
            j3 = 16777216;
            j4 = 32776;
            i2 = 0;
            z = false;
            z2 = false;
            zG = false;
            nVar = null;
            observableBoolean = null;
            fVar = null;
            nVar2 = null;
            z3 = false;
            z4 = false;
            nVar3 = null;
            z5 = false;
            z6 = false;
            z7 = false;
            z8 = false;
            z9 = false;
            qVar = null;
        }
        long j14 = j2 & 36864;
        if (j14 != 0) {
            boolean zG4 = androidx.databinding.z.G(bool);
            if (j14 != 0) {
                j2 |= zG4 ? 171798691840L : 85899345920L;
            }
            int i5 = zG4 ? 8 : 0;
            i4 = zG4 ? 0 : 8;
            long j15 = j2;
            i3 = i5;
            j5 = j15;
        } else {
            j5 = j2;
            i3 = 0;
            i4 = 0;
        }
        if ((j5 & 524288) != 0) {
            if (iVar != null) {
                observableBoolean = iVar.w;
            }
            R(1, observableBoolean);
            if (observableBoolean != null) {
                z = observableBoolean.b;
            }
            z10 = !z;
        } else {
            z10 = false;
        }
        if ((j5 & 10871635968L) == 0) {
            j6 = j5;
        } else {
            if (iVar != null) {
                z4 = iVar.U;
            }
            z7 = !z4;
            if ((j5 & 32840) != 0) {
                j6 = !z4 ? j5 | 2097152 : j5 | FileUtils.ONE_MB;
            } else {
                j6 = j5;
            }
        }
        long j16 = j6 & 57370;
        if (j16 != 0) {
            if (!z5) {
                z10 = false;
            }
            if (j16 != 0) {
                j6 = z10 ? j6 | 536870912 : j6 | 268435456;
            }
        } else {
            z10 = false;
        }
        boolean z27 = ((j6 & 32904) == 0 || !z8) ? false : z7;
        if ((j6 & 32840) != 0) {
            z11 = z6 ? z7 : false;
        } else {
            z11 = false;
        }
        boolean z28 = ((j6 & 32808) == 0 || !z3) ? false : z7;
        if ((j6 & 536870912) != 0) {
            if (iVar != null) {
                z2 = iVar.P;
            }
            if ((j6 & 40968) != 0) {
                j6 = z2 ? j6 | 131072 : j6 | 65536;
            }
            z12 = !z2;
        } else {
            z12 = false;
        }
        long j17 = j6 & 57370;
        if (j17 != 0) {
            if (!z10) {
                z12 = false;
            }
            if (j17 != 0) {
                j6 = z12 ? j6 | 8388608 : j6 | 4194304;
            }
        } else {
            z12 = false;
        }
        if ((j6 & 131072) != 0) {
            if (iVar != null) {
                z4 = iVar.U;
            }
            z7 = !z4;
            if ((j6 & 32840) != 0) {
                j6 = !z4 ? j6 | 2097152 : j6 | FileUtils.ONE_MB;
            }
        }
        if ((j6 & 8388608) != 0) {
            if (iVar != null) {
                z9 = iVar.Q;
            }
            if ((j6 & 49160) != 0) {
                j6 = z9 ? j6 | 33554432 : j6 | j3;
            }
            z13 = !z9;
        } else {
            z13 = false;
        }
        if ((j6 & 40968) != 0) {
            z14 = z2 ? z7 : false;
        } else {
            z14 = false;
        }
        if ((j6 & 57370) == 0 || !z12) {
            z13 = false;
        }
        if ((j6 & 33554432) != 0) {
            if (iVar != null) {
                z4 = iVar.U;
            }
            z7 = !z4;
            if ((j6 & 32840) != 0) {
                j6 = !z4 ? j6 | 2097152 : j6 | FileUtils.ONE_MB;
            }
        }
        long j18 = j6;
        long j19 = j18 & 49160;
        if (j19 != 0) {
            z15 = z9 ? z7 : false;
        } else {
            z15 = false;
        }
        boolean z29 = (j18 & 2097152) != 0 ? !z6 : false;
        long j20 = j18 & 32840;
        if (j20 != 0) {
            if (!z7) {
                z29 = false;
            }
            z16 = z29;
        } else {
            z16 = false;
        }
        if ((j18 & 36864) != 0) {
            kotlin.jvm.internal.m.d(this.w, i3);
            kotlin.jvm.internal.m.d(this.y, i4);
        }
        if (j20 != 0) {
            com.facebook.appevents.c.z0(this.x, z16);
            com.facebook.appevents.c.z0(this.H, z11);
            com.facebook.appevents.c.z0(this.O, z11);
        }
        if ((j18 & 32778) != 0) {
            this.x.setContentLoading(z);
        }
        if ((j18 & j4) != 0) {
            com.facebook.appevents.c.z0(this.z, z4);
            in.swiggy.android.mvvm.bindingadapters.b.F0(this.J, nVar);
            this.A.Z(iVar);
        }
        if ((j18 & 32768) != 0) {
            kotlin.jvm.internal.u.f(this.E, true, true);
            com.facebook.appevents.c.n0(this.J, true);
            fVar2 = fVar;
            z17 = z28;
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.J, map, true, false, null, null, 0, 0, null, false, null);
        } else {
            z17 = z28;
            fVar2 = fVar;
        }
        if ((j18 & 32904) != 0) {
            com.facebook.appevents.c.z0(this.F, z27);
            com.facebook.appevents.c.z0(this.J, z27);
        }
        if ((j18 & 33288) != 0) {
            kotlin.jvm.internal.m.d(this.G.f10142e, i2);
        }
        if ((j18 & 34824) != 0) {
            this.G.Z(nVar3);
            this.I.Z(nVar3);
        }
        if ((j18 & 33800) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.J, qVar);
        }
        if ((j18 & 32780) != 0) {
            SwiggyRecyclerView swiggyRecyclerView = this.J;
            if (zG) {
                try {
                    swiggyRecyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new in.swiggy.android.mvvm.adapters.b((LinearLayoutManager) swiggyRecyclerView.getLayoutManager(), swiggyRecyclerView.getAdapter(), fVar2, swiggyRecyclerView));
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("MiscBindingAdapters", e2);
                }
            }
        }
        if ((j18 & 40968) != 0) {
            boolean z30 = z14;
            com.facebook.appevents.c.z0(this.K, z30);
            this.L.Z(Boolean.valueOf(z30));
        }
        if ((j18 & 32777) != 0) {
            this.L.a0(nVar2);
            this.N.Z(nVar2);
        }
        if (j19 != 0) {
            com.facebook.appevents.c.z0(this.M, z15);
        }
        if ((j18 & 57370) != 0) {
            com.facebook.appevents.c.z0(this.A.f10142e, z13);
        }
        if ((j18 & 32808) != 0) {
            com.facebook.appevents.c.z0(this.B, z17);
        }
        this.A.h();
        this.L.h();
        this.N.h();
        this.P.h();
        this.G.h();
        this.I.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.Q != 0) {
                    return true;
                }
                return this.A.p() || this.L.p() || this.N.p() || this.P.p() || this.G.p() || this.I.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.Q = 32768L;
        }
        this.A.t();
        this.L.t();
        this.N.t();
        this.P.t();
        this.G.t();
        this.I.t();
        C();
    }
}
