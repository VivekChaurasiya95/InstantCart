package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class h1 extends androidx.databinding.z {
    public static final SparseIntArray D;
    public in.swiggy.android.mxn.grid.viewmodels.browsabililty.b A;
    public c1 B;
    public long C;
    public final DlsTextView w;
    public final DlsTextView x;
    public final ConstraintLayout y;
    public final ImageCard z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.horizontal_item_image_card, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, D);
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ImageCard imageCard = (ImageCard) objArrX[1];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = constraintLayout;
        this.z = imageCard;
        this.C = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        constraintLayout.setTag(null);
        imageCard.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.A = (in.swiggy.android.mxn.grid.viewmodels.browsabililty.b) obj;
        synchronized (this) {
            this.C |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int iIntValue;
        int i2;
        c1 c1Var;
        String str;
        in.swiggy.android.commonsui.utils.dls.a aVar;
        String str2;
        int i3;
        in.swiggy.android.mxn.grid.viewmodels.browsabililty.data.a aVar2;
        String str3;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.mxn.grid.viewmodels.browsabililty.b bVar = this.A;
        long j3 = j2 & 3;
        int i4 = 0;
        String str4 = null;
        if (j3 != 0) {
            if (bVar != null) {
                aVar2 = bVar.f59529k;
                c1Var = this.B;
                if (c1Var == null) {
                    c1Var = new c1(2);
                    this.B = c1Var;
                }
                c1Var.b = bVar;
                str3 = bVar.v;
                aVar = bVar.w;
                i3 = bVar.q;
                i2 = bVar.r;
                str2 = bVar.u;
                iIntValue = ((Number) bVar.t.getF87262a()).intValue();
            } else {
                iIntValue = 0;
                i3 = 0;
                i2 = 0;
                aVar2 = null;
                c1Var = null;
                str3 = null;
                aVar = null;
                str2 = null;
            }
            str4 = aVar2 != null ? aVar2.f59532a : null;
            String str5 = str3;
            str = str4;
            str4 = str5;
            i4 = i3;
        } else {
            iIntValue = 0;
            i2 = 0;
            c1Var = null;
            str = null;
            aVar = null;
            str2 = null;
        }
        if (j3 != 0) {
            com.bumptech.glide.d.y0(this.w, str4);
            com.bumptech.glide.d.y0(this.x, str2);
            com.facebook.appevents.c.o0(this.y, c1Var);
            com.facebook.appevents.c.l0(this.y, i4);
            com.facebook.appevents.c.l0(this.z, i4);
            com.facebook.appevents.c.k0(this.z, i2);
            in.swiggy.android.commonsui.bindingadapters.u.h(this.z, str, aVar, BucketKey$BucketKeyValue.AGGRESSIVE, iIntValue);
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
            this.C = 2L;
        }
        C();
    }
}
