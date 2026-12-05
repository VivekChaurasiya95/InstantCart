package pl.bclogic.pulsator4droid.library;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.RelativeLayout;
import com.google.gson.internal.c;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public class PulsatorLayout extends RelativeLayout {
    public static final int o = Color.rgb(0, 116, 193);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f90848a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f90849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f90850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f90851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f90852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f90853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AnimatorSet f90854h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f90855i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f90856j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f90857k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f90858l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f90859m;
    public final in.swiggy.dls.toing.componentkit.addButton.a n;

    public PulsatorLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f90853g = new ArrayList();
        this.n = new in.swiggy.dls.toing.componentkit.addButton.a(2, this);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, b.Pulsator4Droid, 0, 0);
        this.f90848a = 4;
        this.b = 7000;
        this.f90849c = 0;
        this.f90850d = true;
        int i3 = o;
        this.f90851e = i3;
        this.f90852f = 0;
        try {
            this.f90848a = typedArrayObtainStyledAttributes.getInteger(b.Pulsator4Droid_pulse_count, 4);
            this.b = typedArrayObtainStyledAttributes.getInteger(b.Pulsator4Droid_pulse_duration, 7000);
            this.f90849c = typedArrayObtainStyledAttributes.getInteger(b.Pulsator4Droid_pulse_repeat, 0);
            this.f90850d = typedArrayObtainStyledAttributes.getBoolean(b.Pulsator4Droid_pulse_startFromScratch, true);
            this.f90851e = typedArrayObtainStyledAttributes.getColor(b.Pulsator4Droid_pulse_color, i3);
            this.f90852f = typedArrayObtainStyledAttributes.getInteger(b.Pulsator4Droid_pulse_interpolator, 0);
            typedArrayObtainStyledAttributes.recycle();
            Paint paint = new Paint();
            this.f90855i = paint;
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.f90851e);
            a();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void a() {
        TimeInterpolator accelerateInterpolator;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        int i2 = this.f90849c;
        int i3 = i2 != 0 ? i2 : -1;
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < this.f90848a; i4++) {
            a aVar = new a(this, getContext());
            aVar.setScaleX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            aVar.setScaleY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            aVar.setAlpha(1.0f);
            addView(aVar, i4, layoutParams);
            this.f90853g.add(aVar);
            long j2 = (this.b * i4) / this.f90848a;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(aVar, "ScaleX", in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            objectAnimatorOfFloat.setRepeatCount(i3);
            objectAnimatorOfFloat.setRepeatMode(1);
            objectAnimatorOfFloat.setStartDelay(j2);
            arrayList.add(objectAnimatorOfFloat);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(aVar, "ScaleY", in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            objectAnimatorOfFloat2.setRepeatCount(i3);
            objectAnimatorOfFloat2.setRepeatMode(1);
            objectAnimatorOfFloat2.setStartDelay(j2);
            arrayList.add(objectAnimatorOfFloat2);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(aVar, "Alpha", 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            objectAnimatorOfFloat3.setRepeatCount(i3);
            objectAnimatorOfFloat3.setRepeatMode(1);
            objectAnimatorOfFloat3.setStartDelay(j2);
            arrayList.add(objectAnimatorOfFloat3);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        this.f90854h = animatorSet;
        animatorSet.playTogether(arrayList);
        AnimatorSet animatorSet2 = this.f90854h;
        int i5 = this.f90852f;
        if (i5 == 1) {
            accelerateInterpolator = new AccelerateInterpolator();
        } else if (i5 != 2) {
            accelerateInterpolator = i5 != 3 ? new LinearInterpolator() : new AccelerateDecelerateInterpolator();
        } else {
            accelerateInterpolator = new DecelerateInterpolator();
        }
        animatorSet2.setInterpolator(accelerateInterpolator);
        this.f90854h.setDuration(this.b);
        this.f90854h.addListener(this.n);
    }

    public final void b() {
        boolean z;
        synchronized (this) {
            z = this.f90854h != null && this.f90859m;
        }
        synchronized (this) {
            AnimatorSet animatorSet = this.f90854h;
            if (animatorSet != null && this.f90859m) {
                animatorSet.end();
            }
        }
        ArrayList arrayList = this.f90853g;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            removeView((View) it.next());
        }
        arrayList.clear();
        a();
        if (z) {
            c();
        }
    }

    public final synchronized void c() {
        AnimatorSet animatorSet = this.f90854h;
        if (animatorSet != null && !this.f90859m) {
            animatorSet.start();
            if (!this.f90850d) {
                Iterator<Animator> it = this.f90854h.getChildAnimations().iterator();
                while (it.hasNext()) {
                    ObjectAnimator objectAnimator = (ObjectAnimator) it.next();
                    long startDelay = objectAnimator.getStartDelay();
                    objectAnimator.setStartDelay(0L);
                    objectAnimator.setCurrentPlayTime(((long) this.b) - startDelay);
                }
            }
        }
    }

    public int getColor() {
        return this.f90851e;
    }

    public int getCount() {
        return this.f90848a;
    }

    public int getDuration() {
        return this.b;
    }

    public int getInterpolator() {
        return this.f90852f;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int size = (View.MeasureSpec.getSize(i2) - getPaddingLeft()) - getPaddingRight();
        int size2 = (View.MeasureSpec.getSize(i3) - getPaddingTop()) - getPaddingBottom();
        this.f90857k = size * 0.5f;
        this.f90858l = size2 * 0.5f;
        this.f90856j = Math.min(size, size2) * 0.5f;
        super.onMeasure(i2, i3);
    }

    public void setColor(int i2) {
        if (i2 != this.f90851e) {
            this.f90851e = i2;
            Paint paint = this.f90855i;
            if (paint != null) {
                paint.setColor(i2);
            }
        }
    }

    public void setCount(int i2) {
        if (i2 < 0) {
            c.t("Count cannot be negative");
        } else if (i2 != this.f90848a) {
            this.f90848a = i2;
            b();
            invalidate();
        }
    }

    public void setDuration(int i2) {
        if (i2 < 0) {
            c.t("Duration cannot be negative");
        } else if (i2 != this.b) {
            this.b = i2;
            b();
            invalidate();
        }
    }

    public void setInterpolator(int i2) {
        if (i2 != this.f90852f) {
            this.f90852f = i2;
            b();
            invalidate();
        }
    }

    public PulsatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PulsatorLayout(Context context) {
        this(context, null, 0);
    }
}
