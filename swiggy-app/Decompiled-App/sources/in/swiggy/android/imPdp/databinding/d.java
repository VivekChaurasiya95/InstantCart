package in.swiggy.android.imPdp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.utils.AsyncViewStub;
import in.swiggy.android.imPdp.views.IMPdpChildLayout;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends z {
    public static final androidx.work.impl.model.z L;
    public static final SparseIntArray M;
    public final SwiggyCommonRecyclerView A;
    public final RecyclerView B;
    public final MaterialCardView C;
    public final AsyncViewStub D;
    public final IMPdpChildLayout E;
    public final RecyclerView F;
    public final FrameLayout G;
    public final y H;
    public in.swiggy.android.imPdp.viewmodels.h I;
    public final FrameLayout J;
    public long K;
    public final LinearLayout w;
    public final RecyclerView x;
    public final in.swiggy.android.commonapp_kit.databinding.d y;
    public final View z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(15);
        L = zVar;
        zVar.Q(1, new String[]{"shimmer_quick_overlay"}, new int[]{9}, new int[]{in.swiggy.android.imPdp.n.shimmer_quick_overlay});
        zVar.Q(7, new String[]{"layout_cart_error_message"}, new int[]{10}, new int[]{in.swiggy.android.commonapp_kit.d.layout_cart_error_message});
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imPdp.m.backgroundOverlay, 11);
        sparseIntArray.put(in.swiggy.android.imPdp.m.holder, 12);
        sparseIntArray.put(in.swiggy.android.imPdp.m.im_overlay_cart_layout, 13);
        sparseIntArray.put(in.swiggy.android.imPdp.m.im_pdp_split_card_container, 14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(androidx.databinding.g gVar, View view) {
        super(13, view, gVar);
        Object[] objArrX = z.x(gVar, view, 15, L, M);
        LinearLayout linearLayout = (LinearLayout) objArrX[11];
        RecyclerView recyclerView = (RecyclerView) objArrX[5];
        in.swiggy.android.commonapp_kit.databinding.d dVar = (in.swiggy.android.commonapp_kit.databinding.d) objArrX[10];
        View view2 = (View) objArrX[8];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[6];
        RecyclerView recyclerView2 = (RecyclerView) objArrX[4];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[12];
        AsyncViewStub asyncViewStub = (AsyncViewStub) objArrX[13];
        IMPdpChildLayout iMPdpChildLayout = (IMPdpChildLayout) objArrX[2];
        RecyclerView recyclerView3 = (RecyclerView) objArrX[3];
        FrameLayout frameLayout = (FrameLayout) objArrX[7];
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrX[0];
        y yVar = (y) objArrX[9];
        this.w = linearLayout;
        this.x = recyclerView;
        this.y = dVar;
        this.z = view2;
        this.A = swiggyCommonRecyclerView;
        this.B = recyclerView2;
        this.C = materialCardView;
        this.D = asyncViewStub;
        this.E = iMPdpChildLayout;
        this.F = recyclerView3;
        this.G = frameLayout;
        this.H = yVar;
        this.K = -1L;
        recyclerView.setTag(null);
        if (dVar != null) {
            dVar.f10148k = this;
        }
        view2.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
        recyclerView2.setTag(null);
        iMPdpChildLayout.setTag(null);
        recyclerView3.setTag(null);
        frameLayout.setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArrX[1];
        this.J = frameLayout2;
        frameLayout2.setTag(null);
        coordinatorLayout.setTag(null);
        if (yVar != null) {
            yVar.f10148k = this;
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
                    this.K |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 4096;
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
        this.H.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.I = (in.swiggy.android.imPdp.viewmodels.h) obj;
        synchronized (this) {
            this.K |= 8192;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x015d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0162  */
    /* JADX WARN: Code duplicated, block: B:106:0x016c  */
    /* JADX WARN: Code duplicated, block: B:107:0x016f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0178 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x017a  */
    /* JADX WARN: Code duplicated, block: B:114:0x017f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0188  */
    /* JADX WARN: Code duplicated, block: B:119:0x0192 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x0194  */
    /* JADX WARN: Code duplicated, block: B:122:0x0199  */
    /* JADX WARN: Code duplicated, block: B:125:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:127:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:145:0x0215  */
    /* JADX WARN: Code duplicated, block: B:148:0x021c  */
    /* JADX WARN: Code duplicated, block: B:151:0x0227  */
    /* JADX WARN: Code duplicated, block: B:154:0x0291  */
    /* JADX WARN: Code duplicated, block: B:157:0x029e  */
    /* JADX WARN: Code duplicated, block: B:160:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:163:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:166:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:169:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:172:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:175:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:177:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:180:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:28:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0062  */
    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    /* JADX WARN: Code duplicated, block: B:35:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x007e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0090  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00af  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:68:0x0101  */
    /* JADX WARN: Code duplicated, block: B:70:0x0108  */
    /* JADX WARN: Code duplicated, block: B:73:0x0112 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0114  */
    /* JADX WARN: Code duplicated, block: B:75:0x0117  */
    /* JADX WARN: Code duplicated, block: B:78:0x011f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0122  */
    /* JADX WARN: Code duplicated, block: B:81:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0127  */
    /* JADX WARN: Code duplicated, block: B:84:0x012d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0133  */
    /* JADX WARN: Code duplicated, block: B:87:0x0135  */
    /* JADX WARN: Code duplicated, block: B:89:0x013b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0142  */
    /* JADX WARN: Code duplicated, block: B:94:0x0146  */
    /* JADX WARN: Code duplicated, block: B:95:0x0149  */
    /* JADX WARN: Code duplicated, block: B:97:0x0151  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        in.swiggy.android.imPdp.viewmodels.g gVar;
        androidx.databinding.q qVar;
        androidx.databinding.q qVar2;
        androidx.databinding.q qVar3;
        androidx.databinding.q qVar4;
        String str;
        HashMap map;
        HashMap map2;
        HashMap map3;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        int i4;
        boolean zJ4;
        int iIntValue;
        boolean z3;
        boolean z4;
        boolean z5;
        long j8;
        String str2;
        HashMap mapA;
        long j9;
        long j10;
        long j11;
        androidx.databinding.q qVar5;
        androidx.databinding.q qVar6;
        androidx.databinding.q qVar7;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        boolean z6;
        int i5;
        long j12;
        ObservableBoolean observableBoolean3;
        in.swiggy.android.mxn.grid.nativemxn.j jVar;
        ObservableInt observableInt2;
        synchronized (this) {
            j2 = this.K;
            this.K = 0L;
        }
        in.swiggy.android.imPdp.viewmodels.h hVar = this.I;
        if ((32495 & j2) != 0) {
            if ((j2 & 24578) != 0) {
                qVar4 = hVar != null ? hVar.f52870h : null;
                T(1, qVar4);
            } else {
                qVar4 = null;
            }
            if ((j2 & 24580) != 0) {
                j3 = 28672;
                ObservableField observableField = hVar != null ? hVar.Q : null;
                R(2, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.e();
                }
                if ((j2 & 24584) != 0) {
                    if (hVar != null) {
                        observableInt2 = hVar.f52875m;
                    } else {
                        observableInt2 = null;
                    }
                    j4 = 26624;
                    R(3, observableInt2);
                    i4 = observableInt2 != null ? observableInt2.b : 0;
                    if ((j2 & 24576) != 0) {
                        if (hVar != null) {
                            map2 = (HashMap) hVar.C0.getF87262a();
                            zJ4 = hVar.j4();
                            j5 = 25600;
                            jVar = hVar.I;
                            if (jVar != null) {
                                Intrinsics.l("gridWidgetViewProviderV2");
                                throw null;
                            }
                            map = (HashMap) hVar.A1.getF87262a();
                            j6 = 25088;
                            iIntValue = ((Number) hVar.e1.getF87262a()).intValue();
                            gVar = hVar.Y1;
                        } else {
                            j5 = 25600;
                            j6 = 25088;
                            map2 = null;
                            jVar = null;
                            map = null;
                            gVar = null;
                            zJ4 = false;
                            iIntValue = 0;
                        }
                        if (jVar != null) {
                            mapA = jVar.a();
                        } else {
                            mapA = null;
                        }
                    } else {
                        j5 = 25600;
                        j6 = 25088;
                        map2 = null;
                        mapA = null;
                        map = null;
                        gVar = null;
                        zJ4 = false;
                        iIntValue = 0;
                    }
                    j9 = j2 & 24609;
                    j7 = 24704;
                    if (j9 != 0) {
                        if (hVar != null) {
                            observableBoolean3 = hVar.P;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(5, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z2 = observableBoolean3.b;
                        } else {
                            z2 = false;
                        }
                        if (j9 != 0) {
                            if (z2) {
                                j2 |= 262144;
                            } else {
                                j2 |= 131072;
                            }
                        }
                    } else {
                        z2 = false;
                    }
                    if ((j2 & 24640) != 0) {
                        if (hVar != null) {
                            qVar = hVar.f52869g;
                        } else {
                            qVar = null;
                        }
                        T(6, qVar);
                    } else {
                        qVar = null;
                    }
                    j10 = j2 & 24704;
                    j11 = j2;
                    if (j10 != 0) {
                        if (hVar != null) {
                            observableBoolean2 = hVar.U;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(7, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z6 = observableBoolean2.b;
                        } else {
                            z6 = false;
                        }
                        if (j10 != 0) {
                            if (z6) {
                                j12 = 65536;
                            } else {
                                j12 = 32768;
                            }
                            j11 |= j12;
                        }
                        if (z6) {
                            i5 = 0;
                        } else {
                            i5 = 8;
                        }
                        i3 = i5;
                        j2 = j11;
                    } else {
                        i3 = 0;
                    }
                    if ((j2 & j6) != 0) {
                        if (hVar != null) {
                            qVar5 = hVar.f52867e;
                        } else {
                            qVar5 = null;
                        }
                        T(9, qVar5);
                    } else {
                        qVar5 = null;
                    }
                    if ((j2 & j5) != 0) {
                        if (hVar != null) {
                            observableBoolean = hVar.W;
                        } else {
                            observableBoolean = null;
                        }
                        qVar2 = qVar5;
                        R(10, observableBoolean);
                        boolean z7 = observableBoolean != null ? observableBoolean.b : false;
                        if ((j2 & j4) != 0) {
                            if (hVar != null) {
                                qVar6 = hVar.V;
                            } else {
                                qVar6 = null;
                            }
                            T(11, qVar6);
                        } else {
                            qVar6 = null;
                        }
                        if ((j2 & j3) != 0) {
                            if (hVar != null) {
                                observableInt = hVar.n;
                            } else {
                                observableInt = null;
                            }
                            qVar7 = qVar6;
                            R(12, observableInt);
                            i2 = observableInt != null ? observableInt.b : 0;
                            z = z7;
                            map3 = mapA;
                            str = str2;
                            qVar3 = qVar7;
                        } else {
                            qVar7 = qVar6;
                        }
                        z = z7;
                        map3 = mapA;
                        str = str2;
                        qVar3 = qVar7;
                    } else {
                        qVar2 = qVar5;
                    }
                    if ((j2 & j4) != 0) {
                        if (hVar != null) {
                            qVar6 = hVar.V;
                        } else {
                            qVar6 = null;
                        }
                        T(11, qVar6);
                    } else {
                        qVar6 = null;
                    }
                    if ((j2 & j3) != 0) {
                        if (hVar != null) {
                            observableInt = hVar.n;
                        } else {
                            observableInt = null;
                        }
                        qVar7 = qVar6;
                        R(12, observableInt);
                        if (observableInt != null) {
                        }
                        z = z7;
                        map3 = mapA;
                        str = str2;
                        qVar3 = qVar7;
                    } else {
                        qVar7 = qVar6;
                    }
                    z = z7;
                    map3 = mapA;
                    str = str2;
                    qVar3 = qVar7;
                } else {
                    j4 = 26624;
                }
                if ((j2 & 24576) != 0) {
                    if (hVar != null) {
                        map2 = (HashMap) hVar.C0.getF87262a();
                        zJ4 = hVar.j4();
                        j5 = 25600;
                        jVar = hVar.I;
                        if (jVar != null) {
                            Intrinsics.l("gridWidgetViewProviderV2");
                            throw null;
                        }
                        map = (HashMap) hVar.A1.getF87262a();
                        j6 = 25088;
                        iIntValue = ((Number) hVar.e1.getF87262a()).intValue();
                        gVar = hVar.Y1;
                    } else {
                        j5 = 25600;
                        j6 = 25088;
                        map2 = null;
                        jVar = null;
                        map = null;
                        gVar = null;
                        zJ4 = false;
                        iIntValue = 0;
                    }
                    if (jVar != null) {
                        mapA = jVar.a();
                    } else {
                        mapA = null;
                    }
                } else {
                    j5 = 25600;
                    j6 = 25088;
                    map2 = null;
                    mapA = null;
                    map = null;
                    gVar = null;
                    zJ4 = false;
                    iIntValue = 0;
                }
                j9 = j2 & 24609;
                j7 = 24704;
                if (j9 != 0) {
                    if (hVar != null) {
                        observableBoolean3 = hVar.P;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(5, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z2 = observableBoolean3.b;
                    } else {
                        z2 = false;
                    }
                    if (j9 != 0) {
                        if (z2) {
                            j2 |= 262144;
                        } else {
                            j2 |= 131072;
                        }
                    }
                } else {
                    z2 = false;
                }
                if ((j2 & 24640) != 0) {
                    if (hVar != null) {
                        qVar = hVar.f52869g;
                    } else {
                        qVar = null;
                    }
                    T(6, qVar);
                } else {
                    qVar = null;
                }
                j10 = j2 & 24704;
                j11 = j2;
                if (j10 != 0) {
                    if (hVar != null) {
                        observableBoolean2 = hVar.U;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(7, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z6 = observableBoolean2.b;
                    } else {
                        z6 = false;
                    }
                    if (j10 != 0) {
                        if (z6) {
                            j12 = 65536;
                        } else {
                            j12 = 32768;
                        }
                        j11 |= j12;
                    }
                    if (z6) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    i3 = i5;
                    j2 = j11;
                } else {
                    i3 = 0;
                }
                if ((j2 & j6) != 0) {
                    if (hVar != null) {
                        qVar5 = hVar.f52867e;
                    } else {
                        qVar5 = null;
                    }
                    T(9, qVar5);
                } else {
                    qVar5 = null;
                }
                if ((j2 & j5) != 0) {
                    if (hVar != null) {
                        observableBoolean = hVar.W;
                    } else {
                        observableBoolean = null;
                    }
                    qVar2 = qVar5;
                    R(10, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & j4) != 0) {
                        if (hVar != null) {
                            qVar6 = hVar.V;
                        } else {
                            qVar6 = null;
                        }
                        T(11, qVar6);
                    } else {
                        qVar6 = null;
                    }
                    if ((j2 & j3) != 0) {
                        if (hVar != null) {
                            observableInt = hVar.n;
                        } else {
                            observableInt = null;
                        }
                        qVar7 = qVar6;
                        R(12, observableInt);
                        if (observableInt != null) {
                        }
                        z = z7;
                        map3 = mapA;
                        str = str2;
                        qVar3 = qVar7;
                    } else {
                        qVar7 = qVar6;
                    }
                    z = z7;
                    map3 = mapA;
                    str = str2;
                    qVar3 = qVar7;
                } else {
                    qVar2 = qVar5;
                }
                if ((j2 & j4) != 0) {
                    if (hVar != null) {
                        qVar6 = hVar.V;
                    } else {
                        qVar6 = null;
                    }
                    T(11, qVar6);
                } else {
                    qVar6 = null;
                }
                if ((j2 & j3) != 0) {
                    if (hVar != null) {
                        observableInt = hVar.n;
                    } else {
                        observableInt = null;
                    }
                    qVar7 = qVar6;
                    R(12, observableInt);
                    if (observableInt != null) {
                    }
                    z = z7;
                    map3 = mapA;
                    str = str2;
                    qVar3 = qVar7;
                } else {
                    qVar7 = qVar6;
                }
                z = z7;
                map3 = mapA;
                str = str2;
                qVar3 = qVar7;
            } else {
                j3 = 28672;
            }
            str2 = null;
            if ((j2 & 24584) != 0) {
                if (hVar != null) {
                    observableInt2 = hVar.f52875m;
                } else {
                    observableInt2 = null;
                }
                j4 = 26624;
                R(3, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j2 & 24576) != 0) {
                    if (hVar != null) {
                        map2 = (HashMap) hVar.C0.getF87262a();
                        zJ4 = hVar.j4();
                        j5 = 25600;
                        jVar = hVar.I;
                        if (jVar != null) {
                            Intrinsics.l("gridWidgetViewProviderV2");
                            throw null;
                        }
                        map = (HashMap) hVar.A1.getF87262a();
                        j6 = 25088;
                        iIntValue = ((Number) hVar.e1.getF87262a()).intValue();
                        gVar = hVar.Y1;
                    } else {
                        j5 = 25600;
                        j6 = 25088;
                        map2 = null;
                        jVar = null;
                        map = null;
                        gVar = null;
                        zJ4 = false;
                        iIntValue = 0;
                    }
                    if (jVar != null) {
                        mapA = jVar.a();
                    } else {
                        mapA = null;
                    }
                } else {
                    j5 = 25600;
                    j6 = 25088;
                    map2 = null;
                    mapA = null;
                    map = null;
                    gVar = null;
                    zJ4 = false;
                    iIntValue = 0;
                }
                j9 = j2 & 24609;
                j7 = 24704;
                if (j9 != 0) {
                    if (hVar != null) {
                        observableBoolean3 = hVar.P;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(5, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z2 = observableBoolean3.b;
                    } else {
                        z2 = false;
                    }
                    if (j9 != 0) {
                        if (z2) {
                            j2 |= 262144;
                        } else {
                            j2 |= 131072;
                        }
                    }
                } else {
                    z2 = false;
                }
                if ((j2 & 24640) != 0) {
                    if (hVar != null) {
                        qVar = hVar.f52869g;
                    } else {
                        qVar = null;
                    }
                    T(6, qVar);
                } else {
                    qVar = null;
                }
                j10 = j2 & 24704;
                j11 = j2;
                if (j10 != 0) {
                    if (hVar != null) {
                        observableBoolean2 = hVar.U;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(7, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z6 = observableBoolean2.b;
                    } else {
                        z6 = false;
                    }
                    if (j10 != 0) {
                        if (z6) {
                            j12 = 65536;
                        } else {
                            j12 = 32768;
                        }
                        j11 |= j12;
                    }
                    if (z6) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    i3 = i5;
                    j2 = j11;
                } else {
                    i3 = 0;
                }
                if ((j2 & j6) != 0) {
                    if (hVar != null) {
                        qVar5 = hVar.f52867e;
                    } else {
                        qVar5 = null;
                    }
                    T(9, qVar5);
                } else {
                    qVar5 = null;
                }
                if ((j2 & j5) != 0) {
                    if (hVar != null) {
                        observableBoolean = hVar.W;
                    } else {
                        observableBoolean = null;
                    }
                    qVar2 = qVar5;
                    R(10, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & j4) != 0) {
                        if (hVar != null) {
                            qVar6 = hVar.V;
                        } else {
                            qVar6 = null;
                        }
                        T(11, qVar6);
                    } else {
                        qVar6 = null;
                    }
                    if ((j2 & j3) != 0) {
                        if (hVar != null) {
                            observableInt = hVar.n;
                        } else {
                            observableInt = null;
                        }
                        qVar7 = qVar6;
                        R(12, observableInt);
                        if (observableInt != null) {
                        }
                        z = z7;
                        map3 = mapA;
                        str = str2;
                        qVar3 = qVar7;
                    } else {
                        qVar7 = qVar6;
                    }
                    z = z7;
                    map3 = mapA;
                    str = str2;
                    qVar3 = qVar7;
                } else {
                    qVar2 = qVar5;
                }
                if ((j2 & j4) != 0) {
                    if (hVar != null) {
                        qVar6 = hVar.V;
                    } else {
                        qVar6 = null;
                    }
                    T(11, qVar6);
                } else {
                    qVar6 = null;
                }
                if ((j2 & j3) != 0) {
                    if (hVar != null) {
                        observableInt = hVar.n;
                    } else {
                        observableInt = null;
                    }
                    qVar7 = qVar6;
                    R(12, observableInt);
                    if (observableInt != null) {
                    }
                    z = z7;
                    map3 = mapA;
                    str = str2;
                    qVar3 = qVar7;
                } else {
                    qVar7 = qVar6;
                }
                z = z7;
                map3 = mapA;
                str = str2;
                qVar3 = qVar7;
            } else {
                j4 = 26624;
            }
            if ((j2 & 24576) != 0) {
                if (hVar != null) {
                    map2 = (HashMap) hVar.C0.getF87262a();
                    zJ4 = hVar.j4();
                    j5 = 25600;
                    jVar = hVar.I;
                    if (jVar != null) {
                        Intrinsics.l("gridWidgetViewProviderV2");
                        throw null;
                    }
                    map = (HashMap) hVar.A1.getF87262a();
                    j6 = 25088;
                    iIntValue = ((Number) hVar.e1.getF87262a()).intValue();
                    gVar = hVar.Y1;
                } else {
                    j5 = 25600;
                    j6 = 25088;
                    map2 = null;
                    jVar = null;
                    map = null;
                    gVar = null;
                    zJ4 = false;
                    iIntValue = 0;
                }
                if (jVar != null) {
                    mapA = jVar.a();
                } else {
                    mapA = null;
                }
            } else {
                j5 = 25600;
                j6 = 25088;
                map2 = null;
                mapA = null;
                map = null;
                gVar = null;
                zJ4 = false;
                iIntValue = 0;
            }
            j9 = j2 & 24609;
            j7 = 24704;
            if (j9 != 0) {
                if (hVar != null) {
                    observableBoolean3 = hVar.P;
                } else {
                    observableBoolean3 = null;
                }
                R(5, observableBoolean3);
                if (observableBoolean3 != null) {
                    z2 = observableBoolean3.b;
                } else {
                    z2 = false;
                }
                if (j9 != 0) {
                    if (z2) {
                        j2 |= 262144;
                    } else {
                        j2 |= 131072;
                    }
                }
            } else {
                z2 = false;
            }
            if ((j2 & 24640) != 0) {
                if (hVar != null) {
                    qVar = hVar.f52869g;
                } else {
                    qVar = null;
                }
                T(6, qVar);
            } else {
                qVar = null;
            }
            j10 = j2 & 24704;
            j11 = j2;
            if (j10 != 0) {
                if (hVar != null) {
                    observableBoolean2 = hVar.U;
                } else {
                    observableBoolean2 = null;
                }
                R(7, observableBoolean2);
                if (observableBoolean2 != null) {
                    z6 = observableBoolean2.b;
                } else {
                    z6 = false;
                }
                if (j10 != 0) {
                    if (z6) {
                        j12 = 65536;
                    } else {
                        j12 = 32768;
                    }
                    j11 |= j12;
                }
                if (z6) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                i3 = i5;
                j2 = j11;
            } else {
                i3 = 0;
            }
            if ((j2 & j6) != 0) {
                if (hVar != null) {
                    qVar5 = hVar.f52867e;
                } else {
                    qVar5 = null;
                }
                T(9, qVar5);
            } else {
                qVar5 = null;
            }
            if ((j2 & j5) != 0) {
                if (hVar != null) {
                    observableBoolean = hVar.W;
                } else {
                    observableBoolean = null;
                }
                qVar2 = qVar5;
                R(10, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j2 & j4) != 0) {
                    if (hVar != null) {
                        qVar6 = hVar.V;
                    } else {
                        qVar6 = null;
                    }
                    T(11, qVar6);
                } else {
                    qVar6 = null;
                }
                if ((j2 & j3) != 0) {
                    if (hVar != null) {
                        observableInt = hVar.n;
                    } else {
                        observableInt = null;
                    }
                    qVar7 = qVar6;
                    R(12, observableInt);
                    if (observableInt != null) {
                    }
                    z = z7;
                    map3 = mapA;
                    str = str2;
                    qVar3 = qVar7;
                } else {
                    qVar7 = qVar6;
                }
                z = z7;
                map3 = mapA;
                str = str2;
                qVar3 = qVar7;
            } else {
                qVar2 = qVar5;
            }
            if ((j2 & j4) != 0) {
                if (hVar != null) {
                    qVar6 = hVar.V;
                } else {
                    qVar6 = null;
                }
                T(11, qVar6);
            } else {
                qVar6 = null;
            }
            if ((j2 & j3) != 0) {
                if (hVar != null) {
                    observableInt = hVar.n;
                } else {
                    observableInt = null;
                }
                qVar7 = qVar6;
                R(12, observableInt);
                if (observableInt != null) {
                }
                z = z7;
                map3 = mapA;
                str = str2;
                qVar3 = qVar7;
            } else {
                qVar7 = qVar6;
            }
            z = z7;
            map3 = mapA;
            str = str2;
            qVar3 = qVar7;
        } else {
            j3 = 28672;
            j4 = 26624;
            j5 = 25600;
            j6 = 25088;
            j7 = 24704;
            j2 = j2;
            gVar = null;
            qVar = null;
            qVar2 = null;
            qVar3 = null;
            qVar4 = null;
            str = null;
            map = null;
            map2 = null;
            map3 = null;
            z = false;
            i2 = 0;
            z2 = false;
            i3 = 0;
            i4 = 0;
            zJ4 = false;
            iIntValue = 0;
        }
        if ((j2 & 262144) != 0) {
            ObservableBoolean observableBoolean4 = hVar != null ? hVar.S : null;
            z3 = z2;
            z4 = false;
            R(0, observableBoolean4);
            if (observableBoolean4 != null) {
                z5 = observableBoolean4.b;
            }
            j8 = j2 & 24609;
            if (j8 != 0 || !z3) {
                z5 = z4;
            }
            if ((j2 & 24578) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, qVar4);
            }
            if ((j2 & 24576) != 0) {
                RecyclerView recyclerView = this.x;
                BusinessLine businessLine = BusinessLine.Instamart;
                in.swiggy.android.mvvm.bindingadapters.b.K0(recyclerView, map3, false, false, null, null, 0, 0, businessLine, false, null);
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.A, map, true, false, null, null, 0, 0, businessLine, false, null);
                in.swiggy.android.mvvm.bindingadapters.b.x0(this.B, gVar);
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map2, false, false, null, null, 0, 0, businessLine, false, null);
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.F, map2, false, false, null, null, 0, iIntValue, businessLine, false, null);
                this.H.Z(Boolean.valueOf(zJ4));
            }
            if ((j2 & 24580) != 0) {
                this.y.Z(str);
            }
            if ((j2 & 16384) != 0) {
                com.bumptech.glide.d.v0(this.z);
                in.swiggy.android.commonsui.bindingadapters.g.u0(this.A, true);
                kotlin.jvm.internal.u.f(this.E, true, true);
            }
            if ((j2 & j5) != 0) {
                com.facebook.appevents.c.z0(this.A, z);
            }
            if ((j2 & j4) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.A, qVar3);
            }
            if ((j2 & 24640) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.B, qVar);
            }
            if ((j2 & 24584) != 0) {
                kotlin.jvm.internal.m.j0(this.F, i4);
            }
            if ((j2 & j3) != 0) {
                kotlin.jvm.internal.m.e0(this.F, i2);
            }
            if ((j2 & j6) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.F, qVar2);
            }
            if (j8 != 0) {
                com.facebook.appevents.c.z0(this.G, z5);
            }
            if ((j2 & j7) != 0) {
                kotlin.jvm.internal.m.d(this.J, i3);
            }
            this.H.h();
            this.y.h();
        }
        z3 = z2;
        z4 = false;
        z5 = z4;
        j8 = j2 & 24609;
        if (j8 != 0) {
            z5 = z4;
        } else {
            z5 = z4;
        }
        if ((j2 & 24578) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, qVar4);
        }
        if ((j2 & 24576) != 0) {
            RecyclerView recyclerView2 = this.x;
            BusinessLine businessLine2 = BusinessLine.Instamart;
            in.swiggy.android.mvvm.bindingadapters.b.K0(recyclerView2, map3, false, false, null, null, 0, 0, businessLine2, false, null);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.A, map, true, false, null, null, 0, 0, businessLine2, false, null);
            in.swiggy.android.mvvm.bindingadapters.b.x0(this.B, gVar);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map2, false, false, null, null, 0, 0, businessLine2, false, null);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.F, map2, false, false, null, null, 0, iIntValue, businessLine2, false, null);
            this.H.Z(Boolean.valueOf(zJ4));
        }
        if ((j2 & 24580) != 0) {
            this.y.Z(str);
        }
        if ((j2 & 16384) != 0) {
            com.bumptech.glide.d.v0(this.z);
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.A, true);
            kotlin.jvm.internal.u.f(this.E, true, true);
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.z0(this.A, z);
        }
        if ((j2 & j4) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.A, qVar3);
        }
        if ((j2 & 24640) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.B, qVar);
        }
        if ((j2 & 24584) != 0) {
            kotlin.jvm.internal.m.j0(this.F, i4);
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.e0(this.F, i2);
        }
        if ((j2 & j6) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.F, qVar2);
        }
        if (j8 != 0) {
            com.facebook.appevents.c.z0(this.G, z5);
        }
        if ((j2 & j7) != 0) {
            kotlin.jvm.internal.m.d(this.J, i3);
        }
        this.H.h();
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.K != 0) {
                    return true;
                }
                return this.H.p() || this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.K = 16384L;
        }
        this.H.t();
        this.y.t();
        C();
    }
}
