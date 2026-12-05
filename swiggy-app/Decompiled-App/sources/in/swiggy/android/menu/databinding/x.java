package in.swiggy.android.menu.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.rating.RestaurantRatingComponent;

/* JADX INFO: loaded from: classes6.dex */
public final class x extends androidx.databinding.z {
    public static final SparseIntArray F;
    public final RestaurantRatingComponent A;
    public final DlsTextView B;
    public final ConstraintLayout C;
    public in.swiggy.android.menu.header.a0 D;
    public long E;
    public final DlsTextView w;
    public final DlsTextView x;
    public final AppCompatImageView y;
    public final AppCompatImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menu.e.dot_view, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, null, F);
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[7];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[5];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[4];
        RestaurantRatingComponent restaurantRatingComponent = (RestaurantRatingComponent) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[3];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[1];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = appCompatImageView;
        this.z = appCompatImageView2;
        this.A = restaurantRatingComponent;
        this.B = dlsTextView3;
        this.C = constraintLayout2;
        this.E = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        restaurantRatingComponent.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView3.setTag(null);
        constraintLayout2.setTag(null);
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
        Z((in.swiggy.android.menu.header.a0) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menu.header.a0 a0Var) {
        this.D = a0Var;
        synchronized (this) {
            this.E |= 32;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    /* JADX WARN: Code duplicated, block: B:41:0x0091  */
    /* JADX WARN: Code duplicated, block: B:44:0x009a  */
    /* JADX WARN: Code duplicated, block: B:46:0x009e  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00de  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ff  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        String str;
        in.swiggy.dls.componentkit.rating.b bVarB;
        in.swiggy.android.menu.header.w wVar;
        String str2;
        String str3;
        String str4;
        String string;
        String string2;
        String str5;
        boolean z;
        boolean z2;
        boolean z3;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.menu.header.a0 a0Var = this.D;
        long j5 = 96;
        long j6 = 100;
        if ((127 & j2) != 0) {
            if ((j2 & 97) == 0) {
                z3 = false;
            } else {
                ObservableBoolean observableBoolean2 = a0Var != null ? a0Var.r : null;
                R(0, observableBoolean2);
                if (observableBoolean2 != null) {
                    z3 = observableBoolean2.b;
                } else {
                    z3 = false;
                }
            }
            if ((j2 & 98) == 0) {
                str = null;
            } else {
                ObservableField observableField3 = a0Var != null ? a0Var.u : null;
                R(1, observableField3);
                if (observableField3 != null) {
                    str = (String) observableField3.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 100) != 0) {
                j3 = 112;
                if (a0Var != null) {
                    observableBoolean = a0Var.V;
                    wVar = a0Var.d0;
                    j4 = 104;
                    str2 = a0Var.W;
                } else {
                    j4 = 104;
                    observableBoolean = null;
                    wVar = null;
                    str2 = null;
                }
                R(2, observableBoolean);
                boolean z4 = observableBoolean != null ? observableBoolean.b : false;
                if ((j2 & 96) != 0 || a0Var == null) {
                    bVarB = null;
                    str3 = null;
                } else {
                    bVarB = a0Var.b();
                    str3 = a0Var.s;
                }
                if ((j2 & j4) != 0) {
                    if (a0Var != null) {
                        observableField2 = a0Var.p;
                    } else {
                        observableField2 = null;
                    }
                    R(3, observableField2);
                    if (observableField2 != null) {
                        str4 = (String) observableField2.e();
                    } else {
                        str4 = null;
                    }
                    string = this.x.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str4);
                } else {
                    str4 = null;
                    string = null;
                }
                if ((j2 & j3) != 0) {
                    if (a0Var != null) {
                        observableField = a0Var.q;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    String str6 = observableField != null ? (String) observableField.e() : null;
                    z2 = z3;
                    string2 = this.B.getResources().getString(in.swiggy.android.menu.h.rating_content_description, str6);
                    str5 = str6;
                } else {
                    z2 = z3;
                    string2 = null;
                    str5 = null;
                }
                z = z4;
            } else {
                j3 = 112;
                j4 = 104;
                wVar = null;
                str2 = null;
            }
            if ((j2 & 96) != 0) {
                bVarB = null;
                str3 = null;
            } else {
                bVarB = null;
                str3 = null;
            }
            if ((j2 & j4) != 0) {
                if (a0Var != null) {
                    observableField2 = a0Var.p;
                } else {
                    observableField2 = null;
                }
                R(3, observableField2);
                if (observableField2 != null) {
                    str4 = (String) observableField2.e();
                } else {
                    str4 = null;
                }
                string = this.x.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str4);
            } else {
                str4 = null;
                string = null;
            }
            if ((j2 & j3) != 0) {
                if (a0Var != null) {
                    observableField = a0Var.q;
                } else {
                    observableField = null;
                }
                R(4, observableField);
                if (observableField != null) {
                }
                z2 = z3;
                string2 = this.B.getResources().getString(in.swiggy.android.menu.h.rating_content_description, str6);
                str5 = str6;
            } else {
                z2 = z3;
                string2 = null;
                str5 = null;
            }
            z = z4;
        } else {
            j5 = 96;
            j6 = 100;
            j3 = 112;
            j4 = 104;
            str = null;
            bVarB = null;
            wVar = null;
            str2 = null;
            str3 = null;
            str4 = null;
            string = null;
            string2 = null;
            str5 = null;
            z = false;
            z2 = false;
        }
        if ((j2 & 98) != 0) {
            com.bumptech.glide.d.y0(this.w, str);
        }
        if ((j2 & j4) != 0) {
            if (androidx.databinding.z.p >= 4) {
                this.x.setContentDescription(string);
            }
            com.bumptech.glide.d.y0(this.x, str4);
        }
        if ((j2 & 97) != 0) {
            com.facebook.appevents.c.z0(this.y, z2);
        }
        if ((j2 & j5) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.y, str3, BucketKey$BucketKeyValue.PASSIVE);
            this.A.setDataModel(bVarB);
        }
        if ((j2 & j6) != 0) {
            com.facebook.appevents.c.z0(this.z, z);
            ConstraintLayout constraintLayout = this.C;
            PopupWindow popupWindow = in.swiggy.android.menu.adapter.h.f55660a;
            constraintLayout.getClass();
            str2.getClass();
            if (z) {
                constraintLayout.setOnClickListener(new in.swiggy.android.dodigitalmenu.bindings.a(constraintLayout, str2, wVar, 1));
            }
        }
        if ((j2 & j3) != 0) {
            if (androidx.databinding.z.p >= 4) {
                this.B.setContentDescription(string2);
            }
            com.bumptech.glide.d.y0(this.B, str5);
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
