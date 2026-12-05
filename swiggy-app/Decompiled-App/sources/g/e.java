package g;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.amazon.identity.auth.device.api.SDKInfo;
import com.amazon.identity.auth.device.authorization.Service;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.endpoint.AbstractHTTPSRequest;
import com.amazon.identity.auth.device.env.LWAEnvironment;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.util.Constants;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threedsbase.constants.APIConstants;
import java.io.IOException;
import java.io.OutputStream;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Locale;
import java.util.UUID;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e extends AbstractHTTPSRequest {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f27453j = "LWAAndroidSDK/3.0.7/Android/" + Build.VERSION.RELEASE + RemoteSettings.FORWARD_SLASH_STRING + Build.MODEL;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f27454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f27455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f27456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f27457g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f27458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AppInfo f27459i;

    public e(Context context, AppInfo appInfo) {
        ApplicationInfo applicationInfo;
        String str;
        this.f27458h = context;
        this.f27459i = appInfo;
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        try {
            applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            applicationInfo = null;
        }
        this.f27455e = (String) (applicationInfo != null ? packageManager.getApplicationLabel(applicationInfo) : context.getPackageName());
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.getMessage();
            str = "N/A";
        }
        this.f27456f = str;
        this.f27457g = SDKInfo.VERSION;
        this.f27454d = new ArrayList(10);
    }

    @Override // com.amazon.identity.auth.device.endpoint.AbstractHTTPSRequest
    public final String b() {
        String strL = l();
        h.a endpointDomainBuilder = LWAEnvironment.getEndpointDomainBuilder(this.f27458h, this.f27459i);
        endpointDomainBuilder.b = Service.PANDA;
        endpointDomainBuilder.f27487c = o();
        return new URL(androidx.camera.camera2.internal.l.o(endpointDomainBuilder.a(), strL)).toString();
    }

    @Override // com.amazon.identity.auth.device.endpoint.AbstractHTTPSRequest
    public final void f() {
        Pair pair = new Pair(Constants.Network.USER_AGENT_HEADER, f27453j);
        ArrayList arrayList = this.f14819c;
        arrayList.add(pair);
        arrayList.add(new Pair("Accept-Language", Locale.getDefault().getLanguage() + "-" + Locale.getDefault().getCountry()));
        arrayList.add(new Pair("Accept", "application/json"));
        arrayList.add(new Pair(APIConstants.ACCEPT_CHARSET, "UTF-8"));
        arrayList.add(new Pair("X-Amzn-RequestId", UUID.randomUUID().toString()));
        arrayList.addAll(m());
    }

    @Override // com.amazon.identity.auth.device.endpoint.AbstractHTTPSRequest
    public final void g() {
        ArrayList arrayListN = n();
        ArrayList arrayList = this.f27454d;
        arrayList.addAll(arrayListN);
        arrayList.add(new Pair("app_name", this.f27455e));
        String str = this.f27456f;
        if (str != null) {
            arrayList.add(new Pair("app_version", str));
        }
        String str2 = Build.MANUFACTURER;
        if (!TextUtils.isEmpty(str2) && !str2.equals("unknown")) {
            arrayList.add(new Pair("di.hw.name", str2));
        }
        String str3 = Build.MODEL;
        if (!TextUtils.isEmpty(str3) && !str3.equals("unknown")) {
            arrayList.add(new Pair("di.hw.version", str3));
        }
        arrayList.add(new Pair("di.os.name", LoggingConstants.THREE_DS_ANDROID));
        String str4 = Build.VERSION.RELEASE;
        if (!TextUtils.isEmpty(str4) && !str4.equals("unknown")) {
            arrayList.add(new Pair("di.os.version", str4));
        }
        arrayList.add(new Pair("di.sdk.version", this.f27457g));
    }

    @Override // com.amazon.identity.auth.device.endpoint.AbstractHTTPSRequest
    public void h(HttpsURLConnection httpsURLConnection) throws ProtocolException {
        httpsURLConnection.setRequestMethod(APIConstants.HTTP_REQUEST_TYPE_POST);
    }

    @Override // com.amazon.identity.auth.device.endpoint.AbstractHTTPSRequest
    public void j(HttpsURLConnection httpsURLConnection) throws IOException {
        httpsURLConnection.setDoOutput(true);
        String strP = p();
        if (TextUtils.isEmpty(strP)) {
            return;
        }
        byte[] bytes = strP.getBytes("UTF-8");
        httpsURLConnection.setFixedLengthStreamingMode(bytes.length);
        OutputStream outputStream = httpsURLConnection.getOutputStream();
        try {
            outputStream.write(bytes);
        } finally {
            try {
                outputStream.flush();
            } catch (IOException unused) {
            }
            try {
                outputStream.close();
            } catch (IOException unused2) {
            }
        }
    }

    public abstract String l();

    public abstract ArrayList m();

    public abstract ArrayList n();

    public boolean o() {
        return false;
    }

    public String p() {
        StringBuilder sb = new StringBuilder();
        ArrayList<Pair> arrayList = this.f27454d;
        for (Pair pair : arrayList) {
            if (pair != null) {
            }
        }
        boolean z = true;
        for (Pair pair2 : arrayList) {
            if (!TextUtils.isEmpty((CharSequence) pair2.first) && !TextUtils.isEmpty((CharSequence) pair2.second)) {
                if (z) {
                    z = false;
                } else {
                    sb.append("&");
                }
                sb.append(URLEncoder.encode((String) pair2.first, "UTF-8"));
                sb.append("=");
                sb.append(URLEncoder.encode((String) pair2.second, "UTF-8"));
            }
        }
        return sb.toString();
    }
}
