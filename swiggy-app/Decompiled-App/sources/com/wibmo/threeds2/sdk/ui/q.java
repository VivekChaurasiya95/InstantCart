package com.wibmo.threeds2.sdk.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class q extends Dialog {
    public q(Context context, String str) {
        super(context);
        View viewInflate = LayoutInflater.from(context).inflate(com.wibmo.threeds2.sdk.f.custom_progress_dialog_rectangle, (ViewGroup) null, false);
        setContentView(viewInflate);
        ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(com.wibmo.threeds2.sdk.d.customProgressBar);
        if (str != null && Pattern.compile("^#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})$").matcher(str).matches()) {
            progressBar.setIndeterminateTintList(ColorStateList.valueOf(Color.parseColor(str)));
        }
        setCancelable(true);
        setCanceledOnTouchOutside(false);
    }
}
