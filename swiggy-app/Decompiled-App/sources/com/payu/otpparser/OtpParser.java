package com.payu.otpparser;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Base64;
import androidx.activity.ComponentActivity;
import androidx.annotation.Keep;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.n;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 &2\u00020\u0001:\u0001&B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u0017\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\"\u0010\u001dR\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/payu/otpparser/OtpParser;", "Lcom/payu/otpparser/OtpHandlerCallback;", "Landroidx/activity/ComponentActivity;", "activity", "<init>", "(Landroidx/activity/ComponentActivity;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "", "onActivityResult", "(IILandroid/content/Intent;)V", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Lcom/payu/otpparser/OtpCallback;", "otpCallback", "startListening", "(Lcom/payu/otpparser/OtpCallback;)V", "Landroid/os/Bundle;", "bundle", "(Lcom/payu/otpparser/OtpCallback;Landroid/os/Bundle;)V", "stopListening", "()V", "Lcom/payu/otpparser/FragCallback;", "fragCallback", "setFragCallback", "(Lcom/payu/otpparser/FragCallback;)V", "lifeCycleOnDestroy", "Lcom/payu/otpparser/a;", "handler", "Lcom/payu/otpparser/a;", "Companion", "payu-otp-parser-android_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class OtpParser implements OtpHandlerCallback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static volatile OtpParser b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public a f25142a;

    @Keep
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/payu/otpparser/OtpParser$Companion;", "", "()V", "instance", "Lcom/payu/otpparser/OtpParser;", "getInstance", "activity", "Landroidx/activity/ComponentActivity;", "payu-otp-parser-android_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OtpParser getInstance(@NotNull ComponentActivity activity) {
            OtpParser otpParser;
            activity.getClass();
            OtpParser otpParser2 = OtpParser.b;
            if (otpParser2 != null) {
                return otpParser2;
            }
            synchronized (this) {
                otpParser = OtpParser.b;
                if (otpParser == null) {
                    otpParser = new OtpParser(activity, null);
                    OtpParser.b = otpParser;
                }
            }
            return otpParser;
        }

        private Companion() {
        }
    }

    public OtpParser(ComponentActivity componentActivity) {
        componentActivity.getClass();
        a aVar = new a();
        aVar.f25143a = componentActivity;
        aVar.b = this;
        this.f25142a = aVar;
        componentActivity.getLifecycle().addObserver(this.f25142a);
    }

    @NotNull
    public static final OtpParser getInstance(@NotNull ComponentActivity componentActivity) {
        return INSTANCE.getInstance(componentActivity);
    }

    @Override // com.payu.otpparser.OtpHandlerCallback
    public void lifeCycleOnDestroy() {
        b = null;
    }

    public final void onActivityResult(int requestCode, int resultCode, Intent data) {
        OtpCallback otpCallback;
        String value;
        a aVar = this.f25142a;
        aVar.getClass();
        if (resultCode == -1 && data != null) {
            String stringExtra = data.getStringExtra("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
            if (stringExtra == null) {
                value = null;
            } else {
                n nVarB = new Regex("\\b(\\d{6,8})").b(stringExtra);
                if (nVarB == null || (value = nVarB.getValue()) == null) {
                    value = "";
                }
            }
            OtpCallback otpCallback2 = in.swiggy.android.accounts.utils.b.f29706a;
            if (otpCallback2 != null) {
                value.getClass();
                otpCallback2.onOtpReceived(value);
            }
        } else if (resultCode == 0 && (otpCallback = in.swiggy.android.accounts.utils.b.f29706a) != null) {
            otpCallback.onUserDenied();
        }
        aVar.d();
    }

    public final void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        permissions.getClass();
        grantResults.getClass();
        a aVar = this.f25142a;
        aVar.getClass();
        ComponentActivity componentActivity = aVar.f25143a;
        if (requestCode == 1003) {
            if (grantResults.length != 0 && grantResults[0] == 0) {
                if (androidx.compose.ui.graphics.b.a(componentActivity, "android.permission.RECEIVE_SMS") == 0) {
                    b.a("Runtime Permission Granted");
                    aVar.a();
                    return;
                }
                return;
            }
            b.a("Runtime Permission Denyied ");
            if (componentActivity != null && !componentActivity.isFinishing()) {
                d.C();
                SharedPreferences sharedPreferences = componentActivity.getSharedPreferences("OTP_PARSER_PREF", 0);
                sharedPreferences.getClass();
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                if (editorEdit != null) {
                    String strValueOf = String.valueOf(true);
                    String strEncodeToString = null;
                    try {
                        SecretKey secretKeyC = d.C();
                        if (secretKeyC != null) {
                            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
                            cipher.init(1, secretKeyC);
                            byte[] bytes = strValueOf.getBytes(Charsets.UTF_8);
                            bytes.getClass();
                            byte[] bArrDoFinal = cipher.doFinal(bytes);
                            byte[] iv = cipher.getIV();
                            byte[] bArr = new byte[iv.length + bArrDoFinal.length];
                            System.arraycopy(iv, 0, bArr, 0, iv.length);
                            System.arraycopy(bArrDoFinal, 0, bArr, iv.length, bArrDoFinal.length);
                            strEncodeToString = Base64.encodeToString(bArr, 0);
                        }
                    } catch (Exception e2) {
                        LogInstrumentation.d(d.class.getSimpleName(), Intrinsics.i(e2.getLocalizedMessage(), "encrypt:Exception"));
                    }
                    editorEdit.putString("android.permission.RECEIVE_SMS", strEncodeToString);
                }
                if (editorEdit != null) {
                    editorEdit.apply();
                }
            }
            OtpCallback otpCallback = in.swiggy.android.accounts.utils.b.f29706a;
            if (otpCallback == null) {
                return;
            }
            otpCallback.onUserDenied();
        }
    }

    public final void setFragCallback(@NotNull FragCallback fragCallback) {
        fragCallback.getClass();
        a aVar = this.f25142a;
        aVar.getClass();
        fragCallback.getClass();
        aVar.f25145d = fragCallback;
    }

    public final void startListening(@NotNull OtpCallback otpCallback, @NotNull Bundle bundle) {
        otpCallback.getClass();
        bundle.getClass();
        in.swiggy.android.accounts.utils.b.f29706a = otpCallback;
        this.f25142a.getClass();
        bundle.getClass();
        if (bundle.get("merchant_key") != null) {
            Object obj = bundle.get("merchant_key");
            if (obj == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                return;
            }
        }
        if (bundle.get("txnid") != null) {
            Object obj2 = bundle.get("txnid");
            if (obj2 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                return;
            }
        }
        this.f25142a.b();
    }

    public final void stopListening() {
        this.f25142a.d();
    }

    public /* synthetic */ OtpParser(ComponentActivity componentActivity, DefaultConstructorMarker defaultConstructorMarker) {
        this(componentActivity);
    }

    public final void startListening(@NotNull OtpCallback otpCallback) {
        otpCallback.getClass();
        in.swiggy.android.accounts.utils.b.f29706a = otpCallback;
        this.f25142a.b();
    }
}
