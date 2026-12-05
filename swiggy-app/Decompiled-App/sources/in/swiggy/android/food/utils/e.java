package in.swiggy.android.food.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51086a;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f51087c;

    public /* synthetic */ e(int i2, View view, Function1 function1) {
        this.f51086a = i2;
        this.b = function1;
        this.f51087c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f51086a;
        View view = this.f51087c;
        Function1 function1 = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                super.onAnimationEnd(animator);
                Boolean bool = Boolean.TRUE;
                function1.invoke(bool);
                view.setTag(in.swiggy.android.food.d.veg_mode_view, bool);
                break;
            default:
                super.onAnimationEnd(animator);
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
                view.setTag(in.swiggy.android.searchcommons.j.veg_mode_view, Boolean.TRUE);
                break;
        }
    }
}
