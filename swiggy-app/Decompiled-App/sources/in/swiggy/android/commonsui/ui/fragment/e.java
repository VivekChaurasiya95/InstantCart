package in.swiggy.android.commonsui.ui.fragment;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.media.CamcorderProfile;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.net.Uri;
import android.os.Bundle;
import android.util.Size;
import androidx.appcompat.widget.a1;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.imagecapture.o;
import androidx.camera.core.impl.c0;
import androidx.camera.core.impl.m;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import androidx.camera.core.x0;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.font.v;
import androidx.compose.ui.text.font.z;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.volley.AuthFailureError;
import com.bureau.backendconfig.BureauBackendConfig;
import com.bureau.backendconfig.models.Spr;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.facebook.Profile;
import com.google.android.exoplayer2.extractor.l;
import com.google.android.exoplayer2.extractor.s;
import com.google.android.exoplayer2.mediacodec.q;
import com.google.android.exoplayer2.source.hls.playlist.p;
import com.google.android.exoplayer2.upstream.f0;
import com.google.android.exoplayer2.upstream.j0;
import com.google.android.gms.ads.y;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.newrelic.agent.android.util.Constants;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.dls.theme.ThemeType;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.io.ByteArrayInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.x;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public class e implements androidx.camera.camera2.internal.d, androidx.arch.core.util.a, androidx.compose.foundation.layout.g, z, androidx.datastore.preferences.protobuf.f, com.bumptech.glide.load.engine.bitmap_recycle.b, com.bumptech.glide.load.model.c, com.bumptech.glide.manager.f, l, q, com.google.android.exoplayer2.source.chunk.l, p, f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32440a;

    public /* synthetic */ e(boolean z) {
        this.f32440a = 17;
    }

    public static void C(HttpURLConnection httpURLConnection, com.android.volley.h hVar, byte[] bArr) throws IOException {
        httpURLConnection.setDoOutput(true);
        if (!httpURLConnection.getRequestProperties().containsKey(Constants.Network.CONTENT_TYPE_HEADER)) {
            httpURLConnection.setRequestProperty(Constants.Network.CONTENT_TYPE_HEADER, hVar.getBodyContentType());
        }
        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
        dataOutputStream.write(bArr);
        dataOutputStream.close();
    }

    public static ArrayList D(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new com.android.volley.c((String) entry.getKey(), (String) it.next()));
                }
            }
        }
        return arrayList;
    }

    public static Uri E(File file, File file2) throws ImageCaptureException {
        if (file2.exists()) {
            file2.delete();
        }
        if (file.renameTo(file2)) {
            return Uri.fromFile(file2);
        }
        throw new ImageCaptureException("Failed to overwrite the file: " + file2.getAbsolutePath(), null);
    }

    public static void F(File file, OutputStream outputStream) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i2 = fileInputStream.read(bArr);
                if (i2 <= 0) {
                    fileInputStream.close();
                    return;
                }
                outputStream.write(bArr, 0, i2);
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static Typeface G(String str, t tVar, int i2) {
        if (i2 == 0 && Intrinsics.e(tVar, t.f8453g) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iC = in.swiggy.android.instamart_widgets.di.b.C(tVar, i2);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(iC) : Typeface.create(str, iC);
    }

    public static String I(String str) throws SocketException {
        ArrayList<NetworkInterface> list = Collections.list(NetworkInterface.getNetworkInterfaces());
        Deobfuscator$devicefingerprint$Release.getString(-16069323249027L);
        list.getClass();
        for (NetworkInterface networkInterface : list) {
            if (str == null || x.q(networkInterface.getName(), str, true)) {
                byte[] hardwareAddress = networkInterface.getHardwareAddress();
                if (hardwareAddress == null) {
                    return Deobfuscator$devicefingerprint$Release.getString(-16266891744643L);
                }
                StringBuilder sb = new StringBuilder();
                for (byte b : hardwareAddress) {
                    String str2 = String.format(Deobfuscator$devicefingerprint$Release.getString(-16271186711939L), Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
                    Deobfuscator$devicefingerprint$Release.getString(-16296956515715L);
                    sb.append(str2);
                }
                if (sb.length() > 0) {
                    sb.deleteCharAt(sb.length() - 1);
                }
                String string = sb.toString();
                Deobfuscator$devicefingerprint$Release.getString(-16391445796227L);
                return string;
            }
        }
        return Deobfuscator$devicefingerprint$Release.getString(-16455870305667L);
    }

    public static List J() {
        Object failure;
        try {
            k kVar = Result.b;
            failure = y.h(new String[]{Deobfuscator$devicefingerprint$Release.getString(-16631963964803L), Deobfuscator$devicefingerprint$Release.getString(-16644848866691L), Deobfuscator$devicefingerprint$Release.getString(-16657733768579L)});
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = EmptyList.f87280a;
        if (failure instanceof Result.Failure) {
            failure = obj;
        }
        return (List) failure;
    }

    public static List K() {
        EmptyList emptyList = EmptyList.f87280a;
        try {
            Spr spr = BureauBackendConfig.INSTANCE.getBackendConfig().getFeatureFlags().getSpr();
            List<String> c2 = spr.getEnabled() ? spr.get_m().getC() : emptyList;
            String string = Deobfuscator$devicefingerprint$Release.getString(-16915431806339L);
            if (!c2.isEmpty()) {
                string = string + CLConstants.SALT_DELIMETER + CollectionsKt.b0(c2, Deobfuscator$devicefingerprint$Release.getString(-20445894923651L), null, null, null, 62);
            }
            return y.h(new String[]{Deobfuscator$devicefingerprint$Release.getString(-20454484858243L), Deobfuscator$devicefingerprint$Release.getString(-20467369760131L), "getprop | grep -E '" + string + "'"});
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return emptyList;
        }
    }

    public static CustomDialogV4 L(String str, String str2, String str3, String str4, boolean z, ThemeType themeType, boolean z2, in.swiggy.android.feature.collection.compose.b bVar) {
        themeType.getClass();
        Bundle bundle = new Bundle();
        bundle.putInt("mode", 2);
        bundle.putString("dialogTitleString", str);
        bundle.putInt("dialogMessageRid", -1);
        bundle.putString("dialogMessageString", str2);
        bundle.putString("positiveTextString", str3);
        bundle.putString("negativeTextString", str4);
        bundle.putString("neutralTextString", null);
        bundle.putBoolean("hideNegativeButton", z);
        bundle.putSerializable("themeType", themeType);
        bundle.putBoolean("verticalButtonEnabled", z2);
        CustomDialogV4 customDialogV4 = new CustomDialogV4();
        customDialogV4.S = bVar;
        customDialogV4.setArguments(bundle);
        return customDialogV4;
    }

    public static CustomDialogV4 M(int i2, String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, ThemeType themeType, Integer num, int i3) {
        boolean z5 = (i3 & 64) != 0 ? false : z;
        boolean z6 = (i3 & 128) == 0;
        boolean z7 = (i3 & 256) != 0 ? false : z2;
        boolean z8 = (i3 & 512) == 0;
        boolean z9 = (i3 & 1024) != 0 ? false : z3;
        boolean z10 = (i3 & Barcode.FORMAT_PDF417) != 0 ? false : z4;
        ThemeType themeType2 = (i3 & 4096) != 0 ? ThemeType.DEFAULT : themeType;
        Integer num2 = (i3 & 8192) != 0 ? null : num;
        themeType2.getClass();
        Bundle bundle = new Bundle();
        bundle.putInt("mode", i2);
        bundle.putString("dialogTitleString", str);
        bundle.putInt("dialogMessageRid", -1);
        bundle.putString("dialogMessageString", str2);
        bundle.putString("positiveTextString", str3);
        bundle.putString("negativeTextString", str4);
        bundle.putString("neutralTextString", null);
        bundle.putBoolean("hideNegativeButton", z5);
        bundle.putBoolean("hidePositiveButton", z6);
        bundle.putBoolean("showFullWidthPositiveButton", z7);
        bundle.putBoolean("showFullWidthNegativeButton", z8);
        bundle.putBoolean("closeButtonVisibility", z9);
        bundle.putBoolean("disableBackPress", z10);
        bundle.putSerializable("themeType", themeType2);
        bundle.putBoolean("verticalButtonEnabled", false);
        if (num2 != null) {
            bundle.putInt("dialogHeaderIconRes", num2.intValue());
        }
        CustomDialogV4 customDialogV4 = new CustomDialogV4();
        customDialogV4.setArguments(bundle);
        return customDialogV4;
    }

    public static /* synthetic */ CustomDialogV4 N(String str, String str2, String str3, String str4, ThemeType themeType, int i2) {
        if ((i2 & 128) != 0) {
            themeType = ThemeType.DEFAULT;
        }
        return L(str, str2, str3, str4, false, themeType, false, null);
    }

    public static void O(JSONObject jSONObject) {
        String strOptString = jSONObject != null ? jSONObject.optString("id") : null;
        if (strOptString == null) {
            LogInstrumentation.w("Profile", "No user ID returned on Me request");
            return;
        }
        String strOptString2 = jSONObject.optString("link");
        String strOptString3 = jSONObject.optString("profile_picture", null);
        com.facebook.t.f16400d.r().a(new Profile(strOptString, jSONObject.optString("first_name"), jSONObject.optString("middle_name"), jSONObject.optString("last_name"), jSONObject.optString("name"), strOptString2 != null ? Uri.parse(strOptString2) : null, strOptString3 != null ? Uri.parse(strOptString3) : null), true);
    }

    public static String P(int i2) {
        SecureRandom secureRandom = new SecureRandom();
        char[] charArray = Deobfuscator$devicefingerprint$Release.getString(-53542912906627L).toCharArray();
        Deobfuscator$devicefingerprint$Release.getString(-53615927350659L);
        charArray.getClass();
        StringBuilder sb = new StringBuilder(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append(charArray[secureRandom.nextInt(charArray.length)]);
        }
        String string = sb.toString();
        Deobfuscator$devicefingerprint$Release.getString(-53787726042499L);
        return string;
    }

    public static void Q(HttpURLConnection httpURLConnection, com.android.volley.h hVar) throws IOException, AuthFailureError {
        switch (hVar.getMethod()) {
            case -1:
                byte[] postBody = hVar.getPostBody();
                if (postBody != null) {
                    httpURLConnection.setRequestMethod(APIConstants.HTTP_REQUEST_TYPE_POST);
                    C(httpURLConnection, hVar, postBody);
                }
                break;
            case 0:
                httpURLConnection.setRequestMethod(APIConstants.HTTP_REQUEST_TYPE_GET);
                break;
            case 1:
                httpURLConnection.setRequestMethod(APIConstants.HTTP_REQUEST_TYPE_POST);
                byte[] body = hVar.getBody();
                if (body != null) {
                    C(httpURLConnection, hVar, body);
                }
                break;
            case 2:
                httpURLConnection.setRequestMethod("PUT");
                byte[] body2 = hVar.getBody();
                if (body2 != null) {
                    C(httpURLConnection, hVar, body2);
                }
                break;
            case 3:
                httpURLConnection.setRequestMethod("DELETE");
                break;
            case 4:
                httpURLConnection.setRequestMethod("HEAD");
                break;
            case 5:
                httpURLConnection.setRequestMethod("OPTIONS");
                break;
            case 6:
                httpURLConnection.setRequestMethod("TRACE");
                break;
            case 7:
                httpURLConnection.setRequestMethod("PATCH");
                byte[] body3 = hVar.getBody();
                if (body3 != null) {
                    C(httpURLConnection, hVar, body3);
                }
                break;
            default:
                defpackage.e.f("Unknown method type.");
                break;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.q
    public boolean B() {
        return false;
    }

    public com.android.volley.toolbox.a H(com.android.volley.h hVar, Map map) throws Throwable {
        String url = hVar.getUrl();
        HashMap mapR = a1.r(map);
        mapR.putAll(hVar.getHeaders());
        URL url2 = new URL(url);
        HttpURLConnection httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(url2.openConnection());
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        int timeoutMs = hVar.getTimeoutMs();
        httpURLConnection.setConnectTimeout(timeoutMs);
        httpURLConnection.setReadTimeout(timeoutMs);
        boolean z = false;
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        "https".equals(url2.getProtocol());
        try {
            for (String str : mapR.keySet()) {
                httpURLConnection.setRequestProperty(str, (String) mapR.get(str));
            }
            Q(httpURLConnection, hVar);
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == -1) {
                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
            }
            if (hVar.getMethod() == 4 || ((100 <= responseCode && responseCode < 200) || responseCode == 204 || responseCode == 304)) {
                com.android.volley.toolbox.a aVar = new com.android.volley.toolbox.a(responseCode, D(httpURLConnection.getHeaderFields()), -1, null);
                httpURLConnection.disconnect();
                return aVar;
            }
            try {
                return new com.android.volley.toolbox.a(responseCode, D(httpURLConnection.getHeaderFields()), httpURLConnection.getContentLength(), new com.android.volley.toolbox.e(httpURLConnection));
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.bumptech.glide.load.model.c
    public Class a() {
        return InputStream.class;
    }

    @Override // androidx.arch.core.util.a
    /* JADX INFO: renamed from: apply */
    public Object mo2apply(Object obj) throws ImageCaptureException {
        androidx.camera.core.impl.utils.f fVar;
        switch (this.f32440a) {
            case 4:
                androidx.camera.core.imagecapture.d dVar = (androidx.camera.core.imagecapture.d) obj;
                x0 x0Var = dVar.b;
                o oVar = dVar.f1350a;
                if (androidx.camera.core.internal.utils.a.c(x0Var.getFormat())) {
                    try {
                        androidx.camera.core.impl.utils.e eVar = androidx.camera.core.impl.utils.f.b;
                        ByteBuffer byteBufferS = x0Var.j0()[0].s();
                        byteBufferS.rewind();
                        byte[] bArr = new byte[byteBufferS.capacity()];
                        byteBufferS.get(bArr);
                        fVar = new androidx.camera.core.impl.utils.f(new androidx.exifinterface.media.g(new ByteArrayInputStream(bArr)));
                        x0Var.j0()[0].s().rewind();
                    } catch (IOException e2) {
                        throw new ImageCaptureException("Failed to extract EXIF data.", e2);
                    }
                    break;
                } else {
                    fVar = null;
                }
                int i2 = 4;
                if (((ImageCaptureRotationOptionQuirk) androidx.camera.core.internal.compat.quirk.a.f1656a.b(ImageCaptureRotationOptionQuirk.class)) != null) {
                    androidx.camera.core.impl.c cVar = c0.f1427i;
                } else if (androidx.camera.core.internal.utils.a.c(x0Var.getFormat())) {
                    in.swiggy.android.feature.logout.a.n(fVar, "JPEG image must have exif.");
                    Size size = new Size(x0Var.getWidth(), x0Var.getHeight());
                    int iB = oVar.f1385d - fVar.b();
                    Size size2 = androidx.camera.core.impl.utils.q.c(androidx.camera.core.impl.utils.q.g(iB)) ? new Size(size.getHeight(), size.getWidth()) : size;
                    Matrix matrixA = androidx.camera.core.impl.utils.q.a(new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, size.getWidth(), size.getHeight()), new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, size2.getWidth(), size2.getHeight()), iB, false);
                    RectF rectF = new RectF(oVar.f1384c);
                    matrixA.mapRect(rectF);
                    rectF.sort();
                    Size size3 = size2;
                    Rect rect = new Rect();
                    rectF.round(rect);
                    int iB2 = fVar.b();
                    Matrix matrix = new Matrix(oVar.f1387f);
                    matrix.postConcat(matrixA);
                    m aVar = x0Var.T0() instanceof androidx.camera.core.internal.c ? ((androidx.camera.core.internal.c) x0Var.T0()).f1651a : new in.swiggy.android.discovery.sheets.a(i2);
                    x0Var.getFormat();
                    return new androidx.camera.core.processing.b(x0Var, fVar, x0Var.getFormat(), size3, rect, iB2, matrix, aVar);
                }
                Rect rect2 = oVar.f1384c;
                int i3 = oVar.f1385d;
                Matrix matrix2 = oVar.f1387f;
                m aVar2 = x0Var.T0() instanceof androidx.camera.core.internal.c ? ((androidx.camera.core.internal.c) x0Var.T0()).f1651a : new in.swiggy.android.discovery.sheets.a(i2);
                Size size4 = new Size(x0Var.getWidth(), x0Var.getHeight());
                if (androidx.camera.core.internal.utils.a.c(x0Var.getFormat())) {
                    in.swiggy.android.feature.logout.a.n(fVar, "JPEG image must have Exif.");
                }
                return new androidx.camera.core.processing.b(x0Var, fVar, x0Var.getFormat(), size4, rect2, i3, matrix2, aVar2);
            default:
                return obj;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.q
    public MediaCodecInfo b(int i2) {
        return MediaCodecList.getCodecInfoAt(i2);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public Bitmap d(int i2, int i3, Bitmap.Config config) {
        return Bitmap.createBitmap(i2, i3, config);
    }

    @Override // androidx.camera.camera2.internal.d
    public CamcorderProfile f(int i2, int i3) {
        return CamcorderProfile.get(i2, i3);
    }

    public void g(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // androidx.datastore.preferences.protobuf.f
    public byte[] h(int i2, byte[] bArr, int i3) {
        return Arrays.copyOfRange(bArr, i2, i3 + i2);
    }

    @Override // androidx.compose.ui.text.font.z
    public Typeface i(v vVar, t tVar, int i2) {
        String strConcat = vVar.f8462f;
        int i3 = tVar.f8460a / 100;
        if (i3 >= 0 && i3 < 2) {
            strConcat = strConcat.concat("-thin");
        } else if (2 <= i3 && i3 < 4) {
            strConcat = strConcat.concat("-light");
        } else if (i3 != 4) {
            if (i3 == 5) {
                strConcat = strConcat.concat("-medium");
            } else if ((6 > i3 || i3 >= 8) && 8 <= i3 && i3 < 11) {
                strConcat = strConcat.concat("-black");
            }
        }
        Typeface typeface = null;
        if (strConcat.length() != 0) {
            Typeface typefaceG = G(strConcat, tVar, i2);
            if (!Intrinsics.e(typefaceG, Typeface.create(Typeface.DEFAULT, in.swiggy.android.instamart_widgets.di.b.C(tVar, i2))) && !Intrinsics.e(typefaceG, G(null, tVar, i2))) {
                typeface = typefaceG;
            }
        }
        return typeface == null ? G(vVar.f8462f, tVar, i2) : typeface;
    }

    @Override // com.google.android.exoplayer2.source.chunk.l
    public long j() {
        throw new NoSuchElementException();
    }

    @Override // com.google.android.exoplayer2.mediacodec.q
    public boolean k(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // com.google.android.exoplayer2.source.chunk.l
    public long l() {
        throw new NoSuchElementException();
    }

    @Override // com.google.android.exoplayer2.upstream.f0
    public void m() {
        synchronized (com.google.android.exoplayer2.util.b.f19698e) {
            Object obj = com.google.android.exoplayer2.util.b.f19699f;
            synchronized (obj) {
                if (com.google.android.exoplayer2.util.b.f19700g) {
                    return;
                }
                long jA = com.google.android.exoplayer2.util.b.a();
                synchronized (obj) {
                    com.google.android.exoplayer2.util.b.f19701h = jA;
                    com.google.android.exoplayer2.util.b.f19700g = true;
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.q
    public boolean n(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // com.google.android.exoplayer2.source.chunk.l
    public boolean next() {
        return false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.q
    public int o() {
        return MediaCodecList.getCodecCount();
    }

    @Override // com.bumptech.glide.load.model.c
    public Object p(byte[] bArr) {
        return new ByteArrayInputStream(bArr);
    }

    @Override // androidx.compose.ui.text.font.z
    public Typeface q(t tVar, int i2) {
        return G(null, tVar, i2);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.p
    public j0 r() {
        return new com.google.android.exoplayer2.source.hls.playlist.o(com.google.android.exoplayer2.source.hls.playlist.m.n, null);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.p
    public j0 t(com.google.android.exoplayer2.source.hls.playlist.m mVar, com.google.android.exoplayer2.source.hls.playlist.j jVar) {
        return new com.google.android.exoplayer2.source.hls.playlist.o(mVar, jVar);
    }

    public String toString() {
        switch (this.f32440a) {
            case 6:
                return "AbsoluteArrangement#Right";
            default:
                return super.toString();
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public Bitmap u(int i2, int i3, Bitmap.Config config) {
        return Bitmap.createBitmap(i2, i3, config);
    }

    @Override // com.google.android.exoplayer2.extractor.l
    public void v(s sVar) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.camera.camera2.internal.d
    public boolean w(int i2, int i3) {
        return CamcorderProfile.hasProfile(i2, i3);
    }

    @Override // com.google.android.exoplayer2.extractor.l
    public void x() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.extractor.l
    public com.google.android.exoplayer2.extractor.v y(int i2, int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.foundation.layout.g
    public void z(androidx.compose.ui.unit.d dVar, int i2, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        int length = iArr.length;
        int i6 = i2 - i4;
        int i7 = 0;
        while (i3 < length) {
            int i8 = iArr[i3];
            iArr2[i7] = i6;
            i6 += i8;
            i3++;
            i7++;
        }
    }

    public /* synthetic */ e(int i2) {
        this.f32440a = i2;
    }

    @Override // com.google.android.exoplayer2.upstream.f0
    public void A() {
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public void s() {
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public void c(int i2) {
    }
}
