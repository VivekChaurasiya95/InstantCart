package pl.bclogic.pulsator4droid.library;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PulsatorLayout f90860a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(PulsatorLayout pulsatorLayout, Context context) {
        super(context);
        this.f90860a = pulsatorLayout;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        PulsatorLayout pulsatorLayout = this.f90860a;
        canvas.drawCircle(pulsatorLayout.f90857k, pulsatorLayout.f90858l, pulsatorLayout.f90856j, pulsatorLayout.f90855i);
    }
}
