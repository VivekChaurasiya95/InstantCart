package com.google.android.material.tooltip;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import com.google.android.material.internal.h;
import com.google.android.material.shape.f;
import com.google.android.material.shape.i;
import com.google.android.material.shape.j;
import com.google.android.material.shape.m;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends i implements h {
    public final com.google.android.material.internal.i A;
    public final com.google.android.material.bottomappbar.a B;
    public final Rect C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public float J;
    public float K;
    public float L;
    public float M;
    public CharSequence x;
    public final Context y;
    public final Paint.FontMetrics z;

    public a(Context context, int i2) {
        super(context, null, 0, i2);
        this.z = new Paint.FontMetrics();
        com.google.android.material.internal.i iVar = new com.google.android.material.internal.i(this);
        this.A = iVar;
        this.B = new com.google.android.material.bottomappbar.a(this, 1);
        this.C = new Rect();
        this.J = 1.0f;
        this.K = 1.0f;
        this.L = 0.5f;
        this.M = 1.0f;
        this.y = context;
        float f2 = context.getResources().getDisplayMetrics().density;
        TextPaint textPaint = iVar.f22191a;
        textPaint.density = f2;
        textPaint.setTextAlign(Paint.Align.CENTER);
    }

    @Override // com.google.android.material.shape.i, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        float fU = u();
        float f2 = (float) (-((Math.sqrt(2.0d) * ((double) this.H)) - ((double) this.H)));
        canvas.scale(this.J, this.K, (getBounds().width() * 0.5f) + getBounds().left, (getBounds().height() * this.L) + getBounds().top);
        canvas.translate(fU, f2);
        super.draw(canvas);
        if (this.x == null) {
            canvas2 = canvas;
        } else {
            Rect bounds = getBounds();
            float fCenterY = bounds.centerY();
            com.google.android.material.internal.i iVar = this.A;
            TextPaint textPaint = iVar.f22191a;
            Paint.FontMetrics fontMetrics = this.z;
            textPaint.getFontMetrics(fontMetrics);
            int i2 = (int) (fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f));
            if (iVar.f22195f != null) {
                textPaint.drawableState = getState();
                iVar.f22195f.e(this.y, iVar.f22191a, iVar.b);
                textPaint.setAlpha((int) (this.M * 255.0f));
            }
            CharSequence charSequence = this.x;
            canvas2 = canvas;
            canvas2.drawText(charSequence, 0, charSequence.length(), bounds.centerX(), i2, textPaint);
        }
        canvas2.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) Math.max(this.A.f22191a.getTextSize(), this.F);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float f2 = this.D * 2;
        CharSequence charSequence = this.x;
        return (int) Math.max(f2 + (charSequence == null ? b.DEFAULT_ASPECT_RATIO : this.A.a(charSequence.toString())), this.E);
    }

    @Override // com.google.android.material.shape.i, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m mVarE = this.f22313a.f22301a.e();
        mVarE.f22336k = v();
        setShapeAppearanceModel(mVarE.a());
    }

    public final float u() {
        int i2;
        Rect rect = this.C;
        if (((rect.right - getBounds().right) - this.I) - this.G < 0) {
            i2 = ((rect.right - getBounds().right) - this.I) - this.G;
        } else {
            if (((rect.left - getBounds().left) - this.I) + this.G <= 0) {
                return b.DEFAULT_ASPECT_RATIO;
            }
            i2 = ((rect.left - getBounds().left) - this.I) + this.G;
        }
        return i2;
    }

    public final j v() {
        float f2 = -u();
        float fWidth = ((float) (((double) getBounds().width()) - (Math.sqrt(2.0d) * ((double) this.H)))) / 2.0f;
        return new j(new f(this.H), Math.min(Math.max(f2, -fWidth), fWidth));
    }
}
