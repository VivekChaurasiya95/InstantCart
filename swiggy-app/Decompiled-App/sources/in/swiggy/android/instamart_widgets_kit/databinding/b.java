package in.swiggy.android.instamart_widgets_kit.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.dls.span.e;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends z {
    public final DlsTextView w;
    public final ImageCard x;
    public in.swiggy.android.instamart_widgets.rxdescription.a y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        ImageCard imageCard = (ImageCard) objArrX[1];
        this.w = dlsTextView;
        this.x = imageCard;
        this.z = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
        dlsTextView.setTag(null);
        imageCard.setTag(null);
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
                this.z |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.instamart_widgets.rxdescription.a) obj);
        return true;
    }

    public final void Z(in.swiggy.android.instamart_widgets.rxdescription.a aVar) {
        this.y = aVar;
        synchronized (this) {
            this.z |= 4;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        in.swiggy.android.dls.imageloading.g gVar;
        h hVar;
        String str;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.instamart_widgets.rxdescription.a aVar = this.y;
        e eVar = null;
        if ((15 & j2) != 0) {
            if ((j2 & 14) != 0) {
                if (aVar != null) {
                    gVar = (in.swiggy.android.dls.imageloading.g) aVar.f54889h.getF87262a();
                    hVar = (h) aVar.f54888g.getF87262a();
                    observableField = aVar.f54887f;
                } else {
                    gVar = null;
                    hVar = null;
                    observableField = null;
                }
                R(1, observableField);
                str = observableField != null ? (String) observableField.e() : null;
            } else {
                gVar = null;
                hVar = null;
                str = null;
            }
            if ((j2 & 13) != 0) {
                ObservableField observableField2 = aVar != null ? aVar.f54886e : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    eVar = (e) observableField2.e();
                }
            }
        } else {
            gVar = null;
            hVar = null;
            str = null;
        }
        if ((13 & j2) != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.w, eVar);
        }
        if ((j2 & 14) != 0) {
            in.swiggy.android.instamart_widgets.di.a.u(this.x, gVar, hVar, str);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 8L;
        }
        C();
    }
}
