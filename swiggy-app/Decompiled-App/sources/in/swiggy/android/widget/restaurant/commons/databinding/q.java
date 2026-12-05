package in.swiggy.android.widget.restaurant.commons.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.componentkit.rating.RestaurantRatingComponent;

/* JADX INFO: loaded from: classes8.dex */
public final class q extends z {
    public long A;
    public final LinearLayout w;
    public final DlsTextView x;
    public final RestaurantRatingComponent y;
    public in.swiggy.android.widget.restaurant.commons.commons.b z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, null);
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        RestaurantRatingComponent restaurantRatingComponent = (RestaurantRatingComponent) objArrX[1];
        this.w = linearLayout;
        this.x = dlsTextView;
        this.y = restaurantRatingComponent;
        this.A = -1L;
        linearLayout.setTag(null);
        dlsTextView.setTag(null);
        restaurantRatingComponent.setTag(null);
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
            this.A |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.widget.restaurant.commons.commons.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.restaurant.commons.commons.b bVar) {
        this.z = bVar;
        synchronized (this) {
            this.A |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        in.swiggy.dls.componentkit.rating.b bVar;
        String str;
        String string;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.widget.restaurant.commons.commons.b bVar2 = this.z;
        long j3 = 7 & j2;
        TextColor textColor = null;
        if (j3 != 0) {
            if ((j2 & 6) != 0) {
                if (bVar2 != null) {
                    bVar = bVar2.I;
                    str = bVar2.u;
                } else {
                    bVar = null;
                    str = null;
                }
                string = this.x.getResources().getString(in.swiggy.android.widget.restaurant.commons.g.rating_content_description, str);
            } else {
                bVar = null;
                str = null;
                string = null;
            }
            ObservableField observableField = bVar2 != null ? bVar2.r : null;
            R(0, observableField);
            if (observableField != null) {
                textColor = (TextColor) observableField.e();
            }
        } else {
            bVar = null;
            str = null;
            string = null;
        }
        if ((4 & j2) != 0) {
            com.facebook.appevents.c.Q(this.w, true);
        }
        if ((j2 & 6) != 0) {
            if (z.p >= 4) {
                this.x.setContentDescription(string);
            }
            com.bumptech.glide.d.y0(this.x, str);
            this.y.setDataModel(bVar);
        }
        if (j3 != 0) {
            com.facebook.appevents.c.e0(this.x, textColor);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 4L;
        }
        C();
    }
}
