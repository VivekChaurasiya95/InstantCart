package in.swiggy.android.commonapp.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class l6 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z D;
    public final FrameLayout A;
    public final LinearLayout B;
    public long C;
    public final RecyclerView w;
    public final in.swiggy.android.mndutils.databinding.c x;
    public final m0 y;
    public in.swiggy.android.feature.scenes.viewmodel.b z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(5);
        D = zVar;
        zVar.Q(0, new String[]{"dineout_scenes_dropdown_filter_shimmer"}, new int[]{4}, new int[]{in.swiggy.android.commonapp.i.dineout_scenes_dropdown_filter_shimmer});
        zVar.Q(2, new String[]{"dineout_scenes_error_layout"}, new int[]{3}, new int[]{in.swiggy.android.mndutils.k.dineout_scenes_error_layout});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6(androidx.databinding.g gVar, View view) {
        super(7, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, D, null);
        RecyclerView recyclerView = (RecyclerView) objArrX[1];
        in.swiggy.android.mndutils.databinding.c cVar = (in.swiggy.android.mndutils.databinding.c) objArrX[3];
        m0 m0Var = (m0) objArrX[4];
        this.w = recyclerView;
        this.x = cVar;
        this.y = m0Var;
        this.C = -1L;
        recyclerView.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.A = frameLayout;
        frameLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[2];
        this.B = linearLayout;
        linearLayout.setTag(null);
        if (cVar != null) {
            cVar.f10148k = this;
        }
        if (m0Var != null) {
            m0Var.f10148k = this;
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
                    this.C |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 64;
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
        this.x.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.feature.scenes.viewmodel.b) obj;
        synchronized (this) {
            this.C |= 128;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0076  */
    /* JADX WARN: Code duplicated, block: B:21:0x0079  */
    /* JADX WARN: Code duplicated, block: B:24:0x007f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0082  */
    /* JADX WARN: Code duplicated, block: B:28:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x008b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0090  */
    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    /* JADX WARN: Code duplicated, block: B:35:0x009b  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00be  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00de  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f6  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        int iF;
        boolean z2;
        androidx.databinding.q qVar;
        in.swiggy.dls.componentkit.util.c cVar;
        in.swiggy.android.feature.scenes.viewmodel.a aVar;
        int i2;
        in.swiggy.android.doutils.viewmodels.a aVarU3;
        boolean z3;
        int i3;
        int i4;
        HashMap map;
        int i5;
        GridLayoutOrientation gridLayoutOrientation;
        ThemeType themeType;
        int i6;
        GridLayoutOrientation gridLayoutOrientation2;
        ThemeType themeType2;
        HashMap mapA;
        boolean z4;
        androidx.databinding.q qVar2;
        ObservableBoolean observableBoolean;
        ObservableField observableField;
        Integer num;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        in.swiggy.android.mxn.grid.nativemxn.j jVar;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.feature.scenes.viewmodel.b bVar = this.z;
        if ((439 & j2) != 0) {
            if ((j2 & 384) != 0) {
                if (bVar != null) {
                    aVar = bVar.F;
                    cVar = bVar.D;
                    j4 = 416;
                    gridLayoutOrientation2 = bVar.y;
                    themeType2 = bVar.x;
                    j5 = 400;
                    i2 = bVar.A;
                    aVarU3 = bVar.U3();
                    j6 = 388;
                    i6 = bVar.w;
                    i3 = bVar.B;
                    j7 = 386;
                    jVar = bVar.f50057m;
                    i4 = bVar.C;
                } else {
                    j4 = 416;
                    j5 = 400;
                    j6 = 388;
                    j7 = 386;
                    i2 = 0;
                    i6 = 0;
                    i3 = 0;
                    i4 = 0;
                    cVar = null;
                    aVar = null;
                    gridLayoutOrientation2 = null;
                    themeType2 = null;
                    aVarU3 = null;
                    jVar = null;
                }
                mapA = jVar != null ? jVar.a() : null;
                if ((j2 & 385) == 0) {
                    z3 = false;
                } else {
                    if (bVar != null) {
                        observableBoolean3 = bVar.s;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(0, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z3 = observableBoolean3.b;
                    } else {
                        z3 = false;
                    }
                }
                if ((j2 & j7) != 0) {
                    if (bVar != null) {
                        observableBoolean2 = bVar.r;
                    } else {
                        observableBoolean2 = null;
                    }
                    j3 = j2;
                    R(1, observableBoolean2);
                    z4 = observableBoolean2 != null ? observableBoolean2.b : false;
                    if ((j3 & j6) != 0) {
                        if (bVar != null) {
                            qVar2 = bVar.u;
                        } else {
                            qVar2 = null;
                        }
                        T(2, qVar2);
                    } else {
                        qVar2 = null;
                    }
                    if ((j3 & j5) != 0) {
                        if (bVar != null) {
                            observableField = bVar.E;
                        } else {
                            observableField = null;
                        }
                        R(4, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    if ((j3 & j4) == 0) {
                        qVar = qVar2;
                        gridLayoutOrientation = gridLayoutOrientation2;
                        themeType = themeType2;
                        i5 = i6;
                        map = mapA;
                        z2 = z4;
                        z = false;
                    } else {
                        if (bVar != null) {
                            observableBoolean = bVar.t;
                        } else {
                            observableBoolean = null;
                        }
                        R(5, observableBoolean);
                        if (observableBoolean != null) {
                            z = observableBoolean.b;
                            qVar = qVar2;
                            gridLayoutOrientation = gridLayoutOrientation2;
                            themeType = themeType2;
                            i5 = i6;
                            map = mapA;
                            z2 = z4;
                        } else {
                            qVar = qVar2;
                            gridLayoutOrientation = gridLayoutOrientation2;
                            themeType = themeType2;
                            i5 = i6;
                            map = mapA;
                            z2 = z4;
                            z = false;
                        }
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & j6) != 0) {
                    if (bVar != null) {
                        qVar2 = bVar.u;
                    } else {
                        qVar2 = null;
                    }
                    T(2, qVar2);
                } else {
                    qVar2 = null;
                }
                if ((j3 & j5) != 0) {
                    if (bVar != null) {
                        observableField = bVar.E;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                if ((j3 & j4) == 0) {
                    qVar = qVar2;
                    gridLayoutOrientation = gridLayoutOrientation2;
                    themeType = themeType2;
                    i5 = i6;
                    map = mapA;
                    z2 = z4;
                    z = false;
                } else {
                    if (bVar != null) {
                        observableBoolean = bVar.t;
                    } else {
                        observableBoolean = null;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                        qVar = qVar2;
                        gridLayoutOrientation = gridLayoutOrientation2;
                        themeType = themeType2;
                        i5 = i6;
                        map = mapA;
                        z2 = z4;
                    } else {
                        qVar = qVar2;
                        gridLayoutOrientation = gridLayoutOrientation2;
                        themeType = themeType2;
                        i5 = i6;
                        map = mapA;
                        z2 = z4;
                        z = false;
                    }
                }
            } else {
                j4 = 416;
                j5 = 400;
                j6 = 388;
                j7 = 386;
                i2 = 0;
                i6 = 0;
                i3 = 0;
                i4 = 0;
                cVar = null;
                aVar = null;
                gridLayoutOrientation2 = null;
                themeType2 = null;
                aVarU3 = null;
            }
            if ((j2 & 385) == 0) {
                z3 = false;
            } else {
                if (bVar != null) {
                    observableBoolean3 = bVar.s;
                } else {
                    observableBoolean3 = null;
                }
                R(0, observableBoolean3);
                if (observableBoolean3 != null) {
                    z3 = observableBoolean3.b;
                } else {
                    z3 = false;
                }
            }
            if ((j2 & j7) != 0) {
                if (bVar != null) {
                    observableBoolean2 = bVar.r;
                } else {
                    observableBoolean2 = null;
                }
                j3 = j2;
                R(1, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j3 & j6) != 0) {
                    if (bVar != null) {
                        qVar2 = bVar.u;
                    } else {
                        qVar2 = null;
                    }
                    T(2, qVar2);
                } else {
                    qVar2 = null;
                }
                if ((j3 & j5) != 0) {
                    if (bVar != null) {
                        observableField = bVar.E;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                if ((j3 & j4) == 0) {
                    qVar = qVar2;
                    gridLayoutOrientation = gridLayoutOrientation2;
                    themeType = themeType2;
                    i5 = i6;
                    map = mapA;
                    z2 = z4;
                    z = false;
                } else {
                    if (bVar != null) {
                        observableBoolean = bVar.t;
                    } else {
                        observableBoolean = null;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                        qVar = qVar2;
                        gridLayoutOrientation = gridLayoutOrientation2;
                        themeType = themeType2;
                        i5 = i6;
                        map = mapA;
                        z2 = z4;
                    } else {
                        qVar = qVar2;
                        gridLayoutOrientation = gridLayoutOrientation2;
                        themeType = themeType2;
                        i5 = i6;
                        map = mapA;
                        z2 = z4;
                        z = false;
                    }
                }
            } else {
                j3 = j2;
            }
            if ((j3 & j6) != 0) {
                if (bVar != null) {
                    qVar2 = bVar.u;
                } else {
                    qVar2 = null;
                }
                T(2, qVar2);
            } else {
                qVar2 = null;
            }
            if ((j3 & j5) != 0) {
                if (bVar != null) {
                    observableField = bVar.E;
                } else {
                    observableField = null;
                }
                R(4, observableField);
                if (observableField != null) {
                    num = (Integer) observableField.e();
                } else {
                    num = null;
                }
                iF = androidx.databinding.z.F(num);
            } else {
                iF = 0;
            }
            if ((j3 & j4) == 0) {
                qVar = qVar2;
                gridLayoutOrientation = gridLayoutOrientation2;
                themeType = themeType2;
                i5 = i6;
                map = mapA;
                z2 = z4;
                z = false;
            } else {
                if (bVar != null) {
                    observableBoolean = bVar.t;
                } else {
                    observableBoolean = null;
                }
                R(5, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                    qVar = qVar2;
                    gridLayoutOrientation = gridLayoutOrientation2;
                    themeType = themeType2;
                    i5 = i6;
                    map = mapA;
                    z2 = z4;
                } else {
                    qVar = qVar2;
                    gridLayoutOrientation = gridLayoutOrientation2;
                    themeType = themeType2;
                    i5 = i6;
                    map = mapA;
                    z2 = z4;
                    z = false;
                }
            }
        } else {
            j3 = j2;
            j4 = 416;
            j5 = 400;
            j6 = 388;
            j7 = 386;
            z = false;
            iF = 0;
            z2 = false;
            qVar = null;
            cVar = null;
            aVar = null;
            i2 = 0;
            aVarU3 = null;
            z3 = false;
            i3 = 0;
            i4 = 0;
            map = null;
            i5 = 0;
            gridLayoutOrientation = null;
            themeType = null;
        }
        if ((j3 & 384) != 0) {
            in.swiggy.android.network.interceptors.v.E(this.w, i2);
            in.swiggy.android.network.interceptors.v.B(this.w, i3);
            in.swiggy.android.network.interceptors.v.A(this.w, i4);
            in.swiggy.android.mxn.bindingadapters.w.t(this.w, cVar);
            in.swiggy.android.mvvm.bindingadapters.b.x0(this.w, aVar);
            in.swiggy.android.mvvm.bindingadapters.b.L0(this.w, map, i5, false, false, gridLayoutOrientation, themeType, false, null, null);
            this.x.a0(aVarU3);
        }
        if ((j3 & j4) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
        }
        if ((j3 & 256) != 0) {
            this.w.setOverScrollMode(2);
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.w, false);
        }
        if ((j3 & j6) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, qVar);
        }
        if ((j3 & j5) != 0) {
            this.A.setBackgroundColor(iF);
        }
        if ((j3 & 385) != 0) {
            com.facebook.appevents.c.z0(this.B, z3);
            com.facebook.appevents.c.z0(this.x.f10142e, z3);
            this.x.Z(Boolean.valueOf(z3));
        }
        if ((j3 & j7) != 0) {
            com.facebook.appevents.c.z0(this.y.f10142e, z2);
        }
        this.x.h();
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.C != 0) {
                    return true;
                }
                return this.x.p() || this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 256L;
        }
        this.x.t();
        this.y.t();
        C();
    }
}
