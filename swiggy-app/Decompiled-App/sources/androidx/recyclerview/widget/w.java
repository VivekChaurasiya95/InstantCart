package androidx.recyclerview.widget;

import android.animation.ValueAnimator;
import android.view.animation.Interpolator;
import android.widget.TextView;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.tabs.TabLayout;
import com.robinhood.ticker.TickerView;
import in.swiggy.android.commonsui.view.confetti.ConfettiView;
import in.swiggy.android.commonsui.view.plainshimmer.PlainShimmerLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11576a;
    public final Object b;

    public /* synthetic */ w(Object obj, int i2) {
        this.f11576a = i2;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f11576a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                x xVar = (x) obj;
                xVar.f11590c.setAlpha(iFloatValue);
                xVar.f11591d.setAlpha(iFloatValue);
                xVar.s.invalidate();
                break;
            case 1:
                ((com.google.android.material.shape.i) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                ((CollapsingToolbarLayout) obj).setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 3:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                com.google.android.material.shape.i iVar = ((BottomSheetBehavior) obj).f21941i;
                if (iVar != null) {
                    iVar.m(fFloatValue);
                }
                break;
            case 4:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                com.google.android.material.slider.c cVar = (com.google.android.material.slider.c) obj;
                for (com.google.android.material.tooltip.a aVar : cVar.f22395k) {
                    aVar.L = 1.2f;
                    aVar.J = fFloatValue2;
                    aVar.K = fFloatValue2;
                    aVar.M = com.google.android.material.animation.a.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 0.19f, 1.0f, fFloatValue2);
                    aVar.invalidateSelf();
                }
                WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                cVar.postInvalidateOnAnimation();
                break;
            case 5:
                ((TabLayout) obj).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                break;
            case 6:
                com.google.android.material.transition.platform.f fVar = (com.google.android.material.transition.platform.f) obj;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (fVar.I != animatedFraction) {
                    fVar.d(animatedFraction);
                }
                break;
            case 7:
                TickerView tickerView = (TickerView) obj;
                tickerView.f25398c.f0(valueAnimator.getAnimatedFraction());
                tickerView.a();
                tickerView.invalidate();
                break;
            case 8:
                ((com.wibmo.threeds2.sdk.ui.m) obj).f27264h.setProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 9:
                long currentPlayTime = valueAnimator.getCurrentPlayTime();
                in.swiggy.android.commonsui.view.confetti.b bVar = (in.swiggy.android.commonsui.view.confetti.b) obj;
                bVar.getClass();
                ConfettiView confettiView = bVar.f32772e;
                ArrayList arrayList = bVar.f32774g;
                long j2 = 0;
                if (currentPlayTime < 0) {
                    long j3 = bVar.f32776i;
                    if (j3 == 0) {
                        bVar.f32776i = currentPlayTime;
                    } else {
                        int iNextFloat = (int) (bVar.f32769a.nextFloat() * bVar.f32778k * (currentPlayTime - j3));
                        if (iNextFloat > 0) {
                            bVar.f32776i = (long) ((bVar.f32779l * iNextFloat) + bVar.f32776i);
                            bVar.a(iNextFloat, currentPlayTime);
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        in.swiggy.android.commonsui.view.confetti.a aVar2 = (in.swiggy.android.commonsui.view.confetti.a) it.next();
                        long j4 = aVar2.f32760e;
                        float[] fArr = aVar2.f32758c;
                        if (j4 == -1) {
                            aVar2.f32760e = currentPlayTime;
                        }
                        long j5 = currentPlayTime - aVar2.f32760e;
                        boolean z = j5 >= j2;
                        aVar2.z = z;
                        if (z && !aVar2.A) {
                            in.swiggy.android.commonsui.view.confetti.a.b(fArr, j5, aVar2.f32761f, aVar2.f32763h, aVar2.f32765j, aVar2.f32767l, null);
                            aVar2.v = fArr[0];
                            float f2 = fArr[1];
                            in.swiggy.android.commonsui.view.confetti.a.b(fArr, j5, aVar2.f32762g, aVar2.f32764i, aVar2.f32766k, aVar2.f32768m, null);
                            aVar2.w = fArr[0];
                            float f3 = fArr[1];
                            in.swiggy.android.commonsui.view.confetti.a.b(fArr, j5, aVar2.n, aVar2.o, aVar2.p, aVar2.r, aVar2.q);
                            aVar2.x = fArr[0];
                            float f4 = fArr[1];
                            Interpolator interpolator = aVar2.t;
                            if (interpolator != null) {
                                aVar2.y = (int) (interpolator.getInterpolation(j5 / aVar2.u) * 255.0f);
                            } else {
                                aVar2.y = 255;
                            }
                            aVar2.A = !aVar2.B && ((float) j5) >= aVar2.u;
                            Math.min(1.0f, j5 / aVar2.u);
                        }
                        if (aVar2.A) {
                            it.remove();
                            bVar.f32773f.add(aVar2);
                        }
                        j2 = 0;
                    } else if (arrayList.size() != 0 || currentPlayTime < 0) {
                        confettiView.invalidate();
                    } else {
                        ValueAnimator valueAnimator2 = bVar.f32775h;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        if (!confettiView.b) {
                            confettiView.b = true;
                            confettiView.getParent().requestLayout();
                        }
                    }
                    break;
                }
                break;
            case 10:
                ((PlainShimmerLayout) obj).postInvalidate();
                break;
            case 11:
                in.swiggy.android.commonsui.view.shimmer.b bVar2 = (in.swiggy.android.commonsui.view.shimmer.b) ((WeakReference) obj).get();
                if (bVar2 == null) {
                    valueAnimator.cancel();
                } else {
                    bVar2.postInvalidate();
                }
                break;
            case 12:
                valueAnimator.getClass();
                Object animatedValue = valueAnimator.getAnimatedValue();
                Float f5 = animatedValue instanceof Float ? (Float) animatedValue : null;
                if (f5 != null) {
                    ((in.swiggy.android.mndutils.litemode.e) obj).T3(f5.floatValue());
                }
                break;
            default:
                TextView textView = (TextView) obj;
                textView.setTranslationY(((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue());
                textView.setAlpha(valueAnimator.getAnimatedFraction());
                break;
        }
    }
}
