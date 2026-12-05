package com.moengage.pushbase.internal;

import android.app.TimePickerDialog;
import android.content.Context;
import android.widget.TimePicker;
import androidx.annotation.Keep;
import java.lang.reflect.Field;
import java.text.DateFormat;
import java.util.Calendar;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class MoETimePickerDialog extends TimePickerDialog {
    private Calendar calendar;
    private int currentHour;
    private int currentMinute;
    private DateFormat dateFormat;
    private int maxHour;
    private int maxMinute;
    private int minHour;
    private int minMinute;

    public MoETimePickerDialog(Context context, TimePickerDialog.OnTimeSetListener onTimeSetListener, int i2, int i3, boolean z) {
        super(context, onTimeSetListener, i2, i3, z);
        this.minHour = -1;
        this.minMinute = -1;
        this.maxHour = 25;
        this.maxMinute = 25;
        this.currentHour = 0;
        this.currentMinute = 0;
        this.calendar = Calendar.getInstance();
        this.currentHour = i2;
        this.currentMinute = i3;
        this.dateFormat = DateFormat.getTimeInstance(3);
        try {
            Field declaredField = getClass().getSuperclass().getDeclaredField("mTimePicker");
            declaredField.setAccessible(true);
            ((TimePicker) declaredField.get(this)).setOnTimeChangedListener(this);
        } catch (Exception unused) {
        }
    }

    private void updateDialogTitle(TimePicker timePicker, int i2, int i3) {
        this.calendar.set(11, i2);
        this.calendar.set(12, i3);
        setTitle(this.dateFormat.format(this.calendar.getTime()));
    }

    @Override // android.app.TimePickerDialog, android.widget.TimePicker.OnTimeChangedListener
    public void onTimeChanged(TimePicker timePicker, int i2, int i3) {
        int i4 = this.minHour;
        boolean z = false;
        boolean z2 = i2 >= i4 && (i2 != i4 || i3 >= this.minMinute);
        int i5 = this.maxHour;
        if (i2 <= i5 && (i2 != i5 || i3 <= this.maxMinute)) {
            z = z2;
        }
        if (z) {
            this.currentHour = i2;
            this.currentMinute = i3;
        }
        updateTime(this.currentHour, this.currentMinute);
        updateDialogTitle(timePicker, this.currentHour, this.currentMinute);
    }

    public void setMax(int i2, int i3) {
        this.maxHour = i2;
        this.maxMinute = i3;
    }

    public void setMin(int i2, int i3) {
        this.minHour = i2;
        this.minMinute = i3;
    }
}
