package org.npci.upi.security.pinactivitycomponent;

import android.util.Base64;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f90800a = a("MS03LTItNA==");
    private b b;

    public x(b bVar) {
        this.b = bVar;
    }

    private void b(JSONObject jSONObject) {
    }

    public String a(JSONObject jSONObject) {
        try {
            b(jSONObject);
            q.b("Common Library", "Salt Format: " + this.f90800a);
            String str = this.f90800a;
            q.b("Common Library", "Temp Salt Format: " + str);
            if (str == null || str.isEmpty()) {
                return null;
            }
            Matcher matcher = Pattern.compile("\\[([^\\]]*)\\]").matcher(str);
            StringBuffer stringBuffer = new StringBuffer(1000);
            while (matcher.find()) {
                String strGroup = matcher.group();
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(jSONObject.optString(strGroup.substring(1, strGroup.length() - 1))));
            }
            matcher.appendTail(stringBuffer);
            String string = stringBuffer.toString();
            q.b("Common Library", "Output Salt: " + string);
            return string;
        } catch (JSONException unused) {
            q.a("CommonLibrary", "JSONException while building Salt");
            return null;
        }
    }

    private String a(String str) {
        String string = "";
        for (String str2 : new String(Base64.decode(str, -1)).split("-")) {
            StringBuilder sbY = androidx.camera.camera2.internal.l.y(string);
            sbY.append(this.b.b(str2));
            string = sbY.toString();
        }
        return new String(Base64.decode(string, -1));
    }
}
