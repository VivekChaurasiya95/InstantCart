package in.swiggy.android.databinding;

import android.graphics.drawable.GradientDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class b2 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z M;
    public static final SparseIntArray N;
    public final SwiggyCommonRecyclerView A;
    public final androidx.compose.runtime.internal.b B;
    public final androidx.compose.runtime.internal.b C;
    public final a2 D;
    public final ConstraintLayout E;
    public final View F;
    public final FrameLayout G;
    public final s0 H;
    public in.swiggy.android.fragments.quickoverlay.v I;
    public final in.swiggy.android.imPdp.databinding.y J;
    public r0 K;
    public long L;
    public final CardView w;
    public final CoordinatorLayout x;
    public final FrameLayout y;
    public final in.swiggy.android.commonapp_kit.databinding.d z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(13);
        M = zVar;
        zVar.Q(0, new String[]{"instamart_native_pdp_topbar", "layout_cart_error_message"}, new int[]{9, 10}, new int[]{in.swiggy.android.t.instamart_native_pdp_topbar, in.swiggy.android.commonapp_kit.d.layout_cart_error_message});
        zVar.Q(2, new String[]{"quick_overlay_layout"}, new int[]{7}, new int[]{in.swiggy.android.t.quick_overlay_layout});
        zVar.Q(5, new String[]{"shimmer_quick_overlay"}, new int[]{8}, new int[]{in.swiggy.android.imPdp.n.shimmer_quick_overlay});
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.im_overlay_cart_layout, 6);
        sparseIntArray.put(in.swiggy.android.s.croutonContainer, 11);
        sparseIntArray.put(in.swiggy.android.s.gifting_overlay_cart_layout, 12);
    }

    public b2(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 13, M, N);
        CardView cardView = (CardView) objArrX[2];
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrX[0];
        FrameLayout frameLayout = (FrameLayout) objArrX[11];
        in.swiggy.android.commonapp_kit.databinding.d dVar = (in.swiggy.android.commonapp_kit.databinding.d) objArrX[10];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[4];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[12]);
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[6]);
        a2 a2Var = (a2) objArrX[7];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        View view2 = (View) objArrX[3];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[5];
        s0 s0Var = (s0) objArrX[9];
        super(9, view, gVar);
        this.w = cardView;
        this.x = coordinatorLayout;
        this.y = frameLayout;
        this.z = dVar;
        this.A = swiggyCommonRecyclerView;
        this.B = bVar;
        this.C = bVar2;
        this.D = a2Var;
        this.E = constraintLayout;
        this.F = view2;
        this.G = frameLayout2;
        this.H = s0Var;
        this.L = -1L;
        cardView.setTag(null);
        coordinatorLayout.setTag(null);
        if (dVar != null) {
            dVar.f10148k = this;
        }
        swiggyCommonRecyclerView.setTag(null);
        bVar.f6555e = this;
        bVar2.f6555e = this;
        if (a2Var != null) {
            a2Var.f10148k = this;
        }
        in.swiggy.android.imPdp.databinding.y yVar = (in.swiggy.android.imPdp.databinding.y) objArrX[8];
        this.J = yVar;
        if (yVar != null) {
            yVar.f10148k = this;
        }
        constraintLayout.setTag(null);
        view2.setTag(null);
        frameLayout2.setTag(null);
        if (s0Var != null) {
            s0Var.f10148k = this;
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
                    this.L |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 256;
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
        this.D.J(lifecycleOwner);
        this.J.J(lifecycleOwner);
        this.H.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.fragments.quickoverlay.v) obj);
        return true;
    }

    public final void Z(in.swiggy.android.fragments.quickoverlay.v vVar) {
        this.I = vVar;
        synchronized (this) {
            this.L |= 512;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0085  */
    /* JADX WARN: Code duplicated, block: B:43:0x008a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0096  */
    /* JADX WARN: Code duplicated, block: B:51:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:57:0x00af  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:76:0x00df  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:85:0x0100  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        String str;
        androidx.databinding.q qVar;
        r0 r0Var;
        HashMap mapB;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j6;
        long j7;
        String str2;
        boolean z5;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        ObservableBoolean observableBoolean4;
        dagger.a aVar;
        synchronized (this) {
            j2 = this.L;
            this.L = 0L;
        }
        in.swiggy.android.fragments.quickoverlay.v vVar = this.I;
        long j8 = 1552;
        int i2 = 1;
        if ((2012 & j2) != 0) {
            if ((j2 & 1536) != 0) {
                if (vVar != null) {
                    r0Var = this.K;
                    if (r0Var == null) {
                        r0Var = new r0(i2);
                        this.K = r0Var;
                    }
                    r0Var.b = vVar;
                    aVar = vVar.c0;
                    if (aVar == null) {
                        Intrinsics.l("searchViewProvider");
                        throw null;
                    }
                } else {
                    r0Var = null;
                    aVar = null;
                }
                in.swiggy.android.feature.search.j0 j0Var = aVar != null ? (in.swiggy.android.feature.search.j0) aVar.get() : null;
                mapB = j0Var != null ? j0Var.b() : null;
            } else {
                r0Var = null;
                mapB = null;
            }
            if ((j2 & 1540) != 0) {
                j4 = 1792;
                ObservableField observableField = vVar != null ? vVar.Y3 : null;
                R(2, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.e();
                }
                if ((j2 & 1544) != 0) {
                    if (vVar != null) {
                        observableBoolean4 = vVar.m2;
                    } else {
                        observableBoolean4 = null;
                    }
                    j5 = 1664;
                    R(3, observableBoolean4);
                    z3 = observableBoolean4 != null ? observableBoolean4.b : false;
                    if ((j2 & 1552) == 0) {
                        z4 = false;
                    } else {
                        if (vVar != null) {
                            observableBoolean3 = vVar.n2;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(4, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z4 = observableBoolean3.b;
                        } else {
                            z4 = false;
                        }
                    }
                    if ((j2 & 1600) != 0) {
                        if (vVar != null) {
                            observableBoolean2 = vVar.X3;
                        } else {
                            observableBoolean2 = null;
                        }
                        j3 = 1600;
                        R(6, observableBoolean2);
                        z = observableBoolean2 != null ? observableBoolean2.b : false;
                        if ((j2 & j5) == 0) {
                            z5 = false;
                        } else {
                            if (vVar != null) {
                                observableBoolean = vVar.X2;
                            } else {
                                observableBoolean = null;
                            }
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        if ((j2 & j4) != 0) {
                            if (vVar != null) {
                                qVar = vVar.W2;
                            } else {
                                qVar = null;
                            }
                            T(8, qVar);
                        } else {
                            qVar = null;
                        }
                        str = str2;
                        z2 = z5;
                    } else {
                        j3 = 1600;
                    }
                    if ((j2 & j5) == 0) {
                        z5 = false;
                    } else {
                        if (vVar != null) {
                            observableBoolean = vVar.X2;
                        } else {
                            observableBoolean = null;
                        }
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (vVar != null) {
                            qVar = vVar.W2;
                        } else {
                            qVar = null;
                        }
                        T(8, qVar);
                    } else {
                        qVar = null;
                    }
                    str = str2;
                    z2 = z5;
                } else {
                    j5 = 1664;
                }
                if ((j2 & 1552) == 0) {
                    z4 = false;
                } else {
                    if (vVar != null) {
                        observableBoolean3 = vVar.n2;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(4, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z4 = observableBoolean3.b;
                    } else {
                        z4 = false;
                    }
                }
                if ((j2 & 1600) != 0) {
                    if (vVar != null) {
                        observableBoolean2 = vVar.X3;
                    } else {
                        observableBoolean2 = null;
                    }
                    j3 = 1600;
                    R(6, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j2 & j5) == 0) {
                        z5 = false;
                    } else {
                        if (vVar != null) {
                            observableBoolean = vVar.X2;
                        } else {
                            observableBoolean = null;
                        }
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (vVar != null) {
                            qVar = vVar.W2;
                        } else {
                            qVar = null;
                        }
                        T(8, qVar);
                    } else {
                        qVar = null;
                    }
                    str = str2;
                    z2 = z5;
                } else {
                    j3 = 1600;
                }
                if ((j2 & j5) == 0) {
                    z5 = false;
                } else {
                    if (vVar != null) {
                        observableBoolean = vVar.X2;
                    } else {
                        observableBoolean = null;
                    }
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        z5 = observableBoolean.b;
                    } else {
                        z5 = false;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (vVar != null) {
                        qVar = vVar.W2;
                    } else {
                        qVar = null;
                    }
                    T(8, qVar);
                } else {
                    qVar = null;
                }
                str = str2;
                z2 = z5;
            } else {
                j4 = 1792;
            }
            str2 = null;
            if ((j2 & 1544) != 0) {
                if (vVar != null) {
                    observableBoolean4 = vVar.m2;
                } else {
                    observableBoolean4 = null;
                }
                j5 = 1664;
                R(3, observableBoolean4);
                if (observableBoolean4 != null) {
                }
                if ((j2 & 1552) == 0) {
                    z4 = false;
                } else {
                    if (vVar != null) {
                        observableBoolean3 = vVar.n2;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(4, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z4 = observableBoolean3.b;
                    } else {
                        z4 = false;
                    }
                }
                if ((j2 & 1600) != 0) {
                    if (vVar != null) {
                        observableBoolean2 = vVar.X3;
                    } else {
                        observableBoolean2 = null;
                    }
                    j3 = 1600;
                    R(6, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j2 & j5) == 0) {
                        z5 = false;
                    } else {
                        if (vVar != null) {
                            observableBoolean = vVar.X2;
                        } else {
                            observableBoolean = null;
                        }
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (vVar != null) {
                            qVar = vVar.W2;
                        } else {
                            qVar = null;
                        }
                        T(8, qVar);
                    } else {
                        qVar = null;
                    }
                    str = str2;
                    z2 = z5;
                } else {
                    j3 = 1600;
                }
                if ((j2 & j5) == 0) {
                    z5 = false;
                } else {
                    if (vVar != null) {
                        observableBoolean = vVar.X2;
                    } else {
                        observableBoolean = null;
                    }
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        z5 = observableBoolean.b;
                    } else {
                        z5 = false;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (vVar != null) {
                        qVar = vVar.W2;
                    } else {
                        qVar = null;
                    }
                    T(8, qVar);
                } else {
                    qVar = null;
                }
                str = str2;
                z2 = z5;
            } else {
                j5 = 1664;
            }
            if ((j2 & 1552) == 0) {
                z4 = false;
            } else {
                if (vVar != null) {
                    observableBoolean3 = vVar.n2;
                } else {
                    observableBoolean3 = null;
                }
                R(4, observableBoolean3);
                if (observableBoolean3 != null) {
                    z4 = observableBoolean3.b;
                } else {
                    z4 = false;
                }
            }
            if ((j2 & 1600) != 0) {
                if (vVar != null) {
                    observableBoolean2 = vVar.X3;
                } else {
                    observableBoolean2 = null;
                }
                j3 = 1600;
                R(6, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j2 & j5) == 0) {
                    z5 = false;
                } else {
                    if (vVar != null) {
                        observableBoolean = vVar.X2;
                    } else {
                        observableBoolean = null;
                    }
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        z5 = observableBoolean.b;
                    } else {
                        z5 = false;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (vVar != null) {
                        qVar = vVar.W2;
                    } else {
                        qVar = null;
                    }
                    T(8, qVar);
                } else {
                    qVar = null;
                }
                str = str2;
                z2 = z5;
            } else {
                j3 = 1600;
            }
            if ((j2 & j5) == 0) {
                z5 = false;
            } else {
                if (vVar != null) {
                    observableBoolean = vVar.X2;
                } else {
                    observableBoolean = null;
                }
                R(7, observableBoolean);
                if (observableBoolean != null) {
                    z5 = observableBoolean.b;
                } else {
                    z5 = false;
                }
            }
            if ((j2 & j4) != 0) {
                if (vVar != null) {
                    qVar = vVar.W2;
                } else {
                    qVar = null;
                }
                T(8, qVar);
            } else {
                qVar = null;
            }
            str = str2;
            z2 = z5;
        } else {
            j3 = 1600;
            j4 = 1792;
            j5 = 1664;
            str = null;
            qVar = null;
            r0Var = null;
            mapB = null;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
        }
        if ((j2 & FileUtils.ONE_KB) != 0) {
            kotlin.jvm.internal.u.f(this.x, true, true);
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.A, true);
            if (this.C.m()) {
                ((androidx.databinding.z) this.C.b).N(170, Boolean.FALSE);
            }
            View view = this.F;
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
            view.getClass();
            orientation.getClass();
            try {
                j7 = 1544;
                try {
                    j6 = j2;
                    try {
                        view.setBackground(new GradientDrawable(orientation, new int[]{view.getContext().getColor(in.swiggy.android.p.color_3302060C), view.getContext().getColor(in.swiggy.android.p.transparent), view.getContext().getColor(in.swiggy.android.p.transparent)}));
                    } catch (Exception e2) {
                        e = e2;
                        in.swiggy.android.commons.utils.w.l("BindingAdapter", e);
                    }
                } catch (Exception e3) {
                    e = e3;
                    j6 = j2;
                }
            } catch (Exception e4) {
                e = e4;
                j6 = j2;
                j7 = 1544;
            }
        } else {
            j6 = j2;
            j8 = 1552;
            j7 = 1544;
        }
        if ((j6 & j3) != 0) {
            in.swiggy.android.commonapp.bindingadapters.c.m0(this.z.f10142e, z);
        }
        if ((j6 & 1540) != 0) {
            this.z.Z(str);
        }
        if ((j6 & j5) != 0) {
            com.facebook.appevents.c.z0(this.A, z2);
        }
        if ((j6 & j4) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.A, qVar);
        }
        if ((j6 & 1536) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.A, mapB, true, false, null, null, 0, 0, null, false, null);
            this.D.Z(vVar);
            com.facebook.appevents.c.o0(this.E, r0Var);
            this.H.Z(vVar);
        }
        if ((j6 & j8) != 0) {
            com.facebook.appevents.c.z0(this.E, z4);
        }
        if ((j6 & j7) != 0) {
            com.facebook.appevents.c.z0(this.G, z3);
        }
        this.D.h();
        this.J.h();
        this.H.h();
        this.z.h();
        androidx.databinding.z zVar = (androidx.databinding.z) this.B.b;
        if (zVar != null) {
            zVar.h();
        }
        androidx.databinding.z zVar2 = (androidx.databinding.z) this.C.b;
        if (zVar2 != null) {
            zVar2.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.L != 0) {
                    return true;
                }
                return this.D.p() || this.J.p() || this.H.p() || this.z.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.L = FileUtils.ONE_KB;
        }
        this.D.t();
        this.J.t();
        this.H.t();
        this.z.t();
        C();
    }
}
