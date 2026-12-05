package qwsnv;

import android.text.TextUtils;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import krrvc.oohtx;
import krrvc.rcibs;

/* JADX INFO: loaded from: classes8.dex */
public final class rmqfk implements HostnameVerifier, jmjou.rmqfk {

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public jmjou.jmjou f90910irjuc;

    @Override // jmjou.rmqfk
    public final void init(jmjou.jmjou jmjouVar, jmjou.jmjou.chmha chmhaVar) {
        this.f90910irjuc = jmjouVar;
    }

    @Override // jmjou.rmqfk
    public final boolean isCachingAllowed() {
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        this.f90910irjuc.getClass();
        Boolean bool = (Boolean) jmjou.jmjou.irjuc("com.phonepe.android.sdk.isUAT");
        String str2 = wlgrx.chmha(oohtx.irjuc(bool)).f90921cqqlq;
        CharSequence charSequence = (oohtx.irjuc(bool) ? wlgrx.irjuc.API_UAT : wlgrx.irjuc.API_PRODUCTION).f90921cqqlq;
        if (!TextUtils.isEmpty(str)) {
            if (str.contains(str2) || str.contains(charSequence)) {
                return HttpsURLConnection.getDefaultHostnameVerifier().verify(str2, sSLSession);
            }
            if (!TextUtils.isEmpty(null)) {
                throw null;
            }
        }
        rcibs.cqqlq("CustomHostNameVerifier", "Detected an SSLSession coming from an unknown host. Aborting !!!");
        return false;
    }
}
