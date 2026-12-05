package com.google.android.material.bottomsheet;

import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import androidx.core.view.k2;
import androidx.core.view.o0;
import androidx.core.view.x0;
import com.google.android.material.shape.i;
import java.util.WeakHashMap;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f21956a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k2 f21957c;

    public f(View view, k2 k2Var) {
        ColorStateList colorStateListC;
        this.f21957c = k2Var;
        boolean z = (view.getSystemUiVisibility() & 8192) != 0;
        this.b = z;
        i iVar = BottomSheetBehavior.y(view).f21941i;
        if (iVar != null) {
            colorStateListC = iVar.f22313a.f22302c;
        } else {
            WeakHashMap weakHashMap = x0.f10008a;
            colorStateListC = o0.c(view);
        }
        if (colorStateListC != null) {
            this.f21956a = u.G(colorStateListC.getDefaultColor());
        } else if (view.getBackground() instanceof ColorDrawable) {
            this.f21956a = u.G(((ColorDrawable) view.getBackground()).getColor());
        } else {
            this.f21956a = z;
        }
    }

    public final void a(View view) {
        int top = view.getTop();
        k2 k2Var = this.f21957c;
        if (top < k2Var.d()) {
            int i2 = g.r;
            int systemUiVisibility = view.getSystemUiVisibility();
            view.setSystemUiVisibility(this.f21956a ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
            view.setPadding(view.getPaddingLeft(), k2Var.d() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
            return;
        }
        if (view.getTop() != 0) {
            int i3 = g.r;
            int systemUiVisibility2 = view.getSystemUiVisibility();
            view.setSystemUiVisibility(this.b ? systemUiVisibility2 | 8192 : systemUiVisibility2 & (-8193));
            view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    @Override // com.google.android.material.bottomsheet.b
    public final void onSlide(View view, float f2) {
        a(view);
    }

    @Override // com.google.android.material.bottomsheet.b
    public final void onStateChanged(View view, int i2) {
        a(view);
    }
}
