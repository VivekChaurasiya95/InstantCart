package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.view.SwiggySwipeRefreshLayout;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class t3 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z G;
    public static final SparseIntArray H;
    public final androidx.compose.runtime.internal.b A;
    public final SwiggySwipeRefreshLayout B;
    public in.swiggy.android.discovery.pageviewmodels.k C;
    public in.swiggy.android.discovery.usecases.o0 D;
    public final FrameLayout E;
    public long F;
    public final x0 w;
    public final w x;
    public final SwiggyCommonRecyclerView y;
    public final FrameLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(8);
        G = zVar;
        zVar.Q(1, new String[]{"discovery_facet_bar", "collection_activity_toolbar_shimmer_layout"}, new int[]{6, 7}, new int[]{in.swiggy.android.commonapp.i.discovery_facet_bar, in.swiggy.android.commonapp.i.collection_activity_toolbar_shimmer_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.include_discovery_error_layout, 5);
    }

    public t3(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, G, H);
        x0 x0Var = (x0) objArrX[6];
        w wVar = (w) objArrX[7];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[3];
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[5]);
        SwiggySwipeRefreshLayout swiggySwipeRefreshLayout = (SwiggySwipeRefreshLayout) objArrX[2];
        super(20, view, gVar);
        this.w = x0Var;
        this.x = wVar;
        this.y = swiggyCommonRecyclerView;
        this.z = frameLayout;
        this.A = bVar;
        this.B = swiggySwipeRefreshLayout;
        this.F = -1L;
        if (x0Var != null) {
            x0Var.f10148k = this;
        }
        if (wVar != null) {
            wVar.f10148k = this;
        }
        constraintLayout.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
        frameLayout.setTag(null);
        bVar.f6555e = this;
        FrameLayout frameLayout2 = (FrameLayout) objArrX[4];
        this.E = frameLayout2;
        frameLayout2.setTag(null);
        swiggySwipeRefreshLayout.setTag(null);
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
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 524288;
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
        this.x.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            this.C = (in.swiggy.android.discovery.pageviewmodels.k) obj;
            synchronized (this) {
                this.F |= FileUtils.ONE_MB;
            }
            c(225);
            C();
            return true;
        }
        if (117 != i2) {
            return false;
        }
        this.D = (in.swiggy.android.discovery.usecases.o0) obj;
        synchronized (this) {
            this.F |= 2097152;
        }
        c(117);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x016d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x016f  */
    /* JADX WARN: Code duplicated, block: B:104:0x017a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0184  */
    /* JADX WARN: Code duplicated, block: B:111:0x0197  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:118:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:121:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:122:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:126:0x01c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:128:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:131:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:132:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:142:0x0229  */
    /* JADX WARN: Code duplicated, block: B:173:0x02cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:174:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:175:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:178:0x02da  */
    /* JADX WARN: Code duplicated, block: B:180:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:183:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:184:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:186:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:187:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:188:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:191:0x0308 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:192:0x030a  */
    /* JADX WARN: Code duplicated, block: B:194:0x030f  */
    /* JADX WARN: Code duplicated, block: B:197:0x0318  */
    /* JADX WARN: Code duplicated, block: B:198:0x031b  */
    /* JADX WARN: Code duplicated, block: B:202:0x0324 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:203:0x0326  */
    /* JADX WARN: Code duplicated, block: B:204:0x0329  */
    /* JADX WARN: Code duplicated, block: B:207:0x0332  */
    /* JADX WARN: Code duplicated, block: B:208:0x033d  */
    /* JADX WARN: Code duplicated, block: B:226:0x037f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:228:0x0382  */
    /* JADX WARN: Code duplicated, block: B:230:0x0387  */
    /* JADX WARN: Code duplicated, block: B:233:0x038e  */
    /* JADX WARN: Code duplicated, block: B:234:0x0396  */
    /* JADX WARN: Code duplicated, block: B:236:0x039a  */
    /* JADX WARN: Code duplicated, block: B:239:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:242:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:245:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:248:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:251:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:254:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:257:0x0407  */
    /* JADX WARN: Code duplicated, block: B:260:0x0414  */
    /* JADX WARN: Code duplicated, block: B:263:0x0425  */
    /* JADX WARN: Code duplicated, block: B:266:0x0432  */
    /* JADX WARN: Code duplicated, block: B:268:0x043a  */
    /* JADX WARN: Code duplicated, block: B:269:0x0446  */
    /* JADX WARN: Code duplicated, block: B:272:0x0450  */
    /* JADX WARN: Code duplicated, block: B:281:0x0485  */
    /* JADX WARN: Code duplicated, block: B:284:0x0490  */
    /* JADX WARN: Code duplicated, block: B:287:0x049b  */
    /* JADX WARN: Code duplicated, block: B:290:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:293:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:296:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:303:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00db  */
    /* JADX WARN: Code duplicated, block: B:59:0x00df  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:72:0x0106  */
    /* JADX WARN: Code duplicated, block: B:73:0x0108  */
    /* JADX WARN: Code duplicated, block: B:75:0x010b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x010d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0110  */
    /* JADX WARN: Code duplicated, block: B:78:0x0116  */
    /* JADX WARN: Code duplicated, block: B:81:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x011f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0122  */
    /* JADX WARN: Code duplicated, block: B:86:0x012b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0132  */
    /* JADX WARN: Code duplicated, block: B:90:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x013c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0141  */
    /* JADX WARN: Code duplicated, block: B:96:0x014b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0158  */
    /* JADX WARN: Code duplicated, block: B:99:0x0162  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        androidx.databinding.q qVar;
        in.swiggy.android.feature.search.facets.u uVar;
        in.swiggy.android.discovery.usecases.y1 y1Var;
        in.swiggy.android.discovery.usecases.m0 m0Var;
        androidx.recyclerview.widget.u uVar2;
        in.swiggy.android.discovery.viewmodels.e eVar;
        in.swiggy.android.mxn.grid.helpers.f fVar;
        HashMap map;
        androidx.databinding.n nVar;
        int i2;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        int i6;
        boolean z3;
        int i7;
        int i8;
        in.swiggy.android.discovery.usecases.c0 c0Var;
        boolean z4;
        boolean z5;
        boolean z6;
        int i9;
        int i10;
        in.swiggy.android.discovery.usecases.c0 c0Var2;
        boolean z7;
        long j8;
        boolean z8;
        androidx.databinding.z zVar;
        boolean z9;
        in.swiggy.android.discovery.usecases.c0 c0Var3;
        boolean z10;
        boolean z11;
        int i11;
        int i12;
        int i13;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        in.swiggy.android.clusterwidget.usecase.a aVar;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        in.swiggy.android.discovery.viewmodels.e eVar2;
        in.swiggy.android.mxn.grid.helpers.f fVar2;
        in.swiggy.android.feature.search.facets.u uVar3;
        in.swiggy.android.discovery.usecases.y1 y1Var2;
        HashMap mapJ4;
        androidx.databinding.n nVar2;
        in.swiggy.android.discovery.usecases.m0 m0Var2;
        int i14;
        boolean z12;
        int i15;
        boolean z13;
        int i16;
        int i17;
        int i18;
        boolean z14;
        in.swiggy.android.mxn.grid.helpers.f fVar3;
        int i19;
        int i20;
        int i21;
        in.swiggy.android.discovery.viewmodels.e eVar3;
        in.swiggy.android.feature.search.facets.u uVar4;
        in.swiggy.android.discovery.usecases.y1 y1Var3;
        boolean z15;
        long j9;
        androidx.databinding.n nVarM4;
        in.swiggy.android.discovery.usecases.m0 m0Var3;
        boolean z16;
        ObservableInt observableInt3;
        ObservableBoolean observableBoolean3;
        in.swiggy.android.discovery.usecases.k1 k1VarO4;
        in.swiggy.android.discovery.usecases.y1 y1Var4;
        long j10;
        boolean z17;
        in.swiggy.android.feature.search.facets.u uVar5;
        long j11;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        Integer num;
        ObservableInt observableInt4;
        ObservableInt observableInt5;
        ObservableBoolean observableBoolean4;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        in.swiggy.android.discovery.pageviewmodels.k kVar = this.C;
        in.swiggy.android.discovery.usecases.o0 o0Var = this.D;
        if ((6247797 & j2) != 0) {
            j3 = 5308416;
            androidx.recyclerview.widget.u uVar6 = ((j2 & 5242880) == 0 || kVar == null) ? null : new androidx.recyclerview.widget.u(kVar, 5);
            if ((j2 & 6178165) != 0) {
                in.swiggy.android.discovery.usecases.o0 o0VarT4 = kVar != null ? kVar.t4() : null;
                if ((j2 & 5242881) != 0) {
                    j4 = 5246976;
                    if (o0VarT4 != null) {
                        observableBoolean4 = o0VarT4.E2;
                        fVar3 = o0VarT4.l4;
                    } else {
                        observableBoolean4 = null;
                        fVar3 = null;
                    }
                    R(0, observableBoolean4);
                    z14 = observableBoolean4 != null ? observableBoolean4.b : false;
                } else {
                    j4 = 5246976;
                    z14 = false;
                    fVar3 = null;
                }
                if ((j2 & 5242884) != 0) {
                    j5 = 5767168;
                    ObservableInt observableInt6 = o0VarT4 != null ? o0VarT4.D4 : null;
                    R(2, observableInt6);
                    if (observableInt6 != null) {
                        i19 = observableInt6.b;
                    }
                    if ((j2 & 5243936) != 0) {
                        if (o0VarT4 != null) {
                            observableInt4 = o0VarT4.G4;
                            j6 = 5259264;
                            observableInt5 = o0VarT4.B4;
                        } else {
                            j6 = 5259264;
                            observableInt4 = null;
                            observableInt5 = null;
                        }
                        R(5, observableInt4);
                        R(10, observableInt5);
                        if (observableInt4 != null) {
                            i20 = observableInt4.b;
                        } else {
                            i20 = 0;
                        }
                        if (observableInt5 != null) {
                            i21 = observableInt5.b;
                        } else {
                            i21 = 0;
                        }
                    } else {
                        j6 = 5259264;
                        i20 = 0;
                        i21 = 0;
                    }
                    if ((5636176 & j2) != 0) {
                        if (o0VarT4 != null) {
                            k1VarO4 = o0VarT4.o4();
                        } else {
                            k1VarO4 = null;
                        }
                        if (k1VarO4 != null) {
                            y1Var4 = k1VarO4.C;
                        } else {
                            y1Var4 = null;
                        }
                        j10 = j2 & 5242960;
                        if (j10 != 0) {
                            if (y1Var4 != null) {
                                observableField3 = y1Var4.f43033m;
                            } else {
                                observableField3 = null;
                            }
                            R(4, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            } else {
                                num = null;
                            }
                            if (androidx.databinding.z.F(num) == 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            if (j10 != 0) {
                                if (z17) {
                                    j2 |= 16777216;
                                } else {
                                    j2 |= 8388608;
                                }
                            }
                        } else {
                            z17 = false;
                        }
                        if ((j2 & 5373952) == 0) {
                            uVar5 = null;
                        } else {
                            if (y1Var4 != null) {
                                observableField2 = y1Var4.f43030j;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                uVar5 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                            } else {
                                uVar5 = null;
                            }
                        }
                        if ((j2 & 5505024) != 0) {
                            if (y1Var4 != null) {
                                observableField = y1Var4.f43029i;
                            } else {
                                observableField = null;
                            }
                            j11 = j2;
                            R(18, observableField);
                            if (observableField != null) {
                                in.swiggy.android.discovery.viewmodels.e eVar4 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                y1Var3 = y1Var4;
                                uVar4 = uVar5;
                                z15 = z17;
                                eVar3 = eVar4;
                                j2 = j11;
                            }
                        } else {
                            j11 = j2;
                        }
                        y1Var3 = y1Var4;
                        j2 = j11;
                        uVar4 = uVar5;
                        z15 = z17;
                        eVar3 = null;
                    } else {
                        eVar3 = null;
                        uVar4 = null;
                        y1Var3 = null;
                        z15 = false;
                    }
                    if ((j2 & 5243136) != 0) {
                        if (o0VarT4 != null) {
                            long j12 = j2;
                            nVarM4 = o0VarT4.m4();
                            j9 = j12;
                        } else {
                            j9 = j2;
                            nVarM4 = null;
                        }
                        R(8, nVarM4);
                    } else {
                        j9 = j2;
                        nVarM4 = null;
                    }
                    if ((j9 & 5242880) != 0 || o0VarT4 == null) {
                        m0Var3 = null;
                        mapJ4 = null;
                    } else {
                        m0Var3 = o0VarT4.S4;
                        mapJ4 = o0VarT4.J4();
                    }
                    if ((j9 & j6) != 0) {
                        nVar2 = nVarM4;
                        if (o0VarT4 != null) {
                            observableBoolean3 = o0VarT4.W2;
                        } else {
                            observableBoolean3 = null;
                        }
                        m0Var2 = m0Var3;
                        R(14, observableBoolean3);
                        z16 = observableBoolean3 != null ? observableBoolean3.b : false;
                        if ((j9 & j5) == 0) {
                            in.swiggy.android.discovery.viewmodels.e eVar5 = eVar3;
                            z3 = z16;
                            j2 = j9;
                            y1Var2 = y1Var3;
                            uVar3 = uVar4;
                            i17 = i21;
                            i16 = i19;
                            fVar2 = fVar3;
                            z13 = z14;
                            i15 = i20;
                            eVar2 = eVar5;
                            z12 = z15;
                            i14 = 0;
                        } else {
                            if (o0VarT4 != null) {
                                observableInt3 = o0VarT4.C4;
                            } else {
                                observableInt3 = null;
                            }
                            R(19, observableInt3);
                            if (observableInt3 != null) {
                                z12 = z15;
                                i14 = observableInt3.b;
                                in.swiggy.android.discovery.viewmodels.e eVar6 = eVar3;
                                z3 = z16;
                                j2 = j9;
                                y1Var2 = y1Var3;
                                uVar3 = uVar4;
                                i17 = i21;
                                i16 = i19;
                                fVar2 = fVar3;
                                z13 = z14;
                                i15 = i20;
                                eVar2 = eVar6;
                            } else {
                                in.swiggy.android.discovery.viewmodels.e eVar7 = eVar3;
                                z3 = z16;
                                j2 = j9;
                                y1Var2 = y1Var3;
                                uVar3 = uVar4;
                                i17 = i21;
                                i16 = i19;
                                fVar2 = fVar3;
                                z13 = z14;
                                i15 = i20;
                                eVar2 = eVar7;
                                z12 = z15;
                                i14 = 0;
                            }
                        }
                    } else {
                        nVar2 = nVarM4;
                        m0Var2 = m0Var3;
                    }
                    if ((j9 & j5) == 0) {
                        in.swiggy.android.discovery.viewmodels.e eVar8 = eVar3;
                        z3 = z16;
                        j2 = j9;
                        y1Var2 = y1Var3;
                        uVar3 = uVar4;
                        i17 = i21;
                        i16 = i19;
                        fVar2 = fVar3;
                        z13 = z14;
                        i15 = i20;
                        eVar2 = eVar8;
                        z12 = z15;
                        i14 = 0;
                    } else {
                        if (o0VarT4 != null) {
                            observableInt3 = o0VarT4.C4;
                        } else {
                            observableInt3 = null;
                        }
                        R(19, observableInt3);
                        if (observableInt3 != null) {
                            z12 = z15;
                            i14 = observableInt3.b;
                            in.swiggy.android.discovery.viewmodels.e eVar9 = eVar3;
                            z3 = z16;
                            j2 = j9;
                            y1Var2 = y1Var3;
                            uVar3 = uVar4;
                            i17 = i21;
                            i16 = i19;
                            fVar2 = fVar3;
                            z13 = z14;
                            i15 = i20;
                            eVar2 = eVar9;
                        } else {
                            in.swiggy.android.discovery.viewmodels.e eVar10 = eVar3;
                            z3 = z16;
                            j2 = j9;
                            y1Var2 = y1Var3;
                            uVar3 = uVar4;
                            i17 = i21;
                            i16 = i19;
                            fVar2 = fVar3;
                            z13 = z14;
                            i15 = i20;
                            eVar2 = eVar10;
                            z12 = z15;
                            i14 = 0;
                        }
                    }
                } else {
                    j5 = 5767168;
                }
                i19 = 0;
                if ((j2 & 5243936) != 0) {
                    if (o0VarT4 != null) {
                        observableInt4 = o0VarT4.G4;
                        j6 = 5259264;
                        observableInt5 = o0VarT4.B4;
                    } else {
                        j6 = 5259264;
                        observableInt4 = null;
                        observableInt5 = null;
                    }
                    R(5, observableInt4);
                    R(10, observableInt5);
                    if (observableInt4 != null) {
                        i20 = observableInt4.b;
                    } else {
                        i20 = 0;
                    }
                    if (observableInt5 != null) {
                        i21 = observableInt5.b;
                    } else {
                        i21 = 0;
                    }
                } else {
                    j6 = 5259264;
                    i20 = 0;
                    i21 = 0;
                }
                if ((5636176 & j2) != 0) {
                    if (o0VarT4 != null) {
                        k1VarO4 = o0VarT4.o4();
                    } else {
                        k1VarO4 = null;
                    }
                    if (k1VarO4 != null) {
                        y1Var4 = k1VarO4.C;
                    } else {
                        y1Var4 = null;
                    }
                    j10 = j2 & 5242960;
                    if (j10 != 0) {
                        if (y1Var4 != null) {
                            observableField3 = y1Var4.f43033m;
                        } else {
                            observableField3 = null;
                        }
                        R(4, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        if (androidx.databinding.z.F(num) == 0) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        if (j10 != 0) {
                            if (z17) {
                                j2 |= 16777216;
                            } else {
                                j2 |= 8388608;
                            }
                        }
                    } else {
                        z17 = false;
                    }
                    if ((j2 & 5373952) == 0) {
                        uVar5 = null;
                    } else {
                        if (y1Var4 != null) {
                            observableField2 = y1Var4.f43030j;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                            uVar5 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                        } else {
                            uVar5 = null;
                        }
                    }
                    if ((j2 & 5505024) != 0) {
                        if (y1Var4 != null) {
                            observableField = y1Var4.f43029i;
                        } else {
                            observableField = null;
                        }
                        j11 = j2;
                        R(18, observableField);
                        if (observableField != null) {
                            in.swiggy.android.discovery.viewmodels.e eVar11 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                            y1Var3 = y1Var4;
                            uVar4 = uVar5;
                            z15 = z17;
                            eVar3 = eVar11;
                            j2 = j11;
                        }
                    } else {
                        j11 = j2;
                    }
                    y1Var3 = y1Var4;
                    j2 = j11;
                    uVar4 = uVar5;
                    z15 = z17;
                    eVar3 = null;
                } else {
                    eVar3 = null;
                    uVar4 = null;
                    y1Var3 = null;
                    z15 = false;
                }
                if ((j2 & 5243136) != 0) {
                    if (o0VarT4 != null) {
                        long j13 = j2;
                        nVarM4 = o0VarT4.m4();
                        j9 = j13;
                    } else {
                        j9 = j2;
                        nVarM4 = null;
                    }
                    R(8, nVarM4);
                } else {
                    j9 = j2;
                    nVarM4 = null;
                }
                if ((j9 & 5242880) != 0) {
                    m0Var3 = null;
                    mapJ4 = null;
                } else {
                    m0Var3 = null;
                    mapJ4 = null;
                }
                if ((j9 & j6) != 0) {
                    nVar2 = nVarM4;
                    if (o0VarT4 != null) {
                        observableBoolean3 = o0VarT4.W2;
                    } else {
                        observableBoolean3 = null;
                    }
                    m0Var2 = m0Var3;
                    R(14, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j9 & j5) == 0) {
                        in.swiggy.android.discovery.viewmodels.e eVar12 = eVar3;
                        z3 = z16;
                        j2 = j9;
                        y1Var2 = y1Var3;
                        uVar3 = uVar4;
                        i17 = i21;
                        i16 = i19;
                        fVar2 = fVar3;
                        z13 = z14;
                        i15 = i20;
                        eVar2 = eVar12;
                        z12 = z15;
                        i14 = 0;
                    } else {
                        if (o0VarT4 != null) {
                            observableInt3 = o0VarT4.C4;
                        } else {
                            observableInt3 = null;
                        }
                        R(19, observableInt3);
                        if (observableInt3 != null) {
                            z12 = z15;
                            i14 = observableInt3.b;
                            in.swiggy.android.discovery.viewmodels.e eVar13 = eVar3;
                            z3 = z16;
                            j2 = j9;
                            y1Var2 = y1Var3;
                            uVar3 = uVar4;
                            i17 = i21;
                            i16 = i19;
                            fVar2 = fVar3;
                            z13 = z14;
                            i15 = i20;
                            eVar2 = eVar13;
                        } else {
                            in.swiggy.android.discovery.viewmodels.e eVar14 = eVar3;
                            z3 = z16;
                            j2 = j9;
                            y1Var2 = y1Var3;
                            uVar3 = uVar4;
                            i17 = i21;
                            i16 = i19;
                            fVar2 = fVar3;
                            z13 = z14;
                            i15 = i20;
                            eVar2 = eVar14;
                            z12 = z15;
                            i14 = 0;
                        }
                    }
                } else {
                    nVar2 = nVarM4;
                    m0Var2 = m0Var3;
                }
                if ((j9 & j5) == 0) {
                    in.swiggy.android.discovery.viewmodels.e eVar15 = eVar3;
                    z3 = z16;
                    j2 = j9;
                    y1Var2 = y1Var3;
                    uVar3 = uVar4;
                    i17 = i21;
                    i16 = i19;
                    fVar2 = fVar3;
                    z13 = z14;
                    i15 = i20;
                    eVar2 = eVar15;
                    z12 = z15;
                    i14 = 0;
                } else {
                    if (o0VarT4 != null) {
                        observableInt3 = o0VarT4.C4;
                    } else {
                        observableInt3 = null;
                    }
                    R(19, observableInt3);
                    if (observableInt3 != null) {
                        z12 = z15;
                        i14 = observableInt3.b;
                        in.swiggy.android.discovery.viewmodels.e eVar16 = eVar3;
                        z3 = z16;
                        j2 = j9;
                        y1Var2 = y1Var3;
                        uVar3 = uVar4;
                        i17 = i21;
                        i16 = i19;
                        fVar2 = fVar3;
                        z13 = z14;
                        i15 = i20;
                        eVar2 = eVar16;
                    } else {
                        in.swiggy.android.discovery.viewmodels.e eVar17 = eVar3;
                        z3 = z16;
                        j2 = j9;
                        y1Var2 = y1Var3;
                        uVar3 = uVar4;
                        i17 = i21;
                        i16 = i19;
                        fVar2 = fVar3;
                        z13 = z14;
                        i15 = i20;
                        eVar2 = eVar17;
                        z12 = z15;
                        i14 = 0;
                    }
                }
            } else {
                j4 = 5246976;
                j5 = 5767168;
                j6 = 5259264;
                eVar2 = null;
                fVar2 = null;
                uVar3 = null;
                y1Var2 = null;
                mapJ4 = null;
                nVar2 = null;
                m0Var2 = null;
                z3 = false;
                i14 = 0;
                z12 = false;
                i15 = 0;
                z13 = false;
                i16 = 0;
                i17 = 0;
            }
            long j14 = j2;
            if ((j2 & j4) == 0) {
                i18 = 0;
            } else {
                ObservableInt observableInt7 = kVar != null ? kVar.U3 : null;
                R(12, observableInt7);
                if (observableInt7 != null) {
                    i18 = observableInt7.b;
                } else {
                    i18 = 0;
                }
            }
            if ((j14 & 5308416) != 0) {
                qVar = kVar != null ? kVar.W1 : null;
                T(16, qVar);
            } else {
                qVar = null;
            }
            y1Var = y1Var2;
            nVar = nVar2;
            j7 = j14;
            i2 = i18;
            uVar = uVar3;
            map = mapJ4;
            i6 = i17;
            i5 = i16;
            fVar = fVar2;
            z2 = z13;
            i4 = i15;
            z = z12;
            eVar = eVar2;
            uVar2 = uVar6;
            i3 = i14;
            m0Var = m0Var2;
        } else {
            j3 = 5308416;
            j4 = 5246976;
            j5 = 5767168;
            j6 = 5259264;
            j7 = j2;
            qVar = null;
            uVar = null;
            y1Var = null;
            m0Var = null;
            uVar2 = null;
            eVar = null;
            fVar = null;
            map = null;
            nVar = null;
            i2 = 0;
            i3 = 0;
            z = false;
            i4 = 0;
            z2 = false;
            i5 = 0;
            i6 = 0;
            z3 = false;
        }
        if ((j7 & 6334594) != 0) {
            in.swiggy.android.discovery.usecases.c0 c0Var4 = ((j7 & 6291456) == 0 || o0Var == null) ? null : new in.swiggy.android.discovery.usecases.c0(o0Var);
            if ((j7 & 6291458) != 0) {
                c0Var3 = c0Var4;
                ObservableBoolean observableBoolean5 = o0Var != null ? o0Var.s3 : null;
                i7 = i3;
                R(1, observableBoolean5);
                z10 = observableBoolean5 != null ? observableBoolean5.b : false;
                if ((j7 & 6301696) != 0) {
                    if (o0Var != null) {
                        aVar = o0Var.f42917m;
                    } else {
                        aVar = null;
                    }
                    z11 = z10;
                    if (aVar != null) {
                        observableInt2 = aVar.b;
                        observableInt = aVar.f31291a;
                    } else {
                        observableInt = null;
                        observableInt2 = null;
                    }
                    i8 = i4;
                    R(11, observableInt2);
                    R(13, observableInt);
                    if (observableInt2 != null) {
                        i12 = observableInt2.b;
                    } else {
                        i12 = 0;
                    }
                    if (observableInt != null) {
                        i11 = observableInt.b;
                    } else {
                        i11 = 0;
                    }
                } else {
                    z11 = z10;
                    i8 = i4;
                    i11 = 0;
                    i12 = 0;
                }
                if ((j7 & 6291584) != 0) {
                    if (o0Var != null) {
                        observableBoolean2 = o0Var.n3;
                    } else {
                        observableBoolean2 = null;
                    }
                    i13 = i11;
                    R(7, observableBoolean2);
                    z5 = observableBoolean2 != null ? observableBoolean2.b : false;
                    if ((j7 & 6324224) == 0) {
                        i10 = i12;
                        c0Var = c0Var3;
                        z6 = z11;
                        i9 = i13;
                        z4 = false;
                    } else {
                        if (o0Var != null) {
                            observableBoolean = o0Var.p3;
                        } else {
                            observableBoolean = null;
                        }
                        R(15, observableBoolean);
                        if (observableBoolean != null) {
                            z4 = observableBoolean.b;
                            i10 = i12;
                            c0Var = c0Var3;
                            z6 = z11;
                            i9 = i13;
                        } else {
                            i10 = i12;
                            c0Var = c0Var3;
                            z6 = z11;
                            i9 = i13;
                            z4 = false;
                        }
                    }
                } else {
                    i13 = i11;
                }
                if ((j7 & 6324224) == 0) {
                    i10 = i12;
                    c0Var = c0Var3;
                    z6 = z11;
                    i9 = i13;
                    z4 = false;
                } else {
                    if (o0Var != null) {
                        observableBoolean = o0Var.p3;
                    } else {
                        observableBoolean = null;
                    }
                    R(15, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                        i10 = i12;
                        c0Var = c0Var3;
                        z6 = z11;
                        i9 = i13;
                    } else {
                        i10 = i12;
                        c0Var = c0Var3;
                        z6 = z11;
                        i9 = i13;
                        z4 = false;
                    }
                }
            } else {
                i7 = i3;
                c0Var3 = c0Var4;
            }
            if ((j7 & 6301696) != 0) {
                if (o0Var != null) {
                    aVar = o0Var.f42917m;
                } else {
                    aVar = null;
                }
                z11 = z10;
                if (aVar != null) {
                    observableInt2 = aVar.b;
                    observableInt = aVar.f31291a;
                } else {
                    observableInt = null;
                    observableInt2 = null;
                }
                i8 = i4;
                R(11, observableInt2);
                R(13, observableInt);
                if (observableInt2 != null) {
                    i12 = observableInt2.b;
                } else {
                    i12 = 0;
                }
                if (observableInt != null) {
                    i11 = observableInt.b;
                } else {
                    i11 = 0;
                }
            } else {
                z11 = z10;
                i8 = i4;
                i11 = 0;
                i12 = 0;
            }
            if ((j7 & 6291584) != 0) {
                if (o0Var != null) {
                    observableBoolean2 = o0Var.n3;
                } else {
                    observableBoolean2 = null;
                }
                i13 = i11;
                R(7, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j7 & 6324224) == 0) {
                    i10 = i12;
                    c0Var = c0Var3;
                    z6 = z11;
                    i9 = i13;
                    z4 = false;
                } else {
                    if (o0Var != null) {
                        observableBoolean = o0Var.p3;
                    } else {
                        observableBoolean = null;
                    }
                    R(15, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                        i10 = i12;
                        c0Var = c0Var3;
                        z6 = z11;
                        i9 = i13;
                    } else {
                        i10 = i12;
                        c0Var = c0Var3;
                        z6 = z11;
                        i9 = i13;
                        z4 = false;
                    }
                }
            } else {
                i13 = i11;
            }
            if ((j7 & 6324224) == 0) {
                i10 = i12;
                c0Var = c0Var3;
                z6 = z11;
                i9 = i13;
                z4 = false;
            } else {
                if (o0Var != null) {
                    observableBoolean = o0Var.p3;
                } else {
                    observableBoolean = null;
                }
                R(15, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                    i10 = i12;
                    c0Var = c0Var3;
                    z6 = z11;
                    i9 = i13;
                } else {
                    i10 = i12;
                    c0Var = c0Var3;
                    z6 = z11;
                    i9 = i13;
                    z4 = false;
                }
            }
        } else {
            i7 = i3;
            z = z;
            i8 = i4;
            c0Var = null;
            z4 = false;
            z5 = false;
            z6 = false;
            i9 = 0;
            i10 = 0;
        }
        if ((j7 & 16777216) != 0) {
            ObservableInt observableInt8 = y1Var != null ? y1Var.f43031k : null;
            c0Var2 = c0Var;
            R(6, observableInt8);
            z7 = (observableInt8 != null ? observableInt8.b : 0) == 0;
            j8 = j7 & 5242960;
            if (j8 != 0) {
                if (!z) {
                    z7 = false;
                }
                z8 = z7;
            } else {
                z8 = false;
            }
            if ((j7 & 5505024) != 0) {
                this.w.Z(eVar);
            }
            if (j8 != 0) {
                com.facebook.appevents.c.z0(this.x.f10142e, z8);
            }
            if ((j7 & 5373952) != 0) {
                this.x.Z(uVar);
            }
            if ((j7 & j4) != 0) {
                kotlin.jvm.internal.m.Y(this.y, i2);
            }
            if ((j7 & 5242880) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.C0(this.y, uVar2);
                in.swiggy.android.commonapp.bindingadapters.c.o0(this.y, m0Var);
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.y, map, true, false, null, null, 0, 0, null, false, null);
            }
            if ((j7 & 5242884) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.B0(this.y, i5);
            }
            if ((j7 & j3) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, qVar);
            }
            if ((j7 & 5242881) != 0) {
                in.swiggy.android.mxn.bindingadapters.w.u(this.y, fVar, z2);
            }
            if ((j7 & 5243936) != 0) {
                in.swiggy.android.foodcartcommons.services.c.R(this.y, i6, i8);
            }
            if ((j7 & j5) != 0) {
                in.swiggy.android.commonapp.bindingadapters.c.l0(this.y, i7, false);
            }
            if ((j7 & 5242896) != 0) {
                com.facebook.appevents.c.z0(this.z, z);
            }
            if ((j7 & j6) != 0) {
                if (this.A.m()) {
                    z9 = z3;
                } else {
                    z9 = z3;
                    com.facebook.appevents.c.z0((ViewStub) this.A.f6552a, z9);
                }
                if (this.A.m()) {
                    ((androidx.databinding.z) this.A.b).N(96, Boolean.valueOf(z9));
                }
                com.facebook.appevents.c.z0(this.E, z9);
            }
            if ((j7 & 5243136) != 0 && this.A.m()) {
                ((androidx.databinding.z) this.A.b).N(225, nVar);
            }
            if ((j7 & 6291584) != 0) {
                this.B.setEnabled(z5);
            }
            if ((j7 & 6291458) != 0) {
                com.facebook.appevents.c.z0(this.B, z6);
            }
            if ((j7 & 6324224) != 0) {
                in.swiggy.android.menu.header.s.J(this.B, z4);
            }
            if ((j7 & 6291456) != 0) {
                in.swiggy.android.menu.header.s.I(this.B, c0Var2);
            }
            if ((j7 & 6301696) != 0) {
                com.facebook.appevents.c.p0(this.B, i9, i10);
            }
            this.w.h();
            this.x.h();
            zVar = (androidx.databinding.z) this.A.b;
            if (zVar != null) {
                zVar.h();
            }
        }
        c0Var2 = c0Var;
        j8 = j7 & 5242960;
        if (j8 != 0) {
            if (!z) {
                z7 = false;
            }
            z8 = z7;
        } else {
            z8 = false;
        }
        if ((j7 & 5505024) != 0) {
            this.w.Z(eVar);
        }
        if (j8 != 0) {
            com.facebook.appevents.c.z0(this.x.f10142e, z8);
        }
        if ((j7 & 5373952) != 0) {
            this.x.Z(uVar);
        }
        if ((j7 & j4) != 0) {
            kotlin.jvm.internal.m.Y(this.y, i2);
        }
        if ((j7 & 5242880) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.C0(this.y, uVar2);
            in.swiggy.android.commonapp.bindingadapters.c.o0(this.y, m0Var);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.y, map, true, false, null, null, 0, 0, null, false, null);
        }
        if ((j7 & 5242884) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.B0(this.y, i5);
        }
        if ((j7 & j3) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, qVar);
        }
        if ((j7 & 5242881) != 0) {
            in.swiggy.android.mxn.bindingadapters.w.u(this.y, fVar, z2);
        }
        if ((j7 & 5243936) != 0) {
            in.swiggy.android.foodcartcommons.services.c.R(this.y, i6, i8);
        }
        if ((j7 & j5) != 0) {
            in.swiggy.android.commonapp.bindingadapters.c.l0(this.y, i7, false);
        }
        if ((j7 & 5242896) != 0) {
            com.facebook.appevents.c.z0(this.z, z);
        }
        if ((j7 & j6) != 0) {
            if (this.A.m()) {
                z9 = z3;
                com.facebook.appevents.c.z0((ViewStub) this.A.f6552a, z9);
            } else {
                z9 = z3;
            }
            if (this.A.m()) {
                ((androidx.databinding.z) this.A.b).N(96, Boolean.valueOf(z9));
            }
            com.facebook.appevents.c.z0(this.E, z9);
        }
        if ((j7 & 5243136) != 0) {
            ((androidx.databinding.z) this.A.b).N(225, nVar);
        }
        if ((j7 & 6291584) != 0) {
            this.B.setEnabled(z5);
        }
        if ((j7 & 6291458) != 0) {
            com.facebook.appevents.c.z0(this.B, z6);
        }
        if ((j7 & 6324224) != 0) {
            in.swiggy.android.menu.header.s.J(this.B, z4);
        }
        if ((j7 & 6291456) != 0) {
            in.swiggy.android.menu.header.s.I(this.B, c0Var2);
        }
        if ((j7 & 6301696) != 0) {
            com.facebook.appevents.c.p0(this.B, i9, i10);
        }
        this.w.h();
        this.x.h();
        zVar = (androidx.databinding.z) this.A.b;
        if (zVar != null) {
            zVar.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.F != 0) {
                    return true;
                }
                return this.w.p() || this.x.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.F = 4194304L;
        }
        this.w.t();
        this.x.t();
        C();
    }
}
