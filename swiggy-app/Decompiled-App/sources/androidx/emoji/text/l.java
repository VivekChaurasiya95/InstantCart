package androidx.emoji.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.style.ReplacementSpan;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends ReplacementSpan {
    public final e b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint.FontMetricsInt f10556a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10557c = 1.0f;

    public l(e eVar) {
        in.swiggy.android.feature.logout.a.n(eVar, "metadata cannot be null");
        this.b = eVar;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i2, int i3, float f2, int i4, int i5, int i6, Paint paint) {
        d.a().getClass();
        e eVar = this.b;
        androidx.work.impl.model.j jVar = eVar.b;
        Typeface typeface = (Typeface) jVar.f12631d;
        Typeface typeface2 = paint.getTypeface();
        paint.setTypeface(typeface);
        canvas.drawText((char[]) jVar.b, eVar.f10535a * 2, 2, f2, i5, paint);
        paint.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f10556a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        e eVar = this.b;
        androidx.text.emoji.flatbuffer.a aVarB = eVar.b();
        int iA = aVarB.a(14);
        this.f10557c = fAbs / (iA != 0 ? aVarB.b.getShort(iA + aVarB.f12075a) : (short) 0);
        androidx.text.emoji.flatbuffer.a aVarB2 = eVar.b();
        int iA2 = aVarB2.a(14);
        if (iA2 != 0) {
            aVarB2.b.getShort(iA2 + aVarB2.f12075a);
        }
        androidx.text.emoji.flatbuffer.a aVarB3 = eVar.b();
        int iA3 = aVarB3.a(12);
        short s = (short) ((iA3 != 0 ? aVarB3.b.getShort(iA3 + aVarB3.f12075a) : (short) 0) * this.f10557c);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s;
    }
}
