package in.swiggy.android.commonsui.viewpager;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.camera.view.l;
import androidx.camera.view.n;
import com.facebook.appevents.j;
import in.swiggy.android.commonsui.ui.p;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class InstaDotPageIndicator extends View {
    public static final /* synthetic */ int p = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32998a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f33002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f33003g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f33004h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f33005i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f33006j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f33007k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ValueAnimator f33008l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f33009m;
    public int n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstaDotPageIndicator(Context context) {
        super(context);
        context.getClass();
        this.f33002f = new Paint(1);
        this.f33003g = new Paint(1);
        this.f33009m = new ArrayList();
        this.o = 6;
        d(context, null);
    }

    private final int getActiveDotRadius() {
        return this.f32998a / 2;
    }

    private final int getInactiveDotRadius() {
        return this.b / 2;
    }

    private final int getInactiveDotStartX() {
        return this.b + this.f33001e;
    }

    private final int getMediumDotRadius() {
        return this.f32999c / 2;
    }

    private final int getMediumDotStartX() {
        return this.f32999c + this.f33001e;
    }

    private final int getSmallDotRadius() {
        return this.f33000d / 2;
    }

    private final int getSmallDotStartX() {
        return this.f33000d + this.f33001e;
    }

    private final void setupFlexibleCirclesLeft(int i2) {
        if (i2 > 2) {
            c cVar = (c) j.K(i2 - 1, this.f33009m);
            if (cVar != null) {
                cVar.f33015a = IndicatorDot$State.ACTIVE;
            }
            invalidate();
            return;
        }
        int i3 = this.f33007k;
        ArrayList arrayList = this.f33009m;
        if (i3 == 0) {
            c cVar2 = (c) j.K(0, arrayList);
            if (cVar2 != null) {
                cVar2.f33015a = IndicatorDot$State.ACTIVE;
            }
            invalidate();
            return;
        }
        if (i3 != 1) {
            arrayList.remove(arrayList.size() - 1);
            this.f33004h = 0;
            a(0, getSmallDotStartX(), new e(this, i2, 0)).start();
            return;
        }
        c cVar3 = (c) j.K(0, arrayList);
        if (cVar3 != null) {
            cVar3.f33015a = IndicatorDot$State.MEDIUM;
        }
        c cVar4 = (c) j.K(1, this.f33009m);
        if (cVar4 != null) {
            cVar4.f33015a = IndicatorDot$State.ACTIVE;
        }
        invalidate();
    }

    private final void setupFlexibleCirclesRight(int i2) {
        if (i2 < this.o - 3) {
            c cVar = (c) j.K(i2 + 1, this.f33009m);
            if (cVar != null) {
                cVar.f33015a = IndicatorDot$State.ACTIVE;
            }
            invalidate();
            return;
        }
        int i3 = this.f33007k;
        int i4 = this.n;
        int i5 = i4 - 1;
        ArrayList arrayList = this.f33009m;
        if (i3 == i5) {
            c cVar2 = (c) j.K(arrayList.size() - 1, arrayList);
            if (cVar2 != null) {
                cVar2.f33015a = IndicatorDot$State.ACTIVE;
            }
            invalidate();
            return;
        }
        if (i3 != i4 - 2) {
            arrayList.remove(0);
            int smallDotStartX = this.f33004h + getSmallDotStartX();
            this.f33004h = smallDotStartX;
            a(smallDotStartX, getSmallDotStartX(), new e(this, i2, 1)).start();
            return;
        }
        c cVar3 = (c) j.K(arrayList.size() - 1, arrayList);
        if (cVar3 != null) {
            cVar3.f33015a = IndicatorDot$State.MEDIUM;
        }
        ArrayList arrayList2 = this.f33009m;
        c cVar4 = (c) j.K(arrayList2.size() - 2, arrayList2);
        if (cVar4 != null) {
            cVar4.f33015a = IndicatorDot$State.ACTIVE;
        }
        invalidate();
    }

    public final ValueAnimator a(int i2, int i3, e eVar) {
        ValueAnimator valueAnimator = this.f33008l;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2, i3);
        this.f33008l = valueAnimatorOfInt;
        valueAnimatorOfInt.getClass();
        valueAnimatorOfInt.setDuration(120L);
        ValueAnimator valueAnimator2 = this.f33008l;
        valueAnimator2.getClass();
        valueAnimator2.setInterpolator(new AccelerateDecelerateInterpolator());
        ValueAnimator valueAnimator3 = this.f33008l;
        valueAnimator3.getClass();
        valueAnimator3.addUpdateListener(new l(this, 5));
        ValueAnimator valueAnimator4 = this.f33008l;
        valueAnimator4.getClass();
        valueAnimator4.addListener(new n(eVar, 2));
        ValueAnimator valueAnimator5 = this.f33008l;
        valueAnimator5.getClass();
        return valueAnimator5;
    }

    public final void b() {
        IndicatorDot$State indicatorDot$State;
        int iMin = Math.min(this.n, this.o);
        if (iMin < 1) {
            return;
        }
        int i2 = 0;
        this.f33004h = this.n > this.o ? getSmallDotStartX() : 0;
        this.f33009m = new ArrayList(iMin);
        while (i2 < iMin) {
            c cVar = new c();
            int i3 = this.n;
            int i4 = this.o;
            if (i3 <= i4) {
                indicatorDot$State = i2 == 0 ? IndicatorDot$State.ACTIVE : IndicatorDot$State.INACTIVE;
            } else if (i2 == i4 - 1) {
                indicatorDot$State = IndicatorDot$State.SMALL;
            } else if (i2 == i4 - 2) {
                indicatorDot$State = IndicatorDot$State.MEDIUM;
            } else {
                indicatorDot$State = i2 == 0 ? IndicatorDot$State.ACTIVE : IndicatorDot$State.INACTIVE;
            }
            cVar.f33015a = indicatorDot$State;
            this.f33009m.add(cVar);
            i2++;
        }
        invalidate();
    }

    public final void c(int i2) {
        this.f33007k = i2;
        if (i2 == this.f33006j || i2 < 0) {
            return;
        }
        int i3 = this.n;
        if (i2 <= i3 - 1) {
            int i4 = this.o;
            ArrayList arrayList = this.f33009m;
            if (i3 <= i4) {
                c cVar = (c) j.K(i2, arrayList);
                if (cVar != null) {
                    cVar.f33015a = IndicatorDot$State.ACTIVE;
                }
                c cVar2 = (c) j.K(this.f33006j, this.f33009m);
                if (cVar2 != null) {
                    cVar2.f33015a = IndicatorDot$State.INACTIVE;
                }
                invalidate();
            } else {
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    c cVar3 = (c) this.f33009m.get(i5);
                    if (cVar3.f33015a == IndicatorDot$State.ACTIVE) {
                        cVar3.f33015a = IndicatorDot$State.INACTIVE;
                        if (this.f33007k > this.f33006j) {
                            setupFlexibleCirclesRight(i5);
                            break;
                        } else {
                            setupFlexibleCirclesLeft(i5);
                            break;
                        }
                    }
                }
            }
            this.f33006j = this.f33007k;
        }
    }

    public final void d(Context context, AttributeSet attributeSet) {
        Resources resources = getResources();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.InstaDotView);
            typedArrayObtainStyledAttributes.getClass();
            Paint.Style style = Paint.Style.FILL;
            Paint paint = this.f33002f;
            paint.setStyle(style);
            paint.setColor(typedArrayObtainStyledAttributes.getColor(p.InstaDotView_dot_activeColor, context.getColor(in.swiggy.android.commonsui.ui.f.active)));
            Paint paint2 = this.f33003g;
            paint2.setStyle(style);
            paint2.setColor(typedArrayObtainStyledAttributes.getColor(p.InstaDotView_dot_inactiveColor, context.getColor(in.swiggy.android.commonsui.ui.f.inactive)));
            this.f32998a = typedArrayObtainStyledAttributes.getDimensionPixelSize(p.InstaDotView_dot_activeSize, resources.getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dot_active_size));
            this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(p.InstaDotView_dot_inactiveSize, resources.getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dot_inactive_size));
            this.f32999c = typedArrayObtainStyledAttributes.getDimensionPixelSize(p.InstaDotView_dot_mediumSize, resources.getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dot_medium_size));
            this.f33000d = typedArrayObtainStyledAttributes.getDimensionPixelSize(p.InstaDotView_dot_smallSize, resources.getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dot_small_size));
            this.f33001e = typedArrayObtainStyledAttributes.getDimensionPixelSize(p.InstaDotView_dot_margin, resources.getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dot_margin));
            setVisibleDotCounts(typedArrayObtainStyledAttributes.getInteger(p.InstaDotView_dots_visible, 6));
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f33005i = this.f32998a / 2;
        b();
    }

    public final int getActiveDotStartX() {
        return this.f32998a + this.f33001e;
    }

    public final int getNoOfPages() {
        return this.n;
    }

    public final int getStartPosX() {
        return this.f33004h;
    }

    public final int getVisibleDotCounts() {
        return this.o;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int activeDotRadius;
        Paint paint;
        int inactiveDotStartX;
        canvas.getClass();
        super.onDraw(canvas);
        int i2 = this.f33004h;
        int size = this.f33009m.size();
        for (int i3 = 0; i3 < size; i3++) {
            IndicatorDot$State indicatorDot$State = ((c) this.f33009m.get(i3)).f33015a;
            int i4 = indicatorDot$State == null ? -1 : d.f33026a[indicatorDot$State.ordinal()];
            if (i4 != 1) {
                paint = this.f33003g;
                if (i4 == 2) {
                    activeDotRadius = getInactiveDotRadius();
                    inactiveDotStartX = getInactiveDotStartX();
                } else if (i4 == 3) {
                    activeDotRadius = getMediumDotRadius();
                    inactiveDotStartX = getMediumDotStartX();
                } else if (i4 != 4) {
                    i2 = 0;
                    activeDotRadius = 0;
                } else {
                    activeDotRadius = getSmallDotRadius();
                    inactiveDotStartX = getSmallDotStartX();
                }
                i2 += inactiveDotStartX;
            } else {
                activeDotRadius = getActiveDotRadius();
                int activeDotStartX = getActiveDotStartX() + i2;
                paint = this.f33002f;
                i2 = activeDotStartX;
            }
            canvas.drawCircle(i2, this.f33005i, activeDotRadius, paint);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int size = (this.f33009m.size() + 1) * (this.f32998a + this.f33001e);
        int iMin = this.f32998a;
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size3 = View.MeasureSpec.getSize(i3);
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(size, size2);
        } else if (mode == 1073741824) {
            size = size2;
        }
        if (mode2 == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, size3);
        } else if (mode2 == 1073741824) {
            iMin = size3;
        }
        setMeasuredDimension(size, iMin);
    }

    public final void setNoOfPages(int i2) {
        setVisibility(i2 <= 1 ? 8 : 0);
        this.n = i2;
        b();
        requestLayout();
        invalidate();
    }

    public final void setStartPosX(int i2) {
        this.f33004h = i2;
    }

    public final void setVisibleDotCounts(int i2) {
        if (i2 < 6) {
            kotlinx.io.a.s("Visible IndicatorDot count cannot be smaller than 6");
            return;
        }
        this.o = i2;
        b();
        requestLayout();
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstaDotPageIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f33002f = new Paint(1);
        this.f33003g = new Paint(1);
        this.f33009m = new ArrayList();
        this.o = 6;
        d(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstaDotPageIndicator(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f33002f = new Paint(1);
        this.f33003g = new Paint(1);
        this.f33009m = new ArrayList();
        this.o = 6;
        d(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstaDotPageIndicator(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        context.getClass();
        this.f33002f = new Paint(1);
        this.f33003g = new Paint(1);
        this.f33009m = new ArrayList();
        this.o = 6;
        d(context, attributeSet);
    }
}
