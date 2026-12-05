package androidx.compose.foundation.layout;

import android.graphics.drawable.Drawable;
import in.swiggy.android.dls.filterchip.inline.CompactInlineChip;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 implements in.swiggy.android.dls.imageloading.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3616a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f3618d;

    public p0(androidx.compose.ui.layout.y0 y0Var, androidx.compose.ui.layout.t1 t1Var, long j2) {
        this.f3617c = y0Var;
        this.f3618d = t1Var;
        this.f3616a = j2;
        this.b = true;
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void s(Drawable drawable) {
        int iIntValue;
        CompactInlineChip compactInlineChip = (CompactInlineChip) this.f3617c;
        if (this.f3616a != compactInlineChip.f45091j) {
            return;
        }
        boolean z = this.b;
        Integer num = (Integer) this.f3618d;
        float intrinsicWidth = drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
        if (num != null) {
            iIntValue = num.intValue();
        } else if (z) {
            iIntValue = z ? in.swiggy.android.dls.h.dimen_18dp : in.swiggy.android.dls.h.dimen_16dp;
        } else {
            iIntValue = in.swiggy.android.dls.h.inline_chip_remote_icon_size;
        }
        float dimension = compactInlineChip.getResources().getDimension(iIntValue);
        compactInlineChip.r(drawable, null, intrinsicWidth * dimension, dimension);
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void u() {
        CompactInlineChip compactInlineChip = (CompactInlineChip) this.f3617c;
        if (this.f3616a != compactInlineChip.f45091j) {
            return;
        }
        compactInlineChip.setIcon(null);
    }

    public p0(long j2, CompactInlineChip compactInlineChip, boolean z, Integer num) {
        this.f3616a = j2;
        this.f3617c = compactInlineChip;
        this.b = z;
        this.f3618d = num;
    }
}
