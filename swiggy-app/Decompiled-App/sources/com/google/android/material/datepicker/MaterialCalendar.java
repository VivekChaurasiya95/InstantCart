package com.google.android.material.datepicker;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.x0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p0;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: loaded from: classes4.dex */
public final class MaterialCalendar extends w {
    public int O;
    public DateSelector P;
    public CalendarConstraints Q;
    public Month R;
    public CalendarSelector S;
    public androidx.constraintlayout.core.motion.utils.f T;
    public RecyclerView U;
    public RecyclerView V;
    public View W;
    public View X;

    public enum CalendarSelector {
        DAY,
        YEAR
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.O = bundle.getInt("THEME_RES_ID_KEY");
        this.P = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.Q = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.R = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        int i3;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.O);
        this.T = new androidx.constraintlayout.core.motion.utils.f(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month month = this.Q.f22047a;
        int i4 = 1;
        int i5 = 0;
        if (MaterialDatePicker.v1(contextThemeWrapper, R.attr.windowFullscreen)) {
            i2 = com.google.android.material.h.mtrl_calendar_vertical;
            i3 = 1;
        } else {
            i2 = com.google.android.material.h.mtrl_calendar_horizontal;
            i3 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i2, viewGroup, false);
        GridView gridView = (GridView) viewInflate.findViewById(com.google.android.material.f.mtrl_calendar_days_of_week);
        x0.o(gridView, new androidx.core.widget.f(1));
        gridView.setAdapter((ListAdapter) new j());
        gridView.setNumColumns(month.f22060d);
        gridView.setEnabled(false);
        this.V = (RecyclerView) viewInflate.findViewById(com.google.android.material.f.mtrl_calendar_months);
        this.V.setLayoutManager(new k(this, getContext(), i3, i3));
        this.V.setTag("MONTHS_VIEW_GROUP_TAG");
        v vVar = new v(contextThemeWrapper, this.P, this.Q, new l(this));
        this.V.setAdapter(vVar);
        int integer = contextThemeWrapper.getResources().getInteger(com.google.android.material.g.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(com.google.android.material.f.mtrl_calendar_year_selector_frame);
        this.U = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.U.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.U.setAdapter(new e0(this));
            this.U.h(new m(this));
        }
        if (viewInflate.findViewById(com.google.android.material.f.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(com.google.android.material.f.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            int i6 = 3;
            x0.o(materialButton, new androidx.viewpager.widget.e(this, i6));
            MaterialButton materialButton2 = (MaterialButton) viewInflate.findViewById(com.google.android.material.f.month_navigation_previous);
            materialButton2.setTag("NAVIGATION_PREV_TAG");
            MaterialButton materialButton3 = (MaterialButton) viewInflate.findViewById(com.google.android.material.f.month_navigation_next);
            materialButton3.setTag("NAVIGATION_NEXT_TAG");
            this.W = viewInflate.findViewById(com.google.android.material.f.mtrl_calendar_year_selector_frame);
            this.X = viewInflate.findViewById(com.google.android.material.f.mtrl_calendar_day_selector_frame);
            v1(CalendarSelector.DAY);
            materialButton.setText(this.R.g(viewInflate.getContext()));
            this.V.l(new n(this, vVar, materialButton));
            materialButton.setOnClickListener(new p(this, i6));
            materialButton3.setOnClickListener(new o(this, vVar, i5));
            materialButton2.setOnClickListener(new o(this, vVar, i4));
        }
        if (!MaterialDatePicker.v1(contextThemeWrapper, R.attr.windowFullscreen)) {
            new p0().b(this.V);
        }
        this.V.u0(vVar.f22104e.f22047a.h(this.R));
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.O);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.P);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.Q);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.R);
    }

    @Override // com.google.android.material.datepicker.w
    public final void t1(q qVar) {
        this.N.add(qVar);
    }

    public final void u1(Month month) {
        v vVar = (v) this.V.getAdapter();
        int iH = vVar.f22104e.f22047a.h(month);
        int iH2 = iH - vVar.f22104e.f22047a.h(this.R);
        boolean z = Math.abs(iH2) > 3;
        boolean z2 = iH2 > 0;
        this.R = month;
        int i2 = 4;
        if (z && z2) {
            this.V.u0(iH - 3);
            this.V.post(new androidx.core.provider.a(this, iH, i2));
            return;
        }
        RecyclerView recyclerView = this.V;
        if (!z) {
            recyclerView.post(new androidx.core.provider.a(this, iH, i2));
        } else {
            recyclerView.u0(iH + 3);
            this.V.post(new androidx.core.provider.a(this, iH, i2));
        }
    }

    public final void v1(CalendarSelector calendarSelector) {
        this.S = calendarSelector;
        if (calendarSelector == CalendarSelector.YEAR) {
            this.U.getLayoutManager().D0(this.R.f22059c - ((e0) this.U.getAdapter()).f22077d.Q.f22047a.f22059c);
            this.W.setVisibility(0);
            this.X.setVisibility(8);
            return;
        }
        if (calendarSelector == CalendarSelector.DAY) {
            this.W.setVisibility(8);
            this.X.setVisibility(0);
            u1(this.R);
        }
    }
}
