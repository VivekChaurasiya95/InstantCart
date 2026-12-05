package in.swiggy.android.instamart_widgets_kit.bindingadapters;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.pager.h0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f54975a;
    public final /* synthetic */ RecyclerView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewGroup.LayoutParams f54976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f54977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f54978e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f54979f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LayoutTransition f54980g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f54981h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h0 f54982i;

    public c(Ref$BooleanRef ref$BooleanRef, RecyclerView recyclerView, ViewGroup.LayoutParams layoutParams, View view, ArrayList arrayList, ViewGroup viewGroup, LayoutTransition layoutTransition, int i2, h0 h0Var) {
        this.f54975a = ref$BooleanRef;
        this.b = recyclerView;
        this.f54976c = layoutParams;
        this.f54977d = view;
        this.f54978e = arrayList;
        this.f54979f = viewGroup;
        this.f54980g = layoutTransition;
        this.f54981h = i2;
        this.f54982i = h0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.getClass();
        this.f54975a.f87424a = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        int i2 = in.swiggy.android.instamart_widgets_kit.c.cross_sell_reveal_animator;
        RecyclerView recyclerView = this.b;
        if (recyclerView.getTag(i2) == animator) {
            recyclerView.setTag(in.swiggy.android.instamart_widgets_kit.c.cross_sell_reveal_animator, null);
        }
        this.f54976c.height = -2;
        View view = this.f54977d;
        if (view.isAttachedToWindow()) {
            view.requestLayout();
        }
        Iterator it = this.f54978e.iterator();
        while (it.hasNext()) {
            ((RecyclerView) it.next()).getLayoutParams().height = -2;
        }
        ViewGroup viewGroup = this.f54979f;
        if (viewGroup != null) {
            viewGroup.setLayoutTransition(this.f54980g);
        }
        if (this.f54975a.f87424a && f.a(recyclerView, this.f54981h)) {
            this.f54982i.invoke();
        }
    }
}
