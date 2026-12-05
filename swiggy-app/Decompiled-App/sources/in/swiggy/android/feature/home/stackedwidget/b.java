package in.swiggy.android.feature.home.stackedwidget;

import android.animation.ValueAnimator;
import com.appsflyer.internal.k;
import in.swiggy.android.swiggylocation.animator.MarkerPositionAnimator;
import kotlin.Pair;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49077a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f49078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f49079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f49080e;

    public /* synthetic */ b(Object obj, Object obj2, float f2, float f3, int i2) {
        this.f49077a = i2;
        this.f49079d = obj;
        this.f49080e = obj2;
        this.b = f2;
        this.f49078c = f3;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f49077a;
        float f2 = this.f49078c;
        float f3 = this.b;
        Object obj = this.f49080e;
        Object obj2 = this.f49079d;
        switch (i2) {
            case 0:
                DineoutSlidingSelectorLayout dineoutSlidingSelectorLayout = (DineoutSlidingSelectorLayout) obj2;
                Pair pair = (Pair) obj;
                int i3 = DineoutSlidingSelectorLayout.t;
                float fFloatValue = ((Float) k.f(valueAnimator)).floatValue();
                Pair pairG = dineoutSlidingSelectorLayout.g(dineoutSlidingSelectorLayout.f49057d);
                if (pairG != null) {
                    pair = pairG;
                }
                dineoutSlidingSelectorLayout.e(((((Number) pair.f87263a).floatValue() - f3) * fFloatValue) + f3, ((((Number) pair.b).floatValue() - f2) * fFloatValue) + f2);
                break;
            default:
                valueAnimator.getClass();
                float animatedFraction = valueAnimator.getAnimatedFraction();
                ((MarkerPositionAnimator) obj).getClass();
                ((com.google.android.gms.maps.model.e) obj2).f(((f2 - f3) * animatedFraction) + f3);
                break;
        }
    }
}
