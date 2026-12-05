package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.x0;
import com.google.android.material.k;
import com.google.android.material.l;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class ClockHandView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f22548a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f22549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f22550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f22551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f22552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f22553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f22554h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f22555i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f22556j;

    public ClockHandView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f22548a = new ArrayList();
        Paint paint = new Paint();
        this.f22550d = paint;
        this.f22551e = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.ClockHandView, i2, k.Widget_MaterialComponents_TimePicker_Clock);
        this.f22556j = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.ClockHandView_materialCircleRadius, 0);
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.ClockHandView_selectorSize, 0);
        Resources resources = getResources();
        this.f22552f = resources.getDimensionPixelSize(com.google.android.material.d.material_clock_hand_stroke_width);
        this.f22549c = resources.getDimensionPixelSize(com.google.android.material.d.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(l.ClockHandView_clockHandColor, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap weakHashMap = x0.f10008a;
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a(float f2) {
        float f3 = f2 % 360.0f;
        this.f22553g = f3;
        this.f22555i = Math.toRadians(f3 - 90.0f);
        int height = getHeight() / 2;
        float fCos = (this.f22556j * ((float) Math.cos(this.f22555i))) + (getWidth() / 2);
        float fSin = (this.f22556j * ((float) Math.sin(this.f22555i))) + height;
        float f4 = this.b;
        this.f22551e.set(fCos - f4, fSin - f4, fCos + f4, fSin + f4);
        for (ClockFaceView clockFaceView : this.f22548a) {
            if (Math.abs(clockFaceView.p - f3) > 0.001f) {
                clockFaceView.p = f3;
                clockFaceView.l();
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f2 = width;
        float fCos = (this.f22556j * ((float) Math.cos(this.f22555i))) + f2;
        float f3 = height;
        float fSin = (this.f22556j * ((float) Math.sin(this.f22555i))) + f3;
        Paint paint = this.f22550d;
        paint.setStrokeWidth(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        int i2 = this.b;
        canvas.drawCircle(fCos, fSin, i2, paint);
        double dSin = Math.sin(this.f22555i);
        double dCos = Math.cos(this.f22555i);
        double d2 = this.f22556j - i2;
        paint.setStrokeWidth(this.f22552f);
        canvas.drawLine(f2, f3, width + ((int) (dCos * d2)), height + ((int) (d2 * dSin)), paint);
        canvas.drawCircle(f2, f3, this.f22549c, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        a(this.f22553g);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean z3 = false;
        if (actionMasked == 0) {
            this.f22554h = false;
            z = true;
            z2 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            z2 = this.f22554h;
            z = false;
        } else {
            z2 = false;
            z = false;
        }
        boolean z4 = this.f22554h;
        int degrees = (int) Math.toDegrees(Math.atan2(y - (getHeight() / 2), x - (getWidth() / 2)));
        int i2 = degrees + 90;
        if (i2 < 0) {
            i2 = degrees + 450;
        }
        float f2 = i2;
        boolean z5 = this.f22553g != f2;
        if (z && z5) {
            z3 = true;
        } else if (z5 || z2) {
            a(f2);
            z3 = true;
        }
        this.f22554h = z4 | z3;
        return true;
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.b.materialClockStyle);
    }

    public ClockHandView(Context context) {
        this(context, null);
    }
}
