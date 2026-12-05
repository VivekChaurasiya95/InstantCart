package com.amazonaws.waf.mobilesdk.j;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.ViewConfiguration;
import com.amazonaws.waf.mobilesdk.publicmodel.WAFToken;
import com.amazonaws.waf.mobilesdk.publicmodel.isTokenNullOrEmpty;
import com.amazonaws.waf.mobilesdk.token.WAFConfiguration;
import java.lang.reflect.Method;
import java.sql.Timestamp;
import java.util.Random;
import lombok.Generated;

/* JADX INFO: loaded from: classes.dex */
public abstract class findFromException {
    public static values e1(WAFToken wAFToken, WAFConfiguration wAFConfiguration) {
        values valuesVar = new values();
        valuesVar.e1 = wAFToken;
        valuesVar.findFromException = new Timestamp((wAFConfiguration.getTokenRefreshDelaySec() * 1000) + System.currentTimeMillis());
        return valuesVar;
    }

    public abstract boolean SDKError();

    public abstract WAFToken e1();

    public abstract com.amazonaws.waf.mobilesdk.publicmodel.SDKError valueOf();

    public abstract void valueOf$6416a96(Object obj);

    public static final class e1 extends findFromException {
        private com.amazonaws.waf.mobilesdk.publicmodel.SDKError SDKError = com.amazonaws.waf.mobilesdk.publicmodel.SDKError.TOKEN_NOT_ACQUIRED;
        private WAFToken findFromException;

        public static /* synthetic */ com.amazonaws.waf.mobilesdk.publicmodel.SDKError e1(e1 e1Var, com.amazonaws.waf.mobilesdk.publicmodel.SDKError sDKError) {
            e1Var.SDKError = sDKError;
            return sDKError;
        }

        public static /* synthetic */ WAFToken findFromException(e1 e1Var, WAFToken wAFToken) {
            e1Var.findFromException = wAFToken;
            return wAFToken;
        }

        @Override // com.amazonaws.waf.mobilesdk.j.findFromException
        public final boolean SDKError() {
            return false;
        }

        @Override // com.amazonaws.waf.mobilesdk.j.findFromException
        @Generated
        public final com.amazonaws.waf.mobilesdk.publicmodel.SDKError valueOf() {
            return this.SDKError;
        }

        @Override // com.amazonaws.waf.mobilesdk.j.findFromException
        public final void valueOf$6416a96(Object obj) throws Throwable {
            try {
                Object[] objArr = {this.SDKError.getMetricName(), Double.valueOf(1.0d), isTokenNullOrEmpty.SDKError.values};
                Object objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-892793581);
                if (objFindFromException == null) {
                    objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.values((char) (2538 - Color.alpha(0)), (ViewConfiguration.getLongPressTimeout() >> 16) + 336, Gravity.getAbsoluteGravity(0, 0) + 43, 780266997, false, "SDKError", new Class[]{isTokenNullOrEmpty.findFromException.class, Double.TYPE, isTokenNullOrEmpty.SDKError.class});
                }
                ((Method) objFindFromException).invoke(obj, objArr);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }

        @Override // com.amazonaws.waf.mobilesdk.j.findFromException
        @Generated
        public final WAFToken e1() {
            return this.findFromException;
        }
    }

    public static final class values extends findFromException {
        public static int SDKError;
        public static int values;
        private WAFToken e1;
        private Timestamp findFromException;

        public static int findFromException() {
            int i2 = SDKError;
            int i3 = i2 % 7486383;
            SDKError = i2 + 1;
            if (i3 != 0) {
                return values;
            }
            int iNextInt = new Random().nextInt(1096111053);
            values = iNextInt;
            return iNextInt;
        }

        @Override // com.amazonaws.waf.mobilesdk.j.findFromException
        public final boolean SDKError() {
            return new Timestamp(System.currentTimeMillis()).before(this.findFromException);
        }

        @Override // com.amazonaws.waf.mobilesdk.j.findFromException
        public final com.amazonaws.waf.mobilesdk.publicmodel.SDKError valueOf() {
            if (new Timestamp(System.currentTimeMillis()).before(this.findFromException)) {
                return null;
            }
            return com.amazonaws.waf.mobilesdk.publicmodel.SDKError.TOKEN_EXPIRED;
        }

        @Override // com.amazonaws.waf.mobilesdk.j.findFromException
        public final void valueOf$6416a96(Object obj) throws Throwable {
            try {
                Object[] objArr = {isTokenNullOrEmpty.findFromException.findFromException, Double.valueOf(this.findFromException.getTime()), isTokenNullOrEmpty.SDKError.findFromException};
                Object objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.findFromException(-892793581);
                if (objFindFromException == null) {
                    objFindFromException = com.amazonaws.waf.mobilesdk.a.e1.values((char) (TextUtils.indexOf("", "", 0) + 2538), 335 - TextUtils.indexOf((CharSequence) "", '0'), 43 - TextUtils.getCapsMode("", 0, 0), 780266997, false, "SDKError", new Class[]{isTokenNullOrEmpty.findFromException.class, Double.TYPE, isTokenNullOrEmpty.SDKError.class});
                }
                ((Method) objFindFromException).invoke(obj, objArr);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }

        @Override // com.amazonaws.waf.mobilesdk.j.findFromException
        @Generated
        public final WAFToken e1() {
            return this.e1;
        }
    }
}
