package in.swiggy.dls.im.componentkit.croutons.cart;

import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
public final class MultiSegmentProgressBar extends LinearLayout {
    public static final /* synthetic */ int u = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f83468a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f83469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f83470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f83471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f83472f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f83473g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f83474h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f83475i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f83476j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f83477k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f83478l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f83479m;
    public int n;
    public final ArrayList o;
    public float p;
    public ValueAnimator q;
    public final int r;
    public final int s;
    public final LayoutTransition t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiSegmentProgressBar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.b = -1;
        this.f83470d = -1;
        this.f83471e = true;
        this.f83474h = -1;
        this.f83478l = -1;
        this.f83479m = -1;
        this.n = -1;
        this.o = new ArrayList();
        this.r = (int) getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp);
        this.s = (int) getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_15dp);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        layoutTransition.enableTransitionType(2);
        layoutTransition.enableTransitionType(3);
        this.t = layoutTransition;
        setOrientation(0);
        setGravity(16);
        setLayoutTransition(layoutTransition);
    }

    public final void a() {
        for (e eVar : this.o) {
            int i2 = this.f83477k;
            int i3 = this.f83478l;
            int i4 = this.f83479m;
            int i5 = this.n;
            eVar.getClass();
            eVar.f83501c = i3;
            eVar.f83502d = i4;
            eVar.f83503e = i5;
            eVar.f83506h.setColor(i2);
            eVar.f83508j.setColor(eVar.f83503e);
            eVar.f83509k.setColor(eVar.f83502d);
            eVar.s = null;
            eVar.t = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            eVar.invalidate();
        }
    }

    public final void b(float f2, boolean z) {
        float fC = kotlin.ranges.r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        this.f83469c = fC;
        ValueAnimator valueAnimator = this.q;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z) {
            float f3 = this.p;
            if (f3 != fC) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f3, fC);
                valueAnimatorOfFloat.setDuration(300L);
                valueAnimatorOfFloat.addUpdateListener(new in.swiggy.android.widget.instamart.item.component.carousel.b(this, 13));
                valueAnimatorOfFloat.start();
                this.q = valueAnimatorOfFloat;
                return;
            }
        }
        this.p = fC;
        d();
    }

    public final void c(int i2, float f2, float f3, int i3) {
        int iMax = Math.max(i2, 1);
        this.f83468a = iMax;
        this.b = kotlin.ranges.r.d(i3, -1, iMax - 1);
        this.f83473g = iMax;
        this.f83474h = i3;
        this.f83475i = f2;
        this.f83476j = f3;
        int i4 = this.f83468a;
        float f4 = ((i4 - 1) * f3) + f2;
        float f5 = f4 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? f2 / f4 : 1.0f / i4;
        float f6 = f4 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? f3 / f4 : 1.0f / i4;
        ArrayList arrayList = this.o;
        int size = arrayList.size();
        int i5 = this.f83468a;
        int i6 = this.r;
        if (size != i5) {
            int size2 = arrayList.size();
            int i7 = this.f83468a;
            if (i7 > size2) {
                while (size2 < i7) {
                    float f7 = size2 == this.b ? f5 : f6;
                    Context context = getContext();
                    context.getClass();
                    e eVar = new e(context);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, this.s, f7);
                    if (size2 < this.f83468a - 1) {
                        layoutParams.setMarginEnd(i6);
                    }
                    eVar.setLayoutParams(layoutParams);
                    arrayList.add(eVar);
                    addView(eVar);
                    size2++;
                }
            } else {
                while (arrayList.size() > this.f83468a) {
                    removeView((e) arrayList.remove(arrayList.size() - 1));
                }
            }
            a();
        }
        int i8 = 0;
        for (Object obj : arrayList) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            e eVar2 = (e) obj;
            float f8 = i8 == this.b ? f5 : f6;
            ViewGroup.LayoutParams layoutParams2 = eVar2.getLayoutParams();
            LinearLayout.LayoutParams layoutParams3 = layoutParams2 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams2 : null;
            if (layoutParams3 != null && layoutParams3.weight != f8) {
                layoutParams3.weight = f8;
                eVar2.setLayoutParams(layoutParams3);
            }
            if (layoutParams3 != null) {
                int i10 = i8 < this.f83468a - 1 ? i6 : 0;
                if (layoutParams3.getMarginEnd() != i10) {
                    layoutParams3.setMarginEnd(i10);
                    eVar2.setLayoutParams(layoutParams3);
                }
            }
            i8 = i9;
        }
        d();
        e();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0038  */
    public final void d() {
        boolean z;
        int i2;
        ArrayList arrayList = this.o;
        boolean z2 = !arrayList.isEmpty() && this.f83470d >= this.f83468a;
        if (this.f83472f || z2) {
            z = false;
        } else {
            float f2 = this.f83469c;
            if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f2 >= 1.0f || (i2 = this.b) < 0 || i2 >= arrayList.size() || this.b < this.f83470d) {
                z = false;
            } else {
                z = true;
            }
        }
        int i3 = 0;
        for (Object obj : arrayList) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            e eVar = (e) obj;
            boolean z3 = i3 == this.b;
            boolean z4 = i3 < this.f83470d || (z3 && this.p >= 1.0f);
            eVar.setCompleted(z4);
            if (!z3 || z4) {
                eVar.setProgressValue(z4 ? 1.0f : 0.0f);
                eVar.setShowMarker(false);
                eVar.setShimmerEnabled(false);
            } else {
                eVar.setProgressValue(this.p);
                float f3 = this.p;
                eVar.setShowMarker(f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f3 < 1.0f);
                eVar.setShimmerEnabled(z);
            }
            i3 = i4;
        }
    }

    public final void e() {
        boolean z = this.f83471e;
        ArrayList arrayList = this.o;
        if (z) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((e) it.next()).setVisibility(0);
            }
            return;
        }
        int i2 = 0;
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            ((e) obj).setVisibility(i2 == this.b ? 0 : 8);
            i2 = i3;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.q;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.q = null;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        int i6 = this.f83473g;
        if (i6 > 0) {
            c(i6, this.f83475i, this.f83476j, this.f83474h);
        }
    }

    public final void setCompletedSegmentCount(int i2) {
        this.f83470d = kotlin.ranges.r.d(i2, 0, this.f83468a);
        d();
    }

    public final void setExpanded(boolean z) {
        if (this.f83471e != z) {
            this.f83471e = z;
            e();
        }
    }

    public final void setLowEndDevice(boolean z) {
        this.f83472f = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiSegmentProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiSegmentProgressBar(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ MultiSegmentProgressBar(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
