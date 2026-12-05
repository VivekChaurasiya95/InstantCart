package coil.request;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.widget.a1;
import com.caverock.androidsvg.SVGParseException;
import com.facebook.internal.FeatureManager$Feature;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoTimeoutException;
import com.google.android.exoplayer2.a2;
import com.google.android.exoplayer2.b2;
import com.google.android.exoplayer2.d2;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.h1;
import com.google.android.exoplayer2.m1;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.p0;
import com.google.android.exoplayer2.q0;
import com.google.android.exoplayer2.r0;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.source.l1;
import com.google.android.exoplayer2.t1;
import com.google.android.exoplayer2.u0;
import com.google.android.exoplayer2.util.x;
import com.google.android.exoplayer2.w1;
import com.google.android.exoplayer2.x0;
import com.google.android.exoplayer2.y0;
import com.google.android.exoplayer2.y1;
import com.google.android.exoplayer2.z0;
import com.google.common.collect.ImmutableList;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.e0;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements com.facebook.internal.g, com.google.android.exoplayer2.util.h, com.google.android.exoplayer2.f, com.google.android.exoplayer2.util.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13337a;

    public /* synthetic */ f(int i2) {
        this.f13337a = i2;
    }

    public static /* bridge */ /* synthetic */ ColorSpace c(Object obj) {
        return (ColorSpace) obj;
    }

    public static /* bridge */ /* synthetic */ ImageDecoder.Source d(Object obj) {
        return (ImageDecoder.Source) obj;
    }

    public static /* synthetic */ void h(Object obj, Object obj2) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public static /* synthetic */ void i(String str) throws SVGParseException {
        throw new SVGParseException(str);
    }

    @Override // com.google.android.exoplayer2.f
    public com.google.android.exoplayer2.g a(Bundle bundle) {
        Bundle bundle2;
        Bundle bundle3;
        com.google.android.exoplayer2.g p0Var;
        com.google.android.exoplayer2.g h1Var;
        l1 l1Var;
        boolean z = true;
        switch (this.f13337a) {
            case 15:
                o0 o0Var = o0.G;
                n0 n0Var = new n0();
                if (bundle != null) {
                    ClassLoader classLoader = com.google.android.exoplayer2.util.b.class.getClassLoader();
                    int i2 = x.f19759a;
                    bundle.setClassLoader(classLoader);
                }
                String string = bundle.getString(Integer.toString(0, 36));
                String str = o0Var.f18079a;
                if (string == null) {
                    string = str;
                }
                n0Var.f18058a = string;
                String string2 = bundle.getString(Integer.toString(1, 36));
                String str2 = o0Var.b;
                if (string2 == null) {
                    string2 = str2;
                }
                n0Var.b = string2;
                String string3 = bundle.getString(Integer.toString(2, 36));
                String str3 = o0Var.f18080c;
                if (string3 == null) {
                    string3 = str3;
                }
                n0Var.f18059c = string3;
                n0Var.f18060d = bundle.getInt(Integer.toString(3, 36), o0Var.f18081d);
                n0Var.f18061e = bundle.getInt(Integer.toString(4, 36), o0Var.f18082e);
                n0Var.f18062f = bundle.getInt(Integer.toString(5, 36), o0Var.f18083f);
                n0Var.f18063g = bundle.getInt(Integer.toString(6, 36), o0Var.f18084g);
                String string4 = bundle.getString(Integer.toString(7, 36));
                String str4 = o0Var.f18086i;
                if (string4 == null) {
                    string4 = str4;
                }
                n0Var.f18064h = string4;
                Metadata metadata = (Metadata) bundle.getParcelable(Integer.toString(8, 36));
                Metadata metadata2 = o0Var.f18087j;
                if (metadata == null) {
                    metadata = metadata2;
                }
                n0Var.f18065i = metadata;
                String string5 = bundle.getString(Integer.toString(9, 36));
                String str5 = o0Var.f18088k;
                if (string5 == null) {
                    string5 = str5;
                }
                n0Var.f18066j = string5;
                String string6 = bundle.getString(Integer.toString(10, 36));
                String str6 = o0Var.f18089l;
                if (string6 == null) {
                    string6 = str6;
                }
                n0Var.f18067k = string6;
                n0Var.f18068l = bundle.getInt(Integer.toString(11, 36), o0Var.f18090m);
                ArrayList arrayList = new ArrayList();
                int i3 = 0;
                while (true) {
                    String string7 = Integer.toString(12, 36);
                    String string8 = Integer.toString(i3, 36);
                    StringBuilder sb = new StringBuilder(com.appsflyer.internal.k.b(com.appsflyer.internal.k.b(1, string7), string8));
                    sb.append(string7);
                    sb.append("_");
                    sb.append(string8);
                    byte[] byteArray = bundle.getByteArray(sb.toString());
                    if (byteArray == null) {
                        n0Var.f18069m = arrayList;
                        n0Var.n = (DrmInitData) bundle.getParcelable(Integer.toString(13, 36));
                        n0Var.o = bundle.getLong(Integer.toString(14, 36), o0Var.p);
                        n0Var.p = bundle.getInt(Integer.toString(15, 36), o0Var.q);
                        n0Var.q = bundle.getInt(Integer.toString(16, 36), o0Var.r);
                        n0Var.r = bundle.getFloat(Integer.toString(17, 36), o0Var.s);
                        n0Var.s = bundle.getInt(Integer.toString(18, 36), o0Var.t);
                        n0Var.t = bundle.getFloat(Integer.toString(19, 36), o0Var.u);
                        n0Var.u = bundle.getByteArray(Integer.toString(20, 36));
                        n0Var.v = bundle.getInt(Integer.toString(21, 36), o0Var.w);
                        Bundle bundle4 = bundle.getBundle(Integer.toString(22, 36));
                        n0Var.w = bundle4 == null ? null : new com.google.android.exoplayer2.video.b(bundle4.getInt(Integer.toString(0, 36), -1), bundle4.getByteArray(Integer.toString(3, 36)), bundle4.getInt(Integer.toString(1, 36), -1), bundle4.getInt(Integer.toString(2, 36), -1));
                        n0Var.x = bundle.getInt(Integer.toString(23, 36), o0Var.y);
                        n0Var.y = bundle.getInt(Integer.toString(24, 36), o0Var.z);
                        n0Var.z = bundle.getInt(Integer.toString(25, 36), o0Var.A);
                        n0Var.A = bundle.getInt(Integer.toString(26, 36), o0Var.B);
                        n0Var.B = bundle.getInt(Integer.toString(27, 36), o0Var.C);
                        n0Var.C = bundle.getInt(Integer.toString(28, 36), o0Var.D);
                        n0Var.D = bundle.getInt(Integer.toString(29, 36), o0Var.E);
                        return new o0(n0Var);
                    }
                    arrayList.add(byteArray);
                    i3++;
                }
                break;
            case 16:
                com.google.android.exoplayer2.util.c.e(bundle.getInt(Integer.toString(0, 36), -1) == 0);
                return bundle.getBoolean(Integer.toString(1, 36), false) ? new p0(bundle.getBoolean(Integer.toString(2, 36), false)) : new p0();
            case 17:
                String string9 = bundle.getString(Integer.toString(0, 36), "");
                string9.getClass();
                Bundle bundle5 = bundle.getBundle(Integer.toString(1, 36));
                u0 u0Var = bundle5 == null ? u0.f19319f : new u0(bundle5.getLong(Integer.toString(0, 36), -9223372036854775807L), bundle5.getLong(Integer.toString(1, 36), -9223372036854775807L), bundle5.getLong(Integer.toString(2, 36), -9223372036854775807L), bundle5.getFloat(Integer.toString(3, 36), -3.4028235E38f), bundle5.getFloat(Integer.toString(4, 36), -3.4028235E38f));
                Bundle bundle6 = bundle.getBundle(Integer.toString(2, 36));
                z0 z0Var = bundle6 == null ? z0.H : (z0) z0.I.a(bundle6);
                Bundle bundle7 = bundle.getBundle(Integer.toString(3, 36));
                return new x0(string9, bundle7 == null ? s0.f18136g : (s0) r0.f18118f.a(bundle7), null, u0Var, z0Var);
            case 18:
                q0 q0Var = new q0();
                long j2 = bundle.getLong(Integer.toString(0, 36), 0L);
                com.google.android.exoplayer2.util.c.e(j2 >= 0);
                q0Var.f18114a = j2;
                long j3 = bundle.getLong(Integer.toString(1, 36), Long.MIN_VALUE);
                if (j3 != Long.MIN_VALUE && j3 < 0) {
                    z = false;
                }
                com.google.android.exoplayer2.util.c.e(z);
                q0Var.b = j3;
                q0Var.f18115c = bundle.getBoolean(Integer.toString(2, 36), false);
                q0Var.f18116d = bundle.getBoolean(Integer.toString(3, 36), false);
                q0Var.f18117e = bundle.getBoolean(Integer.toString(4, 36), false);
                return new s0(q0Var);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new u0(bundle.getLong(Integer.toString(0, 36), -9223372036854775807L), bundle.getLong(Integer.toString(1, 36), -9223372036854775807L), bundle.getLong(Integer.toString(2, 36), -9223372036854775807L), bundle.getFloat(Integer.toString(3, 36), -3.4028235E38f), bundle.getFloat(Integer.toString(4, 36), -3.4028235E38f));
            case 20:
                y0 y0Var = new y0();
                y0Var.f19926a = bundle.getCharSequence(Integer.toString(0, 36));
                y0Var.b = bundle.getCharSequence(Integer.toString(1, 36));
                y0Var.f19927c = bundle.getCharSequence(Integer.toString(2, 36));
                y0Var.f19928d = bundle.getCharSequence(Integer.toString(3, 36));
                y0Var.f19929e = bundle.getCharSequence(Integer.toString(4, 36));
                y0Var.f19930f = bundle.getCharSequence(Integer.toString(5, 36));
                y0Var.f19931g = bundle.getCharSequence(Integer.toString(6, 36));
                y0Var.f19932h = (Uri) bundle.getParcelable(Integer.toString(7, 36));
                byte[] byteArray2 = bundle.getByteArray(Integer.toString(10, 36));
                Integer numValueOf = bundle.containsKey(Integer.toString(29, 36)) ? Integer.valueOf(bundle.getInt(Integer.toString(29, 36))) : null;
                y0Var.f19935k = byteArray2 != null ? (byte[]) byteArray2.clone() : null;
                y0Var.f19936l = numValueOf;
                y0Var.f19937m = (Uri) bundle.getParcelable(Integer.toString(11, 36));
                y0Var.x = bundle.getCharSequence(Integer.toString(22, 36));
                y0Var.y = bundle.getCharSequence(Integer.toString(23, 36));
                y0Var.z = bundle.getCharSequence(Integer.toString(24, 36));
                y0Var.C = bundle.getCharSequence(Integer.toString(27, 36));
                y0Var.D = bundle.getCharSequence(Integer.toString(28, 36));
                y0Var.E = bundle.getCharSequence(Integer.toString(30, 36));
                y0Var.F = bundle.getBundle(Integer.toString(1000, 36));
                boolean zContainsKey = bundle.containsKey(Integer.toString(8, 36));
                f fVar = t1.f18979a;
                if (zContainsKey && (bundle3 = bundle.getBundle(Integer.toString(8, 36))) != null) {
                    y0Var.f19933i = (t1) fVar.a(bundle3);
                }
                if (bundle.containsKey(Integer.toString(9, 36)) && (bundle2 = bundle.getBundle(Integer.toString(9, 36))) != null) {
                    y0Var.f19934j = (t1) fVar.a(bundle2);
                }
                if (bundle.containsKey(Integer.toString(12, 36))) {
                    y0Var.n = Integer.valueOf(bundle.getInt(Integer.toString(12, 36)));
                }
                if (bundle.containsKey(Integer.toString(13, 36))) {
                    y0Var.o = Integer.valueOf(bundle.getInt(Integer.toString(13, 36)));
                }
                if (bundle.containsKey(Integer.toString(14, 36))) {
                    y0Var.p = Integer.valueOf(bundle.getInt(Integer.toString(14, 36)));
                }
                if (bundle.containsKey(Integer.toString(15, 36))) {
                    y0Var.q = Boolean.valueOf(bundle.getBoolean(Integer.toString(15, 36)));
                }
                if (bundle.containsKey(Integer.toString(16, 36))) {
                    y0Var.r = Integer.valueOf(bundle.getInt(Integer.toString(16, 36)));
                }
                if (bundle.containsKey(Integer.toString(17, 36))) {
                    y0Var.s = Integer.valueOf(bundle.getInt(Integer.toString(17, 36)));
                }
                if (bundle.containsKey(Integer.toString(18, 36))) {
                    y0Var.t = Integer.valueOf(bundle.getInt(Integer.toString(18, 36)));
                }
                if (bundle.containsKey(Integer.toString(19, 36))) {
                    y0Var.u = Integer.valueOf(bundle.getInt(Integer.toString(19, 36)));
                }
                if (bundle.containsKey(Integer.toString(20, 36))) {
                    y0Var.v = Integer.valueOf(bundle.getInt(Integer.toString(20, 36)));
                }
                if (bundle.containsKey(Integer.toString(21, 36))) {
                    y0Var.w = Integer.valueOf(bundle.getInt(Integer.toString(21, 36)));
                }
                if (bundle.containsKey(Integer.toString(25, 36))) {
                    y0Var.A = Integer.valueOf(bundle.getInt(Integer.toString(25, 36)));
                }
                if (bundle.containsKey(Integer.toString(26, 36))) {
                    y0Var.B = Integer.valueOf(bundle.getInt(Integer.toString(26, 36)));
                }
                return new z0(y0Var);
            case 21:
                com.google.android.exoplayer2.util.c.e(bundle.getInt(Integer.toString(0, 36), -1) == 1);
                float f2 = bundle.getFloat(Integer.toString(1, 36), -1.0f);
                return f2 == -1.0f ? new h1() : new h1(f2);
            case 22:
                int i4 = bundle.getInt(Integer.toString(0, 36), -1);
                if (i4 != 0) {
                    if (i4 == 1) {
                        com.google.android.exoplayer2.util.c.e(bundle.getInt(Integer.toString(0, 36), -1) == 1);
                        float f3 = bundle.getFloat(Integer.toString(1, 36), -1.0f);
                        if (f3 == -1.0f) {
                            return new h1();
                        }
                        h1Var = new h1(f3);
                    } else if (i4 == 2) {
                        com.google.android.exoplayer2.util.c.e(bundle.getInt(Integer.toString(0, 36), -1) == 2);
                        int i5 = bundle.getInt(Integer.toString(1, 36), 5);
                        float f4 = bundle.getFloat(Integer.toString(2, 36), -1.0f);
                        if (f4 != -1.0f) {
                            return new w1(f4, i5);
                        }
                        h1Var = new w1(i5);
                    } else {
                        if (i4 != 3) {
                            com.google.gson.internal.c.t(a1.i(31, i4, "Unknown RatingType: "));
                            return null;
                        }
                        com.google.android.exoplayer2.util.c.e(bundle.getInt(Integer.toString(0, 36), -1) == 3);
                        if (!bundle.getBoolean(Integer.toString(1, 36), false)) {
                            return new y1();
                        }
                        p0Var = new y1(bundle.getBoolean(Integer.toString(2, 36), false));
                    }
                    return h1Var;
                }
                com.google.android.exoplayer2.util.c.e(bundle.getInt(Integer.toString(0, 36), -1) == 0);
                if (!bundle.getBoolean(Integer.toString(1, 36), false)) {
                    return new p0();
                }
                p0Var = new p0(bundle.getBoolean(Integer.toString(2, 36), false));
                return p0Var;
            case 23:
                com.google.android.exoplayer2.util.c.e(bundle.getInt(Integer.toString(0, 36), -1) == 2);
                int i6 = bundle.getInt(Integer.toString(1, 36), 5);
                float f5 = bundle.getFloat(Integer.toString(2, 36), -1.0f);
                return f5 == -1.0f ? new w1(i6) : new w1(f5, i6);
            case 24:
                com.google.android.exoplayer2.util.c.e(bundle.getInt(Integer.toString(0, 36), -1) == 3);
                return bundle.getBoolean(Integer.toString(1, 36), false) ? new y1(bundle.getBoolean(Integer.toString(2, 36), false)) : new y1();
            case 25:
                int i7 = bundle.getInt(Integer.toString(0, 36), 0);
                long j4 = bundle.getLong(Integer.toString(1, 36), -9223372036854775807L);
                long j5 = bundle.getLong(Integer.toString(2, 36), 0L);
                boolean z2 = bundle.getBoolean(Integer.toString(3, 36));
                Bundle bundle8 = bundle.getBundle(Integer.toString(4, 36));
                com.google.android.exoplayer2.source.ads.b bVar = bundle8 != null ? (com.google.android.exoplayer2.source.ads.b) com.google.android.exoplayer2.source.ads.b.f18167h.a(bundle8) : com.google.android.exoplayer2.source.ads.b.f18165f;
                a2 a2Var = new a2();
                a2Var.h(null, null, i7, j4, j5, bVar, z2);
                return a2Var;
            case 26:
                Bundle bundle9 = bundle.getBundle(Integer.toString(1, 36));
                x0 x0Var = bundle9 != null ? (x0) x0.f19912f.a(bundle9) : null;
                long j6 = bundle.getLong(Integer.toString(2, 36), -9223372036854775807L);
                long j7 = bundle.getLong(Integer.toString(3, 36), -9223372036854775807L);
                long j8 = bundle.getLong(Integer.toString(4, 36), -9223372036854775807L);
                boolean z3 = bundle.getBoolean(Integer.toString(5, 36), false);
                boolean z4 = bundle.getBoolean(Integer.toString(6, 36), false);
                Bundle bundle10 = bundle.getBundle(Integer.toString(7, 36));
                u0 u0Var2 = bundle10 != null ? new u0(bundle10.getLong(Integer.toString(0, 36), -9223372036854775807L), bundle10.getLong(Integer.toString(1, 36), -9223372036854775807L), bundle10.getLong(Integer.toString(2, 36), -9223372036854775807L), bundle10.getFloat(Integer.toString(3, 36), -3.4028235E38f), bundle10.getFloat(Integer.toString(4, 36), -3.4028235E38f)) : null;
                boolean z5 = bundle.getBoolean(Integer.toString(8, 36), false);
                long j9 = bundle.getLong(Integer.toString(9, 36), 0L);
                long j10 = bundle.getLong(Integer.toString(10, 36), -9223372036854775807L);
                int i8 = bundle.getInt(Integer.toString(11, 36), 0);
                int i9 = bundle.getInt(Integer.toString(12, 36), 0);
                long j11 = bundle.getLong(Integer.toString(13, 36), 0L);
                b2 b2Var = new b2();
                b2Var.b(b2.s, x0Var, null, j6, j7, j8, z3, z4, u0Var2, j9, j10, i8, i9, j11);
                b2Var.f17103l = z5;
                return b2Var;
            default:
                Bundle bundle11 = bundle.getBundle(Integer.toString(0, 36));
                if (bundle11 == null) {
                    l1Var = null;
                } else {
                    f fVar2 = o0.H;
                    ArrayList parcelableArrayList = bundle11.getParcelableArrayList(Integer.toString(0, 36));
                    ImmutableList immutableListM = ImmutableList.m();
                    if (parcelableArrayList != null) {
                        immutableListM = com.google.android.exoplayer2.util.b.f(fVar2, parcelableArrayList);
                    }
                    l1Var = new l1(bundle11.getString(Integer.toString(1, 36), ""), (o0[]) immutableListM.toArray(new o0[0]));
                }
                l1Var.getClass();
                int[] intArray = bundle.getIntArray(Integer.toString(1, 36));
                int i10 = l1Var.f18629a;
                int[] iArr = new int[i10];
                if (intArray == null) {
                    intArray = iArr;
                }
                int i11 = bundle.getInt(Integer.toString(2, 36), -1);
                boolean[] booleanArray = bundle.getBooleanArray(Integer.toString(3, 36));
                boolean[] zArr = new boolean[i10];
                if (booleanArray == null) {
                    booleanArray = zArr;
                }
                return new d2(l1Var, intArray, i11, booleanArray);
        }
    }

    @Override // com.facebook.internal.g
    public void b(boolean z) {
        File[] fileArrListFiles;
        File[] fileArrListFiles2;
        switch (this.f13337a) {
            case 6:
                if (z) {
                    synchronized (com.facebook.internal.instrument.crashreport.a.b) {
                        try {
                            com.facebook.k kVar = com.facebook.k.f16347a;
                            if (com.facebook.w.c()) {
                                in.swiggy.android.discovery.sheets.a.H();
                            }
                            if (com.facebook.internal.instrument.crashreport.a.f16294c != null) {
                                LogInstrumentation.w("com.facebook.internal.instrument.crashreport.a", "Already enabled!");
                            } else {
                                com.facebook.internal.instrument.crashreport.a aVar = new com.facebook.internal.instrument.crashreport.a(Thread.getDefaultUncaughtExceptionHandler());
                                com.facebook.internal.instrument.crashreport.a.f16294c = aVar;
                                Thread.setDefaultUncaughtExceptionHandler(aVar);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (com.facebook.internal.l.b(FeatureManager$Feature.CrashShield)) {
                        com.payu.otpparser.d.f25148a = true;
                        if (com.facebook.w.c() && !com.facebook.internal.x.l0()) {
                            File fileB = coil3.svg.internal.a.B();
                            int i2 = 2;
                            if (fileB == null) {
                                fileArrListFiles = new File[0];
                            } else {
                                fileArrListFiles = fileB.listFiles(new com.facebook.internal.instrument.d(i2));
                                if (fileArrListFiles == null) {
                                    fileArrListFiles = new File[0];
                                }
                            }
                            ArrayList arrayList = new ArrayList();
                            for (File file : fileArrListFiles) {
                                com.facebook.internal.instrument.c cVarG = coil3.network.g.G(file);
                                if (cVarG.a()) {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("crash_shield", cVarG.toString());
                                        String str = com.facebook.p.f16375j;
                                        arrayList.add(com.moengage.pushbase.a.M(null, String.format("%s/instruments", Arrays.copyOf(new Object[]{com.facebook.k.b()}, 1)), jSONObject, new com.facebook.d(cVarG, i2)));
                                    } catch (JSONException unused) {
                                    }
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                com.facebook.r rVar = new com.facebook.r(arrayList);
                                String str2 = com.facebook.p.f16375j;
                                com.facebook.appevents.cloudbridge.c.O(rVar);
                                AsyncTaskInstrumentation.executeOnExecutor(new com.facebook.q(rVar), com.facebook.k.c(), new Void[0]);
                            }
                        }
                        com.facebook.internal.instrument.crashshield.a.b = true;
                    }
                    com.facebook.internal.l.b(FeatureManager$Feature.ThreadCheck);
                    return;
                }
                return;
            case 7:
                if (z) {
                    com.facebook.k kVar2 = com.facebook.k.f16347a;
                    if (!com.facebook.w.c() || com.facebook.internal.x.l0()) {
                        return;
                    }
                    File fileB2 = coil3.svg.internal.a.B();
                    int i3 = 3;
                    if (fileB2 == null) {
                        fileArrListFiles2 = new File[0];
                    } else {
                        fileArrListFiles2 = fileB2.listFiles(new com.facebook.internal.instrument.d(i3));
                        fileArrListFiles2.getClass();
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (File file2 : fileArrListFiles2) {
                        file2.getClass();
                        com.facebook.internal.instrument.errorreport.a aVar2 = new com.facebook.internal.instrument.errorreport.a();
                        String name = file2.getName();
                        name.getClass();
                        aVar2.f16298a = name;
                        JSONObject jSONObjectL = coil3.svg.internal.a.L(name);
                        if (jSONObjectL != null) {
                            aVar2.f16299c = Long.valueOf(jSONObjectL.optLong("timestamp", 0L));
                            aVar2.b = jSONObjectL.optString("error_message", null);
                        }
                        if (aVar2.b != null && aVar2.f16299c != null) {
                            arrayList2.add(aVar2);
                        }
                    }
                    e0.t(arrayList2, new androidx.camera.camera2.internal.d2(6));
                    JSONArray jSONArray = new JSONArray();
                    for (int i4 = 0; i4 < arrayList2.size() && i4 < 1000; i4++) {
                        jSONArray.put(arrayList2.get(i4));
                    }
                    coil3.svg.internal.a.N("error_reports", jSONArray, new com.facebook.d(arrayList2, i3));
                    return;
                }
                return;
            default:
                if (z) {
                    AtomicBoolean atomicBoolean = com.facebook.internal.instrument.anrreport.c.f16286a;
                    synchronized (com.facebook.internal.instrument.anrreport.c.class) {
                        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
                        if (set.contains(com.facebook.internal.instrument.anrreport.c.class)) {
                            return;
                        }
                        try {
                            if (com.facebook.internal.instrument.anrreport.c.f16286a.getAndSet(true)) {
                                return;
                            }
                            com.facebook.k kVar3 = com.facebook.k.f16347a;
                            if (com.facebook.w.c()) {
                                com.facebook.internal.instrument.anrreport.c.a();
                            }
                            int i5 = com.facebook.internal.instrument.anrreport.a.f16282a;
                            if (!set.contains(com.facebook.internal.instrument.anrreport.a.class)) {
                                try {
                                    com.facebook.internal.instrument.anrreport.a.b.scheduleWithFixedDelay(com.facebook.internal.instrument.anrreport.a.f16284d, 0L, 500L, TimeUnit.MILLISECONDS);
                                } catch (Throwable th2) {
                                    com.facebook.internal.instrument.crashshield.a.a(th2, com.facebook.internal.instrument.anrreport.a.class);
                                }
                            }
                            break;
                        } catch (Throwable th3) {
                            com.facebook.internal.instrument.crashshield.a.a(th3, com.facebook.internal.instrument.anrreport.c.class);
                        }
                        return;
                    }
                }
                return;
        }
    }

    @Override // com.google.android.exoplayer2.util.i
    public void f(Object obj, com.google.android.exoplayer2.util.g gVar) {
    }

    @Override // com.google.android.exoplayer2.util.h
    public void invoke(Object obj) {
        switch (this.f13337a) {
            case 10:
                ((m1) obj).onPlayerError(new ExoPlaybackException(2, new ExoTimeoutException("Player release timed out."), 1003));
                break;
            case 11:
                ((m1) obj).onAudioAttributesChanged(com.google.android.exoplayer2.audio.g.f16972g);
                break;
            case 12:
                ((m1) obj).onSeekProcessed();
                break;
            default:
                ((m1) obj).onRenderedFirstFrame();
                break;
        }
    }
}
