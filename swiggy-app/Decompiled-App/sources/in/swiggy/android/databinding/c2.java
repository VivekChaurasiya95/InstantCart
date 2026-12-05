package in.swiggy.android.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class c2 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public in.swiggy.android.feature.search.collections.f A;
    public long B;
    public final ConstraintLayout w;
    public final ImageView x;
    public final DlsTextView y;
    public final TextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.image_component_barrier, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, C);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ImageView imageView = (ImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        TextView textView = (TextView) objArrX[2];
        this.w = constraintLayout;
        this.x = imageView;
        this.y = dlsTextView;
        this.z = textView;
        this.B = -1L;
        constraintLayout.setTag(null);
        imageView.setTag(null);
        dlsTextView.setTag(null);
        textView.setTag(null);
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
        this.A = (in.swiggy.android.feature.search.collections.f) obj;
        synchronized (this) {
            this.B |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        int iIntValue;
        int iIntValue2;
        boolean zBooleanValue;
        int iIntValue3;
        int iIntValue4;
        boolean zBooleanValue2;
        int iIntValue5;
        String str2;
        Drawable drawable;
        Font font;
        String str3;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.feature.search.collections.f fVar = this.A;
        long j3 = j2 & 3;
        if (j3 == 0 || fVar == null) {
            str = null;
            iIntValue = 0;
            iIntValue2 = 0;
            zBooleanValue = false;
            iIntValue3 = 0;
            iIntValue4 = 0;
            zBooleanValue2 = false;
            iIntValue5 = 0;
            str2 = null;
            drawable = null;
            font = null;
            str3 = null;
        } else {
            str = (String) fVar.f50217j.getF87262a();
            str2 = fVar.f50214g;
            iIntValue = ((Number) fVar.q.getF87262a()).intValue();
            font = (Font) fVar.s.getF87262a();
            iIntValue2 = ((Number) fVar.p.getF87262a()).intValue();
            zBooleanValue = ((Boolean) fVar.r.getF87262a()).booleanValue();
            iIntValue3 = ((Number) fVar.o.getF87262a()).intValue();
            iIntValue4 = ((Number) fVar.f50220m.getF87262a()).intValue();
            zBooleanValue2 = ((Boolean) fVar.f50218k.getF87262a()).booleanValue();
            str3 = fVar.f50215h;
            iIntValue5 = ((Number) fVar.n.getF87262a()).intValue();
            drawable = (Drawable) fVar.f50219l.getF87262a();
        }
        if (j3 != 0) {
            in.swiggy.android.network.interceptors.v.F(this.w, iIntValue5);
            in.swiggy.android.network.interceptors.v.A(this.w, iIntValue3);
            kotlin.jvm.internal.m.X(this.w, iIntValue4);
            com.facebook.appevents.c.z0(this.x, zBooleanValue2);
            com.google.android.play.core.splitinstall.l.J(this.x, str, drawable, BucketKey$BucketKeyValue.PASSIVE);
            com.facebook.appevents.c.z0(this.y, zBooleanValue);
            com.bumptech.glide.d.y0(this.y, str3);
            this.z.setTextSize(0, iIntValue2);
            androidx.compose.foundation.text.contextmenu.internal.z.Q(this.z, font);
            com.bumptech.glide.d.y0(this.z, str2);
            kotlin.jvm.internal.m.g0(this.z, iIntValue);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 2L;
        }
        C();
    }
}
