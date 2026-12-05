package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.q1;
import com.google.android.material.internal.CheckableImageButton;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public final class MaterialDatePicker extends DialogFragment implements TraceFieldInterface {
    public com.google.android.material.shape.i A0;
    public Button C0;
    public final LinkedHashSet N = new LinkedHashSet();
    public final LinkedHashSet O = new LinkedHashSet();
    public final LinkedHashSet P = new LinkedHashSet();
    public final LinkedHashSet Q = new LinkedHashSet();
    public int R;
    public DateSelector S;
    public w T;
    public CalendarConstraints U;
    public MaterialCalendar V;
    public int W;
    public CharSequence X;
    public boolean Y;
    public int Z;
    public TextView c0;
    public CheckableImageButton p0;

    public static int u1(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(com.google.android.material.d.mtrl_calendar_content_padding);
        Month month = new Month(b0.e());
        int dimensionPixelSize = resources.getDimensionPixelSize(com.google.android.material.d.mtrl_calendar_day_width);
        int dimensionPixelOffset2 = resources.getDimensionPixelOffset(com.google.android.material.d.mtrl_calendar_month_horizontal_padding);
        int i2 = month.f22060d;
        return ((i2 - 1) * dimensionPixelOffset2) + (dimensionPixelSize * i2) + (dimensionPixelOffset * 2);
    }

    public static boolean v1(Context context, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(com.facebook.appevents.cloudbridge.c.U(context, com.google.android.material.b.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()), new int[]{i2});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.P.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("MaterialDatePicker");
        try {
            TraceMachine.enterMethod(null, "MaterialDatePicker#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "MaterialDatePicker#onCreate", null);
        }
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.R = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.S = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.U = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.W = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.X = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.Z = bundle.getInt("INPUT_MODE_KEY");
        TraceMachine.exitMethod();
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Context contextRequireContext2 = requireContext();
        int iV = this.R;
        if (iV == 0) {
            iV = this.S.V(contextRequireContext2);
        }
        Dialog dialog = new Dialog(contextRequireContext, iV);
        Context context = dialog.getContext();
        this.Y = v1(context, R.attr.windowFullscreen);
        int iU = com.facebook.appevents.cloudbridge.c.U(context, com.google.android.material.b.colorSurface, MaterialDatePicker.class.getCanonicalName());
        com.google.android.material.shape.i iVar = new com.google.android.material.shape.i(context, null, com.google.android.material.b.materialCalendarStyle, com.google.android.material.k.Widget_MaterialComponents_MaterialCalendar);
        this.A0 = iVar;
        iVar.i(context);
        this.A0.l(ColorStateList.valueOf(iU));
        com.google.android.material.shape.i iVar2 = this.A0;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap weakHashMap = x0.f10008a;
        iVar2.k(o0.e(decorView));
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(null, "MaterialDatePicker#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "MaterialDatePicker#onCreateView", null);
        }
        View viewInflate = layoutInflater.inflate(this.Y ? com.google.android.material.h.mtrl_picker_fullscreen : com.google.android.material.h.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        int i2 = 1;
        if (this.Y) {
            viewInflate.findViewById(com.google.android.material.f.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(u1(context), -2));
        } else {
            View viewFindViewById = viewInflate.findViewById(com.google.android.material.f.mtrl_calendar_main_pane);
            View viewFindViewById2 = viewInflate.findViewById(com.google.android.material.f.mtrl_calendar_frame);
            viewFindViewById.setLayoutParams(new LinearLayout.LayoutParams(u1(context), -1));
            Resources resources = requireContext().getResources();
            int dimensionPixelOffset = resources.getDimensionPixelOffset(com.google.android.material.d.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(com.google.android.material.d.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(com.google.android.material.d.mtrl_calendar_navigation_height);
            int dimensionPixelSize = resources.getDimensionPixelSize(com.google.android.material.d.mtrl_calendar_days_of_week_height);
            int i3 = s.f22097f;
            viewFindViewById2.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(com.google.android.material.d.mtrl_calendar_month_vertical_padding) * (i3 - 1)) + (resources.getDimensionPixelSize(com.google.android.material.d.mtrl_calendar_day_height) * i3) + resources.getDimensionPixelOffset(com.google.android.material.d.mtrl_calendar_bottom_padding));
        }
        TextView textView = (TextView) viewInflate.findViewById(com.google.android.material.f.mtrl_picker_header_selection_text);
        this.c0 = textView;
        WeakHashMap weakHashMap = x0.f10008a;
        textView.setAccessibilityLiveRegion(1);
        this.p0 = (CheckableImageButton) viewInflate.findViewById(com.google.android.material.f.mtrl_picker_header_toggle);
        TextView textView2 = (TextView) viewInflate.findViewById(com.google.android.material.f.mtrl_picker_title_text);
        CharSequence charSequence = this.X;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.W);
        }
        this.p0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.p0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, com.bumptech.glide.e.q(context, com.google.android.material.e.material_ic_calendar_black_24dp));
        int i4 = 0;
        stateListDrawable.addState(new int[0], com.bumptech.glide.e.q(context, com.google.android.material.e.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.p0.setChecked(this.Z != 0);
        x0.o(this.p0, null);
        y1(this.p0);
        this.p0.setOnClickListener(new p(this, 2));
        this.C0 = (Button) viewInflate.findViewById(com.google.android.material.f.confirm_button);
        boolean zW0 = this.S.W0();
        Button button = this.C0;
        if (zW0) {
            button.setEnabled(true);
        } else {
            button.setEnabled(false);
        }
        this.C0.setTag("CONFIRM_BUTTON_TAG");
        this.C0.setOnClickListener(new p(this, i4));
        Button button2 = (Button) viewInflate.findViewById(com.google.android.material.f.cancel_button);
        button2.setTag("CANCEL_BUTTON_TAG");
        button2.setOnClickListener(new p(this, i2));
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.Q.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.R);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.S);
        CalendarConstraints calendarConstraints = this.U;
        b bVar = new b();
        bVar.b = new DateValidatorPointForward(Long.MIN_VALUE);
        long j2 = calendarConstraints.f22047a.f22062f;
        long j3 = calendarConstraints.b.f22062f;
        bVar.f22069a = Long.valueOf(calendarConstraints.f22049d.f22062f);
        CalendarConstraints.DateValidator dateValidator = calendarConstraints.f22048c;
        bVar.b = dateValidator;
        Month month = this.V.R;
        if (month != null) {
            bVar.f22069a = Long.valueOf(month.f22062f);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", dateValidator);
        Month monthC = Month.c(j2);
        Month monthC2 = Month.c(j3);
        CalendarConstraints.DateValidator dateValidator2 = (CalendarConstraints.DateValidator) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l2 = bVar.f22069a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new CalendarConstraints(monthC, monthC2, dateValidator2, l2 == null ? null : Month.c(l2.longValue())));
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.W);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.X);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.Y) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.A0);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(com.google.android.material.d.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.A0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new com.google.android.material.dialog.a(requireDialog(), rect));
        }
        w1();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        this.T.N.clear();
        super.onStop();
    }

    public final void w1() {
        Context contextRequireContext = requireContext();
        int iV = this.R;
        if (iV == 0) {
            iV = this.S.V(contextRequireContext);
        }
        DateSelector dateSelector = this.S;
        CalendarConstraints calendarConstraints = this.U;
        MaterialCalendar materialCalendar = new MaterialCalendar();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", iV);
        bundle.putParcelable("GRID_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.f22049d);
        materialCalendar.setArguments(bundle);
        this.V = materialCalendar;
        w wVar = materialCalendar;
        if (this.p0.f22181d) {
            DateSelector dateSelector2 = this.S;
            CalendarConstraints calendarConstraints2 = this.U;
            MaterialTextInputPicker materialTextInputPicker = new MaterialTextInputPicker();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", iV);
            bundle2.putParcelable("DATE_SELECTOR_KEY", dateSelector2);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints2);
            materialTextInputPicker.setArguments(bundle2);
            wVar = materialTextInputPicker;
        }
        this.T = wVar;
        x1();
        q1 q1VarBeginTransaction = getChildFragmentManager().beginTransaction();
        q1VarBeginTransaction.j(com.google.android.material.f.mtrl_calendar_frame, this.T, null);
        q1VarBeginTransaction.e();
        this.T.t1(new q(this, 0));
    }

    public final void x1() {
        String strO0 = this.S.o0(getContext());
        this.c0.setContentDescription(String.format(getString(com.google.android.material.j.mtrl_picker_announce_current_selection), strO0));
        this.c0.setText(strO0);
    }

    public final void y1(CheckableImageButton checkableImageButton) {
        this.p0.setContentDescription(this.p0.f22181d ? checkableImageButton.getContext().getString(com.google.android.material.j.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton.getContext().getString(com.google.android.material.j.mtrl_picker_toggle_to_text_input_mode));
    }
}
