package com.robinhood.ticker;

import android.graphics.Paint;
import android.text.TextPaint;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.network.f;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements in.swiggy.android.view.overscroll.base.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f25421a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f25422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f25423d;

    public c(TextPaint textPaint) {
        HashMap map = new HashMap(256);
        this.f25423d = map;
        this.f25422c = textPaint;
        map.clear();
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        float f2 = fontMetrics.bottom;
        float f3 = fontMetrics.top;
        this.f25421a = f2 - f3;
        this.b = -f3;
    }

    public float a(char c2) {
        HashMap map = (HashMap) this.f25423d;
        if (c2 == 0) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        Float f2 = (Float) map.get(Character.valueOf(c2));
        if (f2 != null) {
            return f2.floatValue();
        }
        float fMeasureText = ((TextPaint) this.f25422c).measureText(Character.toString(c2));
        map.put(Character.valueOf(c2), Float.valueOf(fMeasureText));
        return fMeasureText;
    }

    @Override // in.swiggy.android.view.overscroll.base.c
    public boolean c() {
        in.swiggy.android.view.overscroll.horizontal.a aVar = (in.swiggy.android.view.overscroll.horizontal.a) this.f25422c;
        in.swiggy.android.view.overscroll.base.a aVar2 = aVar.f68287e;
        in.swiggy.android.view.overscroll.base.c cVar = aVar.f68288f;
        aVar.f68288f = aVar2;
        aVar2.b(cVar);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008f A[PHI: r12
  0x008f: PHI (r12v11 float) = (r12v3 float), (r12v6 float) binds: [B:31:0x008d, B:34:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // in.swiggy.android.view.overscroll.base.c
    public boolean h(MotionEvent motionEvent) {
        in.swiggy.android.view.overscroll.horizontal.b bVar = (in.swiggy.android.view.overscroll.horizontal.b) this.f25423d;
        in.swiggy.android.view.overscroll.horizontal.a aVar = (in.swiggy.android.view.overscroll.horizontal.a) this.f25422c;
        in.swiggy.android.view.overscroll.base.b bVar2 = aVar.f68284a;
        if (bVar2.f68282a != motionEvent.getPointerId(0)) {
            in.swiggy.android.view.overscroll.base.a aVar2 = aVar.f68287e;
            in.swiggy.android.view.overscroll.base.c cVar = aVar.f68288f;
            aVar.f68288f = aVar2;
            aVar2.b(cVar);
            return true;
        }
        RecyclerView recyclerView = (RecyclerView) aVar.b.f23455a;
        if (!bVar.a(recyclerView, motionEvent)) {
            return true;
        }
        float f2 = bVar.b;
        boolean z = bVar.f68297c;
        boolean z2 = bVar2.f68283c;
        float f3 = f2 / (z == z2 ? this.f25421a : this.b);
        float f4 = bVar.f68296a + f3;
        if ((z2 && !z && f4 <= bVar2.b) || (!z2 && z && f4 >= bVar2.b)) {
            float f5 = bVar2.b;
            recyclerView.setTranslationX(f5);
            motionEvent.offsetLocation(f5 - motionEvent.getX(0), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            f fVar = aVar.f68285c;
            in.swiggy.android.view.overscroll.base.c cVar2 = aVar.f68288f;
            aVar.f68288f = fVar;
            fVar.x(cVar2);
            return true;
        }
        if (recyclerView.getParent() != null) {
            recyclerView.getParent().requestDisallowInterceptTouchEvent(true);
        }
        long eventTime = motionEvent.getEventTime() - motionEvent.getHistoricalEventTime(0);
        if (eventTime > 0) {
            aVar.f68295m = f3 / eventTime;
        }
        float f6 = aVar.f68291i;
        if (f4 >= f6) {
            f4 = f6;
        } else {
            f6 = -aVar.f68292j;
            if (f4 <= f6) {
                f4 = f6;
            }
        }
        if ((aVar.f68293k && f4 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) || (aVar.f68294l && f4 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
            recyclerView.setTranslationX(f4);
        }
        return true;
    }

    public c(in.swiggy.android.view.overscroll.horizontal.a aVar) {
        this.f25422c = aVar;
        this.f25423d = aVar.a();
        this.f25421a = 2.5f;
        this.b = 1.0f;
    }
}
