package in.swiggy.android.track.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.maps.MapView;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import in.swiggy.android.track.views.ClippedRelativeLayout;
import in.swiggy.android.track.views.LockableFrameLayout;
import in.swiggy.android.track.views.RefreshAnimationView;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends androidx.databinding.z {
    public static final androidx.work.impl.model.z c0;
    public static final SparseIntArray p0;
    public final androidx.compose.runtime.internal.b A;
    public final k B;
    public final androidx.compose.runtime.internal.b C;
    public final androidx.compose.runtime.internal.b D;
    public final MapView E;
    public final ConstraintLayout F;
    public final View G;
    public final View H;
    public final t I;
    public final androidx.compose.runtime.internal.b J;
    public final ClippedRelativeLayout K;
    public final FrameLayout L;
    public final androidx.compose.runtime.internal.b M;
    public final SwiggyCommonRecyclerView N;
    public final RefreshAnimationView O;
    public final View P;
    public final FrameLayout Q;
    public final b0 R;
    public final LockableFrameLayout S;
    public final CoordinatorLayout T;
    public final j0 U;
    public final j0 V;
    public in.swiggy.android.track.v4.viewmodels.p W;
    public g X;
    public in.swiggy.android.splash_revamped.databinding.c Y;
    public long Z;
    public final androidx.compose.runtime.internal.b w;
    public final androidx.compose.runtime.internal.b x;
    public final RelativeLayout y;
    public final androidx.compose.runtime.internal.b z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(26);
        c0 = zVar;
        int i2 = in.swiggy.android.track.k.track_v4_toolbar;
        zVar.Q(0, new String[]{"track_v4_toolbar", "track_v4_toolbar"}, new int[]{11, 12}, new int[]{i2, i2});
        zVar.Q(1, new String[]{"track_immersive_ads_container", "item_ads_marker_fab"}, new int[]{8, 9}, new int[]{in.swiggy.android.track.k.track_immersive_ads_container, in.swiggy.android.track.k.item_ads_marker_fab});
        zVar.Q(3, new String[]{"map_overlay_layout"}, new int[]{10}, new int[]{in.swiggy.android.track.k.map_overlay_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        p0 = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.track.j.shimmer_layout, 7);
        sparseIntArray.put(in.swiggy.android.track.j.circular_progress_layout, 6);
        sparseIntArray.put(in.swiggy.android.track.j.mapViewContainer, 13);
        sparseIntArray.put(in.swiggy.android.track.j.map, 14);
        sparseIntArray.put(in.swiggy.android.track.j.map_placeholder_image, 15);
        sparseIntArray.put(in.swiggy.android.track.j.mapOverlay, 16);
        sparseIntArray.put(in.swiggy.android.track.j.mapsHolder, 17);
        sparseIntArray.put(in.swiggy.android.track.j.map_curtain, 18);
        sparseIntArray.put(in.swiggy.android.track.j.bottomsheet, 19);
        sparseIntArray.put(in.swiggy.android.track.j.bottom_sticky_widget, 20);
        sparseIntArray.put(in.swiggy.android.track.j.bottomMediaSheetStub, 21);
        sparseIntArray.put(in.swiggy.android.track.j.productExpiryAlertStub, 22);
        sparseIntArray.put(in.swiggy.android.track.j.floatyWidgetStub, 23);
        sparseIntArray.put(in.swiggy.android.track.j.im_native_cart_layout, 24);
        sparseIntArray.put(in.swiggy.android.track.j.error_layout_stub, 25);
    }

    public h(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 26, c0, p0);
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[21]);
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[20]);
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[19];
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[6]);
        androidx.compose.runtime.internal.b bVar4 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[25]);
        k kVar = (k) objArrX[9];
        androidx.compose.runtime.internal.b bVar5 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[23]);
        androidx.compose.runtime.internal.b bVar6 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[24]);
        MapView mapView = (MapView) objArrX[14];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        View view2 = (View) objArrX[18];
        View view3 = (View) objArrX[16];
        t tVar = (t) objArrX[10];
        androidx.compose.runtime.internal.b bVar7 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[15]);
        ClippedRelativeLayout clippedRelativeLayout = (ClippedRelativeLayout) objArrX[13];
        FrameLayout frameLayout = (FrameLayout) objArrX[17];
        androidx.compose.runtime.internal.b bVar8 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[22]);
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[4];
        RefreshAnimationView refreshAnimationView = (RefreshAnimationView) objArrX[2];
        View view4 = (View) objArrX[7];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[5];
        b0 b0Var = (b0) objArrX[8];
        LockableFrameLayout lockableFrameLayout = (LockableFrameLayout) objArrX[0];
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrX[3];
        j0 j0Var = (j0) objArrX[11];
        j0 j0Var2 = (j0) objArrX[12];
        super(18, view, gVar);
        this.w = bVar;
        this.x = bVar2;
        this.y = relativeLayout;
        this.z = bVar3;
        this.A = bVar4;
        this.B = kVar;
        this.C = bVar5;
        this.D = bVar6;
        this.E = mapView;
        this.F = constraintLayout;
        this.G = view2;
        this.H = view3;
        this.I = tVar;
        this.J = bVar7;
        this.K = clippedRelativeLayout;
        this.L = frameLayout;
        this.M = bVar8;
        this.N = swiggyCommonRecyclerView;
        this.O = refreshAnimationView;
        this.P = view4;
        this.Q = frameLayout2;
        this.R = b0Var;
        this.S = lockableFrameLayout;
        this.T = coordinatorLayout;
        this.U = j0Var;
        this.V = j0Var2;
        this.Z = -1L;
        bVar.f6555e = this;
        bVar2.f6555e = this;
        bVar3.f6555e = this;
        bVar4.f6555e = this;
        if (kVar != null) {
            kVar.f10148k = this;
        }
        bVar5.f6555e = this;
        bVar6.f6555e = this;
        constraintLayout.setTag(null);
        if (tVar != null) {
            tVar.f10148k = this;
        }
        bVar7.f6555e = this;
        bVar8.f6555e = this;
        swiggyCommonRecyclerView.setTag(null);
        refreshAnimationView.setTag(null);
        frameLayout2.setTag(null);
        if (b0Var != null) {
            b0Var.f10148k = this;
        }
        lockableFrameLayout.setTag(null);
        coordinatorLayout.setTag(null);
        if (j0Var != null) {
            j0Var.f10148k = this;
        }
        if (j0Var2 != null) {
            j0Var2.f10148k = this;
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
                    this.Z |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 131072;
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
        this.R.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
        this.I.J(lifecycleOwner);
        this.U.J(lifecycleOwner);
        this.V.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.W = (in.swiggy.android.track.v4.viewmodels.p) obj;
        synchronized (this) {
            this.Z |= 262144;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:160:0x0294 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x0296  */
    /* JADX WARN: Code duplicated, block: B:163:0x029b  */
    /* JADX WARN: Code duplicated, block: B:166:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:167:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:171:0x02b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:172:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:174:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:177:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:178:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:180:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:183:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:185:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:187:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:190:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:191:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:194:0x0324  */
    /* JADX WARN: Code duplicated, block: B:243:0x03fe A[PHI: r57
  0x03fe: PHI (r57v3 long) = (r57v2 long), (r57v6 long) binds: [B:230:0x03e2, B:239:0x03f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ea  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        Boolean bool;
        in.swiggy.android.mxn.grid.helpers.f fVar;
        androidx.databinding.q qVar;
        in.swiggy.android.commonsui.analytics.d dVar;
        Boolean boolValueOf;
        in.swiggy.android.track.v4.usecase.forceRefresh.a aVar;
        g gVar;
        in.swiggy.android.listingkit.f fVar2;
        in.swiggy.android.listingkit.c cVar;
        BusinessLine businessLineP;
        in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar;
        in.swiggy.android.splash_revamped.databinding.c cVar2;
        long j6;
        boolean z;
        boolean zG;
        int iF;
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean zG2;
        boolean z5;
        boolean zG3;
        in.swiggy.android.track.v4.viewmodels.widgetvm.g gVar2;
        HashMap map;
        int i4;
        boolean zG4;
        int i5;
        in.swiggy.android.mxn.grid.helpers.f fVar3;
        in.swiggy.android.mxn.grid.helpers.f fVar4;
        long j7;
        boolean z6;
        Boolean bool2;
        ObservableField observableField;
        Integer num;
        MutableLiveData mutableLiveData;
        Boolean bool3;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveData3;
        in.swiggy.android.mxn.grid.helpers.f fVar5;
        in.swiggy.android.track.v4.usecase.forceRefresh.a aVar2;
        kotlinx.coroutines.flow.e0 e0Var;
        in.swiggy.android.splash_revamped.databinding.c cVar3;
        synchronized (this) {
            j2 = this.Z;
            this.Z = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.p pVar = this.W;
        int i6 = 0;
        if ((974191 & j2) != 0) {
            if ((j2 & 786432) == 0 || pVar == null) {
                j3 = 819200;
                j4 = 790528;
                j5 = 788480;
                dVar = null;
                gVar2 = null;
                gVar = null;
                fVar2 = null;
                businessLineP = null;
                map = null;
                cVar = null;
                i3 = 0;
            } else {
                dVar = (in.swiggy.android.commonsui.analytics.d) pVar.l2.getF87262a();
                j3 = 819200;
                gVar = this.X;
                if (gVar == null) {
                    gVar = new g(i6);
                    this.X = gVar;
                }
                gVar.b = pVar;
                fVar2 = (in.swiggy.android.listingkit.f) pVar.k2.getF87262a();
                j4 = 790528;
                TrackOrderType trackOrderType = pVar.f67600e.b;
                in.swiggy.android.commons.utils.a aVar3 = pVar.R;
                if (aVar3 == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                businessLineP = androidx.camera.core.impl.utils.executor.i.P(trackOrderType, ((in.swiggy.android.dependencyconfig.d) aVar3).a());
                map = (HashMap) pVar.o2.getF87262a();
                j5 = 788480;
                cVar = pVar.p2;
                gVar2 = pVar.x1;
                i3 = pVar.c1;
            }
            if ((j2 & 786434) != 0) {
                MutableLiveData mutableLiveData4 = pVar != null ? pVar.C1 : null;
                O(1, mutableLiveData4);
                boolean zG5 = androidx.databinding.z.G(mutableLiveData4 != null ? (Boolean) mutableLiveData4.getValue() : null);
                z2 = !zG5;
                boolValueOf = Boolean.valueOf(zG5);
            } else {
                boolValueOf = null;
                z2 = false;
            }
            if ((j2 & 786436) == 0) {
                hVar = null;
            } else {
                ObservableField observableField2 = pVar != null ? pVar.y1 : null;
                R(2, observableField2);
                if (observableField2 != null) {
                    hVar = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) observableField2.e();
                } else {
                    hVar = null;
                }
            }
            if ((j2 & 786464) != 0) {
                qVar = pVar != null ? pVar.g2 : null;
                T(5, qVar);
            } else {
                qVar = null;
            }
            if ((j2 & 786760) != 0) {
                dagger.a aVarL4 = pVar != null ? pVar.l4() : null;
                in.swiggy.android.track.v4.usecase.forceRefresh.b bVar = aVarL4 != null ? (in.swiggy.android.track.v4.usecase.forceRefresh.b) aVarL4.get() : null;
                if ((j2 & 786440) != 0) {
                    if (bVar != null) {
                        kotlinx.coroutines.flow.e0 e0Var2 = bVar.f67342h;
                        in.swiggy.android.splash_revamped.databinding.c cVar4 = this.Y;
                        if (cVar4 == null) {
                            cVar4 = new in.swiggy.android.splash_revamped.databinding.c(4);
                            this.Y = cVar4;
                        }
                        cVar4.b = bVar;
                        e0Var = e0Var2;
                        cVar3 = cVar4;
                    } else {
                        e0Var = null;
                        cVar3 = null;
                    }
                    androidx.databinding.b0.a(this, 3, e0Var);
                    aVar2 = e0Var != null ? (in.swiggy.android.track.v4.usecase.forceRefresh.a) e0Var.f87960a.getValue() : null;
                    cVar2 = cVar3;
                } else {
                    aVar2 = null;
                    cVar2 = null;
                }
                long j8 = j2 & 786496;
                aVar = aVar2;
                if (j8 != 0) {
                    ObservableBoolean observableBoolean = bVar != null ? bVar.f67345k : null;
                    R(6, observableBoolean);
                    boolean z7 = observableBoolean != null ? observableBoolean.b : false;
                    if (j8 != 0) {
                        j2 |= z7 ? 33554432L : 16777216L;
                    }
                    long j9 = j2;
                    i2 = z7 ? 0 : 8;
                    j2 = j9;
                } else {
                    j2 = j2;
                    i2 = 0;
                }
                if ((j2 & 786688) != 0) {
                    kotlinx.coroutines.flow.e0 e0Var3 = bVar != null ? bVar.f67340f : null;
                    long j10 = j2;
                    androidx.databinding.b0.a(this, 8, e0Var3);
                    zG3 = androidx.databinding.z.G(e0Var3 != null ? (Boolean) e0Var3.f87960a.getValue() : null);
                    j2 = j10;
                } else {
                    zG3 = false;
                }
            } else {
                aVar = null;
                cVar2 = null;
                zG3 = false;
                i2 = 0;
            }
            long j11 = j2 & 787456;
            long j12 = j2;
            if (j11 != 0) {
                in.swiggy.android.track.v4.data.immersiveads.model.a aVar4 = pVar != null ? pVar.K2 : null;
                boolean zC = aVar4 != null ? aVar4.c() : false;
                if (j11 != 0) {
                    z4 = zC;
                    j2 = j12 | (zC ? 536870912L : 268435456L);
                } else {
                    z4 = zC;
                    j2 = j12;
                }
            } else {
                z4 = false;
            }
            long j13 = j2;
            if ((j2 & 802816) != 0) {
                if (pVar != null) {
                    in.swiggy.android.mxn.grid.helpers.f fVar6 = pVar.i2;
                    mutableLiveData3 = pVar.h2;
                    fVar5 = fVar6;
                } else {
                    mutableLiveData3 = null;
                    fVar5 = null;
                }
                O(14, mutableLiveData3);
                zG = androidx.databinding.z.G(mutableLiveData3 != null ? (Boolean) mutableLiveData3.getValue() : null);
                fVar4 = fVar5;
            } else {
                fVar4 = null;
                zG = false;
            }
            long j14 = j13 & 787457;
            fVar = fVar4;
            if (j14 != 0) {
                MutableLiveData mutableLiveData5 = pVar != null ? pVar.A0 : null;
                O(10, mutableLiveData5);
                boolean zG6 = androidx.databinding.z.G(mutableLiveData5 != null ? (Boolean) mutableLiveData5.getValue() : null);
                if (j14 != 0) {
                    j13 = zG6 ? j13 | 8388608 : j13 | 4194304;
                }
                z3 = zG6;
                j7 = j13;
            } else {
                j7 = j13;
                z3 = false;
            }
            if ((j7 & j5) != 0) {
                j6 = j7;
                ObservableBoolean observableBoolean2 = pVar != null ? pVar.j2 : null;
                R(11, observableBoolean2);
                z6 = observableBoolean2 != null ? observableBoolean2.b : false;
                if ((j6 & j4) != 0) {
                    if (pVar != null) {
                        mutableLiveData2 = pVar.Y1;
                    } else {
                        mutableLiveData2 = null;
                    }
                    z = z6;
                    O(12, mutableLiveData2);
                    if (mutableLiveData2 != null) {
                        bool2 = (Boolean) mutableLiveData2.getValue();
                    }
                    if ((j6 & j3) != 0) {
                        if (pVar != null) {
                            mutableLiveData = pVar.C0;
                        } else {
                            mutableLiveData = null;
                        }
                        O(15, mutableLiveData);
                        if (mutableLiveData != null) {
                            bool3 = (Boolean) mutableLiveData.getValue();
                        } else {
                            bool3 = null;
                        }
                        zG2 = androidx.databinding.z.G(bool3);
                        z5 = !zG2;
                    } else {
                        zG2 = false;
                        z5 = false;
                    }
                    if ((j6 & 917504) != 0) {
                        if (pVar != null) {
                            observableField = pVar.W2;
                        } else {
                            observableField = null;
                        }
                        R(17, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    bool = bool2;
                } else {
                    z = z6;
                }
                bool2 = null;
                if ((j6 & j3) != 0) {
                    if (pVar != null) {
                        mutableLiveData = pVar.C0;
                    } else {
                        mutableLiveData = null;
                    }
                    O(15, mutableLiveData);
                    if (mutableLiveData != null) {
                        bool3 = (Boolean) mutableLiveData.getValue();
                    } else {
                        bool3 = null;
                    }
                    zG2 = androidx.databinding.z.G(bool3);
                    z5 = !zG2;
                } else {
                    zG2 = false;
                    z5 = false;
                }
                if ((j6 & 917504) != 0) {
                    if (pVar != null) {
                        observableField = pVar.W2;
                    } else {
                        observableField = null;
                    }
                    R(17, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                bool = bool2;
            } else {
                j6 = j7;
            }
            if ((j6 & j4) != 0) {
                if (pVar != null) {
                    mutableLiveData2 = pVar.Y1;
                } else {
                    mutableLiveData2 = null;
                }
                z = z6;
                O(12, mutableLiveData2);
                if (mutableLiveData2 != null) {
                    bool2 = (Boolean) mutableLiveData2.getValue();
                }
                if ((j6 & j3) != 0) {
                    if (pVar != null) {
                        mutableLiveData = pVar.C0;
                    } else {
                        mutableLiveData = null;
                    }
                    O(15, mutableLiveData);
                    if (mutableLiveData != null) {
                        bool3 = (Boolean) mutableLiveData.getValue();
                    } else {
                        bool3 = null;
                    }
                    zG2 = androidx.databinding.z.G(bool3);
                    z5 = !zG2;
                } else {
                    zG2 = false;
                    z5 = false;
                }
                if ((j6 & 917504) != 0) {
                    if (pVar != null) {
                        observableField = pVar.W2;
                    } else {
                        observableField = null;
                    }
                    R(17, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                bool = bool2;
            } else {
                z = z6;
            }
            bool2 = null;
            if ((j6 & j3) != 0) {
                if (pVar != null) {
                    mutableLiveData = pVar.C0;
                } else {
                    mutableLiveData = null;
                }
                O(15, mutableLiveData);
                if (mutableLiveData != null) {
                    bool3 = (Boolean) mutableLiveData.getValue();
                } else {
                    bool3 = null;
                }
                zG2 = androidx.databinding.z.G(bool3);
                z5 = !zG2;
            } else {
                zG2 = false;
                z5 = false;
            }
            if ((j6 & 917504) != 0) {
                if (pVar != null) {
                    observableField = pVar.W2;
                } else {
                    observableField = null;
                }
                R(17, observableField);
                if (observableField != null) {
                    num = (Integer) observableField.e();
                } else {
                    num = null;
                }
                iF = androidx.databinding.z.F(num);
            } else {
                iF = 0;
            }
            bool = bool2;
        } else {
            j3 = 819200;
            j4 = 790528;
            j5 = 788480;
            bool = null;
            fVar = null;
            qVar = null;
            dVar = null;
            boolValueOf = null;
            aVar = null;
            gVar = null;
            fVar2 = null;
            cVar = null;
            businessLineP = null;
            hVar = null;
            cVar2 = null;
            j6 = j2;
            z = false;
            zG = false;
            iF = 0;
            i2 = 0;
            i3 = 0;
            z2 = false;
            z3 = false;
            z4 = false;
            zG2 = false;
            z5 = false;
            zG3 = false;
            gVar2 = null;
            map = null;
        }
        long j15 = j6 & 787456;
        if (j15 != 0) {
            boolean z8 = z4 ? z3 : false;
            if (j15 != 0) {
                j6 |= z8 ? 2097152L : FileUtils.ONE_MB;
            }
            i4 = z8 ? 2 : 1;
        } else {
            i4 = 0;
        }
        if ((j6 & 8388608) != 0) {
            in.swiggy.android.track.v4.viewmodels.widgetvm.g gVar3 = pVar != null ? pVar.x1 : gVar2;
            ObservableField observableField3 = gVar3 != null ? gVar3.f67700e : null;
            gVar2 = gVar3;
            R(0, observableField3);
            zG4 = androidx.databinding.z.G(observableField3 != null ? (Boolean) observableField3.e() : null);
        } else {
            zG4 = false;
        }
        in.swiggy.android.track.v4.viewmodels.widgetvm.g gVar4 = gVar2;
        long j16 = j6 & 787457;
        if (j16 == 0) {
            i5 = 0;
        } else {
            if (!z3) {
                zG4 = false;
            }
            if (j16 != 0) {
                j6 |= zG4 ? 134217728L : 67108864L;
            }
            if (zG4) {
                i5 = 0;
            } else {
                i5 = 8;
            }
        }
        long j17 = j6;
        if ((j17 & j4) != 0) {
            fVar3 = fVar;
            if (!this.z.m()) {
                kotlin.jvm.internal.m.e((ViewStub) this.z.f6552a, bool);
            }
        } else {
            fVar3 = fVar;
        }
        if ((j17 & 786434) != 0) {
            kotlin.jvm.internal.m.e(this.F, Boolean.valueOf(z2));
            kotlin.jvm.internal.m.e(this.N, Boolean.valueOf(z2));
            kotlin.jvm.internal.m.e(this.Q, boolValueOf);
            kotlin.jvm.internal.m.e(this.V.f10142e, Boolean.valueOf(z2));
        }
        if ((j17 & 787457) != 0) {
            kotlin.jvm.internal.m.d(this.I.f10142e, i5);
        }
        if ((j17 & 786432) != 0) {
            this.I.Z(gVar4);
            in.swiggy.android.commonsui.bindingadapters.g.o0(this.N, fVar2);
            in.swiggy.android.commonsui.bindingadapters.u.B(this.N, dVar);
            in.swiggy.android.mvvm.bindingadapters.b.x0(this.N, cVar);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.N, map, true, false, null, null, 0, 0, businessLineP, false, null);
            com.facebook.appevents.c.o0(this.O, gVar);
            kotlin.jvm.internal.m.j0(this.T, i3);
            this.U.Z(pVar);
            this.V.Z(pVar);
        }
        if ((j17 & 787456) != 0 && androidx.databinding.z.p >= 9) {
            this.N.setOverScrollMode(i4);
        }
        if ((j17 & j5) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.l(this.N, z);
            SwiggyCommonRecyclerView swiggyCommonRecyclerView = this.N;
            int i7 = in.swiggy.android.mxn.bindingadapters.w.f58362a;
            swiggyCommonRecyclerView.getClass();
            if (z) {
                Object tag = swiggyCommonRecyclerView.getTag(-999);
                in.swiggy.android.mxn.grid.helpers.f fVar7 = tag instanceof in.swiggy.android.mxn.grid.helpers.f ? (in.swiggy.android.mxn.grid.helpers.f) tag : null;
                if (fVar7 != null) {
                    fVar7.r(swiggyCommonRecyclerView, true);
                }
            }
        }
        if ((j17 & 786464) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.N, qVar);
        }
        if ((j17 & 802816) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.q0(this.N, zG);
            in.swiggy.android.mxn.bindingadapters.w.u(this.N, fVar3, zG);
        }
        if ((j17 & 917504) != 0) {
            kotlin.jvm.internal.m.j0(this.O, iF);
        }
        if ((j17 & 786496) != 0) {
            kotlin.jvm.internal.m.d(this.O, i2);
        }
        if ((j17 & 786688) != 0) {
            RefreshAnimationView refreshAnimationView = this.O;
            refreshAnimationView.getClass();
            if (zG3 && !refreshAnimationView.f67879f) {
                refreshAnimationView.f67879f = true;
                refreshAnimationView.f67878e = 0;
                refreshAnimationView.a();
            }
        }
        if ((j17 & 786440) != 0) {
            RefreshAnimationView refreshAnimationView2 = this.O;
            refreshAnimationView2.getClass();
            if (aVar != 0) {
                refreshAnimationView2.f67880g = aVar;
                refreshAnimationView2.f67881h = cVar2;
            }
        }
        if ((j17 & 786436) != 0) {
            this.R.Z(hVar);
        }
        if ((j17 & 524288) != 0) {
            kotlin.jvm.internal.u.h(this.S, false, true, false);
        }
        if ((j17 & j3) != 0) {
            View view = this.U.f10142e;
            view.getClass();
            if (z5) {
                view.animate().setInterpolator(new AccelerateInterpolator()).setDuration(200L).alpha(1.0f).setListener(new in.swiggy.android.nux.bindingadapter.b(view, 5));
            } else {
                view.animate().setInterpolator(new DecelerateInterpolator()).setDuration(200L).alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setListener(new in.swiggy.android.nux.bindingadapter.b(view, 6));
            }
            View view2 = this.V.f10142e;
            view2.getClass();
            View viewFindViewById = view2.findViewById(in.swiggy.android.track.j.toolbar_container);
            viewFindViewById.getClass();
            in.swiggy.android.instamart_widgets.di.b.X(viewFindViewById, view2.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_56dp));
            if (zG2) {
                view2.animate().setInterpolator(new DecelerateInterpolator()).setDuration(200L).alpha(1.0f).setListener(new in.swiggy.android.nux.bindingadapter.b(view2, 7));
            } else {
                view2.animate().setInterpolator(new DecelerateInterpolator()).setDuration(500L).alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setListener(new in.swiggy.android.nux.bindingadapter.b(view2, 8));
            }
        }
        this.R.h();
        this.B.h();
        this.I.h();
        this.U.h();
        this.V.h();
        androidx.databinding.z zVar = (androidx.databinding.z) this.w.b;
        if (zVar != null) {
            zVar.h();
        }
        androidx.databinding.z zVar2 = (androidx.databinding.z) this.x.b;
        if (zVar2 != null) {
            zVar2.h();
        }
        androidx.databinding.z zVar3 = (androidx.databinding.z) this.z.b;
        if (zVar3 != null) {
            zVar3.h();
        }
        androidx.databinding.z zVar4 = (androidx.databinding.z) this.A.b;
        if (zVar4 != null) {
            zVar4.h();
        }
        androidx.databinding.z zVar5 = (androidx.databinding.z) this.C.b;
        if (zVar5 != null) {
            zVar5.h();
        }
        androidx.databinding.z zVar6 = (androidx.databinding.z) this.D.b;
        if (zVar6 != null) {
            zVar6.h();
        }
        androidx.databinding.z zVar7 = (androidx.databinding.z) this.J.b;
        if (zVar7 != null) {
            zVar7.h();
        }
        androidx.databinding.z zVar8 = (androidx.databinding.z) this.M.b;
        if (zVar8 != null) {
            zVar8.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.Z != 0) {
                    return true;
                }
                return this.R.p() || this.B.p() || this.I.p() || this.U.p() || this.V.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.Z = 524288L;
        }
        this.R.t();
        this.B.t();
        this.I.t();
        this.U.t();
        this.V.t();
        C();
    }
}
