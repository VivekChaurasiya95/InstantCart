package in.swiggy.android.food.pageviewmodels;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50937a = 1;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f50938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f50939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f50940e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f50941f;

    public /* synthetic */ i(int i2, int i3, int i4, int i5, in.swiggy.android.mvvm.services.i iVar) {
        this.b = i2;
        this.f50938c = i3;
        this.f50939d = i4;
        this.f50940e = i5;
        this.f50941f = iVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f50937a;
        Object obj = this.f50941f;
        int i3 = this.f50940e;
        int i4 = this.f50939d;
        int i5 = this.f50938c;
        int i6 = this.b;
        switch (i2) {
            case 0:
                y yVar = (y) obj;
                int iB = kotlin.math.c.b((i5 - i6) * ((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue()) + i6;
                yVar.f50974m.i(iB < 0 ? 0 : iB, 0, new d(yVar, 13));
                yVar.q4().e().d4(kotlin.ranges.r.d(i4 > 0 ? (int) ((((long) iB) * ((long) i3)) / ((long) i4)) : i3, 0, i3));
                break;
            default:
                float fFloatValue = ((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue();
                View view = ((in.swiggy.android.mvvm.services.i) obj).b;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.getClass();
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.width = (int) (((i5 - i6) * fFloatValue) + i6);
                marginLayoutParams.height = (int) (((i3 - i4) * fFloatValue) + i4);
                view.setLayoutParams(marginLayoutParams);
                break;
        }
    }

    public /* synthetic */ i(int i2, int i3, y yVar, int i4, int i5) {
        this.b = i2;
        this.f50938c = i3;
        this.f50941f = yVar;
        this.f50939d = i4;
        this.f50940e = i5;
    }
}
