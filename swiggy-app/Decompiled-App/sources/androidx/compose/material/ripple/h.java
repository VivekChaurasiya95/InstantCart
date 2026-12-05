package androidx.compose.material.ripple;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.compose.ui.graphics.a0;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends RippleDrawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5960a;
    public a0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f5961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5962d;

    public h(boolean z) {
        super(ColorStateList.valueOf(-16777216), null, z ? new ColorDrawable(-1) : null);
        this.f5960a = z;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        if (!this.f5960a) {
            this.f5962d = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.f5962d = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isProjected() {
        return this.f5962d;
    }
}
