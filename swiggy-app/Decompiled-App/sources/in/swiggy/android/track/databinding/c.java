package in.swiggy.android.track.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.DLSLottieAnimationView;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final LinearLayout w;
    public final DLSLottieAnimationView x;
    public in.swiggy.android.track.addressUpdate.handlers.b y;
    public final RelativeLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.track.j.title_textview, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, B);
        LinearLayout linearLayout = (LinearLayout) objArrX[2];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[1];
        this.w = linearLayout;
        this.x = dLSLottieAnimationView;
        this.A = -1L;
        linearLayout.setTag(null);
        dLSLottieAnimationView.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[0];
        this.z = relativeLayout;
        relativeLayout.setTag(null);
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
        this.y = (in.swiggy.android.track.addressUpdate.handlers.b) obj;
        synchronized (this) {
            this.A |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        in.swiggy.android.track.addressUpdate.handlers.a aVar;
        String str2;
        Drawable drawable;
        in.swiggy.android.track.addressUpdate.handlers.a aVar2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.track.addressUpdate.handlers.b bVar = this.y;
        long j3 = 7 & j2;
        int i2 = 0;
        in.swiggy.android.track.addressUpdate.handlers.a aVar3 = null;
        if (j3 != 0) {
            if ((j2 & 6) == 0 || bVar == null) {
                str = null;
                aVar = null;
                str2 = null;
                aVar2 = null;
                drawable = null;
            } else {
                str = bVar.f66188h;
                aVar = new in.swiggy.android.track.addressUpdate.handlers.a(bVar, 3);
                aVar2 = new in.swiggy.android.track.addressUpdate.handlers.a(bVar, 3);
                str2 = (String) bVar.f66190j.getF87262a();
                drawable = (Drawable) bVar.f66189i.getF87262a();
            }
            ObservableInt observableInt = bVar != null ? (ObservableInt) bVar.f66191k.getF87262a() : null;
            R(0, observableInt);
            i2 = observableInt != null ? observableInt.b : 0;
            aVar3 = aVar2;
        } else {
            str = null;
            aVar = null;
            str2 = null;
            drawable = null;
        }
        if (j3 != 0) {
            kotlin.jvm.internal.m.X(this.w, i2);
        }
        if ((j2 & 6) != 0) {
            com.facebook.appevents.c.o0(this.w, aVar3);
            _COROUTINE.a.F(this.x, str2, drawable, str);
            com.facebook.appevents.c.o0(this.z, aVar);
        }
        if ((j2 & 4) != 0) {
            LinearLayout linearLayout = this.w;
            com.facebook.appevents.c.W(linearLayout, null, linearLayout.getResources().getString(in.swiggy.android.track.n.accessibility_role_button), null, null, null);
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
