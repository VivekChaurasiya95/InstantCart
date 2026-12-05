package in.swiggy.android.imPdp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.z;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.v0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dish.databinding.w0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.feature.search.j0;
import in.swiggy.android.imPdp.viewmodels.l0;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends z {
    public static final SparseIntArray F;
    public final DlsTextView A;
    public l0 B;
    public final LinearLayout C;
    public w0 D;
    public long E;
    public final View w;
    public final RecyclerView x;
    public final RecyclerView y;
    public final FrameLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imPdp.m.show_more, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = z.x(gVar, view, 7, null, F);
        View view2 = (View) objArrX[3];
        RecyclerView recyclerView = (RecyclerView) objArrX[2];
        RecyclerView recyclerView2 = (RecyclerView) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[6];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        this.w = view2;
        this.x = recyclerView;
        this.y = recyclerView2;
        this.z = frameLayout;
        this.A = dlsTextView;
        this.E = -1L;
        view2.setTag(null);
        recyclerView.setTag(null);
        recyclerView2.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[4];
        this.C = linearLayout;
        linearLayout.setTag(null);
        dlsTextView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 8;
            }
            return true;
        }
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.E |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (l0) obj;
        synchronized (this) {
            this.E |= 32;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:101:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:103:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:104:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:107:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:108:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:114:0x01da  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:83:0x010e  */
    /* JADX WARN: Code duplicated, block: B:86:0x011e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0129  */
    /* JADX WARN: Code duplicated, block: B:92:0x0166  */
    /* JADX WARN: Code duplicated, block: B:95:0x019e  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r33v2, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r33v4 */
    /* JADX WARN: Type inference failed for: r33v5 */
    /* JADX WARN: Type inference failed for: r35v1, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r45v0, types: [androidx.databinding.z, in.swiggy.android.imPdp.databinding.v] */
    /* JADX WARN: Type inference failed for: r5v10, types: [androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1] */
    /* JADX WARN: Type inference failed for: r5v23, types: [dagger.a] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25, types: [in.swiggy.android.feature.search.j0] */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r8v2, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    @Override // androidx.databinding.z
    public final void g() throws Throwable {
        long j2;
        long j3;
        Throwable th;
        long j4;
        long j5;
        ObservableArrayList observableArrayList;
        ObservableArrayList observableArrayList2;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        boolean z;
        int i2;
        int i3;
        ?? r33;
        ?? r10;
        Object obj5;
        ?? r8;
        RecyclerView recyclerView;
        d1 layoutManager;
        ?? r5;
        int iY0;
        int iC1;
        int i4;
        int i5;
        v0 adapter;
        int iE;
        com.google.android.material.datepicker.z zVar;
        Object objB;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        ?? r6;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        l0 l0Var = this.B;
        if ((127 & j2) != 0) {
            if ((j2 & 97) != 0) {
                observableArrayList2 = l0Var != null ? l0Var.f52909j : null;
                T(0, observableArrayList2);
            } else {
                observableArrayList2 = null;
            }
            if ((j2 & 98) != 0) {
                observableArrayList = l0Var != null ? l0Var.f52908i : null;
                th = null;
                T(1, observableArrayList);
            } else {
                th = null;
                observableArrayList = null;
            }
            if ((j2 & 96) != 0) {
                if (l0Var != null) {
                    dagger.a aVar = l0Var.f52907h;
                    if (aVar == null) {
                        Intrinsics.l("searchViewProvider");
                        throw th;
                    }
                    j4 = 112;
                    w0 w0Var = this.D;
                    w0 w0Var2 = w0Var;
                    if (w0Var == null) {
                        w0 w0Var3 = new w0(28);
                        this.D = w0Var3;
                        w0Var2 = w0Var3;
                    }
                    w0Var2.b = l0Var;
                    r6 = aVar;
                    obj10 = w0Var2;
                    obj9 = l0Var.f52910k;
                } else {
                    j4 = 112;
                    Throwable th2 = th;
                    Throwable th3 = th2;
                    obj9 = th3;
                    r6 = th2;
                    obj10 = th3;
                }
                ?? r7 = r6 != 0 ? (j0) r6.get() : th;
                if (r7 != 0) {
                    objB = r7.b();
                    obj7 = obj10;
                    obj6 = obj9;
                } else {
                    objB = th;
                    obj7 = obj10;
                    obj6 = obj9;
                }
            } else {
                j4 = 112;
                objB = th;
                Object obj11 = objB;
                obj6 = obj11;
                obj7 = obj11;
            }
            long j6 = j2 & 100;
            j5 = 104;
            if (j6 != 0) {
                ?? r11 = l0Var != null ? l0Var.t : th;
                R(2, r11);
                boolean z2 = r11 != 0 ? r11.b : false;
                if (j6 != 0) {
                    j2 |= z2 ? 256L : 128L;
                }
                z = !z2;
                obj8 = z2 ? "Show less" : "Show more";
            } else {
                obj8 = th;
                z = false;
            }
            j3 = 100;
            if ((j2 & 104) == 0) {
                i2 = 0;
            } else {
                ?? r13 = l0Var != null ? l0Var.q : th;
                R(3, r13);
                if (r13 != 0) {
                    i2 = r13.b;
                } else {
                    i2 = 0;
                }
            }
            if ((j2 & j4) != 0) {
                ?? r14 = l0Var != null ? l0Var.s : th;
                R(4, r14);
                if (r14 != 0) {
                    i3 = r14.b;
                    r33 = objB;
                    r8 = obj7;
                    obj5 = obj6;
                    r10 = obj8;
                }
                if ((j2 & j3) != 0) {
                    com.facebook.appevents.c.z0(this.w, z);
                    com.bumptech.glide.d.y0(this.A, r10);
                }
                if ((j2 & 97) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, observableArrayList2);
                }
                if ((j2 & 96) != 0) {
                    RecyclerView recyclerView2 = this.x;
                    BusinessLine businessLine = BusinessLine.Instamart;
                    in.swiggy.android.mvvm.bindingadapters.b.K0(recyclerView2, r33, true, false, null, null, 0, 0, businessLine, false, null);
                    in.swiggy.android.mvvm.bindingadapters.b.K0(this.y, obj5, false, false, null, null, 0, 0, businessLine, false, null);
                    com.facebook.appevents.c.o0(this.C, r8);
                }
                if ((j2 & j4) != 0) {
                    RecyclerView recyclerView3 = this.x;
                    FrameLayout frameLayout = this.z;
                    WeakHashMap weakHashMap = in.swiggy.android.imPdp.i.f52766a;
                    recyclerView3.getClass();
                    frameLayout.getClass();
                    l0Var.getClass();
                    ViewGroup.LayoutParams layoutParams = recyclerView3.getLayoutParams();
                    layoutParams.getClass();
                    androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
                    eVar.Q = i3;
                    recyclerView3.setLayoutParams(eVar);
                    recyclerView3.post(new in.swiggy.android.feature.collection.i(frameLayout, frameLayout.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_240dp), recyclerView3, l0Var));
                    recyclerView3.requestLayout();
                }
                if ((j2 & j5) != 0) {
                    recyclerView = this.y;
                    WeakHashMap weakHashMap2 = in.swiggy.android.imPdp.i.f52766a;
                    recyclerView.getClass();
                    layoutManager = recyclerView.getLayoutManager();
                    if (layoutManager instanceof LinearLayoutManager) {
                        r5 = (LinearLayoutManager) layoutManager;
                    } else {
                        r5 = th;
                    }
                    if (r5 != 0) {
                        iY0 = r5.Y0();
                    } else {
                        iY0 = 0;
                    }
                    if (r5 != 0) {
                        iC1 = r5.c1();
                    } else {
                        iC1 = 0;
                    }
                    i4 = (iC1 + iY0) / 2;
                    if (i4 >= i2) {
                        i5 = iY0 - (i4 - i2);
                    } else {
                        i5 = iY0 + (i2 - i4);
                    }
                    if (i2 <= 2) {
                        i5 = 0;
                    }
                    adapter = recyclerView.getAdapter();
                    if (adapter != null) {
                        iE = adapter.e();
                    } else {
                        iE = -1;
                    }
                    if (i5 >= 0 && i5 < iE) {
                        zVar = new com.google.android.material.datepicker.z(recyclerView.getContext(), 4);
                        zVar.f11538a = i5;
                        if (r5 != 0) {
                            r5.O0(zVar);
                        }
                    }
                }
                if ((j2 & 98) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, observableArrayList);
                }
            }
            obj4 = objB;
            obj = obj7;
            obj2 = obj6;
            obj3 = obj8;
        } else {
            j3 = 100;
            th = null;
            j4 = 112;
            j5 = 104;
            observableArrayList = null;
            observableArrayList2 = null;
            obj = null;
            obj2 = null;
            obj3 = null;
            obj4 = null;
            z = false;
            i2 = 0;
        }
        i3 = 0;
        r8 = obj;
        obj5 = obj2;
        r10 = obj3;
        r33 = obj4;
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
            com.bumptech.glide.d.y0(this.A, r10);
        }
        if ((j2 & 97) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, observableArrayList2);
        }
        if ((j2 & 96) != 0) {
            RecyclerView recyclerView4 = this.x;
            BusinessLine businessLine2 = BusinessLine.Instamart;
            in.swiggy.android.mvvm.bindingadapters.b.K0(recyclerView4, r33, true, false, null, null, 0, 0, businessLine2, false, null);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.y, obj5, false, false, null, null, 0, 0, businessLine2, false, null);
            com.facebook.appevents.c.o0(this.C, r8);
        }
        if ((j2 & j4) != 0) {
            RecyclerView recyclerView5 = this.x;
            FrameLayout frameLayout2 = this.z;
            WeakHashMap weakHashMap3 = in.swiggy.android.imPdp.i.f52766a;
            recyclerView5.getClass();
            frameLayout2.getClass();
            l0Var.getClass();
            ViewGroup.LayoutParams layoutParams2 = recyclerView5.getLayoutParams();
            layoutParams2.getClass();
            androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) layoutParams2;
            eVar2.Q = i3;
            recyclerView5.setLayoutParams(eVar2);
            recyclerView5.post(new in.swiggy.android.feature.collection.i(frameLayout2, frameLayout2.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_240dp), recyclerView5, l0Var));
            recyclerView5.requestLayout();
        }
        if ((j2 & j5) != 0) {
            recyclerView = this.y;
            WeakHashMap weakHashMap4 = in.swiggy.android.imPdp.i.f52766a;
            recyclerView.getClass();
            layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                r5 = (LinearLayoutManager) layoutManager;
            } else {
                r5 = th;
            }
            if (r5 != 0) {
                iY0 = r5.Y0();
            } else {
                iY0 = 0;
            }
            if (r5 != 0) {
                iC1 = r5.c1();
            } else {
                iC1 = 0;
            }
            i4 = (iC1 + iY0) / 2;
            if (i4 >= i2) {
                i5 = iY0 - (i4 - i2);
            } else {
                i5 = iY0 + (i2 - i4);
            }
            if (i2 <= 2) {
                i5 = 0;
            }
            adapter = recyclerView.getAdapter();
            if (adapter != null) {
                iE = adapter.e();
            } else {
                iE = -1;
            }
            if (i5 >= 0) {
                zVar = new com.google.android.material.datepicker.z(recyclerView.getContext(), 4);
                zVar.f11538a = i5;
                if (r5 != 0) {
                    r5.O0(zVar);
                }
            }
        }
        if ((j2 & 98) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, observableArrayList);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 64L;
        }
        C();
    }
}
