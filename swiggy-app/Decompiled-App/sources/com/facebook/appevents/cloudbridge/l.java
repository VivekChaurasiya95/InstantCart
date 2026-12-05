package com.facebook.appevents.cloudbridge;

import com.facebook.LoggingBehavior;
import com.facebook.internal.x;
import com.facebook.p;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.common.MlKitException;
import com.newrelic.agent.android.harvest.type.HarvestErrorCodes;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.newrelic.agent.android.util.Constants;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.tejas.r;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.y0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet f15962a = y0.c(200, Integer.valueOf(MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED));
    public static final HashSet b = y0.c(Integer.valueOf(r.ERROR_CODE_INTERNAL), 504, Integer.valueOf(r.ERROR_CODE_THROTTLE));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static k f15963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static List f15964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f15965e;

    public static final void a(String str, String str2, String str3) {
        com.moengage.pushbase.a aVar = com.facebook.internal.r.f16328d;
        com.moengage.pushbase.a.J(LoggingBehavior.APP_EVENTS, "CAPITransformerWebRequests", " \n\nCloudbridge Configured: \n================\ndatasetID: %s\nurl: %s\naccessKey: %s\n\n", str, str2, str3);
        f15963c = new k(str, str2, str3);
        f15964d = new ArrayList();
    }

    public static List b() {
        List list = f15964d;
        if (list != null) {
            return list;
        }
        Intrinsics.l("transformedEvents");
        throw null;
    }

    public static final void c(final p pVar) {
        try {
            com.facebook.k.c().execute(new Runnable() { // from class: com.facebook.appevents.cloudbridge.j
                /* JADX WARN: Code duplicated, block: B:179:0x042f  */
                /* JADX WARN: Code duplicated, block: B:181:0x044b  */
                /* JADX WARN: Code duplicated, block: B:184:0x04a3  */
                /* JADX WARN: Code duplicated, block: B:192:0x0506 A[Catch: IOException -> 0x0516, UnknownHostException -> 0x0519, LOOP:2: B:190:0x0500->B:192:0x0506, LOOP_END, TryCatch #9 {UnknownHostException -> 0x0519, IOException -> 0x0516, blocks: (B:185:0x04db, B:187:0x04f4, B:189:0x04fa, B:190:0x0500, B:192:0x0506, B:197:0x051c, B:199:0x0526, B:203:0x0534, B:205:0x0571, B:212:0x058c, B:216:0x0592, B:217:0x0595, B:218:0x0596), top: B:250:0x04db }] */
                /* JADX WARN: Code duplicated, block: B:205:0x0571 A[Catch: IOException -> 0x0516, UnknownHostException -> 0x0519, TRY_LEAVE, TryCatch #9 {UnknownHostException -> 0x0519, IOException -> 0x0516, blocks: (B:185:0x04db, B:187:0x04f4, B:189:0x04fa, B:190:0x0500, B:192:0x0506, B:197:0x051c, B:199:0x0526, B:203:0x0534, B:205:0x0571, B:212:0x058c, B:216:0x0592, B:217:0x0595, B:218:0x0596), top: B:250:0x04db }] */
                /* JADX WARN: Code duplicated, block: B:208:0x0585 A[Catch: all -> 0x0589, TRY_LEAVE, TryCatch #5 {all -> 0x0589, blocks: (B:206:0x057f, B:208:0x0585), top: B:243:0x057f }] */
                /* JADX WARN: Code duplicated, block: B:222:0x05e9  */
                /* JADX WARN: Code duplicated, block: B:254:0x058c A[EDGE_INSN: B:254:0x058c->B:212:0x058c BREAK  A[LOOP:3: B:243:0x057f->B:255:?], SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:284:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v121, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r0v123, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r0v16 */
                /* JADX WARN: Type inference failed for: r0v17 */
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    String str;
                    String str2;
                    p pVar2;
                    String str3;
                    String str4;
                    ?? C;
                    int iMax;
                    boolean z;
                    final List listQ0;
                    LinkedHashMap linkedHashMap;
                    k kVar;
                    String str5;
                    Map mapQ;
                    Function2<String, Integer, Unit> function2;
                    HttpURLConnection httpURLConnection;
                    String str6;
                    StringBuilder sb;
                    BufferedReader bufferedReader;
                    String line;
                    Set<String> setKeySet;
                    AppEventUserAndAppDataField appEventUserAndAppDataField;
                    String str7;
                    String str8;
                    AppEventsConversionsAPITransformer$DataProcessingParameterName appEventsConversionsAPITransformer$DataProcessingParameterName;
                    ArrayList arrayList;
                    CustomEventField customEventField;
                    p pVar3;
                    ConversionsAPIEventName conversionsAPIEventName;
                    ConversionsAPISection conversionsAPISection;
                    ConversionsAPIUserAndAppDataField conversionsAPIUserAndAppDataField;
                    String rawValue;
                    ConversionsAPIUserAndAppDataField conversionsAPIUserAndAppDataField2;
                    String rawValue2;
                    String str9 = APIConstants.HTTP_REQUEST_TYPE_POST;
                    HashSet hashSet = l.f15962a;
                    p pVar4 = pVar;
                    String str10 = pVar4.b;
                    List listSplit$default = str10 != null ? StringsKt__StringsKt.split$default(str10, new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null) : null;
                    String str11 = "CAPITransformerWebRequests";
                    if (listSplit$default == null || listSplit$default.size() != 2) {
                        com.moengage.pushbase.a aVar = com.facebook.internal.r.f16328d;
                        com.moengage.pushbase.a.J(LoggingBehavior.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n GraphPathComponents Error when logging: \n%s", pVar4);
                        return;
                    }
                    try {
                        k kVar2 = l.f15963c;
                        str = "credentials";
                        try {
                            if (kVar2 == null) {
                                Intrinsics.l("credentials");
                                throw null;
                            }
                            String str12 = kVar2.b;
                            if (kVar2 == null) {
                                Intrinsics.l("credentials");
                                throw null;
                            }
                            String str13 = str12 + "/capi/" + kVar2.f15960a + "/events";
                            JSONObject jSONObject = pVar4.f16379c;
                            if (jSONObject != null) {
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap(x.I(jSONObject));
                                String str14 = pVar4.f16381e;
                                str14.getClass();
                                linkedHashMap2.put("custom_events", str14);
                                StringBuilder sb2 = new StringBuilder();
                                for (String str15 : linkedHashMap2.keySet()) {
                                    sb2.append(str15);
                                    sb2.append(" : ");
                                    sb2.append(linkedHashMap2.get(str15));
                                    sb2.append(System.getProperty("line.separator"));
                                }
                                com.moengage.pushbase.a aVar2 = com.facebook.internal.r.f16328d;
                                com.moengage.pushbase.a.J(LoggingBehavior.APP_EVENTS, "CAPITransformerWebRequests", "\nGraph Request data: \n\n%s \n\n", sb2);
                                Map map = i.f15957a;
                                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                                ArrayList<Map> arrayList2 = new ArrayList();
                                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                                Object obj = linkedHashMap2.get(OtherEventConstants.EVENT.getRawValue());
                                a aVar3 = AppEventType.Companion;
                                obj.getClass();
                                String str16 = (String) obj;
                                aVar3.getClass();
                                AppEventType appEventType = str16.equals("MOBILE_APP_INSTALL") ? AppEventType.MOBILE_APP_INSTALL : str16.equals("CUSTOM_APP_EVENTS") ? AppEventType.CUSTOM : AppEventType.OTHER;
                                if (appEventType != AppEventType.OTHER) {
                                    for (Map.Entry entry : linkedHashMap2.entrySet()) {
                                        String str17 = (String) entry.getKey();
                                        Object value = entry.getValue();
                                        AppEventUserAndAppDataField.Companion.getClass();
                                        str17.getClass();
                                        AppEventUserAndAppDataField[] appEventUserAndAppDataFieldArrValues = AppEventUserAndAppDataField.values();
                                        int length = appEventUserAndAppDataFieldArrValues.length;
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 >= length) {
                                                appEventUserAndAppDataField = null;
                                                break;
                                            }
                                            AppEventUserAndAppDataField appEventUserAndAppDataField2 = appEventUserAndAppDataFieldArrValues[i2];
                                            AppEventUserAndAppDataField[] appEventUserAndAppDataFieldArr = appEventUserAndAppDataFieldArrValues;
                                            if (Intrinsics.e(appEventUserAndAppDataField2.getRawValue(), str17)) {
                                                appEventUserAndAppDataField = appEventUserAndAppDataField2;
                                                break;
                                            } else {
                                                i2++;
                                                appEventUserAndAppDataFieldArrValues = appEventUserAndAppDataFieldArr;
                                            }
                                        }
                                        if (appEventUserAndAppDataField != null) {
                                            value.getClass();
                                            Map map2 = i.f15957a;
                                            str8 = str;
                                            f fVar = (f) map2.get(appEventUserAndAppDataField);
                                            if (fVar == null || (conversionsAPISection = fVar.f15954a) == null) {
                                                str7 = str9;
                                            } else {
                                                int i3 = h.b[conversionsAPISection.ordinal()];
                                                str7 = str9;
                                                if (i3 == 1) {
                                                    f fVar2 = (f) map2.get(appEventUserAndAppDataField);
                                                    if (fVar2 != null && (conversionsAPIUserAndAppDataField = fVar2.b) != null && (rawValue = conversionsAPIUserAndAppDataField.getRawValue()) != null) {
                                                        linkedHashMap4.put(rawValue, value);
                                                    }
                                                } else if (i3 == 2) {
                                                    if (appEventUserAndAppDataField == AppEventUserAndAppDataField.USER_DATA) {
                                                        try {
                                                            linkedHashMap3.putAll(x.I(new JSONObject((String) value)));
                                                        } catch (JSONException e2) {
                                                            com.moengage.pushbase.a aVar4 = com.facebook.internal.r.f16328d;
                                                            com.moengage.pushbase.a.J(LoggingBehavior.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", value, e2);
                                                        }
                                                    } else {
                                                        f fVar3 = (f) map2.get(appEventUserAndAppDataField);
                                                        if (fVar3 != null && (conversionsAPIUserAndAppDataField2 = fVar3.b) != null && (rawValue2 = conversionsAPIUserAndAppDataField2.getRawValue()) != null) {
                                                            linkedHashMap3.put(rawValue2, value);
                                                        }
                                                    }
                                                }
                                            }
                                            pVar4 = pVar4;
                                            str11 = str11;
                                        } else {
                                            str7 = str9;
                                            str8 = str;
                                            boolean zEquals = str17.equals(ConversionsAPISection.CUSTOM_EVENTS.getRawValue());
                                            boolean z2 = value instanceof String;
                                            if (appEventType == AppEventType.CUSTOM && zEquals && z2) {
                                                String str18 = (String) value;
                                                ArrayList arrayList3 = new ArrayList();
                                                try {
                                                    Iterator it = x.H(new JSONArray(str18)).iterator();
                                                    while (it.hasNext()) {
                                                        arrayList3.add(x.I(new JSONObject((String) it.next())));
                                                    }
                                                    if (arrayList3.isEmpty()) {
                                                        arrayList = null;
                                                    } else {
                                                        arrayList = new ArrayList();
                                                        Iterator it2 = arrayList3.iterator();
                                                        while (it2.hasNext()) {
                                                            Map map3 = (Map) it2.next();
                                                            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                                                            LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                                                            for (String str19 : map3.keySet()) {
                                                                CustomEventField.Companion.getClass();
                                                                str19.getClass();
                                                                Iterator it3 = it2;
                                                                CustomEventField[] customEventFieldArrValues = CustomEventField.values();
                                                                String str20 = str11;
                                                                int length2 = customEventFieldArrValues.length;
                                                                int i4 = 0;
                                                                while (true) {
                                                                    if (i4 >= length2) {
                                                                        customEventField = null;
                                                                        break;
                                                                    }
                                                                    CustomEventField customEventField2 = customEventFieldArrValues[i4];
                                                                    int i5 = i4;
                                                                    if (Intrinsics.e(customEventField2.getRawValue(), str19)) {
                                                                        customEventField = customEventField2;
                                                                        break;
                                                                    }
                                                                    i4 = i5 + 1;
                                                                }
                                                                e eVar = (e) i.b.get(customEventField);
                                                                if (customEventField == null || eVar == null) {
                                                                    pVar3 = pVar4;
                                                                } else {
                                                                    pVar3 = pVar4;
                                                                    ConversionsAPICustomEventField conversionsAPICustomEventField = eVar.b;
                                                                    ConversionsAPISection conversionsAPISection2 = eVar.f15953a;
                                                                    if (conversionsAPISection2 == null) {
                                                                        try {
                                                                            String rawValue3 = conversionsAPICustomEventField.getRawValue();
                                                                            if (customEventField == CustomEventField.EVENT_NAME && ((String) map3.get(str19)) != null) {
                                                                                Object obj2 = map3.get(str19);
                                                                                obj2.getClass();
                                                                                String rawValue4 = (String) obj2;
                                                                                Map map4 = i.f15958c;
                                                                                if (map4.containsKey(rawValue4) && ((conversionsAPIEventName = (ConversionsAPIEventName) map4.get(rawValue4)) == null || (rawValue4 = conversionsAPIEventName.getRawValue()) == null)) {
                                                                                    rawValue4 = "";
                                                                                }
                                                                                linkedHashMap7.put(rawValue3, rawValue4);
                                                                            } else if (customEventField == CustomEventField.EVENT_TIME && ((Integer) map3.get(str19)) != null) {
                                                                                Object obj3 = map3.get(str19);
                                                                                obj3.getClass();
                                                                                Object objA = i.a(obj3, str19);
                                                                                objA.getClass();
                                                                                linkedHashMap7.put(rawValue3, objA);
                                                                            }
                                                                        } catch (ClassCastException e3) {
                                                                            com.moengage.pushbase.a aVar5 = com.facebook.internal.r.f16328d;
                                                                            com.moengage.pushbase.a.J(LoggingBehavior.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents ClassCastException: \n %s ", kotlin.e.b(e3));
                                                                        }
                                                                    } else if (conversionsAPISection2 == ConversionsAPISection.CUSTOM_DATA) {
                                                                        String rawValue5 = conversionsAPICustomEventField.getRawValue();
                                                                        Object obj4 = map3.get(str19);
                                                                        obj4.getClass();
                                                                        Object objA2 = i.a(obj4, str19);
                                                                        objA2.getClass();
                                                                        linkedHashMap6.put(rawValue5, objA2);
                                                                    }
                                                                }
                                                                it2 = it3;
                                                                str11 = str20;
                                                                pVar4 = pVar3;
                                                            }
                                                            p pVar5 = pVar4;
                                                            Iterator it4 = it2;
                                                            String str21 = str11;
                                                            if (!linkedHashMap6.isEmpty()) {
                                                                linkedHashMap7.put(ConversionsAPISection.CUSTOM_DATA.getRawValue(), linkedHashMap6);
                                                            }
                                                            arrayList.add(linkedHashMap7);
                                                            it2 = it4;
                                                            str11 = str21;
                                                            pVar4 = pVar5;
                                                        }
                                                        pVar4 = pVar4;
                                                        str11 = str11;
                                                    }
                                                } catch (JSONException e4) {
                                                    com.moengage.pushbase.a aVar6 = com.facebook.internal.r.f16328d;
                                                    com.moengage.pushbase.a.J(LoggingBehavior.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", str18, e4);
                                                }
                                                if (arrayList != null) {
                                                    arrayList2.addAll(arrayList);
                                                }
                                            } else {
                                                pVar4 = pVar4;
                                                str11 = str11;
                                                AppEventsConversionsAPITransformer$DataProcessingParameterName.Companion.getClass();
                                                AppEventsConversionsAPITransformer$DataProcessingParameterName[] appEventsConversionsAPITransformer$DataProcessingParameterNameArrValues = AppEventsConversionsAPITransformer$DataProcessingParameterName.values();
                                                int length3 = appEventsConversionsAPITransformer$DataProcessingParameterNameArrValues.length;
                                                int i6 = 0;
                                                while (true) {
                                                    if (i6 >= length3) {
                                                        appEventsConversionsAPITransformer$DataProcessingParameterName = null;
                                                        break;
                                                    }
                                                    appEventsConversionsAPITransformer$DataProcessingParameterName = appEventsConversionsAPITransformer$DataProcessingParameterNameArrValues[i6];
                                                    if (Intrinsics.e(appEventsConversionsAPITransformer$DataProcessingParameterName.getRawValue(), str17)) {
                                                        break;
                                                    } else {
                                                        i6++;
                                                    }
                                                }
                                                if (appEventsConversionsAPITransformer$DataProcessingParameterName != null) {
                                                    linkedHashMap5.put(str17, value);
                                                }
                                            }
                                        }
                                        str9 = str7;
                                        str = str8;
                                        str11 = str11;
                                        pVar4 = pVar4;
                                    }
                                }
                                str2 = str9;
                                pVar2 = pVar4;
                                str3 = str11;
                                str4 = str;
                                if (appEventType != AppEventType.OTHER) {
                                    Object obj5 = linkedHashMap2.get(OtherEventConstants.INSTALL_EVENT_TIME.getRawValue());
                                    appEventType.getClass();
                                    LinkedHashMap linkedHashMap8 = new LinkedHashMap();
                                    linkedHashMap8.put(OtherEventConstants.ACTION_SOURCE.getRawValue(), OtherEventConstants.APP.getRawValue());
                                    linkedHashMap8.put(ConversionsAPISection.USER_DATA.getRawValue(), linkedHashMap3);
                                    linkedHashMap8.put(ConversionsAPISection.APP_DATA.getRawValue(), linkedHashMap4);
                                    linkedHashMap8.putAll(linkedHashMap5);
                                    int i7 = h.f15956c[appEventType.ordinal()];
                                    if (i7 != 1) {
                                        if (i7 == 2 && !arrayList2.isEmpty()) {
                                            C = new ArrayList();
                                            for (Map map5 : arrayList2) {
                                                LinkedHashMap linkedHashMap9 = new LinkedHashMap();
                                                linkedHashMap9.putAll(linkedHashMap8);
                                                linkedHashMap9.putAll(map5);
                                                C.add(linkedHashMap9);
                                            }
                                        }
                                    } else if (obj5 != null) {
                                        LinkedHashMap linkedHashMap10 = new LinkedHashMap();
                                        linkedHashMap10.putAll(linkedHashMap8);
                                        linkedHashMap10.put(ConversionsAPICustomEventField.EVENT_NAME.getRawValue(), OtherEventConstants.MOBILE_APP_INSTALL.getRawValue());
                                        linkedHashMap10.put(ConversionsAPICustomEventField.EVENT_TIME.getRawValue(), obj5);
                                        C = z.c(linkedHashMap10);
                                    }
                                }
                                if (C == 0) {
                                    return;
                                }
                                l.b().addAll((Collection) C);
                                iMax = Math.max(0, l.b().size() + HarvestErrorCodes.NSURLErrorBadURL);
                                if (iMax > 0) {
                                    List listP = CollectionsKt.P(l.b(), iMax);
                                    listP.getClass();
                                    List listJ = u.j(listP);
                                    listJ.getClass();
                                    l.f15964d = listJ;
                                }
                                int iMin = Math.min(l.b().size(), 10);
                                z = true;
                                listQ0 = CollectionsKt.q0(l.b(), new IntRange(0, iMin - 1, 1));
                                l.b().subList(0, iMin).clear();
                                JSONArray jSONArray = new JSONArray((Collection) listQ0);
                                linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("data", jSONArray);
                                kVar = l.f15963c;
                                if (kVar != null) {
                                    Intrinsics.l(str4);
                                    throw null;
                                }
                                linkedHashMap.put("accessKey", kVar.f15961c);
                                JSONObject jSONObject2 = new JSONObject(linkedHashMap);
                                com.moengage.pushbase.a aVar7 = com.facebook.internal.r.f16328d;
                                LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
                                String string = JSONObjectInstrumentation.toString(jSONObject2, 2);
                                string.getClass();
                                str5 = str3;
                                com.moengage.pushbase.a.J(loggingBehavior, str5, "\nTransformed_CAPI_JSON:\nURL: %s\nFROM=========\n%s\n>>>>>>TO>>>>>>\n%s\n=============\n", str13, pVar2, string);
                                String string2 = JSONObjectInstrumentation.toString(jSONObject2);
                                mapQ = androidx.compose.ui.unit.a.q(Constants.Network.CONTENT_TYPE_HEADER, "application/json");
                                function2 = new Function2<String, Integer, Unit>() { // from class: com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj6, Object obj7) {
                                        try {
                                            com.facebook.k.c().execute(new androidx.work.impl.utils.c(5, (Integer) obj7, listQ0));
                                        } catch (Exception unused) {
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                try {
                                    URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(new URL(str13).openConnection());
                                    uRLConnectionOpenConnection.getClass();
                                    httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                                    str6 = str2;
                                    httpURLConnection.setRequestMethod(str6);
                                    if (mapQ != null && (setKeySet = mapQ.keySet()) != null) {
                                        for (String str22 : setKeySet) {
                                            httpURLConnection.setRequestProperty(str22, (String) mapQ.get(str22));
                                        }
                                    }
                                    if (!httpURLConnection.getRequestMethod().equals(str6) && !httpURLConnection.getRequestMethod().equals("PUT")) {
                                        z = false;
                                    }
                                    httpURLConnection.setDoOutput(z);
                                    httpURLConnection.setConnectTimeout(60000);
                                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(bufferedOutputStream, "UTF-8"));
                                    bufferedWriter.write(string2);
                                    bufferedWriter.flush();
                                    bufferedWriter.close();
                                    bufferedOutputStream.close();
                                    sb = new StringBuilder();
                                    if (l.f15962a.contains(Integer.valueOf(httpURLConnection.getResponseCode()))) {
                                        bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                                        while (true) {
                                            try {
                                                line = bufferedReader.readLine();
                                                if (line != null) {
                                                    break;
                                                } else {
                                                    sb.append(line);
                                                }
                                            } catch (Throwable th) {
                                                try {
                                                    throw th;
                                                } catch (Throwable th2) {
                                                    com.facebook.appevents.c.j(bufferedReader, th);
                                                    throw th2;
                                                }
                                            }
                                        }
                                        bufferedReader.close();
                                    }
                                    String string3 = sb.toString();
                                    com.moengage.pushbase.a aVar8 = com.facebook.internal.r.f16328d;
                                    com.moengage.pushbase.a.J(LoggingBehavior.APP_EVENTS, str5, "\nResponse Received: \n%s\n%s", string3, Integer.valueOf(httpURLConnection.getResponseCode()));
                                    function2.invoke(string3, Integer.valueOf(httpURLConnection.getResponseCode()));
                                    return;
                                } catch (UnknownHostException e5) {
                                    com.moengage.pushbase.a aVar9 = com.facebook.internal.r.f16328d;
                                    com.moengage.pushbase.a.J(LoggingBehavior.APP_EVENTS, str5, "Connection failed, retrying: \n%s", e5.toString());
                                    function2.invoke(null, Integer.valueOf(r.ERROR_CODE_INTERNAL));
                                    return;
                                } catch (IOException e6) {
                                    com.moengage.pushbase.a aVar10 = com.facebook.internal.r.f16328d;
                                    com.moengage.pushbase.a.J(LoggingBehavior.DEVELOPER_ERRORS, str5, "Send to server failed: \n%s", e6.toString());
                                    return;
                                }
                            }
                            str2 = APIConstants.HTTP_REQUEST_TYPE_POST;
                            pVar2 = pVar4;
                            str3 = "CAPITransformerWebRequests";
                            str4 = "credentials";
                            C = 0;
                            if (C == 0) {
                                return;
                            }
                            l.b().addAll((Collection) C);
                            iMax = Math.max(0, l.b().size() + HarvestErrorCodes.NSURLErrorBadURL);
                            if (iMax > 0) {
                                List listP2 = CollectionsKt.P(l.b(), iMax);
                                listP2.getClass();
                                List listJ2 = u.j(listP2);
                                listJ2.getClass();
                                l.f15964d = listJ2;
                            }
                            int iMin2 = Math.min(l.b().size(), 10);
                            z = true;
                            listQ0 = CollectionsKt.q0(l.b(), new IntRange(0, iMin2 - 1, 1));
                            l.b().subList(0, iMin2).clear();
                            JSONArray jSONArray2 = new JSONArray((Collection) listQ0);
                            linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("data", jSONArray2);
                            kVar = l.f15963c;
                            if (kVar != null) {
                                Intrinsics.l(str4);
                                throw null;
                            }
                            linkedHashMap.put("accessKey", kVar.f15961c);
                            JSONObject jSONObject3 = new JSONObject(linkedHashMap);
                            com.moengage.pushbase.a aVar11 = com.facebook.internal.r.f16328d;
                            LoggingBehavior loggingBehavior2 = LoggingBehavior.APP_EVENTS;
                            String string4 = JSONObjectInstrumentation.toString(jSONObject3, 2);
                            string4.getClass();
                            str5 = str3;
                            com.moengage.pushbase.a.J(loggingBehavior2, str5, "\nTransformed_CAPI_JSON:\nURL: %s\nFROM=========\n%s\n>>>>>>TO>>>>>>\n%s\n=============\n", str13, pVar2, string4);
                            String string5 = JSONObjectInstrumentation.toString(jSONObject3);
                            mapQ = androidx.compose.ui.unit.a.q(Constants.Network.CONTENT_TYPE_HEADER, "application/json");
                            function2 = new Function2<String, Integer, Unit>() { // from class: com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj6, Object obj7) {
                                    try {
                                        com.facebook.k.c().execute(new androidx.work.impl.utils.c(5, (Integer) obj7, listQ0));
                                    } catch (Exception unused) {
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            URLConnection uRLConnectionOpenConnection2 = URLConnectionInstrumentation.openConnection(new URL(str13).openConnection());
                            uRLConnectionOpenConnection2.getClass();
                            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection2;
                            str6 = str2;
                            httpURLConnection.setRequestMethod(str6);
                            if (mapQ != null) {
                                while (r9.hasNext()) {
                                    httpURLConnection.setRequestProperty(str22, (String) mapQ.get(str22));
                                }
                            }
                            if (!httpURLConnection.getRequestMethod().equals(str6)) {
                                z = false;
                            }
                            httpURLConnection.setDoOutput(z);
                            httpURLConnection.setConnectTimeout(60000);
                            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection.getOutputStream());
                            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(bufferedOutputStream2, "UTF-8"));
                            bufferedWriter2.write(string5);
                            bufferedWriter2.flush();
                            bufferedWriter2.close();
                            bufferedOutputStream2.close();
                            sb = new StringBuilder();
                            if (l.f15962a.contains(Integer.valueOf(httpURLConnection.getResponseCode()))) {
                                bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                                while (true) {
                                    line = bufferedReader.readLine();
                                    if (line != null) {
                                        break;
                                        break;
                                    }
                                    sb.append(line);
                                }
                                bufferedReader.close();
                            }
                            String string6 = sb.toString();
                            com.moengage.pushbase.a aVar12 = com.facebook.internal.r.f16328d;
                            com.moengage.pushbase.a.J(LoggingBehavior.APP_EVENTS, str5, "\nResponse Received: \n%s\n%s", string6, Integer.valueOf(httpURLConnection.getResponseCode()));
                            function2.invoke(string6, Integer.valueOf(httpURLConnection.getResponseCode()));
                            return;
                        } catch (UninitializedPropertyAccessException e7) {
                            e = e7;
                        }
                    } catch (UninitializedPropertyAccessException e8) {
                        e = e8;
                        str = "CAPITransformerWebRequests";
                    }
                    com.moengage.pushbase.a aVar13 = com.facebook.internal.r.f16328d;
                    com.moengage.pushbase.a.J(LoggingBehavior.DEVELOPER_ERRORS, str, "\n Credentials not initialized Error when logging: \n%s", e);
                }
            });
        } catch (Exception unused) {
        }
    }
}
