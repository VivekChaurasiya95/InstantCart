package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class SingleDateSelector implements DateSelector<Long> {
    public static final Parcelable.Creator<SingleDateSelector> CREATOR = new r(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Long f22068a;

    @Override // com.google.android.material.datepicker.DateSelector
    public final View P0(LayoutInflater layoutInflater, ViewGroup viewGroup, CalendarConstraints calendarConstraints, q qVar) {
        View viewInflate = layoutInflater.inflate(com.google.android.material.h.mtrl_picker_text_input_date, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(com.google.android.material.f.mtrl_picker_text_input_date);
        EditText editText = textInputLayout.getEditText();
        if (com.google.android.play.core.splitinstall.o.J()) {
            editText.setInputType(17);
        }
        SimpleDateFormat simpleDateFormatC = b0.c();
        String strD = b0.d(viewInflate.getResources(), simpleDateFormatC);
        textInputLayout.setPlaceholderText(strD);
        Long l2 = this.f22068a;
        if (l2 != null) {
            editText.setText(simpleDateFormatC.format(l2));
        }
        editText.addTextChangedListener(new y(this, strD, simpleDateFormatC, textInputLayout, calendarConstraints, qVar));
        editText.requestFocus();
        editText.post(new androidx.appcompat.app.y(editText, 29));
        return viewInflate;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final int V(Context context) {
        return com.facebook.appevents.cloudbridge.c.U(context, com.google.android.material.b.materialCalendarTheme, MaterialDatePicker.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final boolean W0() {
        return this.f22068a != null;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final ArrayList d1() {
        ArrayList arrayList = new ArrayList();
        Long l2 = this.f22068a;
        if (l2 != null) {
            arrayList.add(l2);
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final Object i1() {
        return this.f22068a;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final String o0(Context context) {
        Resources resources = context.getResources();
        Long l2 = this.f22068a;
        if (l2 == null) {
            return resources.getString(com.google.android.material.j.mtrl_picker_date_header_unselected);
        }
        return resources.getString(com.google.android.material.j.mtrl_picker_date_header_selected, in.swiggy.android.widget.griddishfirst.view.di.a.F(l2.longValue(), Locale.getDefault()));
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final void r1(long j2) {
        this.f22068a = Long.valueOf(j2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final ArrayList s0() {
        return new ArrayList();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeValue(this.f22068a);
    }
}
