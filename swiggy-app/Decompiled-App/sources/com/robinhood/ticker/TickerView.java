package com.robinhood.ticker;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.view.f;
import androidx.camera.camera2.internal.l;
import androidx.compose.foundation.lazy.staggeredgrid.j;
import androidx.recyclerview.widget.w;
import defpackage.e;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
public class TickerView extends View {
    public static final AccelerateDecelerateInterpolator q = new AccelerateDecelerateInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f25397a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f25398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ValueAnimator f25399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f25400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f25401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f25403h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f25404i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f25405j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f25406k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f25407l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f25408m;
    public long n;
    public Interpolator o;
    public boolean p;

    public TickerView(Context context) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.f25397a = textPaint;
        c cVar = new c(textPaint);
        this.b = cVar;
        this.f25398c = new f(cVar);
        this.f25399d = ValueAnimator.ofFloat(1.0f);
        this.f25400e = new Rect();
        c(context, null, 0, 0);
    }

    public final void a() {
        boolean z = this.f25402g != b();
        boolean z2 = this.f25403h != getPaddingBottom() + (getPaddingTop() + ((int) this.b.f25421a));
        if (z || z2) {
            requestLayout();
        }
    }

    public final int b() {
        float fG;
        boolean z = this.p;
        f fVar = this.f25398c;
        if (z) {
            fG = fVar.G();
        } else {
            ArrayList arrayList = (ArrayList) fVar.f370d;
            int size = arrayList.size();
            float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            for (int i2 = 0; i2 < size; i2++) {
                b bVar = (b) arrayList.get(i2);
                bVar.a();
                f2 += bVar.n;
            }
            fG = f2;
        }
        int paddingLeft = getPaddingLeft();
        return getPaddingRight() + paddingLeft + ((int) fG);
    }

    public final void c(Context context, AttributeSet attributeSet, int i2, int i3) {
        Resources resources = context.getResources();
        d dVar = new d();
        dVar.f25429g = -16777216;
        dVar.f25430h = TypedValue.applyDimension(2, 12.0f, resources.getDisplayMetrics());
        dVar.f25424a = 8388611;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.TickerView, i2, i3);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(a.TickerView_android_textAppearance, -1);
        if (resourceId != -1) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, a.TickerView);
            dVar.a(typedArrayObtainStyledAttributes2);
            typedArrayObtainStyledAttributes2.recycle();
        }
        dVar.a(typedArrayObtainStyledAttributes);
        this.o = q;
        this.n = typedArrayObtainStyledAttributes.getInt(a.TickerView_ticker_animationDuration, 350);
        this.p = typedArrayObtainStyledAttributes.getBoolean(a.TickerView_ticker_animateMeasurementChange, false);
        this.f25404i = dVar.f25424a;
        int i4 = dVar.b;
        TextPaint textPaint = this.f25397a;
        if (i4 != 0) {
            textPaint.setShadowLayer(dVar.f25427e, dVar.f25425c, dVar.f25426d, i4);
        }
        int i5 = dVar.f25431i;
        if (i5 != 0) {
            this.f25407l = i5;
            setTypeface(textPaint.getTypeface());
        }
        setTextColor(dVar.f25429g);
        setTextSize(dVar.f25430h);
        int i6 = typedArrayObtainStyledAttributes.getInt(a.TickerView_ticker_defaultCharacterList, 0);
        if (i6 == 1) {
            setCharacterLists("0123456789");
        } else if (i6 == 2) {
            setCharacterLists("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ");
        } else if (isInEditMode()) {
            setCharacterLists("0123456789");
        }
        d(dVar.f25428f, false);
        typedArrayObtainStyledAttributes.recycle();
        w wVar = new w(this, 7);
        ValueAnimator valueAnimator = this.f25399d;
        valueAnimator.addUpdateListener(wVar);
        valueAnimator.addListener(new androidx.appcompat.widget.c(this, 8));
    }

    public final void d(String str, boolean z) {
        int i2;
        int i3;
        TickerView tickerView = this;
        int i4 = 1;
        int i5 = 0;
        if (TextUtils.equals(str, tickerView.f25401f)) {
            return;
        }
        tickerView.f25401f = str;
        char[] charArray = str == null ? new char[0] : str.toCharArray();
        f fVar = tickerView.f25398c;
        ArrayList arrayList = (ArrayList) fVar.f370d;
        if (((j[]) fVar.f369c) == null) {
            e.f("Need to call #setCharacterLists first.");
            return;
        }
        int i6 = 0;
        while (i6 < arrayList.size()) {
            b bVar = (b) arrayList.get(i6);
            bVar.a();
            if (bVar.f25419l > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                i6++;
            } else {
                arrayList.remove(i6);
            }
        }
        int size = arrayList.size();
        char[] cArr = new char[size];
        for (int i7 = 0; i7 < size; i7++) {
            cArr[i7] = ((b) arrayList.get(i7)).f25410c;
        }
        HashSet hashSet = (HashSet) fVar.f371e;
        int i8 = 2;
        ArrayList arrayList2 = new ArrayList();
        int i9 = 0;
        while (true) {
            int i10 = i9 == size ? i4 : 0;
            i2 = i8;
            int i11 = i5 == charArray.length ? i4 : 0;
            if (i10 != 0 && i11 != 0) {
                break;
            }
            if (i10 != 0) {
                int length = charArray.length - i5;
                for (int i12 = 0; i12 < length; i12++) {
                    arrayList2.add(1);
                }
                break;
            }
            if (i11 != 0) {
                int i13 = size - i9;
                for (int i14 = 0; i14 < i13; i14++) {
                    arrayList2.add(Integer.valueOf(i2));
                }
                break;
            }
            boolean zContains = hashSet.contains(Character.valueOf(cArr[i9]));
            int i15 = i4;
            boolean zContains2 = hashSet.contains(Character.valueOf(charArray[i5]));
            if (zContains && zContains2) {
                int i16 = i9 + 1;
                while (true) {
                    if (i16 >= size) {
                        i3 = size;
                        break;
                    } else {
                        if (!hashSet.contains(Character.valueOf(cArr[i16]))) {
                            i3 = i16;
                            break;
                        }
                        i16++;
                    }
                }
                int length2 = i5 + 1;
                while (true) {
                    if (length2 >= charArray.length) {
                        length2 = charArray.length;
                        break;
                    } else if (!hashSet.contains(Character.valueOf(charArray[length2]))) {
                        break;
                    } else {
                        length2++;
                    }
                }
                int i17 = length2;
                int i18 = i3 - i9;
                int i19 = i17 - i5;
                int iMax = Math.max(i18, i19);
                if (i18 == i19) {
                    for (int i20 = 0; i20 < iMax; i20++) {
                        arrayList2.add(0);
                    }
                } else {
                    int i21 = i18 + 1;
                    int i22 = i19 + 1;
                    int i23 = i5;
                    int[] iArr = new int[2];
                    iArr[i15] = i22;
                    iArr[0] = i21;
                    int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iArr);
                    for (int i24 = 0; i24 < i21; i24++) {
                        iArr2[i24][0] = i24;
                    }
                    for (int i25 = 0; i25 < i22; i25++) {
                        iArr2[0][i25] = i25;
                    }
                    int i26 = i15;
                    while (i26 < i21) {
                        int i27 = i21;
                        int i28 = i15;
                        while (i28 < i22) {
                            int i29 = i26 - 1;
                            int i30 = i28;
                            int i31 = i30 - 1;
                            int i32 = i22;
                            int i33 = cArr[i29 + i9] == charArray[i31 + i23] ? 0 : i15;
                            int[] iArr3 = iArr2[i26];
                            int[] iArr4 = iArr2[i29];
                            iArr3[i30] = Math.min(iArr4[i30] + 1, Math.min(iArr3[i31] + 1, iArr4[i31] + i33));
                            i28 = i30 + 1;
                            iArr2 = iArr2;
                            i22 = i32;
                        }
                        i26++;
                        i21 = i27;
                    }
                    int[][] iArr5 = iArr2;
                    ArrayList arrayList3 = new ArrayList(iMax * 2);
                    int i34 = i18;
                    while (true) {
                        if (i34 <= 0 && i19 <= 0) {
                            break;
                        }
                        if (i34 == 0) {
                            arrayList3.add(1);
                        } else if (i19 == 0) {
                            arrayList3.add(2);
                            i34--;
                        } else {
                            int i35 = i19 - 1;
                            int i36 = iArr5[i34][i35];
                            int[] iArr6 = iArr5[i34 - 1];
                            int i37 = i34;
                            int i38 = iArr6[i19];
                            int i39 = iArr6[i35];
                            if (i36 < i38 && i36 < i39) {
                                arrayList3.add(1);
                                i19--;
                                i34 = i37;
                            } else if (i38 < i39) {
                                arrayList3.add(2);
                                i34 = i37 - 1;
                            } else {
                                arrayList3.add(0);
                                i34 = i37 - 1;
                            }
                        }
                        i19--;
                    }
                    for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                        arrayList2.add(arrayList3.get(size2));
                    }
                }
                i9 = i3;
                i5 = i17;
            } else {
                int i40 = i5;
                if (zContains) {
                    arrayList2.add(1);
                } else if (zContains2) {
                    arrayList2.add(2);
                    i9++;
                    i5 = i40;
                } else {
                    arrayList2.add(0);
                    i9++;
                }
                i5 = i40 + 1;
            }
            tickerView = this;
            i4 = i15;
            i8 = 2;
        }
        int size3 = arrayList2.size();
        int[] iArr7 = new int[size3];
        for (int i41 = 0; i41 < arrayList2.size(); i41++) {
            iArr7[i41] = ((Integer) arrayList2.get(i41)).intValue();
        }
        int i42 = 0;
        int i43 = 0;
        int i44 = 0;
        while (i42 < size3) {
            int i45 = iArr7[i42];
            if (i45 == 0) {
                ((b) arrayList.get(i43)).b(charArray[i44]);
                i43++;
                i44++;
            } else if (i45 == i4) {
                arrayList.add(i43, new b((j[]) fVar.f369c, (c) fVar.b));
                ((b) arrayList.get(i43)).b(charArray[i44]);
                i43++;
                i44++;
            } else if (i45 != i2) {
                com.google.gson.internal.c.h(iArr7[i42], "Unknown action: ");
                return;
            } else {
                ((b) arrayList.get(i43)).b((char) 0);
                i43++;
            }
            i42++;
            i2 = 2;
        }
        setContentDescription(str);
        if (z) {
            ValueAnimator valueAnimator = tickerView.f25399d;
            if (valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            valueAnimator.setStartDelay(tickerView.f25408m);
            valueAnimator.setDuration(tickerView.n);
            valueAnimator.setInterpolator(tickerView.o);
            valueAnimator.start();
            return;
        }
        fVar.f0(1.0f);
        ArrayList arrayList4 = (ArrayList) fVar.f370d;
        int size4 = arrayList4.size();
        for (int i46 = 0; i46 < size4; i46++) {
            b bVar2 = (b) arrayList4.get(i46);
            bVar2.a();
            bVar2.n = bVar2.f25419l;
        }
        tickerView.a();
        tickerView.invalidate();
    }

    public boolean getAnimateMeasurementChange() {
        return this.p;
    }

    public long getAnimationDelay() {
        return this.f25408m;
    }

    public long getAnimationDuration() {
        return this.n;
    }

    public Interpolator getAnimationInterpolator() {
        return this.o;
    }

    public int getGravity() {
        return this.f25404i;
    }

    public String getText() {
        return this.f25401f;
    }

    public int getTextColor() {
        return this.f25405j;
    }

    public float getTextSize() {
        return this.f25406k;
    }

    public Typeface getTypeface() {
        return this.f25397a.getTypeface();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2 = canvas;
        super.onDraw(canvas);
        canvas2.save();
        f fVar = this.f25398c;
        float fG = fVar.G();
        c cVar = this.b;
        float f2 = cVar.f25421a;
        int i2 = this.f25404i;
        Rect rect = this.f25400e;
        int iWidth = rect.width();
        int iHeight = rect.height();
        float fA = (i2 & 16) == 16 ? l.a(iHeight, f2, 2.0f, rect.top) : 0.0f;
        float fA2 = (i2 & 1) == 1 ? l.a(iWidth, fG, 2.0f, rect.left) : 0.0f;
        if ((i2 & 48) == 48) {
            fA = 0.0f;
        }
        if ((i2 & 80) == 80) {
            fA = rect.top + (iHeight - f2);
        }
        if ((i2 & 8388611) == 8388611) {
            fA2 = 0.0f;
        }
        if ((i2 & 8388613) == 8388613) {
            fA2 = (iWidth - fG) + rect.left;
        }
        canvas2.translate(fA2, fA);
        canvas2.clipRect(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fG, f2);
        canvas2.translate(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, cVar.b);
        ArrayList arrayList = (ArrayList) fVar.f370d;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            b bVar = (b) arrayList.get(i3);
            char[] cArr = bVar.f25412e;
            int i4 = bVar.f25415h;
            float f3 = bVar.f25416i;
            TextPaint textPaint = this.f25397a;
            if (i4 >= 0 && i4 < cArr.length) {
                canvas2.drawText(cArr, i4, 1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, textPaint);
                int i5 = bVar.f25415h;
                if (i5 >= 0) {
                    bVar.f25410c = bVar.f25412e[i5];
                }
                bVar.o = bVar.f25416i;
            }
            char[] cArr2 = bVar.f25412e;
            int i6 = bVar.f25415h + 1;
            float f4 = bVar.f25416i - bVar.f25417j;
            if (i6 >= 0 && i6 < cArr2.length) {
                canvas.drawText(cArr2, i6, 1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, textPaint);
            }
            char[] cArr3 = bVar.f25412e;
            int i7 = bVar.f25415h - 1;
            float f5 = bVar.f25416i + bVar.f25417j;
            if (i7 < 0 || i7 >= cArr3.length) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawText(cArr3, i7, 1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5, textPaint);
            }
            bVar.a();
            canvas2.translate(bVar.f25419l, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        canvas2.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        this.f25402g = b();
        this.f25403h = getPaddingBottom() + getPaddingTop() + ((int) this.b.f25421a);
        setMeasuredDimension(View.resolveSize(this.f25402g, i2), View.resolveSize(this.f25403h, i3));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f25400e.set(getPaddingLeft(), getPaddingTop(), i2 - getPaddingRight(), i3 - getPaddingBottom());
    }

    public void setAnimateMeasurementChange(boolean z) {
        this.p = z;
    }

    public void setAnimationDelay(long j2) {
        this.f25408m = j2;
    }

    public void setAnimationDuration(long j2) {
        this.n = j2;
    }

    public void setAnimationInterpolator(Interpolator interpolator) {
        this.o = interpolator;
    }

    public void setCharacterLists(String... strArr) {
        f fVar = this.f25398c;
        fVar.getClass();
        fVar.f369c = new j[strArr.length];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            ((j[]) fVar.f369c)[i2] = new j(strArr[i2], 10);
        }
        fVar.f371e = new HashSet();
        for (int i3 = 0; i3 < strArr.length; i3++) {
            ((HashSet) fVar.f371e).addAll(((HashMap) ((j[]) fVar.f369c)[i3].f4174c).keySet());
        }
    }

    public void setGravity(int i2) {
        if (this.f25404i != i2) {
            this.f25404i = i2;
            invalidate();
        }
    }

    public void setText(String str) {
        d(str, !TextUtils.isEmpty(this.f25401f));
    }

    public void setTextColor(int i2) {
        if (this.f25405j != i2) {
            this.f25405j = i2;
            this.f25397a.setColor(i2);
            invalidate();
        }
    }

    public void setTextSize(float f2) {
        if (this.f25406k != f2) {
            this.f25406k = f2;
            this.f25397a.setTextSize(f2);
            c cVar = this.b;
            ((HashMap) cVar.f25423d).clear();
            Paint.FontMetrics fontMetrics = ((TextPaint) cVar.f25422c).getFontMetrics();
            float f3 = fontMetrics.bottom;
            float f4 = fontMetrics.top;
            cVar.f25421a = f3 - f4;
            cVar.b = -f4;
            a();
            invalidate();
        }
    }

    public void setTypeface(Typeface typeface) {
        int i2 = this.f25407l;
        if (i2 == 3) {
            typeface = Typeface.create(typeface, 3);
        } else if (i2 == 1) {
            typeface = Typeface.create(typeface, 1);
        } else if (i2 == 2) {
            typeface = Typeface.create(typeface, 2);
        }
        this.f25397a.setTypeface(typeface);
        c cVar = this.b;
        ((HashMap) cVar.f25423d).clear();
        Paint.FontMetrics fontMetrics = ((TextPaint) cVar.f25422c).getFontMetrics();
        float f2 = fontMetrics.bottom;
        float f3 = fontMetrics.top;
        cVar.f25421a = f2 - f3;
        cVar.b = -f3;
        a();
        invalidate();
    }

    public TickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TextPaint textPaint = new TextPaint(1);
        this.f25397a = textPaint;
        c cVar = new c(textPaint);
        this.b = cVar;
        this.f25398c = new f(cVar);
        this.f25399d = ValueAnimator.ofFloat(1.0f);
        this.f25400e = new Rect();
        c(context, attributeSet, 0, 0);
    }

    public TickerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        TextPaint textPaint = new TextPaint(1);
        this.f25397a = textPaint;
        c cVar = new c(textPaint);
        this.b = cVar;
        this.f25398c = new f(cVar);
        this.f25399d = ValueAnimator.ofFloat(1.0f);
        this.f25400e = new Rect();
        c(context, attributeSet, i2, 0);
    }

    public TickerView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        TextPaint textPaint = new TextPaint(1);
        this.f25397a = textPaint;
        c cVar = new c(textPaint);
        this.b = cVar;
        this.f25398c = new f(cVar);
        this.f25399d = ValueAnimator.ofFloat(1.0f);
        this.f25400e = new Rect();
        c(context, attributeSet, i2, i3);
    }
}
