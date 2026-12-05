package in.swiggy.android.moviebeam.context;

import android.net.Uri;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.w;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static MovieBeamLoginContextManager$State f57473a = MovieBeamLoginContextManager$State.IDLE;
    public static a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f57474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f57475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f57476e;

    public static Map a() throws JSONException {
        String string;
        if (f57473a == MovieBeamLoginContextManager$State.ADDRESS_SAVED && c()) {
            a aVar = b;
            if (aVar == null) {
                string = null;
            } else {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("hotel_id", aVar.f57471a);
                String str = aVar.b;
                if (str != null) {
                    jSONObject.put("room_no", str);
                }
                jSONObject.put("type", aVar.f57472c);
                string = JSONObjectInstrumentation.toString(jSONObject);
            }
            if (string != null) {
                return androidx.compose.ui.unit.a.q("moviebeam", string);
            }
        }
        return null;
    }

    public static a b() {
        return b;
    }

    public static boolean c() {
        return b != null;
    }

    public static boolean d() {
        return f57473a == MovieBeamLoginContextManager$State.ADDRESS_SAVED;
    }

    public static boolean e() {
        return f57473a == MovieBeamLoginContextManager$State.QR_SCANNED || f57473a == MovieBeamLoginContextManager$State.POPUP_SHOWING;
    }

    public static void f() {
        if (f57473a == MovieBeamLoginContextManager$State.CTA_CLICKED || f57473a == MovieBeamLoginContextManager$State.LOGIN_PENDING) {
            l(MovieBeamLoginContextManager$State.ADDRESS_FORM_ACTIVE);
        }
    }

    public static void g() {
        l(MovieBeamLoginContextManager$State.CTA_CLICKED);
    }

    public static void h() {
        l(MovieBeamLoginContextManager$State.LOGIN_PENDING);
    }

    public static void i() {
        if (f57473a == MovieBeamLoginContextManager$State.POPUP_SHOWING) {
            l(MovieBeamLoginContextManager$State.IDLE);
        }
    }

    public static void j(String str, String str2) {
        b = new a(str, str2, "QR_CODE");
        f57474c = null;
        l(MovieBeamLoginContextManager$State.QR_SCANNED);
    }

    public static a k(String str) {
        String str2 = "GEO_TAG";
        if (str.length() != 0) {
            try {
                Uri uri = Uri.parse(str);
                String queryParameter = uri.getQueryParameter("hotelId");
                String queryParameter2 = uri.getQueryParameter("roomNumber");
                if (!Intrinsics.e(uri.getQueryParameter("movieBeamType"), "GEO_TAG")) {
                    str2 = "QR_CODE";
                }
                if (queryParameter != null && queryParameter.length() != 0) {
                    return new a(queryParameter, queryParameter2, str2);
                }
            } catch (Exception e2) {
                w.l("MovieBeamLoginContextManager", e2);
                return null;
            }
        }
        return null;
    }

    public static void l(MovieBeamLoginContextManager$State movieBeamLoginContextManager$State) {
        f57473a = movieBeamLoginContextManager$State;
        if (movieBeamLoginContextManager$State != MovieBeamLoginContextManager$State.IDLE || b == null) {
            return;
        }
        f57476e = false;
        b = null;
        f57474c = null;
    }

    public static void m(String str, String str2, String str3, String str4) {
        str.getClass();
        str3.getClass();
        b = new a(str, str2, str3);
        f57474c = str4;
    }
}
