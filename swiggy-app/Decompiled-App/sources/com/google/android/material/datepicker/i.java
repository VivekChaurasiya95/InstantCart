package com.google.android.material.datepicker;

import android.text.TextUtils;
import com.google.android.material.textfield.TextInputLayout;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i extends com.google.android.material.internal.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f22079a;
    public final SimpleDateFormat b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CalendarConstraints f22080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f22081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f22082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.gms.measurement.internal.u f22083f;

    public i(String str, SimpleDateFormat simpleDateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints) {
        this.b = simpleDateFormat;
        this.f22079a = textInputLayout;
        this.f22080c = calendarConstraints;
        this.f22081d = textInputLayout.getContext().getString(com.google.android.material.j.mtrl_picker_out_of_range);
        this.f22082e = new h(this, str);
    }

    public abstract void a();

    public abstract void b(Long l2);

    @Override // com.google.android.material.internal.j, android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        CalendarConstraints calendarConstraints = this.f22080c;
        TextInputLayout textInputLayout = this.f22079a;
        h hVar = this.f22082e;
        textInputLayout.removeCallbacks(hVar);
        textInputLayout.removeCallbacks(this.f22083f);
        textInputLayout.setError(null);
        b(null);
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        try {
            Date date = this.b.parse(charSequence.toString());
            textInputLayout.setError(null);
            long time = date.getTime();
            if (calendarConstraints.f22048c.W(time) && calendarConstraints.f22047a.f(1) <= time) {
                Month month = calendarConstraints.b;
                if (time <= month.f(month.f22061e)) {
                    b(Long.valueOf(date.getTime()));
                    return;
                }
            }
            com.google.android.gms.measurement.internal.u uVar = new com.google.android.gms.measurement.internal.u(this, time, 2);
            this.f22083f = uVar;
            textInputLayout.postDelayed(uVar, 1000L);
        } catch (ParseException unused) {
            textInputLayout.postDelayed(hVar, 1000L);
        }
    }
}
