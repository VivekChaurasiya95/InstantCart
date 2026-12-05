package in.swiggy.android.menupage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class r0 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public in.swiggy.android.menupage.viewmodel.x A;
    public long B;
    public final RecyclerView w;
    public final View x;
    public final RecyclerView y;
    public final RelativeLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.line, 3);
        sparseIntArray.put(in.swiggy.android.menupage.i.left_top_arc, 4);
        sparseIntArray.put(in.swiggy.android.menupage.i.right_top_arc, 5);
        sparseIntArray.put(in.swiggy.android.menupage.i.left_bottom_arc, 6);
        sparseIntArray.put(in.swiggy.android.menupage.i.right_bottom_arc, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(androidx.databinding.g gVar, View view) {
        super(8, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, null, C);
        RecyclerView recyclerView = (RecyclerView) objArrX[2];
        View view2 = (View) objArrX[3];
        RecyclerView recyclerView2 = (RecyclerView) objArrX[1];
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[0];
        this.w = recyclerView;
        this.x = view2;
        this.y = recyclerView2;
        this.z = relativeLayout;
        this.B = -1L;
        recyclerView.setTag(null);
        recyclerView2.setTag(null);
        relativeLayout.setTag(null);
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
                    this.B |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 128;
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
        this.A = (in.swiggy.android.menupage.viewmodel.x) obj;
        synchronized (this) {
            this.B |= 256;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00af  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00be  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00df  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        int i2;
        androidx.recyclerview.widget.u uVar;
        int i3;
        androidx.databinding.q qVar;
        int i4;
        ObservableArrayList observableArrayList;
        int i5;
        int i6;
        boolean z;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableBoolean observableBoolean;
        ObservableInt observableInt3;
        ObservableInt observableInt4;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.menupage.viewmodel.x xVar = this.A;
        if ((1023 & j2) != 0) {
            if ((j2 & 773) != 0) {
                if (xVar != null) {
                    observableInt3 = xVar.f56947h;
                    observableInt4 = xVar.p;
                } else {
                    observableInt3 = null;
                    observableInt4 = null;
                }
                R(0, observableInt3);
                R(2, observableInt4);
                i3 = observableInt3 != null ? observableInt3.b : 0;
                i4 = observableInt4 != null ? observableInt4.b : 0;
            } else {
                i3 = 0;
                i4 = 0;
            }
            uVar = ((j2 & 768) == 0 || xVar == null) ? null : new androidx.recyclerview.widget.u(xVar, 21);
            if ((j2 & 770) != 0) {
                qVar = xVar != null ? xVar.f56946g : null;
                T(1, qVar);
            } else {
                qVar = null;
            }
            if ((j2 & 776) != 0) {
                j5 = 864;
                observableArrayList = xVar != null ? xVar.f56944e : null;
                T(3, observableArrayList);
            } else {
                j5 = 864;
                observableArrayList = null;
            }
            if ((j2 & 784) != 0) {
                ObservableInt observableInt5 = xVar != null ? xVar.r : null;
                j3 = 784;
                R(4, observableInt5);
                i5 = observableInt5 != null ? observableInt5.b : 0;
                if ((j2 & j5) != 0) {
                    if (xVar != null) {
                        observableInt2 = xVar.f56948i;
                        observableBoolean = xVar.f56949j;
                    } else {
                        observableInt2 = null;
                        observableBoolean = null;
                    }
                    j4 = 776;
                    R(5, observableInt2);
                    R(6, observableBoolean);
                    if (observableInt2 != null) {
                        i6 = observableInt2.b;
                    } else {
                        i6 = 0;
                    }
                    z = observableBoolean != null ? observableBoolean.b : false;
                    if ((j2 & 896) == 0) {
                        i2 = 0;
                    } else {
                        if (xVar != null) {
                            observableInt = xVar.n;
                        } else {
                            observableInt = null;
                        }
                        R(7, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                        } else {
                            i2 = 0;
                        }
                    }
                } else {
                    j4 = 776;
                    i6 = 0;
                }
                if ((j2 & 896) == 0) {
                    i2 = 0;
                } else {
                    if (xVar != null) {
                        observableInt = xVar.n;
                    } else {
                        observableInt = null;
                    }
                    R(7, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    } else {
                        i2 = 0;
                    }
                }
            } else {
                j3 = 784;
            }
            if ((j2 & j5) != 0) {
                if (xVar != null) {
                    observableInt2 = xVar.f56948i;
                    observableBoolean = xVar.f56949j;
                } else {
                    observableInt2 = null;
                    observableBoolean = null;
                }
                j4 = 776;
                R(5, observableInt2);
                R(6, observableBoolean);
                if (observableInt2 != null) {
                    i6 = observableInt2.b;
                } else {
                    i6 = 0;
                }
                if (observableBoolean != null) {
                }
                if ((j2 & 896) == 0) {
                    i2 = 0;
                } else {
                    if (xVar != null) {
                        observableInt = xVar.n;
                    } else {
                        observableInt = null;
                    }
                    R(7, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    } else {
                        i2 = 0;
                    }
                }
            } else {
                j4 = 776;
                i6 = 0;
            }
            if ((j2 & 896) == 0) {
                i2 = 0;
            } else {
                if (xVar != null) {
                    observableInt = xVar.n;
                } else {
                    observableInt = null;
                }
                R(7, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
        } else {
            j3 = 784;
            j4 = 776;
            j5 = 864;
            i2 = 0;
            uVar = null;
            i3 = 0;
            qVar = null;
            i4 = 0;
            observableArrayList = null;
            i5 = 0;
            i6 = 0;
            z = false;
        }
        long j6 = 512 & j2;
        HashMap map = j6 != 0 ? (HashMap) in.swiggy.android.menupage.provider.f.f56533f.getF87262a() : null;
        if ((j2 & j4) != 0) {
            in.swiggy.android.menupage.bindingadapters.e.m0(this.w, observableArrayList);
        }
        if (j6 != 0) {
            in.swiggy.android.menupage.bindingadapters.e.o0(this.w, true);
            in.swiggy.android.menupage.bindingadapters.e.l0(this.w, map, true);
            com.facebook.appevents.c.n0(this.y, true);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.y, map, true, false, null, null, 0, 0, null, false, null);
        }
        if ((j2 & 768) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.C0(this.w, uVar);
        }
        if ((j2 & 773) != 0) {
            in.swiggy.android.menu.adapter.h.g(this.w, i3, i4);
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.k0(i5, this.y);
        }
        if ((j2 & 770) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, qVar);
        }
        if ((j2 & j5) != 0) {
            RecyclerView recyclerView = this.y;
            PopupWindow popupWindow = in.swiggy.android.menu.adapter.h.f55660a;
            recyclerView.getClass();
            d1 layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            int iY0 = linearLayoutManager != null ? linearLayoutManager.Y0() : 0;
            int iC1 = ((linearLayoutManager != null ? linearLayoutManager.c1() : 0) + iY0) / 2;
            int i7 = iC1 >= i6 ? iY0 - (iC1 - i6) : iY0 + (i6 - iC1);
            androidx.recyclerview.widget.v0 adapter = recyclerView.getAdapter();
            int iE = adapter != null ? adapter.e() : -1;
            if (i6 == 0 || z) {
                recyclerView.u0(i6);
            } else if (i7 >= 0 && i7 < iE) {
                com.google.android.material.datepicker.z zVar = new com.google.android.material.datepicker.z(recyclerView.getContext(), 6);
                zVar.f11538a = i7;
                if (linearLayoutManager != null) {
                    linearLayoutManager.O0(zVar);
                }
            }
        }
        if ((j2 & 896) != 0) {
            kotlin.jvm.internal.m.c0(i2, this.z);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 512L;
        }
        C();
    }
}
