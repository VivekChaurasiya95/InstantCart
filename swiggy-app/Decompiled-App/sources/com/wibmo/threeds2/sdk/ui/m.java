package com.wibmo.threeds2.sdk.ui;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.util.TypedValue;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.wibmo.threeds2.sdk.cfg.BottomSheetButtonCustomization;
import com.wibmo.threeds2.sdk.cfg.BottomSheetLabelCustomization;
import com.wibmo.threeds2.sdk.cfg.FontFamilyCustomization;
import com.wibmo.threeds2.sdk.cfg.LabelCustomization;
import com.wibmo.threeds2.sdk.cfg.TextBoxCustomization;
import com.wibmo.threeds2.sdk.cfg.UiCustomization;
import java.lang.ref.WeakReference;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class m {
    public com.google.android.gms.dynamic.d A;
    public boolean B;
    public boolean C;
    public boolean D;
    public WeakReference E;
    public boolean F;
    public boolean G;
    public boolean H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f27258a;
    public com.google.android.material.bottomsheet.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EditText f27259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RelativeLayout f27260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BottomSheetBehavior f27261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinearLayout f27262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f27263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ProgressBar f27264h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FrameLayout f27265i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LinearLayout f27266j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public RelativeLayout f27267k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TextView f27268l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public TextView f27269m;
    public TextView n;
    public TextView o;
    public RelativeLayout p;
    public RelativeLayout q;
    public boolean r;
    public UiCustomization s;
    public String t;
    public String u;
    public String v;
    public String w;
    public int x;
    public k y;
    public Long z;

    public static boolean b(String str) {
        return Pattern.compile("^#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})$").matcher(str).matches();
    }

    public final void a() {
        com.google.android.material.bottomsheet.g gVar = this.b;
        if (gVar == null || !gVar.isShowing()) {
            return;
        }
        this.b.dismiss();
    }

    public final void c(Activity activity) {
        boolean zIsEmpty = this.w.isEmpty();
        TextView textView = this.n;
        if (zIsEmpty) {
            textView.setTextColor(activity.getResources().getColor(com.wibmo.threeds2.sdk.b.otp_assist_primary_color));
        } else {
            textView.setTextColor(Color.parseColor(this.w));
        }
    }

    public final void d(ChallengeNativeActivity challengeNativeActivity, UiCustomization uiCustomization, boolean z, boolean z2, com.google.android.gms.dynamic.d dVar) {
        BottomSheetButtonCustomization bottomSheetButtonCustomization;
        TextBoxCustomization textBoxCustomization;
        FontFamilyCustomization fontFamilyCustomization;
        String str;
        BottomSheetLabelCustomization bottomSheetLabelCustomization;
        this.E = new WeakReference(challengeNativeActivity);
        this.A = dVar;
        this.s = uiCustomization;
        this.C = z2;
        this.F = z;
        if (!this.f27258a) {
            a();
            com.google.android.material.bottomsheet.g gVar = new com.google.android.material.bottomsheet.g(challengeNativeActivity, com.wibmo.threeds2.sdk.i.trans_bg_dialog);
            this.b = gVar;
            if (this.G) {
                gVar.setContentView(com.wibmo.threeds2.sdk.f.bottom_sheet_otp_assist_payu_ui);
            } else {
                gVar.setContentView(com.wibmo.threeds2.sdk.f.bottom_sheet_otp_assist);
            }
        }
        this.b.setOnKeyListener(new i(this));
        this.f27262f = (LinearLayout) this.b.findViewById(com.wibmo.threeds2.sdk.d.bottom_sheet_layout);
        Button button = (Button) this.b.findViewById(com.wibmo.threeds2.sdk.d.btnSubmitOtpManual);
        this.f27259c = (EditText) this.b.findViewById(com.wibmo.threeds2.sdk.d.etEnterOtpEditTextSubmitOtp);
        this.f27260d = (RelativeLayout) this.b.findViewById(com.wibmo.threeds2.sdk.d.tapAnimationRelative);
        this.f27263g = (TextView) this.b.findViewById(com.wibmo.threeds2.sdk.d.tvWaitingForOtp);
        this.f27266j = (LinearLayout) this.b.findViewById(com.wibmo.threeds2.sdk.d.llProgressScreen);
        this.f27264h = (ProgressBar) this.b.findViewById(com.wibmo.threeds2.sdk.d.progress_bar);
        this.f27267k = (RelativeLayout) this.b.findViewById(com.wibmo.threeds2.sdk.d.rlManualOtpSubmit);
        this.f27265i = (FrameLayout) this.b.findViewById(com.wibmo.threeds2.sdk.d.otpTapPauseFrameLayout);
        this.f27269m = (TextView) this.b.findViewById(com.wibmo.threeds2.sdk.d.tvWaitingTimer);
        this.n = (TextView) this.b.findViewById(com.wibmo.threeds2.sdk.d.resentOtpTv);
        this.f27268l = (TextView) this.b.findViewById(com.wibmo.threeds2.sdk.d.tvTitleText);
        this.p = (RelativeLayout) this.b.findViewById(com.wibmo.threeds2.sdk.d.waitingForOtpTimer);
        this.q = (RelativeLayout) this.b.findViewById(com.wibmo.threeds2.sdk.d.rlmerchanntDetailsLayout);
        RelativeLayout relativeLayout = (RelativeLayout) this.b.findViewById(com.wibmo.threeds2.sdk.d.rlClose);
        LinearLayout linearLayout = (LinearLayout) this.b.findViewById(com.wibmo.threeds2.sdk.d.bottomTimerLL);
        this.o = (TextView) this.b.findViewById(com.wibmo.threeds2.sdk.d.tvClose);
        linearLayout.setVisibility(8);
        this.b.setCancelable(false);
        relativeLayout.setOnClickListener(new androidx.appcompat.app.c(this, 5));
        this.f27266j.setVisibility(8);
        this.f27267k.setVisibility(8);
        this.f27260d.setVisibility(8);
        this.n.setEnabled(false);
        this.n.setTextColor(challengeNativeActivity.getResources().getColor(com.wibmo.threeds2.sdk.b.color_resend_button_text));
        this.q.setVisibility(8);
        this.f27259c.setText("");
        BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y(this.f27262f);
        this.f27261e = bottomSheetBehaviorY;
        bottomSheetBehaviorY.H(false);
        this.f27261e.L(3);
        this.b.setOnDismissListener(new androidx.fragment.app.m(this, 1));
        TextView textView = this.n;
        if (z) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        int integer = challengeNativeActivity.getResources().getInteger(com.wibmo.threeds2.sdk.e.headerTextSize);
        int integer2 = challengeNativeActivity.getResources().getInteger(com.wibmo.threeds2.sdk.e.infoTextSize);
        UiCustomization uiCustomization2 = this.s;
        if (uiCustomization2 != null && (bottomSheetLabelCustomization = uiCustomization2.f27210d) != null) {
            int i2 = bottomSheetLabelCustomization.f27179c;
            if (i2 != -1) {
                integer = 25;
                if (i2 <= 25) {
                    integer = i2;
                }
            }
            int i3 = bottomSheetLabelCustomization.b;
            if (i3 != -1) {
                integer2 = i3 > 20 ? 20 : i3;
            }
        }
        this.f27268l.setTextSize(integer);
        this.n.setTextSize(integer2);
        UiCustomization uiCustomization3 = this.s;
        if (uiCustomization3 != null && (fontFamilyCustomization = uiCustomization3.f27213g) != null && (str = fontFamilyCustomization.b) != null) {
            this.t = str;
        }
        this.f27268l.setTypeface(t.b(challengeNativeActivity, this.t, 1));
        this.f27263g.setTypeface(t.b(challengeNativeActivity, this.t, 0));
        this.f27269m.setTypeface(t.b(challengeNativeActivity, this.t, 0));
        button.setTypeface(t.b(challengeNativeActivity, this.t, 0));
        this.n.setTypeface(t.b(challengeNativeActivity, this.t, 0));
        this.o.setTypeface(t.b(challengeNativeActivity, this.t, 0));
        challengeNativeActivity.getString(com.wibmo.threeds2.sdk.h.avenirNextFontName);
        String string = challengeNativeActivity.getString(com.wibmo.threeds2.sdk.h.avenirNextFontName);
        if (uiCustomization != null) {
            UiCustomization uiCustomization4 = this.s;
            LabelCustomization labelCustomization = uiCustomization4.f27208a;
            TextBoxCustomization textBoxCustomization2 = uiCustomization4.f27212f;
        }
        this.f27259c.setTypeface(t.c(challengeNativeActivity, string, 0, this.t));
        this.f27268l.setTypeface(t.c(challengeNativeActivity, string, 1, this.t));
        String string2 = challengeNativeActivity.getString(com.wibmo.threeds2.sdk.b.color_button_bg);
        String string3 = challengeNativeActivity.getString(com.wibmo.threeds2.sdk.b.color_button_text);
        int integer3 = challengeNativeActivity.getResources().getInteger(com.wibmo.threeds2.sdk.e.infoTextSize);
        challengeNativeActivity.getString(com.wibmo.threeds2.sdk.h.avenirNextFontName);
        String strName = UiCustomization.ButtonTextTransformType.UPPER_CASE.name();
        UiCustomization uiCustomization5 = this.s;
        if (uiCustomization5 != null && (textBoxCustomization = uiCustomization5.f27212f) != null) {
            String str2 = !this.G ? "#8E8E8E" : "#717D7B";
            int i4 = textBoxCustomization.b;
            if (i4 == -1) {
                i4 = 16;
            } else if (i4 > 20) {
                i4 = 20;
            }
            String str3 = textBoxCustomization.f27214a;
            if (str3 != null && b(str3)) {
                str2 = textBoxCustomization.f27214a;
            }
            int i5 = textBoxCustomization.f27204e;
            if (i5 == -1) {
                i5 = -1;
            }
            int i6 = textBoxCustomization.f27202c;
            if (i6 == -1) {
                i6 = -1;
            }
            String str4 = textBoxCustomization.f27203d;
            String str5 = (str4 == null || !b(str4)) ? "#cccccc" : textBoxCustomization.f27203d;
            GradientDrawable gradientDrawable = new GradientDrawable();
            if (i6 != -1) {
                if (i5 > 0) {
                    gradientDrawable.setCornerRadius(i5);
                }
                gradientDrawable.setStroke(i6, Color.parseColor(str5));
                this.f27259c.setBackground(gradientDrawable);
            }
            this.f27259c.setTextColor(Color.parseColor(str2));
            this.f27259c.setTextSize(i4);
        }
        UiCustomization uiCustomization6 = this.s;
        int i7 = 4;
        if (uiCustomization6 != null && (bottomSheetButtonCustomization = uiCustomization6.f27209c) != null) {
            String str6 = bottomSheetButtonCustomization.f27175c;
            if (str6 != null && b(str6)) {
                string2 = bottomSheetButtonCustomization.f27175c;
                this.u = string2;
            }
            String str7 = bottomSheetButtonCustomization.f27214a;
            if (str7 != null && b(str7)) {
                string3 = bottomSheetButtonCustomization.f27214a;
                this.v = string3;
            }
            String str8 = bottomSheetButtonCustomization.f27177e;
            if (str8 != null && b(str8)) {
                this.w = bottomSheetButtonCustomization.f27177e;
            }
            int i8 = bottomSheetButtonCustomization.f27176d;
            i7 = i8 != -1 ? i8 : 4;
            int i9 = bottomSheetButtonCustomization.b;
            if (i9 != -1) {
                integer3 = i9 <= 20 ? i9 : 20;
            }
            String str9 = bottomSheetButtonCustomization.f27178f;
            if (str9 != null) {
                strName = str9;
            }
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(TypedValue.applyDimension(1, i7, challengeNativeActivity.getResources().getDisplayMetrics()));
        gradientDrawable2.setColor(Color.parseColor(string2));
        button.setBackground(gradientDrawable2);
        if (button.getText() != null && !button.getText().toString().isEmpty()) {
            button.setText(t.d(strName, button.getText().toString()));
        }
        button.setTextColor(Color.parseColor(string3));
        button.setTextSize(integer3);
        button.setOnClickListener(new j(this, challengeNativeActivity, dVar, 0));
        this.y = new k(this, challengeNativeActivity);
        this.f27269m.setOnClickListener(new com.afollestad.materialdialogs.internal.button.a(this, challengeNativeActivity));
        new Handler();
        this.f27266j.setVisibility(8);
        this.p.setVisibility(0);
        this.f27269m.setVisibility(0);
        this.q.setVisibility(0);
        k kVar = this.y;
        if (kVar == null || this.H) {
            if (kVar != null) {
                kVar.cancel();
            }
            this.n.setEnabled(true);
            c(challengeNativeActivity);
            this.f27260d.setVisibility(8);
            this.f27267k.setVisibility(0);
            this.p.setVisibility(8);
            this.f27268l.setText("Submit OTP");
        } else {
            kVar.start();
        }
        this.n.setOnClickListener(new j(this, challengeNativeActivity, dVar, 1));
        this.f27259c.addTextChangedListener(new l(dVar, 0));
        this.b.show();
    }
}
