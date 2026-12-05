package com.google.android.material.datepicker;

import android.content.Context;
import android.icu.text.DateFormat;
import android.icu.util.TimeZone;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends BaseAdapter {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f22097f = b0.f(null).getMaximum(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Month f22098a;
    public final DateSelector b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Collection f22099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.constraintlayout.core.motion.utils.f f22100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CalendarConstraints f22101e;

    public s(Month month, DateSelector dateSelector, CalendarConstraints calendarConstraints) {
        this.f22098a = month;
        this.b = dateSelector;
        this.f22101e = calendarConstraints;
        this.f22099c = dateSelector.d1();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i2) {
        Month month = this.f22098a;
        if (i2 < month.e() || i2 > b()) {
            return null;
        }
        return Long.valueOf(month.f((i2 - month.e()) + 1));
    }

    public final int b() {
        Month month = this.f22098a;
        return (month.e() + month.f22061e) - 1;
    }

    public final void c(TextView textView, long j2) {
        c cVar;
        if (textView == null) {
            return;
        }
        if (this.f22101e.f22048c.W(j2)) {
            textView.setEnabled(true);
            Iterator it = this.b.d1().iterator();
            while (it.hasNext()) {
                if (b0.a(j2) == b0.a(((Long) it.next()).longValue())) {
                    cVar = (c) this.f22100d.f9030c;
                }
            }
            long timeInMillis = b0.e().getTimeInMillis();
            androidx.constraintlayout.core.motion.utils.f fVar = this.f22100d;
            cVar = timeInMillis == j2 ? (c) fVar.f9031d : (c) fVar.b;
        } else {
            textView.setEnabled(false);
            cVar = (c) this.f22100d.f9035h;
        }
        cVar.d(textView);
    }

    public final void d(MaterialCalendarGridView materialCalendarGridView, long j2) {
        Month monthC = Month.c(j2);
        Month month = this.f22098a;
        if (monthC.equals(month)) {
            Calendar calendarB = b0.b(month.f22058a);
            calendarB.setTimeInMillis(j2);
            c((TextView) materialCalendarGridView.getChildAt((materialCalendarGridView.a().f22098a.e() + (calendarB.get(5) - 1)) - materialCalendarGridView.getFirstVisiblePosition()), j2);
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        Month month = this.f22098a;
        return month.f22061e + month.e();
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2 / this.f22098a.f22060d;
    }

    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        if (this.f22100d == null) {
            this.f22100d = new androidx.constraintlayout.core.motion.utils.f(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(com.google.android.material.h.mtrl_calendar_day, viewGroup, false);
        }
        Month month = this.f22098a;
        int iE = i2 - month.e();
        if (iE < 0 || iE >= month.f22061e) {
            textView.setVisibility(8);
            textView.setEnabled(false);
        } else {
            int i3 = iE + 1;
            textView.setTag(month);
            textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i3)));
            long jF = month.f(i3);
            if (month.f22059c == new Month(b0.e()).f22059c) {
                DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("MMMEd", Locale.getDefault());
                instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
                textView.setContentDescription(instanceForSkeleton.format(new Date(jF)));
            } else {
                DateFormat instanceForSkeleton2 = DateFormat.getInstanceForSkeleton("yMMMEd", Locale.getDefault());
                instanceForSkeleton2.setTimeZone(TimeZone.getTimeZone("UTC"));
                textView.setContentDescription(instanceForSkeleton2.format(new Date(jF)));
            }
            textView.setVisibility(0);
            textView.setEnabled(true);
        }
        Long item = getItem(i2);
        if (item == null) {
            return textView;
        }
        c(textView, item.longValue());
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
