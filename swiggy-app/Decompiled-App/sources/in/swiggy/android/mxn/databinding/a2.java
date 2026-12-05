package in.swiggy.android.mxn.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.SwiggyImageView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class a2 extends androidx.databinding.z {
    public static final SparseIntArray F;
    public final View A;
    public final DlsTextView B;
    public final CardContainer C;
    public in.swiggy.android.mxn.grid.viewmodels.oos.d D;
    public long E;
    public final View w;
    public final DlsTextView x;
    public final SwiggyImageView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.topDivider, 6);
        sparseIntArray.put(in.swiggy.android.mxn.k.bottomDivider, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, null, F);
        View view2 = (View) objArrX[7];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        View view3 = (View) objArrX[6];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[5];
        CardContainer cardContainer = (CardContainer) objArrX[4];
        this.w = view2;
        this.x = dlsTextView;
        this.y = swiggyImageView;
        this.z = dlsTextView2;
        this.A = view3;
        this.B = dlsTextView3;
        this.C = cardContainer;
        this.E = -1L;
        dlsTextView.setTag(null);
        swiggyImageView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        cardContainer.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.E |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.mxn.grid.viewmodels.oos.d) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.grid.viewmodels.oos.d dVar) {
        this.D = dVar;
        synchronized (this) {
            this.E |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        int iIntValue;
        String str;
        Drawable drawable;
        Function0 function0;
        String str2;
        in.swiggy.android.dls.cardcontainer.a aVar;
        int iIntValue2;
        String str3;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.E;
            j3 = 0;
            this.E = 0L;
        }
        in.swiggy.android.mxn.grid.viewmodels.oos.d dVar = this.D;
        long j4 = 7 & j2;
        int i2 = 0;
        String str4 = null;
        if (j4 != 0) {
            if ((j2 & 6) == 0 || dVar == null) {
                iIntValue = 0;
                iIntValue2 = 0;
                str3 = null;
                function0 = null;
                str2 = null;
                aVar = null;
            } else {
                str3 = (String) dVar.p.getF87262a();
                function0 = (Function0) dVar.q.getF87262a();
                str2 = (String) dVar.o.getF87262a();
                aVar = new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.dls.cardcontainer.n.b, in.swiggy.android.dls.cardcontainer.f.n, in.swiggy.android.dls.cardcontainer.h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56);
                iIntValue2 = ((Number) dVar.f59675k.getF87262a()).intValue();
                iIntValue = ((Number) dVar.f59676l.getF87262a()).intValue();
            }
            if (dVar != null) {
                drawable = (Drawable) dVar.f59677m.getF87262a();
                observableField = dVar.f59671g;
            } else {
                observableField = null;
                drawable = null;
            }
            R(0, observableField);
            str = observableField != null ? (String) observableField.e() : null;
            str4 = str3;
            i2 = iIntValue2;
        } else {
            j3 = 0;
            iIntValue = 0;
            str = null;
            drawable = null;
            function0 = null;
            str2 = null;
            aVar = null;
        }
        if ((j2 & 6) != j3) {
            com.bumptech.glide.d.y0(this.x, str4);
            androidx.compose.foundation.text.contextmenu.internal.z.U(this.y, i2);
            androidx.compose.foundation.text.contextmenu.internal.z.R(this.y, iIntValue);
            com.bumptech.glide.d.y0(this.z, str2);
            com.facebook.appevents.c.o0(this.B, function0);
            this.C.setDataModel(aVar);
        }
        if (j4 != 0) {
            com.google.android.play.core.splitinstall.l.J(this.y, str, drawable, BucketKey$BucketKeyValue.AGGRESSIVE);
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
            this.E = 4L;
        }
        C();
    }
}
