package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.newrelic.agent.android.util.Constants;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class u {
    private static final String b = "org.npci.upi.security.pinactivitycomponent.u";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    JSONArray f90737a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f90738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private n f90739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<String> f90740e;

    public u(Context context) {
        this.f90737a = null;
        this.f90738c = context;
        this.f90739d = new n(context);
        this.f90737a = new JSONArray();
        byte[] bArrA = k.a(CLConstants.OTP_RULES_FILE, context);
        if (bArrA != null) {
            try {
                this.f90737a = new JSONArray(new String(bArrA));
            } catch (Exception e2) {
                q.a(b, e2);
            }
        }
    }

    private boolean b(String str) {
        if (this.f90740e == null) {
            this.f90740e = Arrays.asList(this.f90739d.b(CLConstants.MGS_ID_PREFERENCES, "").split(","));
        }
        return this.f90740e.contains(str);
    }

    private void c(String str) {
        if (str == null) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList<>(Arrays.asList(this.f90739d.b(CLConstants.MGS_ID_PREFERENCES, "").split(",")));
        if (arrayList.contains(str)) {
            return;
        }
        if (arrayList.size() >= 10) {
            arrayList.remove(0);
        }
        arrayList.add(str);
        this.f90739d.a(CLConstants.MGS_ID_PREFERENCES, a(arrayList));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0087  */
    /* JADX WARN: Code duplicated, block: B:43:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [long] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public t a(int i2, long j2) throws Throwable {
        Throwable th;
        Exception exc;
        Cursor cursorQuery;
        Uri uri = Uri.parse("content://sms/inbox");
        String[] strArr = {"_id", "address", Constants.SessionReplay.OFFLINE_KEY_BODY, "date"};
        ?? r1 = 0;
        try {
            try {
                cursorQuery = this.f90738c.getContentResolver().query(uri, strArr, "date > ?", new String[]{"" + ((long) j2)}, "date DESC");
                while (cursorQuery.moveToNext()) {
                    try {
                        t tVarA = a(i2, cursorQuery.getString(1), cursorQuery.getString(2));
                        if (tVarA != null) {
                            tVarA.c(String.valueOf(Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex("_id")))));
                            if (b(tVarA)) {
                                a(tVarA);
                                cursorQuery.close();
                                return tVarA;
                            }
                        }
                    } catch (SecurityException unused) {
                        if (cursorQuery != null) {
                        }
                        return null;
                    } catch (Exception e2) {
                        exc = e2;
                        q.a(b, exc);
                        if (cursorQuery != null) {
                        }
                        return null;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                r1 = j2;
                if (r1 != 0) {
                    throw th;
                }
                r1.close();
                throw th;
            }
        } catch (SecurityException unused2) {
            cursorQuery = null;
        } catch (Exception e3) {
            exc = e3;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (r1 != 0) {
                throw th;
            }
            r1.close();
            throw th;
        }
        cursorQuery.close();
        return null;
    }

    private String a(ArrayList<String> arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        String string = "" + arrayList.get(0);
        for (int i2 = 1; i2 < arrayList.size(); i2++) {
            StringBuilder sbZ = androidx.camera.camera2.internal.l.z(string, ",");
            sbZ.append(arrayList.get(i2));
            string = sbZ.toString();
        }
        return string;
    }

    private boolean b(t tVar) {
        return (b(tVar.c()) || b(c(tVar))) ? false : true;
    }

    private String c(t tVar) {
        return a(tVar.a());
    }

    public static String a(String str) {
        String lowerCase = str.toLowerCase();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(lowerCase.getBytes(), 0, lowerCase.length());
            String string = new BigInteger(1, messageDigest.digest()).toString(16);
            while (string.length() < 32) {
                string = "0" + string;
            }
            return string;
        } catch (Exception e2) {
            q.a(b, e2);
            return null;
        }
    }

    public t a(int i2, String str, String str2) {
        for (int i3 = 0; i3 < this.f90737a.length(); i3++) {
            try {
                if (str2.contains("UIDAI")) {
                    i2 = 6;
                }
                t tVarA = a(i2, str2, str, this.f90737a.getJSONObject(i3));
                if (tVarA != null) {
                    return tVarA;
                }
            } catch (Exception e2) {
                q.a(b, e2);
                return null;
            }
        }
        return null;
    }

    private t a(int i2, String str, String str2, JSONObject jSONObject) {
        String str3;
        g gVar;
        String str4;
        try {
            if (!a(str2, jSONObject.getJSONArray("sender")) || !a(str, jSONObject.getString("message"))) {
                return null;
            }
            if (i2 != 0) {
                str3 = "\\d{" + i2 + "}";
            } else {
                str3 = (String) jSONObject.get("otp");
            }
            Matcher matcher = Pattern.compile(str3).matcher(str);
            t tVar = new t();
            tVar.a(str);
            if (matcher.find() && matcher.groupCount() >= 0) {
                tVar.b(matcher.group(0));
                if (str.contains("Aadhaar") || str.contains(CLConstants.CREDTYPE_AADHAAR)) {
                    gVar = new g(this.f90738c);
                    str4 = CLConstants.SHARED_PREFERENCE_AADHAAR_OTP;
                } else {
                    gVar = new g(this.f90738c);
                    str4 = CLConstants.SHARED_PREFERENCE_BANK_OTP;
                }
                gVar.b(str4, tVar.b());
                return tVar;
            }
        } catch (JSONException unused) {
        }
        return null;
    }

    public void a(t tVar) {
        c(tVar.c() != null ? tVar.c() : c(tVar));
    }

    private boolean a(String str, String str2) {
        return Pattern.compile(str2, 2).matcher(str).find();
    }

    private boolean a(String str, JSONArray jSONArray) {
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            if (Pattern.compile(jSONArray.getString(i2), 2).matcher(str).find()) {
                return true;
            }
        }
        return false;
    }
}
