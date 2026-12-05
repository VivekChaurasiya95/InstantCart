package in.swiggy.android.food.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.food.pageviewmodels.y;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends z {
    public static final SparseIntArray H;
    public final DlsTextView A;
    public final DlsTextView B;
    public final DlsTextView C;
    public in.swiggy.android.viewmodelfactoryutils.f D;
    public y E;
    public in.swiggy.android.commonapp.databinding.k F;
    public long G;
    public final CardView w;
    public final ConstraintLayout x;
    public final View y;
    public final ImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.food.d.disc_error_frame_background, 6);
        sparseIntArray.put(in.swiggy.android.food.d.title_horizontal_guideline, 7);
        sparseIntArray.put(in.swiggy.android.food.d.message_vertical_start_guideline, 8);
        sparseIntArray.put(in.swiggy.android.food.d.message_vertical_end_guideline, 9);
        sparseIntArray.put(in.swiggy.android.food.d.half_guideline, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = z.x(gVar, view, 11, null, H);
        CardView cardView = (CardView) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        View view2 = (View) objArrX[6];
        ImageView imageView = (ImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[2];
        this.w = cardView;
        this.x = constraintLayout;
        this.y = view2;
        this.z = imageView;
        this.A = dlsTextView;
        this.B = dlsTextView2;
        this.C = dlsTextView3;
        this.G = -1L;
        cardView.setTag(null);
        constraintLayout.setTag(null);
        imageView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            if (i2 == 1) {
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 2;
                }
                return true;
            }
            if (i2 == 2) {
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 4;
                }
                return true;
            }
            if (i2 == 3) {
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 8;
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
                this.G |= 16;
            }
            return true;
        }
        if (i3 == 0) {
            synchronized (this) {
                this.G |= 1;
            }
            return true;
        }
        if (i3 == 49) {
            synchronized (this) {
                this.G |= 64;
            }
            return true;
        }
        if (i3 == 204) {
            synchronized (this) {
                this.G |= 128;
            }
            return true;
        }
        if (i3 == 45) {
            synchronized (this) {
                this.G |= 256;
            }
            return true;
        }
        if (i3 == 5) {
            synchronized (this) {
                this.G |= 512;
            }
            return true;
        }
        if (i3 == 7) {
            synchronized (this) {
                this.G |= FileUtils.ONE_KB;
            }
            return true;
        }
        if (i3 != 9) {
            return false;
        }
        synchronized (this) {
            this.G |= 2048;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            in.swiggy.android.viewmodelfactoryutils.f fVar = (in.swiggy.android.viewmodelfactoryutils.f) obj;
            R(0, fVar);
            this.D = fVar;
            synchronized (this) {
                this.G |= 1;
            }
            c(225);
            C();
            return true;
        }
        if (64 != i2) {
            return false;
        }
        this.E = (y) obj;
        synchronized (this) {
            this.G |= 32;
        }
        c(64);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0086  */
    /* JADX WARN: Code duplicated, block: B:47:0x0093  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        String str;
        String str2;
        String str3;
        in.swiggy.android.commonapp.databinding.k kVar;
        int i2;
        int iV3;
        long j6;
        boolean z;
        float f2;
        float f3;
        boolean z2;
        boolean z3;
        float dimension;
        Resources resources;
        int i3;
        synchronized (this) {
            j2 = this.G;
            j3 = 0;
            this.G = 0L;
        }
        in.swiggy.android.viewmodelfactoryutils.f fVar = this.D;
        y yVar = this.E;
        boolean z4 = false;
        if ((8129 & j2) != 0) {
            str2 = ((j2 & 4225) == 0 || fVar == null) ? null : fVar.f68432g;
            str = ((j2 & 4353) == 0 || fVar == null) ? null : fVar.f68433h;
            iV3 = ((j2 & 5121) == j3 || fVar == null) ? 0 : fVar.V3();
            if ((j2 & 4609) != j3) {
                j4 = 4161;
                e0 e0Var = fVar != null ? fVar.f68436k : null;
                if (e0Var != null) {
                    kVar = this.F;
                    if (kVar == null) {
                        j5 = 6145;
                        kVar = new in.swiggy.android.commonapp.databinding.k(7);
                        this.F = kVar;
                    } else {
                        j5 = 6145;
                    }
                    kVar.b = e0Var;
                }
                if ((j2 & j5) != j3 || fVar == null) {
                    str3 = null;
                } else {
                    str3 = fVar.f68434i;
                }
                if ((j2 & j4) != j3 || fVar == null) {
                    i2 = 0;
                } else {
                    i2 = fVar.f68431f;
                }
            } else {
                j4 = 4161;
            }
            j5 = 6145;
            kVar = null;
            if ((j2 & j5) != j3) {
                str3 = null;
            } else {
                str3 = null;
            }
            if ((j2 & j4) != j3) {
                i2 = 0;
            } else {
                i2 = 0;
            }
        } else {
            j3 = 0;
            j4 = 4161;
            j5 = 6145;
            str = null;
            str2 = null;
            str3 = null;
            kVar = null;
            i2 = 0;
            iV3 = 0;
        }
        if ((4158 & j2) != j3) {
            long j7 = j2 & 4152;
            j6 = 4609;
            if (j7 != j3) {
                boolean z5 = yVar != null ? yVar.Y4 : false;
                z = !z5;
                if (j7 != j3) {
                    j2 = !z5 ? j2 | 262144 : j2 | 131072;
                }
            } else {
                z = false;
            }
            long j8 = j2 & 4130;
            if (j8 != j3) {
                ObservableBoolean observableBoolean = yVar != null ? yVar.I : null;
                R(1, observableBoolean);
                boolean z6 = observableBoolean != null ? observableBoolean.b : false;
                if (j8 != j3) {
                    j2 |= z6 ? FileUtils.ONE_MB : 524288L;
                }
                dimension = this.x.getResources().getDimension(z6 ? in.swiggy.android.commonsui.ui.g.dimen_0dp : in.swiggy.android.commonsui.ui.g.dimen_neg_100dp);
            } else {
                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            long j9 = j2 & 4132;
            if (j9 != j3) {
                in.swiggy.android.blpathways.e eVarQ4 = yVar != null ? yVar.q4() : null;
                in.swiggy.android.blpathways.viewmodel.f fVarE = eVarQ4 != null ? eVarQ4.e() : null;
                ObservableBoolean observableBoolean2 = fVarE != null ? fVarE.w : null;
                R(2, observableBoolean2);
                boolean z7 = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j9 != j3) {
                    j2 |= z7 ? 65536L : 32768L;
                }
                ImageView imageView = this.z;
                if (z7) {
                    resources = imageView.getResources();
                    i3 = in.swiggy.dls.componentkit.e.dimen_41dp;
                } else {
                    resources = imageView.getResources();
                    i3 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                }
                float dimension2 = resources.getDimension(i3);
                f3 = dimension;
                f2 = dimension2;
            } else {
                f3 = dimension;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
        } else {
            j6 = 4609;
            z = false;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        if ((j2 & 262144) != j3) {
            ObservableBoolean observableBoolean3 = yVar != null ? yVar.s6 : null;
            R(4, observableBoolean3);
            z2 = !(observableBoolean3 != null ? observableBoolean3.b : false);
        } else {
            z2 = false;
        }
        long j10 = j2 & 4152;
        if (j10 != j3) {
            if (!z) {
                z2 = false;
            }
            if (j10 != j3) {
                j2 = z2 ? j2 | 16384 : j2 | 8192;
            }
        } else {
            z2 = false;
        }
        if ((j2 & 16384) != j3) {
            ObservableField observableField = yVar != null ? yVar.U5 : null;
            R(3, observableField);
            z3 = !z.G(observableField != null ? (Boolean) observableField.e() : null);
        } else {
            z3 = false;
        }
        long j11 = j2 & 4152;
        if (j11 != j3 && z2) {
            z4 = z3;
        }
        boolean z8 = z4;
        if ((j2 & j6) != j3) {
            com.facebook.appevents.c.o0(this.w, kVar);
        }
        if ((j2 & 5121) != j3) {
            kotlin.jvm.internal.m.d(this.w, iV3);
        }
        if (j11 != j3) {
            com.facebook.appevents.c.z0(this.x, z8);
        }
        if ((j2 & 4130) != j3) {
            kotlin.jvm.internal.m.j0(this.x, f3);
        }
        if ((j2 & 4132) != j3) {
            kotlin.jvm.internal.m.j0(this.z, f2);
        }
        if ((j2 & j4) != j3) {
            com.google.android.play.core.splitinstall.l.D(this.z, i2);
        }
        if ((j2 & j5) != j3) {
            com.bumptech.glide.d.y0(this.A, str3);
        }
        if ((j2 & 4353) != j3) {
            com.bumptech.glide.d.y0(this.B, str);
        }
        if ((j2 & 4225) != j3) {
            com.bumptech.glide.d.y0(this.C, str2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 4096L;
        }
        C();
    }
}
