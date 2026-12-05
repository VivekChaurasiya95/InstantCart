package in.swiggy.android.feature.fingerprint;

import android.content.SharedPreferences;
import android.util.Base64;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityServiceException;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import in.swiggy.android.feature.fingerprint.apiintegrity.f;
import in.swiggy.android.swiggylynx.plugin.tns.ApiIntegrityError;
import java.security.KeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.m;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f48809a;
    public final in.swiggy.android.analytics.newrelic.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f48810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f48811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ApiIntegrityError f48812e;

    public a(SharedPreferences sharedPreferences, in.swiggy.android.analytics.newrelic.b bVar) {
        sharedPreferences.getClass();
        bVar.getClass();
        this.f48809a = sharedPreferences;
        this.b = bVar;
        this.f48811d = "";
    }

    public static String b(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        String strEncodeToString = Base64.encodeToString(messageDigest.digest(bytes), 11);
        strEncodeToString.getClass();
        return strEncodeToString;
    }

    public static void g(String str, String str2) throws KeyException {
        if (StringsKt.u0(str).toString().length() == 0 || StringsKt.u0(str2).toString().length() == 0) {
            throw new KeyException();
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a8 A[PHI: r5
  0x00a8: PHI (r5v4 java.lang.String) = (r5v3 java.lang.String), (r5v10 java.lang.String) binds: [B:37:0x00bc, B:30:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
    public final void a(IntegrityManager integrityManager, String str, String str2, String str3) {
        String message;
        String str4 = "BAD_KEYS";
        integrityManager.getClass();
        str.getClass();
        try {
            try {
                g(str2, str3);
                Task<IntegrityTokenResponse> taskRequestIntegrityToken = integrityManager.requestIntegrityToken(IntegrityTokenRequest.builder().setNonce(b(str)).build());
                taskRequestIntegrityToken.getClass();
                com.bumptech.glide.d.v(taskRequestIntegrityToken);
                String strA = ((IntegrityTokenResponse) taskRequestIntegrityToken.n()).a();
                strA.getClass();
                String strA2 = in.swiggy.android.nux.fragments.b.A(strA, str2, str3);
                this.f48810c = strA2;
                if (m.t().a(x.t(x.t(strA2, "\n", "", false), "\t", "", false), e.class) != null) {
                    throw new ClassCastException();
                }
                throw null;
            } catch (Exception e2) {
                if (e2 instanceof KeyException) {
                    this.f48812e = new ApiIntegrityError("BAD_KEYS", 1);
                } else {
                    str4 = "UNKNOWN_ERROR";
                    if (e2.getCause() instanceof IntegrityServiceException) {
                        Throwable cause = e2.getCause();
                        IntegrityServiceException integrityServiceException = cause instanceof IntegrityServiceException ? (IntegrityServiceException) cause : null;
                        this.f48812e = new ApiIntegrityError(integrityServiceException != null ? Integer.valueOf(integrityServiceException.f20577a.f20591a) : null, integrityServiceException != null ? integrityServiceException.getMessage() : null);
                        if (integrityServiceException != null && (message = String.valueOf(integrityServiceException.f20577a.f20591a)) != null) {
                            str4 = message;
                        }
                    } else {
                        String message2 = e2.getMessage();
                        if (message2 == null) {
                            message2 = "UNKNOWN_ERROR";
                        }
                        this.f48812e = new ApiIntegrityError(message2, 1);
                        message = e2.getMessage();
                        if (message != null) {
                            str4 = message;
                        }
                    }
                }
                this.f48811d = str4;
                String str5 = this.f48810c;
                if (str5 != null && str5.length() != 0) {
                    e();
                } else if (this.f48812e != null) {
                    f(m.t().c(this.f48812e));
                }
            }
        } catch (Throwable th) {
            String str6 = this.f48810c;
            if (str6 != null && str6.length() != 0) {
                e();
            } else if (this.f48812e != null) {
                f(m.t().c(this.f48812e));
            }
            throw th;
        }
    }

    public final String c() {
        return this.f48811d;
    }

    public final String d() {
        return this.f48810c;
    }

    public final void e() {
        try {
            f(m.t().c((f) in.swiggy.android.tejas.commons.utils.a.a().b(this.f48810c, new AppIntegrityApiStore$handlePlayIntegritySuccess$$inlined$fromJson$1().getType())));
        } catch (Exception e2) {
            String str = this.f48810c;
            if (str == null) {
                str = "";
            }
            this.b.a("play_integrity_parsing_alert", p0.i(new Pair("PLAY_INTEGRITY_RESPONSE", str), new Pair("parsing_exception", e2.toString())));
            f("");
        }
    }

    public final void f(String str) {
        this.b.a("TNS_REQUEST_INTEGRITY", p0.i(new Pair("PLAY_INTEGRITY_RESPONSE", str == null ? "" : str), new Pair("INSTANCE", "AppIntegrityApiStore")));
        this.f48809a.edit().putString("API_INTEGRITY", str).apply();
    }
}
