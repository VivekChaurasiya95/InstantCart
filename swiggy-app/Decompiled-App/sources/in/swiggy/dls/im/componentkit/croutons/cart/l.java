package in.swiggy.dls.im.componentkit.croutons.cart;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.DisplayMetrics;
import android.util.Property;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.view.animation.PathInterpolator;
import androidx.appcompat.widget.LinearLayoutCompat;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InstamartCartCroutonV2 f83560a;
    public final DecelerateInterpolator b = new DecelerateInterpolator();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OvershootInterpolator f83561c = new OvershootInterpolator();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PathInterpolator f83562d = new PathInterpolator(0.5f, 1.0f, 0.89f, 1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f83563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f83564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f83565g;

    public l(InstamartCartCroutonV2 instamartCartCroutonV2) {
        this.f83560a = instamartCartCroutonV2;
        final int i2 = 0;
        this.f83563e = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.dls.im.componentkit.croutons.cart.j
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float dimension;
                int i3 = i2;
                l lVar = this.b;
                switch (i3) {
                    case 0:
                        dimension = lVar.f83560a.getContext().getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_75dp) * (-1.0f);
                        break;
                    case 1:
                        dimension = lVar.f83560a.getContext().getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
                        break;
                    default:
                        dimension = lVar.f83560a.getContext().getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp);
                        break;
                }
                return Float.valueOf(dimension);
            }
        });
        final int i3 = 1;
        this.f83564f = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.dls.im.componentkit.croutons.cart.j
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float dimension;
                int i4 = i3;
                l lVar = this.b;
                switch (i4) {
                    case 0:
                        dimension = lVar.f83560a.getContext().getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_75dp) * (-1.0f);
                        break;
                    case 1:
                        dimension = lVar.f83560a.getContext().getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
                        break;
                    default:
                        dimension = lVar.f83560a.getContext().getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp);
                        break;
                }
                return Float.valueOf(dimension);
            }
        });
        final int i4 = 2;
        this.f83565g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.dls.im.componentkit.croutons.cart.j
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float dimension;
                int i5 = i4;
                l lVar = this.b;
                switch (i5) {
                    case 0:
                        dimension = lVar.f83560a.getContext().getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_75dp) * (-1.0f);
                        break;
                    case 1:
                        dimension = lVar.f83560a.getContext().getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
                        break;
                    default:
                        dimension = lVar.f83560a.getContext().getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp);
                        break;
                }
                return Float.valueOf(dimension);
            }
        });
    }

    public static AnimatorSet a(l lVar, View view, long j2, int i2) {
        boolean z = (i2 & 8) != 0;
        lVar.getClass();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (iArr[1] + view.getHeight()) * 1.0f);
        objectAnimatorOfFloat.setDuration(j2);
        objectAnimatorOfFloat.setInterpolator(lVar.b);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat);
        animatorSet.addListener(new com.google.android.material.transformation.c(view, z));
        return animatorSet;
    }

    public static AnimatorSet b(l lVar, View view, long j2) {
        lVar.getClass();
        int[] iArr = {0, displayMetrics.heightPixels};
        view.getLocationInWindow(iArr);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Object systemService = view.getContext().getSystemService("window");
        systemService.getClass();
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        float height = iArr[1] + view.getHeight();
        view.setTranslationY(height);
        view.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, height, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        objectAnimatorOfFloat.setDuration(j2);
        objectAnimatorOfFloat.setInterpolator(lVar.b);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat);
        animatorSet.addListener(new in.swiggy.android.food.utils.c(view, 10));
        return animatorSet;
    }

    public final ObjectAnimator c(long j2, InstamartCartCroutonAnimationHelper$TextContainerAnimationDirection instamartCartCroutonAnimationHelper$TextContainerAnimationDirection) {
        float f2;
        instamartCartCroutonAnimationHelper$TextContainerAnimationDirection.getClass();
        InstamartCartCroutonV2 instamartCartCroutonV2 = this.f83560a;
        LinearLayoutCompat linearLayoutCompat = instamartCartCroutonV2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().o;
        if (instamartCartCroutonAnimationHelper$TextContainerAnimationDirection == InstamartCartCroutonAnimationHelper$TextContainerAnimationDirection.NONE) {
            return null;
        }
        float translationX = linearLayoutCompat.getTranslationX();
        float dimension = instamartCartCroutonV2.getContext().getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp);
        int i2 = k.f83559a[instamartCartCroutonAnimationHelper$TextContainerAnimationDirection.ordinal()];
        if (i2 != 1) {
            f2 = i2 != 2 ? 0.0f : 1.0f;
        } else {
            f2 = -1.0f;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayoutCompat, (Property<LinearLayoutCompat, Float>) View.TRANSLATION_X, translationX, Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (dimension * f2) + translationX));
        objectAnimatorOfFloat.setDuration(j2);
        return objectAnimatorOfFloat;
    }

    public final void d(int i2, boolean z) {
        InstamartCartCroutonV2 instamartCartCroutonV2 = this.f83560a;
        LinearLayoutCompat linearLayoutCompat = instamartCartCroutonV2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().o;
        float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (z) {
            if (i2 == 0 || i2 == 1) {
                dimension = instamartCartCroutonV2.getContext().getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
            } else if (i2 == 2) {
                dimension = instamartCartCroutonV2.getContext().getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp);
            }
        }
        linearLayoutCompat.setTranslationX(dimension);
    }
}
