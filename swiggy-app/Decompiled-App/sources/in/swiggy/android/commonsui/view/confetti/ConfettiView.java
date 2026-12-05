package in.swiggy.android.commonsui.view.confetti;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class ConfettiView extends View implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f32754a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f32755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f32756d;

    public ConfettiView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewGroup viewGroup = (ViewGroup) getParent();
        viewGroup.removeOnLayoutChangeListener(this);
        viewGroup.addOnLayoutChangeListener(this);
        if (this.f32754a != null || this.b) {
            return;
        }
        this.b = true;
        getParent().requestLayout();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.b) {
            return;
        }
        canvas.save();
        for (a aVar : this.f32754a) {
            if (aVar.B) {
                aVar.c(canvas, aVar.D + aVar.F, aVar.E + aVar.G, aVar.x);
            } else if (aVar.z && !aVar.A) {
                aVar.c(canvas, aVar.v, aVar.w, aVar.x);
            }
        }
        canvas.restore();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        ViewParent parent;
        if (this.b && (parent = getParent()) != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            viewGroup.removeViewInLayout(this);
            viewGroup.removeOnLayoutChangeListener(this);
            viewGroup.invalidate();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.f32755c) {
            int action = motionEvent.getAction();
            if (action == 0) {
                for (a aVar2 : this.f32754a) {
                    aVar2.getClass();
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    Bitmap bitmap = aVar2.H;
                    float f2 = aVar2.v;
                    if (f2 <= x && x <= f2 + bitmap.getWidth()) {
                        float f3 = aVar2.w;
                        if (f3 <= y && y <= f3 + bitmap.getHeight()) {
                            aVar2.B = true;
                            aVar2.D = x;
                            aVar2.E = y;
                            aVar2.F = aVar2.v - x;
                            aVar2.G = aVar2.w - y;
                            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
                            aVar2.C = velocityTrackerObtain;
                            velocityTrackerObtain.addMovement(motionEvent);
                            this.f32756d = aVar2;
                            return true;
                        }
                    }
                }
            } else if (action == 1) {
                aVar = this.f32756d;
                if (aVar != null) {
                    aVar.C.addMovement(motionEvent);
                    aVar.C.computeCurrentVelocity(1);
                    aVar.f32760e = -1L;
                    aVar.f32761f = motionEvent.getX() + aVar.F;
                    aVar.f32762g = motionEvent.getY() + aVar.G;
                    aVar.f32763h = aVar.C.getXVelocity();
                    aVar.f32764i = aVar.C.getYVelocity();
                    aVar.n = aVar.x;
                    aVar.C.recycle();
                    aVar.C = null;
                    aVar.d(aVar.f32759d);
                    aVar.B = false;
                    this.f32756d = null;
                    return true;
                }
            } else if (action == 2) {
                a aVar3 = this.f32756d;
                if (aVar3 != null) {
                    aVar3.D = motionEvent.getX();
                    aVar3.E = motionEvent.getY();
                    aVar3.C.addMovement(motionEvent);
                    aVar3.C.computeCurrentVelocity(1);
                    aVar3.C.getXVelocity();
                    aVar3.C.getYVelocity();
                    return true;
                }
            } else if (action == 3) {
                aVar = this.f32756d;
                if (aVar != null) {
                    aVar.C.addMovement(motionEvent);
                    aVar.C.computeCurrentVelocity(1);
                    aVar.f32760e = -1L;
                    aVar.f32761f = motionEvent.getX() + aVar.F;
                    aVar.f32762g = motionEvent.getY() + aVar.G;
                    aVar.f32763h = aVar.C.getXVelocity();
                    aVar.f32764i = aVar.C.getYVelocity();
                    aVar.n = aVar.x;
                    aVar.C.recycle();
                    aVar.C = null;
                    aVar.d(aVar.f32759d);
                    aVar.B = false;
                    this.f32756d = null;
                    return true;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setTouchEnabled(boolean z) {
        this.f32755c = z;
    }
}
