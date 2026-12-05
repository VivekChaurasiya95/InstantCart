package com.google.android.material.textfield;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f22491d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(TextInputLayout textInputLayout, int i2) {
        super(textInputLayout);
        this.f22491d = i2;
    }

    @Override // com.google.android.material.textfield.o
    public final void a() {
        int i2 = this.f22491d;
        TextInputLayout textInputLayout = this.f22505a;
        switch (i2) {
            case 0:
                textInputLayout.setEndIconOnClickListener(null);
                textInputLayout.setEndIconOnLongClickListener(null);
                break;
            default:
                textInputLayout.setEndIconOnClickListener(null);
                textInputLayout.setEndIconDrawable((Drawable) null);
                textInputLayout.setEndIconContentDescription((CharSequence) null);
                break;
        }
    }
}
