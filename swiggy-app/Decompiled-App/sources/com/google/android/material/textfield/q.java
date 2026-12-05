package com.google.android.material.textfield;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.x0;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22511a;
    public final TextInputLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayout f22512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FrameLayout f22514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AnimatorSet f22515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f22516g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f22517h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f22518i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f22519j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f22520k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AppCompatTextView f22521l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f22522m;
    public int n;
    public ColorStateList o;
    public CharSequence p;
    public boolean q;
    public AppCompatTextView r;
    public int s;
    public ColorStateList t;
    public Typeface u;

    public q(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f22511a = context;
        this.b = textInputLayout;
        this.f22516g = context.getResources().getDimensionPixelSize(com.google.android.material.d.design_textinput_caption_translate_y);
    }

    public final void a(TextView textView, int i2) {
        if (this.f22512c == null && this.f22514e == null) {
            Context context = this.f22511a;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f22512c = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f22512c;
            TextInputLayout textInputLayout = this.b;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f22514e = new FrameLayout(context);
            this.f22512c.addView(this.f22514e, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i2 == 0 || i2 == 1) {
            this.f22514e.setVisibility(0);
            this.f22514e.addView(textView);
        } else {
            this.f22512c.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f22512c.setVisibility(0);
        this.f22513d++;
    }

    public final void b() {
        if (this.f22512c != null) {
            TextInputLayout textInputLayout = this.b;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f22511a;
                boolean zD = com.bumptech.glide.e.D(context);
                LinearLayout linearLayout = this.f22512c;
                int i2 = com.google.android.material.d.material_helper_text_font_1_3_padding_horizontal;
                WeakHashMap weakHashMap = x0.f10008a;
                int paddingStart = editText.getPaddingStart();
                if (zD) {
                    paddingStart = context.getResources().getDimensionPixelSize(i2);
                }
                int i3 = com.google.android.material.d.material_helper_text_font_1_3_padding_top;
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(com.google.android.material.d.material_helper_text_default_padding_top);
                if (zD) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(i3);
                }
                int i4 = com.google.android.material.d.material_helper_text_font_1_3_padding_horizontal;
                int paddingEnd = editText.getPaddingEnd();
                if (zD) {
                    paddingEnd = context.getResources().getDimensionPixelSize(i4);
                }
                linearLayout.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, 0);
            }
        }
    }

    public final void c() {
        AnimatorSet animatorSet = this.f22515f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final void d(ArrayList arrayList, boolean z, AppCompatTextView appCompatTextView, int i2, int i3, int i4) {
        if (appCompatTextView == null || !z) {
            return;
        }
        if (i2 == i4 || i2 == i3) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(appCompatTextView, (Property<AppCompatTextView, Float>) View.ALPHA, i4 == i2 ? 1.0f : 0.0f);
            objectAnimatorOfFloat.setDuration(167L);
            objectAnimatorOfFloat.setInterpolator(com.google.android.material.animation.a.f21828a);
            arrayList.add(objectAnimatorOfFloat);
            if (i4 == i2) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(appCompatTextView, (Property<AppCompatTextView, Float>) View.TRANSLATION_Y, -this.f22516g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                objectAnimatorOfFloat2.setDuration(217L);
                objectAnimatorOfFloat2.setInterpolator(com.google.android.material.animation.a.f21830d);
                arrayList.add(objectAnimatorOfFloat2);
            }
        }
    }

    public final boolean e() {
        return (this.f22518i != 1 || this.f22521l == null || TextUtils.isEmpty(this.f22519j)) ? false : true;
    }

    public final TextView f(int i2) {
        if (i2 == 1) {
            return this.f22521l;
        }
        if (i2 != 2) {
            return null;
        }
        return this.r;
    }

    public final void g() {
        this.f22519j = null;
        c();
        if (this.f22517h == 1) {
            if (!this.q || TextUtils.isEmpty(this.p)) {
                this.f22518i = 0;
            } else {
                this.f22518i = 2;
            }
        }
        j(this.f22517h, this.f22518i, i(this.f22521l, null));
    }

    public final void h(TextView textView, int i2) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f22512c;
        if (linearLayout == null) {
            return;
        }
        if ((i2 == 0 || i2 == 1) && (frameLayout = this.f22514e) != null) {
            frameLayout.removeView(textView);
        } else {
            linearLayout.removeView(textView);
        }
        int i3 = this.f22513d - 1;
        this.f22513d = i3;
        LinearLayout linearLayout2 = this.f22512c;
        if (i3 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    public final boolean i(AppCompatTextView appCompatTextView, CharSequence charSequence) {
        WeakHashMap weakHashMap = x0.f10008a;
        TextInputLayout textInputLayout = this.b;
        if (textInputLayout.isLaidOut() && textInputLayout.isEnabled()) {
            return (this.f22518i == this.f22517h && appCompatTextView != null && TextUtils.equals(appCompatTextView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    public final void j(int i2, int i3, boolean z) {
        q qVar;
        TextView textViewF;
        TextView textViewF2;
        if (i2 == i3) {
            return;
        }
        if (z) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f22515f = animatorSet;
            ArrayList arrayList = new ArrayList();
            qVar = this;
            qVar.d(arrayList, this.q, this.r, 2, i2, i3);
            qVar.d(arrayList, qVar.f22520k, qVar.f22521l, 1, i2, i3);
            com.facebook.appevents.iap.t.K(animatorSet, arrayList);
            animatorSet.addListener(new p(qVar, i3, qVar.f(i2), i2, qVar.f(i3)));
            animatorSet.start();
        } else {
            qVar = this;
            if (i2 != i3) {
                if (i3 != 0 && (textViewF2 = qVar.f(i3)) != null) {
                    textViewF2.setVisibility(0);
                    textViewF2.setAlpha(1.0f);
                }
                if (i2 != 0 && (textViewF = qVar.f(i2)) != null) {
                    textViewF.setVisibility(4);
                    if (i2 == 1) {
                        textViewF.setText((CharSequence) null);
                    }
                }
                qVar.f22517h = i3;
            }
        }
        TextInputLayout textInputLayout = qVar.b;
        textInputLayout.updateEditTextBackground();
        textInputLayout.updateLabelState(z);
        textInputLayout.updateTextInputBoxState();
    }
}
