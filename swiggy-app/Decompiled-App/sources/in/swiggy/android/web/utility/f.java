package in.swiggy.android.web.utility;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import com.facebook.internal.x;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.repositories.saveablecontexts.h;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.web.tejas.resources.k;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final List f68664k = a0.j("js", "css", "png", "jpg", "woff", "ttf", "eot", "ico");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f68665a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f68666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.gson.c f68667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IFeatureFlags f68668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f68669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f68670g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f68671h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f68672i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f68673j;

    public f(Context context, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.commons.utils.gson.c cVar, IFeatureFlags iFeatureFlags) {
        sharedPreferences.getClass();
        bVar.getClass();
        cVar.getClass();
        iFeatureFlags.getClass();
        this.f68665a = context;
        this.b = sharedPreferences;
        this.f68666c = bVar;
        this.f68667d = cVar;
        this.f68668e = iFeatureFlags;
        this.f68670g = new HashMap();
        this.f68671h = new HashMap();
        this.f68672i = new Object();
        this.f68673j = new HashMap();
        String string = sharedPreferences.getString("payments_html_caching_enabled", "true");
        string = string == null ? "true" : string;
        if (string.equals("true")) {
            k();
        }
        x.F(new com.airbnb.lottie.e(13, this, string));
    }

    public static String a(String str) throws NoSuchAlgorithmException, IOException {
        str.getClass();
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        FileInputStream fileInputStream = new FileInputStream(str);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bArr = new byte[1024];
        for (int i2 = fileInputStream.read(bArr, 0, 1024); i2 > -1; i2 = fileInputStream.read(bArr, 0, 1024)) {
            messageDigest.update(bArr, 0, i2);
        }
        fileInputStream.close();
        byte[] bArrDigest = messageDigest.digest();
        char[] cArr2 = new char[bArrDigest.length << 1];
        int i3 = 0;
        for (byte b : bArrDigest) {
            int i4 = i3 + 1;
            cArr2[i3] = cArr[(b & 240) >>> 4];
            i3 += 2;
            cArr2[i4] = cArr[b & 15];
        }
        return new String(cArr2);
    }

    public static String f(String str) {
        if (str == null) {
            return null;
        }
        try {
            return Uri.encode(str);
        } catch (Exception e2) {
            w.e("WebResourceMappingUtility", "Error in encoding url: " + str + " \n " + e2);
            return null;
        }
    }

    public static boolean i(String str, in.swiggy.android.repositories.interfaces.b bVar, SharedPreferences sharedPreferences, String str2) {
        HashMap businessLines;
        String str3;
        String str4 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        String strB = str != null ? ((h) bVar).b(str, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT) : null;
        String string = sharedPreferences.getString("android_intercept_web_links_v4", "true");
        if (!Intrinsics.e(string, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
            if (strB != null && !strB.equals("true") && !strB.equals(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                try {
                    in.swiggy.android.web.c cVar = (in.swiggy.android.web.c) m.t().a(strB, in.swiggy.android.web.c.class);
                    if (cVar != null && (businessLines = cVar.getBusinessLines()) != null && (str3 = (String) businessLines.get(str2)) != null) {
                        str4 = str3;
                    }
                    return str4.equals("true");
                } catch (Exception e2) {
                    w.l("WebResourceMappingUtility", e2);
                    return false;
                }
            }
            if (Intrinsics.e(strB, "true") && Intrinsics.e(string, "true")) {
                return true;
            }
        }
        return false;
    }

    public static String l(String str) {
        try {
            String string = Uri.parse(str).buildUpon().clearQuery().toString();
            string.getClass();
            return string;
        } catch (Exception e2) {
            w.l("WebResourceMappingUtility", e2);
            return str;
        }
    }

    public final boolean b(String str, String str2) {
        String interceptStyle;
        str2.getClass();
        if (str == null) {
            return false;
        }
        String strL = l(str);
        HashMap map = this.f68670g;
        k kVar = (k) map.get(strL);
        boolean zE = Intrinsics.e((kVar == null || (interceptStyle = kVar.getInterceptStyle()) == null) ? null : Boolean.valueOf(interceptStyle.equals("pattern")), Boolean.TRUE);
        SharedPreferences sharedPreferences = this.b;
        in.swiggy.android.repositories.interfaces.b bVar = this.f68666c;
        if (zE) {
            k kVar2 = (k) map.get(strL);
            return i(kVar2 != null ? kVar2.getXpKey() : null, bVar, sharedPreferences, str2);
        }
        if (!map.containsKey(str)) {
            return false;
        }
        k kVar3 = (k) map.get(str);
        return i(kVar3 != null ? kVar3.getXpKey() : null, bVar, sharedPreferences, str2);
    }

    public final boolean c(String str) {
        String strE = e();
        if (strE == null || str == null) {
            return false;
        }
        return new File(defpackage.w.m(strE, RemoteSettings.FORWARD_SLASH_STRING, str)).exists();
    }

    public final String d() {
        File filesDir;
        Context context = this.f68665a;
        if (context == null || (filesDir = context.getFilesDir()) == null) {
            return null;
        }
        return String.valueOf(filesDir);
    }

    public final String e() {
        String strD = d();
        if (strD != null) {
            return strD.concat("/web_resources");
        }
        return null;
    }

    public final ArrayList g() {
        if (this.f68669f == null) {
            this.f68669f = new ArrayList();
            if (e() != null) {
                File file = new File(e());
                if (file.exists()) {
                    String[] list = file.list();
                    list.getClass();
                    for (String str : list) {
                        ArrayList arrayList = this.f68669f;
                        if (arrayList != null) {
                            arrayList.add(str);
                        }
                    }
                }
            }
        }
        return this.f68669f;
    }

    public final String h(String str) {
        String interceptStyle;
        if (str == null) {
            return null;
        }
        String strL = l(str);
        HashMap map = this.f68670g;
        k kVar = (k) map.get(strL);
        if (Intrinsics.e((kVar == null || (interceptStyle = kVar.getInterceptStyle()) == null) ? null : Boolean.valueOf(interceptStyle.equals("pattern")), Boolean.TRUE)) {
            k kVar2 = (k) map.get(strL);
            return f(kVar2 != null ? kVar2.getContentLink() : null);
        }
        k kVar3 = (k) map.get(str);
        return f(kVar3 != null ? kVar3.getContentLink() : null);
    }

    public final boolean j(String str, String str2) {
        str2.getClass();
        String strE = e();
        if (strE == null || str == null) {
            return false;
        }
        String strM = defpackage.w.m(strE, RemoteSettings.FORWARD_SLASH_STRING, str);
        if (new File(strM).exists()) {
            return a(strM).equalsIgnoreCase(str2);
        }
        return false;
    }

    public final void k() {
        in.swiggy.android.commons.utils.gson.c cVar = this.f68667d;
        try {
            String strD = d();
            String strConcat = strD != null ? strD.concat("/web_resource_mapping.json") : null;
            if (strConcat == null || !new File(strConcat).exists()) {
                return;
            }
            Type type = new WebResourceMappingUtility$loadMapping$1$mappingType$1().getType();
            JsonReader jsonReader = new JsonReader(new FileReader(strConcat));
            Gson gson = cVar.f31976a;
            Map map = (Map) (gson == null ? gson.fromJson(jsonReader, type) : GsonInstrumentation.fromJson(gson, jsonReader, type));
            if (map != null) {
                HashMap map2 = this.f68670g;
                map2.clear();
                for (Map.Entry entry : map.entrySet()) {
                    map2.put(entry.getKey(), cVar.a((String) entry.getValue(), k.class));
                }
            }
            jsonReader.close();
        } catch (Exception e2) {
            w.l("Swiggy", e2);
        }
    }
}
