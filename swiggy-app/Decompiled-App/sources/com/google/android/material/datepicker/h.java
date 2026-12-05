package com.google.android.material.datepicker;

import android.content.Context;
import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f22078a;
    public final /* synthetic */ i b;

    public h(i iVar, String str) {
        this.b = iVar;
        this.f22078a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar = this.b;
        TextInputLayout textInputLayout = iVar.f22079a;
        SimpleDateFormat simpleDateFormat = iVar.b;
        Context context = textInputLayout.getContext();
        textInputLayout.setError(com.airbnb.lottie.compose.a.n(context.getString(com.google.android.material.j.mtrl_picker_invalid_format), "\n", String.format(context.getString(com.google.android.material.j.mtrl_picker_invalid_format_use), this.f22078a), "\n", String.format(context.getString(com.google.android.material.j.mtrl_picker_invalid_format_example), simpleDateFormat.format(new Date(b0.e().getTimeInMillis())))));
        iVar.a();
    }
}
