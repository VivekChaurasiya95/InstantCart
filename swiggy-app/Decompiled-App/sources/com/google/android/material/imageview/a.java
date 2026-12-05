package com.google.android.material.imageview;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.shape.i;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f22178a = new Rect();
    public final /* synthetic */ ShapeableImageView b;

    public a(ShapeableImageView shapeableImageView) {
        this.b = shapeableImageView;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        ShapeableImageView shapeableImageView = this.b;
        if (shapeableImageView.f22173i == null) {
            return;
        }
        if (shapeableImageView.f22172h == null) {
            shapeableImageView.f22172h = new i(shapeableImageView.f22173i);
        }
        RectF rectF = shapeableImageView.b;
        Rect rect = this.f22178a;
        rectF.round(rect);
        shapeableImageView.f22172h.setBounds(rect);
        shapeableImageView.f22172h.getOutline(outline);
    }
}
