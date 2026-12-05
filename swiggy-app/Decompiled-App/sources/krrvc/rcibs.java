package krrvc;

import android.util.Log;
import androidx.activity.a;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.phonepe.intent.sdk.api.PhonePe;
import rmqfk.hnxwl;

/* JADX INFO: loaded from: classes8.dex */
public final class rcibs {

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public static cqqlq f88747irjuc;

    public static class cqqlq extends irjuc {
        public cqqlq() {
            super(0);
        }
    }

    @Instrumented
    public static class irjuc {

        /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
        public hnxwl f88748irjuc;

        public irjuc() {
        }

        public void chmha(String str, int i2, String str2) {
            if (cqqlq(1)) {
                StringBuilder sbR = a.r(i2, "Message: ", str, "\nLine Number: ", "\nSourceId: ");
                sbR.append(str2);
                LogInstrumentation.i("WebViewConsole", sbR.toString());
            }
        }

        public final boolean cqqlq(int i2) {
            try {
                if (PhonePe.getObjectFactory() != null) {
                    hnxwl hnxwlVar = (hnxwl) PhonePe.getObjectFactory().irjuc(hnxwl.class);
                    this.f88748irjuc = hnxwlVar;
                    if (hnxwlVar.f90951cqqlq.irjuc().getBoolean("areWebLogsEnabled", false) && this.f88748irjuc.f90951cqqlq.irjuc().getInt("webLogsLevel", 3) <= i2) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
            return false;
        }

        public final boolean irjuc(int i2) {
            try {
                if (PhonePe.getObjectFactory() != null) {
                    hnxwl hnxwlVar = (hnxwl) PhonePe.getObjectFactory().irjuc(hnxwl.class);
                    this.f88748irjuc = hnxwlVar;
                    if (hnxwlVar.f90951cqqlq.irjuc().getBoolean("areAndroidLogsEnabled", false) && this.f88748irjuc.f90951cqqlq.irjuc().getInt("androidLogsLevel", 3) <= i2) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
            return false;
        }

        public void jmjou(String str, int i2, String str2) {
            if (cqqlq(1)) {
                StringBuilder sbR = a.r(i2, "Message: ", str, "\nLine Number: ", "\nSourceId: ");
                sbR.append(str2);
                LogInstrumentation.i("WebViewConsole", sbR.toString());
            }
        }

        public void rmqfk(String str, int i2, String str2) {
            if (cqqlq(2)) {
                StringBuilder sbR = a.r(i2, "Message: ", str, "\nLine Number: ", "\nSourceId: ");
                sbR.append(str2);
                LogInstrumentation.w("WebViewConsole", sbR.toString());
            }
        }

        public /* synthetic */ irjuc(int i2) {
            this();
        }

        public void chmha(String str, String str2) {
            if (irjuc(1)) {
                LogInstrumentation.i(str, str2);
            }
        }

        public void jmjou(String str, String str2) {
            if (irjuc(0)) {
                LogInstrumentation.v(str, str2);
            }
        }

        public void rmqfk(String str, String str2) {
            if (irjuc(2)) {
                LogInstrumentation.w(str, str2);
            }
        }

        public void cqqlq(String str, String str2) {
            if (irjuc(3)) {
                LogInstrumentation.e(str, str2);
            }
        }

        public void irjuc(String str, String str2, Exception exc) {
            if (irjuc(3)) {
                LogInstrumentation.e(str, str2, exc);
            }
        }

        public void cqqlq(String str, int i2, String str2) {
            if (cqqlq(3)) {
                StringBuilder sbR = a.r(i2, "Message: ", str, "\nLine Number: ", "\nSourceId: ");
                sbR.append(str2);
                LogInstrumentation.e("WebViewConsole", sbR.toString());
            }
        }

        public void irjuc(String str, String str2) {
            if (irjuc(0)) {
                LogInstrumentation.d(str, str2);
            }
        }

        public void irjuc(String str, int i2, String str2) {
            if (cqqlq(0)) {
                StringBuilder sbR = a.r(i2, "Message: ", str, "\nLine Number: ", "\nSourceId: ");
                sbR.append(str2);
                LogInstrumentation.d("WebViewConsole", sbR.toString());
            }
        }

        public void irjuc() {
            if (irjuc(3)) {
                Log.wtf(PhonePe.TAG, "failed to get application applicationInfo or applicationMetaData");
            }
        }
    }

    public static void chmha(String str, String str2) {
        cqqlq cqqlqVar = f88747irjuc;
        if (cqqlqVar != null) {
            cqqlqVar.chmha(str, str2);
        }
    }

    public static void cqqlq(String str, String str2) {
        cqqlq cqqlqVar = f88747irjuc;
        if (cqqlqVar != null) {
            cqqlqVar.cqqlq(str, str2);
        }
    }

    public static void irjuc(String str, String str2) {
        cqqlq cqqlqVar = f88747irjuc;
        if (cqqlqVar != null) {
            cqqlqVar.irjuc(str, str2);
        }
    }

    public static void jmjou(String str, String str2) {
        cqqlq cqqlqVar = f88747irjuc;
        if (cqqlqVar != null) {
            cqqlqVar.jmjou(str, str2);
        }
    }

    public static void irjuc(String str, String str2, Exception exc) {
        cqqlq cqqlqVar = f88747irjuc;
        if (cqqlqVar != null) {
            cqqlqVar.irjuc(str, str2, exc);
        }
    }
}
