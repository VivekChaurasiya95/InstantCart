package in.swiggy.android.dash.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends androidx.databinding.z {
    public static final SparseIntArray D;
    public String A;
    public Function0 B;
    public long C;
    public final ImageView w;
    public final DlsTextView x;
    public final CardView y;
    public Drawable z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.root_layout, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, D);
        ImageView imageView = (ImageView) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        CardView cardView = (CardView) objArrX[0];
        this.w = imageView;
        this.x = dlsTextView;
        this.y = cardView;
        this.C = -1L;
        imageView.setTag(null);
        dlsTextView.setTag(null);
        cardView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (90 == i2) {
            a0((Drawable) obj);
            return true;
        }
        if (30 == i2) {
            Z((Function0) obj);
            return true;
        }
        if (199 != i2) {
            return false;
        }
        c0((String) obj);
        return true;
    }

    public final void Z(Function0 function0) {
        this.B = function0;
        synchronized (this) {
            this.C |= 2;
        }
        c(30);
        C();
    }

    public final void a0(Drawable drawable) {
        this.z = drawable;
        synchronized (this) {
            this.C |= 1;
        }
        c(90);
        C();
    }

    public final void c0(String str) {
        this.A = str;
        synchronized (this) {
            this.C |= 4;
        }
        c(199);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        Drawable drawable = this.z;
        Function0 function0 = this.B;
        String str = this.A;
        long j3 = 9 & j2;
        long j4 = 10 & j2;
        long j5 = j2 & 12;
        if (j3 != 0) {
            this.w.setImageDrawable(drawable);
        }
        if (j5 != 0) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if (j4 != 0) {
            com.facebook.appevents.c.o0(this.y, function0);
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
