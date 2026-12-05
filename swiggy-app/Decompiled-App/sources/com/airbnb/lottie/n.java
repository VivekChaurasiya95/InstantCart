package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.common.sdkinternal.Constants;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.payload.AbstractFileStore;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.k0;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f14451a = new HashMap();
    public static final HashSet b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f14452c = {80, 75, 3, 4};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f14453d = {31, -117, 8};

    public static d0 a(final String str, Callable callable, Runnable runnable) {
        j jVarA = str == null ? null : com.airbnb.lottie.model.g.b.a(str);
        d0 d0Var = jVarA != null ? new d0(jVarA) : null;
        HashMap map = f14451a;
        if (str != null && map.containsKey(str)) {
            d0Var = (d0) map.get(str);
        }
        if (d0Var != null) {
            if (runnable != null) {
                runnable.run();
            }
            return d0Var;
        }
        final int i2 = 0;
        d0 d0Var2 = new d0(callable, false);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            d0Var2.b(new z() { // from class: com.airbnb.lottie.l
                @Override // com.airbnb.lottie.z
                public final void onResult(Object obj) {
                    int i3 = i2;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    String str2 = str;
                    switch (i3) {
                        case 0:
                            HashMap map2 = n.f14451a;
                            map2.remove(str2);
                            atomicBoolean2.set(true);
                            if (map2.size() == 0) {
                                n.o();
                            }
                            break;
                        default:
                            HashMap map3 = n.f14451a;
                            map3.remove(str2);
                            atomicBoolean2.set(true);
                            if (map3.size() == 0) {
                                n.o();
                            }
                            break;
                    }
                }
            });
            final int i3 = 1;
            d0Var2.a(new z() { // from class: com.airbnb.lottie.l
                @Override // com.airbnb.lottie.z
                public final void onResult(Object obj) {
                    int i4 = i3;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    String str2 = str;
                    switch (i4) {
                        case 0:
                            HashMap map2 = n.f14451a;
                            map2.remove(str2);
                            atomicBoolean2.set(true);
                            if (map2.size() == 0) {
                                n.o();
                            }
                            break;
                        default:
                            HashMap map3 = n.f14451a;
                            map3.remove(str2);
                            atomicBoolean2.set(true);
                            if (map3.size() == 0) {
                                n.o();
                            }
                            break;
                    }
                }
            });
            if (!atomicBoolean.get()) {
                map.put(str, d0Var2);
                if (map.size() == 1) {
                    o();
                }
            }
        }
        return d0Var2;
    }

    public static void b(Context context) {
        f14451a.clear();
        com.airbnb.lottie.model.g.b.f14420a.evictAll();
        File fileX = d.a(context).x();
        if (fileX.exists()) {
            File[] fileArrListFiles = fileX.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file : fileArrListFiles) {
                    file.delete();
                }
            }
            fileX.delete();
        }
    }

    public static d0 c(Context context, String str) {
        String strK = defpackage.w.k("asset_", str);
        return a(strK, new k(1, context.getApplicationContext(), str, strK), null);
    }

    public static c0 d(Context context, String str, String str2) {
        j jVarA = str2 == null ? null : com.airbnb.lottie.model.g.b.a(str2);
        if (jVarA != null) {
            return new c0(jVarA);
        }
        try {
            return e(context, context.getAssets().open(str), str2);
        } catch (IOException e2) {
            return new c0(e2);
        }
    }

    public static c0 e(Context context, InputStream inputStream, String str) {
        j jVarA = str == null ? null : com.airbnb.lottie.model.g.b.a(str);
        if (jVarA != null) {
            return new c0(jVarA);
        }
        try {
            k0 k0Var = new k0(com.facebook.internal.x.G0(inputStream));
            if (n(k0Var, f14452c).booleanValue()) {
                return l(context, new ZipInputStream(new okio.j0(k0Var)), str);
            }
            if (n(k0Var, f14453d).booleanValue()) {
                return g(com.facebook.internal.x.G0(new GZIPInputStream(new okio.j0(k0Var))), str);
            }
            String[] strArr = com.airbnb.lottie.parser.moshi.a.f14492e;
            return f(new com.airbnb.lottie.parser.moshi.c(k0Var), str, true);
        } catch (IOException e2) {
            return new c0(e2);
        }
    }

    public static c0 f(com.airbnb.lottie.parser.moshi.c cVar, String str, boolean z) {
        try {
            j jVarA = str == null ? null : com.airbnb.lottie.model.g.b.a(str);
            if (jVarA != null) {
                return new c0(jVarA);
            }
            j jVarA2 = com.airbnb.lottie.parser.u.a(cVar);
            if (str != null) {
                com.airbnb.lottie.model.g.b.f14420a.put(str, jVarA2);
            }
            return new c0(jVarA2);
        } catch (Exception e2) {
            return new c0(e2);
        } finally {
            if (z) {
                com.airbnb.lottie.utils.k.b(cVar);
            }
        }
    }

    public static c0 g(okio.x xVar, String str) {
        k0 k0Var = new k0(xVar);
        String[] strArr = com.airbnb.lottie.parser.moshi.a.f14492e;
        return f(new com.airbnb.lottie.parser.moshi.c(k0Var), str, true);
    }

    public static d0 h(Context context, int i2) {
        return i(context, i2, p(context, i2));
    }

    public static d0 i(Context context, final int i2, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return a(str, new Callable() { // from class: com.airbnb.lottie.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Context context2 = (Context) weakReference.get();
                if (context2 == null) {
                    context2 = applicationContext;
                }
                return n.j(context2, i2, str);
            }
        }, null);
    }

    public static c0 j(Context context, int i2, String str) {
        j jVarA = str == null ? null : com.airbnb.lottie.model.g.b.a(str);
        if (jVarA != null) {
            return new c0(jVarA);
        }
        try {
            k0 k0Var = new k0(com.facebook.internal.x.G0(context.getResources().openRawResource(i2)));
            if (n(k0Var, f14452c).booleanValue()) {
                return l(context, new ZipInputStream(new okio.j0(k0Var)), str);
            }
            if (!n(k0Var, f14453d).booleanValue()) {
                String[] strArr = com.airbnb.lottie.parser.moshi.a.f14492e;
                return f(new com.airbnb.lottie.parser.moshi.c(k0Var), str, true);
            }
            try {
                return g(com.facebook.internal.x.G0(new GZIPInputStream(new okio.j0(k0Var))), str);
            } catch (IOException e2) {
                return new c0(e2);
            }
        } catch (Resources.NotFoundException e3) {
            return new c0(e3);
        }
    }

    public static d0 k(Context context, String str) {
        String strK = defpackage.w.k("url_", str);
        return a(strK, new k(0, context, str, strK), null);
    }

    public static c0 l(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return m(context, zipInputStream, str);
        } finally {
            com.airbnb.lottie.utils.k.b(zipInputStream);
        }
    }

    public static c0 m(Context context, ZipInputStream zipInputStream, String str) {
        j jVarA;
        y yVar;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (str == null) {
            jVarA = null;
        } else {
            try {
                jVarA = com.airbnb.lottie.model.g.b.a(str);
            } catch (IOException e2) {
                return new c0(e2);
            }
        }
        if (jVarA != null) {
            return new c0(jVarA);
        }
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        j jVar = null;
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name.contains("__MACOSX")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().equalsIgnoreCase(Constants.AUTOML_IMAGE_LABELING_MANIFEST_JSON_FILE_NAME)) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().contains(AbstractFileStore.FILE_SUFFIX)) {
                k0 k0Var = new k0(com.facebook.internal.x.G0(zipInputStream));
                String[] strArr = com.airbnb.lottie.parser.moshi.a.f14492e;
                jVar = f(new com.airbnb.lottie.parser.moshi.c(k0Var), null, false).f14140a;
            } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                String[] strArrSplit = name.split(RemoteSettings.FORWARD_SLASH_STRING);
                map.put(strArrSplit[strArrSplit.length - 1], BitmapFactoryInstrumentation.decodeStream(zipInputStream));
            } else if (name.contains(".ttf") || name.contains(".otf")) {
                String[] strArrSplit2 = name.split(RemoteSettings.FORWARD_SLASH_STRING);
                String str2 = strArrSplit2[strArrSplit2.length - 1];
                String str3 = str2.split("\\.")[0];
                if (context == null) {
                    return new c0(new IllegalStateException("Unable to extract font " + str3 + " please pass a non-null Context parameter"));
                }
                File file = new File(context.getCacheDir(), str2);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i2 = zipInputStream.read(bArr);
                                if (i2 == -1) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, i2);
                            }
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                            fileOutputStream.close();
                        } catch (Throwable th) {
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    com.airbnb.lottie.utils.d.c("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th5);
                }
                Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                if (!file.delete()) {
                    com.airbnb.lottie.utils.d.b("Failed to delete temp font file " + file.getAbsolutePath() + CLConstants.DOT_SALT_DELIMETER);
                }
                map2.put(str3, typefaceCreateFromFile);
            } else {
                zipInputStream.closeEntry();
            }
            nextEntry = zipInputStream.getNextEntry();
        }
        if (jVar == null) {
            return new c0(new IllegalArgumentException("Unable to parse composition"));
        }
        for (Map.Entry entry : map.entrySet()) {
            String str4 = (String) entry.getKey();
            Iterator it = ((HashMap) jVar.c()).values().iterator();
            do {
                if (!it.hasNext()) {
                    yVar = null;
                    break;
                }
                yVar = (y) it.next();
            } while (!yVar.f14608d.equals(str4));
            if (yVar != null) {
                yVar.f14610f = com.airbnb.lottie.utils.k.e((Bitmap) entry.getValue(), yVar.f14606a, yVar.b);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            boolean z = false;
            for (com.airbnb.lottie.model.c cVar : jVar.f14294f.values()) {
                if (cVar.f14344a.equals(entry2.getKey())) {
                    cVar.f14346d = (Typeface) entry2.getValue();
                    z = true;
                }
            }
            if (!z) {
                com.airbnb.lottie.utils.d.b("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
            }
        }
        if (map.isEmpty()) {
            Iterator it2 = ((HashMap) jVar.c()).entrySet().iterator();
            while (it2.hasNext()) {
                y yVar2 = (y) ((Map.Entry) it2.next()).getValue();
                if (yVar2 == null) {
                    return null;
                }
                String str5 = yVar2.f14608d;
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                if (str5.startsWith("data:") && str5.indexOf("base64,") > 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(str5.substring(str5.indexOf(44) + 1), 0);
                        Bitmap bitmapDecodeByteArray = BitmapFactoryInstrumentation.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                        if (bitmapDecodeByteArray != null) {
                            yVar2.f14610f = com.airbnb.lottie.utils.k.e(bitmapDecodeByteArray, yVar2.f14606a, yVar2.b);
                        }
                    } catch (IllegalArgumentException e3) {
                        com.airbnb.lottie.utils.d.c("data URL did not have correct base64 format.", e3);
                        return null;
                    }
                }
            }
        }
        if (str != null) {
            com.airbnb.lottie.model.g.b.f14420a.put(str, jVar);
        }
        return new c0(jVar);
    }

    public static Boolean n(k0 k0Var, byte[] bArr) {
        try {
            k0 k0VarPeek = k0Var.peek();
            for (byte b2 : bArr) {
                if (k0VarPeek.readByte() != b2) {
                    return Boolean.FALSE;
                }
            }
            k0VarPeek.close();
            return Boolean.TRUE;
        } catch (Exception unused) {
            com.airbnb.lottie.utils.d.f14540a.getClass();
            AsyncUpdates asyncUpdates = d.f14273a;
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused2) {
            return Boolean.FALSE;
        }
    }

    public static void o() {
        ArrayList arrayList = new ArrayList(b);
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        defpackage.e.c();
    }

    public static String p(Context context, int i2) {
        return androidx.camera.camera2.internal.l.u(new StringBuilder("rawRes"), (context.getResources().getConfiguration().uiMode & 48) == 32 ? "_night_" : "_day_", i2);
    }
}
