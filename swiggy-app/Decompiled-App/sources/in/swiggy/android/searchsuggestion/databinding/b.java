package in.swiggy.android.searchsuggestion.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.g;
import androidx.databinding.z;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mxn.n;
import in.swiggy.android.searchsuggestion.j;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends z {
    public static final SparseIntArray B;
    public long A;
    public final TextView w;
    public final DlsTextView x;
    public final ConstraintLayout y;
    public final ImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(j.image, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, null, B);
        TextView textView = (TextView) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = textView;
        this.x = dlsTextView;
        this.A = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.y = constraintLayout;
        constraintLayout.setTag(null);
        ImageView imageView = (ImageView) objArrX[1];
        this.z = imageView;
        imageView.setTag(null);
        textView.setTag(null);
        dlsTextView.setTag(null);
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
        if (obj != null) {
            defpackage.e.c();
            return false;
        }
        synchronized (this) {
            this.A |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        if ((2 & j2) != 0) {
            ConstraintLayout constraintLayout = this.y;
            com.facebook.appevents.c.W(constraintLayout, constraintLayout.getResources().getString(n.action_open), null, null, null, null);
        }
        if ((j2 & 3) != 0) {
            com.facebook.appevents.c.Z(this.z, 0);
            l.J(this.z, null, null, BucketKey$BucketKeyValue.AGGRESSIVE);
            androidx.compose.foundation.text.contextmenu.internal.z.Q(this.w, null);
            com.bumptech.glide.d.y0(this.w, null);
            this.w.setTextColor(0);
            com.facebook.appevents.c.z0(this.w, false);
            com.bumptech.glide.d.y0(this.x, null);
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
            this.A = 2L;
        }
        C();
    }
}
