package com.wibmo.threeds2.sdk.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class r extends Dialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f27273a;

    public r(Context context) {
        super(context, com.wibmo.threeds2.sdk.i.Theme_AppCompat_Light_NoActionBar);
        Activity activity = (Activity) context;
        View viewInflate = LayoutInflater.from(context).inflate(com.wibmo.threeds2.sdk.f.custom_progress_dialog, (ViewGroup) null, false);
        this.f27273a = viewInflate;
        setContentView(viewInflate);
        ImageView imageView = (ImageView) viewInflate.findViewById(com.wibmo.threeds2.sdk.d.payu_progress_loader);
        int i2 = com.wibmo.threeds2.sdk.c.threeds_payu_logo;
        androidx.vectordrawable.graphics.drawable.f fVar = new androidx.vectordrawable.graphics.drawable.f(activity);
        Resources resources = activity.getResources();
        Resources.Theme theme = activity.getTheme();
        ThreadLocal threadLocal = androidx.core.content.res.m.f9736a;
        Drawable drawable = resources.getDrawable(i2, theme);
        fVar.f12164a = drawable;
        drawable.setCallback(fVar.f12163f);
        new androidx.vectordrawable.graphics.drawable.e(fVar.f12164a.getConstantState(), 0);
        imageView.setImageDrawable(fVar);
        int i3 = 2;
        com.google.android.material.progressindicator.c cVar = new com.google.android.material.progressindicator.c(fVar, 2);
        Drawable drawable2 = fVar.f12164a;
        if (drawable2 != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable2;
            if (cVar.f22205a == null) {
                cVar.f22205a = new androidx.vectordrawable.graphics.drawable.b(cVar);
            }
            animatedVectorDrawable.registerAnimationCallback(cVar.f22205a);
        } else {
            if (fVar.f12162e == null) {
                fVar.f12162e = new ArrayList();
            }
            if (!fVar.f12162e.contains(cVar)) {
                fVar.f12162e.add(cVar);
                if (fVar.f12161d == null) {
                    fVar.f12161d = new androidx.appcompat.widget.c(fVar, i3);
                }
                fVar.b.b.addListener(fVar.f12161d);
            }
        }
        fVar.start();
        setCancelable(true);
        setCanceledOnTouchOutside(false);
    }
}
