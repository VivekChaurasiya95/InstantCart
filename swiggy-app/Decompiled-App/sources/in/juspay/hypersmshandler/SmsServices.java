package in.juspay.hypersmshandler;

import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.Keep;
import com.facebook.appevents.c;
import com.google.android.gms.ads.y;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.payu.threedsbase.constants.APIConstants;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.tejas.oldapi.models.order.t;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\bJ-\u0010\u000e\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0015\u0010\u0012J\u000f\u0010\u0016\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0016\u0010\u0012¨\u0006\u0018"}, d2 = {"Lin/juspay/hypersmshandler/SmsServices;", "", "Lin/juspay/hypersmshandler/SmsComponents;", "smsComponents", "<init>", "(Lin/juspay/hypersmshandler/SmsComponents;)V", "", "createSMSConsent", "()V", "unregisterSmsConsent", "", "query", "smsContentUri", "additionalQuery", "fetchSms", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lin/juspay/hypersmshandler/JuspayDuiHook;", "createSMSReceiver", "()Lin/juspay/hypersmshandler/JuspayDuiHook;", "createSmsReceiverForConsent", "createSendSMSReceiver", "createSmsRetriever", "createDeliveredSMSReceiver", "Companion", "hyper-sms-handler_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SmsServices {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f27727c = new Companion(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f27728d = "DENIED";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f27729e = "SmsServices";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SmsComponents f27730a;
    public SmsConsentHandler b;

    @Keep
    public SmsServices(@NotNull SmsComponents smsComponents) {
        smsComponents.getClass();
        this.f27730a = smsComponents;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:120:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:123:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:126:0x008e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x01ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0207 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x012e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x0122 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x0256 A[EDGE_INSN: B:159:0x0256->B:98:0x0256 BREAK  A[LOOP:4: B:87:0x0205->B:97:0x0253], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x0253 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x00c6 A[Catch: JSONException -> 0x00d9, TryCatch #3 {JSONException -> 0x00d9, blocks: (B:26:0x00a6, B:28:0x00c6, B:32:0x00e0, B:34:0x0107, B:35:0x010f, B:37:0x0115, B:40:0x0122, B:43:0x0131, B:45:0x013d, B:50:0x014f, B:58:0x016b, B:64:0x0178, B:62:0x0172, B:42:0x012e), top: B:132:0x00a6 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00de  */
    /* JADX WARN: Code duplicated, block: B:34:0x0107 A[Catch: JSONException -> 0x00d9, TryCatch #3 {JSONException -> 0x00d9, blocks: (B:26:0x00a6, B:28:0x00c6, B:32:0x00e0, B:34:0x0107, B:35:0x010f, B:37:0x0115, B:40:0x0122, B:43:0x0131, B:45:0x013d, B:50:0x014f, B:58:0x016b, B:64:0x0178, B:62:0x0172, B:42:0x012e), top: B:132:0x00a6 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0115 A[Catch: JSONException -> 0x00d9, TryCatch #3 {JSONException -> 0x00d9, blocks: (B:26:0x00a6, B:28:0x00c6, B:32:0x00e0, B:34:0x0107, B:35:0x010f, B:37:0x0115, B:40:0x0122, B:43:0x0131, B:45:0x013d, B:50:0x014f, B:58:0x016b, B:64:0x0178, B:62:0x0172, B:42:0x012e), top: B:132:0x00a6 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0121 A[LOOP:1: B:35:0x010f->B:39:0x0121, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x012e A[Catch: JSONException -> 0x00d9, EDGE_INSN: B:42:0x012e->B:41:0x012c BREAK  A[LOOP:1: B:35:0x010f->B:39:0x0121], TryCatch #3 {JSONException -> 0x00d9, blocks: (B:26:0x00a6, B:28:0x00c6, B:32:0x00e0, B:34:0x0107, B:35:0x010f, B:37:0x0115, B:40:0x0122, B:43:0x0131, B:45:0x013d, B:50:0x014f, B:58:0x016b, B:64:0x0178, B:62:0x0172, B:42:0x012e), top: B:132:0x00a6 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x013d A[Catch: JSONException -> 0x00d9, TryCatch #3 {JSONException -> 0x00d9, blocks: (B:26:0x00a6, B:28:0x00c6, B:32:0x00e0, B:34:0x0107, B:35:0x010f, B:37:0x0115, B:40:0x0122, B:43:0x0131, B:45:0x013d, B:50:0x014f, B:58:0x016b, B:64:0x0178, B:62:0x0172, B:42:0x012e), top: B:132:0x00a6 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x014a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x014c  */
    /* JADX WARN: Code duplicated, block: B:49:0x014e  */
    /* JADX WARN: Code duplicated, block: B:52:0x015d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0160  */
    /* JADX WARN: Code duplicated, block: B:55:0x0163 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0165  */
    /* JADX WARN: Code duplicated, block: B:58:0x016b A[Catch: JSONException -> 0x00d9, TryCatch #3 {JSONException -> 0x00d9, blocks: (B:26:0x00a6, B:28:0x00c6, B:32:0x00e0, B:34:0x0107, B:35:0x010f, B:37:0x0115, B:40:0x0122, B:43:0x0131, B:45:0x013d, B:50:0x014f, B:58:0x016b, B:64:0x0178, B:62:0x0172, B:42:0x012e), top: B:132:0x00a6 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x016f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0172 A[Catch: JSONException -> 0x00d9, TryCatch #3 {JSONException -> 0x00d9, blocks: (B:26:0x00a6, B:28:0x00c6, B:32:0x00e0, B:34:0x0107, B:35:0x010f, B:37:0x0115, B:40:0x0122, B:43:0x0131, B:45:0x013d, B:50:0x014f, B:58:0x016b, B:64:0x0178, B:62:0x0172, B:42:0x012e), top: B:132:0x00a6 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:84:0x01fd A[Catch: all -> 0x01f3, TRY_LEAVE, TryCatch #2 {all -> 0x01f3, blocks: (B:79:0x01ee, B:84:0x01fd), top: B:130:0x01ee }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0204  */
    /* JADX WARN: Code duplicated, block: B:90:0x020d  */
    /* JADX WARN: Code duplicated, block: B:93:0x024b A[Catch: all -> 0x024f, TRY_LEAVE, TryCatch #10 {all -> 0x024f, blocks: (B:91:0x020f, B:93:0x024b), top: B:146:0x020f }] */
    /* JADX WARN: Instruction removed from duplicated block: B:28:0x00c6, please report this as an issue */
    public final String a(String str, String str2, String str3) {
        int i2;
        int i3;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONArray jSONArray3;
        Uri uri;
        String[] strArr;
        int i4;
        Exception exc;
        Cursor cursorQuery;
        int count;
        Throwable th;
        JSONArray jSONArray4;
        JSONArray jSONArray5;
        JSONObject jSONObject;
        JSONException jSONException;
        int length;
        int i5;
        String strOptString;
        String str4;
        int length2;
        char c2;
        String str5;
        List listI;
        Collection collectionW0;
        String[] strArr2;
        int length3;
        int i6;
        String str6;
        int length4;
        int i7;
        boolean z;
        String[] strArr3;
        int i8;
        char cCharAt;
        boolean z2;
        ListIterator listIterator;
        String str7 = str;
        if (a("android.permission.READ_SMS")) {
            String str8 = "";
            if (str7 == null || str7.equals("")) {
                str7 = "inbox";
            }
            Uri uri2 = Uri.parse("content://sms/".concat(str7));
            String[] strArr4 = {"_id", "address", Constants.SessionReplay.OFFLINE_KEY_BODY, "date", "status", "type"};
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList = new ArrayList();
            String str9 = "value";
            String str10 = "selector";
            if (str3 != null) {
                try {
                    if (str3.equals("")) {
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("field", "date");
                            jSONObject2.put("operator", ">");
                            jSONObject2.put("selector", "?");
                            jSONObject2.put("value", str2);
                            jSONArray3 = new JSONArray();
                            jSONArray3.put(jSONObject2);
                        } catch (JSONException e2) {
                            e = e2;
                            uri = uri2;
                            strArr = strArr4;
                            i4 = 1;
                            jSONException = e;
                            Tracker tracker = this.f27730a.getTracker();
                            String str11 = f27729e;
                            str11.getClass();
                            tracker.trackAndLogException(str11, "action", "system", "utils", "ReadSmsFromInbox JSONException", jSONException);
                            i2 = 0;
                            cursorQuery = this.f27730a.getContext().getContentResolver().query(uri, strArr, sb.toString(), (String[]) arrayList.toArray(new String[0]), "date DESC");
                            if (cursorQuery != null) {
                                try {
                                    count = cursorQuery.getCount();
                                } catch (Throwable th2) {
                                    th = th2;
                                    i3 = i4;
                                    jSONArray4 = null;
                                    try {
                                        throw th;
                                    } catch (Throwable th3) {
                                        try {
                                            c.j(cursorQuery, th);
                                            throw th3;
                                        } catch (Exception e3) {
                                            exc = e3;
                                            jSONArray = jSONArray4;
                                            Tracker tracker2 = this.f27730a.getTracker();
                                            String str12 = f27729e;
                                            str12.getClass();
                                            tracker2.trackAndLogException(str12, "action", "system", "utils", "Exception while trying to read previous sms from Inbox", exc);
                                            jSONArray2 = jSONArray;
                                            if (jSONArray2 != null) {
                                                if (jSONArray2.length() != 0) {
                                                    i3 = i2;
                                                }
                                                if (i3 == 0) {
                                                    return String.valueOf(jSONArray2);
                                                }
                                            }
                                            return APIConstants.AUTHENTICATION_INFO_VALUE;
                                        }
                                    }
                                }
                            } else {
                                count = 0;
                            }
                            if (count > 0) {
                                jSONArray5 = new JSONArray();
                            } else {
                                jSONArray5 = null;
                            }
                            while (cursorQuery != null) {
                                try {
                                    if (!cursorQuery.moveToNext()) {
                                        break;
                                    }
                                    i3 = i4;
                                    try {
                                        String string = cursorQuery.getString(i3);
                                        String string2 = cursorQuery.getString(2);
                                        String strValueOf = String.valueOf(cursorQuery.getLong(3));
                                        String string3 = cursorQuery.getString(4);
                                        String string4 = cursorQuery.getString(5);
                                        jSONObject = new JSONObject();
                                        jSONObject.put(com.google.firebase.messaging.Constants.MessagePayloadKeys.FROM, string);
                                        jSONObject.put(Constants.SessionReplay.OFFLINE_KEY_BODY, string2);
                                        jSONObject.put("time", strValueOf);
                                        jSONObject.put("status", string3);
                                        jSONObject.put("type", string4);
                                        if (jSONArray5 != null) {
                                            jSONArray5.put(jSONObject);
                                        }
                                        i4 = i3;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        jSONArray4 = jSONArray5;
                                        th = th;
                                        throw th;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    i3 = i4;
                                }
                            }
                            i3 = i4;
                            try {
                                c.j(cursorQuery, null);
                                jSONArray2 = jSONArray5;
                            } catch (Exception e4) {
                                exc = e4;
                                jSONArray = jSONArray5;
                                Tracker tracker3 = this.f27730a.getTracker();
                                String str13 = f27729e;
                                str13.getClass();
                                tracker3.trackAndLogException(str13, "action", "system", "utils", "Exception while trying to read previous sms from Inbox", exc);
                                jSONArray2 = jSONArray;
                            }
                            if (jSONArray2 != null) {
                                if (jSONArray2.length() != 0) {
                                    i3 = i2;
                                }
                                if (i3 == 0) {
                                    return String.valueOf(jSONArray2);
                                }
                            }
                            return APIConstants.AUTHENTICATION_INFO_VALUE;
                        }
                    } else {
                        jSONArray3 = new JSONArray(str3);
                    }
                    length = jSONArray3.length();
                    i5 = 0;
                    i4 = 1;
                    while (i5 < length) {
                        try {
                            JSONObject jSONObject3 = jSONArray3.getJSONObject(i5);
                            int i9 = length;
                            String string5 = jSONObject3.getString("field");
                            JSONArray jSONArray6 = jSONArray3;
                            String string6 = jSONObject3.getString("operator");
                            uri = uri2;
                            try {
                                String string7 = jSONObject3.getString(str10);
                                strArr = strArr4;
                                try {
                                    String string8 = jSONObject3.getString(str9);
                                    String str14 = str9;
                                    strOptString = jSONObject3.optString("next", str8);
                                    str4 = str8;
                                    String str15 = str10;
                                    String strOptString2 = jSONObject3.optString(t.TYPE_SEPARATOR, ",");
                                    length2 = jSONArray6.length();
                                    c2 = SafeJsonPrimitive.NULL_CHAR;
                                    if (i5 != length2) {
                                        str5 = SafeJsonPrimitive.NULL_CHAR + strOptString + SafeJsonPrimitive.NULL_CHAR;
                                    } else {
                                        str5 = str4;
                                    }
                                    sb.append(string5);
                                    sb.append(" ");
                                    sb.append(string6);
                                    sb.append(" ");
                                    sb.append(string7);
                                    sb.append(str5);
                                    string8.getClass();
                                    strOptString2.getClass();
                                    listI = new Regex(strOptString2).i(string8);
                                    if (listI.isEmpty()) {
                                        listIterator = listI.listIterator(listI.size());
                                        while (true) {
                                            if (listIterator.hasPrevious()) {
                                                collectionW0 = EmptyList.f87280a;
                                                break;
                                            }
                                            if (((String) listIterator.previous()).length() == 0) {
                                                collectionW0 = CollectionsKt.w0(listI, listIterator.nextIndex() + 1);
                                                break;
                                            }
                                        }
                                    } else {
                                        collectionW0 = EmptyList.f87280a;
                                        break;
                                    }
                                    strArr2 = (String[]) collectionW0.toArray(new String[0]);
                                    length3 = strArr2.length;
                                    i6 = 0;
                                    while (i6 < length3) {
                                        str6 = strArr2[i6];
                                        length4 = str6.length() - 1;
                                        i7 = 0;
                                        z = false;
                                        while (true) {
                                            if (i7 <= length4) {
                                                strArr3 = strArr2;
                                                c2 = c2;
                                                break;
                                            }
                                            if (z) {
                                                i8 = length4;
                                            } else {
                                                i8 = i7;
                                            }
                                            cCharAt = str6.charAt(i8);
                                            strArr3 = strArr2;
                                            c2 = SafeJsonPrimitive.NULL_CHAR;
                                            if (Intrinsics.f(cCharAt, 32) <= 0) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            if (!z) {
                                                if (z2) {
                                                    i7++;
                                                } else {
                                                    z = true;
                                                }
                                                strArr2 = strArr3;
                                            } else {
                                                if (!z2) {
                                                    break;
                                                }
                                                length4--;
                                            }
                                            strArr2 = strArr3;
                                        }
                                        arrayList.add(str6.subSequence(i7, length4 + 1).toString());
                                        i6++;
                                        c2 = c2;
                                        strArr2 = strArr3;
                                    }
                                    i5++;
                                    length = i9;
                                    jSONArray3 = jSONArray6;
                                    uri2 = uri;
                                    strArr4 = strArr;
                                    str9 = str14;
                                    str8 = str4;
                                    str10 = str15;
                                } catch (JSONException e5) {
                                    e = e5;
                                    jSONException = e;
                                    Tracker tracker4 = this.f27730a.getTracker();
                                    String str16 = f27729e;
                                    str16.getClass();
                                    tracker4.trackAndLogException(str16, "action", "system", "utils", "ReadSmsFromInbox JSONException", jSONException);
                                    i2 = 0;
                                    cursorQuery = this.f27730a.getContext().getContentResolver().query(uri, strArr, sb.toString(), (String[]) arrayList.toArray(new String[0]), "date DESC");
                                    if (cursorQuery != null) {
                                        count = cursorQuery.getCount();
                                    } else {
                                        count = 0;
                                    }
                                    if (count > 0) {
                                        jSONArray5 = new JSONArray();
                                    } else {
                                        jSONArray5 = null;
                                    }
                                    while (cursorQuery != null) {
                                        if (!cursorQuery.moveToNext()) {
                                            break;
                                            break;
                                        }
                                        i3 = i4;
                                        String string9 = cursorQuery.getString(i3);
                                        String string10 = cursorQuery.getString(2);
                                        String strValueOf2 = String.valueOf(cursorQuery.getLong(3));
                                        String string11 = cursorQuery.getString(4);
                                        String string12 = cursorQuery.getString(5);
                                        jSONObject = new JSONObject();
                                        jSONObject.put(com.google.firebase.messaging.Constants.MessagePayloadKeys.FROM, string9);
                                        jSONObject.put(Constants.SessionReplay.OFFLINE_KEY_BODY, string10);
                                        jSONObject.put("time", strValueOf2);
                                        jSONObject.put("status", string11);
                                        jSONObject.put("type", string12);
                                        if (jSONArray5 != null) {
                                            jSONArray5.put(jSONObject);
                                        }
                                        i4 = i3;
                                    }
                                    i3 = i4;
                                    c.j(cursorQuery, null);
                                    jSONArray2 = jSONArray5;
                                    if (jSONArray2 != null) {
                                        if (jSONArray2.length() != 0) {
                                            i3 = i2;
                                        }
                                        if (i3 == 0) {
                                            return String.valueOf(jSONArray2);
                                        }
                                    }
                                    return APIConstants.AUTHENTICATION_INFO_VALUE;
                                }
                            } catch (JSONException e6) {
                                e = e6;
                                strArr = strArr4;
                                jSONException = e;
                                Tracker tracker5 = this.f27730a.getTracker();
                                String str17 = f27729e;
                                str17.getClass();
                                tracker5.trackAndLogException(str17, "action", "system", "utils", "ReadSmsFromInbox JSONException", jSONException);
                                i2 = 0;
                                cursorQuery = this.f27730a.getContext().getContentResolver().query(uri, strArr, sb.toString(), (String[]) arrayList.toArray(new String[0]), "date DESC");
                                if (cursorQuery != null) {
                                    count = cursorQuery.getCount();
                                } else {
                                    count = 0;
                                }
                                if (count > 0) {
                                    jSONArray5 = new JSONArray();
                                } else {
                                    jSONArray5 = null;
                                }
                                while (cursorQuery != null) {
                                    if (!cursorQuery.moveToNext()) {
                                        break;
                                        break;
                                    }
                                    i3 = i4;
                                    String string13 = cursorQuery.getString(i3);
                                    String string14 = cursorQuery.getString(2);
                                    String strValueOf3 = String.valueOf(cursorQuery.getLong(3));
                                    String string15 = cursorQuery.getString(4);
                                    String string16 = cursorQuery.getString(5);
                                    jSONObject = new JSONObject();
                                    jSONObject.put(com.google.firebase.messaging.Constants.MessagePayloadKeys.FROM, string13);
                                    jSONObject.put(Constants.SessionReplay.OFFLINE_KEY_BODY, string14);
                                    jSONObject.put("time", strValueOf3);
                                    jSONObject.put("status", string15);
                                    jSONObject.put("type", string16);
                                    if (jSONArray5 != null) {
                                        jSONArray5.put(jSONObject);
                                    }
                                    i4 = i3;
                                }
                                i3 = i4;
                                c.j(cursorQuery, null);
                                jSONArray2 = jSONArray5;
                                if (jSONArray2 != null) {
                                    if (jSONArray2.length() != 0) {
                                        i3 = i2;
                                    }
                                    if (i3 == 0) {
                                        return String.valueOf(jSONArray2);
                                    }
                                }
                                return APIConstants.AUTHENTICATION_INFO_VALUE;
                            }
                        } catch (JSONException e7) {
                            e = e7;
                            uri = uri2;
                        }
                    }
                    uri = uri2;
                    strArr = strArr4;
                } catch (JSONException e8) {
                    jSONException = e8;
                    uri = uri2;
                    strArr = strArr4;
                    i4 = 1;
                    Tracker tracker6 = this.f27730a.getTracker();
                    String str18 = f27729e;
                    str18.getClass();
                    tracker6.trackAndLogException(str18, "action", "system", "utils", "ReadSmsFromInbox JSONException", jSONException);
                }
                i2 = 0;
                try {
                    cursorQuery = this.f27730a.getContext().getContentResolver().query(uri, strArr, sb.toString(), (String[]) arrayList.toArray(new String[0]), "date DESC");
                    if (cursorQuery != null) {
                        count = cursorQuery.getCount();
                    } else {
                        count = 0;
                    }
                    if (count > 0) {
                        jSONArray5 = new JSONArray();
                    } else {
                        jSONArray5 = null;
                    }
                    while (cursorQuery != null) {
                        if (!cursorQuery.moveToNext()) {
                            break;
                            break;
                        }
                        i3 = i4;
                        String string17 = cursorQuery.getString(i3);
                        String string18 = cursorQuery.getString(2);
                        String strValueOf4 = String.valueOf(cursorQuery.getLong(3));
                        String string19 = cursorQuery.getString(4);
                        String string110 = cursorQuery.getString(5);
                        jSONObject = new JSONObject();
                        jSONObject.put(com.google.firebase.messaging.Constants.MessagePayloadKeys.FROM, string17);
                        jSONObject.put(Constants.SessionReplay.OFFLINE_KEY_BODY, string18);
                        jSONObject.put("time", strValueOf4);
                        jSONObject.put("status", string19);
                        jSONObject.put("type", string110);
                        if (jSONArray5 != null) {
                            jSONArray5.put(jSONObject);
                        }
                        i4 = i3;
                    }
                    i3 = i4;
                    c.j(cursorQuery, null);
                    jSONArray2 = jSONArray5;
                } catch (Exception e9) {
                    i3 = i4;
                    jSONArray = null;
                    exc = e9;
                }
            } else {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("field", "date");
                jSONObject4.put("operator", ">");
                jSONObject4.put("selector", "?");
                jSONObject4.put("value", str2);
                jSONArray3 = new JSONArray();
                jSONArray3.put(jSONObject4);
                length = jSONArray3.length();
                i5 = 0;
                i4 = 1;
                while (i5 < length) {
                    JSONObject jSONObject5 = jSONArray3.getJSONObject(i5);
                    int i10 = length;
                    String string20 = jSONObject5.getString("field");
                    JSONArray jSONArray7 = jSONArray3;
                    String string21 = jSONObject5.getString("operator");
                    uri = uri2;
                    String string22 = jSONObject5.getString(str10);
                    strArr = strArr4;
                    String string23 = jSONObject5.getString(str9);
                    String str19 = str9;
                    strOptString = jSONObject5.optString("next", str8);
                    str4 = str8;
                    String str110 = str10;
                    String strOptString3 = jSONObject5.optString(t.TYPE_SEPARATOR, ",");
                    length2 = jSONArray7.length();
                    c2 = SafeJsonPrimitive.NULL_CHAR;
                    if (i5 != length2) {
                        str5 = SafeJsonPrimitive.NULL_CHAR + strOptString + SafeJsonPrimitive.NULL_CHAR;
                    } else {
                        str5 = str4;
                    }
                    sb.append(string20);
                    sb.append(" ");
                    sb.append(string21);
                    sb.append(" ");
                    sb.append(string22);
                    sb.append(str5);
                    string23.getClass();
                    strOptString3.getClass();
                    listI = new Regex(strOptString3).i(string23);
                    if (listI.isEmpty()) {
                        collectionW0 = EmptyList.f87280a;
                        break;
                    }
                    listIterator = listI.listIterator(listI.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            collectionW0 = EmptyList.f87280a;
                            break;
                        }
                        if (((String) listIterator.previous()).length() == 0) {
                            collectionW0 = CollectionsKt.w0(listI, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                    strArr2 = (String[]) collectionW0.toArray(new String[0]);
                    length3 = strArr2.length;
                    i6 = 0;
                    while (i6 < length3) {
                        str6 = strArr2[i6];
                        length4 = str6.length() - 1;
                        i7 = 0;
                        z = false;
                        while (true) {
                            if (i7 <= length4) {
                                strArr3 = strArr2;
                                c2 = c2;
                                break;
                            }
                            if (z) {
                                i8 = i7;
                            } else {
                                i8 = length4;
                            }
                            cCharAt = str6.charAt(i8);
                            strArr3 = strArr2;
                            c2 = SafeJsonPrimitive.NULL_CHAR;
                            if (Intrinsics.f(cCharAt, 32) <= 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z) {
                                if (z2) {
                                    z = true;
                                } else {
                                    i7++;
                                }
                                strArr2 = strArr3;
                            } else {
                                if (!z2) {
                                    break;
                                    break;
                                }
                                length4--;
                            }
                            strArr2 = strArr3;
                        }
                        arrayList.add(str6.subSequence(i7, length4 + 1).toString());
                        i6++;
                        c2 = c2;
                        strArr2 = strArr3;
                    }
                    i5++;
                    length = i10;
                    jSONArray3 = jSONArray7;
                    uri2 = uri;
                    strArr4 = strArr;
                    str9 = str19;
                    str8 = str4;
                    str10 = str110;
                }
                uri = uri2;
                strArr = strArr4;
                i2 = 0;
                cursorQuery = this.f27730a.getContext().getContentResolver().query(uri, strArr, sb.toString(), (String[]) arrayList.toArray(new String[0]), "date DESC");
                if (cursorQuery != null) {
                    count = cursorQuery.getCount();
                } else {
                    count = 0;
                }
                if (count > 0) {
                    jSONArray5 = new JSONArray();
                } else {
                    jSONArray5 = null;
                }
                while (cursorQuery != null) {
                    if (!cursorQuery.moveToNext()) {
                        break;
                        break;
                    }
                    i3 = i4;
                    String string111 = cursorQuery.getString(i3);
                    String string112 = cursorQuery.getString(2);
                    String strValueOf5 = String.valueOf(cursorQuery.getLong(3));
                    String string113 = cursorQuery.getString(4);
                    String string114 = cursorQuery.getString(5);
                    jSONObject = new JSONObject();
                    jSONObject.put(com.google.firebase.messaging.Constants.MessagePayloadKeys.FROM, string111);
                    jSONObject.put(Constants.SessionReplay.OFFLINE_KEY_BODY, string112);
                    jSONObject.put("time", strValueOf5);
                    jSONObject.put("status", string113);
                    jSONObject.put("type", string114);
                    if (jSONArray5 != null) {
                        jSONArray5.put(jSONObject);
                    }
                    i4 = i3;
                }
                i3 = i4;
                c.j(cursorQuery, null);
                jSONArray2 = jSONArray5;
            }
            if (jSONArray2 != null) {
                if (jSONArray2.length() != 0) {
                    i3 = i2;
                }
                if (i3 == 0) {
                    return String.valueOf(jSONArray2);
                }
            }
            return APIConstants.AUTHENTICATION_INFO_VALUE;
        }
        i2 = 0;
        i3 = 1;
        jSONArray = null;
        this.f27730a.getTracker().trackAction("system", "error", "utils", "readsmsfrominbox", "No permission to read SMS");
        jSONArray2 = jSONArray;
        if (jSONArray2 != null) {
            if (jSONArray2.length() != 0) {
                i3 = i2;
            }
            if (i3 == 0) {
                return String.valueOf(jSONArray2);
            }
        }
        return APIConstants.AUTHENTICATION_INFO_VALUE;
    }

    @Keep
    @NotNull
    public final JuspayDuiHook createDeliveredSMSReceiver() {
        return new DeliverReceiver();
    }

    @Keep
    public final void createSMSConsent() {
        try {
            if (this.b == null && this.f27730a.getContext().getPackageManager().checkPermission("android.permission.READ_SMS", "com.google.android.gms") == 0) {
                SmsConsentHandler smsConsentHandler = new SmsConsentHandler(this.f27730a) { // from class: in.juspay.hypersmshandler.SmsServices.createSMSConsent.1
                    @Override // in.juspay.hypersmshandler.SmsConsentHandler
                    public final void a() {
                        SmsServices smsServices = SmsServices.this;
                        SmsConsentHandler smsConsentHandler2 = smsServices.b;
                        if (smsConsentHandler2 != null) {
                            smsConsentHandler2.c();
                        }
                        SmsServices$resetSmsConsentHandler$1 smsServices$resetSmsConsentHandler$1 = new SmsServices$resetSmsConsentHandler$1(smsServices, smsServices.f27730a);
                        smsServices.b = smsServices$resetSmsConsentHandler$1;
                        smsServices$resetSmsConsentHandler$1.f27718d = null;
                    }
                };
                this.b = smsConsentHandler;
                smsConsentHandler.f27718d = null;
            }
        } catch (Exception e2) {
            Tracker tracker = this.f27730a.getTracker();
            String str = f27729e;
            str.getClass();
            tracker.trackAndLogException(str, "lifecycle", "hyper_sdk", "sms_consent", "Exception happened while initializing", e2);
        }
    }

    @Keep
    public final JuspayDuiHook createSMSReceiver() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.provider.Telephony.SMS_RECEIVED");
            intentFilter.setPriority(999);
            if (!a("android.permission.RECEIVE_SMS")) {
                return null;
            }
            SmsReceiver smsReceiver = new SmsReceiver(this);
            smsReceiver.b = intentFilter;
            return smsReceiver;
        } catch (Throwable th) {
            Tracker tracker = this.f27730a.getTracker();
            String str = f27729e;
            str.getClass();
            tracker.trackAndLogException(str, "action", "system", "sms_receiver", "Failed to register SMS broadcast receiver (Ignoring)", th);
            return null;
        }
    }

    @Keep
    @NotNull
    public final JuspayDuiHook createSendSMSReceiver() {
        return new SentReceiver(this.f27730a);
    }

    @Keep
    public final JuspayDuiHook createSmsReceiverForConsent() {
        try {
            SmsReceiver smsReceiver = new SmsReceiver(this);
            smsReceiver.b = null;
            return smsReceiver;
        } catch (Exception e2) {
            Tracker tracker = this.f27730a.getTracker();
            String str = f27729e;
            str.getClass();
            tracker.trackAndLogException(str, LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, "sms_consent", "Failed to register SMS Consent", e2);
            return null;
        }
    }

    @Keep
    @NotNull
    public final JuspayDuiHook createSmsRetriever() {
        SmsComponentsProvider smsComponentsProvider = SmsComponentsProvider.f27714a;
        SmsComponents smsComponents = this.f27730a;
        smsComponentsProvider.getClass();
        smsComponents.getClass();
        SmsComponentsProvider.b = smsComponents;
        return new SmsRetriever(this.f27730a);
    }

    @Keep
    @NotNull
    public final String fetchSms(String query, String smsContentUri, String additionalQuery) {
        return a(smsContentUri, query, additionalQuery);
    }

    @Keep
    public final void unregisterSmsConsent() {
        SmsConsentHandler smsConsentHandler = this.b;
        if (smsConsentHandler != null) {
            smsConsentHandler.c();
        }
        this.b = null;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/juspay/hypersmshandler/SmsServices$Companion;", "", "<init>", "()V", "", "kotlin.jvm.PlatformType", "LOG_TAG", "Ljava/lang/String;", "hyper-sms-handler_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        private Companion() {
        }
    }

    public final boolean a(String str) {
        return y.o(this.f27730a.getContext(), str) == 0;
    }
}
