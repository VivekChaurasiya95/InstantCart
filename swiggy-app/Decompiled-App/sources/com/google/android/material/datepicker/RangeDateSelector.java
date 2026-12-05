package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class RangeDateSelector implements DateSelector<androidx.core.util.b> {
    public static final Parcelable.Creator<RangeDateSelector> CREATOR = new r(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22064a;
    public Long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f22065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Long f22066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f22067e;

    public static void a(RangeDateSelector rangeDateSelector, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, q qVar) {
        Long l2 = rangeDateSelector.f22066d;
        if (l2 == null || rangeDateSelector.f22067e == null) {
            if (textInputLayout.getError() != null && rangeDateSelector.f22064a.contentEquals(textInputLayout.getError())) {
                textInputLayout.setError(null);
            }
            if (textInputLayout2.getError() != null && " ".contentEquals(textInputLayout2.getError())) {
                textInputLayout2.setError(null);
            }
            qVar.a();
            return;
        }
        if (l2.longValue() > rangeDateSelector.f22067e.longValue()) {
            textInputLayout.setError(rangeDateSelector.f22064a);
            textInputLayout2.setError(" ");
            qVar.a();
        } else {
            Long l3 = rangeDateSelector.f22066d;
            rangeDateSelector.b = l3;
            Long l4 = rangeDateSelector.f22067e;
            rangeDateSelector.f22065c = l4;
            qVar.b(new androidx.core.util.b(l3, l4));
        }
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final View P0(LayoutInflater layoutInflater, ViewGroup viewGroup, CalendarConstraints calendarConstraints, q qVar) {
        View viewInflate = layoutInflater.inflate(com.google.android.material.h.mtrl_picker_text_input_date_range, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(com.google.android.material.f.mtrl_picker_text_input_range_start);
        TextInputLayout textInputLayout2 = (TextInputLayout) viewInflate.findViewById(com.google.android.material.f.mtrl_picker_text_input_range_end);
        EditText editText = textInputLayout.getEditText();
        EditText editText2 = textInputLayout2.getEditText();
        if (com.google.android.play.core.splitinstall.o.J()) {
            editText.setInputType(17);
            editText2.setInputType(17);
        }
        this.f22064a = viewInflate.getResources().getString(com.google.android.material.j.mtrl_picker_invalid_range);
        SimpleDateFormat simpleDateFormatC = b0.c();
        Long l2 = this.b;
        if (l2 != null) {
            editText.setText(simpleDateFormatC.format(l2));
            this.f22066d = this.b;
        }
        Long l3 = this.f22065c;
        if (l3 != null) {
            editText2.setText(simpleDateFormatC.format(l3));
            this.f22067e = this.f22065c;
        }
        String strD = b0.d(viewInflate.getResources(), simpleDateFormatC);
        textInputLayout.setPlaceholderText(strD);
        textInputLayout2.setPlaceholderText(strD);
        editText.addTextChangedListener(new x(this, strD, simpleDateFormatC, textInputLayout, calendarConstraints, textInputLayout, textInputLayout2, qVar, 0));
        editText2.addTextChangedListener(new x(this, strD, simpleDateFormatC, textInputLayout2, calendarConstraints, textInputLayout, textInputLayout2, qVar, 1));
        editText.requestFocus();
        editText.post(new androidx.appcompat.app.y(editText, 29));
        return viewInflate;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final int V(Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return com.facebook.appevents.cloudbridge.c.U(context, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(com.google.android.material.d.mtrl_calendar_maximum_default_fullscreen_minor_axis) ? com.google.android.material.b.materialCalendarTheme : com.google.android.material.b.materialCalendarFullscreenTheme, MaterialDatePicker.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final boolean W0() {
        Long l2 = this.b;
        return (l2 == null || this.f22065c == null || l2.longValue() > this.f22065c.longValue()) ? false : true;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final ArrayList d1() {
        ArrayList arrayList = new ArrayList();
        Long l2 = this.b;
        if (l2 != null) {
            arrayList.add(l2);
        }
        Long l3 = this.f22065c;
        if (l3 != null) {
            arrayList.add(l3);
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final Object i1() {
        return new androidx.core.util.b(this.b, this.f22065c);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final String o0(Context context) {
        androidx.core.util.b bVar;
        Resources resources = context.getResources();
        Long l2 = this.b;
        if (l2 == null && this.f22065c == null) {
            return resources.getString(com.google.android.material.j.mtrl_picker_range_header_unselected);
        }
        Long l3 = this.f22065c;
        if (l3 == null) {
            return resources.getString(com.google.android.material.j.mtrl_picker_range_header_only_start_selected, in.swiggy.android.widget.griddishfirst.view.di.a.w(l2.longValue()));
        }
        if (l2 == null) {
            return resources.getString(com.google.android.material.j.mtrl_picker_range_header_only_end_selected, in.swiggy.android.widget.griddishfirst.view.di.a.w(l3.longValue()));
        }
        Calendar calendarE = b0.e();
        Calendar calendarF = b0.f(null);
        calendarF.setTimeInMillis(l2.longValue());
        Calendar calendarF2 = b0.f(null);
        calendarF2.setTimeInMillis(l3.longValue());
        if (calendarF.get(1) == calendarF2.get(1)) {
            bVar = calendarF.get(1) == calendarE.get(1) ? new androidx.core.util.b(in.swiggy.android.widget.griddishfirst.view.di.a.C(l2.longValue(), Locale.getDefault()), in.swiggy.android.widget.griddishfirst.view.di.a.C(l3.longValue(), Locale.getDefault())) : new androidx.core.util.b(in.swiggy.android.widget.griddishfirst.view.di.a.C(l2.longValue(), Locale.getDefault()), in.swiggy.android.widget.griddishfirst.view.di.a.F(l3.longValue(), Locale.getDefault()));
        } else {
            bVar = new androidx.core.util.b(in.swiggy.android.widget.griddishfirst.view.di.a.F(l2.longValue(), Locale.getDefault()), in.swiggy.android.widget.griddishfirst.view.di.a.F(l3.longValue(), Locale.getDefault()));
        }
        return resources.getString(com.google.android.material.j.mtrl_picker_range_header_selected, bVar.f9858a, bVar.b);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final void r1(long j2) {
        Long l2 = this.b;
        if (l2 == null) {
            this.b = Long.valueOf(j2);
        } else if (this.f22065c == null && l2.longValue() <= j2) {
            this.f22065c = Long.valueOf(j2);
        } else {
            this.f22065c = null;
            this.b = Long.valueOf(j2);
        }
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final ArrayList s0() {
        if (this.b == null || this.f22065c == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new androidx.core.util.b(this.b, this.f22065c));
        return arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeValue(this.b);
        parcel.writeValue(this.f22065c);
    }
}
