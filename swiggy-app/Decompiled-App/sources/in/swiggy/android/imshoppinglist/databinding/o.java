package in.swiggy.android.imshoppinglist.databinding;

import android.text.SpannableString;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mxn.bindingadapters.w;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends z {
    public static final SparseIntArray B;
    public long A;
    public final SwiggyCommonRecyclerView w;
    public final ConstraintLayout x;
    public final DlsTextView y;
    public in.swiggy.android.imshoppinglist.viewmodels.f z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imshoppinglist.d.txt_action, 4);
        sparseIntArray.put(in.swiggy.android.imshoppinglist.d.image_action, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, B);
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[2];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = swiggyCommonRecyclerView;
        this.x = constraintLayout;
        this.y = dlsTextView;
        this.A = -1L;
        swiggyCommonRecyclerView.setTag(null);
        constraintLayout.setTag(null);
        constraintLayout2.setTag(null);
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
                this.A |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.imshoppinglist.viewmodels.f) obj;
        synchronized (this) {
            this.A |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:40:0x0096  */
    /* JADX WARN: Code duplicated, block: B:43:0x009d  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c2  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        androidx.databinding.q qVar;
        in.swiggy.android.mxn.grid.helpers.f fVar;
        in.swiggy.android.listingkit.c cVar;
        in.swiggy.android.listingkit.f fVar2;
        in.swiggy.android.imshoppinglist.viewmodels.e eVar;
        SpannableString spannableString;
        HashMap map;
        int i2;
        boolean z;
        in.swiggy.android.listingkit.c cVar2;
        in.swiggy.android.listingkit.f fVar3;
        HashMap mapA;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        in.swiggy.android.mxn.grid.nativemxn.j jVar;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.imshoppinglist.viewmodels.f fVar4 = this.z;
        long j5 = 52;
        if ((63 & j2) != 0) {
            if ((j2 & 48) != 0) {
                if (fVar4 != null) {
                    cVar2 = fVar4.p;
                    j3 = 56;
                    fVar3 = (in.swiggy.android.listingkit.f) fVar4.q.getF87262a();
                    eVar = fVar4.s;
                    j4 = 50;
                    jVar = fVar4.f53382j;
                } else {
                    j3 = 56;
                    j4 = 50;
                    cVar2 = null;
                    fVar3 = null;
                    eVar = null;
                    jVar = null;
                }
                mapA = jVar != null ? jVar.a() : null;
            } else {
                j3 = 56;
                j4 = 50;
                cVar2 = null;
                fVar3 = null;
                eVar = null;
                mapA = null;
            }
            if ((j2 & 49) == 0) {
                i2 = 0;
            } else {
                ObservableInt observableInt = fVar4 != null ? fVar4.f53385m : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
            if ((j2 & 52) != 0) {
                if (fVar4 != null) {
                    fVar = fVar4.r;
                    observableBoolean = fVar4.o;
                } else {
                    fVar = null;
                    observableBoolean = null;
                }
                R(2, observableBoolean);
                boolean z2 = observableBoolean != null ? observableBoolean.b : false;
                if ((j2 & j4) == 0) {
                    spannableString = null;
                } else {
                    if (fVar4 != null) {
                        observableField = fVar4.n;
                    } else {
                        observableField = null;
                    }
                    R(1, observableField);
                    if (observableField != null) {
                        spannableString = (SpannableString) observableField.e();
                    } else {
                        spannableString = null;
                    }
                }
                if ((j2 & j3) != 0) {
                    if (fVar4 != null) {
                        qVar = fVar4.f53384l;
                    } else {
                        qVar = null;
                    }
                    T(3, qVar);
                    cVar = cVar2;
                } else {
                    cVar = cVar2;
                    qVar = null;
                }
                map = mapA;
                fVar2 = fVar3;
                z = z2;
            } else {
                j5 = 52;
                fVar = null;
            }
            if ((j2 & j4) == 0) {
                spannableString = null;
            } else {
                if (fVar4 != null) {
                    observableField = fVar4.n;
                } else {
                    observableField = null;
                }
                R(1, observableField);
                if (observableField != null) {
                    spannableString = (SpannableString) observableField.e();
                } else {
                    spannableString = null;
                }
            }
            if ((j2 & j3) != 0) {
                if (fVar4 != null) {
                    qVar = fVar4.f53384l;
                } else {
                    qVar = null;
                }
                T(3, qVar);
                cVar = cVar2;
            } else {
                cVar = cVar2;
                qVar = null;
            }
            map = mapA;
            fVar2 = fVar3;
            z = z2;
        } else {
            j5 = 52;
            j3 = 56;
            j4 = 50;
            qVar = null;
            fVar = null;
            cVar = null;
            fVar2 = null;
            eVar = null;
            spannableString = null;
            map = null;
            i2 = 0;
            z = false;
        }
        if ((j2 & j3) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, qVar);
        }
        if ((j2 & 49) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.L(this.w, i2);
        }
        if ((j2 & 48) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.o0(this.w, fVar2);
            in.swiggy.android.mvvm.bindingadapters.b.x0(this.w, cVar);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.w, map, false, false, null, null, 0, 0, null, false, null);
            com.facebook.appevents.c.o0(this.x, eVar);
        }
        if ((j2 & j5) != 0) {
            w.u(this.w, fVar, z);
        }
        if ((32 & j2) != 0) {
            SwiggyCommonRecyclerView swiggyCommonRecyclerView = this.w;
            androidx.transition.o.J(swiggyCommonRecyclerView, Float.valueOf(swiggyCommonRecyclerView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_8dp)), null);
        }
        if ((j2 & j4) != 0) {
            com.bumptech.glide.d.y0(this.y, spannableString);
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
            this.A = 32L;
        }
        C();
    }
}
