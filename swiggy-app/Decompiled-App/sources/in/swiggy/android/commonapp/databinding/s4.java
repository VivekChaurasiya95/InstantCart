package in.swiggy.android.commonapp.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class s4 extends androidx.databinding.z {
    public u1 A;
    public u1 B;
    public long C;
    public final FrameLayout w;
    public final FrameLayout x;
    public final ImageView y;
    public in.swiggy.android.mvvm.viewmodels.dynamicWidget.a z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, null);
        FrameLayout frameLayout = (FrameLayout) objArrX[3];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[2];
        ImageView imageView = (ImageView) objArrX[1];
        this.w = frameLayout;
        this.x = frameLayout2;
        this.y = imageView;
        this.C = -1L;
        frameLayout.setTag(null);
        frameLayout2.setTag(null);
        ((FrameLayout) objArrX[0]).setTag(null);
        imageView.setTag(null);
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
            this.C |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.mvvm.viewmodels.dynamicWidget.a) obj;
        synchronized (this) {
            this.C |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        Drawable drawable;
        u1 u1Var;
        u1 u1Var2;
        Drawable drawable2;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.mvvm.viewmodels.dynamicWidget.a aVar = this.z;
        long j3 = 7 & j2;
        u1 u1Var3 = null;
        if (j3 != 0) {
            if ((j2 & 6) == 0 || aVar == null) {
                u1Var2 = null;
                u1Var = null;
            } else {
                u1Var2 = this.A;
                if (u1Var2 == null) {
                    u1Var2 = new u1(2);
                    this.A = u1Var2;
                }
                u1Var2.b = aVar;
                u1Var = this.B;
                if (u1Var == null) {
                    u1Var = new u1(1);
                    this.B = u1Var;
                }
                u1Var.b = aVar;
            }
            if (aVar != null) {
                observableField = aVar.f58096e;
                drawable2 = aVar.t;
                if (drawable2 == null) {
                    Intrinsics.l("placeHolderImageRes");
                    throw null;
                }
            } else {
                drawable2 = null;
                observableField = null;
            }
            R(0, observableField);
            u1 u1Var4 = u1Var2;
            drawable = drawable2;
            str = observableField != null ? (String) observableField.e() : null;
            u1Var3 = u1Var4;
        } else {
            str = null;
            drawable = null;
            u1Var = null;
        }
        if ((j2 & 6) != 0) {
            com.facebook.appevents.c.o0(this.w, u1Var3);
            com.facebook.appevents.c.o0(this.x, u1Var3);
            com.facebook.appevents.c.o0(this.y, u1Var);
        }
        if (j3 != 0) {
            com.google.android.play.core.splitinstall.l.J(this.y, str, drawable, BucketKey$BucketKeyValue.MODERATE_LOW);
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
            this.C = 4L;
        }
        C();
    }
}
