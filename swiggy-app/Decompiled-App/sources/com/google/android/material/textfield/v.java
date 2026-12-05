package com.google.android.material.textfield;

/* JADX INFO: loaded from: classes4.dex */
public final class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22531a;
    public final /* synthetic */ TextInputLayout b;

    public /* synthetic */ v(TextInputLayout textInputLayout, int i2) {
        this.f22531a = i2;
        this.b = textInputLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f22531a;
        TextInputLayout textInputLayout = this.b;
        switch (i2) {
            case 0:
                textInputLayout.editText.requestLayout();
                break;
            default:
                textInputLayout.endIconView.performClick();
                textInputLayout.endIconView.jumpDrawablesToCurrentState();
                break;
        }
    }
}
