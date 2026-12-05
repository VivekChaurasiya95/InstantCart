package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public class c extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f90660a;
    private String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f90661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f90662d;

    public c(Context context, String str, String str2) {
        this.f90660a = "CLException";
        this.b = str;
        this.f90661c = str2;
        this.f90662d = context;
        a(context, str2);
    }

    public void a(Context context, String str) {
        InputStream inputStreamOpen;
        Properties properties = new Properties();
        try {
            inputStreamOpen = context.getAssets().open(CLConstants.PROPERTIES_FILE_NEME);
        } catch (IOException e2) {
            LogInstrumentation.e(this.f90660a, e2.getLocalizedMessage());
            inputStreamOpen = null;
        }
        try {
            properties.load(inputStreamOpen);
        } catch (IOException e3) {
            LogInstrumentation.e(this.f90660a, e3.getLocalizedMessage());
        }
        this.f90661c = properties.getProperty(str);
        LogInstrumentation.e(this.f90660a, "ErrorMsg: " + this.f90661c);
    }

    public String b() {
        return this.f90661c;
    }

    public c(Context context, String str, String str2, Throwable th) {
        super(th);
        this.f90660a = "CLException";
        this.b = str;
        this.f90661c = str2;
        this.f90662d = context;
        a(context, str2);
    }

    public String a() {
        return this.b;
    }
}
