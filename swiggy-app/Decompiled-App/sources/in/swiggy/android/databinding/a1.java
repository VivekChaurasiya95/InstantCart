package in.swiggy.android.databinding;

import android.content.res.ColorStateList;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class a1 extends androidx.databinding.z {
    public static final SparseIntArray D;
    public final ImageView A;
    public in.swiggy.android.feature.search.instamart.b B;
    public long C;
    public final ConstraintLayout w;
    public final ImageView x;
    public final DlsTextView y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.divider, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, D);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ImageView imageView = (ImageView) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        View view2 = (View) objArrX[4];
        ImageView imageView2 = (ImageView) objArrX[1];
        this.w = constraintLayout;
        this.x = imageView;
        this.y = dlsTextView;
        this.z = view2;
        this.A = imageView2;
        this.C = -1L;
        constraintLayout.setTag(null);
        imageView.setTag(null);
        dlsTextView.setTag(null);
        imageView2.setTag(null);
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
        in.swiggy.android.feature.search.instamart.b bVar = (in.swiggy.android.feature.search.instamart.b) obj;
        R(2, bVar);
        this.B = bVar;
        synchronized (this) {
            this.C |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        String str;
        String str2;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.feature.search.instamart.b bVar = this.B;
        in.swiggy.android.feature.search.instamart.a aVar = null;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                str2 = null;
            } else {
                ObservableField observableField = bVar != null ? bVar.C : null;
                R(0, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 14) != 0) {
                ObservableField observableField2 = bVar != null ? bVar.B : null;
                j3 = 0;
                R(1, observableField2);
                if (observableField2 != null) {
                    str = (String) observableField2.e();
                }
                if ((j2 & 12) != j3 && bVar != null) {
                    aVar = bVar.E;
                }
            } else {
                j3 = 0;
            }
            str = null;
            if ((j2 & 12) != j3) {
                aVar = bVar.E;
            }
        } else {
            j3 = 0;
            str = null;
            str2 = null;
        }
        if ((j2 & 8) != j3) {
            ConstraintLayout constraintLayout = this.w;
            float dimension = constraintLayout.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_24dp);
            com.google.android.material.shape.l lVar = new com.google.android.material.shape.l();
            com.google.android.material.shape.l lVar2 = new com.google.android.material.shape.l();
            com.google.android.material.shape.a aVar2 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            com.google.android.material.shape.a aVar3 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            com.google.android.material.shape.e eVar = new com.google.android.material.shape.e(0);
            com.google.android.material.shape.e eVar2 = new com.google.android.material.shape.e(0);
            com.google.android.material.shape.e eVar3 = new com.google.android.material.shape.e(0);
            com.google.android.material.shape.e eVar4 = new com.google.android.material.shape.e(0);
            com.facebook.appevents.f fVarL = com.facebook.appevents.internal.e.l(0);
            com.google.android.material.shape.a aVar4 = new com.google.android.material.shape.a(dimension);
            com.facebook.appevents.f fVarL2 = com.facebook.appevents.internal.e.l(0);
            com.google.android.material.shape.a aVar5 = new com.google.android.material.shape.a(dimension);
            com.google.android.material.shape.o oVar = new com.google.android.material.shape.o();
            oVar.f22339a = fVarL;
            oVar.b = fVarL2;
            oVar.f22340c = lVar;
            oVar.f22341d = lVar2;
            oVar.f22342e = aVar4;
            oVar.f22343f = aVar5;
            oVar.f22344g = aVar2;
            oVar.f22345h = aVar3;
            oVar.f22346i = eVar;
            oVar.f22347j = eVar2;
            oVar.f22348k = eVar3;
            oVar.f22349l = eVar4;
            com.google.android.material.shape.i iVar = new com.google.android.material.shape.i(oVar);
            iVar.l(ColorStateList.valueOf(constraintLayout.getContext().getColor(in.swiggy.android.p.white100)));
            constraintLayout.setBackground(iVar);
        }
        if ((j2 & 12) != j3) {
            com.facebook.appevents.c.o0(this.x, aVar);
        }
        if ((j2 & 13) != j3) {
            com.bumptech.glide.d.y0(this.y, str2);
        }
        if ((j2 & 14) != j3) {
            com.google.android.play.core.splitinstall.l.K(this.A, str, BucketKey$BucketKeyValue.PASSIVE);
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
            this.C = 8L;
        }
        C();
    }
}
