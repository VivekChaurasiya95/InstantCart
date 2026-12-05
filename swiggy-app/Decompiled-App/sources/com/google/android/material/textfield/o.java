package com.google.android.material.textfield;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: classes4.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f22505a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CheckableImageButton f22506c;

    public o(TextInputLayout textInputLayout) {
        this.f22505a = textInputLayout;
        this.b = textInputLayout.getContext();
        this.f22506c = textInputLayout.getEndIconView();
    }

    public abstract void a();

    public boolean b(int i2) {
        return true;
    }

    public void c(boolean z) {
    }
}
