package com.google.android.material.datepicker;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends BaseAdapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f22084d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f22085a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22086c;

    static {
        f22084d = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public j() {
        Calendar calendarF = b0.f(null);
        this.f22085a = calendarF;
        this.b = calendarF.getMaximum(7);
        this.f22086c = calendarF.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.b;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i2) {
        int i3 = this.b;
        if (i2 >= i3) {
            return null;
        }
        int i4 = i2 + this.f22086c;
        if (i4 > i3) {
            i4 -= i3;
        }
        return Integer.valueOf(i4);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(com.google.android.material.h.mtrl_calendar_day_of_week, viewGroup, false);
        }
        int i3 = i2 + this.f22086c;
        int i4 = this.b;
        if (i3 > i4) {
            i3 -= i4;
        }
        Calendar calendar = this.f22085a;
        calendar.set(7, i3);
        textView.setText(calendar.getDisplayName(7, f22084d, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(com.google.android.material.j.mtrl_picker_day_of_week_column_header), calendar.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
