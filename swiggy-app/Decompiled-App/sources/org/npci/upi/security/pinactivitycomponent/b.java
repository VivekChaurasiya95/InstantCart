package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import android.os.ResultReceiver;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f90650a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f90651c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private x f90655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private i f90656h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Locale f90657i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private in.org.npci.commonlibrary.b f90658j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private g f90659k;
    private Map<String, Properties> b = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Properties f90654f = a(CLConstants.CL_PROPERTIES);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Properties f90652d = a(CLConstants.VALIDATION_PROPERTIES);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Properties f90653e = a(CLConstants.VERSION_PROPERTIES);

    public b(Context context, l lVar) {
        this.f90650a = lVar;
        this.f90657i = lVar.b();
        this.f90651c = context;
        this.f90658j = lVar.c();
        Locale locale = this.f90657i;
        if (locale != null) {
            this.b.put(locale.getLanguage(), a("cl-messages_" + this.f90657i.getLanguage() + ".properties"));
        } else {
            Locale locale2 = new Locale(CLConstants.DEFAULT_LANGUAGE_PREFERENCE);
            this.b.put(locale2.getLanguage(), a("cl-messages_" + locale2.getLanguage() + ".properties"));
        }
        this.f90659k = lVar.d();
        this.f90655g = new x(this);
        if (lVar.c() == null || lVar.a() == null) {
            return;
        }
        this.f90656h = new i(this.f90658j, this.f90659k, lVar.a());
    }

    public Properties a(String str) {
        Properties properties = new Properties();
        try {
            properties.load(this.f90651c.getAssets().open(str));
            return properties;
        } catch (IOException e2) {
            q.a("AssetsPropertyReader", e2.toString());
            return properties;
        }
    }

    public i b() {
        l lVar;
        if (this.f90656h == null && (lVar = this.f90650a) != null) {
            this.f90658j = lVar.c();
            this.f90656h = new i(this.f90650a.c(), this.f90650a.d(), this.f90650a.a());
        }
        q.b("Common Library", "get Encryptor");
        q.b("Common Library", "Input Analyzer :" + this.f90650a);
        return this.f90656h;
    }

    public ResultReceiver c() {
        l lVar = this.f90650a;
        if (lVar == null) {
            return null;
        }
        return lVar.e();
    }

    public x a() {
        return this.f90655g;
    }

    public String b(String str) {
        Properties properties = this.f90653e;
        if (properties != null) {
            return properties.getProperty(str);
        }
        return null;
    }
}
