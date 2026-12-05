package com.example.widget_inline_filters.databinding;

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
import in.swiggy.android.listingkit.f;
import in.swiggy.android.mxn.bindingadapters.w;
import in.swiggy.android.widget.clustercard.h;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends z {
    public long A;
    public final SwiggyCommonRecyclerView w;
    public final FrameLayout x;
    public final View y;
    public in.swiggy.android.widget.inlineFilters.viewmodels.c z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, View view) {
        super(8, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, null);
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[3];
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        View view2 = (View) objArrX[2];
        this.w = swiggyCommonRecyclerView;
        this.x = frameLayout;
        this.y = view2;
        this.A = -1L;
        swiggyCommonRecyclerView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        frameLayout.setTag(null);
        view2.setTag(null);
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.widget.inlineFilters.viewmodels.c) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.inlineFilters.viewmodels.c cVar) {
        this.z = cVar;
        synchronized (this) {
            this.A |= 256;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x009d  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00df  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:74:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0108  */
    /* JADX WARN: Code duplicated, block: B:77:0x010d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0116  */
    /* JADX WARN: Code duplicated, block: B:81:0x011b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0125  */
    /* JADX WARN: Code duplicated, block: B:86:0x0128  */
    /* JADX WARN: Code duplicated, block: B:89:0x0130  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        Pair pair;
        h hVar;
        in.swiggy.android.instamart_widgets_kit.utils.a aVar;
        f fVar;
        q qVar;
        HashMap map;
        float f2;
        boolean z;
        int i2;
        int iIntValue;
        int i3;
        int i4;
        boolean z2;
        int i5;
        HashMap map2;
        ObservableField observableField;
        ObservableFloat observableFloat;
        ObservableBoolean observableBoolean;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean2;
        ObservableInt observableInt2;
        in.swiggy.android.widget.inlineFilters.utils.a aVar2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.widget.inlineFilters.viewmodels.c cVar = this.z;
        long j8 = 1023 & j2;
        Pair pair2 = null;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j8 != 0) {
            if ((j2 & 768) != 0) {
                if (cVar != null) {
                    hVar = cVar.s;
                    j4 = 832;
                    aVar2 = cVar.f73588d;
                    if (aVar2 == null) {
                        Intrinsics.l("inlineFiltersViewMapper");
                        throw null;
                    }
                    aVar = (in.swiggy.android.instamart_widgets_kit.utils.a) cVar.r.getF87262a();
                    j5 = 800;
                    fVar = (f) cVar.q.getF87262a();
                    iIntValue = ((Number) cVar.o.getF87262a()).intValue();
                } else {
                    j4 = 832;
                    j5 = 800;
                    iIntValue = 0;
                    hVar = null;
                    aVar2 = null;
                    aVar = null;
                    fVar = null;
                }
                map2 = aVar2 != null ? (HashMap) aVar2.f73568a.getF87262a() : null;
            } else {
                j4 = 832;
                j5 = 800;
                iIntValue = 0;
                hVar = null;
                map2 = null;
                aVar = null;
                fVar = null;
            }
            if ((j2 & 769) != 0) {
                j6 = 784;
                ObservableInt observableInt3 = cVar != null ? cVar.f73593i : null;
                R(0, observableInt3);
                if (observableInt3 != null) {
                    i3 = observableInt3.b;
                }
                if ((j2 & 770) == 0) {
                    i4 = 0;
                } else {
                    if (cVar != null) {
                        observableInt2 = cVar.f73597m;
                    } else {
                        observableInt2 = null;
                    }
                    R(1, observableInt2);
                    if (observableInt2 != null) {
                        i4 = observableInt2.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j2 & 772) != 0) {
                    j7 = 904;
                    if (cVar != null) {
                        observableBoolean2 = cVar.f73591g;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(2, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z2 = observableBoolean2.b;
                    }
                    if ((j2 & j7) != 0) {
                        if (cVar != null) {
                            observableInt = cVar.f73590f;
                            observableBoolean = cVar.f73596l;
                        } else {
                            observableBoolean = null;
                            observableInt = null;
                        }
                        R(3, observableInt);
                        R(7, observableBoolean);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                        } else {
                            i2 = 0;
                        }
                        if (observableBoolean != null) {
                            z = observableBoolean.b;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                        i2 = 0;
                    }
                    if ((j2 & j6) != 0) {
                        if (cVar != null) {
                            qVar = cVar.n;
                        } else {
                            qVar = null;
                        }
                        T(4, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j5) != 0) {
                        if (cVar != null) {
                            observableFloat = cVar.f73594j;
                        } else {
                            observableFloat = null;
                        }
                        j3 = j2;
                        R(5, observableFloat);
                        if (observableFloat != null) {
                            f3 = observableFloat.b;
                        }
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j4) != 0) {
                        if (cVar != null) {
                            observableField = cVar.f73592h;
                        } else {
                            observableField = null;
                        }
                        R(6, observableField);
                        if (observableField != null) {
                            pair2 = (Pair) observableField.e();
                        }
                    }
                    map = map2;
                    pair = pair2;
                    f2 = f3;
                } else {
                    j7 = 904;
                }
                z2 = false;
                if ((j2 & j7) != 0) {
                    if (cVar != null) {
                        observableInt = cVar.f73590f;
                        observableBoolean = cVar.f73596l;
                    } else {
                        observableBoolean = null;
                        observableInt = null;
                    }
                    R(3, observableInt);
                    R(7, observableBoolean);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    } else {
                        i2 = 0;
                    }
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                    i2 = 0;
                }
                if ((j2 & j6) != 0) {
                    if (cVar != null) {
                        qVar = cVar.n;
                    } else {
                        qVar = null;
                    }
                    T(4, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & j5) != 0) {
                    if (cVar != null) {
                        observableFloat = cVar.f73594j;
                    } else {
                        observableFloat = null;
                    }
                    j3 = j2;
                    R(5, observableFloat);
                    if (observableFloat != null) {
                        f3 = observableFloat.b;
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & j4) != 0) {
                    if (cVar != null) {
                        observableField = cVar.f73592h;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        pair2 = (Pair) observableField.e();
                    }
                }
                map = map2;
                pair = pair2;
                f2 = f3;
            } else {
                j6 = 784;
            }
            i3 = 0;
            if ((j2 & 770) == 0) {
                i4 = 0;
            } else {
                if (cVar != null) {
                    observableInt2 = cVar.f73597m;
                } else {
                    observableInt2 = null;
                }
                R(1, observableInt2);
                if (observableInt2 != null) {
                    i4 = observableInt2.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & 772) != 0) {
                j7 = 904;
                if (cVar != null) {
                    observableBoolean2 = cVar.f73591g;
                } else {
                    observableBoolean2 = null;
                }
                R(2, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                }
                if ((j2 & j7) != 0) {
                    if (cVar != null) {
                        observableInt = cVar.f73590f;
                        observableBoolean = cVar.f73596l;
                    } else {
                        observableBoolean = null;
                        observableInt = null;
                    }
                    R(3, observableInt);
                    R(7, observableBoolean);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    } else {
                        i2 = 0;
                    }
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                    i2 = 0;
                }
                if ((j2 & j6) != 0) {
                    if (cVar != null) {
                        qVar = cVar.n;
                    } else {
                        qVar = null;
                    }
                    T(4, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & j5) != 0) {
                    if (cVar != null) {
                        observableFloat = cVar.f73594j;
                    } else {
                        observableFloat = null;
                    }
                    j3 = j2;
                    R(5, observableFloat);
                    if (observableFloat != null) {
                        f3 = observableFloat.b;
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & j4) != 0) {
                    if (cVar != null) {
                        observableField = cVar.f73592h;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        pair2 = (Pair) observableField.e();
                    }
                }
                map = map2;
                pair = pair2;
                f2 = f3;
            } else {
                j7 = 904;
            }
            z2 = false;
            if ((j2 & j7) != 0) {
                if (cVar != null) {
                    observableInt = cVar.f73590f;
                    observableBoolean = cVar.f73596l;
                } else {
                    observableBoolean = null;
                    observableInt = null;
                }
                R(3, observableInt);
                R(7, observableBoolean);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            } else {
                z = false;
                i2 = 0;
            }
            if ((j2 & j6) != 0) {
                if (cVar != null) {
                    qVar = cVar.n;
                } else {
                    qVar = null;
                }
                T(4, qVar);
            } else {
                qVar = null;
            }
            if ((j2 & j5) != 0) {
                if (cVar != null) {
                    observableFloat = cVar.f73594j;
                } else {
                    observableFloat = null;
                }
                j3 = j2;
                R(5, observableFloat);
                if (observableFloat != null) {
                    f3 = observableFloat.b;
                }
            } else {
                j3 = j2;
            }
            if ((j3 & j4) != 0) {
                if (cVar != null) {
                    observableField = cVar.f73592h;
                } else {
                    observableField = null;
                }
                R(6, observableField);
                if (observableField != null) {
                    pair2 = (Pair) observableField.e();
                }
            }
            map = map2;
            pair = pair2;
            f2 = f3;
        } else {
            j3 = j2;
            j4 = 832;
            j5 = 800;
            j6 = 784;
            j7 = 904;
            pair = null;
            hVar = null;
            aVar = null;
            fVar = null;
            qVar = null;
            map = null;
            f2 = 0.0f;
            z = false;
            i2 = 0;
            iIntValue = 0;
            i3 = 0;
            i4 = 0;
            z2 = false;
        }
        if ((j3 & j6) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, qVar);
        }
        if ((j3 & 768) != 0) {
            _COROUTINE.a.E(this.w, aVar);
            in.swiggy.android.mvvm.bindingadapters.b.C0(this.w, hVar);
            in.swiggy.android.commonsui.bindingadapters.g.o0(this.w, fVar);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.w, map, false, false, null, null, 0, 0, null, false, null);
            m.X(this.x, iIntValue);
        }
        if ((j3 & 512) != 0) {
            this.w.setOverScrollMode(2);
        }
        if ((j3 & 776) != 0) {
            i5 = 0;
            in.swiggy.android.widget.list.expandable.cta.di.a.K(this.w, cVar, i2, false);
        } else {
            i5 = 0;
        }
        if ((j3 & j7) != 0) {
            w.k(this.w, i2, z);
        }
        if ((j3 & 769) != 0) {
            in.swiggy.android.commonapp.bindingadapters.c.l0(this.w, i3, true);
        }
        if ((j3 & 770) != 0) {
            View view = this.y;
            int i6 = w.f58362a;
            view.getClass();
            view.post(new in.swiggy.android.instamart.b(view, i4 < 0 ? i5 : i4, 1));
        }
        if ((j3 & j5) != 0) {
            w.C(this.y, f2);
        }
        if ((j3 & 772) != 0) {
            com.facebook.appevents.c.z0(this.y, z2);
        }
        if ((j3 & j4) != 0) {
            w.g(this.y, cVar, pair);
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
            this.A = 512L;
        }
        C();
    }
}
