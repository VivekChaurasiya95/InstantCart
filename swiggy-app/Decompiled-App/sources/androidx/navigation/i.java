package androidx.navigation;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.mixpanel.android.util.RemoteService$ClientErrorException;
import com.mixpanel.android.util.RemoteService$HttpMethod;
import com.mixpanel.android.util.RemoteService$ServiceUnavailableException;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.instamart_base.store.StoreType;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f10992a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f10993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f10994d;

    public i(boolean z, String str, String str2) {
        this.f10992a = z;
        this.f10993c = str;
        this.f10994d = TextUtils.isEmpty(str2) ? "api.mixpanel.com" : str2;
    }

    public void a(LatLng latLng, float f2) {
        latLng.getClass();
        CameraPosition cameraPosition = new CameraPosition(latLng, f2, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.gms.maps.g gVar = (com.google.android.gms.maps.g) this.f10993c;
        gVar.r();
        com.google.android.exoplayer2.text.pgs.c cVarV = in.swiggy.android.utils.toolargetool.d.v(cameraPosition);
        try {
            com.google.android.gms.maps.internal.d dVar = gVar.f21190a;
            com.google.android.gms.dynamic.a aVar = (com.google.android.gms.dynamic.a) cVarV.b;
            Parcel parcelZza = dVar.zza();
            zzc.zzg(parcelZza, aVar);
            dVar.zzc(5, parcelZza);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x008f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e7  */
    public j b() {
        o0 n0Var;
        Class<?> componentType;
        o0 o0Var = (o0) this.f10993c;
        if (o0Var == null) {
            Object obj = this.f10994d;
            if (obj instanceof Integer) {
                n0Var = o0.b;
            } else if (obj instanceof int[]) {
                n0Var = o0.f11067d;
            } else if (obj instanceof Long) {
                n0Var = o0.f11069f;
            } else if (obj instanceof long[]) {
                n0Var = o0.f11070g;
            } else if (obj instanceof Float) {
                n0Var = o0.f11072i;
            } else if (obj instanceof float[]) {
                n0Var = o0.f11073j;
            } else if (obj instanceof Boolean) {
                n0Var = o0.f11075l;
            } else if (obj instanceof boolean[]) {
                n0Var = o0.f11076m;
            } else {
                n0Var = ((obj instanceof String) || obj == null) ? o0.o : null;
            }
            if (n0Var != null) {
                o0Var = n0Var;
            } else if ((obj instanceof Object[]) && (((Object[]) obj) instanceof String[])) {
                o0Var = o0.p;
            } else {
                obj.getClass();
                if (obj.getClass().isArray()) {
                    Class<?> componentType2 = obj.getClass().getComponentType();
                    componentType2.getClass();
                    if (Parcelable.class.isAssignableFrom(componentType2)) {
                        Class<?> componentType3 = obj.getClass().getComponentType();
                        componentType3.getClass();
                        n0Var = new k0(componentType3);
                    } else if (obj.getClass().isArray()) {
                        componentType = obj.getClass().getComponentType();
                        componentType.getClass();
                        if (Serializable.class.isAssignableFrom(componentType)) {
                            Class<?> componentType4 = obj.getClass().getComponentType();
                            componentType4.getClass();
                            n0Var = new m0(componentType4);
                        } else if (obj instanceof Parcelable) {
                            n0Var = new l0(obj.getClass());
                        } else if (obj instanceof Enum) {
                            n0Var = new j0(obj.getClass());
                        } else {
                            if (obj instanceof Serializable) {
                                com.facebook.appevents.h.h(obj.getClass().getName(), "Object of type ", " is not supported for navigation arguments.");
                                return null;
                            }
                            n0Var = new n0(obj.getClass());
                        }
                    } else if (obj instanceof Parcelable) {
                        n0Var = new l0(obj.getClass());
                    } else if (obj instanceof Enum) {
                        n0Var = new j0(obj.getClass());
                    } else {
                        if (obj instanceof Serializable) {
                            com.facebook.appevents.h.h(obj.getClass().getName(), "Object of type ", " is not supported for navigation arguments.");
                            return null;
                        }
                        n0Var = new n0(obj.getClass());
                    }
                } else if (obj.getClass().isArray()) {
                    componentType = obj.getClass().getComponentType();
                    componentType.getClass();
                    if (Serializable.class.isAssignableFrom(componentType)) {
                        Class<?> componentType5 = obj.getClass().getComponentType();
                        componentType5.getClass();
                        n0Var = new m0(componentType5);
                    } else if (obj instanceof Parcelable) {
                        n0Var = new l0(obj.getClass());
                    } else if (obj instanceof Enum) {
                        n0Var = new j0(obj.getClass());
                    } else {
                        if (obj instanceof Serializable) {
                            com.facebook.appevents.h.h(obj.getClass().getName(), "Object of type ", " is not supported for navigation arguments.");
                            return null;
                        }
                        n0Var = new n0(obj.getClass());
                    }
                } else if (obj instanceof Parcelable) {
                    n0Var = new l0(obj.getClass());
                } else if (obj instanceof Enum) {
                    n0Var = new j0(obj.getClass());
                } else {
                    if (obj instanceof Serializable) {
                        com.facebook.appevents.h.h(obj.getClass().getName(), "Object of type ", " is not supported for navigation arguments.");
                        return null;
                    }
                    n0Var = new n0(obj.getClass());
                }
                o0Var = n0Var;
            }
        }
        return new j(o0Var, this.f10992a, this.f10994d, this.b);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a3  */
    public in.swiggy.android.analytics.gtm.c c(in.swiggy.dls.im.componentkit.croutons.cart.e0 e0Var, String str, double d2, String str2) throws JSONException {
        String strC;
        String str3;
        String str4;
        in.swiggy.dls.im.componentkit.croutons.cart.f0 f0Var;
        in.swiggy.dls.im.componentkit.croutons.cart.f0 f0Var2;
        Object objValueOf = null;
        if (str2 == null) {
            in.swiggy.android.imCart.e0 cart = ((in.swiggy.android.imCart.y) this.f10993c).getCart();
            strC = cart instanceof in.swiggy.android.imCart.c0 ? in.swiggy.android.discovery.viewmodels.l.L(((in.swiggy.android.imCart.c0) cart).f52017a.f52260a).c(StoreType.PRIMARY) : null;
        } else {
            strC = str2;
        }
        in.swiggy.dls.im.componentkit.croutons.cart.h0 h0Var = e0Var.b;
        in.swiggy.dls.im.componentkit.croutons.cart.i0 i0Var = e0Var.f83512a;
        if (h0Var == null) {
            objValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        } else {
            if (i0Var == null && h0Var.b == h0Var.f83546a - 1) {
                objValueOf = 100;
            } else if (i0Var != null) {
                objValueOf = Float.valueOf(i0Var.f83554a);
            }
            if (objValueOf == null) {
                objValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
        }
        boolean z = i0Var != null ? i0Var.b : false;
        List list = e0Var.f83513c;
        if (list == null || (f0Var2 = (in.swiggy.dls.im.componentkit.croutons.cart.f0) CollectionsKt.d0(list)) == null || (str3 = f0Var2.f83530d) == null) {
            str3 = "-";
        }
        List list2 = e0Var.f83513c;
        if (list2 == null || (f0Var = (in.swiggy.dls.im.componentkit.croutons.cart.f0) CollectionsKt.d0(list2)) == null) {
            str4 = "-";
        } else {
            String str5 = f0Var.b;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("nudgeText", f0Var.f83528a + "_" + str5);
            jSONObject.put("value", str5);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            if (string == null) {
                str4 = "-";
            } else {
                str4 = string;
            }
        }
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) this.f10994d;
        if (strC == null) {
            strC = "-";
        }
        in.swiggy.android.analytics.gtm.c cVarS = aVar.s("Instamart", str, "-", 9999, str4, kotlin.collections.p0.i(new Pair("storeId", strC), new Pair("cartValue", String.valueOf(d2)), new Pair("percentage", objValueOf.toString()), new Pair("isCollapsed", String.valueOf(z)), new Pair("type", str3), new Pair("bl", "IM"), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, "-")));
        cVarS.getClass();
        return cVarS;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0003 A[SYNTHETIC] */
    public in.swiggy.android.web.intentChooser.b d(RemoteService$HttpMethod remoteService$HttpMethod, String str, HashMap map, HashMap map2, byte[] bArr, SSLSocketFactory sSLSocketFactory) throws Throwable {
        String str2;
        String string;
        Exception exc = null;
        int i2 = 0;
        while (i2 < 3) {
            com.mixpanel.android.util.b bVarI = i(remoteService$HttpMethod, str, "Primary", map, map2, bArr, sSLSocketFactory);
            str2 = str;
            int i3 = 11;
            if (bVarI.b) {
                return new in.swiggy.android.web.intentChooser.b(i3, (byte[]) bVarI.f23837c, (String) bVarI.f23839e);
            }
            boolean z = bVarI.f23836a;
            Exception exc2 = (Exception) bVarI.f23838d;
            if (z) {
                throw ((RemoteService$ClientErrorException) exc2);
            }
            String str3 = (String) this.f10993c;
            if (str3 == null || str3.isEmpty()) {
                exc2 = exc2;
            } else {
                String str4 = (String) this.f10993c;
                try {
                    URL url = new URL(str2);
                    string = new URL(url.getProtocol(), str4, url.getPort(), url.getFile()).toString();
                } catch (Exception e2) {
                    coil3.svg.internal.a.x("MixpanelAPI.Message", "Failed to replace host", e2);
                    string = str2;
                }
                if (string.equals(str2)) {
                    coil3.svg.internal.a.a0("MixpanelAPI.Message", "Failed to replace host for backup, skipping backup attempt");
                } else {
                    coil3.svg.internal.a.Z("MixpanelAPI.Message", "Primary failed, trying backup: ".concat(string));
                    com.mixpanel.android.util.b bVarI2 = i(remoteService$HttpMethod, string, "Backup", map, map2, bArr, sSLSocketFactory);
                    exc = (Exception) bVarI2.f23838d;
                    if (bVarI2.b) {
                        return new in.swiggy.android.web.intentChooser.b(i3, (byte[]) bVarI2.f23837c, (String) bVarI2.f23839e);
                    }
                    if (bVarI2.f23836a) {
                        throw ((RemoteService$ClientErrorException) exc);
                    }
                    coil3.svg.internal.a.a0("MixpanelAPI.Message", "Backup also failed: " + exc.getMessage());
                }
                i2++;
                if (i2 < 3) {
                    coil3.svg.internal.a.r("MixpanelAPI.Message", "Attempt " + i2 + " failed, retrying...");
                    try {
                        Thread.sleep(i2 * 100);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
            exc = exc2;
            i2++;
            if (i2 < 3) {
                coil3.svg.internal.a.r("MixpanelAPI.Message", "Attempt " + i2 + " failed, retrying...");
                Thread.sleep(i2 * 100);
            }
        }
        str2 = str;
        coil3.svg.internal.a.w("MixpanelAPI.Message", remoteService$HttpMethod + " request to " + str2 + " failed after " + i2 + " attempts");
        if (exc instanceof RemoteService$ServiceUnavailableException) {
            throw ((RemoteService$ServiceUnavailableException) exc);
        }
        if (exc instanceof IOException) {
            throw ((IOException) exc);
        }
        if (exc != null) {
            throw new IOException(remoteService$HttpMethod + " request failed after " + i2 + " attempts", exc);
        }
        throw new IOException(remoteService$HttpMethod + " request failed after " + i2 + " attempts");
    }

    /* JADX WARN: Code duplicated, block: B:167:0x038c A[Catch: all -> 0x0376, Exception -> 0x03ba, IOException -> 0x03bd, EOFException -> 0x03c0, TryCatch #9 {all -> 0x0376, blocks: (B:149:0x0342, B:150:0x0349, B:152:0x034f, B:153:0x0353, B:154:0x0361, B:168:0x038f, B:170:0x03a8, B:177:0x03c3, B:178:0x03d2, B:165:0x0383, B:167:0x038c), top: B:210:0x031c }] */
    /* JADX WARN: Code duplicated, block: B:197:0x0414  */
    /* JADX WARN: Code duplicated, block: B:213:0x040f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x040a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r12v49 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r12v50 */
    /* JADX WARN: Type inference failed for: r12v51 */
    /* JADX WARN: Type inference failed for: r12v52 */
    /* JADX WARN: Type inference failed for: r12v9 */
    public byte[] e(RemoteService$HttpMethod remoteService$HttpMethod, String str, Map map, Map map2, byte[] bArr, SSLSocketFactory sSLSocketFactory) throws Throwable {
        HttpURLConnection httpURLConnection;
        InputStream errorStream;
        String str2;
        boolean z = true;
        if (remoteService$HttpMethod == RemoteService$HttpMethod.GET && map != 0 && !map.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            Iterator it = map.entrySet().iterator();
            boolean z2 = true;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (!z2) {
                    sb.append("&");
                }
                String strEncode = URLEncoder.encode((String) entry.getKey(), "UTF-8");
                String strEncode2 = URLEncoder.encode(entry.getValue().toString(), "UTF-8");
                sb.append(strEncode);
                sb.append("=");
                sb.append(strEncode2);
                z2 = false;
            }
            String string = sb.toString();
            if (!string.isEmpty()) {
                str = androidx.camera.camera2.internal.l.v(androidx.camera.camera2.internal.l.y(str), str.contains("?") ? "&" : "?", string);
            }
        }
        StringBuilder sb2 = new StringBuilder("Attempting ");
        sb2.append(remoteService$HttpMethod);
        sb2.append(" request to ");
        sb2.append(str);
        RemoteService$HttpMethod remoteService$HttpMethod2 = RemoteService$HttpMethod.POST;
        sb2.append((remoteService$HttpMethod != remoteService$HttpMethod2 || bArr == null) ? (remoteService$HttpMethod != remoteService$HttpMethod2 || map == 0) ? "" : " (URL params)" : " (Raw Body)");
        coil3.svg.internal.a.Z("MixpanelAPI.Message", sb2.toString());
        System.nanoTime();
        ?? r0 = 0;
        r0 = 0;
        r0 = 0;
        r0 = 0;
        try {
            try {
                try {
                    URL url = new URL(str);
                    try {
                        InetAddress.getByName(url.getHost()).getHostAddress();
                    } catch (Exception e2) {
                        String str3 = "Could not resolve IP address for " + url.getHost();
                        if (coil3.svg.internal.a.P(2)) {
                            LogInstrumentation.v("MixpanelAPI.Message", str3, e2);
                        }
                    }
                    httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
                    if (sSLSocketFactory != null) {
                        try {
                            try {
                                if (httpURLConnection instanceof HttpsURLConnection) {
                                    ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLSocketFactory);
                                }
                            } catch (Throwable th) {
                                th = th;
                                map = 0;
                                if (r0 != 0) {
                                    try {
                                        r0.close();
                                    } catch (IOException unused) {
                                    }
                                }
                                if (map != 0) {
                                    try {
                                        map.close();
                                    } catch (IOException unused2) {
                                    }
                                }
                                if (httpURLConnection != null) {
                                    throw th;
                                }
                                httpURLConnection.disconnect();
                                throw th;
                            }
                        } catch (EOFException e3) {
                            e = e3;
                            coil3.svg.internal.a.r("MixpanelAPI.Message", "EOFException, likely network issue for request to " + str);
                            throw new IOException("EOFException during network request", e);
                        } catch (IOException e4) {
                            e = e4;
                            throw e;
                        } catch (Exception e5) {
                            e = e5;
                            throw new IOException("Unexpected exception during network request", e);
                        }
                    }
                    httpURLConnection.setConnectTimeout(2000);
                    httpURLConnection.setReadTimeout(30000);
                    httpURLConnection.setRequestMethod(remoteService$HttpMethod.toString());
                    RemoteService$HttpMethod remoteService$HttpMethod3 = RemoteService$HttpMethod.POST;
                    if (remoteService$HttpMethod != remoteService$HttpMethod3 || (bArr == null && map == 0)) {
                        z = false;
                    }
                    httpURLConnection.setDoOutput(z);
                    String str4 = remoteService$HttpMethod == remoteService$HttpMethod3 ? bArr != null ? "application/json; charset=utf-8" : "application/x-www-form-urlencoded; charset=utf-8" : null;
                    if (map2 != null) {
                        for (Map.Entry entry2 : map2.entrySet()) {
                            httpURLConnection.setRequestProperty((String) entry2.getKey(), (String) entry2.getValue());
                            if (((String) entry2.getKey()).equalsIgnoreCase(Constants.Network.CONTENT_TYPE_HEADER)) {
                                str4 = (String) entry2.getValue();
                            }
                        }
                    }
                    RemoteService$HttpMethod remoteService$HttpMethod4 = RemoteService$HttpMethod.POST;
                    if (remoteService$HttpMethod == remoteService$HttpMethod4 && str4 != null) {
                        httpURLConnection.setRequestProperty(Constants.Network.CONTENT_TYPE_HEADER, str4);
                    }
                    httpURLConnection.setConnectTimeout(15000);
                    httpURLConnection.setReadTimeout(60000);
                    if (remoteService$HttpMethod == remoteService$HttpMethod4) {
                        if (bArr != null) {
                            long length = bArr.length;
                            httpURLConnection.setFixedLengthStreamingMode(length);
                            coil3.svg.internal.a.Z("MixpanelAPI.Message", "Sending raw body of size: " + length);
                        } else if (map != 0) {
                            Uri.Builder builder = new Uri.Builder();
                            for (Map.Entry entry3 : map.entrySet()) {
                                builder.appendQueryParameter((String) entry3.getKey(), entry3.getValue().toString());
                            }
                            String encodedQuery = builder.build().getEncodedQuery();
                            Objects.requireNonNull(encodedQuery);
                            byte[] bytes = encodedQuery.getBytes(StandardCharsets.UTF_8);
                            long length2 = bytes.length;
                            coil3.svg.internal.a.Z("MixpanelAPI.Message", "Sending URL params (raw size): " + length2);
                            if (this.f10992a) {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                                try {
                                    gZIPOutputStream.write(bytes);
                                    gZIPOutputStream.close();
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    long length3 = byteArray.length;
                                    httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
                                    httpURLConnection.setFixedLengthStreamingMode(length3);
                                    coil3.svg.internal.a.Z("MixpanelAPI.Message", "Gzipping params, compressed size: " + length3);
                                    bArr = byteArray;
                                } catch (Throwable th2) {
                                    try {
                                        gZIPOutputStream.close();
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                    }
                                    throw th2;
                                }
                            } else {
                                httpURLConnection.setFixedLengthStreamingMode(length2);
                                bArr = bytes;
                            }
                        } else {
                            bArr = new byte[0];
                            httpURLConnection.setFixedLengthStreamingMode(0);
                            coil3.svg.internal.a.Z("MixpanelAPI.Message", "Sending POST request with empty body.");
                        }
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                        try {
                            bufferedOutputStream.write(bArr);
                            bufferedOutputStream.flush();
                            bufferedOutputStream.close();
                        } catch (EOFException e6) {
                            e = e6;
                            coil3.svg.internal.a.r("MixpanelAPI.Message", "EOFException, likely network issue for request to " + str);
                            throw new IOException("EOFException during network request", e);
                        } catch (IOException e7) {
                            e = e7;
                            throw e;
                        } catch (Exception e8) {
                            e = e8;
                            throw new IOException("Unexpected exception during network request", e);
                        } catch (Throwable th4) {
                            th = th4;
                            map = 0;
                            r0 = bufferedOutputStream;
                            th = th;
                            if (r0 != 0) {
                                r0.close();
                            }
                            if (map != 0) {
                                map.close();
                            }
                            if (httpURLConnection != null) {
                                throw th;
                            }
                            httpURLConnection.disconnect();
                            throw th;
                        }
                    }
                    final int responseCode = httpURLConnection.getResponseCode();
                    final String responseMessage = httpURLConnection.getResponseMessage();
                    coil3.svg.internal.a.Z("MixpanelAPI.Message", "Response Code: " + responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        try {
                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                            byte[] bArr2 = new byte[8192];
                            while (true) {
                                int i2 = inputStream.read(bArr2, 0, 8192);
                                if (i2 == -1) {
                                    break;
                                }
                                byteArrayOutputStream2.write(bArr2, 0, i2);
                            }
                            byteArrayOutputStream2.flush();
                            byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                            try {
                                inputStream.close();
                            } catch (IOException unused3) {
                            }
                            httpURLConnection.disconnect();
                            return byteArray2;
                        } catch (EOFException e9) {
                            e = e9;
                            coil3.svg.internal.a.r("MixpanelAPI.Message", "EOFException, likely network issue for request to " + str);
                            throw new IOException("EOFException during network request", e);
                        } catch (IOException e10) {
                            e = e10;
                            throw e;
                        } catch (Exception e11) {
                            e = e11;
                            throw new IOException("Unexpected exception during network request", e);
                        } catch (Throwable th5) {
                            th = th5;
                            map = inputStream;
                            th = th;
                            if (r0 != 0) {
                                r0.close();
                            }
                            if (map != 0) {
                                map.close();
                            }
                            if (httpURLConnection != null) {
                                throw th;
                            }
                            httpURLConnection.disconnect();
                            throw th;
                        }
                    }
                    map = 500;
                    if (responseCode >= 500) {
                        map = 599;
                        if (responseCode <= 599) {
                            coil3.svg.internal.a.a0("MixpanelAPI.Message", "Server error " + responseCode + " (" + responseMessage + ") for URL: " + str);
                            throw new RemoteService$ServiceUnavailableException("Service Unavailable: " + responseCode, httpURLConnection.getHeaderField("Retry-After"));
                        }
                    }
                    try {
                        coil3.svg.internal.a.a0("MixpanelAPI.Message", "Client error " + responseCode + " (" + responseMessage + ") for URL: " + str);
                        try {
                            errorStream = httpURLConnection.getErrorStream();
                            if (errorStream != null) {
                                try {
                                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                                    byte[] bArr3 = new byte[8192];
                                    while (true) {
                                        int i3 = errorStream.read(bArr3, 0, 8192);
                                        if (i3 == -1) {
                                            break;
                                        }
                                        byteArrayOutputStream3.write(bArr3, 0, i3);
                                        try {
                                            map = errorStream;
                                            if (coil3.svg.internal.a.P(5)) {
                                                LogInstrumentation.w("MixpanelAPI.Message", "Could not read error stream.", e);
                                                map = errorStream;
                                            }
                                        } catch (EOFException e12) {
                                            e = e12;
                                            coil3.svg.internal.a.r("MixpanelAPI.Message", "EOFException, likely network issue for request to " + str);
                                            throw new IOException("EOFException during network request", e);
                                        } catch (IOException e13) {
                                            e = e13;
                                            throw e;
                                        } catch (Exception e14) {
                                            e = e14;
                                            throw new IOException("Unexpected exception during network request", e);
                                        }
                                    }
                                    byteArrayOutputStream3.flush();
                                    str2 = new String(byteArrayOutputStream3.toByteArray(), StandardCharsets.UTF_8);
                                    try {
                                        coil3.svg.internal.a.a0("MixpanelAPI.Message", "Error Body: " + str2);
                                        map = errorStream;
                                    } catch (Exception e15) {
                                        e = e15;
                                        map = errorStream;
                                        if (coil3.svg.internal.a.P(5)) {
                                            LogInstrumentation.w("MixpanelAPI.Message", "Could not read error stream.", e);
                                            map = errorStream;
                                        }
                                    }
                                } catch (Exception e16) {
                                    e = e16;
                                    str2 = null;
                                }
                            } else {
                                str2 = null;
                                map = errorStream;
                            }
                        } catch (Exception e17) {
                            e = e17;
                            errorStream = null;
                            str2 = null;
                        }
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("HTTP error response: ");
                        sb3.append(responseCode);
                        sb3.append(" ");
                        sb3.append(responseMessage);
                        sb3.append(str2 != null ? " - Body: " + str2 : "");
                        new IOException(sb3.toString());
                        throw new IOException(responseCode, responseMessage) { // from class: com.mixpanel.android.util.RemoteService$ClientErrorException
                            {
                                super(androidx.activity.a.i(responseCode, "Client error ", ComposeSessionReplayConstants.Formats.COLON_SPACE, responseMessage));
                            }
                        };
                    } catch (Throwable th6) {
                        th = th6;
                        if (r0 != 0) {
                            r0.close();
                        }
                        if (map != 0) {
                            map.close();
                        }
                        if (httpURLConnection != null) {
                            throw th;
                        }
                        httpURLConnection.disconnect();
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    httpURLConnection = null;
                    r0 = remoteService$HttpMethod;
                }
            } catch (Throwable th8) {
                th = th8;
                map = 0;
                httpURLConnection = null;
            }
        } catch (EOFException e18) {
            e = e18;
        } catch (IOException e19) {
            throw e19;
        } catch (Exception e20) {
            e = e20;
        }
    }

    public void f(Object obj) {
        this.f10994d = obj;
        this.b = true;
    }

    public void g(boolean z) {
        this.f10992a = z;
    }

    public void h(o0 o0Var) {
        this.f10993c = o0Var;
    }

    public com.mixpanel.android.util.b i(RemoteService$HttpMethod remoteService$HttpMethod, String str, String str2, Map map, Map map2, byte[] bArr, SSLSocketFactory sSLSocketFactory) throws Throwable {
        try {
            byte[] bArrE = e(remoteService$HttpMethod, str, map, map2, bArr, sSLSocketFactory);
            if (bArrE != null) {
                return new com.mixpanel.android.util.b(str, bArrE);
            }
            coil3.svg.internal.a.Z("MixpanelAPI.Message", str2.concat(" request returned null response"));
            return new com.mixpanel.android.util.b(str, false, new IOException(str2.concat(" host returned null response")));
        } catch (RemoteService$ClientErrorException e2) {
            StringBuilder sbV = defpackage.w.v("Client error from ", str2, " host, not attempting backup: ");
            sbV.append(e2.getMessage());
            coil3.svg.internal.a.a0("MixpanelAPI.Message", sbV.toString());
            return new com.mixpanel.android.util.b(str, true, e2);
        } catch (IOException e3) {
            StringBuilder sbZ = androidx.camera.camera2.internal.l.z(str2, " request failed: ");
            sbZ.append(e3.getMessage());
            coil3.svg.internal.a.Z("MixpanelAPI.Message", sbZ.toString());
            return new com.mixpanel.android.util.b(str, false, e3);
        } catch (Exception e4) {
            StringBuilder sbZ2 = androidx.camera.camera2.internal.l.z(str2, " request failed with exception: ");
            sbZ2.append(e4.getMessage());
            coil3.svg.internal.a.Z("MixpanelAPI.Message", sbZ2.toString());
            return new com.mixpanel.android.util.b(str, false, e4);
        }
    }

    public i() {
    }
}
