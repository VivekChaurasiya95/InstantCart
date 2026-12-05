package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import kotlin.Unit;

/* JADX INFO: loaded from: classes4.dex */
public final class l3 extends androidx.databinding.z implements in.swiggy.android.commonapp.generated.callback.a {
    public static final /* synthetic */ int B = 0;
    public long A;
    public final AppCompatImageView w;
    public final LinearLayoutCompat x;
    public in.swiggy.android.feature.dbbpopup.view.viewmodel.h y;
    public final com.example.widget_inline_filters.databinding.b z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrX[0];
        this.w = appCompatImageView;
        this.x = linearLayoutCompat;
        this.A = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        K(view);
        this.z = new com.example.widget_inline_filters.databinding.b(this, 21);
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
        Z((in.swiggy.android.feature.dbbpopup.view.viewmodel.h) obj);
        return true;
    }

    public final void Z(in.swiggy.android.feature.dbbpopup.view.viewmodel.h hVar) {
        this.y = hVar;
        synchronized (this) {
            this.A |= 1;
        }
        c(225);
        C();
    }

    @Override // in.swiggy.android.commonapp.generated.callback.a
    public final Unit a() {
        in.swiggy.android.feature.dbbpopup.view.viewmodel.h hVar = this.y;
        if (hVar == null) {
            return null;
        }
        hVar.a();
        return null;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        int i2;
        in.swiggy.android.dls.imageloading.h hVar;
        in.swiggy.android.dls.imageloading.g gVar;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.feature.dbbpopup.view.viewmodel.h hVar2 = this.y;
        long j3 = 3 & j2;
        if (j3 == 0 || hVar2 == null) {
            str = null;
            i2 = 0;
            hVar = null;
            gVar = null;
        } else {
            str = hVar2.w;
            hVar = hVar2.x;
            gVar = hVar2.y;
            i2 = hVar2.z;
        }
        if (j3 != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.R(this.w, i2);
            androidx.transition.o.B(this.w, str, hVar, gVar);
        }
        if ((j2 & 2) != 0) {
            com.facebook.appevents.c.o0(this.x, this.z);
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
