package com.google.android.material.datepicker;

import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f22113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SingleDateSelector f22114h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(SingleDateSelector singleDateSelector, String str, SimpleDateFormat simpleDateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, q qVar) {
        super(str, simpleDateFormat, textInputLayout, calendarConstraints);
        this.f22114h = singleDateSelector;
        this.f22113g = qVar;
    }

    @Override // com.google.android.material.datepicker.i
    public final void a() {
        this.f22113g.a();
    }

    @Override // com.google.android.material.datepicker.i
    public final void b(Long l2) {
        SingleDateSelector singleDateSelector = this.f22114h;
        if (l2 == null) {
            singleDateSelector.f22068a = null;
        } else {
            singleDateSelector.f22068a = l2;
        }
        this.f22113g.b(singleDateSelector.f22068a);
    }
}
