package in.swiggy.android.databinding;

import android.view.View;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.util.DoCkViewUtilsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class e1 extends androidx.databinding.z {
    public static final /* synthetic */ int z = 0;
    public final DlsTextView w;
    public DoTextInfoV2 x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        DlsTextView dlsTextView = (DlsTextView) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = dlsTextView;
        this.y = -1L;
        this.w.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (111 != i2) {
            return false;
        }
        Z((DoTextInfoV2) obj);
        return true;
    }

    public final void Z(DoTextInfoV2 doTextInfoV2) {
        this.x = doTextInfoV2;
        synchronized (this) {
            this.y |= 1;
        }
        c(111);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        TextColor textColor;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        DoTextInfoV2 doTextInfoV2 = this.x;
        long j3 = j2 & 3;
        if (j3 == 0 || doTextInfoV2 == null) {
            str = null;
            textColor = null;
        } else {
            str = doTextInfoV2.f79601a;
            textColor = doTextInfoV2.b;
        }
        if (j3 != 0) {
            com.bumptech.glide.d.y0(this.w, str);
            DoCkViewUtilsKt.setDoTextInfoV2(this.w, doTextInfoV2);
            this.w.setTextColor(textColor);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 2L;
        }
        C();
    }
}
