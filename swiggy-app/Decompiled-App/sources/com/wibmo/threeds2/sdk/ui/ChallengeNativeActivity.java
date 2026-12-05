package com.wibmo.threeds2.sdk.ui;

import android.R;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.v;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.foundation.gestures.n1;
import androidx.core.view.e1;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.recyclerview.widget.w;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.otpparser.OtpCallback;
import com.payu.otpparser.OtpParser;
import com.payu.threedsbase.constants.APIConstants;
import com.swiggy.assure.v1.x0;
import com.wibmo.threeds2.sdk.cfg.ButtonCustomization;
import com.wibmo.threeds2.sdk.cfg.ConfigParameters;
import com.wibmo.threeds2.sdk.cfg.ErrorMessage;
import com.wibmo.threeds2.sdk.cfg.FontFamilyCustomization;
import com.wibmo.threeds2.sdk.cfg.LabelCustomization;
import com.wibmo.threeds2.sdk.cfg.TextBoxCustomization;
import com.wibmo.threeds2.sdk.cfg.ToolbarCustomization;
import com.wibmo.threeds2.sdk.cfg.UiCustomization;
import com.wibmo.threeds2.sdk.error.SDKRuntimeException;
import com.wibmo.threeds2.sdk.event.ACSPageEvents;
import com.wibmo.threeds2.sdk.pojo.CReq;
import com.wibmo.threeds2.sdk.pojo.CRes;
import com.wibmo.threeds2.sdk.pojo.ErrorMessages;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class ChallengeNativeActivity extends a implements OtpCallback {
    public TextView A;
    public TextView B;
    public ImageView C;
    public OtpParser C1;
    public TextView D;
    public TextView E;
    public SDKEditText F;
    public EditText G;
    public TextView H;
    public RelativeLayout I;
    public RadioGroup J;
    public Button K;
    public Button L;
    public Button M;
    public TextView N;
    public ImageView O;
    public TextView P;
    public TextView Q;
    public ImageView R;
    public TextView S;
    public View T;
    public View U;
    public boolean U1;
    public LinearLayout V;
    public View W;
    public View X;
    public ConfigParameters X1;
    public SwitchCompat Y;
    public TextView Z;
    public boolean a2;
    public boolean b2;
    public LinearLayout c0;
    public LinearLayout j2;
    public LinearLayout k2;
    public LinearLayout l2;
    public TextView m2;
    public TextView n2;
    public TextView o2;
    public LinearLayout p0;
    public boolean p1;
    public TextView p2;
    public TextView q2;
    public TextView r2;
    public TextView s2;
    public ImageView t2;
    public m u2;
    public long v2;
    public long w2;
    public boolean x1;
    public ImageView y;
    public UiCustomization y1;
    public ImageView z;
    public boolean A0 = false;
    public boolean C0 = false;
    public boolean c1 = false;
    public boolean e1 = false;
    public boolean g1 = false;
    public final com.google.android.exoplayer2.extractor.m A1 = new com.google.android.exoplayer2.extractor.m();
    public boolean T1 = false;
    public String V1 = "";
    public String W1 = "";
    public Boolean Y1 = Boolean.FALSE;
    public final int Z1 = 4;
    public String c2 = "";
    public String d2 = "";
    public String e2 = "OTP has been sent to your registered mobile number";
    public String f2 = "OTP has been resent to your registered mobile number";
    public String g2 = "Limit has been exceeded to send OTP. Please retry with latest OTP or initiate a new payment";
    public String h2 = "SUBMIT";
    public String i2 = "RESEND";

    public static boolean S0(String str) {
        return Pattern.compile("^#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})$").matcher(str).matches();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0087  */
    /* JADX WARN: Code duplicated, block: B:230:0x061e  */
    /* JADX WARN: Code duplicated, block: B:233:0x072c  */
    /* JADX WARN: Code duplicated, block: B:235:0x0732  */
    /* JADX WARN: Code duplicated, block: B:253:0x0764  */
    /* JADX WARN: Code duplicated, block: B:261:0x0779  */
    /* JADX WARN: Code duplicated, block: B:262:0x077b  */
    /* JADX WARN: Code duplicated, block: B:265:0x0789  */
    /* JADX WARN: Code duplicated, block: B:267:0x0798  */
    /* JADX WARN: Code duplicated, block: B:269:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:272:0x07a9 A[Catch: Exception -> 0x07cd, TRY_LEAVE, TryCatch #0 {Exception -> 0x07cd, blocks: (B:270:0x07a3, B:272:0x07a9), top: B:457:0x07a3 }] */
    /* JADX WARN: Code duplicated, block: B:281:0x080f  */
    /* JADX WARN: Code duplicated, block: B:284:0x0851  */
    /* JADX WARN: Code duplicated, block: B:289:0x0891  */
    /* JADX WARN: Code duplicated, block: B:291:0x0897  */
    /* JADX WARN: Code duplicated, block: B:292:0x08a9  */
    /* JADX WARN: Code duplicated, block: B:295:0x08b9  */
    /* JADX WARN: Code duplicated, block: B:300:0x08f8  */
    /* JADX WARN: Code duplicated, block: B:303:0x0913  */
    /* JADX WARN: Code duplicated, block: B:306:0x0942  */
    /* JADX WARN: Code duplicated, block: B:309:0x094f  */
    /* JADX WARN: Code duplicated, block: B:310:0x0958  */
    /* JADX WARN: Code duplicated, block: B:313:0x0988  */
    /* JADX WARN: Code duplicated, block: B:335:0x09c3  */
    /* JADX WARN: Code duplicated, block: B:338:0x09ed  */
    /* JADX WARN: Code duplicated, block: B:339:0x09f5  */
    /* JADX WARN: Code duplicated, block: B:342:0x0a1f  */
    /* JADX WARN: Code duplicated, block: B:348:0x0a3b A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:351:0x0a48  */
    /* JADX WARN: Code duplicated, block: B:352:0x0a4c  */
    /* JADX WARN: Code duplicated, block: B:355:0x0a8a  */
    /* JADX WARN: Code duplicated, block: B:356:0x0a9f  */
    /* JADX WARN: Code duplicated, block: B:359:0x0ab4  */
    /* JADX WARN: Code duplicated, block: B:385:0x0afa  */
    /* JADX WARN: Code duplicated, block: B:388:0x0b05  */
    /* JADX WARN: Code duplicated, block: B:390:0x0b0a  */
    /* JADX WARN: Code duplicated, block: B:391:0x0b22  */
    /* JADX WARN: Code duplicated, block: B:393:0x0b5b  */
    /* JADX WARN: Code duplicated, block: B:395:0x0b8a  */
    /* JADX WARN: Code duplicated, block: B:398:0x0b9e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0130  */
    /* JADX WARN: Code duplicated, block: B:400:0x0ba4  */
    /* JADX WARN: Code duplicated, block: B:404:0x0bd9  */
    /* JADX WARN: Code duplicated, block: B:405:0x0be5  */
    /* JADX WARN: Code duplicated, block: B:408:0x0bf4  */
    /* JADX WARN: Code duplicated, block: B:442:0x0c99  */
    /* JADX WARN: Code duplicated, block: B:448:0x0cb0  */
    /* JADX WARN: Code duplicated, block: B:464:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:281:0x080f, please report this as an issue */
    @Override // com.wibmo.threeds2.sdk.ui.a
    public final void N0() throws JSONException {
        CRes cRes;
        String strA;
        String string;
        int iB;
        int iB2;
        int iB3;
        String str;
        float f2;
        float f3;
        String string2;
        String string3;
        String string4;
        int integer;
        String string5;
        String strName;
        UiCustomization uiCustomization;
        int i2;
        String strReplace;
        String str2;
        String string6;
        int i3;
        String str3;
        int i4;
        String string7;
        int integer2;
        UiCustomization uiCustomization2;
        String str4;
        Toolbar toolbar;
        TextView textView;
        ImageView imageView;
        String str5;
        float f4;
        String string8;
        String string9;
        int iB4;
        String string10;
        UiCustomization uiCustomization3;
        int i5;
        int i6;
        GradientDrawable gradientDrawable;
        CRes cRes2;
        CRes cRes3;
        boolean z;
        boolean z2;
        int i7;
        TextBoxCustomization textBoxCustomization;
        ToolbarCustomization toolbarCustomization;
        Button button;
        ButtonCustomization buttonCustomization;
        String str6;
        String str7;
        String str8;
        LabelCustomization labelCustomization;
        FontFamilyCustomization fontFamilyCustomization;
        String str9;
        CRes cRes4;
        m mVar;
        CRes cRes5;
        CRes cRes6 = this.f27239i;
        if (cRes6 != null) {
            cRes6.getAcsUiType();
            this.f27239i.getAcsCounterAtoS();
            O0(this.f27239i.getAcsUiType());
        } else {
            ErrorMessages errorMessages = this.f27240j;
            if (errorMessages != null) {
                errorMessages.getAcsTransID();
                this.f27240j.getErrorCode();
                String errorDescription = this.f27240j.getErrorDescription();
                this.f27240j.getErrorDetail();
                ErrorMessage errorMessage = new ErrorMessage(errorDescription);
                com.wibmo.threeds2.sdk.impl.e eVar = a.w;
                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = eVar.f27232g;
                if (eVar.f27229d == null) {
                    try {
                        eVar.h();
                    } catch (Exception e2) {
                        throw new SDKRuntimeException(e2.getMessage(), e2);
                    }
                }
                eVar.f27229d.getClass();
                aVar.U(new com.google.android.gms.dynamic.d(errorMessage, 11));
                finish();
            }
        }
        com.wibmo.threeds2.sdk.impl.e eVar2 = a.w;
        if (eVar2 != null) {
            eVar2.g();
            if (a.w.g().isEmpty()) {
                cRes = this.f27239i;
                if (cRes != null || cRes.getPsImage() == null) {
                    this.z.setImageBitmap(null);
                } else if (this.f27239i.getPsImage().getMedium() != null && !this.f27239i.getPsImage().getMedium().isEmpty()) {
                    AsyncTaskInstrumentation.execute(new com.facebook.q(this, this.z), this.f27239i.getPsImage().getMedium());
                } else if (this.f27239i.getPsImage().getHigh() != null && !this.f27239i.getPsImage().getHigh().isEmpty()) {
                    AsyncTaskInstrumentation.execute(new com.facebook.q(this, this.z), this.f27239i.getPsImage().getHigh());
                } else if (this.f27239i.getPsImage().getExtraHigh() != null && !this.f27239i.getPsImage().getExtraHigh().isEmpty()) {
                    AsyncTaskInstrumentation.execute(new com.facebook.q(this, this.z), this.f27239i.getPsImage().getExtraHigh());
                }
            } else {
                AsyncTaskInstrumentation.execute(new com.facebook.q(this, this.z), a.w.g());
            }
        } else {
            cRes = this.f27239i;
            if (cRes != null) {
                this.z.setImageBitmap(null);
            } else {
                this.z.setImageBitmap(null);
            }
        }
        CRes cRes7 = this.f27239i;
        if (cRes7 == null || cRes7.getIssuerImage() == null) {
            this.y.setImageBitmap(null);
        } else if (this.f27239i.getIssuerImage().getMedium() != null && !this.f27239i.getIssuerImage().getMedium().isEmpty()) {
            AsyncTaskInstrumentation.execute(new com.facebook.q(this, this.y), this.f27239i.getIssuerImage().getMedium());
        } else if (this.f27239i.getIssuerImage().getHigh() != null && !this.f27239i.getIssuerImage().getHigh().isEmpty()) {
            AsyncTaskInstrumentation.execute(new com.facebook.q(this, this.y), this.f27239i.getIssuerImage().getHigh());
        } else if (this.f27239i.getIssuerImage().getExtraHigh() != null && !this.f27239i.getIssuerImage().getExtraHigh().isEmpty()) {
            AsyncTaskInstrumentation.execute(new com.facebook.q(this, this.y), this.f27239i.getIssuerImage().getExtraHigh());
        }
        CRes cRes8 = this.f27239i;
        if (cRes8 != null) {
            this.A.setText(cRes8.getChallengeInfoHeader());
        }
        CRes cRes9 = this.f27239i;
        int i8 = 8;
        if (cRes9 == null || cRes9.getChallengeInfoText() == null || this.f27239i.getChallengeInfoText().isEmpty()) {
            CRes cRes10 = this.f27239i;
            if (cRes10 != null) {
                this.B.setText(cRes10.getChallengeInfoText());
            }
        } else {
            this.B.setText(Html.fromHtml(this.f27239i.getChallengeInfoText(), 63));
            if (this.a2 && !this.f27239i.getAcsCounterAtoS().equals("000")) {
                this.o2.setText(Html.fromHtml(this.f27239i.getChallengeInfoText(), 63));
                if (this.f27239i.getChallengeInfoTextIndicator() == null || this.f27239i.getChallengeInfoTextIndicator().equals(APIConstants.CHALLENGE_SUCCESS_VALUE)) {
                    if (this.g1 && this.f27239i.getChallengeInfoTextIndicator() != null && this.f27239i.getChallengeInfoTextIndicator().equals(APIConstants.CHALLENGE_SUCCESS_VALUE)) {
                        this.t2.setVisibility(0);
                    } else {
                        this.t2.setVisibility(8);
                    }
                    com.wibmo.threeds2.sdk.impl.e eVar3 = a.w;
                    if (eVar3 != null) {
                        int i9 = eVar3.y;
                        eVar3.getClass();
                        if (i9 == 3) {
                            this.t2.setVisibility(0);
                        }
                    }
                } else {
                    this.t2.setVisibility(8);
                }
            }
            if (this.a2) {
                TextView textView2 = this.o2;
                String str10 = this.e2;
                textView2.setText((str10 == null || str10.isEmpty()) ? getResources().getString(com.wibmo.threeds2.sdk.h.default_challenge_info_text) : this.e2);
            }
        }
        if (this.a2 && ((cRes5 = this.f27239i) == null || cRes5.getAcsUiType().equals("01"))) {
            this.B.setVisibility(8);
        } else {
            this.B.setVisibility(0);
        }
        CRes cRes11 = this.f27239i;
        if (cRes11 != null && !cRes11.getAcsUiType().equals("01") && (mVar = this.u2) != null) {
            mVar.a();
        }
        CRes cRes12 = this.f27239i;
        if (cRes12 != null) {
            this.D.setText(cRes12.getChallengeAddInfo());
        }
        CRes cRes13 = this.f27239i;
        if (cRes13 == null || cRes13.getChallengeInfoLabel() == null || this.f27239i.getChallengeInfoLabel().isEmpty()) {
            this.E.setVisibility(8);
        } else {
            this.E.setText(this.f27239i.getChallengeInfoLabel());
            if (this.a2 && ((cRes4 = this.f27239i) == null || cRes4.getAcsUiType().equals("01"))) {
                this.E.setVisibility(8);
            } else {
                this.E.setVisibility(0);
            }
        }
        if (this.a2) {
            this.G.setText("");
        } else {
            this.F.setText("");
        }
        CRes cRes14 = this.f27239i;
        if (cRes14 != null) {
            this.K.setText(cRes14.getOobContinueLabel());
            if (!this.a2 || (str9 = this.h2) == null) {
                this.L.setText(this.f27239i.getSubmitAuthenticationLabel());
            } else if (!str9.isEmpty()) {
                this.L.setText(this.h2);
            }
        }
        CRes cRes15 = this.f27239i;
        int i10 = 2;
        if (cRes15 != null && cRes15.getWhitelistingInfoText() != null) {
            boolean zIsEmpty = this.f27239i.getWhitelistingInfoText().isEmpty();
            LinearLayout linearLayout = this.c0;
            if (zIsEmpty) {
                linearLayout.setVisibility(8);
                this.Y.setVisibility(8);
                this.Z.setVisibility(8);
            } else {
                linearLayout.setVisibility(0);
                this.Y.setVisibility(0);
                this.Z.setVisibility(0);
                this.Z.setText("" + this.f27239i.getWhitelistingInfoText());
                this.Y.setOnCheckedChangeListener(new androidx.databinding.adapters.a(this, i10));
            }
        }
        CRes cRes16 = this.f27239i;
        if (cRes16 != null) {
            this.N.setText(cRes16.getWhyInfoLabel());
        }
        CRes cRes17 = this.f27239i;
        if (cRes17 != null && cRes17.getExpandInfoLabel() != null && !this.f27239i.getExpandInfoLabel().isEmpty()) {
            this.Q.setText(Html.fromHtml(this.f27239i.getExpandInfoLabel(), 63));
        }
        this.Q.setOnClickListener(new d(this, 7));
        this.P.setOnClickListener(new d(this, i8));
        CRes cRes18 = this.f27239i;
        if (cRes18 == null || cRes18.getChallengeInfoTextIndicator() == null || !APIConstants.CHALLENGE_SUCCESS_VALUE.equals(this.f27239i.getChallengeInfoTextIndicator())) {
            this.C.setVisibility(8);
            if (this.a2) {
                this.t2.setVisibility(8);
            }
        } else {
            boolean z3 = this.a2;
            ImageView imageView2 = this.C;
            if (z3) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
            }
        }
        UiCustomization uiCustomization4 = this.y1;
        if (uiCustomization4 != null && (fontFamilyCustomization = uiCustomization4.f27213g) != null) {
            String str11 = fontFamilyCustomization.f27199a;
            if (str11 != null) {
                this.V1 = str11;
            }
            String str12 = fontFamilyCustomization.b;
            if (str12 != null) {
                this.W1 = str12;
            }
            if (str12 != null) {
                this.W1 = str12;
            }
        }
        String string11 = a.x.getString(com.wibmo.threeds2.sdk.h.avenirNextFontName);
        String string12 = a.x.getString(com.wibmo.threeds2.sdk.h.avenirNextFontName);
        int integer3 = a.x.getResources().getInteger(com.wibmo.threeds2.sdk.e.headerTextSize);
        a.x.getString(com.wibmo.threeds2.sdk.b.color_challenge_header);
        String strA2 = "#717D7B";
        if (this.a2) {
            strA = "#A4B0AD";
            string = "#717D7B";
        } else {
            strA = a.x.getString(com.wibmo.threeds2.sdk.b.color_challenge_info_text);
            string = a.x.getString(com.wibmo.threeds2.sdk.b.color_challenge_header);
        }
        String string13 = a.x.getString(com.wibmo.threeds2.sdk.b.color_challenge_info_lbl);
        String string14 = a.x.getString(com.wibmo.threeds2.sdk.b.color_expandable_info_text);
        int integer4 = a.x.getResources().getInteger(com.wibmo.threeds2.sdk.e.infoTextSize);
        int integer5 = a.x.getResources().getInteger(com.wibmo.threeds2.sdk.e.infoLabelSize);
        int integer6 = a.x.getResources().getInteger(com.wibmo.threeds2.sdk.e.expandableInfoTextSize);
        UiCustomization uiCustomization5 = this.y1;
        if (uiCustomization5 != null && (labelCustomization = uiCustomization5.f27208a) != null) {
            labelCustomization.getClass();
            int i11 = labelCustomization.f27201d;
            if (i11 != -1) {
                integer3 = 25;
                if (i11 <= 25) {
                    integer3 = i11;
                }
            }
            String str13 = labelCustomization.f27200c;
            if (str13 != null && S0(str13)) {
                string = labelCustomization.f27200c;
            }
            if (labelCustomization.f27214a != null && S0(labelCustomization.a())) {
                strA = labelCustomization.a();
                string13 = labelCustomization.a();
                string14 = labelCustomization.a();
            }
            if (labelCustomization.b() != -1) {
                iB3 = labelCustomization.b();
                if (iB3 > 20) {
                    iB3 = 20;
                }
                iB2 = labelCustomization.b();
                iB = labelCustomization.b();
            }
            String str14 = string14;
            str = strA;
            this.A.setTypeface(t.c(this, string11, 1, this.V1));
            f2 = integer3;
            this.A.setTextSize(f2);
            this.A.setTextColor(Color.parseColor(string));
            this.B.setTypeface(t.c(this, string12, 0, this.W1));
            f3 = iB3;
            this.B.setTextSize(f3);
            this.B.setTextColor(Color.parseColor(str));
            this.D.setTypeface(t.c(this, string12, 0, this.W1));
            this.D.setTextSize(f3);
            this.D.setTextColor(Color.parseColor(str));
            this.E.setTypeface(t.c(this, string12, 1, this.V1));
            this.E.setTextSize(iB2);
            this.E.setTextColor(Color.parseColor(string13));
            this.N.setTypeface(t.c(this, string12, 0, this.W1));
            float f5 = iB;
            this.N.setTextSize(f5);
            this.N.setTextColor(Color.parseColor(str14));
            this.P.setTypeface(t.c(this, string12, 0, this.W1));
            this.P.setTextSize(f5);
            this.P.setTextColor(Color.parseColor(str14));
            this.Q.setTypeface(t.c(this, string12, 0, this.W1));
            this.Q.setTextSize(f5);
            this.Q.setTextColor(Color.parseColor(str14));
            this.S.setTypeface(t.c(this, string12, 0, this.W1));
            this.S.setTextSize(f5);
            this.S.setTextColor(Color.parseColor(str14));
            if (this.a2) {
                this.q2.setTypeface(t.c(this, string11, 0, this.W1));
                this.q2.setTextSize(f2);
                this.q2.setTextColor(Color.parseColor(string));
                this.n2.setTypeface(t.c(this, string11, 0, this.W1));
                this.n2.setTextSize(f2);
                this.n2.setTextColor(Color.parseColor(string));
                this.o2.setTypeface(t.c(this, string12, 0, this.W1));
                this.o2.setTextSize(f3);
                this.o2.setTextColor(Color.parseColor(str));
                this.p2.setTypeface(t.c(this, string11, 0, this.W1));
                this.p2.setTextSize(f2);
                this.p2.setTextColor(Color.parseColor(string));
                this.H.setTextSize(f3);
                this.G.setTypeface(t.c(this, string12, 0, this.W1));
                this.r2.setTypeface(t.c(this, string12, 0, this.W1));
                this.r2.setTextSize(f3);
                this.r2.setTextColor(Color.parseColor(str));
                this.m2.setTypeface(t.c(this, string12, 0, this.W1));
                this.m2.setTextSize(f3);
                this.m2.setTextColor(Color.parseColor(str));
                this.s2.setTypeface(t.c(this, string12, 0, this.W1));
                this.s2.setTextSize(f3);
                this.s2.setTextColor(Color.parseColor(str));
            }
            ImageView imageView3 = this.O;
            int color = Color.parseColor(str14);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            imageView3.setColorFilter(color, mode);
            this.R.setColorFilter(Color.parseColor(str14), mode);
            string2 = getString(com.wibmo.threeds2.sdk.b.color_button_bg);
            a.x.getString(com.wibmo.threeds2.sdk.h.default_blue);
            string3 = a.x.getString(com.wibmo.threeds2.sdk.b.color_button_text);
            string4 = a.x.getString(com.wibmo.threeds2.sdk.b.color_resend_button_text);
            integer = a.x.getResources().getInteger(com.wibmo.threeds2.sdk.e.infoTextSize);
            string5 = a.x.getString(com.wibmo.threeds2.sdk.h.avenirNextFontName);
            strName = UiCustomization.ButtonTextTransformType.DEFAULT.name();
            uiCustomization = this.y1;
            if (uiCustomization != null) {
                UiCustomization.ButtonType buttonType = UiCustomization.ButtonType.VERIFY;
                buttonCustomization = uiCustomization.b;
                if (buttonCustomization != null) {
                    str6 = buttonCustomization.f27180c;
                    if (str6 != null && S0(str6)) {
                        string2 = buttonCustomization.f27180c;
                    }
                    if (buttonCustomization.a() != null && S0(buttonCustomization.a())) {
                        string3 = buttonCustomization.a();
                    }
                    str7 = buttonCustomization.f27182e;
                    if (str7 != null && S0(str7)) {
                        string4 = buttonCustomization.f27182e;
                    }
                    i2 = buttonCustomization.f27181d;
                    if (i2 == -1) {
                        i2 = 4;
                    }
                    if (buttonCustomization.b() != -1 && (integer = buttonCustomization.b()) > 20) {
                        integer = 20;
                    }
                    str8 = buttonCustomization.f27183f;
                    if (str8 != null) {
                        strName = str8;
                    }
                } else {
                    i2 = 4;
                }
            } else {
                i2 = 4;
            }
            strReplace = string2.replace(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, "");
            if (strReplace.length() > 6) {
                str2 = string3;
                if (strReplace.length() == 3) {
                    string6 = "";
                    i3 = 0;
                    while (i3 < strReplace.length()) {
                        try {
                            StringBuilder sb = new StringBuilder();
                            sb.append(string6);
                            int i12 = i3 + 1;
                            str3 = string4;
                            try {
                                sb.append(strReplace.substring(i3, i12));
                                sb.append(strReplace.substring(i3, i12));
                                string6 = sb.toString();
                                i3 = i12;
                                string4 = str3;
                            } catch (Exception unused) {
                                strReplace = ComposeSessionReplayConstants.Defaults.DEFAULT_TEXT_COLOR;
                                GradientDrawable gradientDrawable2 = new GradientDrawable();
                                gradientDrawable2.setCornerRadius(TypedValue.applyDimension(1, i2, getResources().getDisplayMetrics()));
                                gradientDrawable2.setColor(Color.parseColor(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX + strReplace));
                                i4 = Build.VERSION.SDK_INT;
                                this.L.setBackground(gradientDrawable2);
                                this.K.setBackground(gradientDrawable2);
                                if (this.a2) {
                                    Window window = a.x.getWindow();
                                    window.clearFlags(67108864);
                                    window.addFlags(Integer.MIN_VALUE);
                                    window.setStatusBarColor(Color.parseColor(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX + strReplace));
                                    this.k2.setBackgroundColor(Color.parseColor("#1A" + strReplace));
                                }
                                if (this.L.getText() != null) {
                                    Button button2 = this.L;
                                    button2.setText(t.d(strName, button2.getText().toString()));
                                }
                                this.L.setTypeface(t.c(this, string12, 1, this.W1));
                                this.L.setTextColor(Color.parseColor(str2));
                                float f6 = integer;
                                this.L.setTextSize(f6);
                                if (this.a2) {
                                    button = this.L;
                                    if (i4 >= 28) {
                                        button.setTypeface(Typeface.create(t.c(this, string5, 1, this.W1), 800, false));
                                    } else {
                                        button.setTypeface(button.getTypeface(), 1);
                                    }
                                }
                                if (this.K.getText() != null) {
                                    Button button3 = this.K;
                                    button3.setText(t.d(strName, button3.getText().toString()));
                                }
                                this.K.setTextColor(Color.parseColor(str2));
                                this.K.setTextSize(f6);
                                this.K.setTypeface(t.c(this, string5, 1, this.W1));
                                if (this.a2) {
                                    Button button4 = this.M;
                                    button4.setText(t.d(strName, button4.getText().toString()));
                                } else {
                                    Button button5 = this.M;
                                    button5.setText(t.d(strName, button5.getText().toString()));
                                }
                                this.M.setTextColor(Color.parseColor(str3));
                                this.M.setTextSize(f6);
                                this.M.setTypeface(t.c(this, string5, 1, this.W1));
                                if (this.a2) {
                                    this.H.setTextColor(Color.parseColor(str3));
                                }
                                if (this.a2) {
                                    string7 = a.x.getString(com.wibmo.threeds2.sdk.b.color_white);
                                } else {
                                    string7 = a.x.getString(com.wibmo.threeds2.sdk.b.color_toolbar);
                                }
                                String string15 = a.x.getString(com.wibmo.threeds2.sdk.b.color_toolbar_title);
                                String string16 = a.x.getString(com.wibmo.threeds2.sdk.h.challenge_activity_title);
                                integer2 = a.x.getResources().getInteger(com.wibmo.threeds2.sdk.e.headerTextSize);
                                String string17 = a.x.getString(com.wibmo.threeds2.sdk.h.avenirNextFontName);
                                uiCustomization2 = this.y1;
                                if (uiCustomization2 != null) {
                                    str4 = "";
                                } else {
                                    str4 = "";
                                }
                                toolbar = (Toolbar) findViewById(com.wibmo.threeds2.sdk.d.toolbarCustom);
                                setSupportActionBar(toolbar);
                                TextView textView3 = (TextView) toolbar.findViewById(com.wibmo.threeds2.sdk.d.toolbarTextView);
                                textView = (TextView) toolbar.findViewById(com.wibmo.threeds2.sdk.d.toolbarCancel);
                                imageView = (ImageView) toolbar.findViewById(com.wibmo.threeds2.sdk.d.ivToolbarCancel);
                                str5 = string7;
                                if (this.a2) {
                                    toolbar.setBackgroundColor(Color.parseColor(in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR));
                                } else {
                                    toolbar.setBackgroundColor(Color.parseColor(str5));
                                }
                                textView3.setText(string16);
                                textView3.setTextColor(Color.parseColor(string15));
                                textView.setTextColor(Color.parseColor(string15));
                                f4 = integer2;
                                textView3.setTextSize(f4);
                                textView3.setTypeface(t.c(this, string17, 1, this.V1));
                                if (str4 != null) {
                                    textView.setVisibility(8);
                                    imageView.setVisibility(0);
                                } else {
                                    textView.setVisibility(8);
                                    imageView.setVisibility(0);
                                }
                                if (integer2 <= 13) {
                                    textView.setTextSize(f4);
                                } else {
                                    textView.setTextSize(integer2 - 2);
                                }
                                textView.setTypeface(t.c(this, string17, 1, this.V1));
                                textView.setOnClickListener(new d(this, 9));
                                imageView.setOnClickListener(new d(this, 0));
                                getSupportActionBar().m();
                                string8 = a.x.getString(com.wibmo.threeds2.sdk.h.avenirNextFontName);
                                string9 = a.x.getString(com.wibmo.threeds2.sdk.h.placeHolderText);
                                if (this.a2) {
                                    iB4 = 16;
                                } else {
                                    strA2 = a.x.getString(com.wibmo.threeds2.sdk.b.color_text_box_text);
                                    iB4 = a.x.getResources().getInteger(com.wibmo.threeds2.sdk.e.infoTextSize);
                                }
                                a.x.getString(com.wibmo.threeds2.sdk.h.textBoxBGColorGrey);
                                string10 = a.x.getString(com.wibmo.threeds2.sdk.h.textBoxBGColorGrey);
                                uiCustomization3 = this.y1;
                                if (uiCustomization3 != null) {
                                    i5 = -1;
                                    i6 = -1;
                                } else {
                                    i5 = -1;
                                    i6 = -1;
                                }
                                gradientDrawable = new GradientDrawable();
                                if (this.a2) {
                                    this.G.setHint(string9);
                                    this.G.setTextColor(Color.parseColor(strA2));
                                    this.G.setTextSize(iB4);
                                    this.H.setTypeface(t.c(this, string12, 1, this.W1));
                                    this.G.setTypeface(t.c(this, string8, 0, this.W1));
                                    if (i6 != -1) {
                                        gradientDrawable.setCornerRadius(i5);
                                        gradientDrawable.setStroke(i6, Color.parseColor(string10));
                                        this.I.setBackground(gradientDrawable);
                                    }
                                } else {
                                    if (i6 != -1) {
                                        gradientDrawable.setCornerRadius(i5);
                                        gradientDrawable.setStroke(i6, Color.parseColor(string10));
                                        this.F.setBackground(gradientDrawable);
                                        i7 = 0;
                                        this.F.setPadding(i6 + 30, 0, 0, 0);
                                    } else {
                                        i7 = 0;
                                        gradientDrawable.setCornerRadius(4.0f);
                                        gradientDrawable.setStroke(1, getResources().getColor(com.wibmo.threeds2.sdk.b.color_text_box_border));
                                        this.F.setBackground(gradientDrawable);
                                        this.F.setPadding(30, 0, 0, 0);
                                    }
                                    this.F.setTextColor(Color.parseColor(strA2));
                                    this.F.setTextSize(iB4);
                                    this.F.setTypeface(t.c(this, string8, i7, this.W1));
                                }
                                cRes2 = this.f27239i;
                                if (cRes2 != null) {
                                    if (cRes2.getWhyInfoLabel() != null) {
                                        this.f27239i.getWhyInfoLabel().getClass();
                                    }
                                    this.W.setVisibility(8);
                                    this.f27239i.getExpandInfoLabel();
                                    this.X.setVisibility(8);
                                }
                                this.W.setOnClickListener(new d(this, 1));
                                this.X.setOnClickListener(new d(this, i10));
                                if (this.a2) {
                                    this.G.setOnEditorActionListener(new e(this, 1));
                                } else {
                                    this.F.setOnEditorActionListener(new e(this, 0));
                                }
                                cRes3 = this.f27239i;
                                if (cRes3 == null) {
                                }
                            }
                        } catch (Exception unused2) {
                            str3 = string4;
                        }
                    }
                    str3 = string4;
                    strReplace = string6;
                }
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setCornerRadius(TypedValue.applyDimension(1, i2, getResources().getDisplayMetrics()));
                gradientDrawable3.setColor(Color.parseColor(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX + strReplace));
                i4 = Build.VERSION.SDK_INT;
                this.L.setBackground(gradientDrawable3);
                this.K.setBackground(gradientDrawable3);
                if (this.a2) {
                    Window window2 = a.x.getWindow();
                    window2.clearFlags(67108864);
                    window2.addFlags(Integer.MIN_VALUE);
                    window2.setStatusBarColor(Color.parseColor(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX + strReplace));
                    this.k2.setBackgroundColor(Color.parseColor("#1A" + strReplace));
                }
                if (this.L.getText() != null && !this.L.getText().toString().isEmpty()) {
                    Button button6 = this.L;
                    button6.setText(t.d(strName, button6.getText().toString()));
                }
                this.L.setTypeface(t.c(this, string12, 1, this.W1));
                this.L.setTextColor(Color.parseColor(str2));
                float f7 = integer;
                this.L.setTextSize(f7);
                if (this.a2) {
                    button = this.L;
                    if (i4 >= 28) {
                        button.setTypeface(Typeface.create(t.c(this, string5, 1, this.W1), 800, false));
                    } else {
                        button.setTypeface(button.getTypeface(), 1);
                    }
                }
                if (this.K.getText() != null && !this.K.getText().toString().isEmpty()) {
                    Button button7 = this.K;
                    button7.setText(t.d(strName, button7.getText().toString()));
                }
                this.K.setTextColor(Color.parseColor(str2));
                this.K.setTextSize(f7);
                this.K.setTypeface(t.c(this, string5, 1, this.W1));
                if (this.a2 || TextUtils.isEmpty(this.i2)) {
                    Button button8 = this.M;
                    button8.setText(t.d(strName, button8.getText().toString()));
                } else {
                    this.H.setText(this.i2);
                    this.H.setText(t.d(strName, this.i2));
                }
                this.M.setTextColor(Color.parseColor(str3));
                this.M.setTextSize(f7);
                this.M.setTypeface(t.c(this, string5, 1, this.W1));
                if (this.a2) {
                    this.H.setTextColor(Color.parseColor(str3));
                }
                if (this.a2) {
                    string7 = a.x.getString(com.wibmo.threeds2.sdk.b.color_toolbar);
                } else {
                    string7 = a.x.getString(com.wibmo.threeds2.sdk.b.color_white);
                }
                String string18 = a.x.getString(com.wibmo.threeds2.sdk.b.color_toolbar_title);
                String string19 = a.x.getString(com.wibmo.threeds2.sdk.h.challenge_activity_title);
                integer2 = a.x.getResources().getInteger(com.wibmo.threeds2.sdk.e.headerTextSize);
                String string110 = a.x.getString(com.wibmo.threeds2.sdk.h.avenirNextFontName);
                uiCustomization2 = this.y1;
                if (uiCustomization2 != null || (toolbarCustomization = uiCustomization2.f27211e) == null) {
                    str4 = "";
                } else {
                    String str15 = toolbarCustomization.f27205c;
                    if (str15 != null && S0(str15)) {
                        string7 = toolbarCustomization.f27205c;
                    }
                    String str16 = toolbarCustomization.f27206d;
                    if (str16 != null) {
                        string19 = str16;
                    }
                    str4 = toolbarCustomization.f27207e;
                    if (str4 == null) {
                        str4 = "";
                    }
                    if (toolbarCustomization.a() != null && S0(toolbarCustomization.a())) {
                        string18 = toolbarCustomization.a();
                    }
                    if (toolbarCustomization.b() != -1) {
                        integer2 = toolbarCustomization.b();
                    }
                }
                toolbar = (Toolbar) findViewById(com.wibmo.threeds2.sdk.d.toolbarCustom);
                setSupportActionBar(toolbar);
                TextView textView4 = (TextView) toolbar.findViewById(com.wibmo.threeds2.sdk.d.toolbarTextView);
                textView = (TextView) toolbar.findViewById(com.wibmo.threeds2.sdk.d.toolbarCancel);
                imageView = (ImageView) toolbar.findViewById(com.wibmo.threeds2.sdk.d.ivToolbarCancel);
                str5 = string7;
                if (this.a2) {
                    toolbar.setBackgroundColor(Color.parseColor(str5));
                } else {
                    toolbar.setBackgroundColor(Color.parseColor(in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR));
                }
                textView4.setText(string19);
                textView4.setTextColor(Color.parseColor(string18));
                textView.setTextColor(Color.parseColor(string18));
                f4 = integer2;
                textView4.setTextSize(f4);
                textView4.setTypeface(t.c(this, string110, 1, this.V1));
                if (str4 != null || str4.isEmpty() || this.a2) {
                    textView.setVisibility(8);
                    imageView.setVisibility(0);
                } else {
                    textView.setText(str4);
                    textView.setVisibility(0);
                }
                if (integer2 <= 13) {
                    textView.setTextSize(f4);
                } else {
                    textView.setTextSize(integer2 - 2);
                }
                textView.setTypeface(t.c(this, string110, 1, this.V1));
                textView.setOnClickListener(new d(this, 9));
                imageView.setOnClickListener(new d(this, 0));
                getSupportActionBar().m();
                string8 = a.x.getString(com.wibmo.threeds2.sdk.h.avenirNextFontName);
                string9 = a.x.getString(com.wibmo.threeds2.sdk.h.placeHolderText);
                if (this.a2) {
                    strA2 = a.x.getString(com.wibmo.threeds2.sdk.b.color_text_box_text);
                    iB4 = a.x.getResources().getInteger(com.wibmo.threeds2.sdk.e.infoTextSize);
                } else {
                    iB4 = 16;
                }
                a.x.getString(com.wibmo.threeds2.sdk.h.textBoxBGColorGrey);
                string10 = a.x.getString(com.wibmo.threeds2.sdk.h.textBoxBGColorGrey);
                uiCustomization3 = this.y1;
                if (uiCustomization3 != null || (textBoxCustomization = uiCustomization3.f27212f) == null) {
                    i5 = -1;
                    i6 = -1;
                } else {
                    textBoxCustomization.getClass();
                    if (textBoxCustomization.b() != -1 && (iB4 = textBoxCustomization.b()) > 20) {
                        iB4 = 20;
                    }
                    if (textBoxCustomization.a() != null && S0(textBoxCustomization.a())) {
                        strA2 = textBoxCustomization.a();
                    }
                    i5 = textBoxCustomization.f27204e;
                    if (i5 == -1) {
                        i5 = -1;
                    }
                    int i13 = textBoxCustomization.f27202c;
                    if (i13 == -1) {
                        i13 = -1;
                    }
                    String str17 = textBoxCustomization.f27203d;
                    if (str17 != null && S0(str17)) {
                        string10 = textBoxCustomization.f27203d;
                    }
                    i6 = i13;
                }
                gradientDrawable = new GradientDrawable();
                if (this.a2) {
                    if (i6 != -1) {
                        gradientDrawable.setCornerRadius(i5);
                        gradientDrawable.setStroke(i6, Color.parseColor(string10));
                        this.F.setBackground(gradientDrawable);
                        i7 = 0;
                        this.F.setPadding(i6 + 30, 0, 0, 0);
                    } else {
                        i7 = 0;
                        gradientDrawable.setCornerRadius(4.0f);
                        gradientDrawable.setStroke(1, getResources().getColor(com.wibmo.threeds2.sdk.b.color_text_box_border));
                        this.F.setBackground(gradientDrawable);
                        this.F.setPadding(30, 0, 0, 0);
                    }
                    this.F.setTextColor(Color.parseColor(strA2));
                    this.F.setTextSize(iB4);
                    this.F.setTypeface(t.c(this, string8, i7, this.W1));
                } else {
                    this.G.setHint(string9);
                    this.G.setTextColor(Color.parseColor(strA2));
                    this.G.setTextSize(iB4);
                    this.H.setTypeface(t.c(this, string12, 1, this.W1));
                    this.G.setTypeface(t.c(this, string8, 0, this.W1));
                    if (i6 != -1) {
                        gradientDrawable.setCornerRadius(i5);
                        gradientDrawable.setStroke(i6, Color.parseColor(string10));
                        this.I.setBackground(gradientDrawable);
                    }
                }
                cRes2 = this.f27239i;
                if (cRes2 != null) {
                    if (cRes2.getWhyInfoLabel() != null) {
                        this.f27239i.getWhyInfoLabel().getClass();
                    }
                    this.W.setVisibility(8);
                    this.f27239i.getExpandInfoLabel();
                    this.X.setVisibility(8);
                }
                this.W.setOnClickListener(new d(this, 1));
                this.X.setOnClickListener(new d(this, i10));
                if (this.a2) {
                    this.F.setOnEditorActionListener(new e(this, 0));
                } else {
                    this.G.setOnEditorActionListener(new e(this, 1));
                }
                cRes3 = this.f27239i;
                if (cRes3 == null && cRes3.getAcsUiType() != null && this.f27239i.getAcsUiType().equals("01")) {
                    if (this.u2 == null) {
                        m mVar2 = new m();
                        mVar2.f27258a = false;
                        mVar2.r = false;
                        mVar2.t = "";
                        mVar2.u = "";
                        mVar2.v = "";
                        mVar2.w = "";
                        mVar2.x = 4;
                        mVar2.z = 10L;
                        z = true;
                        mVar2.G = true;
                        this.u2 = mVar2;
                    } else {
                        z = true;
                    }
                    if (!this.X1.f27189e || this.e1) {
                        return;
                    }
                    CRes cRes19 = this.f27239i;
                    if (cRes19 != null && this.c1 && cRes19.getChallengeCompletionInd() != null && !this.f27239i.getChallengeCompletionInd().isEmpty()) {
                        this.c1 = false;
                        if (!this.f27239i.getChallengeCompletionInd().equalsIgnoreCase("N") && this.f27239i.getChallengeCompletionInd().equalsIgnoreCase(APIConstants.CHALLENGE_SUCCESS_VALUE) && this.f27239i.getTransStatus() != null && !this.f27239i.getTransStatus().isEmpty()) {
                            this.f27239i.getTransStatus().equalsIgnoreCase(APIConstants.CHALLENGE_SUCCESS_VALUE);
                        }
                    }
                    com.wibmo.threeds2.sdk.impl.e eVar4 = a.w;
                    if (eVar4 != null) {
                        int i14 = eVar4.y;
                        eVar4.getClass();
                        if (i14 >= 3) {
                            z2 = false;
                        } else if (this.f27239i.getResendInformationLabel() != null || this.f27239i.getResendInformationLabel().isEmpty()) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                    } else if (this.f27239i.getResendInformationLabel() != null) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    this.u2.G = this.a2;
                    this.u2.H = this.U1;
                    if (this.X1 != null && this.Z1 <= 0) {
                        this.u2.x = 0;
                    }
                    this.u2.d(this, this.y1, z2, this.X1.f27188d, new com.google.android.gms.dynamic.d(this, 12));
                    return;
                }
                return;
            }
            str2 = string3;
            strReplace = strReplace.replace(strReplace.substring(0, 1), "");
            str3 = string4;
            GradientDrawable gradientDrawable4 = new GradientDrawable();
            gradientDrawable4.setCornerRadius(TypedValue.applyDimension(1, i2, getResources().getDisplayMetrics()));
            gradientDrawable4.setColor(Color.parseColor(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX + strReplace));
            i4 = Build.VERSION.SDK_INT;
            this.L.setBackground(gradientDrawable4);
            this.K.setBackground(gradientDrawable4);
            if (this.a2) {
                Window window3 = a.x.getWindow();
                window3.clearFlags(67108864);
                window3.addFlags(Integer.MIN_VALUE);
                window3.setStatusBarColor(Color.parseColor(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX + strReplace));
                this.k2.setBackgroundColor(Color.parseColor("#1A" + strReplace));
            }
            if (this.L.getText() != null) {
                Button button9 = this.L;
                button9.setText(t.d(strName, button9.getText().toString()));
            }
            this.L.setTypeface(t.c(this, string12, 1, this.W1));
            this.L.setTextColor(Color.parseColor(str2));
            float f8 = integer;
            this.L.setTextSize(f8);
            if (this.a2) {
                button = this.L;
                if (i4 >= 28) {
                    button.setTypeface(Typeface.create(t.c(this, string5, 1, this.W1), 800, false));
                } else {
                    button.setTypeface(button.getTypeface(), 1);
                }
            }
            if (this.K.getText() != null) {
                Button button10 = this.K;
                button10.setText(t.d(strName, button10.getText().toString()));
            }
            this.K.setTextColor(Color.parseColor(str2));
            this.K.setTextSize(f8);
            this.K.setTypeface(t.c(this, string5, 1, this.W1));
            if (this.a2) {
                Button button11 = this.M;
                button11.setText(t.d(strName, button11.getText().toString()));
            } else {
                Button button12 = this.M;
                button12.setText(t.d(strName, button12.getText().toString()));
            }
            this.M.setTextColor(Color.parseColor(str3));
            this.M.setTextSize(f8);
            this.M.setTypeface(t.c(this, string5, 1, this.W1));
            if (this.a2) {
                this.H.setTextColor(Color.parseColor(str3));
            }
            if (this.a2) {
                string7 = a.x.getString(com.wibmo.threeds2.sdk.b.color_toolbar);
            } else {
                string7 = a.x.getString(com.wibmo.threeds2.sdk.b.color_white);
            }
            String string111 = a.x.getString(com.wibmo.threeds2.sdk.b.color_toolbar_title);
            String string112 = a.x.getString(com.wibmo.threeds2.sdk.h.challenge_activity_title);
            integer2 = a.x.getResources().getInteger(com.wibmo.threeds2.sdk.e.headerTextSize);
            String string113 = a.x.getString(com.wibmo.threeds2.sdk.h.avenirNextFontName);
            uiCustomization2 = this.y1;
            if (uiCustomization2 != null) {
                str4 = "";
            } else {
                str4 = "";
            }
            toolbar = (Toolbar) findViewById(com.wibmo.threeds2.sdk.d.toolbarCustom);
            setSupportActionBar(toolbar);
            TextView textView5 = (TextView) toolbar.findViewById(com.wibmo.threeds2.sdk.d.toolbarTextView);
            textView = (TextView) toolbar.findViewById(com.wibmo.threeds2.sdk.d.toolbarCancel);
            imageView = (ImageView) toolbar.findViewById(com.wibmo.threeds2.sdk.d.ivToolbarCancel);
            str5 = string7;
            if (this.a2) {
                toolbar.setBackgroundColor(Color.parseColor(str5));
            } else {
                toolbar.setBackgroundColor(Color.parseColor(in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR));
            }
            textView5.setText(string112);
            textView5.setTextColor(Color.parseColor(string111));
            textView.setTextColor(Color.parseColor(string111));
            f4 = integer2;
            textView5.setTextSize(f4);
            textView5.setTypeface(t.c(this, string113, 1, this.V1));
            if (str4 != null) {
                textView.setVisibility(8);
                imageView.setVisibility(0);
            } else {
                textView.setVisibility(8);
                imageView.setVisibility(0);
            }
            if (integer2 <= 13) {
                textView.setTextSize(f4);
            } else {
                textView.setTextSize(integer2 - 2);
            }
            textView.setTypeface(t.c(this, string113, 1, this.V1));
            textView.setOnClickListener(new d(this, 9));
            imageView.setOnClickListener(new d(this, 0));
            getSupportActionBar().m();
            string8 = a.x.getString(com.wibmo.threeds2.sdk.h.avenirNextFontName);
            string9 = a.x.getString(com.wibmo.threeds2.sdk.h.placeHolderText);
            if (this.a2) {
                strA2 = a.x.getString(com.wibmo.threeds2.sdk.b.color_text_box_text);
                iB4 = a.x.getResources().getInteger(com.wibmo.threeds2.sdk.e.infoTextSize);
            } else {
                iB4 = 16;
            }
            a.x.getString(com.wibmo.threeds2.sdk.h.textBoxBGColorGrey);
            string10 = a.x.getString(com.wibmo.threeds2.sdk.h.textBoxBGColorGrey);
            uiCustomization3 = this.y1;
            if (uiCustomization3 != null) {
                i5 = -1;
                i6 = -1;
            } else {
                i5 = -1;
                i6 = -1;
            }
            gradientDrawable = new GradientDrawable();
            if (this.a2) {
                if (i6 != -1) {
                    gradientDrawable.setCornerRadius(i5);
                    gradientDrawable.setStroke(i6, Color.parseColor(string10));
                    this.F.setBackground(gradientDrawable);
                    i7 = 0;
                    this.F.setPadding(i6 + 30, 0, 0, 0);
                } else {
                    i7 = 0;
                    gradientDrawable.setCornerRadius(4.0f);
                    gradientDrawable.setStroke(1, getResources().getColor(com.wibmo.threeds2.sdk.b.color_text_box_border));
                    this.F.setBackground(gradientDrawable);
                    this.F.setPadding(30, 0, 0, 0);
                }
                this.F.setTextColor(Color.parseColor(strA2));
                this.F.setTextSize(iB4);
                this.F.setTypeface(t.c(this, string8, i7, this.W1));
            } else {
                this.G.setHint(string9);
                this.G.setTextColor(Color.parseColor(strA2));
                this.G.setTextSize(iB4);
                this.H.setTypeface(t.c(this, string12, 1, this.W1));
                this.G.setTypeface(t.c(this, string8, 0, this.W1));
                if (i6 != -1) {
                    gradientDrawable.setCornerRadius(i5);
                    gradientDrawable.setStroke(i6, Color.parseColor(string10));
                    this.I.setBackground(gradientDrawable);
                }
            }
            cRes2 = this.f27239i;
            if (cRes2 != null) {
                if (cRes2.getWhyInfoLabel() != null) {
                    this.f27239i.getWhyInfoLabel().getClass();
                }
                this.W.setVisibility(8);
                this.f27239i.getExpandInfoLabel();
                this.X.setVisibility(8);
            }
            this.W.setOnClickListener(new d(this, 1));
            this.X.setOnClickListener(new d(this, i10));
            if (this.a2) {
                this.F.setOnEditorActionListener(new e(this, 0));
            } else {
                this.G.setOnEditorActionListener(new e(this, 1));
            }
            cRes3 = this.f27239i;
            if (cRes3 == null) {
            }
        }
        iB = integer6;
        iB2 = integer5;
        iB3 = integer4;
        String str18 = string14;
        str = strA;
        this.A.setTypeface(t.c(this, string11, 1, this.V1));
        f2 = integer3;
        this.A.setTextSize(f2);
        this.A.setTextColor(Color.parseColor(string));
        this.B.setTypeface(t.c(this, string12, 0, this.W1));
        f3 = iB3;
        this.B.setTextSize(f3);
        this.B.setTextColor(Color.parseColor(str));
        this.D.setTypeface(t.c(this, string12, 0, this.W1));
        this.D.setTextSize(f3);
        this.D.setTextColor(Color.parseColor(str));
        this.E.setTypeface(t.c(this, string12, 1, this.V1));
        this.E.setTextSize(iB2);
        this.E.setTextColor(Color.parseColor(string13));
        this.N.setTypeface(t.c(this, string12, 0, this.W1));
        float f9 = iB;
        this.N.setTextSize(f9);
        this.N.setTextColor(Color.parseColor(str18));
        this.P.setTypeface(t.c(this, string12, 0, this.W1));
        this.P.setTextSize(f9);
        this.P.setTextColor(Color.parseColor(str18));
        this.Q.setTypeface(t.c(this, string12, 0, this.W1));
        this.Q.setTextSize(f9);
        this.Q.setTextColor(Color.parseColor(str18));
        this.S.setTypeface(t.c(this, string12, 0, this.W1));
        this.S.setTextSize(f9);
        this.S.setTextColor(Color.parseColor(str18));
        if (this.a2) {
            this.q2.setTypeface(t.c(this, string11, 0, this.W1));
            this.q2.setTextSize(f2);
            this.q2.setTextColor(Color.parseColor(string));
            this.n2.setTypeface(t.c(this, string11, 0, this.W1));
            this.n2.setTextSize(f2);
            this.n2.setTextColor(Color.parseColor(string));
            this.o2.setTypeface(t.c(this, string12, 0, this.W1));
            this.o2.setTextSize(f3);
            this.o2.setTextColor(Color.parseColor(str));
            this.p2.setTypeface(t.c(this, string11, 0, this.W1));
            this.p2.setTextSize(f2);
            this.p2.setTextColor(Color.parseColor(string));
            this.H.setTextSize(f3);
            this.G.setTypeface(t.c(this, string12, 0, this.W1));
            this.r2.setTypeface(t.c(this, string12, 0, this.W1));
            this.r2.setTextSize(f3);
            this.r2.setTextColor(Color.parseColor(str));
            this.m2.setTypeface(t.c(this, string12, 0, this.W1));
            this.m2.setTextSize(f3);
            this.m2.setTextColor(Color.parseColor(str));
            this.s2.setTypeface(t.c(this, string12, 0, this.W1));
            this.s2.setTextSize(f3);
            this.s2.setTextColor(Color.parseColor(str));
        }
        ImageView imageView4 = this.O;
        int color2 = Color.parseColor(str18);
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        imageView4.setColorFilter(color2, mode2);
        this.R.setColorFilter(Color.parseColor(str18), mode2);
        string2 = getString(com.wibmo.threeds2.sdk.b.color_button_bg);
        a.x.getString(com.wibmo.threeds2.sdk.h.default_blue);
        string3 = a.x.getString(com.wibmo.threeds2.sdk.b.color_button_text);
        string4 = a.x.getString(com.wibmo.threeds2.sdk.b.color_resend_button_text);
        integer = a.x.getResources().getInteger(com.wibmo.threeds2.sdk.e.infoTextSize);
        string5 = a.x.getString(com.wibmo.threeds2.sdk.h.avenirNextFontName);
        strName = UiCustomization.ButtonTextTransformType.DEFAULT.name();
        uiCustomization = this.y1;
        if (uiCustomization != null) {
            UiCustomization.ButtonType buttonType2 = UiCustomization.ButtonType.VERIFY;
            buttonCustomization = uiCustomization.b;
            if (buttonCustomization != null) {
                str6 = buttonCustomization.f27180c;
                if (str6 != null) {
                    string2 = buttonCustomization.f27180c;
                }
                if (buttonCustomization.a() != null) {
                    string3 = buttonCustomization.a();
                }
                str7 = buttonCustomization.f27182e;
                if (str7 != null) {
                    string4 = buttonCustomization.f27182e;
                }
                i2 = buttonCustomization.f27181d;
                if (i2 == -1) {
                    i2 = 4;
                }
                if (buttonCustomization.b() != -1) {
                    integer = 20;
                }
                str8 = buttonCustomization.f27183f;
                if (str8 != null) {
                    strName = str8;
                }
            } else {
                i2 = 4;
            }
        } else {
            i2 = 4;
        }
        strReplace = string2.replace(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, "");
        if (strReplace.length() > 6) {
            str2 = string3;
            if (strReplace.length() == 3) {
                string6 = "";
                i3 = 0;
                while (i3 < strReplace.length()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(string6);
                    int i15 = i3 + 1;
                    str3 = string4;
                    sb2.append(strReplace.substring(i3, i15));
                    sb2.append(strReplace.substring(i3, i15));
                    string6 = sb2.toString();
                    i3 = i15;
                    string4 = str3;
                }
                str3 = string4;
                strReplace = string6;
            }
            GradientDrawable gradientDrawable5 = new GradientDrawable();
            gradientDrawable5.setCornerRadius(TypedValue.applyDimension(1, i2, getResources().getDisplayMetrics()));
            gradientDrawable5.setColor(Color.parseColor(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX + strReplace));
            i4 = Build.VERSION.SDK_INT;
            this.L.setBackground(gradientDrawable5);
            this.K.setBackground(gradientDrawable5);
            if (this.a2) {
                Window window4 = a.x.getWindow();
                window4.clearFlags(67108864);
                window4.addFlags(Integer.MIN_VALUE);
                window4.setStatusBarColor(Color.parseColor(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX + strReplace));
                this.k2.setBackgroundColor(Color.parseColor("#1A" + strReplace));
            }
            if (this.L.getText() != null) {
                Button button13 = this.L;
                button13.setText(t.d(strName, button13.getText().toString()));
            }
            this.L.setTypeface(t.c(this, string12, 1, this.W1));
            this.L.setTextColor(Color.parseColor(str2));
            float f10 = integer;
            this.L.setTextSize(f10);
            if (this.a2) {
                button = this.L;
                if (i4 >= 28) {
                    button.setTypeface(Typeface.create(t.c(this, string5, 1, this.W1), 800, false));
                } else {
                    button.setTypeface(button.getTypeface(), 1);
                }
            }
            if (this.K.getText() != null) {
                Button button14 = this.K;
                button14.setText(t.d(strName, button14.getText().toString()));
            }
            this.K.setTextColor(Color.parseColor(str2));
            this.K.setTextSize(f10);
            this.K.setTypeface(t.c(this, string5, 1, this.W1));
            if (this.a2) {
                Button button15 = this.M;
                button15.setText(t.d(strName, button15.getText().toString()));
            } else {
                Button button16 = this.M;
                button16.setText(t.d(strName, button16.getText().toString()));
            }
            this.M.setTextColor(Color.parseColor(str3));
            this.M.setTextSize(f10);
            this.M.setTypeface(t.c(this, string5, 1, this.W1));
            if (this.a2) {
                this.H.setTextColor(Color.parseColor(str3));
            }
            if (this.a2) {
                string7 = a.x.getString(com.wibmo.threeds2.sdk.b.color_toolbar);
            } else {
                string7 = a.x.getString(com.wibmo.threeds2.sdk.b.color_white);
            }
            String string114 = a.x.getString(com.wibmo.threeds2.sdk.b.color_toolbar_title);
            String string115 = a.x.getString(com.wibmo.threeds2.sdk.h.challenge_activity_title);
            integer2 = a.x.getResources().getInteger(com.wibmo.threeds2.sdk.e.headerTextSize);
            String string116 = a.x.getString(com.wibmo.threeds2.sdk.h.avenirNextFontName);
            uiCustomization2 = this.y1;
            if (uiCustomization2 != null) {
                str4 = "";
            } else {
                str4 = "";
            }
            toolbar = (Toolbar) findViewById(com.wibmo.threeds2.sdk.d.toolbarCustom);
            setSupportActionBar(toolbar);
            TextView textView6 = (TextView) toolbar.findViewById(com.wibmo.threeds2.sdk.d.toolbarTextView);
            textView = (TextView) toolbar.findViewById(com.wibmo.threeds2.sdk.d.toolbarCancel);
            imageView = (ImageView) toolbar.findViewById(com.wibmo.threeds2.sdk.d.ivToolbarCancel);
            str5 = string7;
            if (this.a2) {
                toolbar.setBackgroundColor(Color.parseColor(str5));
            } else {
                toolbar.setBackgroundColor(Color.parseColor(in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR));
            }
            textView6.setText(string115);
            textView6.setTextColor(Color.parseColor(string114));
            textView.setTextColor(Color.parseColor(string114));
            f4 = integer2;
            textView6.setTextSize(f4);
            textView6.setTypeface(t.c(this, string116, 1, this.V1));
            if (str4 != null) {
                textView.setVisibility(8);
                imageView.setVisibility(0);
            } else {
                textView.setVisibility(8);
                imageView.setVisibility(0);
            }
            if (integer2 <= 13) {
                textView.setTextSize(f4);
            } else {
                textView.setTextSize(integer2 - 2);
            }
            textView.setTypeface(t.c(this, string116, 1, this.V1));
            textView.setOnClickListener(new d(this, 9));
            imageView.setOnClickListener(new d(this, 0));
            getSupportActionBar().m();
            string8 = a.x.getString(com.wibmo.threeds2.sdk.h.avenirNextFontName);
            string9 = a.x.getString(com.wibmo.threeds2.sdk.h.placeHolderText);
            if (this.a2) {
                strA2 = a.x.getString(com.wibmo.threeds2.sdk.b.color_text_box_text);
                iB4 = a.x.getResources().getInteger(com.wibmo.threeds2.sdk.e.infoTextSize);
            } else {
                iB4 = 16;
            }
            a.x.getString(com.wibmo.threeds2.sdk.h.textBoxBGColorGrey);
            string10 = a.x.getString(com.wibmo.threeds2.sdk.h.textBoxBGColorGrey);
            uiCustomization3 = this.y1;
            if (uiCustomization3 != null) {
                i5 = -1;
                i6 = -1;
            } else {
                i5 = -1;
                i6 = -1;
            }
            gradientDrawable = new GradientDrawable();
            if (this.a2) {
                if (i6 != -1) {
                    gradientDrawable.setCornerRadius(i5);
                    gradientDrawable.setStroke(i6, Color.parseColor(string10));
                    this.F.setBackground(gradientDrawable);
                    i7 = 0;
                    this.F.setPadding(i6 + 30, 0, 0, 0);
                } else {
                    i7 = 0;
                    gradientDrawable.setCornerRadius(4.0f);
                    gradientDrawable.setStroke(1, getResources().getColor(com.wibmo.threeds2.sdk.b.color_text_box_border));
                    this.F.setBackground(gradientDrawable);
                    this.F.setPadding(30, 0, 0, 0);
                }
                this.F.setTextColor(Color.parseColor(strA2));
                this.F.setTextSize(iB4);
                this.F.setTypeface(t.c(this, string8, i7, this.W1));
            } else {
                this.G.setHint(string9);
                this.G.setTextColor(Color.parseColor(strA2));
                this.G.setTextSize(iB4);
                this.H.setTypeface(t.c(this, string12, 1, this.W1));
                this.G.setTypeface(t.c(this, string8, 0, this.W1));
                if (i6 != -1) {
                    gradientDrawable.setCornerRadius(i5);
                    gradientDrawable.setStroke(i6, Color.parseColor(string10));
                    this.I.setBackground(gradientDrawable);
                }
            }
            cRes2 = this.f27239i;
            if (cRes2 != null) {
                if (cRes2.getWhyInfoLabel() != null) {
                    this.f27239i.getWhyInfoLabel().getClass();
                }
                this.W.setVisibility(8);
                this.f27239i.getExpandInfoLabel();
                this.X.setVisibility(8);
            }
            this.W.setOnClickListener(new d(this, 1));
            this.X.setOnClickListener(new d(this, i10));
            if (this.a2) {
                this.F.setOnEditorActionListener(new e(this, 0));
            } else {
                this.G.setOnEditorActionListener(new e(this, 1));
            }
            cRes3 = this.f27239i;
            if (cRes3 == null) {
            }
        }
        str2 = string3;
        strReplace = strReplace.replace(strReplace.substring(0, 1), "");
        str3 = string4;
        GradientDrawable gradientDrawable6 = new GradientDrawable();
        gradientDrawable6.setCornerRadius(TypedValue.applyDimension(1, i2, getResources().getDisplayMetrics()));
        gradientDrawable6.setColor(Color.parseColor(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX + strReplace));
        i4 = Build.VERSION.SDK_INT;
        this.L.setBackground(gradientDrawable6);
        this.K.setBackground(gradientDrawable6);
        if (this.a2) {
            Window window5 = a.x.getWindow();
            window5.clearFlags(67108864);
            window5.addFlags(Integer.MIN_VALUE);
            window5.setStatusBarColor(Color.parseColor(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX + strReplace));
            this.k2.setBackgroundColor(Color.parseColor("#1A" + strReplace));
        }
        if (this.L.getText() != null) {
            Button button17 = this.L;
            button17.setText(t.d(strName, button17.getText().toString()));
        }
        this.L.setTypeface(t.c(this, string12, 1, this.W1));
        this.L.setTextColor(Color.parseColor(str2));
        float f11 = integer;
        this.L.setTextSize(f11);
        if (this.a2) {
            button = this.L;
            if (i4 >= 28) {
                button.setTypeface(Typeface.create(t.c(this, string5, 1, this.W1), 800, false));
            } else {
                button.setTypeface(button.getTypeface(), 1);
            }
        }
        if (this.K.getText() != null) {
            Button button18 = this.K;
            button18.setText(t.d(strName, button18.getText().toString()));
        }
        this.K.setTextColor(Color.parseColor(str2));
        this.K.setTextSize(f11);
        this.K.setTypeface(t.c(this, string5, 1, this.W1));
        if (this.a2) {
            Button button19 = this.M;
            button19.setText(t.d(strName, button19.getText().toString()));
        } else {
            Button button110 = this.M;
            button110.setText(t.d(strName, button110.getText().toString()));
        }
        this.M.setTextColor(Color.parseColor(str3));
        this.M.setTextSize(f11);
        this.M.setTypeface(t.c(this, string5, 1, this.W1));
        if (this.a2) {
            this.H.setTextColor(Color.parseColor(str3));
        }
        if (this.a2) {
            string7 = a.x.getString(com.wibmo.threeds2.sdk.b.color_toolbar);
        } else {
            string7 = a.x.getString(com.wibmo.threeds2.sdk.b.color_white);
        }
        String string117 = a.x.getString(com.wibmo.threeds2.sdk.b.color_toolbar_title);
        String string118 = a.x.getString(com.wibmo.threeds2.sdk.h.challenge_activity_title);
        integer2 = a.x.getResources().getInteger(com.wibmo.threeds2.sdk.e.headerTextSize);
        String string119 = a.x.getString(com.wibmo.threeds2.sdk.h.avenirNextFontName);
        uiCustomization2 = this.y1;
        if (uiCustomization2 != null) {
            str4 = "";
        } else {
            str4 = "";
        }
        toolbar = (Toolbar) findViewById(com.wibmo.threeds2.sdk.d.toolbarCustom);
        setSupportActionBar(toolbar);
        TextView textView7 = (TextView) toolbar.findViewById(com.wibmo.threeds2.sdk.d.toolbarTextView);
        textView = (TextView) toolbar.findViewById(com.wibmo.threeds2.sdk.d.toolbarCancel);
        imageView = (ImageView) toolbar.findViewById(com.wibmo.threeds2.sdk.d.ivToolbarCancel);
        str5 = string7;
        if (this.a2) {
            toolbar.setBackgroundColor(Color.parseColor(str5));
        } else {
            toolbar.setBackgroundColor(Color.parseColor(in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR));
        }
        textView7.setText(string118);
        textView7.setTextColor(Color.parseColor(string117));
        textView.setTextColor(Color.parseColor(string117));
        f4 = integer2;
        textView7.setTextSize(f4);
        textView7.setTypeface(t.c(this, string119, 1, this.V1));
        if (str4 != null) {
            textView.setVisibility(8);
            imageView.setVisibility(0);
        } else {
            textView.setVisibility(8);
            imageView.setVisibility(0);
        }
        if (integer2 <= 13) {
            textView.setTextSize(f4);
        } else {
            textView.setTextSize(integer2 - 2);
        }
        textView.setTypeface(t.c(this, string119, 1, this.V1));
        textView.setOnClickListener(new d(this, 9));
        imageView.setOnClickListener(new d(this, 0));
        getSupportActionBar().m();
        string8 = a.x.getString(com.wibmo.threeds2.sdk.h.avenirNextFontName);
        string9 = a.x.getString(com.wibmo.threeds2.sdk.h.placeHolderText);
        if (this.a2) {
            strA2 = a.x.getString(com.wibmo.threeds2.sdk.b.color_text_box_text);
            iB4 = a.x.getResources().getInteger(com.wibmo.threeds2.sdk.e.infoTextSize);
        } else {
            iB4 = 16;
        }
        a.x.getString(com.wibmo.threeds2.sdk.h.textBoxBGColorGrey);
        string10 = a.x.getString(com.wibmo.threeds2.sdk.h.textBoxBGColorGrey);
        uiCustomization3 = this.y1;
        if (uiCustomization3 != null) {
            i5 = -1;
            i6 = -1;
        } else {
            i5 = -1;
            i6 = -1;
        }
        gradientDrawable = new GradientDrawable();
        if (this.a2) {
            if (i6 != -1) {
                gradientDrawable.setCornerRadius(i5);
                gradientDrawable.setStroke(i6, Color.parseColor(string10));
                this.F.setBackground(gradientDrawable);
                i7 = 0;
                this.F.setPadding(i6 + 30, 0, 0, 0);
            } else {
                i7 = 0;
                gradientDrawable.setCornerRadius(4.0f);
                gradientDrawable.setStroke(1, getResources().getColor(com.wibmo.threeds2.sdk.b.color_text_box_border));
                this.F.setBackground(gradientDrawable);
                this.F.setPadding(30, 0, 0, 0);
            }
            this.F.setTextColor(Color.parseColor(strA2));
            this.F.setTextSize(iB4);
            this.F.setTypeface(t.c(this, string8, i7, this.W1));
        } else {
            this.G.setHint(string9);
            this.G.setTextColor(Color.parseColor(strA2));
            this.G.setTextSize(iB4);
            this.H.setTypeface(t.c(this, string12, 1, this.W1));
            this.G.setTypeface(t.c(this, string8, 0, this.W1));
            if (i6 != -1) {
                gradientDrawable.setCornerRadius(i5);
                gradientDrawable.setStroke(i6, Color.parseColor(string10));
                this.I.setBackground(gradientDrawable);
            }
        }
        cRes2 = this.f27239i;
        if (cRes2 != null) {
            if (cRes2.getWhyInfoLabel() != null) {
                this.f27239i.getWhyInfoLabel().getClass();
            }
            this.W.setVisibility(8);
            this.f27239i.getExpandInfoLabel();
            this.X.setVisibility(8);
        }
        this.W.setOnClickListener(new d(this, 1));
        this.X.setOnClickListener(new d(this, i10));
        if (this.a2) {
            this.F.setOnEditorActionListener(new e(this, 0));
        } else {
            this.G.setOnEditorActionListener(new e(this, 1));
        }
        cRes3 = this.f27239i;
        if (cRes3 == null) {
        }
    }

    public final void O0(String str) throws JSONException {
        this.T.setVisibility(8);
        this.U.setVisibility(8);
        this.V.setVisibility(8);
        this.K.setVisibility(8);
        this.M.setVisibility(8);
        this.L.setVisibility(8);
        int i2 = 11;
        if (str.equals("02")) {
            this.U.setVisibility(0);
            this.L.setVisibility(0);
            CRes cRes = this.f27239i;
            if (cRes == null || cRes.getChallengeSelectInfo() == null) {
                this.f27239i.getAcsTransID();
                a.w.f27232g.U(new com.google.android.gms.dynamic.d(new ErrorMessage("ChallengeSelectInfo was null"), i2));
                LogInstrumentation.w("wibmo.3dssdk.CllNative", "getChallengeSelectInfo was null!");
                return;
            }
            int size = this.f27239i.getChallengeSelectInfo().size();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (size == 1) {
                linkedHashMap.putAll(this.f27239i.getChallengeSelectInfo().get(0));
            } else {
                for (int i3 = 0; i3 < size; i3++) {
                    linkedHashMap.putAll(this.f27239i.getChallengeSelectInfo().get(i3));
                }
            }
            this.J.removeAllViews();
            int i4 = 5000;
            for (String str2 : linkedHashMap.keySet()) {
                String str3 = (String) linkedHashMap.get(str2);
                RadioButton radioButton = new RadioButton(this);
                radioButton.setText(str3);
                radioButton.setTag(str2);
                radioButton.setId(i4);
                radioButton.setChecked(false);
                radioButton.setTextColor(-16777216);
                radioButton.setButtonTintList(new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{R.attr.state_enabled}}, new int[]{-16777216, -16777216}));
                this.J.addView(radioButton, new RadioGroup.LayoutParams(-1, -2));
                i4++;
            }
            return;
        }
        if (str.equals("03")) {
            this.V.setVisibility(0);
            this.L.setVisibility(0);
            List<Map<String, String>> challengeSelectInfo = this.f27239i.getChallengeSelectInfo();
            CRes cRes2 = this.f27239i;
            if (challengeSelectInfo == null) {
                cRes2.getAcsTransID();
                a.w.f27232g.U(new com.google.android.gms.dynamic.d(new ErrorMessage("ChallengeSelectInfo was null"), i2));
                LogInstrumentation.w("wibmo.3dssdk.CllNative", "getChallengeSelectInfo was null!");
                return;
            }
            int size2 = cRes2.getChallengeSelectInfo().size();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (size2 == 1) {
                linkedHashMap2.putAll(this.f27239i.getChallengeSelectInfo().get(0));
            } else {
                for (int i5 = 0; i5 < size2; i5++) {
                    linkedHashMap2.putAll(this.f27239i.getChallengeSelectInfo().get(i5));
                }
            }
            this.V.removeAllViews();
            int i6 = 6000;
            for (String str4 : linkedHashMap2.keySet()) {
                String str5 = (String) linkedHashMap2.get(str4);
                CheckBox checkBox = new CheckBox(this);
                checkBox.setText(str5);
                checkBox.setTag(str4);
                int i7 = i6 + 1;
                checkBox.setId(i6);
                RadioGroup.LayoutParams layoutParams = new RadioGroup.LayoutParams(-1, -2);
                checkBox.setOnCheckedChangeListener(new f());
                this.V.addView(checkBox, layoutParams);
                i6 = i7;
            }
            return;
        }
        if (str.equals("04")) {
            this.K.setVisibility(0);
            new Handler().postDelayed(new com.google.android.material.snackbar.g(this, 4), 1000L);
            if (this.f27239i.getChallengeAddInfo() == null || this.f27239i.getChallengeAddInfo().isEmpty() || this.a2) {
                return;
            }
            boolean z = this.C0;
            TextView textView = this.D;
            if (z) {
                textView.setVisibility(0);
                this.B.setVisibility(8);
                return;
            } else {
                textView.setVisibility(8);
                this.B.setVisibility(0);
                return;
            }
        }
        if (str.equals("11")) {
            this.f27239i.getAcsTransID();
            a.w.f27232g.U(new com.google.android.gms.dynamic.d(new ErrorMessage("Data element not in the required format or value is invalid"), i2));
            return;
        }
        if (str.equals("01")) {
            int rotation = ((WindowManager) getSystemService("window")).getDefaultDisplay().getRotation();
            LinearLayout linearLayout = this.p0;
            if (rotation == 0 || 2 == rotation) {
                linearLayout.setOrientation(1);
            } else {
                linearLayout.setOrientation(0);
            }
            if (this.f27239i.getResendInformationLabel() == null || this.f27239i.getResendInformationLabel().isEmpty()) {
                this.M.setVisibility(8);
                if (this.a2) {
                    this.H.setVisibility(8);
                }
            } else {
                com.wibmo.threeds2.sdk.impl.e eVar = a.w;
                if (eVar == null || eVar.y < 3) {
                    this.M.setText(this.f27239i.getResendInformationLabel());
                    boolean z2 = this.a2;
                    Button button = this.M;
                    if (z2) {
                        button.setVisibility(8);
                    } else {
                        button.setVisibility(0);
                    }
                } else {
                    this.M.setVisibility(8);
                    if (this.a2) {
                        this.H.setVisibility(8);
                    }
                }
            }
            this.L.setVisibility(0);
            this.T.setVisibility(0);
        }
    }

    public final void T0() throws JSONException {
        OtpParser otpParser = this.C1;
        if (otpParser != null) {
            otpParser.startListening(this);
        }
        this.g1 = false;
        if (this.a2) {
            this.G.setText("");
        } else {
            this.F.setText("");
        }
        this.B.setVisibility(8);
        a.w.y++;
        this.M.setEnabled(false);
        if (this.a2) {
            this.H.setEnabled(false);
        }
        a.w.f27232g.x(ACSPageEvents.RESEND_OTP);
        ConfigParameters configParameters = this.X1;
        if (configParameters == null || !configParameters.f27190f) {
            this.Y1 = Boolean.FALSE;
        } else {
            this.q = new q(this, this.X1.f27191g);
            this.Y1 = Boolean.TRUE;
        }
        this.p = new r(this);
        if (!isFinishing() && !this.s) {
            if (this.Y1.booleanValue()) {
                this.q.show();
            } else {
                this.p.show();
            }
        }
        rx.d.a(new com.google.android.exoplayer2.text.pgs.c(this, 17)).e(rx.schedulers.a.a().b).b(rx.android.schedulers.a.a()).c(new com.google.android.material.internal.l(this, 12));
    }

    public final void U0() throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.g1 = true;
        E0();
        this.c1 = true;
        a.w.f27232g.x(ACSPageEvents.SUBMIT_OTP);
        CRes cRes = this.f27239i;
        int i2 = 0;
        if (cRes != null && cRes.getAcsUiType() != null && this.f27239i.getAcsUiType().equals("01")) {
            boolean z = this.a2;
            int i3 = this.Z1;
            if (z) {
                if (this.G.getText().toString().trim().isEmpty()) {
                    Toast.makeText(getApplicationContext(), getResources().getString(com.wibmo.threeds2.sdk.h.otp_not_empty), 0).show();
                    return;
                } else if (this.G.getText().toString().trim().length() < i3) {
                    Toast.makeText(getApplicationContext(), getResources().getString(com.wibmo.threeds2.sdk.h.invalid_otp), 0).show();
                    return;
                }
            } else if (this.F.getText().toString().trim().isEmpty()) {
                Toast.makeText(getApplicationContext(), getResources().getString(com.wibmo.threeds2.sdk.h.otp_not_empty), 0).show();
                return;
            } else if (this.F.getText().toString().trim().length() < i3) {
                Toast.makeText(getApplicationContext(), getResources().getString(com.wibmo.threeds2.sdk.h.invalid_otp), 0).show();
                return;
            }
        }
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager != null) {
            if (this.a2) {
                inputMethodManager.hideSoftInputFromWindow(this.G.getWindowToken(), 0);
            } else {
                inputMethodManager.hideSoftInputFromWindow(this.F.getWindowToken(), 0);
            }
        }
        if (a.w != null) {
            ConfigParameters configParameters = this.X1;
            if (configParameters == null || !configParameters.f27190f) {
                this.Y1 = Boolean.FALSE;
            } else {
                this.q = new q(this, this.X1.f27191g);
                this.Y1 = Boolean.TRUE;
            }
            this.p = new r(this);
            if (!isFinishing() && !this.s) {
                if (this.Y1.booleanValue()) {
                    this.q.show();
                } else {
                    this.p.show();
                }
            }
        }
        CReq cReqI = a.w.i();
        CRes cRes2 = this.f27239i;
        if (cRes2 == null || cRes2.getAcsUiType() == null || !this.f27239i.getAcsUiType().equals("01")) {
            CRes cRes3 = this.f27239i;
            if (cRes3 == null || cRes3.getAcsUiType() == null || !this.f27239i.getAcsUiType().equals("02")) {
                CRes cRes4 = this.f27239i;
                if (cRes4 == null || cRes4.getAcsUiType() == null || !this.f27239i.getAcsUiType().equals("03")) {
                    cReqI.setOobContinue(Boolean.TRUE);
                } else {
                    int childCount = this.V.getChildCount();
                    StringBuilder sb = new StringBuilder();
                    boolean z2 = false;
                    while (i2 < childCount) {
                        CheckBox checkBox = (CheckBox) this.V.getChildAt(i2);
                        if (checkBox.isChecked()) {
                            Objects.toString(checkBox.getTag());
                            if (z2) {
                                sb.append(",");
                            } else {
                                z2 = true;
                            }
                            sb.append(checkBox.getTag());
                        } else {
                            Objects.toString(checkBox.getTag());
                        }
                        i2++;
                    }
                    if (sb.toString().isEmpty()) {
                        cReqI.setChallengeNoEntry(APIConstants.CHALLENGE_SUCCESS_VALUE);
                    } else {
                        cReqI.setChallengeDataEntry(sb.toString());
                    }
                }
            } else {
                RadioButton radioButton = (RadioButton) findViewById(this.J.getCheckedRadioButtonId());
                if (radioButton != null) {
                    cReqI.setChallengeDataEntry((String) radioButton.getTag());
                } else {
                    while (i2 < this.J.getChildCount()) {
                        RadioButton radioButton2 = (RadioButton) this.J.getChildAt(i2);
                        if (radioButton2.isChecked()) {
                            cReqI.setChallengeDataEntry((String) radioButton2.getTag());
                            Objects.toString(radioButton2.getTag());
                            break;
                        } else {
                            cReqI.setChallengeNoEntry(APIConstants.CHALLENGE_SUCCESS_VALUE);
                            Objects.toString(radioButton2.getTag());
                            i2++;
                        }
                    }
                }
            }
        } else if (this.a2) {
            if (this.G.getText().toString().trim().isEmpty()) {
                cReqI.setChallengeNoEntry(APIConstants.CHALLENGE_SUCCESS_VALUE);
            } else {
                cReqI.setChallengeDataEntry(this.G.getText().toString().trim());
            }
        } else if (this.F.getTextInternal().toString().trim().isEmpty()) {
            cReqI.setChallengeNoEntry(APIConstants.CHALLENGE_SUCCESS_VALUE);
        } else {
            cReqI.setChallengeDataEntry(this.F.getTextInternal().toString().trim());
        }
        CRes cRes5 = this.f27239i;
        if (cRes5 != null && cRes5.getWhitelistingInfoText() != null && !this.f27239i.getWhitelistingInfoText().isEmpty()) {
            if (this.A0) {
                cReqI.setWhitelistingDataEntry(APIConstants.CHALLENGE_SUCCESS_VALUE);
            } else {
                cReqI.setWhitelistingDataEntry("N");
            }
        }
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
        aVar.b = this;
        aVar.f73254a = cReqI;
        rx.d.a(aVar).e(rx.schedulers.a.a().b).b(rx.android.schedulers.a.a()).c(new n1(this, jCurrentTimeMillis));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        m mVar;
        k kVar;
        if (motionEvent.getAction() == 0 && (mVar = this.u2) != null) {
            BottomSheetBehavior bottomSheetBehavior = mVar.f27261e;
            if (bottomSheetBehavior != null && bottomSheetBehavior.F == 3) {
                Rect rect = new Rect();
                mVar.f27262f.getGlobalVisibleRect(rect);
                if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY()) && (kVar = mVar.y) != null) {
                    kVar.cancel();
                }
                mVar.f27261e.L(4);
                mVar.D = true;
            }
            this.e1 = mVar.D;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        this.C1.onActivityResult(i2, i3, intent);
    }

    @Override // com.wibmo.threeds2.sdk.ui.a, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        com.facebook.appevents.cloudbridge.c m2Var;
        super.onCreate(bundle);
        int i2 = 0;
        if (bundle != null) {
            this.y1 = (UiCustomization) bundle.get("uic");
            this.s = ((Boolean) bundle.getSerializable("configChanged")).booleanValue();
            this.T1 = bundle.getBoolean("refresh_ui", false);
            this.X1 = (ConfigParameters) bundle.getSerializable("configParameters");
            this.v2 = bundle.getLong("timeValue");
            if (a.w == null) {
                Toast.makeText(getApplicationContext(), "Not able to process", 0).show();
                finish();
            }
        } else {
            com.wibmo.threeds2.sdk.impl.e eVar = a.w;
            if (eVar != null) {
                this.y1 = eVar.o;
                this.X1 = in.swiggy.android.widgetlist.menufooter.di.a.f79551c;
                this.v2 = 300000L;
            } else {
                Toast.makeText(getApplicationContext(), "Not able to process", 0).show();
                finish();
            }
        }
        ConfigParameters configParameters = this.X1;
        this.a2 = configParameters.f27192h;
        String str = configParameters.f27193i;
        if (str != null && !str.trim().isEmpty()) {
            this.c2 = this.X1.f27193i;
        }
        String str2 = this.X1.f27194j;
        if (str2 != null && !str2.isEmpty()) {
            this.d2 = this.X1.f27194j;
        }
        String str3 = this.X1.f27195k;
        if (str3 != null && !str3.isEmpty()) {
            this.e2 = this.X1.f27195k;
        }
        String str4 = this.X1.f27196l;
        if (str4 != null && !str4.isEmpty()) {
            this.f2 = this.X1.f27196l;
        }
        String str5 = this.X1.f27197m;
        if (str5 != null && !str5.isEmpty()) {
            this.g2 = this.X1.f27197m;
        }
        ConfigParameters configParameters2 = this.X1;
        this.b2 = configParameters2.n;
        if (!TextUtils.isEmpty(configParameters2.o)) {
            this.h2 = this.X1.o;
        }
        if (!TextUtils.isEmpty(this.X1.p)) {
            this.i2 = this.X1.p;
        }
        this.f27239i.getAcsUiType();
        if (this.f27239i.getAcsUiType().equals("01")) {
            this.a2 = this.X1.f27192h;
        } else {
            this.a2 = false;
        }
        if (this.a2) {
            setContentView(com.wibmo.threeds2.sdk.f.activity_challenge_native_payu_otp);
        } else {
            setContentView(com.wibmo.threeds2.sdk.f.activity_challenge_native);
        }
        int i3 = getResources().getConfiguration().uiMode & 48;
        Window window = getWindow();
        v vVar = new v(getWindow().getDecorView());
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 35) {
            m2Var = new o2(window, vVar);
        } else if (i4 >= 30) {
            m2Var = new n2(window, vVar);
        } else {
            m2Var = i4 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
        }
        if (i3 == 16) {
            m2Var.Z(true);
        } else {
            m2Var.Z(false);
        }
        this.y = (ImageView) findViewById(com.wibmo.threeds2.sdk.d.logo_bank);
        this.z = (ImageView) findViewById(com.wibmo.threeds2.sdk.d.logo_card_network);
        this.A = (TextView) findViewById(com.wibmo.threeds2.sdk.d.challengeInfoHeader);
        this.B = (TextView) findViewById(com.wibmo.threeds2.sdk.d.challengeInfoText);
        this.C = (ImageView) findViewById(com.wibmo.threeds2.sdk.d.challengeInfoTextIndicator);
        this.D = (TextView) findViewById(com.wibmo.threeds2.sdk.d.challengeAddInfo);
        this.E = (TextView) findViewById(com.wibmo.threeds2.sdk.d.challengeInfoLabel);
        this.F = (SDKEditText) findViewById(com.wibmo.threeds2.sdk.d.challengeDataEntry);
        this.J = (RadioGroup) findViewById(com.wibmo.threeds2.sdk.d.challengeSingleSelectRadioGroup);
        this.K = (Button) findViewById(com.wibmo.threeds2.sdk.d.oobContinueButton);
        this.L = (Button) findViewById(com.wibmo.threeds2.sdk.d.submitAuthenticationButton);
        this.M = (Button) findViewById(com.wibmo.threeds2.sdk.d.resendInfoButton);
        this.N = (TextView) findViewById(com.wibmo.threeds2.sdk.d.whyInfoLabel);
        this.O = (ImageView) findViewById(com.wibmo.threeds2.sdk.d.down_arrow1);
        this.P = (TextView) findViewById(com.wibmo.threeds2.sdk.d.whyInfoValue);
        this.Q = (TextView) findViewById(com.wibmo.threeds2.sdk.d.expendedInfoLabel);
        this.R = (ImageView) findViewById(com.wibmo.threeds2.sdk.d.down_arrow2);
        this.S = (TextView) findViewById(com.wibmo.threeds2.sdk.d.expendedInfoValue);
        this.T = findViewById(com.wibmo.threeds2.sdk.d.challengeInputText);
        this.U = findViewById(com.wibmo.threeds2.sdk.d.challengeSingleSelect);
        this.V = (LinearLayout) findViewById(com.wibmo.threeds2.sdk.d.challengeMultiSelect);
        this.W = findViewById(com.wibmo.threeds2.sdk.d.whyInfo);
        this.X = findViewById(com.wibmo.threeds2.sdk.d.expendedInfo);
        this.Y = (SwitchCompat) findViewById(com.wibmo.threeds2.sdk.d.whitelistingSwitch);
        this.Z = (TextView) findViewById(com.wibmo.threeds2.sdk.d.whitelistingInfoTextTv);
        this.c0 = (LinearLayout) findViewById(com.wibmo.threeds2.sdk.d.whitelistingLinearlayout);
        this.p0 = (LinearLayout) findViewById(com.wibmo.threeds2.sdk.d.buttonLinearLayout);
        this.j2 = (LinearLayout) findViewById(com.wibmo.threeds2.sdk.d.securePayULinearLayout);
        this.k2 = (LinearLayout) findViewById(com.wibmo.threeds2.sdk.d.payuMerchantLL);
        this.l2 = (LinearLayout) findViewById(com.wibmo.threeds2.sdk.d.payuAssist);
        this.m2 = (TextView) findViewById(com.wibmo.threeds2.sdk.d.txnTimeOutTimerTv);
        this.n2 = (TextView) findViewById(com.wibmo.threeds2.sdk.d.payuAmountTv);
        this.q2 = (TextView) findViewById(com.wibmo.threeds2.sdk.d.merchantNameTv);
        this.r2 = (TextView) findViewById(com.wibmo.threeds2.sdk.d.thisPageTv);
        this.s2 = (TextView) findViewById(com.wibmo.threeds2.sdk.d.minTv);
        this.o2 = (TextView) findViewById(com.wibmo.threeds2.sdk.d.otpContentTv);
        this.p2 = (TextView) findViewById(com.wibmo.threeds2.sdk.d.merchantTv);
        this.t2 = (ImageView) findViewById(com.wibmo.threeds2.sdk.d.wrongOTPImageView);
        this.G = (EditText) findViewById(com.wibmo.threeds2.sdk.d.etPhone);
        this.H = (TextView) findViewById(com.wibmo.threeds2.sdk.d.tvVerifyNumber);
        this.I = (RelativeLayout) findViewById(com.wibmo.threeds2.sdk.d.rlPhoneNumber);
        if (this.a2) {
            this.n2.setText(this.d2);
            this.q2.setText(this.c2);
            this.o2.setText(this.e2);
            this.j2.setVisibility(0);
            this.k2.setVisibility(0);
            this.l2.setVisibility(0);
            this.n2.setVisibility(0);
            this.q2.setVisibility(0);
            this.n2.setVisibility(0);
            this.m2.setVisibility(0);
            this.A.setVisibility(8);
            boolean z = this.b2;
            LinearLayout linearLayout = this.l2;
            if (z) {
                linearLayout.setVisibility(0);
            } else {
                linearLayout.setVisibility(8);
            }
            if (this.v2 != 0) {
                new g(this, this.v2, i2).start();
            }
        } else {
            this.A.setVisibility(0);
        }
        ConfigParameters configParameters3 = this.X1;
        if (configParameters3 == null || !configParameters3.f27190f) {
            this.Y1 = Boolean.FALSE;
        } else {
            this.Y1 = Boolean.TRUE;
        }
        J0();
        com.wibmo.threeds2.sdk.impl.e eVar2 = a.w;
        if (eVar2 != null) {
            eVar2.f27232g.x(ACSPageEvents.THREEDS_ACS_LOADED);
        }
        this.K.setOnClickListener(new d(this, 3));
        this.L.setOnClickListener(new d(this, 4));
        this.M.setOnClickListener(new d(this, 5));
        if (this.a2) {
            this.H.setOnClickListener(new d(this, 6));
        }
        CRes cRes = this.f27239i;
        if (cRes == null || cRes.getAcsUiType() == null || !this.f27239i.getAcsUiType().equals("01") || !this.X1.f27189e || this.e1) {
            return;
        }
        if (OtpParser.getInstance(a.x) != null) {
            OtpParser.getInstance(a.x).lifeCycleOnDestroy();
        }
        OtpParser otpParser = this.C1;
        if (otpParser != null) {
            otpParser.lifeCycleOnDestroy();
        }
        if (this.C1 == null) {
            OtpParser otpParser2 = OtpParser.getInstance(this);
            this.C1 = otpParser2;
            otpParser2.startListening(this);
        }
    }

    @Override // com.wibmo.threeds2.sdk.ui.a, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        q qVar;
        super.onDestroy();
        a aVar = a.x;
        if (aVar != null && OtpParser.getInstance(aVar) != null) {
            OtpParser.getInstance(a.x).lifeCycleOnDestroy();
        }
        OtpParser otpParser = this.C1;
        if (otpParser != null) {
            otpParser.lifeCycleOnDestroy();
        }
        this.C1 = null;
        m mVar = this.u2;
        if (mVar != null) {
            mVar.a();
            k kVar = mVar.y;
            if (kVar != null) {
                kVar.cancel();
            }
        }
        if (this.Y1.booleanValue() && (qVar = this.q) != null && qVar.isShowing() && !this.s) {
            t.f(this.q);
            return;
        }
        r rVar = this.p;
        if (rVar == null || !rVar.isShowing() || this.s) {
            return;
        }
        t.g(this.p);
    }

    @Override // com.payu.otpparser.OtpCallback
    public final void onOtpReceived(String str) {
        if (TextUtils.isEmpty(str)) {
            if (this.C1 == null) {
                this.C1 = OtpParser.getInstance(this);
            }
            this.C1.startListening(this);
            return;
        }
        m mVar = this.u2;
        if (mVar != null) {
            mVar.B = this.X1.f27189e;
            mVar.D = this.e1;
            this.f27239i.getResendInformationLabel();
            m mVar2 = this.u2;
            boolean z = mVar2.B;
            int i2 = 8;
            boolean z2 = false;
            if (!z || !mVar2.C || mVar2.D) {
                if (!z || mVar2.C || mVar2.D) {
                    if (z) {
                        mVar2.A.s(str);
                        return;
                    }
                    return;
                }
                k kVar = mVar2.y;
                if (kVar != null) {
                    kVar.cancel();
                }
                mVar2.f27268l.setText("Submit OTP");
                mVar2.f27266j.setVisibility(8);
                mVar2.q.setVisibility(0);
                mVar2.f27267k.setVisibility(0);
                mVar2.f27260d.setVisibility(8);
                mVar2.p.setVisibility(8);
                mVar2.f27263g.setVisibility(8);
                mVar2.n.setEnabled(true);
                mVar2.c((Activity) mVar2.E.get());
                if (mVar2.f27259c.getText().toString().trim().length() == 0) {
                    mVar2.f27259c.setText(str);
                    mVar2.A.s(str);
                    mVar2.A.q();
                    return;
                }
                return;
            }
            if (!mVar2.r) {
                mVar2.y.cancel();
                if (mVar2.f27267k.getVisibility() != 0 || mVar2.f27259c.getText().toString().trim().length() == 0) {
                    mVar2.f27268l.setText("Auto - Reading OTP");
                    mVar2.f27267k.setVisibility(8);
                    mVar2.f27266j.setVisibility(8);
                    mVar2.n.setVisibility(8);
                    mVar2.p.setVisibility(8);
                    mVar2.q.setVisibility(0);
                    mVar2.f27260d.setVisibility(0);
                    mVar2.f27263g.setVisibility(0);
                    mVar2.f27263g.setText("OTP " + str + " - TAP TO PAUSE");
                    if (!mVar2.v.isEmpty()) {
                        mVar2.f27263g.setTextColor(Color.parseColor(mVar2.v));
                    }
                    int i3 = 2;
                    if (!mVar2.u.isEmpty()) {
                        GradientDrawable gradientDrawableD = x0.d(0);
                        gradientDrawableD.setColor(Color.parseColor(mVar2.u.replace(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, "#80")));
                        gradientDrawableD.setGradientCenter(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.75f);
                        gradientDrawableD.setCornerRadius(TypedValue.applyDimension(1, 8.0f, ((Activity) mVar2.E.get()).getResources().getDisplayMetrics()));
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setColor(Color.parseColor(mVar2.u));
                        gradientDrawable.setGradientCenter(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.75f);
                        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 8.0f, ((Activity) mVar2.E.get()).getResources().getDisplayMetrics()));
                        mVar2.f27264h.setProgressDrawable(new LayerDrawable(new Drawable[]{gradientDrawableD, new ClipDrawable(gradientDrawable, 8388611, 1)}));
                    }
                    ProgressBar progressBar = mVar2.f27264h;
                    ObjectAnimator duration = ObjectAnimator.ofInt(progressBar, "progress", progressBar.getProgress(), 100).setDuration(5000L);
                    duration.addUpdateListener(new w(mVar2, i2));
                    duration.start();
                    if (mVar2.z.longValue() == 0) {
                        mVar2.f27260d.setVisibility(0);
                        mVar2.p.setVisibility(0);
                        mVar2.f27263g.setVisibility(0);
                        mVar2.f27267k.setVisibility(8);
                        mVar2.f27269m.setVisibility(8);
                    }
                    duration.addListener(new e1(mVar2, str, z2, 3));
                    mVar2.f27265i.setOnClickListener(new j(mVar2, duration, str, i3));
                    mVar2.b.setOnDismissListener(new h(mVar2, duration));
                    mVar2.A.q();
                } else {
                    mVar2.f27259c.setText(str);
                    mVar2.f27268l.setText("Submit OTP");
                    mVar2.n.setEnabled(true);
                    mVar2.c((Activity) mVar2.E.get());
                    mVar2.A.s(str);
                    mVar2.A.q();
                }
            }
            if (mVar2.f27259c.getText().toString().trim().length() == 0) {
                mVar2.A.s(str);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.T1 = true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i2, strArr, iArr);
        this.C1.onRequestPermissionsResult(i2, strArr, iArr);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        CRes cRes;
        super.onResume();
        if (!this.T1 || (cRes = this.f27239i) == null || cRes.getAcsUiType() == null || !this.f27239i.getAcsUiType().equals("04")) {
            return;
        }
        if (this.f27239i.getChallengeAddInfo() != null && !this.f27239i.getChallengeAddInfo().isEmpty()) {
            this.C0 = true;
        }
        if (this.f27239i.getChallengeAddInfo() == null || this.f27239i.getChallengeAddInfo().isEmpty() || this.a2) {
            return;
        }
        boolean z = this.C0;
        TextView textView = this.D;
        if (!z) {
            textView.setVisibility(8);
            this.B.setVisibility(0);
        } else {
            textView.setVisibility(0);
            this.B.setVisibility(8);
            this.C.setVisibility(8);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable("uic", a.w.o);
        bundle.putSerializable("configChanged", Boolean.TRUE);
        bundle.putBoolean("refresh_ui", true);
        bundle.putSerializable("configParameters", in.swiggy.android.widgetlist.menufooter.di.a.f79551c);
        bundle.putLong("timeValue", this.w2);
    }

    @Override // com.payu.otpparser.OtpCallback
    public final void onUserDenied() {
        m mVar = this.u2;
        if (mVar != null) {
            mVar.a();
        }
    }
}
