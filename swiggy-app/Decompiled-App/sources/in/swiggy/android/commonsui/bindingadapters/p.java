package in.swiggy.android.commonsui.bindingadapters;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32201a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f32202c;

    public p(ObjectAnimator objectAnimator, View view) {
        this.f32201a = 0;
        this.f32202c = objectAnimator;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i2 = this.f32201a;
        Object obj = this.f32202c;
        View view2 = this.b;
        switch (i2) {
            case 0:
                view.getClass();
                break;
            case 1:
                view.getClass();
                break;
            case 2:
                view2.removeOnAttachStateChangeListener(this);
                ((Function0) obj).invoke();
                break;
            case 3:
                view2.removeOnAttachStateChangeListener(this);
                ((in.swiggy.android.payment.utility.placeorder.e) obj).invoke();
                break;
            default:
                view.getClass();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int i2 = this.f32201a;
        Object obj = this.f32202c;
        View view2 = this.b;
        switch (i2) {
            case 0:
                view.getClass();
                ObjectAnimator objectAnimator = (ObjectAnimator) obj;
                if (objectAnimator != null) {
                    objectAnimator.setRepeatCount(0);
                    objectAnimator.end();
                    objectAnimator.cancel();
                    objectAnimator.removeAllListeners();
                    objectAnimator.removeAllUpdateListeners();
                }
                view2.removeOnAttachStateChangeListener(this);
                break;
            case 1:
                view.getClass();
                view2.removeOnAttachStateChangeListener(this);
                view2.setTag(in.swiggy.android.commonsui.ui.j.view_scope, null);
                ((in.swiggy.android.commonsui.view.util.a) obj).close();
                break;
            case 2:
            case 3:
                break;
            default:
                view.getClass();
                ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
                ViewTreeObserver viewTreeObserver2 = viewTreeObserver.isAlive() ? viewTreeObserver : null;
                if (viewTreeObserver2 != null) {
                    viewTreeObserver2.removeOnPreDrawListener((in.swiggy.dls.common_component_kit.util.viewAnimationHelper.c) obj);
                }
                view2.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    public /* synthetic */ p(int i2, View view, Object obj) {
        this.f32201a = i2;
        this.b = view;
        this.f32202c = obj;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
