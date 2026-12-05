package in.swiggy.android.widget.item.unserviceable.restaurant.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.card.MaterialCardView;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.splash_revamped.databinding.c;
import in.swiggy.android.widget.item.label.e;
import in.swiggy.android.widget.item.unserviceable.restaurant.b;
import in.swiggy.android.widget.item.unserviceable.restaurant.d;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends z {
    public static final androidx.work.impl.model.z I;
    public static final SparseIntArray J;
    public final MaterialCardView A;
    public final AppCompatImageView B;
    public final MaterialCardView C;
    public final CardView D;
    public final in.swiggy.android.widget.item.label.databinding.a E;
    public d F;
    public c G;
    public long H;
    public final DlsTextView w;
    public final View x;
    public final AppCompatImageView y;
    public final AppCompatImageView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(12);
        I = zVar;
        zVar.Q(1, new String[]{"layout_item_label_v2"}, new int[]{9}, new int[]{e.layout_item_label_v2});
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(b.images, 10);
        sparseIntArray.put(b.icon1_layout, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = z.x(gVar, view, 12, I, J);
        DlsTextView dlsTextView = (DlsTextView) objArrX[7];
        View view2 = (View) objArrX[8];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[4];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[3];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[6];
        MaterialCardView materialCardView2 = (MaterialCardView) objArrX[5];
        CardView cardView = (CardView) objArrX[0];
        in.swiggy.android.widget.item.label.databinding.a aVar = (in.swiggy.android.widget.item.label.databinding.a) objArrX[9];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        this.w = dlsTextView;
        this.x = view2;
        this.y = appCompatImageView;
        this.z = appCompatImageView2;
        this.A = materialCardView;
        this.B = appCompatImageView3;
        this.C = materialCardView2;
        this.D = cardView;
        this.E = aVar;
        this.H = -1L;
        dlsTextView.setTag(null);
        view2.setTag(null);
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        materialCardView.setTag(null);
        appCompatImageView3.setTag(null);
        materialCardView2.setTag(null);
        cardView.setTag(null);
        if (aVar != null) {
            aVar.f10148k = this;
        }
        constraintLayout.setTag(null);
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
        this.E.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.F = (d) obj;
        synchronized (this) {
            this.H |= 64;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00fc  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        boolean z;
        boolean z2;
        int i2;
        String str;
        int i3;
        String str2;
        c cVar;
        String str3;
        in.swiggy.android.widget.item.label.d dVar;
        String str4;
        String str5;
        int i4;
        int i5;
        List list;
        synchronized (this) {
            j2 = this.H;
            this.H = 0L;
        }
        d dVar2 = this.F;
        long j7 = 251 & j2;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j7 != 0) {
            if ((j2 & 193) == 0) {
                str4 = null;
            } else {
                ObservableField observableField = dVar2 != null ? dVar2.o : null;
                R(0, observableField);
                if (observableField != null) {
                    str4 = (String) observableField.e();
                } else {
                    str4 = null;
                }
            }
            if ((j2 & 194) == 0) {
                str5 = null;
            } else {
                ObservableField observableField2 = dVar2 != null ? dVar2.n : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    str5 = (String) observableField2.e();
                } else {
                    str5 = null;
                }
            }
            if ((j2 & 192) != 0) {
                j4 = 224;
                if (dVar2 != null) {
                    i3 = dVar2.r;
                    i5 = dVar2.q;
                    j5 = 208;
                    cVar = this.G;
                    if (cVar == null) {
                        cVar = new c(15);
                        this.G = cVar;
                    }
                    cVar.b = dVar2;
                    list = dVar2.p;
                    j6 = 200;
                    dVar = dVar2.f74558k;
                } else {
                    j5 = 208;
                    j6 = 200;
                    i3 = 0;
                    i5 = 0;
                    cVar = null;
                    list = null;
                    dVar = null;
                }
                int size = list != null ? list.size() : 0;
                boolean z3 = size > 2;
                i4 = i5;
                z2 = size > 1;
                z = z3;
            } else {
                j4 = 224;
                j5 = 208;
                j6 = 200;
                z = false;
                i3 = 0;
                z2 = false;
                cVar = null;
                dVar = null;
                i4 = 0;
            }
            if ((j2 & j6) == 0) {
                str3 = null;
            } else {
                ObservableField observableField3 = dVar2 != null ? dVar2.f74560m : null;
                R(3, observableField3);
                if (observableField3 != null) {
                    str3 = (String) observableField3.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & j5) != 0) {
                ObservableFloat observableFloat = dVar2 != null ? dVar2.s : null;
                j3 = 192;
                R(4, observableFloat);
                if (observableFloat != null) {
                    f2 = observableFloat.b;
                }
            } else {
                j3 = 192;
            }
            if ((j2 & j4) == 0) {
                str = null;
            } else {
                ObservableField observableField4 = dVar2 != null ? dVar2.f74559l : null;
                R(5, observableField4);
                if (observableField4 != null) {
                    str = (String) observableField4.e();
                } else {
                    str = null;
                }
            }
            str2 = str5;
            i2 = i4;
        } else {
            j3 = 192;
            j4 = 224;
            j5 = 208;
            j6 = 200;
            f2 = 0.0f;
            z = false;
            z2 = false;
            i2 = 0;
            str = null;
            i3 = 0;
            str2 = null;
            cVar = null;
            str3 = null;
            dVar = null;
            str4 = null;
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.o0(this.w, cVar);
            com.facebook.appevents.c.z0(this.A, z2);
            com.facebook.appevents.c.z0(this.C, z);
            androidx.compose.foundation.text.contextmenu.internal.z.a0(this.D, i2, i3);
            this.E.Z(dVar);
        }
        if ((j2 & j4) != 0) {
            com.bumptech.glide.d.y0(this.w, str);
        }
        if ((128 & j2) != 0) {
            in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.N(this.x);
        }
        if ((j2 & j6) != 0) {
            l.N(this.y, str3, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if ((j2 & 194) != 0) {
            l.N(this.z, str2, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if ((j2 & 193) != 0) {
            l.N(this.B, str4, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if ((j2 & j5) != 0) {
            this.D.setCardElevation(f2);
        }
        this.E.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.H != 0) {
                    return true;
                }
                return this.E.p();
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
        this.E.t();
        C();
    }
}
