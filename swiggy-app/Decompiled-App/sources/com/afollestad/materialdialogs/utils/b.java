package com.afollestad.materialdialogs.utils;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static int a(int i2, ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        context.getClass();
        return context.getResources().getDimensionPixelSize(i2);
    }

    public static void b(TextView textView, AppCompatActivity appCompatActivity, Integer num) {
        int iC;
        appCompatActivity.getClass();
        if (textView == null || num == null || num == null || (iC = c(appCompatActivity, null, num, null, 10)) == 0) {
            return;
        }
        textView.setTextColor(iC);
    }

    public static int c(Context context, Integer num, Integer num2, Function0 function0, int i2) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        if ((i2 & 4) != 0) {
            num2 = null;
        }
        if ((i2 & 8) != 0) {
            function0 = null;
        }
        context.getClass();
        if (num2 == null) {
            return context.getColor(num != null ? num.intValue() : 0);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{num2.intValue()});
        try {
            int color = typedArrayObtainStyledAttributes.getColor(0, 0);
            return (color != 0 || function0 == null) ? color : ((Number) function0.invoke()).intValue();
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static void d(int i2, int i3, int i4, View view) {
        int paddingLeft = view != null ? view.getPaddingLeft() : 0;
        if ((i4 & 2) != 0) {
            i2 = view != null ? view.getPaddingTop() : 0;
        }
        int paddingRight = view != null ? view.getPaddingRight() : 0;
        if ((i4 & 8) != 0) {
            i3 = view != null ? view.getPaddingBottom() : 0;
        }
        if ((view != null && paddingLeft == view.getPaddingLeft() && i2 == view.getPaddingTop() && paddingRight == view.getPaddingRight() && i3 == view.getPaddingBottom()) || view == null) {
            return;
        }
        view.setPadding(paddingLeft, i2, paddingRight, i3);
    }
}
