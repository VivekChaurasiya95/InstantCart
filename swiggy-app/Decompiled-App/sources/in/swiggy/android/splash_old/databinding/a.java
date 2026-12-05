package in.swiggy.android.splash_old.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.view.l;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.menu.adapter.e;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends z {
    public static final SparseIntArray A;
    public final AppCompatImageView w;
    public final LinearLayout x;
    public in.swiggy.android.splashcommon.viewmodels.location.base.c y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.splash_old.c.android_12_or_above_splash, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, null, A);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.w = appCompatImageView;
        this.x = linearLayout;
        this.z = -1L;
        linearLayout.setTag(null);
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
        this.y = (in.swiggy.android.splashcommon.viewmodels.location.base.c) obj;
        synchronized (this) {
            this.z |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        Function0 function0;
        AppType appType;
        in.swiggy.android.splashcommon.models.a aVar;
        AppType appType2;
        Function0 function1;
        float f2;
        in.swiggy.android.splashcommon.models.a aVar2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.splashcommon.viewmodels.location.base.c cVar = this.y;
        long j3 = 7 & j2;
        boolean z = false;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j3 != 0) {
            if ((j2 & 6) == 0 || cVar == null) {
                appType2 = null;
                function1 = null;
                f2 = 0.0f;
                aVar2 = null;
            } else {
                aVar2 = cVar.f64604c;
                appType2 = cVar.f64605d;
                function1 = cVar.f64606e;
                f2 = cVar.b;
            }
            ObservableBoolean observableBoolean = cVar != null ? cVar.f64609h : null;
            R(0, observableBoolean);
            z = observableBoolean != null ? observableBoolean.b : false;
            float f4 = f2;
            aVar = aVar2;
            f3 = f4;
            Function0 function2 = function1;
            appType = appType2;
            function0 = function2;
        } else {
            function0 = null;
            appType = null;
            aVar = null;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.z0(this.x, z);
        }
        if ((j2 & 6) != 0) {
            float f5 = f3;
            LinearLayout linearLayout = this.x;
            linearLayout.getClass();
            appType.getClass();
            aVar.getClass();
            function0.getClass();
            if (linearLayout.getVisibility() == 0) {
                linearLayout.setAlpha(1.0f);
                linearLayout.animate().setUpdateListener(new l(linearLayout, 23)).scaleX(0.15f).scaleY(0.15f).setDuration((long) (500.0f * f5)).setListener(new e(linearLayout, function0, appType, aVar, 1)).start();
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
