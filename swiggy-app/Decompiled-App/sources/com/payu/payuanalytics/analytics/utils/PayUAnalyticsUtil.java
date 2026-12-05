package com.payu.payuanalytics.analytics.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import in.juspay.hyper.constants.LogCategory;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.payu.payuanalytics.analytics.utils.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\"\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0004J\"\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004J.\u0010\u000f\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/payu/payuanalytics/analytics/utils/PayUAnalyticsUtil;", "", "()V", "TAG", "", "checkNetwork", "", "c", "Landroid/content/Context;", "deleteSharedPrefKey", "", LogCategory.CONTEXT, HexAttribute.HEX_ATTR_FILENAME, PayU3DS2Constants.KEY, "getStringSharedPreference", "setStringSharedPreference", "value", "mobileanalytics_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class PayUAnalyticsUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final PayUAnalyticsUtil f25236a = new PayUAnalyticsUtil();

    public final void a(Context context, String str, String str2, String str3) {
        if (context == null || str == null) {
            return;
        }
        SharedPrefsUtils sharedPrefsUtils = SharedPrefsUtils.f25237a;
        sharedPrefsUtils.b(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        sharedPreferences.getClass();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (str3 != null && editorEdit != null) {
            String strEncodeToString = null;
            try {
                SecretKey secretKeyB = sharedPrefsUtils.b(context);
                if (secretKeyB != null) {
                    Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
                    cipher.init(1, secretKeyB);
                    byte[] bytes = str3.getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    byte[] bArrDoFinal = cipher.doFinal(bytes);
                    byte[] iv = cipher.getIV();
                    byte[] bArr = new byte[iv.length + bArrDoFinal.length];
                    System.arraycopy(iv, 0, bArr, 0, iv.length);
                    System.arraycopy(bArrDoFinal, 0, bArr, iv.length, bArrDoFinal.length);
                    strEncodeToString = Base64.encodeToString(bArr, 0);
                }
            } catch (Exception e2) {
                LogInstrumentation.d("b", Intrinsics.i(e2.getLocalizedMessage(), "encrypt:Exception"));
            }
            editorEdit.putString(str2, String.valueOf(strEncodeToString));
        }
        if (editorEdit == null) {
            return;
        }
        editorEdit.apply();
    }

    public final String b(Context context, @NotNull String str, @NotNull String str2) {
        SharedPreferences.Editor editorClear;
        String string;
        str.getClass();
        str2.getClass();
        if (context == null) {
            return null;
        }
        SharedPrefsUtils sharedPrefsUtils = SharedPrefsUtils.f25237a;
        str.getClass();
        try {
            try {
                sharedPrefsUtils.b(context);
                SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
                sharedPreferences.getClass();
                if (str2 == null || (string = sharedPreferences.getString(str2, "")) == null) {
                    return null;
                }
                return sharedPrefsUtils.a(context, string);
            } catch (Exception unused) {
                sharedPrefsUtils.b(context);
                SharedPreferences sharedPreferences2 = context.getSharedPreferences(str, 0);
                sharedPreferences2.getClass();
                SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
                if (editorEdit != null && (editorClear = editorEdit.clear()) != null) {
                    editorClear.apply();
                }
                return "";
            }
        } catch (Exception e2) {
            LogInstrumentation.d("b", Intrinsics.i(e2.getLocalizedMessage(), "removeAllFromSharedPref:Exception"));
        }
        LogInstrumentation.d("b", Intrinsics.i(e2.getLocalizedMessage(), "removeAllFromSharedPref:Exception"));
        return "";
    }

    public final void a(@NotNull Context context, String str, String str2) {
        context.getClass();
        if (str != null) {
            SharedPrefsUtils sharedPrefsUtils = SharedPrefsUtils.f25237a;
            context.getClass();
            sharedPrefsUtils.b(context);
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            sharedPreferences.getClass();
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (editorEdit != null) {
                editorEdit.remove(str2);
            }
            if (editorEdit == null) {
                return;
            }
            editorEdit.apply();
        }
    }
}
