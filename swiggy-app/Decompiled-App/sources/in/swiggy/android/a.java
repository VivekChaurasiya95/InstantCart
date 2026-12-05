package in.swiggy.android;

import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.dls.im.componentkit.croutons.cart.gifting.GiftingCartCrouton;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29257a;

    public /* synthetic */ a(int i2) {
        this.f29257a = i2;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f29257a) {
            case 0:
                view.getClass();
                com.facebook.appevents.internal.e.F(view.getContext(), view.getWindowToken());
                return false;
            case 1:
                int i2 = in.swiggy.android.blpathways.tutorial.g.p;
                return true;
            case 2:
                int action = motionEvent.getAction();
                if (action == 0) {
                    view.animate().scaleX(0.93f).scaleY(0.93f).setDuration(80L).setInterpolator(new LinearInterpolator()).start();
                } else if (action == 1 || action == 3) {
                    view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(new OvershootInterpolator(1.2f)).start();
                }
                return false;
            case 3:
                if (motionEvent.getAction() == 0) {
                    Object tag = view.getTag(in.swiggy.android.commonsui.ui.j.scale_animator_applied_tag);
                    Boolean bool = Boolean.TRUE;
                    if (!Intrinsics.e(tag, bool)) {
                        view.setTag(in.swiggy.android.commonsui.ui.j.scale_animator_applied_tag, bool);
                        view.setStateListAnimator(AnimatorInflater.loadStateListAnimator(view.getContext(), in.swiggy.android.dls.e.scale_down_on_press));
                        view.setOnTouchListener(null);
                    }
                }
                return false;
            case 6:
                int i3 = DiscoveryFragment.v2;
            case 4:
            case 5:
                return true;
            case 7:
                view.getClass();
                com.facebook.appevents.internal.e.F(view.getContext(), view.getWindowToken());
                return false;
            case 8:
                in.swiggy.android.commonapp.navigator.e eVar = SplitPageOverlayFragment.W1;
                return true;
            case 10:
                view.getClass();
                com.facebook.appevents.internal.e.F(view.getContext(), view.getWindowToken());
            case 9:
                return false;
            case 11:
                view.getClass();
                com.facebook.appevents.internal.e.F(view.getContext(), view.getWindowToken());
                return false;
            case 12:
                if (motionEvent.getAction() == 0) {
                    Object tag2 = view.getTag(in.swiggy.android.widget_instamart_item.e.scale_animator_applied);
                    Boolean bool2 = Boolean.TRUE;
                    if (!Intrinsics.e(tag2, bool2)) {
                        view.setTag(in.swiggy.android.widget_instamart_item.e.scale_animator_applied, bool2);
                        view.setStateListAnimator(AnimatorInflater.loadStateListAnimator(view.getContext(), in.swiggy.android.dls.e.scale_down_on_press));
                        view.setOnTouchListener(null);
                    }
                }
                return false;
            case 13:
                view.getClass();
                com.facebook.appevents.internal.e.F(view.getContext(), view.getWindowToken());
                return false;
            default:
                int i4 = GiftingCartCrouton.f83533f;
                int action2 = motionEvent.getAction();
                if (action2 == 0) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 0.95f);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 0.95f);
                    objectAnimatorOfFloat.setDuration(150L);
                    objectAnimatorOfFloat2.setDuration(150L);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
                    animatorSet.start();
                } else if (action2 == 1) {
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "scaleX", 1.0f);
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f);
                    objectAnimatorOfFloat3.setDuration(150L);
                    objectAnimatorOfFloat4.setDuration(150L);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.play(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4);
                    animatorSet2.addListener(new in.swiggy.android.apputils.animation.a(view, 9));
                    animatorSet2.start();
                }
                return true;
        }
    }
}
