package com.amazonaws.waf.mobilesdk.token;

import android.content.Context;
import android.graphics.Color;
import android.view.MotionEvent;
import android.view.View;
import androidx.activity.d;
import com.amazonaws.waf.mobilesdk.a.e1;
import com.amazonaws.waf.mobilesdk.j.SDKError;
import com.amazonaws.waf.mobilesdk.j.findFromException;
import com.amazonaws.waf.mobilesdk.publicmodel.WAFToken;
import com.amazonaws.waf.mobilesdk.publicmodel.values;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class WAFTokenProvider {
    private SDKError SDKError;
    private WAFConfiguration findFromException;
    private ExecutorService values;

    public WAFTokenProvider(Context context, WAFConfiguration wAFConfiguration) throws Throwable {
        try {
            Object objFindFromException = e1.findFromException(546297107);
            this.values = (ExecutorService) ((Method) (objFindFromException == null ? e1.values((char) (MotionEvent.axisFromString("") + 63085), Color.red(0) + 94, View.resolveSize(0, 0) + 43, -993577483, false, "values", new Class[0]) : objFindFromException)).invoke(null, null);
            this.findFromException = wAFConfiguration;
            this.SDKError = new SDKError(context, wAFConfiguration);
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void valueOf(WAFTokenResultCallback wAFTokenResultCallback) {
        SDKError.valueOf((findFromException) SDKError.findFromException(values.valueOf(), 1079202022, values.valueOf(), new Object[]{this.SDKError}, -1079202017, values.valueOf(), values.valueOf()), (List<WAFTokenResultCallback>) Arrays.asList(wAFTokenResultCallback));
    }

    public WAFToken getToken() {
        boolean zIsBackgroundRefreshEnabled = this.findFromException.isBackgroundRefreshEnabled();
        SDKError sDKError = this.SDKError;
        if (zIsBackgroundRefreshEnabled) {
            int iValueOf = values.valueOf();
            int iValueOf2 = values.valueOf();
            int iValueOf3 = values.valueOf();
            return ((findFromException) SDKError.findFromException(values.valueOf(), -1318993240, iValueOf2, new Object[]{sDKError}, 1318993240, iValueOf3, iValueOf)).e1();
        }
        int iValueOf4 = values.valueOf();
        int iValueOf5 = values.valueOf();
        int iValueOf6 = values.valueOf();
        return ((findFromException) SDKError.findFromException(values.valueOf(), 1079202022, iValueOf5, new Object[]{sDKError}, -1079202017, iValueOf6, iValueOf4)).e1();
    }

    public void loadTokenIntoProvider(String str) {
        Object[] objArr = {this.SDKError, str};
        int iValueOf = values.valueOf();
        SDKError.findFromException(values.valueOf(), -923948785, values.valueOf(), objArr, 923948788, values.valueOf(), iValueOf);
    }

    public void onTokenReady(WAFTokenResultCallback wAFTokenResultCallback) {
        Runnable dVar = !this.findFromException.isBackgroundRefreshEnabled() ? new d(6, this, wAFTokenResultCallback) : this.SDKError.SDKError(wAFTokenResultCallback);
        if (dVar != null) {
            this.values.execute(dVar);
        }
    }

    public void setTokenRefreshObserver(WAFTokenRefreshObserver wAFTokenRefreshObserver) {
        this.SDKError.findFromException(wAFTokenRefreshObserver);
    }

    public void shutdown() {
        ExecutorService executorService = this.values;
        if (executorService != null) {
            executorService.shutdown();
        }
        this.SDKError.e1();
    }

    public void storeTokenInCookieStorage(WAFToken wAFToken) throws Throwable {
        this.SDKError.findFromException(wAFToken);
    }
}
