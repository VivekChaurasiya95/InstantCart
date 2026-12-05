package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import in.swiggy.android.food.pmm.h;
import in.swiggy.android.food.pmm.i;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22575a = 1;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f22577d;

    public b(boolean z, View view, View view2) {
        this.b = z;
        this.f22576c = view;
        this.f22577d = view2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f22575a) {
            case 1:
                animator.getClass();
                this.b = true;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f22575a;
        Object obj = this.f22577d;
        Object obj2 = this.f22576c;
        switch (i2) {
            case 0:
                View view = (View) obj;
                if (!this.b) {
                    ((View) obj2).setVisibility(4);
                    view.setAlpha(1.0f);
                    view.setVisibility(0);
                }
                break;
            case 1:
                animator.getClass();
                i iVar = (i) obj2;
                if (iVar.f51044k == animator) {
                    iVar.f51044k = null;
                }
                if (!this.b) {
                    iVar.b((h) obj);
                }
                break;
            default:
                animator.getClass();
                in.swiggy.dls.common_component_kit.util.viewAnimationHelper.a aVar = (in.swiggy.dls.common_component_kit.util.viewAnimationHelper.a) obj2;
                if (aVar.f79779f == animator) {
                    aVar.f79779f = null;
                    aVar.a(aVar.f79781h);
                    aVar.d(this.b);
                    ((in.swiggy.android.widget_item_textbanner.c) obj).invoke();
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f22575a) {
            case 0:
                View view = (View) this.f22577d;
                if (this.b) {
                    ((View) this.f22576c).setVisibility(0);
                    view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    view.setVisibility(4);
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public b(in.swiggy.dls.common_component_kit.util.viewAnimationHelper.a aVar, boolean z, in.swiggy.android.widget_item_textbanner.c cVar) {
        this.f22576c = aVar;
        this.b = z;
        this.f22577d = cVar;
    }

    public b(i iVar, h hVar) {
        this.f22576c = iVar;
        this.f22577d = hVar;
    }
}
