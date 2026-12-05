package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22507a;
    public final /* synthetic */ TextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f22508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f22509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f22510e;

    public p(q qVar, int i2, TextView textView, int i3, TextView textView2) {
        this.f22510e = qVar;
        this.f22507a = i2;
        this.b = textView;
        this.f22508c = i3;
        this.f22509d = textView2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AppCompatTextView appCompatTextView;
        int i2 = this.f22507a;
        q qVar = this.f22510e;
        qVar.f22517h = i2;
        qVar.f22515f = null;
        TextView textView = this.b;
        if (textView != null) {
            textView.setVisibility(4);
            if (this.f22508c == 1 && (appCompatTextView = qVar.f22521l) != null) {
                appCompatTextView.setText((CharSequence) null);
            }
        }
        TextView textView2 = this.f22509d;
        if (textView2 != null) {
            textView2.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            textView2.setAlpha(1.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        TextView textView = this.f22509d;
        if (textView != null) {
            textView.setVisibility(0);
        }
    }
}
