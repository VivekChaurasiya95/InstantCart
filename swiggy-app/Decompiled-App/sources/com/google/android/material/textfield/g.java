package com.google.android.material.textfield;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f22485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f22486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f22487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f22488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AnimatorSet f22489h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ValueAnimator f22490i;

    public g(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f22485d = new u(this, 1);
        int i2 = 0;
        this.f22486e = new a(this, i2);
        this.f22487f = new b(this, i2);
        this.f22488g = new c(this, i2);
    }

    @Override // com.google.android.material.textfield.o
    public final void a() {
        Drawable drawableQ = com.bumptech.glide.e.q(this.b, com.google.android.material.e.mtrl_ic_cancel);
        TextInputLayout textInputLayout = this.f22505a;
        textInputLayout.setEndIconDrawable(drawableQ);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(com.google.android.material.j.clear_text_end_icon_content_description));
        int i2 = 0;
        textInputLayout.setEndIconOnClickListener(new d(this, i2));
        textInputLayout.addOnEditTextAttachedListener(this.f22487f);
        textInputLayout.addOnEndIconChangedListener(this.f22488g);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.animation.a.f21830d);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new f(this, 1));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        LinearInterpolator linearInterpolator = com.google.android.material.animation.a.f21828a;
        valueAnimatorOfFloat2.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat2.setDuration(100L);
        valueAnimatorOfFloat2.addUpdateListener(new f(this, 0));
        AnimatorSet animatorSet = new AnimatorSet();
        this.f22489h = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.f22489h.addListener(new e(this, i2));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        valueAnimatorOfFloat3.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat3.setDuration(100L);
        valueAnimatorOfFloat3.addUpdateListener(new f(this, 0));
        this.f22490i = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new e(this, 1));
    }

    @Override // com.google.android.material.textfield.o
    public final void c(boolean z) {
        if (this.f22505a.getSuffixText() == null) {
            return;
        }
        d(z);
    }

    public final void d(boolean z) {
        boolean z2 = this.f22505a.isEndIconVisible() == z;
        if (z && !this.f22489h.isRunning()) {
            this.f22490i.cancel();
            this.f22489h.start();
            if (z2) {
                this.f22489h.end();
                return;
            }
            return;
        }
        if (z) {
            return;
        }
        this.f22489h.cancel();
        this.f22490i.start();
        if (z2) {
            this.f22490i.end();
        }
    }
}
