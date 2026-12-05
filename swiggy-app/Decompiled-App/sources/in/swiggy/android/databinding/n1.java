package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commonsui.view.SwiggyEditTextView;
import in.swiggy.dls.componentkit.searchbar.hint.SearchQueryHintLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class n1 extends androidx.databinding.z {
    public static final SparseIntArray D;
    public in.swiggy.android.discovery.reorder.u A;
    public final com.google.android.material.snackbar.e B;
    public long C;
    public final SwiggyEditTextView w;
    public final ConstraintLayout x;
    public final SearchQueryHintLayout y;
    public final AppCompatImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.layout_search_query, 4);
        sparseIntArray.put(in.swiggy.android.s.search_query_container, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, D);
        SwiggyEditTextView swiggyEditTextView = (SwiggyEditTextView) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        SearchQueryHintLayout searchQueryHintLayout = (SearchQueryHintLayout) objArrX[1];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        this.w = swiggyEditTextView;
        this.x = constraintLayout;
        this.y = searchQueryHintLayout;
        this.z = appCompatImageView;
        this.B = new com.google.android.material.snackbar.e(this, 16);
        this.C = -1L;
        swiggyEditTextView.setTag(null);
        constraintLayout.setTag(null);
        searchQueryHintLayout.setTag(null);
        appCompatImageView.setTag(null);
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
                this.C |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.C |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.discovery.reorder.u) obj);
        return true;
    }

    public final void Z(in.swiggy.android.discovery.reorder.u uVar) {
        this.A = uVar;
        synchronized (this) {
            this.C |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0081  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        in.swiggy.dls.componentkit.searchbar.hint.b bVar;
        String str;
        in.swiggy.android.discovery.reorder.s sVar;
        boolean z;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.discovery.reorder.u uVar = this.A;
        long j4 = 16 & j2;
        int i2 = j4 != 0 ? in.swiggy.android.dls.f.textAppearanceBody1Regular : 0;
        if ((31 & j2) != 0) {
            if ((j2 & 25) == 0) {
                str = null;
            } else {
                ObservableField observableField2 = uVar != null ? uVar.F : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    str = (String) observableField2.e();
                } else {
                    str = null;
                }
            }
            sVar = ((j2 & 24) == 0 || uVar == null) ? null : uVar.x;
            if ((j2 & 26) != 0) {
                ObservableBoolean observableBoolean = uVar != null ? uVar.w : null;
                j3 = 28;
                R(1, observableBoolean);
                z = observableBoolean != null ? observableBoolean.b : false;
                if ((j2 & j3) == 0) {
                    bVar = null;
                } else {
                    if (uVar != null) {
                        observableField = uVar.K;
                    } else {
                        observableField = null;
                    }
                    R(2, observableField);
                    if (observableField != null) {
                        bVar = (in.swiggy.dls.componentkit.searchbar.hint.b) observableField.e();
                    } else {
                        bVar = null;
                    }
                }
            } else {
                j3 = 28;
            }
            if ((j2 & j3) == 0) {
                bVar = null;
            } else {
                if (uVar != null) {
                    observableField = uVar.K;
                } else {
                    observableField = null;
                }
                R(2, observableField);
                if (observableField != null) {
                    bVar = (in.swiggy.dls.componentkit.searchbar.hint.b) observableField.e();
                } else {
                    bVar = null;
                }
            }
        } else {
            j3 = 28;
            bVar = null;
            str = null;
            sVar = null;
            z = false;
        }
        if ((j2 & 25) != 0) {
            com.bumptech.glide.d.y0(this.w, str);
        }
        if (j4 != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.w, i2);
            com.bumptech.glide.d.z0(this.w, null, this.B);
            ConstraintLayout constraintLayout = this.x;
            in.swiggy.android.network.interceptors.v.B(constraintLayout, constraintLayout.getResources().getDimension(in.swiggy.android.q.dimen_16dp));
        }
        if ((j2 & j3) != 0) {
            this.y.setDataModel(bVar);
        }
        if ((j2 & 24) != 0) {
            com.facebook.appevents.c.o0(this.z, sVar);
        }
        if ((j2 & 26) != 0) {
            com.facebook.appevents.c.z0(this.z, z);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 16L;
        }
        C();
    }
}
