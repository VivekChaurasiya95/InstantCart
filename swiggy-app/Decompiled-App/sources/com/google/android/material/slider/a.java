package com.google.android.material.slider;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import com.google.android.material.j;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends androidx.customview.widget.b {
    public final RangeSlider n;
    public final Rect o;

    public a(RangeSlider rangeSlider) {
        super(rangeSlider);
        this.o = new Rect();
        this.n = rangeSlider;
    }

    @Override // androidx.customview.widget.b
    public final int e(float f2, float f3) {
        int i2 = 0;
        while (true) {
            RangeSlider rangeSlider = this.n;
            if (i2 >= rangeSlider.getValues().size()) {
                return -1;
            }
            Rect rect = this.o;
            rangeSlider.s(i2, rect);
            if (rect.contains((int) f2, (int) f3)) {
                return i2;
            }
            i2++;
        }
    }

    @Override // androidx.customview.widget.b
    public final void f(ArrayList arrayList) {
        for (int i2 = 0; i2 < this.n.getValues().size(); i2++) {
            arrayList.add(Integer.valueOf(i2));
        }
    }

    @Override // androidx.customview.widget.b
    public final boolean j(int i2, int i3, Bundle bundle) {
        RangeSlider rangeSlider = this.n;
        if (!rangeSlider.isEnabled()) {
            return false;
        }
        if (i3 != 4096 && i3 != 8192) {
            if (i3 != 16908349 || bundle == null || !bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE") || !rangeSlider.q(bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"), i2)) {
                return false;
            }
            rangeSlider.t();
            rangeSlider.postInvalidate();
            g(i2);
            return true;
        }
        float fRound = rangeSlider.J;
        if (fRound == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fRound = 1.0f;
        }
        float f2 = (rangeSlider.F - rangeSlider.E) / fRound;
        if (f2 > 20.0f) {
            fRound *= Math.round(f2 / 20.0f);
        }
        if (i3 == 8192) {
            fRound = -fRound;
        }
        if (rangeSlider.h()) {
            fRound = -fRound;
        }
        float fFloatValue = rangeSlider.getValues().get(i2).floatValue() + fRound;
        float valueFrom = rangeSlider.getValueFrom();
        float valueTo = rangeSlider.getValueTo();
        if (fFloatValue < valueFrom) {
            fFloatValue = valueFrom;
        } else if (fFloatValue > valueTo) {
            fFloatValue = valueTo;
        }
        if (!rangeSlider.q(fFloatValue, i2)) {
            return false;
        }
        rangeSlider.t();
        rangeSlider.postInvalidate();
        g(i2);
        return true;
    }

    @Override // androidx.customview.widget.b
    public final void l(int i2, androidx.core.view.accessibility.e eVar) {
        String string;
        AccessibilityNodeInfo accessibilityNodeInfo = eVar.f9883a;
        eVar.b(androidx.core.view.accessibility.b.r);
        RangeSlider rangeSlider = this.n;
        List<Float> values = rangeSlider.getValues();
        Float f2 = values.get(i2);
        float fFloatValue = f2.floatValue();
        float valueFrom = rangeSlider.getValueFrom();
        float valueTo = rangeSlider.getValueTo();
        if (rangeSlider.isEnabled()) {
            if (fFloatValue > valueFrom) {
                eVar.a(8192);
            }
            if (fFloatValue < valueTo) {
                eVar.a(4096);
            }
        }
        accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, valueFrom, valueTo, fFloatValue));
        eVar.n(SeekBar.class.getName());
        StringBuilder sb = new StringBuilder();
        if (rangeSlider.getContentDescription() != null) {
            sb.append(rangeSlider.getContentDescription());
            sb.append(",");
        }
        if (values.size() > 1) {
            if (i2 == rangeSlider.getValues().size() - 1) {
                string = rangeSlider.getContext().getString(j.material_slider_range_end);
            } else {
                string = i2 == 0 ? rangeSlider.getContext().getString(j.material_slider_range_start) : "";
            }
            sb.append(string);
            sb.append(String.format(((float) ((int) fFloatValue)) == fFloatValue ? "%.0f" : ComposeSessionReplayConstants.Formats.FLOAT_TWO_DECIMAL, f2));
        }
        eVar.r(sb.toString());
        Rect rect = this.o;
        rangeSlider.s(i2, rect);
        accessibilityNodeInfo.setBoundsInParent(rect);
    }
}
