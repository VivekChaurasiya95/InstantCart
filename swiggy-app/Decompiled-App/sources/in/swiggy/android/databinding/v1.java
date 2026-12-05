package in.swiggy.android.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commonsui.view.IconTextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class v1 extends androidx.databinding.z {
    public long A;
    public final /* synthetic */ int w;
    public final IconTextView x;
    public final ImageView y;
    public in.swiggy.android.feature.menuv2.viewmodel.k z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(androidx.databinding.g gVar, View view, int i2) {
        super(0, view, gVar);
        this.w = i2;
        switch (i2) {
            case 1:
                Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, null);
                IconTextView iconTextView = (IconTextView) objArrX[2];
                ImageView imageView = (ImageView) objArrX[1];
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
                super(0, view, gVar);
                this.x = iconTextView;
                this.y = imageView;
                this.A = -1L;
                iconTextView.setTag(null);
                imageView.setTag(null);
                constraintLayout.setTag(null);
                K(view);
                t();
                break;
            default:
                Object[] objArrX2 = androidx.databinding.z.x(gVar, view, 3, null, null);
                IconTextView iconTextView2 = (IconTextView) objArrX2[2];
                ImageView imageView2 = (ImageView) objArrX2[1];
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX2[0];
                this.x = iconTextView2;
                this.y = imageView2;
                this.A = -1L;
                iconTextView2.setTag(null);
                imageView2.setTag(null);
                constraintLayout2.setTag(null);
                K(view);
                t();
                break;
        }
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (this.w) {
        }
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        switch (this.w) {
            case 0:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.feature.menuv2.viewmodel.k) obj;
                synchronized (this) {
                    this.A |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            default:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.feature.menuv2.viewmodel.k) obj;
                synchronized (this) {
                    this.A |= 1;
                    break;
                }
                c(225);
                C();
                return true;
        }
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        Drawable drawable;
        String str;
        long j3;
        Drawable drawable2;
        String str2;
        int i3 = 0;
        in.swiggy.android.feature.menuv2.viewmodel.j jVar = null;
        switch (this.w) {
            case 0:
                synchronized (this) {
                    j2 = this.A;
                    this.A = 0L;
                    break;
                }
                in.swiggy.android.feature.menuv2.viewmodel.k kVar = this.z;
                long j4 = 3 & j2;
                if (j4 == 0 || kVar == null) {
                    i2 = 0;
                    drawable = null;
                    str = null;
                } else {
                    str = (String) kVar.f49607l.getF87262a();
                    i2 = kVar.f49606k;
                    in.swiggy.android.feature.menuv2.viewmodel.j jVar2 = kVar.f49608m;
                    drawable = kVar.f49604i;
                    if (drawable == null) {
                        Intrinsics.l("placeHolderImageRes");
                        throw null;
                    }
                    jVar = jVar2;
                }
                if (j4 != 0) {
                    com.facebook.appevents.c.o0(this.x, jVar);
                    kotlin.jvm.internal.m.d0(this.y, i2);
                    com.google.android.play.core.splitinstall.l.J(this.y, str, drawable, BucketKey$BucketKeyValue.MODERATE_LOW);
                }
                if ((j2 & 2) != 0) {
                    IconTextView iconTextView = this.x;
                    com.facebook.appevents.c.W(iconTextView, null, iconTextView.getResources().getString(in.swiggy.android.commonsui.ui.n.button), null, null, null);
                    kotlin.jvm.internal.u.g(this.x, true, false);
                    return;
                }
                return;
            default:
                synchronized (this) {
                    j3 = this.A;
                    this.A = 0L;
                    break;
                }
                in.swiggy.android.feature.menuv2.viewmodel.k kVar2 = this.z;
                long j5 = 3 & j3;
                if (j5 == 0 || kVar2 == null) {
                    drawable2 = null;
                    str2 = null;
                } else {
                    str2 = (String) kVar2.f49607l.getF87262a();
                    i3 = kVar2.f49606k;
                    in.swiggy.android.feature.menuv2.viewmodel.j jVar3 = kVar2.f49608m;
                    drawable2 = kVar2.f49604i;
                    if (drawable2 == null) {
                        Intrinsics.l("placeHolderImageRes");
                        throw null;
                    }
                    jVar = jVar3;
                }
                if (j5 != 0) {
                    com.facebook.appevents.c.o0(this.x, jVar);
                    kotlin.jvm.internal.m.d0(this.y, i3);
                    com.google.android.play.core.splitinstall.l.J(this.y, str2, drawable2, BucketKey$BucketKeyValue.MODERATE_LOW);
                }
                if ((j3 & 2) != 0) {
                    IconTextView iconTextView2 = this.x;
                    com.facebook.appevents.c.W(iconTextView2, null, iconTextView2.getResources().getString(in.swiggy.android.commonsui.ui.n.button), null, null, null);
                    return;
                }
                return;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    try {
                        return this.A != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.A != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    this.A = 2L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.A = 2L;
                    break;
                }
                C();
                return;
        }
    }
}
