package com.google.android.material.datepicker;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.h0;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends h0 {
    public final /* synthetic */ int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(Context context, int i2) {
        super(context);
        this.q = i2;
    }

    @Override // androidx.recyclerview.widget.h0
    public int n(int i2, int i3, int i4, int i5, int i6) {
        switch (this.q) {
            case 13:
                return ((i4 + i5) / 2) - ((i2 + i3) / 2);
            default:
                return super.n(i2, i3, i4, i5, i6);
        }
    }

    @Override // androidx.recyclerview.widget.h0
    public int o(View view, int i2) {
        switch (this.q) {
            case 10:
                view.getClass();
                d1 d1Var = this.f11539c;
                LinearLayoutManager linearLayoutManager = d1Var instanceof LinearLayoutManager ? (LinearLayoutManager) d1Var : null;
                if (linearLayoutManager == null) {
                    return 0;
                }
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.getClass();
                e1 e1Var = (e1) layoutParams;
                return ((linearLayoutManager.getPaddingLeft() + (linearLayoutManager.n - linearLayoutManager.getPaddingRight())) / 2) - (((d1.L(view) - ((ViewGroup.MarginLayoutParams) e1Var).leftMargin) + (d1.O(view) + ((ViewGroup.MarginLayoutParams) e1Var).rightMargin)) / 2);
            default:
                return super.o(view, i2);
        }
    }

    @Override // androidx.recyclerview.widget.h0
    public float q(DisplayMetrics displayMetrics) {
        int i2;
        int i3;
        int i4;
        int i5;
        float f2;
        float f3;
        int i6;
        switch (this.q) {
            case 0:
                i2 = displayMetrics.densityDpi;
                return 100.0f / i2;
            case 1:
                i3 = displayMetrics.densityDpi;
                return 80.0f / i3;
            case 2:
                displayMetrics.getClass();
                i4 = displayMetrics.densityDpi;
                return 40.0f / i4;
            case 3:
                displayMetrics.getClass();
                i4 = displayMetrics.densityDpi;
                return 40.0f / i4;
            case 4:
                displayMetrics.getClass();
                i5 = displayMetrics.densityDpi;
                return 200.0f / i5;
            case 5:
                displayMetrics.getClass();
                f2 = displayMetrics.densityDpi;
                f3 = 85.0f;
                return f3 / f2;
            case 6:
                displayMetrics.getClass();
                f2 = displayMetrics.densityDpi;
                f3 = 500.0f;
                return f3 / f2;
            case 7:
                displayMetrics.getClass();
                i6 = displayMetrics.densityDpi;
                return 300.0f / i6;
            case 8:
                displayMetrics.getClass();
                i2 = displayMetrics.densityDpi;
                return 100.0f / i2;
            case 9:
                displayMetrics.getClass();
                i5 = displayMetrics.densityDpi;
                return 200.0f / i5;
            case 10:
                displayMetrics.getClass();
                i2 = displayMetrics.densityDpi;
                return 100.0f / i2;
            case 11:
                displayMetrics.getClass();
                i6 = displayMetrics.densityDpi;
                return 300.0f / i6;
            case 12:
            default:
                return super.q(displayMetrics);
            case 13:
                displayMetrics.getClass();
                i3 = displayMetrics.densityDpi;
                return 80.0f / i3;
        }
    }

    @Override // androidx.recyclerview.widget.h0
    public int t() {
        switch (this.q) {
            case 4:
                return -1;
            case 5:
            case 6:
            default:
                return super.t();
            case 7:
                return -1;
            case 8:
                return -1;
            case 9:
                return -1;
            case 10:
                return 0;
            case 11:
                return 0;
            case 12:
                return -1;
        }
    }

    @Override // androidx.recyclerview.widget.h0
    public int u() {
        switch (this.q) {
            case 2:
                return -1;
            case 3:
                return -1;
            case 4:
                return -1;
            case 5:
            case 10:
            case 12:
            default:
                return super.u();
            case 6:
                return -1;
            case 7:
                return -1;
            case 8:
                return -1;
            case 9:
                return -1;
            case 11:
                return 0;
            case 13:
                return 0;
        }
    }
}
