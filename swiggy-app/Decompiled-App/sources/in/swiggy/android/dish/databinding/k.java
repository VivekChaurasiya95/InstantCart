package in.swiggy.android.dish.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends androidx.databinding.z {
    public static final androidx.work.impl.model.z I;
    public static final SparseIntArray J;
    public final androidx.compose.runtime.internal.b A;
    public final a0 B;
    public final ShapeableImageView C;
    public final ConstraintLayout D;
    public final c0 E;
    public final ImageView F;
    public in.swiggy.android.dish.pdp.viewmodels.c G;
    public long H;
    public final DlsTextView w;
    public final DlsTextView x;
    public final w y;
    public final View z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(11);
        I = zVar;
        zVar.Q(0, new String[]{"layout_dish_v4_header_layout", "layout_dish_v4_name_layout", "layout_dish_rating_layout"}, new int[]{7, 8, 9}, new int[]{in.swiggy.android.dish.h.layout_dish_v4_header_layout, in.swiggy.android.dish.h.layout_dish_v4_name_layout, in.swiggy.android.dish.h.layout_dish_rating_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.guiltFree_tag, 3);
        sparseIntArray.put(in.swiggy.android.dish.g.tags_layout, 10);
    }

    public k(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 11, I, J);
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        w wVar = (w) objArrX[9];
        View view2 = (View) objArrX[6];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]);
        a0 a0Var = (a0) objArrX[7];
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        c0 c0Var = (c0) objArrX[8];
        ImageView imageView = (ImageView) objArrX[2];
        super(6, view, gVar);
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = wVar;
        this.z = view2;
        this.A = bVar;
        this.B = a0Var;
        this.C = shapeableImageView;
        this.D = constraintLayout;
        this.E = c0Var;
        this.F = imageView;
        this.H = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        if (wVar != null) {
            wVar.f10148k = this;
        }
        view2.setTag(null);
        bVar.f6555e = this;
        if (a0Var != null) {
            a0Var.f10148k = this;
        }
        shapeableImageView.setTag(null);
        constraintLayout.setTag(null);
        if (c0Var != null) {
            c0Var.f10148k = this;
        }
        imageView.setTag(null);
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
                this.H |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.H |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.H |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.H |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.H |= 16;
            }
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
        this.E.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.G = (in.swiggy.android.dish.pdp.viewmodels.c) obj;
        synchronized (this) {
            this.H |= 64;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0195  */
    /* JADX WARN: Code duplicated, block: B:104:0x019c  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:107:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:109:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:115:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:118:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:120:0x01df  */
    /* JADX WARN: Code duplicated, block: B:96:0x0183  */
    /* JADX WARN: Code duplicated, block: B:98:0x0187  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        boolean z;
        long j5;
        long j6;
        long j7;
        float f2;
        in.swiggy.android.dish.dishviewmodels.q qVar;
        String str;
        String str2;
        in.swiggy.android.dish.dishviewmodels.l lVar;
        in.swiggy.android.menucommons.viewmodel.b bVar;
        in.swiggy.android.dish.dishviewmodels.n nVar;
        String str3;
        String str4;
        boolean z2;
        int i2;
        int i3;
        int i4;
        boolean z3;
        int i5;
        boolean z4;
        long j8;
        int i6;
        boolean z5;
        in.swiggy.android.dish.dishviewmodels.q qVar2;
        boolean zBooleanValue;
        int i7;
        long j9;
        in.swiggy.android.dish.dishviewmodels.l lVar2;
        boolean z6;
        String str5;
        String str6;
        ObservableInt observableInt;
        ObservableField observableField;
        boolean zIsEmpty;
        String str7;
        in.swiggy.android.dish.dishviewmodels.q qVarR3;
        boolean z7;
        synchronized (this) {
            j2 = this.H;
            this.H = 0L;
        }
        in.swiggy.android.dish.pdp.viewmodels.c cVar = this.G;
        long j10 = 248 & j2;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j10 != 0) {
            long j11 = j2 & 192;
            j3 = 0;
            if (j11 != 0) {
                if (cVar != null) {
                    str2 = (String) cVar.y.getF87262a();
                    str7 = (String) cVar.w.getF87262a();
                    qVarR3 = cVar.R3();
                    j5 = 224;
                    bVar = cVar.q;
                    if (bVar == null) {
                        Intrinsics.l("dishRatingViewModel");
                        throw null;
                    }
                    nVar = cVar.o;
                    if (nVar == null) {
                        Intrinsics.l("dishHeaderViewModel");
                        throw null;
                    }
                    j6 = 208;
                    zBooleanValue = ((Boolean) cVar.x.getF87262a()).booleanValue();
                    str3 = cVar.s;
                    j7 = 200;
                    z7 = cVar.v;
                } else {
                    j5 = 224;
                    j6 = 208;
                    j7 = 200;
                    str2 = null;
                    bVar = null;
                    nVar = null;
                    str3 = null;
                    str7 = null;
                    qVarR3 = null;
                    zBooleanValue = false;
                    z7 = false;
                }
                if (j11 != 0) {
                    j2 |= z7 ? 33280L : 16640L;
                }
                if ((j2 & 192) != 0) {
                    j2 |= 4096;
                }
                boolean zIsEmpty2 = str2 != null ? str2.isEmpty() : false;
                boolean zIsEmpty3 = str7 != null ? str7.isEmpty() : false;
                j4 = 192;
                boolean z8 = bVar != null ? bVar.f56161d : false;
                if ((j2 & 192) != 0) {
                    j2 |= z8 ? 131072L : 65536L;
                }
                z = true;
                View view = this.z;
                float dimension = z7 ? view.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_20dp) : view.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_10dp);
                i6 = z7 ? 0 : 4;
                long j12 = j2;
                float dimension2 = this.D.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                boolean zIsEmpty4 = str3 != null ? str3.isEmpty() : false;
                z5 = !zIsEmpty2;
                int i8 = z8 ? 0 : 8;
                if ((j12 & 192) != 0) {
                    j12 |= !zIsEmpty3 ? 2048L : FileUtils.ONE_KB;
                }
                if ((j12 & 192) != 0) {
                    j12 |= !zIsEmpty4 ? 524288L : 262144L;
                }
                i3 = !zIsEmpty3 ? 0 : 8;
                f2 = dimension2;
                j2 = j12;
                qVar2 = qVarR3;
                i7 = i8;
                i4 = zIsEmpty4 ? 8 : 0;
                String str8 = str7;
                f3 = dimension;
                str = str8;
            } else {
                j4 = 192;
                z = true;
                j5 = 224;
                j6 = 208;
                j7 = 200;
                f2 = 0.0f;
                str = null;
                str2 = null;
                bVar = null;
                nVar = null;
                str3 = null;
                qVar2 = null;
                z5 = false;
                zBooleanValue = false;
                i6 = 0;
                i3 = 0;
                i4 = 0;
                i7 = 0;
            }
            if ((j2 & j7) != 0) {
                j9 = j2;
                ObservableField observableField2 = cVar != null ? cVar.r : null;
                R(3, observableField2);
                lVar2 = observableField2 != null ? (in.swiggy.android.dish.dishviewmodels.l) observableField2.e() : null;
                if (lVar2 != null) {
                    z6 = lVar2.b;
                }
                if ((j9 & j6) != 0) {
                    if (cVar != null) {
                        observableField = cVar.u;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    } else {
                        str5 = null;
                    }
                    if (str5 != null) {
                        zIsEmpty = str5.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z4 = !zIsEmpty;
                } else {
                    str5 = null;
                    z4 = false;
                }
                if ((j9 & j5) != 0) {
                    if (cVar != null) {
                        observableInt = cVar.t;
                    } else {
                        observableInt = null;
                    }
                    str6 = str5;
                    R(5, observableInt);
                    if (observableInt != null) {
                        i5 = observableInt.b;
                    }
                    i2 = i7;
                    qVar = qVar2;
                    j8 = j9;
                    lVar = lVar2;
                    z3 = zBooleanValue;
                    z2 = z6;
                    str4 = str6;
                } else {
                    str6 = str5;
                }
                i5 = 0;
                i2 = i7;
                qVar = qVar2;
                j8 = j9;
                lVar = lVar2;
                z3 = zBooleanValue;
                z2 = z6;
                str4 = str6;
            } else {
                j9 = j2;
                lVar2 = null;
            }
            z6 = false;
            if ((j9 & j6) != 0) {
                if (cVar != null) {
                    observableField = cVar.u;
                } else {
                    observableField = null;
                }
                R(4, observableField);
                if (observableField != null) {
                    str5 = (String) observableField.e();
                } else {
                    str5 = null;
                }
                if (str5 != null) {
                    zIsEmpty = str5.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                z4 = !zIsEmpty;
            } else {
                str5 = null;
                z4 = false;
            }
            if ((j9 & j5) != 0) {
                if (cVar != null) {
                    observableInt = cVar.t;
                } else {
                    observableInt = null;
                }
                str6 = str5;
                R(5, observableInt);
                if (observableInt != null) {
                    i5 = observableInt.b;
                }
                i2 = i7;
                qVar = qVar2;
                j8 = j9;
                lVar = lVar2;
                z3 = zBooleanValue;
                z2 = z6;
                str4 = str6;
            } else {
                str6 = str5;
            }
            i5 = 0;
            i2 = i7;
            qVar = qVar2;
            j8 = j9;
            lVar = lVar2;
            z3 = zBooleanValue;
            z2 = z6;
            str4 = str6;
        } else {
            j3 = 0;
            j4 = 192;
            z = true;
            j5 = 224;
            j6 = 208;
            j7 = 200;
            f2 = 0.0f;
            qVar = null;
            str = null;
            str2 = null;
            lVar = null;
            bVar = null;
            nVar = null;
            str3 = null;
            str4 = null;
            z2 = false;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            z3 = false;
            i5 = 0;
            z4 = false;
            j8 = j2;
            i6 = 0;
            z5 = false;
        }
        if ((j8 & j4) != j3) {
            com.bumptech.glide.d.y0(this.w, str);
            kotlin.jvm.internal.m.d(this.w, i3);
            com.bumptech.glide.d.y0(this.x, str3);
            kotlin.jvm.internal.m.d(this.x, i4);
            kotlin.jvm.internal.m.d(this.y.f10142e, i2);
            this.y.Z(bVar);
            kotlin.jvm.internal.m.j0(this.z, f3);
            kotlin.jvm.internal.m.d(this.z, i6);
            this.B.c0(nVar);
            com.facebook.appevents.c.z0(this.C, z5);
            com.google.android.play.core.splitinstall.l.O(this.C, str2, Boolean.valueOf(z3), BucketKey$BucketKeyValue.AGGRESSIVE);
            in.swiggy.android.network.interceptors.v.A(this.D, f2);
            this.E.Z(qVar);
        }
        if ((j8 & 128) != j3) {
            com.facebook.appevents.c.Q(this.x, z);
        }
        if ((j8 & j7) != j3) {
            if (!this.A.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.A.f6552a, z2);
            }
            if (this.A.m()) {
                ((androidx.databinding.z) this.A.b).N(225, lVar);
            }
        }
        if ((j8 & j5) != j3) {
            com.facebook.appevents.c.k0(this.C, i5);
        }
        if ((j8 & j6) != j3) {
            com.facebook.appevents.c.z0(this.F, z4);
            com.google.android.play.core.splitinstall.l.K(this.F, str4, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        this.B.h();
        this.E.h();
        this.y.h();
        androidx.databinding.z zVar = (androidx.databinding.z) this.A.b;
        if (zVar != null) {
            zVar.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.H != 0) {
                    return true;
                }
                return this.B.p() || this.E.p() || this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.H = 128L;
        }
        this.B.t();
        this.E.t();
        this.y.t();
        C();
    }
}
