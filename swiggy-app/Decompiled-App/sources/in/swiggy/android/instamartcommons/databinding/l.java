package in.swiggy.android.instamartcommons.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mxn.bindingadapters.w;
import java.util.HashMap;
import kotlin.Pair;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends z {
    public static final androidx.work.impl.model.z G;
    public static final SparseIntArray H;
    public final m A;
    public final View B;
    public in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h C;
    public in.swiggy.android.instamartcommons.fragments.splitPageOverlay.j D;
    public final ConstraintLayout E;
    public long F;
    public final RecyclerView w;
    public final androidx.compose.runtime.internal.b x;
    public final FrameLayout y;
    public final androidx.compose.runtime.internal.b z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(7);
        G = zVar;
        zVar.Q(0, new String[]{"view_similar_shimmer_layout"}, new int[]{5}, new int[]{in.swiggy.android.instamartcommons.e.view_similar_shimmer_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.view_similar_non_scrollable_sticky_header_layout, 2);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.view_similar_error_layout, 4);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.view_similar_top_divider, 6);
    }

    public l(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 7, G, H);
        RecyclerView recyclerView = (RecyclerView) objArrX[3];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[4]);
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        m mVar = (m) objArrX[5];
        View view2 = (View) objArrX[6];
        super(9, view, gVar);
        this.w = recyclerView;
        this.x = bVar;
        this.y = frameLayout;
        this.z = bVar2;
        this.A = mVar;
        this.B = view2;
        this.F = -1L;
        recyclerView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.E = constraintLayout;
        constraintLayout.setTag(null);
        bVar.f6555e = this;
        frameLayout.setTag(null);
        bVar2.f6555e = this;
        if (mVar != null) {
            mVar.f10148k = this;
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.A.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            this.C = (in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h) obj;
            synchronized (this) {
                this.F |= 512;
            }
            c(225);
            C();
            return true;
        }
        if (118 != i2) {
            return false;
        }
        this.D = (in.swiggy.android.instamartcommons.fragments.splitPageOverlay.j) obj;
        synchronized (this) {
            this.F |= FileUtils.ONE_KB;
        }
        c(118);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x017e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0189  */
    /* JADX WARN: Code duplicated, block: B:108:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:111:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:114:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:117:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:120:0x01df  */
    /* JADX WARN: Code duplicated, block: B:123:0x023c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0244  */
    /* JADX WARN: Code duplicated, block: B:128:0x0255  */
    /* JADX WARN: Code duplicated, block: B:131:0x026c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0274  */
    /* JADX WARN: Code duplicated, block: B:137:0x0288  */
    /* JADX WARN: Code duplicated, block: B:139:0x0295  */
    /* JADX WARN: Code duplicated, block: B:142:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:145:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:148:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x009a  */
    /* JADX WARN: Code duplicated, block: B:47:0x009f  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:53:0x00af  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:73:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0108  */
    /* JADX WARN: Code duplicated, block: B:76:0x010d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0115  */
    /* JADX WARN: Code duplicated, block: B:80:0x011c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0127  */
    /* JADX WARN: Code duplicated, block: B:87:0x012c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0133  */
    /* JADX WARN: Code duplicated, block: B:92:0x013c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x013e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0141  */
    /* JADX WARN: Code duplicated, block: B:97:0x0149  */
    /* JADX WARN: Code duplicated, block: B:98:0x0158  */
    /* JADX WARN: Code duplicated, block: B:99:0x0165  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        boolean z2;
        in.swiggy.android.viewmodelfactoryutils.d dVarC;
        in.swiggy.android.discovery.splitpage.i iVar;
        long j3;
        boolean z3;
        int i2;
        Pair pair;
        q qVar;
        in.swiggy.android.mxn.grid.helpers.f fVar;
        in.swiggy.android.dinersone.viewmodel.scenes.h hVar;
        int i3;
        int i4;
        com.github.rubensousa.gravitysnaphelper.a aVar;
        HashMap map;
        BusinessLine businessLine;
        z zVar;
        z zVar2;
        HashMap map2;
        BusinessLine businessLine2;
        boolean z4;
        in.swiggy.android.mxn.grid.helpers.f fVar2;
        boolean z5;
        Pair pair2;
        q qVar2;
        ObservableInt observableInt;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h hVar2 = this.C;
        in.swiggy.android.instamartcommons.fragments.splitPageOverlay.j jVar = this.D;
        long j4 = 2624;
        long j5 = 2560;
        if ((2628 & j2) != 0) {
            if ((j2 & 2560) == 0) {
                dVarC = null;
            } else {
                in.swiggy.android.viewmodelfactoryutils.error.j jVar2 = hVar2 != null ? (in.swiggy.android.viewmodelfactoryutils.error.j) hVar2.O.getF87262a() : null;
                if (jVar2 != null) {
                    dVarC = jVar2.c();
                } else {
                    dVarC = null;
                }
            }
            if ((j2 & 2564) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean2 = hVar2 != null ? hVar2.S : null;
                R(2, observableBoolean2);
                if (observableBoolean2 != null) {
                    z = observableBoolean2.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & 2624) != 0) {
                j4 = 2624;
                ObservableField observableField2 = hVar2 != null ? hVar2.W : null;
                R(6, observableField2);
                iVar = observableField2 != null ? (in.swiggy.android.discovery.splitpage.i) observableField2.e() : null;
                z2 = iVar != null;
            } else {
                z2 = false;
            }
            if ((j2 & 3483) != 0) {
                j3 = 2564;
                if ((j2 & 3075) != 0) {
                    if (jVar != null) {
                        observableInt2 = jVar.n;
                        observableInt3 = jVar.o;
                    } else {
                        observableInt2 = null;
                        observableInt3 = null;
                    }
                    R(0, observableInt2);
                    R(1, observableInt3);
                    if (observableInt2 != null) {
                        i3 = observableInt2.b;
                    } else {
                        i3 = 0;
                    }
                    if (observableInt3 != null) {
                        i4 = observableInt3.b;
                    } else {
                        i4 = 0;
                    }
                } else {
                    i3 = 0;
                    i4 = 0;
                }
                if ((j2 & 3072) != 0 || jVar == null) {
                    map2 = null;
                    hVar = null;
                    aVar = null;
                    businessLine2 = null;
                } else {
                    aVar = new com.github.rubensousa.gravitysnaphelper.a(2);
                    map2 = (HashMap) jVar.q.getF87262a();
                    businessLine2 = jVar.f55122l;
                    hVar = jVar.r;
                }
                if ((j2 & 3200) != 0) {
                    if (jVar != null) {
                        fVar2 = (in.swiggy.android.mxn.grid.helpers.f) jVar.s.getF87262a();
                        observableBoolean = jVar.t;
                    } else {
                        observableBoolean = null;
                        fVar2 = null;
                    }
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                } else {
                    j2 = j2;
                    z4 = false;
                    fVar2 = null;
                }
                if ((j2 & 3080) != 0) {
                    if (jVar != null) {
                        observableField = jVar.u;
                    } else {
                        observableField = null;
                    }
                    z5 = z4;
                    R(3, observableField);
                    pair2 = observableField != null ? (Pair) observableField.e() : null;
                    if ((j2 & 3088) != 0) {
                        if (jVar != null) {
                            qVar2 = jVar.f55123m;
                        } else {
                            qVar2 = null;
                        }
                        T(4, qVar2);
                    } else {
                        qVar2 = null;
                    }
                    if ((j2 & 3328) == 0) {
                        HashMap map3 = map2;
                        fVar = fVar2;
                        pair = pair2;
                        map = map3;
                        qVar = qVar2;
                        businessLine = businessLine2;
                        z3 = z5;
                        i2 = 0;
                    } else {
                        if (jVar != null) {
                            observableInt = jVar.p;
                        } else {
                            observableInt = null;
                        }
                        R(8, observableInt);
                        if (observableInt != null) {
                            HashMap map4 = map2;
                            fVar = fVar2;
                            pair = pair2;
                            map = map4;
                            qVar = qVar2;
                            businessLine = businessLine2;
                            i2 = observableInt.b;
                            z3 = z5;
                        } else {
                            HashMap map5 = map2;
                            fVar = fVar2;
                            pair = pair2;
                            map = map5;
                            qVar = qVar2;
                            businessLine = businessLine2;
                            z3 = z5;
                            i2 = 0;
                        }
                    }
                } else {
                    z5 = z4;
                }
                if ((j2 & 3088) != 0) {
                    if (jVar != null) {
                        qVar2 = jVar.f55123m;
                    } else {
                        qVar2 = null;
                    }
                    T(4, qVar2);
                } else {
                    qVar2 = null;
                }
                if ((j2 & 3328) == 0) {
                    HashMap map6 = map2;
                    fVar = fVar2;
                    pair = pair2;
                    map = map6;
                    qVar = qVar2;
                    businessLine = businessLine2;
                    z3 = z5;
                    i2 = 0;
                } else {
                    if (jVar != null) {
                        observableInt = jVar.p;
                    } else {
                        observableInt = null;
                    }
                    R(8, observableInt);
                    if (observableInt != null) {
                        HashMap map7 = map2;
                        fVar = fVar2;
                        pair = pair2;
                        map = map7;
                        qVar = qVar2;
                        businessLine = businessLine2;
                        i2 = observableInt.b;
                        z3 = z5;
                    } else {
                        HashMap map8 = map2;
                        fVar = fVar2;
                        pair = pair2;
                        map = map8;
                        qVar = qVar2;
                        businessLine = businessLine2;
                        z3 = z5;
                        i2 = 0;
                    }
                }
            } else {
                j2 = j2;
                j3 = 2564;
                j5 = 2560;
                z3 = false;
                i2 = 0;
                pair = null;
                qVar = null;
                fVar = null;
                hVar = null;
                i3 = 0;
                i4 = 0;
                aVar = null;
                map = null;
                businessLine = null;
            }
            if ((j2 & 3080) != 0) {
                in.swiggy.android.instamart_widgets_kit.bindingadapters.f.b(this.w, pair);
            }
            if ((j2 & 3072) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.s0(this.w, hVar);
                in.swiggy.android.mvvm.bindingadapters.b.C0(this.w, aVar);
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.w, map, true, false, null, null, 0, 0, businessLine, false, null);
            }
            if ((j2 & 3088) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, qVar);
            }
            if ((j2 & 3200) != 0) {
                w.u(this.w, fVar, z3);
            }
            if ((j2 & 3075) != 0) {
                in.swiggy.android.foodcartcommons.services.c.R(this.w, i3, i4);
            }
            if ((j2 & 3328) != 0) {
                in.swiggy.android.commonapp.bindingadapters.c.l0(this.w, i2, false);
            }
            if ((j2 & 2048) != 0) {
                ConstraintLayout constraintLayout = this.E;
                constraintLayout.setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(constraintLayout.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp), 9));
                constraintLayout.setClipToOutline(true);
                ConstraintLayout constraintLayout2 = this.E;
                in.swiggy.android.instamart_widgets.di.a.M(constraintLayout2, constraintLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp), this.E.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp), this.E.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp), this.E.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp), z.n(this.E, in.swiggy.android.instamartcommons.b.white));
            }
            if ((j2 & j3) != 0) {
                if (!this.x.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z);
                }
                if (this.x.m()) {
                    ((z) this.x.b).N(96, Boolean.valueOf(z));
                }
            }
            if ((j2 & j5) != 0) {
                if (this.x.m()) {
                    ((z) this.x.b).N(225, dVarC);
                }
                this.A.Z(hVar2);
            }
            if ((j2 & j4) != 0) {
                com.facebook.appevents.c.z0(this.y, z2);
                if (!this.z.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z2);
                }
                if (this.z.m()) {
                    ((z) this.z.b).N(225, iVar);
                }
            }
            this.A.h();
            zVar = (z) this.x.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (z) this.z.b;
            if (zVar2 != null) {
                zVar2.h();
            }
        }
        z = false;
        z2 = false;
        dVarC = null;
        iVar = null;
        if ((j2 & 3483) != 0) {
            j3 = 2564;
            if ((j2 & 3075) != 0) {
                if (jVar != null) {
                    observableInt2 = jVar.n;
                    observableInt3 = jVar.o;
                } else {
                    observableInt2 = null;
                    observableInt3 = null;
                }
                R(0, observableInt2);
                R(1, observableInt3);
                if (observableInt2 != null) {
                    i3 = observableInt2.b;
                } else {
                    i3 = 0;
                }
                if (observableInt3 != null) {
                    i4 = observableInt3.b;
                } else {
                    i4 = 0;
                }
            } else {
                i3 = 0;
                i4 = 0;
            }
            if ((j2 & 3072) != 0) {
                map2 = null;
                hVar = null;
                aVar = null;
                businessLine2 = null;
            } else {
                map2 = null;
                hVar = null;
                aVar = null;
                businessLine2 = null;
            }
            if ((j2 & 3200) != 0) {
                if (jVar != null) {
                    fVar2 = (in.swiggy.android.mxn.grid.helpers.f) jVar.s.getF87262a();
                    observableBoolean = jVar.t;
                } else {
                    observableBoolean = null;
                    fVar2 = null;
                }
                R(7, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                } else {
                    z4 = false;
                }
            } else {
                j2 = j2;
                z4 = false;
                fVar2 = null;
            }
            if ((j2 & 3080) != 0) {
                if (jVar != null) {
                    observableField = jVar.u;
                } else {
                    observableField = null;
                }
                z5 = z4;
                R(3, observableField);
                if (observableField != null) {
                }
                if ((j2 & 3088) != 0) {
                    if (jVar != null) {
                        qVar2 = jVar.f55123m;
                    } else {
                        qVar2 = null;
                    }
                    T(4, qVar2);
                } else {
                    qVar2 = null;
                }
                if ((j2 & 3328) == 0) {
                    HashMap map9 = map2;
                    fVar = fVar2;
                    pair = pair2;
                    map = map9;
                    qVar = qVar2;
                    businessLine = businessLine2;
                    z3 = z5;
                    i2 = 0;
                } else {
                    if (jVar != null) {
                        observableInt = jVar.p;
                    } else {
                        observableInt = null;
                    }
                    R(8, observableInt);
                    if (observableInt != null) {
                        HashMap map10 = map2;
                        fVar = fVar2;
                        pair = pair2;
                        map = map10;
                        qVar = qVar2;
                        businessLine = businessLine2;
                        i2 = observableInt.b;
                        z3 = z5;
                    } else {
                        HashMap map11 = map2;
                        fVar = fVar2;
                        pair = pair2;
                        map = map11;
                        qVar = qVar2;
                        businessLine = businessLine2;
                        z3 = z5;
                        i2 = 0;
                    }
                }
            } else {
                z5 = z4;
            }
            if ((j2 & 3088) != 0) {
                if (jVar != null) {
                    qVar2 = jVar.f55123m;
                } else {
                    qVar2 = null;
                }
                T(4, qVar2);
            } else {
                qVar2 = null;
            }
            if ((j2 & 3328) == 0) {
                HashMap map12 = map2;
                fVar = fVar2;
                pair = pair2;
                map = map12;
                qVar = qVar2;
                businessLine = businessLine2;
                z3 = z5;
                i2 = 0;
            } else {
                if (jVar != null) {
                    observableInt = jVar.p;
                } else {
                    observableInt = null;
                }
                R(8, observableInt);
                if (observableInt != null) {
                    HashMap map13 = map2;
                    fVar = fVar2;
                    pair = pair2;
                    map = map13;
                    qVar = qVar2;
                    businessLine = businessLine2;
                    i2 = observableInt.b;
                    z3 = z5;
                } else {
                    HashMap map14 = map2;
                    fVar = fVar2;
                    pair = pair2;
                    map = map14;
                    qVar = qVar2;
                    businessLine = businessLine2;
                    z3 = z5;
                    i2 = 0;
                }
            }
        } else {
            j2 = j2;
            j3 = 2564;
            j5 = 2560;
            z3 = false;
            i2 = 0;
            pair = null;
            qVar = null;
            fVar = null;
            hVar = null;
            i3 = 0;
            i4 = 0;
            aVar = null;
            map = null;
            businessLine = null;
        }
        if ((j2 & 3080) != 0) {
            in.swiggy.android.instamart_widgets_kit.bindingadapters.f.b(this.w, pair);
        }
        if ((j2 & 3072) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.s0(this.w, hVar);
            in.swiggy.android.mvvm.bindingadapters.b.C0(this.w, aVar);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.w, map, true, false, null, null, 0, 0, businessLine, false, null);
        }
        if ((j2 & 3088) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, qVar);
        }
        if ((j2 & 3200) != 0) {
            w.u(this.w, fVar, z3);
        }
        if ((j2 & 3075) != 0) {
            in.swiggy.android.foodcartcommons.services.c.R(this.w, i3, i4);
        }
        if ((j2 & 3328) != 0) {
            in.swiggy.android.commonapp.bindingadapters.c.l0(this.w, i2, false);
        }
        if ((j2 & 2048) != 0) {
            ConstraintLayout constraintLayout3 = this.E;
            constraintLayout3.setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(constraintLayout3.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp), 9));
            constraintLayout3.setClipToOutline(true);
            ConstraintLayout constraintLayout4 = this.E;
            in.swiggy.android.instamart_widgets.di.a.M(constraintLayout4, constraintLayout4.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp), this.E.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp), this.E.getResources().getDimension(in.swiggy.android.commonapp.f.dls_ck_dimen_16dp), this.E.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp), z.n(this.E, in.swiggy.android.instamartcommons.b.white));
        }
        if ((j2 & j3) != 0) {
            if (!this.x.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z);
            }
            if (this.x.m()) {
                ((z) this.x.b).N(96, Boolean.valueOf(z));
            }
        }
        if ((j2 & j5) != 0) {
            if (this.x.m()) {
                ((z) this.x.b).N(225, dVarC);
            }
            this.A.Z(hVar2);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.z0(this.y, z2);
            if (!this.z.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z2);
            }
            if (this.z.m()) {
                ((z) this.z.b).N(225, iVar);
            }
        }
        this.A.h();
        zVar = (z) this.x.b;
        if (zVar != null) {
            zVar.h();
        }
        zVar2 = (z) this.z.b;
        if (zVar2 != null) {
            zVar2.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.F != 0) {
                    return true;
                }
                return this.A.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.F = 2048L;
        }
        this.A.t();
        C();
    }
}
