package com.wibmo.threeds2.sdk.ui;

import android.app.ProgressDialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class c extends ProgressDialog implements Serializable {
    public static ImageView b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static LinearLayout f27245c = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f27246a;

    @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        View viewInflate = LayoutInflater.from(getContext()).inflate(com.wibmo.threeds2.sdk.f.view_3ds_custom_wait_dialog, (ViewGroup) null);
        this.f27246a = viewInflate;
        setContentView(viewInflate);
        b = (ImageView) this.f27246a.findViewById(com.wibmo.threeds2.sdk.d.card_network);
        f27245c = (LinearLayout) this.f27246a.findViewById(com.wibmo.threeds2.sdk.d.progressBarLinearLayout);
        b.setVisibility(0);
        f27245c.setBackgroundColor(-1);
    }
}
