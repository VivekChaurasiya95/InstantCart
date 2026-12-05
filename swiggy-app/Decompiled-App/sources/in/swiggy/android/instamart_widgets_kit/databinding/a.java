package in.swiggy.android.instamart_widgets_kit.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.commonapp.navigator.d;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.span.e;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends z {
    public final DlsTextView w;
    public final ImageCard x;
    public in.swiggy.android.instamart_widgets.kycdescription.b y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        ImageCard imageCard = (ImageCard) objArrX[1];
        this.w = dlsTextView;
        this.x = imageCard;
        this.z = -1L;
        dlsTextView.setTag(null);
        imageCard.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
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
            this.z |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.instamart_widgets.kycdescription.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.instamart_widgets.kycdescription.b bVar) {
        this.y = bVar;
        synchronized (this) {
            this.z |= 2;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [androidx.databinding.z, in.swiggy.android.instamart_widgets_kit.databinding.a] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [in.swiggy.android.dls.imageloading.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v6 */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        ?? r9;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.instamart_widgets.kycdescription.b bVar = this.y;
        long j3 = 7 & j2;
        e eVar = null;
        String str = null;
        if (j3 != 0) {
            ObservableField observableField = bVar != null ? bVar.b : null;
            R(0, observableField);
            e eVar2 = observableField != null ? (e) observableField.e() : null;
            if ((j2 & 6) == 0 || bVar == null) {
                eVar = eVar2;
            } else {
                in.swiggy.android.dls.imageloading.g gVar = (in.swiggy.android.dls.imageloading.g) bVar.f54689d.getF87262a();
                str = bVar.f54688c;
                e eVar3 = eVar2;
                r9 = gVar;
                eVar = eVar3;
            }
            if (j3 != 0) {
                in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.w, eVar);
            }
            if ((j2 & 6) != 0) {
                ImageCard imageCard = this.x;
                imageCard.getClass();
                r9.getClass();
                if (str != null || StringsKt.T(str)) {
                }
                r9.a(str, imageCard.getImageView(), new d(24));
                return;
            }
        }
        r9 = eVar;
        if (j3 != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.w, eVar);
        }
        if ((j2 & 6) != 0) {
            ImageCard imageCard2 = this.x;
            imageCard2.getClass();
            r9.getClass();
            if (str != null) {
            }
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
            this.z = 4L;
        }
        C();
    }
}
