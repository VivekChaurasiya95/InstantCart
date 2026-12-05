package in.swiggy.dls.im.componentkit.croutons.cart;

import android.animation.ObjectAnimator;
import android.graphics.Color;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class q {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f83575h = Color.parseColor("#52000000");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f83576i = Color.parseColor("#EBFFFFFF");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final List f83577j = kotlin.collections.a0.j("https://instamart-media-assets.swiggy.com/IM-PD-Assets/cart-crouton-2-0/free_del_unlocked.lottie", "https://instamart-media-assets.swiggy.com/IM-PD-Assets/cart-crouton-2-0/free_del_black.lottie", "https://instamart-media-assets.swiggy.com/IM-PD-Assets/cart-crouton-2-0/max_saver_unlocked.lottie");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InstamartCartCroutonV2 f83578a;
    public final in.swiggy.dls.im.componentkit.databinding.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f83579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f83580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f83581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObjectAnimator f83582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f83583g = LazyKt.lazy(new in.swiggy.android.widget.stackedDiscovery.utils.b(17));

    public q(InstamartCartCroutonV2 instamartCartCroutonV2) {
        this.f83578a = instamartCartCroutonV2;
        this.b = instamartCartCroutonV2.getBinding();
        this.f83579c = instamartCartCroutonV2.getContext().getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp);
        this.f83580d = instamartCartCroutonV2.getContext().getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
    }

    public final void a(FrameLayout frameLayout, String str, in.swiggy.android.dls.imageloading.d dVar) {
        frameLayout.getClass();
        if (this.f83578a.isAttachedToWindow() && dVar != null) {
            if (frameLayout.isLaidOut()) {
                View childAt = frameLayout.getChildAt(0);
                childAt.getClass();
                com.payu.crashlogger.e.M((ImageCard) childAt, String.valueOf(str), dVar);
            } else {
                if (!frameLayout.isLaidOut() || frameLayout.isLayoutRequested()) {
                    frameLayout.addOnLayoutChangeListener(new androidx.viewpager2.adapter.a(this, frameLayout, str, dVar));
                    return;
                }
                View childAt2 = frameLayout.getChildAt(0);
                childAt2.getClass();
                com.payu.crashlogger.e.M((ImageCard) childAt2, String.valueOf(str), dVar);
            }
        }
    }

    public final void b(boolean z) {
        ObjectAnimator objectAnimator = this.f83582f;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.f83582f = null;
        in.swiggy.dls.im.componentkit.databinding.c cVar = this.b;
        if (z) {
            cVar.f83626j.setVisibility(0);
            return;
        }
        DLSLottieAnimationView dLSLottieAnimationView = cVar.f83626j;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(dLSLottieAnimationView, (Property<DLSLottieAnimationView, Float>) View.ALPHA, dLSLottieAnimationView.getAlpha(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.addListener(new androidx.appcompat.widget.c(this, 25));
        this.f83582f = objectAnimatorOfFloat;
        objectAnimatorOfFloat.start();
    }

    public final void c(CharSequence charSequence) {
        DlsTextView dlsTextView = this.b.f83628l;
        CharSequence text = dlsTextView.getText();
        if (Intrinsics.e(text != null ? text.toString() : null, charSequence != null ? charSequence.toString() : null)) {
            return;
        }
        if (this.f83578a.isAttachedToWindow()) {
            dlsTextView.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(100L).withEndAction(new in.swiggy.android.splashrevamped.helper.e(29, dlsTextView, charSequence)).start();
        } else {
            dlsTextView.setText(charSequence);
        }
    }
}
