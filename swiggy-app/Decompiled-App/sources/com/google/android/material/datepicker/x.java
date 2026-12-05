package com.google.android.material.datepicker;

import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f22108g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f22109h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f22110i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ q f22111j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ RangeDateSelector f22112k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(RangeDateSelector rangeDateSelector, String str, SimpleDateFormat simpleDateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, q qVar, int i2) {
        super(str, simpleDateFormat, textInputLayout, calendarConstraints);
        this.f22108g = i2;
        this.f22112k = rangeDateSelector;
        this.f22109h = textInputLayout2;
        this.f22110i = textInputLayout3;
        this.f22111j = qVar;
    }

    @Override // com.google.android.material.datepicker.i
    public final void a() {
        int i2 = this.f22108g;
        q qVar = this.f22111j;
        TextInputLayout textInputLayout = this.f22110i;
        TextInputLayout textInputLayout2 = this.f22109h;
        RangeDateSelector rangeDateSelector = this.f22112k;
        switch (i2) {
            case 0:
                rangeDateSelector.f22066d = null;
                RangeDateSelector.a(rangeDateSelector, textInputLayout2, textInputLayout, qVar);
                break;
            default:
                rangeDateSelector.f22067e = null;
                RangeDateSelector.a(rangeDateSelector, textInputLayout2, textInputLayout, qVar);
                break;
        }
    }

    @Override // com.google.android.material.datepicker.i
    public final void b(Long l2) {
        int i2 = this.f22108g;
        q qVar = this.f22111j;
        TextInputLayout textInputLayout = this.f22110i;
        TextInputLayout textInputLayout2 = this.f22109h;
        RangeDateSelector rangeDateSelector = this.f22112k;
        switch (i2) {
            case 0:
                rangeDateSelector.f22066d = l2;
                RangeDateSelector.a(rangeDateSelector, textInputLayout2, textInputLayout, qVar);
                break;
            default:
                rangeDateSelector.f22067e = l2;
                RangeDateSelector.a(rangeDateSelector, textInputLayout2, textInputLayout, qVar);
                break;
        }
    }
}
