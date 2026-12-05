package in.swiggy.android.widget.stackedDiscovery.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.databinding.g;
import androidx.databinding.q;
import androidx.databinding.z;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.instamart_widgets_kit.bindingadapters.i;
import in.swiggy.android.mxn.bindingadapters.w;
import in.swiggy.android.widget.stackedDiscovery.viewmodels.h;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends z {
    public static final SparseIntArray B;
    public long A;
    public final SwiggyCommonRecyclerView w;
    public final FrameLayout x;
    public final View y;
    public h z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.widget.stackedDiscovery.b.selected_background_layout, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(9, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, B);
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[2];
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        View view2 = (View) objArrX[3];
        this.w = swiggyCommonRecyclerView;
        this.x = frameLayout;
        this.y = view2;
        this.A = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
        swiggyCommonRecyclerView.setTag(null);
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
                    this.A |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 256;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((h) obj);
        return true;
    }

    public final void Z(h hVar) {
        this.z = hVar;
        synchronized (this) {
            this.A |= 512;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0127  */
    /* JADX WARN: Code duplicated, block: B:101:0x0132  */
    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00db  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:87:0x0102  */
    /* JADX WARN: Code duplicated, block: B:90:0x0109  */
    /* JADX WARN: Code duplicated, block: B:91:0x0110  */
    /* JADX WARN: Code duplicated, block: B:94:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0119  */
    /* JADX WARN: Code duplicated, block: B:97:0x011e  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        float f2;
        Pair pair;
        int i2;
        float f3;
        boolean z;
        in.swiggy.android.widget.clustercard.h hVar;
        boolean z2;
        boolean z3;
        in.swiggy.android.instamart_widgets_kit.utils.a aVar;
        in.swiggy.android.listingkit.f fVar;
        int i3;
        boolean z4;
        boolean z5;
        q qVar;
        in.swiggy.android.instamart_widgets_kit.utils.a aVar2;
        in.swiggy.android.listingkit.f fVar2;
        float f4;
        boolean z6;
        int i4;
        float f5;
        float f6;
        ObservableBoolean observableBoolean;
        ObservableField observableField;
        ObservableFloat observableFloat;
        ObservableInt observableInt;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        h hVar2 = this.z;
        if ((2047 & j2) != 0) {
            if ((j2 & 1553) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean2 = hVar2 != null ? hVar2.t : null;
                R(0, observableBoolean2);
                if (observableBoolean2 != null) {
                    z = observableBoolean2.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & 1536) == 0 || hVar2 == null) {
                j5 = 1664;
                j6 = 1600;
                hVar = null;
                aVar2 = null;
                fVar2 = null;
                f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                hVar = hVar2.x;
                j5 = 1664;
                aVar2 = hVar2.f78643f;
                fVar2 = (in.swiggy.android.listingkit.f) hVar2.r.getF87262a();
                j6 = 1600;
                f4 = hVar2.u;
            }
            if ((j2 & 1538) == 0) {
                i3 = 0;
            } else {
                ObservableInt observableInt2 = hVar2 != null ? hVar2.f78649l : null;
                R(1, observableInt2);
                if (observableInt2 != null) {
                    i3 = observableInt2.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & 1552) == 0 || hVar2 == null) {
                j7 = 1568;
                z4 = false;
            } else {
                j7 = 1568;
                z4 = hVar2.v;
            }
            if ((j2 & 1540) == 0) {
                z5 = false;
            } else {
                ObservableBoolean observableBoolean3 = hVar2 != null ? hVar2.p : null;
                R(2, observableBoolean3);
                if (observableBoolean3 != null) {
                    z5 = observableBoolean3.b;
                } else {
                    z5 = false;
                }
            }
            if ((j2 & 1544) != 0) {
                j4 = 1544;
                ObservableBoolean observableBoolean4 = hVar2 != null ? hVar2.s : null;
                R(3, observableBoolean4);
                z6 = observableBoolean4 != null ? observableBoolean4.b : false;
                if ((j2 & 1809) == 0) {
                    i4 = 0;
                } else {
                    if (hVar2 != null) {
                        observableInt = hVar2.f78646i;
                    } else {
                        observableInt = null;
                    }
                    R(4, observableInt);
                    if (observableInt != null) {
                        i4 = observableInt.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j2 & j7) != 0) {
                    if (hVar2 != null) {
                        qVar = hVar2.o;
                    } else {
                        qVar = null;
                    }
                    T(5, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & j6) != 0) {
                    if (hVar2 != null) {
                        observableFloat = hVar2.f78648k;
                    } else {
                        observableFloat = null;
                    }
                    j3 = j2;
                    R(6, observableFloat);
                    if (observableFloat != null) {
                        f5 = observableFloat.b;
                    }
                    if ((j3 & j5) == 0) {
                        pair = null;
                    } else {
                        if (hVar2 != null) {
                            observableField = hVar2.f78647j;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            pair = (Pair) observableField.e();
                        } else {
                            pair = null;
                        }
                    }
                    if ((j3 & 1808) != 0) {
                        if (hVar2 != null) {
                            observableBoolean = hVar2.n;
                        } else {
                            observableBoolean = null;
                        }
                        f6 = f5;
                        R(8, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z7 = observableBoolean.b;
                            i2 = i4;
                            f3 = f4;
                            fVar = fVar2;
                            aVar = aVar2;
                            z3 = z6;
                            z2 = z7;
                            f2 = f6;
                        }
                    } else {
                        f6 = f5;
                    }
                    i2 = i4;
                    f3 = f4;
                    f2 = f6;
                    fVar = fVar2;
                    aVar = aVar2;
                    z3 = z6;
                    z2 = false;
                } else {
                    j3 = j2;
                }
                f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if ((j3 & j5) == 0) {
                    pair = null;
                } else {
                    if (hVar2 != null) {
                        observableField = hVar2.f78647j;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        pair = (Pair) observableField.e();
                    } else {
                        pair = null;
                    }
                }
                if ((j3 & 1808) != 0) {
                    if (hVar2 != null) {
                        observableBoolean = hVar2.n;
                    } else {
                        observableBoolean = null;
                    }
                    f6 = f5;
                    R(8, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z8 = observableBoolean.b;
                        i2 = i4;
                        f3 = f4;
                        fVar = fVar2;
                        aVar = aVar2;
                        z3 = z6;
                        z2 = z8;
                        f2 = f6;
                    }
                } else {
                    f6 = f5;
                }
                i2 = i4;
                f3 = f4;
                f2 = f6;
                fVar = fVar2;
                aVar = aVar2;
                z3 = z6;
                z2 = false;
            } else {
                j4 = 1544;
            }
            if ((j2 & 1809) == 0) {
                i4 = 0;
            } else {
                if (hVar2 != null) {
                    observableInt = hVar2.f78646i;
                } else {
                    observableInt = null;
                }
                R(4, observableInt);
                if (observableInt != null) {
                    i4 = observableInt.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & j7) != 0) {
                if (hVar2 != null) {
                    qVar = hVar2.o;
                } else {
                    qVar = null;
                }
                T(5, qVar);
            } else {
                qVar = null;
            }
            if ((j2 & j6) != 0) {
                if (hVar2 != null) {
                    observableFloat = hVar2.f78648k;
                } else {
                    observableFloat = null;
                }
                j3 = j2;
                R(6, observableFloat);
                if (observableFloat != null) {
                    f5 = observableFloat.b;
                }
                if ((j3 & j5) == 0) {
                    pair = null;
                } else {
                    if (hVar2 != null) {
                        observableField = hVar2.f78647j;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        pair = (Pair) observableField.e();
                    } else {
                        pair = null;
                    }
                }
                if ((j3 & 1808) != 0) {
                    if (hVar2 != null) {
                        observableBoolean = hVar2.n;
                    } else {
                        observableBoolean = null;
                    }
                    f6 = f5;
                    R(8, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z9 = observableBoolean.b;
                        i2 = i4;
                        f3 = f4;
                        fVar = fVar2;
                        aVar = aVar2;
                        z3 = z6;
                        z2 = z9;
                        f2 = f6;
                    }
                } else {
                    f6 = f5;
                }
                i2 = i4;
                f3 = f4;
                f2 = f6;
                fVar = fVar2;
                aVar = aVar2;
                z3 = z6;
                z2 = false;
            } else {
                j3 = j2;
            }
            f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if ((j3 & j5) == 0) {
                pair = null;
            } else {
                if (hVar2 != null) {
                    observableField = hVar2.f78647j;
                } else {
                    observableField = null;
                }
                R(7, observableField);
                if (observableField != null) {
                    pair = (Pair) observableField.e();
                } else {
                    pair = null;
                }
            }
            if ((j3 & 1808) != 0) {
                if (hVar2 != null) {
                    observableBoolean = hVar2.n;
                } else {
                    observableBoolean = null;
                }
                f6 = f5;
                R(8, observableBoolean);
                if (observableBoolean != null) {
                    boolean z10 = observableBoolean.b;
                    i2 = i4;
                    f3 = f4;
                    fVar = fVar2;
                    aVar = aVar2;
                    z3 = z6;
                    z2 = z10;
                    f2 = f6;
                }
            } else {
                f6 = f5;
            }
            i2 = i4;
            f3 = f4;
            f2 = f6;
            fVar = fVar2;
            aVar = aVar2;
            z3 = z6;
            z2 = false;
        } else {
            j3 = j2;
            j4 = 1544;
            j5 = 1664;
            j6 = 1600;
            j7 = 1568;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            pair = null;
            i2 = 0;
            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            z = false;
            hVar = null;
            z2 = false;
            z3 = false;
            aVar = null;
            fVar = null;
            i3 = 0;
            z4 = false;
            z5 = false;
            qVar = null;
        }
        long j8 = j3 & FileUtils.ONE_KB;
        HashMap map = j8 != 0 ? (HashMap) in.swiggy.android.widget.stackedDiscovery.utils.a.f78593a.getF87262a() : null;
        if ((j3 & j7) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, qVar);
        }
        if ((j3 & 1536) != 0) {
            _COROUTINE.a.E(this.w, aVar);
            in.swiggy.android.mvvm.bindingadapters.b.C0(this.w, hVar);
            in.swiggy.android.instamart_widgets_kit.bindingadapters.f.j(this.w, f3);
            in.swiggy.android.commonsui.bindingadapters.g.o0(this.w, fVar);
        }
        if (j8 != 0) {
            this.w.setOverScrollMode(2);
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.w, true);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.w, map, false, false, null, null, 0, 0, null, false, null);
        }
        if ((j3 & 1553) != 0) {
            SwiggyCommonRecyclerView swiggyCommonRecyclerView = this.w;
            Boolean boolValueOf = Boolean.valueOf(z);
            swiggyCommonRecyclerView.getClass();
            swiggyCommonRecyclerView.post(new androidx.activity.q(swiggyCommonRecyclerView, hVar2, i2, boolValueOf));
        }
        if ((j3 & 1540) != 0) {
            SwiggyCommonRecyclerView swiggyCommonRecyclerView2 = this.w;
            int i5 = w.f58362a;
            swiggyCommonRecyclerView2.getClass();
            swiggyCommonRecyclerView2.post(new i(z5, swiggyCommonRecyclerView2));
        }
        if ((j3 & 1808) != 0) {
            w.k(this.w, i2, z2);
        }
        if ((j3 & 1552) != 0) {
            SwiggyCommonRecyclerView swiggyCommonRecyclerView3 = this.w;
            swiggyCommonRecyclerView3.getClass();
            Object tag = swiggyCommonRecyclerView3.getTag(in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_tab_reveal_runnable);
            Runnable runnable = tag instanceof Runnable ? (Runnable) tag : null;
            if (runnable != null) {
                swiggyCommonRecyclerView3.removeCallbacks(runnable);
                swiggyCommonRecyclerView3.setTag(in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_tab_reveal_runnable, null);
            }
            if (z4 && i2 != -1) {
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                androidx.activity.q qVar2 = new androidx.activity.q(swiggyCommonRecyclerView3, ref$ObjectRef, i2, 21);
                ref$ObjectRef.f87429a = qVar2;
                swiggyCommonRecyclerView3.setTag(in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_tab_reveal_runnable, qVar2);
                Object obj = ref$ObjectRef.f87429a;
                if (obj == null) {
                    Intrinsics.l("reveal");
                    throw null;
                }
                if (!swiggyCommonRecyclerView3.post((Runnable) obj)) {
                    swiggyCommonRecyclerView3.setTag(in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_tab_reveal_runnable, null);
                }
            }
        }
        if ((j3 & 1538) != 0) {
            in.swiggy.android.commonapp.bindingadapters.c.l0(this.w, i3, true);
        }
        if ((j3 & j6) != 0) {
            w.C(this.x, f2);
        }
        if ((j3 & j4) != 0) {
            com.facebook.appevents.c.z0(this.x, z3);
        }
        if ((j3 & j5) != 0) {
            w.g(this.x, hVar2, pair);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = FileUtils.ONE_KB;
        }
        C();
    }
}
