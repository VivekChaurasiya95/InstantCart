package in.swiggy.android.imshoppinglist.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.ShoppingListV2FragmentViewModel;
import in.swiggy.android.tejas.im.actionMenu.ActionMenuItemEntity;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends z {
    public static final SparseIntArray F;
    public final DlsTextView A;
    public final DlsTextView B;
    public ShoppingListV2FragmentViewModel C;
    public j D;
    public long E;
    public final ShimmerFrameLayout w;
    public final DlsTextView x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imshoppinglist.d.title, 5);
        sparseIntArray.put(in.swiggy.android.imshoppinglist.d.subtitle, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = z.x(gVar, view, 7, null, F);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        View view2 = (View) objArrX[6];
        View view3 = (View) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[2];
        this.w = shimmerFrameLayout;
        this.x = dlsTextView;
        this.y = view2;
        this.z = view3;
        this.A = dlsTextView2;
        this.B = dlsTextView3;
        this.E = -1L;
        constraintLayout.setTag(null);
        shimmerFrameLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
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
        Z((ShoppingListV2FragmentViewModel) obj);
        return true;
    }

    public final void Z(ShoppingListV2FragmentViewModel shoppingListV2FragmentViewModel) {
        this.C = shoppingListV2FragmentViewModel;
        synchronized (this) {
            this.E |= 32;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:78:0x0104  */
    /* JADX WARN: Code duplicated, block: B:91:0x013a  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        j jVar;
        String str;
        String str2;
        ActionMenuItemEntity actionMenuItemEntity;
        String str3;
        boolean zBooleanValue;
        int iF;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String str4;
        String text;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        ShoppingListV2FragmentViewModel shoppingListV2FragmentViewModel = this.C;
        ObservableField observableField = null;
        if ((127 & j2) != 0) {
            long j7 = j2 & 101;
            j5 = 112;
            if (j7 != 0) {
                ObservableField observableField2 = shoppingListV2FragmentViewModel != null ? shoppingListV2FragmentViewModel.G : null;
                R(0, observableField2);
                iF = z.F(observableField2 != null ? (Integer) observableField2.e() : null);
                z = iF == 0;
                if (j7 != 0) {
                    j2 = z ? j2 | 256 : j2 | 128;
                }
            } else {
                iF = 0;
                z = false;
            }
            if ((j2 & 98) == 0) {
                str4 = null;
            } else {
                ObservableField observableField3 = shoppingListV2FragmentViewModel != null ? shoppingListV2FragmentViewModel.D : null;
                R(1, observableField3);
                if (observableField3 != null) {
                    str4 = (String) observableField3.e();
                } else {
                    str4 = null;
                }
            }
            if ((j2 & 96) == 0 || shoppingListV2FragmentViewModel == null) {
                jVar = null;
                zBooleanValue = false;
            } else {
                jVar = this.D;
                if (jVar == null) {
                    jVar = new j(0);
                    this.D = jVar;
                }
                jVar.b = shoppingListV2FragmentViewModel;
                zBooleanValue = ((Boolean) shoppingListV2FragmentViewModel.M.getF87262a()).booleanValue();
            }
            if ((j2 & 100) != 0) {
                j6 = 104;
                observableField = shoppingListV2FragmentViewModel != null ? shoppingListV2FragmentViewModel.K : null;
                R(2, observableField);
                actionMenuItemEntity = observableField != null ? (ActionMenuItemEntity) observableField.e() : null;
                text = actionMenuItemEntity != null ? actionMenuItemEntity.getText() : null;
            } else {
                j6 = 104;
                observableField = null;
                actionMenuItemEntity = null;
                text = null;
            }
            if ((j2 & j6) != 0) {
                j3 = 100;
                ObservableField observableField4 = shoppingListV2FragmentViewModel != null ? shoppingListV2FragmentViewModel.E : null;
                R(3, observableField4);
                if (observableField4 != null) {
                    str3 = (String) observableField4.e();
                }
                if ((j2 & 112) != 0) {
                    if (shoppingListV2FragmentViewModel != null) {
                        observableBoolean = shoppingListV2FragmentViewModel.F;
                    } else {
                        observableBoolean = null;
                    }
                    j4 = 96;
                    R(4, observableBoolean);
                    z2 = observableBoolean != null ? observableBoolean.b : false;
                    str2 = str4;
                    str = text;
                } else {
                    j4 = 96;
                }
                str2 = str4;
                str = text;
            } else {
                j3 = 100;
            }
            str3 = null;
            if ((j2 & 112) != 0) {
                if (shoppingListV2FragmentViewModel != null) {
                    observableBoolean = shoppingListV2FragmentViewModel.F;
                } else {
                    observableBoolean = null;
                }
                j4 = 96;
                R(4, observableBoolean);
                if (observableBoolean != null) {
                }
                str2 = str4;
                str = text;
            } else {
                j4 = 96;
            }
            str2 = str4;
            str = text;
        } else {
            j3 = 100;
            j4 = 96;
            j5 = 112;
            j6 = 104;
            jVar = null;
            str = null;
            str2 = null;
            actionMenuItemEntity = null;
            str3 = null;
            zBooleanValue = false;
            iF = 0;
            z = false;
            z2 = false;
        }
        if ((j2 & 256) == 0) {
            z3 = false;
        } else {
            ObservableField observableField5 = shoppingListV2FragmentViewModel != null ? shoppingListV2FragmentViewModel.K : observableField;
            R(2, observableField5);
            if (observableField5 != null) {
                actionMenuItemEntity = (ActionMenuItemEntity) observableField5.e();
            }
            if (actionMenuItemEntity != null) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        long j8 = j2 & 101;
        if (j8 != 0) {
            if (!z) {
                z3 = false;
            }
            z4 = z3;
        } else {
            z4 = false;
        }
        if ((j2 & j4) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.w, zBooleanValue);
            com.facebook.appevents.c.o0(this.x, jVar);
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.z0(this.w, z2);
        }
        if (j8 != 0) {
            com.facebook.appevents.c.z0(this.x, z4);
        }
        if ((j2 & j3) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if ((97 & j2) != 0) {
            kotlin.jvm.internal.m.d(this.A, iF);
            kotlin.jvm.internal.m.d(this.B, iF);
        }
        if ((j2 & 98) != 0) {
            com.bumptech.glide.d.y0(this.A, str2);
        }
        if ((j2 & j6) != 0) {
            com.bumptech.glide.d.y0(this.B, str3);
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
