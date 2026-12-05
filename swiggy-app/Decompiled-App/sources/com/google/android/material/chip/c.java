package com.google.android.material.chip;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.j;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends androidx.customview.widget.b {
    public final /* synthetic */ Chip n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Chip chip, Chip chip2) {
        super(chip2);
        this.n = chip;
    }

    @Override // androidx.customview.widget.b
    public final int e(float f2, float f3) {
        int i2 = Chip.u;
        Chip chip = this.n;
        return (chip.d() && chip.getCloseIconTouchBounds().contains(f2, f3)) ? 1 : 0;
    }

    @Override // androidx.customview.widget.b
    public final void f(ArrayList arrayList) {
        d dVar;
        arrayList.add(0);
        int i2 = Chip.u;
        Chip chip = this.n;
        if (!chip.d() || (dVar = chip.f22026e) == null || !dVar.K || chip.f22029h == null) {
            return;
        }
        arrayList.add(1);
    }

    @Override // androidx.customview.widget.b
    public final boolean j(int i2, int i3, Bundle bundle) {
        boolean z = false;
        if (i3 == 16) {
            Chip chip = this.n;
            if (i2 == 0) {
                return chip.performClick();
            }
            if (i2 == 1) {
                chip.playSoundEffect(0);
                View.OnClickListener onClickListener = chip.f22029h;
                if (onClickListener != null) {
                    onClickListener.onClick(chip);
                    z = true;
                }
                chip.q.o(1, 1);
            }
        }
        return z;
    }

    @Override // androidx.customview.widget.b
    public final void k(androidx.core.view.accessibility.e eVar) {
        Chip chip = this.n;
        eVar.m(chip.e());
        eVar.o(chip.isClickable());
        if (chip.e() || chip.isClickable()) {
            eVar.n(chip.e() ? "android.widget.CompoundButton" : "android.widget.Button");
        } else {
            eVar.n("android.view.View");
        }
        eVar.B(chip.getText());
    }

    @Override // androidx.customview.widget.b
    public final void l(int i2, androidx.core.view.accessibility.e eVar) {
        AccessibilityNodeInfo accessibilityNodeInfo = eVar.f9883a;
        if (i2 != 1) {
            eVar.r("");
            accessibilityNodeInfo.setBoundsInParent(Chip.v);
            return;
        }
        Chip chip = this.n;
        CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
        if (closeIconContentDescription != null) {
            eVar.r(closeIconContentDescription);
        } else {
            CharSequence text = chip.getText();
            eVar.r(chip.getContext().getString(j.mtrl_chip_close_icon_content_description, TextUtils.isEmpty(text) ? "" : text).trim());
        }
        accessibilityNodeInfo.setBoundsInParent(chip.getCloseIconTouchBoundsInt());
        eVar.b(androidx.core.view.accessibility.b.f9870f);
        eVar.s(chip.isEnabled());
    }

    @Override // androidx.customview.widget.b
    public final void m(int i2, boolean z) {
        if (i2 == 1) {
            Chip chip = this.n;
            chip.f22034m = z;
            chip.refreshDrawableState();
        }
    }
}
