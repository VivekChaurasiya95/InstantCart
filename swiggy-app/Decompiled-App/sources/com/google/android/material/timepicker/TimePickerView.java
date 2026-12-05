package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.c2;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.q;
import androidx.core.view.x0;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import com.google.android.material.f;
import com.google.android.material.h;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class TimePickerView extends ConstraintLayout {
    public static final /* synthetic */ int b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialButtonToggleGroup f22560a;

    public TimePickerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        b bVar = new b();
        LayoutInflater.from(context).inflate(h.material_timepicker, this);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(f.material_clock_period_toggle);
        this.f22560a = materialButtonToggleGroup;
        materialButtonToggleGroup.f21979d.add(new c(this));
        Chip chip = (Chip) findViewById(f.material_minute_tv);
        Chip chip2 = (Chip) findViewById(f.material_hour_tv);
        c2 c2Var = new c2(new GestureDetector(getContext(), new d()), 1);
        chip.setOnTouchListener(c2Var);
        chip2.setOnTouchListener(c2Var);
        chip.setTag(f.selection_type, 12);
        chip2.setTag(f.selection_type, 10);
        chip.setOnClickListener(bVar);
        chip2.setOnClickListener(bVar);
    }

    public final void l() {
        if (this.f22560a.getVisibility() == 0) {
            q qVar = new q();
            qVar.g(this);
            WeakHashMap weakHashMap = x0.f10008a;
            qVar.e(f.material_clock_display, getLayoutDirection() == 0 ? 2 : 1);
            qVar.b(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        l();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        if (view == this && i2 == 0) {
            l();
        }
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TimePickerView(Context context) {
        this(context, null);
    }
}
