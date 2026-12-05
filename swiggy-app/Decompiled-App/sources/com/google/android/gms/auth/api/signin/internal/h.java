package com.google.android.gms.auth.api.signin.internal;

import android.content.ClipDescription;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.hardware.camera2.CameraCaptureSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.ViewStructure;
import android.view.Window;
import android.view.textclassifier.TextClassifier;
import androidx.appcompat.app.n0;
import androidx.appcompat.view.menu.y;
import androidx.appcompat.widget.x0;
import androidx.camera.camera2.internal.compat.quirk.SmallDisplaySizeQuirk;
import androidx.camera.core.impl.g1;
import androidx.camera.core.internal.compat.quirk.LargeJpegImageQuirk;
import androidx.compose.animation.core.c0;
import androidx.compose.animation.core.d2;
import androidx.compose.animation.core.p;
import androidx.compose.animation.u0;
import androidx.compose.foundation.gestures.v0;
import androidx.compose.foundation.lazy.layout.c1;
import androidx.compose.runtime.snapshots.q;
import androidx.compose.runtime.w2;
import androidx.compose.ui.layout.a1;
import androidx.compose.ui.node.i1;
import coil.decode.DataSource;
import coil.memory.MemoryCache$Key;
import coil.request.k;
import coil.request.s;
import coil.size.Scale;
import coil3.o;
import coil3.request.CachePolicy;
import coil3.size.Precision;
import coil3.t;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.authorization.api.AuthorizationListener;
import com.bureau.devicefingerprint.BureauAPI;
import com.bureau.devicefingerprint.models.EncryptedDeviceData;
import com.bureau.devicefingerprint.models.ErrorResponsePayloadCallback;
import com.bureau.devicefingerprint.models.PayLoadCallback;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.g0;
import com.google.android.exoplayer2.source.dash.DashManifestStaleException;
import com.google.android.exoplayer2.source.rtsp.n;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$CleartextNotPermittedException;
import com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException;
import com.google.android.exoplayer2.upstream.d0;
import com.google.android.exoplayer2.upstream.f0;
import com.google.android.exoplayer2.upstream.h0;
import com.google.android.exoplayer2.upstream.k0;
import com.google.android.exoplayer2.upstream.o0;
import com.google.android.exoplayer2.util.x;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.common.collect.m0;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.util.Constants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.discovery.viewmodels.l;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.collections.u;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import okio.e0;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public class h implements y, x0, g1, androidx.camera.core.impl.utils.futures.c, p, androidx.compose.foundation.gestures.snapping.b, AuthorizationListener, PayLoadCallback, d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h f20522c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20523a;
    public final Object b;

    public h(long[] jArr) {
        androidx.collection.d0 d0Var;
        this.f20523a = 14;
        if (jArr != null) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
            d0Var = new androidx.collection.d0(jArrCopyOf.length);
            int i2 = d0Var.b;
            if (i2 < 0) {
                kotlinx.io.a.i("");
                throw null;
            }
            if (jArrCopyOf.length != 0) {
                int length = jArrCopyOf.length + i2;
                long[] jArr2 = d0Var.f2114a;
                if (jArr2.length < length) {
                    d0Var.f2114a = Arrays.copyOf(jArr2, Math.max(length, (jArr2.length * 3) / 2));
                }
                long[] jArr3 = d0Var.f2114a;
                int i3 = d0Var.b;
                if (i2 != i3) {
                    u.d(jArrCopyOf.length + i2, i2, i3, jArr3, jArr3);
                }
                u.d(i2, 0, jArrCopyOf.length, jArrCopyOf, jArr3);
                d0Var.b += jArrCopyOf.length;
            }
        } else {
            d0Var = new androidx.collection.d0();
        }
        this.b = d0Var;
    }

    public static s W(coil.intercept.c cVar, k kVar, MemoryCache$Key memoryCache$Key, coil.memory.a aVar) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(kVar.f13351a.getResources(), aVar.f13292a);
        DataSource dataSource = DataSource.MEMORY_CACHE;
        Map map = aVar.b;
        Object obj = map.get("coil#disk_cache_key");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("coil#is_sampled");
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        boolean z = false;
        boolean zBooleanValue = bool == null ? false : bool.booleanValue();
        Bitmap.Config[] configArr = coil.util.h.f13422a;
        if ((cVar instanceof coil.intercept.c) && cVar.f13288g) {
            z = true;
        }
        return new s(bitmapDrawable, kVar, dataSource, memoryCache$Key, str, zBooleanValue, z);
    }

    public static synchronized h o0(Context context) {
        h hVar;
        Context applicationContext = context.getApplicationContext();
        synchronized (h.class) {
            hVar = f20522c;
            if (hVar == null) {
                hVar = new h(applicationContext);
                f20522c = hVar;
            }
        }
        return hVar;
        return hVar;
    }

    public void A(long j2) {
        ((androidx.collection.d0) this.b).a(j2);
    }

    public void B(String str, String str2) {
        m0 m0Var = (m0) this.b;
        String strA = n.a(str.trim());
        String strTrim = str2.trim();
        m0Var.getClass();
        com.google.android.play.core.appupdate.b.L(strA, strTrim);
        LinkedHashMap linkedHashMap = (LinkedHashMap) m0Var.b;
        Collection arrayList = (Collection) linkedHashMap.get(strA);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(strA, arrayList);
        }
        arrayList.add(strTrim);
    }

    public void C(List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str = (String) list.get(i2);
            int i3 = x.f19759a;
            String[] strArrSplit = str.split(":\\s?", 2);
            if (strArrSplit.length == 2) {
                B(strArrSplit[0], strArrSplit[1]);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:130:0x029f  */
    public void D(int i2, int i3, com.google.android.exoplayer2.extractor.k kVar) throws ParserException {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        long j2;
        int i10;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        int i14;
        com.google.android.exoplayer2.extractor.mkv.d dVar = (com.google.android.exoplayer2.extractor.mkv.d) this.b;
        com.google.android.exoplayer2.extractor.mkv.e eVar = dVar.b;
        SparseArray sparseArray = dVar.f17333c;
        com.bumptech.glide.util.a aVar = dVar.f17339i;
        com.bumptech.glide.util.a aVar2 = dVar.f17337g;
        int i15 = 1;
        int i16 = 0;
        if (i2 != 161 && i2 != 163) {
            if (i2 == 165) {
                if (dVar.G != 2) {
                    return;
                }
                com.google.android.exoplayer2.extractor.mkv.c cVar = (com.google.android.exoplayer2.extractor.mkv.c) sparseArray.get(dVar.M);
                int i17 = dVar.P;
                com.bumptech.glide.util.a aVar3 = dVar.n;
                if (i17 != 4 || !"V_VP9".equals(cVar.b)) {
                    kVar.w(i3);
                    return;
                } else {
                    aVar3.x(i3);
                    kVar.readFully(aVar3.f15602a, 0, i3);
                    return;
                }
            }
            if (i2 == 16877) {
                dVar.e(i2);
                com.google.android.exoplayer2.extractor.mkv.c cVar2 = dVar.u;
                int i18 = cVar2.f17325g;
                if (i18 != 1685485123 && i18 != 1685480259) {
                    kVar.w(i3);
                    return;
                }
                byte[] bArr = new byte[i3];
                cVar2.N = bArr;
                kVar.readFully(bArr, 0, i3);
                return;
            }
            if (i2 == 16981) {
                dVar.e(i2);
                byte[] bArr2 = new byte[i3];
                dVar.u.f17327i = bArr2;
                kVar.readFully(bArr2, 0, i3);
                return;
            }
            if (i2 == 18402) {
                byte[] bArr3 = new byte[i3];
                kVar.readFully(bArr3, 0, i3);
                dVar.e(i2);
                dVar.u.f17328j = new com.google.android.exoplayer2.extractor.u(1, bArr3, 0, 0);
                return;
            }
            if (i2 == 21419) {
                Arrays.fill(aVar.f15602a, (byte) 0);
                kVar.readFully(aVar.f15602a, 4 - i3, i3);
                aVar.A(0);
                dVar.w = (int) aVar.r();
                return;
            }
            if (i2 == 25506) {
                dVar.e(i2);
                byte[] bArr4 = new byte[i3];
                dVar.u.f17329k = bArr4;
                kVar.readFully(bArr4, 0, i3);
                return;
            }
            if (i2 != 30322) {
                StringBuilder sb = new StringBuilder(26);
                sb.append("Unexpected id: ");
                sb.append(i2);
                throw ParserException.a(sb.toString(), null);
            }
            dVar.e(i2);
            byte[] bArr5 = new byte[i3];
            dVar.u.v = bArr5;
            kVar.readFully(bArr5, 0, i3);
            return;
        }
        int i19 = 8;
        if (dVar.G == 0) {
            dVar.M = (int) eVar.b(kVar, false, true, 8);
            dVar.N = eVar.f17346c;
            dVar.I = -9223372036854775807L;
            dVar.G = 1;
            aVar2.x(0);
        }
        com.google.android.exoplayer2.extractor.mkv.c cVar3 = (com.google.android.exoplayer2.extractor.mkv.c) sparseArray.get(dVar.M);
        if (cVar3 == null) {
            kVar.w(i3 - dVar.N);
            dVar.G = 0;
            return;
        }
        cVar3.X.getClass();
        if (dVar.G == 1) {
            dVar.i(kVar, 3);
            int i20 = (aVar2.f15602a[2] & 6) >> 1;
            if (i20 == 0) {
                dVar.K = 1;
                int[] iArr2 = dVar.L;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length * 2, 1)];
                }
                dVar.L = iArr2;
                iArr2[0] = (i3 - dVar.N) - 3;
            } else {
                dVar.i(kVar, 4);
                int i21 = (aVar2.f15602a[3] & 255) + 1;
                dVar.K = i21;
                int[] iArr3 = dVar.L;
                if (iArr3 == null) {
                    iArr3 = new int[i21];
                    i4 = 4;
                } else {
                    i4 = 4;
                    if (iArr3.length < i21) {
                        iArr3 = new int[Math.max(iArr3.length * 2, i21)];
                    }
                }
                dVar.L = iArr3;
                if (i20 == 2) {
                    int i22 = (i3 - dVar.N) - 4;
                    int i23 = dVar.K;
                    Arrays.fill(iArr3, 0, i23, i22 / i23);
                } else {
                    if (i20 == 1) {
                        int i24 = 0;
                        int i25 = 0;
                        int i26 = i4;
                        while (true) {
                            i11 = dVar.K - 1;
                            iArr = dVar.L;
                            if (i24 >= i11) {
                                break;
                            }
                            iArr[i24] = 0;
                            while (true) {
                                i12 = i26 + 1;
                                dVar.i(kVar, i12);
                                int i27 = aVar2.f15602a[i26] & 255;
                                int[] iArr4 = dVar.L;
                                i13 = iArr4[i24] + i27;
                                iArr4[i24] = i13;
                                if (i27 != 255) {
                                    break;
                                } else {
                                    i26 = i12;
                                }
                            }
                            i25 += i13;
                            i24++;
                            i26 = i12;
                        }
                        iArr[i11] = ((i3 - dVar.N) - i26) - i25;
                    } else {
                        if (i20 != 3) {
                            StringBuilder sb2 = new StringBuilder(36);
                            sb2.append("Unexpected lacing value: ");
                            sb2.append(i20);
                            throw ParserException.a(sb2.toString(), null);
                        }
                        int i28 = 0;
                        int i29 = 0;
                        int i30 = i4;
                        while (true) {
                            int i31 = dVar.K - i15;
                            int[] iArr5 = dVar.L;
                            if (i28 >= i31) {
                                i5 = i15;
                                i6 = i16;
                                iArr5[i31] = ((i3 - dVar.N) - i30) - i29;
                                break;
                            }
                            iArr5[i28] = i16;
                            int i32 = i30 + 1;
                            dVar.i(kVar, i32);
                            if (aVar2.f15602a[i30] == 0) {
                                throw ParserException.a("No valid varint length mask found", null);
                            }
                            int i33 = i16;
                            while (true) {
                                if (i33 >= i19) {
                                    i7 = i19;
                                    i8 = i15;
                                    i9 = i16;
                                    j2 = 0;
                                    i10 = i32;
                                    break;
                                }
                                i7 = i19;
                                int i34 = i15 << (7 - i33);
                                i8 = i15;
                                if ((aVar2.f15602a[i30] & i34) != 0) {
                                    i10 = i32 + i33;
                                    dVar.i(kVar, i10);
                                    i9 = i16;
                                    j2 = (~i34) & aVar2.f15602a[i30] & 255;
                                    while (i32 < i10) {
                                        j2 = (j2 << i7) | ((long) (aVar2.f15602a[i32] & 255));
                                        i32++;
                                    }
                                    if (i28 <= 0) {
                                        break;
                                    }
                                    j2 -= (1 << ((i33 * 7) + 6)) - 1;
                                    break;
                                }
                                i33++;
                                i15 = i8;
                                i19 = i7;
                            }
                            if (j2 < -2147483648L || j2 > 2147483647L) {
                                throw ParserException.a("EBML lacing sample size out of range.", null);
                            }
                            int i35 = (int) j2;
                            int[] iArr6 = dVar.L;
                            if (i28 != 0) {
                                i35 += iArr6[i28 - 1];
                            }
                            iArr6[i28] = i35;
                            i29 += i35;
                            i28++;
                            i30 = i10;
                            i15 = i8;
                            i19 = i7;
                            i16 = i9;
                        }
                    }
                    byte[] bArr6 = aVar2.f15602a;
                    dVar.H = dVar.k((bArr6[i5] & 255) | (bArr6[i6] << 8)) + dVar.B;
                    if (cVar3.f17322d != 2 || (i2 == 163 && (aVar2.f15602a[2] & 128) == 128)) {
                        i14 = i5;
                    } else {
                        i14 = i6;
                    }
                    dVar.O = i14;
                    dVar.G = 2;
                    dVar.J = i6;
                }
            }
            i5 = 1;
            i6 = 0;
            byte[] bArr7 = aVar2.f15602a;
            dVar.H = dVar.k((bArr7[i5] & 255) | (bArr7[i6] << 8)) + dVar.B;
            if (cVar3.f17322d != 2) {
                i14 = i5;
            } else {
                i14 = i5;
            }
            dVar.O = i14;
            dVar.G = 2;
            dVar.J = i6;
        }
        if (i2 == 163) {
            while (true) {
                int i36 = dVar.J;
                if (i36 >= dVar.K) {
                    dVar.G = 0;
                    return;
                }
                dVar.g(cVar3, ((long) ((dVar.J * cVar3.f17323e) / 1000)) + dVar.H, dVar.O, dVar.l(kVar, cVar3, dVar.L[i36]), 0);
                dVar.J++;
            }
        } else {
            while (true) {
                int i37 = dVar.J;
                if (i37 >= dVar.K) {
                    return;
                }
                int[] iArr7 = dVar.L;
                iArr7[i37] = dVar.l(kVar, cVar3, iArr7[i37]);
                dVar.J++;
            }
        }
    }

    public int E() {
        return super/*android.widget.TextView*/.getAutoSizeMaxTextSize();
    }

    public int F() {
        return super/*android.widget.TextView*/.getAutoSizeMinTextSize();
    }

    public int G() {
        return super/*android.widget.TextView*/.getAutoSizeStepGranularity();
    }

    public int[] H() {
        return super/*android.widget.TextView*/.getAutoSizeTextAvailableSizes();
    }

    public int I() {
        return super/*android.widget.TextView*/.getAutoSizeTextType();
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0102 A[PHI: r16 r17
  0x0102: PHI (r16v1 coil.memory.a) = (r16v0 coil.memory.a), (r16v0 coil.memory.a), (r16v2 coil.memory.a) binds: [B:66:0x00ff, B:61:0x00f3, B:54:0x00e0] A[DONT_GENERATE, DONT_INLINE]
  0x0102: PHI (r17v2 coil.memory.a) = (r17v1 coil.memory.a), (r17v1 coil.memory.a), (r17v3 coil.memory.a) binds: [B:66:0x00ff, B:61:0x00f3, B:54:0x00e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x0110 A[PHI: r16 r17
  0x0110: PHI (r16v3 coil.memory.a) = (r16v1 coil.memory.a), (r16v1 coil.memory.a), (r16v5 coil.memory.a) binds: [B:75:0x010e, B:71:0x0107, B:30:0x0071] A[DONT_GENERATE, DONT_INLINE]
  0x0110: PHI (r17v5 coil.memory.a) = (r17v2 coil.memory.a), (r17v2 coil.memory.a), (r17v7 coil.memory.a) binds: [B:75:0x010e, B:71:0x0107, B:30:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:79:0x0115 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    public coil.memory.a J(k kVar, MemoryCache$Key memoryCache$Key, coil.size.f fVar, Scale scale) {
        coil.memory.a aVarY;
        coil.memory.a aVar;
        boolean zEquals;
        if (kVar.q.getReadEnabled()) {
            coil.memory.b bVar = (coil.memory.b) ((coil.g) this.b).f13212g.getF87262a();
            if (bVar == null) {
                aVarY = null;
            } else {
                aVarY = bVar.f13293a.y(memoryCache$Key);
                if (aVarY == null) {
                    aVarY = bVar.b.c(memoryCache$Key);
                }
            }
            if (aVarY != null) {
                Bitmap bitmap = aVarY.f13292a;
                Bitmap.Config config = bitmap.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                if (io.ktor.client.plugins.api.c.T(kVar, config)) {
                    Object obj = aVarY.b.get("coil#is_sampled");
                    Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                    boolean zBooleanValue = bool == null ? false : bool.booleanValue();
                    if (Intrinsics.e(fVar, coil.size.f.f13399c)) {
                        aVarY = aVarY;
                        aVar = null;
                        if (zBooleanValue) {
                            zEquals = false;
                        } else {
                            zEquals = true;
                        }
                    } else {
                        String str = (String) memoryCache$Key.b.get("coil#transformation_size");
                        if (str != null) {
                            zEquals = str.equals(fVar.toString());
                        } else {
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            l lVar = fVar.f13400a;
                            int i2 = lVar instanceof coil.size.a ? ((coil.size.a) lVar).f13397c : Integer.MAX_VALUE;
                            l lVar2 = fVar.b;
                            int i3 = lVar2 instanceof coil.size.a ? ((coil.size.a) lVar2).f13397c : Integer.MAX_VALUE;
                            double dS = in.swiggy.android.discovery.b.s(width, height, i2, i3, scale);
                            boolean zA = coil.util.e.a(kVar);
                            if (zA) {
                                double d2 = dS > 1.0d ? 1.0d : dS;
                                aVarY = aVarY;
                                aVar = null;
                                if (Math.abs(((double) i2) - (((double) width) * d2)) > 1.0d && Math.abs(((double) i3) - (d2 * ((double) height))) > 1.0d) {
                                    if ((dS == 1.0d && !zA) || (dS > 1.0d && zBooleanValue)) {
                                        zEquals = false;
                                    }
                                }
                            } else {
                                aVarY = aVarY;
                                aVar = null;
                                if ((i2 != Integer.MIN_VALUE && i2 != Integer.MAX_VALUE && Math.abs(i2 - width) > 1) || (i3 != Integer.MIN_VALUE && i3 != Integer.MAX_VALUE && Math.abs(i3 - height) > 1)) {
                                    if (dS == 1.0d) {
                                        zEquals = false;
                                    } else {
                                        zEquals = false;
                                    }
                                }
                            }
                            zEquals = true;
                        }
                    }
                    if (zEquals) {
                        return aVarY;
                    }
                    return aVar;
                }
                zEquals = false;
                aVar = null;
                if (zEquals) {
                    return aVarY;
                }
                return aVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0166  */
    /* JADX WARN: Code duplicated, block: B:101:0x016b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0176  */
    /* JADX WARN: Code duplicated, block: B:105:0x017b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0182  */
    /* JADX WARN: Code duplicated, block: B:109:0x0187  */
    /* JADX WARN: Code duplicated, block: B:114:0x019a  */
    /* JADX WARN: Code duplicated, block: B:117:0x01a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:122:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:124:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:126:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:128:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:132:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:134:0x01df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:138:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f6 A[PHI: r2
  0x00f6: PHI (r2v10 coil3.memory.b) = (r2v4 coil3.memory.b), (r2v4 coil3.memory.b), (r2v11 coil3.memory.b) binds: [B:141:0x01ec, B:136:0x01e3, B:70:0x00f5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:74:0x0105  */
    /* JADX WARN: Code duplicated, block: B:77:0x0113  */
    /* JADX WARN: Code duplicated, block: B:79:0x011f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0122  */
    /* JADX WARN: Code duplicated, block: B:82:0x0125  */
    /* JADX WARN: Code duplicated, block: B:83:0x012a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0146  */
    /* JADX WARN: Code duplicated, block: B:93:0x014f  */
    /* JADX WARN: Code duplicated, block: B:96:0x015a  */
    /* JADX WARN: Code duplicated, block: B:97:0x015f  */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x010d, code lost:
    
        if (r1.equals(r20.toString()) != false) goto L76;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public coil3.memory.b K(coil3.request.f fVar, coil3.memory.a aVar, coil3.size.f fVar2, coil3.size.Scale scale) {
        coil3.memory.b bVar;
        String str;
        Object obj;
        Boolean bool;
        boolean zBooleanValue;
        int width;
        int height;
        coil3.size.f fVar3;
        coil3.size.c cVar;
        int i2;
        coil3.size.c cVar2;
        int i3;
        int iMin;
        coil3.size.c cVar3;
        int i4;
        coil3.size.c cVar4;
        int i5;
        int iMin2;
        double d2;
        coil3.memory.b bVar2;
        double d3;
        coil3.size.Scale scale2;
        int i6;
        int iAbs;
        boolean z;
        int i7;
        boolean z2;
        coil3.memory.b bVar3;
        CachePolicy cachePolicy = fVar.f13815j;
        Precision precision = fVar.r;
        if (cachePolicy.getReadEnabled()) {
            coil3.memory.d dVarC = ((o) this.b).c();
            if (dVarC != null) {
                synchronized (dVarC.f13686c) {
                    try {
                        coil3.memory.e eVar = (coil3.memory.e) ((LinkedHashMap) ((d2) dVarC.f13685a.f1918c).f2506c).get(aVar);
                        bVar = eVar != null ? new coil3.memory.b(eVar.f13687a, eVar.b) : null;
                        if (bVar == null) {
                            coil.memory.f fVar4 = dVarC.b;
                            ArrayList arrayList = (ArrayList) fVar4.f13300a.get(aVar);
                            if (arrayList == null) {
                                bVar = null;
                            } else {
                                int size = arrayList.size();
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= size) {
                                        bVar3 = null;
                                        break;
                                    }
                                    coil3.memory.f fVar5 = (coil3.memory.f) arrayList.get(i8);
                                    coil3.j jVar = (coil3.j) fVar5.f13689a.get();
                                    bVar3 = jVar != null ? new coil3.memory.b(jVar, fVar5.b) : null;
                                    if (bVar3 != null) {
                                        break;
                                    }
                                    i8++;
                                }
                                fVar4.b();
                                bVar = bVar3;
                            }
                        }
                        if (bVar != null && !bVar.f13683a.b()) {
                            synchronized (dVarC.f13686c) {
                                d2 d2Var = (d2) dVarC.f13685a.f1918c;
                                Object objRemove = ((LinkedHashMap) d2Var.f2506c).remove(aVar);
                                if (objRemove != null) {
                                    d2Var.b = d2Var.i() - d2Var.l(aVar, objRemove);
                                    d2Var.h(aVar, objRemove, null);
                                }
                                if (objRemove != null) {
                                }
                                if (dVarC.b.f13300a.remove(aVar) != null) {
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                bVar = null;
            }
            if (bVar != null) {
                coil3.j jVar2 = bVar.f13683a;
                coil3.a aVar2 = jVar2 instanceof coil3.a ? (coil3.a) jVar2 : null;
                if (aVar2 != null) {
                    Bitmap.Config config = aVar2.f13451a.getConfig();
                    if (config == null) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    if (androidx.appcompat.app.d0.y(config) && !((Boolean) in.swiggy.android.feature.home.bookinghud.f.u(fVar, coil3.request.h.f13826f)).booleanValue()) {
                        bVar2 = null;
                        z2 = false;
                    } else {
                        str = (String) aVar.b.get("coil#size");
                        if (str != null) {
                            obj = bVar.b.get("coil#is_sampled");
                            if (obj instanceof Boolean) {
                                bool = (Boolean) obj;
                            } else {
                                bool = null;
                            }
                            if (bool != null) {
                                zBooleanValue = bool.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            if (!zBooleanValue || (!Intrinsics.e(fVar2, coil3.size.f.f13848c) && precision != Precision.INEXACT)) {
                                width = jVar2.getWidth();
                                height = jVar2.getHeight();
                                if (jVar2 instanceof coil3.a) {
                                    fVar3 = (coil3.size.f) in.swiggy.android.feature.home.bookinghud.f.u(fVar, coil3.request.g.b);
                                } else {
                                    fVar3 = coil3.size.f.f13848c;
                                }
                                cVar = fVar2.f13849a;
                                if (cVar instanceof coil3.size.a) {
                                    i2 = ((coil3.size.a) cVar).f13846a;
                                } else {
                                    i2 = Integer.MAX_VALUE;
                                }
                                cVar2 = fVar3.f13849a;
                                if (cVar2 instanceof coil3.size.a) {
                                    i3 = ((coil3.size.a) cVar2).f13846a;
                                } else {
                                    i3 = Integer.MAX_VALUE;
                                }
                                iMin = Math.min(i2, i3);
                                cVar3 = fVar2.b;
                                if (cVar3 instanceof coil3.size.a) {
                                    i4 = ((coil3.size.a) cVar3).f13846a;
                                } else {
                                    i4 = Integer.MAX_VALUE;
                                }
                                cVar4 = fVar3.b;
                                if (cVar4 instanceof coil3.size.a) {
                                    i5 = ((coil3.size.a) cVar4).f13846a;
                                } else {
                                    i5 = Integer.MAX_VALUE;
                                }
                                iMin2 = Math.min(i4, i5);
                                d2 = ((double) iMin) / ((double) width);
                                bVar2 = null;
                                d3 = ((double) iMin2) / ((double) height);
                                if (iMin != Integer.MAX_VALUE || iMin2 == Integer.MAX_VALUE) {
                                    scale2 = coil3.size.Scale.FIT;
                                } else {
                                    scale2 = scale;
                                }
                                i6 = coil3.memory.c.f13684a[scale2.ordinal()];
                                if (i6 != 1) {
                                    if (i6 == 2) {
                                        androidx.work.impl.model.p.j();
                                        return null;
                                    }
                                    if (d2 < d3) {
                                        iAbs = Math.abs(iMin - width);
                                    } else {
                                        iAbs = Math.abs(iMin2 - height);
                                        d2 = d3;
                                    }
                                } else if (d2 > d3) {
                                    iAbs = Math.abs(iMin - width);
                                } else {
                                    iAbs = Math.abs(iMin2 - height);
                                    d2 = d3;
                                }
                                z = true;
                                if (iAbs > 1) {
                                    i7 = coil3.memory.c.b[precision.ordinal()];
                                    if (i7 != 1) {
                                        if (i7 == 2) {
                                            androidx.work.impl.model.p.j();
                                            return null;
                                        }
                                        if (d2 <= 1.0d) {
                                            z2 = false;
                                        }
                                    } else if (d2 == 1.0d) {
                                        z2 = false;
                                    }
                                }
                            }
                            z2 = z;
                        }
                        bVar2 = null;
                        z = true;
                        z2 = z;
                    }
                } else {
                    str = (String) aVar.b.get("coil#size");
                    if (str != null) {
                        obj = bVar.b.get("coil#is_sampled");
                        if (obj instanceof Boolean) {
                            bool = (Boolean) obj;
                        } else {
                            bool = null;
                        }
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        if (!zBooleanValue) {
                        }
                        width = jVar2.getWidth();
                        height = jVar2.getHeight();
                        if (jVar2 instanceof coil3.a) {
                            fVar3 = (coil3.size.f) in.swiggy.android.feature.home.bookinghud.f.u(fVar, coil3.request.g.b);
                        } else {
                            fVar3 = coil3.size.f.f13848c;
                        }
                        cVar = fVar2.f13849a;
                        if (cVar instanceof coil3.size.a) {
                            i2 = ((coil3.size.a) cVar).f13846a;
                        } else {
                            i2 = Integer.MAX_VALUE;
                        }
                        cVar2 = fVar3.f13849a;
                        if (cVar2 instanceof coil3.size.a) {
                            i3 = ((coil3.size.a) cVar2).f13846a;
                        } else {
                            i3 = Integer.MAX_VALUE;
                        }
                        iMin = Math.min(i2, i3);
                        cVar3 = fVar2.b;
                        if (cVar3 instanceof coil3.size.a) {
                            i4 = ((coil3.size.a) cVar3).f13846a;
                        } else {
                            i4 = Integer.MAX_VALUE;
                        }
                        cVar4 = fVar3.b;
                        if (cVar4 instanceof coil3.size.a) {
                            i5 = ((coil3.size.a) cVar4).f13846a;
                        } else {
                            i5 = Integer.MAX_VALUE;
                        }
                        iMin2 = Math.min(i4, i5);
                        d2 = ((double) iMin) / ((double) width);
                        bVar2 = null;
                        d3 = ((double) iMin2) / ((double) height);
                        if (iMin != Integer.MAX_VALUE) {
                            scale2 = coil3.size.Scale.FIT;
                        } else {
                            scale2 = coil3.size.Scale.FIT;
                        }
                        i6 = coil3.memory.c.f13684a[scale2.ordinal()];
                        if (i6 != 1) {
                            if (i6 == 2) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            if (d2 < d3) {
                                iAbs = Math.abs(iMin - width);
                            } else {
                                iAbs = Math.abs(iMin2 - height);
                                d2 = d3;
                            }
                        } else if (d2 > d3) {
                            iAbs = Math.abs(iMin - width);
                        } else {
                            iAbs = Math.abs(iMin2 - height);
                            d2 = d3;
                        }
                        z = true;
                        if (iAbs > 1) {
                            i7 = coil3.memory.c.b[precision.ordinal()];
                            if (i7 != 1) {
                                if (i7 == 2) {
                                    androidx.work.impl.model.p.j();
                                    return null;
                                }
                                if (d2 <= 1.0d) {
                                    z2 = false;
                                }
                            } else if (d2 == 1.0d) {
                                z2 = false;
                            }
                        }
                        z2 = z;
                    }
                    bVar2 = null;
                    z = true;
                    z2 = z;
                }
                return z2 ? bVar : bVar2;
            }
        }
        return null;
    }

    public Bundle L() {
        return ((ViewStructure) this.b).getExtras();
    }

    public File M() {
        return ((File[]) this.b)[0];
    }

    public short N(int i2) {
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (byteBuffer.remaining() - i2 >= 2) {
            return byteBuffer.getShort(i2);
        }
        return (short) -1;
    }

    public int O(int i2) {
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (byteBuffer.remaining() - i2 >= 4) {
            return byteBuffer.getInt(i2);
        }
        return -1;
    }

    public TextClassifier P() {
        return super/*android.widget.TextView*/.getTextClassifier();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0070 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    public int Q(byte[] bArr) {
        int i2;
        byte b;
        if (((LargeJpegImageQuirk) this.b) == null || !(("Samsung".equalsIgnoreCase(Build.BRAND) && LargeJpegImageQuirk.f1654a.contains(Build.MODEL.toUpperCase(Locale.US))) || LargeJpegImageQuirk.b() || bArr.length > 10000000)) {
            return bArr.length;
        }
        int i3 = 2;
        while (i3 + 4 <= bArr.length && (b = bArr[i3]) == -1) {
            int i4 = i3 + 2;
            int i5 = ((bArr[i4] & 255) << 8) | (bArr[i3 + 3] & 255);
            if (b == -1 && bArr[i3 + 1] == -38) {
                while (true) {
                    i2 = i4 + 2;
                    if (i2 > bArr.length) {
                        break;
                    }
                    if (bArr[i4] != -1 || bArr[i4 + 1] != -39) {
                        i4++;
                    }
                    if (i2 != -1) {
                        return i2;
                    }
                    return bArr.length;
                }
            }
            i3 += i5 + 2;
        }
        i2 = -1;
        if (i2 != -1) {
            return i2;
        }
        return bArr.length;
    }

    public void R(int i2, long j2) throws ParserException {
        com.google.android.exoplayer2.extractor.mkv.d dVar = (com.google.android.exoplayer2.extractor.mkv.d) this.b;
        if (i2 == 20529) {
            if (j2 == 0) {
                return;
            }
            StringBuilder sb = new StringBuilder(55);
            sb.append("ContentEncodingOrder ");
            sb.append(j2);
            sb.append(" not supported");
            throw ParserException.a(sb.toString(), null);
        }
        if (i2 == 20530) {
            if (j2 == 1) {
                return;
            }
            StringBuilder sb2 = new StringBuilder(55);
            sb2.append("ContentEncodingScope ");
            sb2.append(j2);
            sb2.append(" not supported");
            throw ParserException.a(sb2.toString(), null);
        }
        int i3 = 3;
        switch (i2) {
            case 131:
                dVar.e(i2);
                dVar.u.f17322d = (int) j2;
                return;
            case 136:
                dVar.e(i2);
                dVar.u.V = j2 == 1;
                return;
            case 155:
                dVar.I = dVar.k(j2);
                return;
            case 159:
                dVar.e(i2);
                dVar.u.O = (int) j2;
                return;
            case 176:
                dVar.e(i2);
                dVar.u.f17331m = (int) j2;
                return;
            case 179:
                dVar.b(i2);
                dVar.C.a(dVar.k(j2));
                return;
            case 186:
                dVar.e(i2);
                dVar.u.n = (int) j2;
                return;
            case 215:
                dVar.e(i2);
                dVar.u.f17321c = (int) j2;
                return;
            case 231:
                dVar.B = dVar.k(j2);
                return;
            case 238:
                dVar.P = (int) j2;
                return;
            case 241:
                if (dVar.E) {
                    return;
                }
                dVar.b(i2);
                dVar.D.a(j2);
                dVar.E = true;
                return;
            case 251:
                dVar.Q = true;
                return;
            case 16871:
                dVar.e(i2);
                dVar.u.f17325g = (int) j2;
                return;
            case 16980:
                if (j2 == 3) {
                    return;
                }
                StringBuilder sb3 = new StringBuilder(50);
                sb3.append("ContentCompAlgo ");
                sb3.append(j2);
                sb3.append(" not supported");
                throw ParserException.a(sb3.toString(), null);
            case 17029:
                if (j2 < 1 || j2 > 2) {
                    StringBuilder sb4 = new StringBuilder(53);
                    sb4.append("DocTypeReadVersion ");
                    sb4.append(j2);
                    sb4.append(" not supported");
                    throw ParserException.a(sb4.toString(), null);
                }
                return;
            case 17143:
                if (j2 == 1) {
                    return;
                }
                StringBuilder sb5 = new StringBuilder(50);
                sb5.append("EBMLReadVersion ");
                sb5.append(j2);
                sb5.append(" not supported");
                throw ParserException.a(sb5.toString(), null);
            case 18401:
                if (j2 == 5) {
                    return;
                }
                StringBuilder sb6 = new StringBuilder(49);
                sb6.append("ContentEncAlgo ");
                sb6.append(j2);
                sb6.append(" not supported");
                throw ParserException.a(sb6.toString(), null);
            case 18408:
                if (j2 == 1) {
                    return;
                }
                StringBuilder sb7 = new StringBuilder(56);
                sb7.append("AESSettingsCipherMode ");
                sb7.append(j2);
                sb7.append(" not supported");
                throw ParserException.a(sb7.toString(), null);
            case 21420:
                dVar.x = j2 + dVar.q;
                return;
            case 21432:
                int i4 = (int) j2;
                dVar.e(i2);
                if (i4 == 0) {
                    dVar.u.w = 0;
                    return;
                }
                if (i4 == 1) {
                    dVar.u.w = 2;
                    return;
                } else if (i4 == 3) {
                    dVar.u.w = 1;
                    return;
                } else {
                    if (i4 != 15) {
                        return;
                    }
                    dVar.u.w = 3;
                    return;
                }
            case 21680:
                dVar.e(i2);
                dVar.u.o = (int) j2;
                return;
            case 21682:
                dVar.e(i2);
                dVar.u.q = (int) j2;
                return;
            case 21690:
                dVar.e(i2);
                dVar.u.p = (int) j2;
                return;
            case 21930:
                dVar.e(i2);
                dVar.u.U = j2 == 1;
                return;
            case 21998:
                dVar.e(i2);
                dVar.u.f17324f = (int) j2;
                return;
            case 22186:
                dVar.e(i2);
                dVar.u.R = j2;
                return;
            case 22203:
                dVar.e(i2);
                dVar.u.S = j2;
                return;
            case 25188:
                dVar.e(i2);
                dVar.u.P = (int) j2;
                return;
            case 30321:
                dVar.e(i2);
                int i5 = (int) j2;
                if (i5 == 0) {
                    dVar.u.r = 0;
                    return;
                }
                if (i5 == 1) {
                    dVar.u.r = 1;
                    return;
                } else if (i5 == 2) {
                    dVar.u.r = 2;
                    return;
                } else {
                    if (i5 != 3) {
                        return;
                    }
                    dVar.u.r = 3;
                    return;
                }
            case 2352003:
                dVar.e(i2);
                dVar.u.f17323e = (int) j2;
                return;
            case 2807729:
                dVar.r = j2;
                return;
            default:
                switch (i2) {
                    case 21945:
                        dVar.e(i2);
                        int i6 = (int) j2;
                        if (i6 == 1) {
                            dVar.u.A = 2;
                            return;
                        } else {
                            if (i6 != 2) {
                                return;
                            }
                            dVar.u.A = 1;
                            return;
                        }
                    case 21946:
                        dVar.e(i2);
                        int i7 = (int) j2;
                        if (i7 != 1) {
                            if (i7 == 16) {
                                i3 = 6;
                            } else if (i7 == 18) {
                                i3 = 7;
                            } else if (i7 != 6 && i7 != 7) {
                                i3 = -1;
                            }
                        }
                        if (i3 != -1) {
                            dVar.u.z = i3;
                            return;
                        }
                        return;
                    case 21947:
                        dVar.e(i2);
                        dVar.u.x = true;
                        int iA = com.google.android.exoplayer2.video.b.a((int) j2);
                        if (iA != -1) {
                            dVar.u.y = iA;
                            return;
                        }
                        return;
                    case 21948:
                        dVar.e(i2);
                        dVar.u.B = (int) j2;
                        return;
                    case 21949:
                        dVar.e(i2);
                        dVar.u.C = (int) j2;
                        return;
                    default:
                        return;
                }
        }
    }

    public int S() {
        return ((ByteBuffer) this.b).remaining();
    }

    public a1 T(androidx.compose.ui.layout.e eVar, i1 i1Var, long j2) {
        return ((u0) ((androidx.compose.ui.layout.f) this.b)).a1(eVar, i1Var, j2);
    }

    public MemoryCache$Key U(k kVar, Object obj, coil.request.n nVar, coil.c cVar) {
        String string;
        Map mapC;
        MemoryCache$Key memoryCache$Key = kVar.f13354e;
        List list = kVar.f13358i;
        if (memoryCache$Key != null) {
            return memoryCache$Key;
        }
        List list2 = ((coil.g) this.b).f13214i.f12983c;
        int size = list2.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                int i3 = i2 + 1;
                Pair pair = (Pair) list2.get(i2);
                coil.key.a aVar = (coil.key.a) pair.f87263a;
                if (((Class) pair.b).isAssignableFrom(obj.getClass())) {
                    switch (aVar.f13289a) {
                        case 0:
                            File file = (File) obj;
                            StringBuilder sb = new StringBuilder();
                            sb.append((Object) file.getPath());
                            sb.append(':');
                            sb.append(file.lastModified());
                            string = sb.toString();
                            break;
                        default:
                            Uri uri = (Uri) obj;
                            if (Intrinsics.e(uri.getScheme(), "android.resource")) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(uri);
                                sb2.append('-');
                                Configuration configuration = nVar.f13364a.getResources().getConfiguration();
                                Bitmap.Config[] configArr = coil.util.h.f13422a;
                                sb2.append(configuration.uiMode & 48);
                                string = sb2.toString();
                            } else {
                                string = uri.toString();
                            }
                            break;
                    }
                    if (string == null) {
                    }
                }
                i2 = i3;
            } else {
                string = null;
            }
        }
        if (string == null) {
            return null;
        }
        Map map = kVar.A.f13378a;
        if (map.isEmpty()) {
            mapC = p0.c();
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                String str = ((coil.request.p) entry.getValue()).b;
                if (str != null) {
                    linkedHashMap.put(entry.getKey(), str);
                }
            }
            mapC = linkedHashMap;
        }
        if (list.isEmpty() && mapC.isEmpty()) {
            return new MemoryCache$Key(string);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(mapC);
        if (!list.isEmpty()) {
            int size2 = list.size();
            for (int i4 = 0; i4 < size2; i4++) {
                linkedHashMap2.put(Intrinsics.i(Integer.valueOf(i4), "coil#transformation_"), ((coil.transform.a) list.get(i4)).f13408e);
            }
            linkedHashMap2.put("coil#transformation_size", nVar.f13365c.toString());
        }
        return new MemoryCache$Key(string, linkedHashMap2);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a8  */
    public coil3.memory.a V(coil3.request.f fVar, Object obj, coil3.request.l lVar, coil3.f fVar2) {
        String str;
        String strB;
        CachePolicy cachePolicy = fVar.f13815j;
        Map map = fVar.f13809d;
        if (cachePolicy != CachePolicy.DISABLED) {
            List list = ((o) this.b).f13768c.f13522c;
            int size = list.size();
            int i2 = 0;
            while (true) {
                if (i2 < size) {
                    Pair pair = (Pair) list.get(i2);
                    coil3.key.a aVar = (coil3.key.a) pair.f87263a;
                    if (((kotlin.jvm.internal.f) ((kotlin.reflect.c) pair.b)).g(obj)) {
                        aVar.getClass();
                        switch (aVar.f13676a) {
                            case 0:
                                t tVar = (t) obj;
                                if (!Intrinsics.e(tVar.f13871c, "android.resource")) {
                                    str = null;
                                } else {
                                    Configuration configuration = lVar.f13830a.getResources().getConfiguration();
                                    Bitmap.Config[] configArr = coil3.util.l.f13891a;
                                    str = tVar + ":" + (configuration.uiMode & 48);
                                }
                                break;
                            case 1:
                                t tVar2 = (t) obj;
                                String str2 = tVar2.f13871c;
                                if (!(str2 == null || str2.equals("file")) || tVar2.f13873e == null) {
                                    str = null;
                                } else {
                                    Bitmap.Config[] configArr2 = coil3.util.l.f13891a;
                                    if ((Intrinsics.e(tVar2.f13871c, "file") && Intrinsics.e(CollectionsKt.firstOrNull(coil3.l.c(tVar2)), "android_asset")) || !((Boolean) in.swiggy.android.feature.home.bookinghud.f.v(lVar, coil3.request.g.f13820c)).booleanValue() || (strB = coil3.l.b(tVar2)) == null) {
                                        str = null;
                                    } else {
                                        okio.o oVar = lVar.f13834f;
                                        String str3 = e0.b;
                                        str = tVar2 + "-" + oVar.metadata(in.swiggy.dls.componentkit.view.recycler.c.f(strB, false)).f88887f;
                                    }
                                }
                                break;
                            default:
                                str = ((t) obj).f13870a;
                                break;
                        }
                        if (str != null) {
                        }
                    }
                    i2++;
                } else {
                    str = null;
                }
            }
            if (str != null) {
                if (((List) in.swiggy.android.feature.home.bookinghud.f.u(fVar, coil3.request.g.f13819a)).isEmpty()) {
                    return new coil3.memory.a(str, map);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                linkedHashMap.put("coil#size", lVar.b.toString());
                return new coil3.memory.a(str, linkedHashMap);
            }
        }
        return null;
    }

    public void X(Exception exc) {
        com.google.android.exoplayer2.util.b.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = ((g0) this.b).n2;
        Handler handler = (Handler) jVar.b;
        if (handler != null) {
            handler.post(new com.google.android.exoplayer2.audio.n(jVar, exc, 1));
        }
    }

    public void Z(float f2, float f3, float f4) {
        com.github.chrisbanes.photoview.n nVar = (com.github.chrisbanes.photoview.n) this.b;
        if (nVar.d() < nVar.f16505e || f2 < 1.0f) {
            nVar.f16513m.postScale(f2, f2, f3, f4);
            nVar.a();
        }
    }

    public void a0(ByteOrder byteOrder) {
        ((ByteBuffer) this.b).order(byteOrder);
    }

    @Override // androidx.appcompat.view.menu.y
    public void b(androidx.appcompat.view.menu.n nVar, boolean z) {
        ((n0) this.b).s(nVar);
    }

    public ArrayList b0(int i2, androidx.compose.foundation.lazy.grid.e eVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = eVar == null ? null : new ArrayList();
        androidx.compose.foundation.lazy.grid.y yVar = (androidx.compose.foundation.lazy.grid.y) this.b;
        androidx.compose.runtime.snapshots.f fVarD = q.d();
        Function1 function1E = fVarD != null ? fVarD.e() : null;
        androidx.compose.runtime.snapshots.f fVarG = q.g(fVarD);
        try {
            androidx.compose.foundation.lazy.grid.p pVar = yVar.b ? yVar.f3881c : (androidx.compose.foundation.lazy.grid.p) ((w2) yVar.f3883e).getValue();
            if (pVar != null) {
                Ref$IntRef ref$IntRef = new Ref$IntRef();
                ref$IntRef.f87427a = 1;
                List list = (List) pVar.f3847k.invoke(Integer.valueOf(i2));
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Pair pair = (Pair) list.get(i3);
                    c1 c1Var = yVar.o;
                    int iIntValue = ((Number) pair.f87263a).intValue();
                    long j2 = ((androidx.compose.ui.unit.b) pair.b).f8722a;
                    androidx.work.impl.model.e eVar2 = androidx.compose.foundation.lazy.grid.y.w;
                    arrayList.add(c1Var.a(iIntValue, j2, false, new androidx.activity.compose.c(arrayList2, ref$IntRef, list, eVar, i2, pVar)));
                }
            }
            return arrayList;
        } finally {
            q.j(fVarD, fVarG, function1E);
        }
    }

    public void c0(int i2, int i3, int i4, int i5) {
        super/*android.widget.TextView*/.setAutoSizeTextTypeUniformWithConfiguration(i2, i3, i4, i5);
    }

    public void d0(int[] iArr, int i2) {
        super/*android.widget.TextView*/.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i2);
    }

    public void e0(int i2) {
        super/*android.widget.TextView*/.setAutoSizeTextTypeWithDefaults(i2);
    }

    public void f0(String str) {
        ((ViewStructure) this.b).setClassName(str);
    }

    public void g0(String str) {
        ((ViewStructure) this.b).setContentDescription(str);
    }

    @Override // androidx.compose.animation.core.p
    public c0 get(int i2) {
        return ((androidx.compose.animation.core.d0[]) this.b)[i2];
    }

    public void h0(int i2, int i3, int i4, int i5) {
        ((ViewStructure) this.b).setDimens(i2, i3, 0, 0, i4, i5);
    }

    public void i0(int i2, String str) {
        ((ViewStructure) this.b).setId(i2, null, null, str);
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public void j(f0 f0Var, long j2, long j3, boolean z) {
        ((com.google.android.exoplayer2.source.dash.f) this.b).x((k0) f0Var, j3);
    }

    public void j0(CharSequence charSequence) {
        ((ViewStructure) this.b).setText(charSequence);
    }

    @Override // androidx.camera.core.impl.g1
    public androidx.camera.core.impl.e0 k() {
        return (androidx.camera.core.impl.e0) this.b;
    }

    public void k0(TextClassifier textClassifier) {
        super/*android.widget.TextView*/.setTextClassifier(textClassifier);
    }

    public void l0(float f2) {
        ((ViewStructure) this.b).setTextStyle(f2, 0, 0, 0);
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public void m(f0 f0Var, long j2, long j3) {
        k0 k0Var = (k0) f0Var;
        com.google.android.exoplayer2.source.dash.f fVar = (com.google.android.exoplayer2.source.dash.f) this.b;
        long j4 = k0Var.f19592a;
        o0 o0Var = k0Var.f19594d;
        com.google.android.exoplayer2.source.u uVar = new com.google.android.exoplayer2.source.u(o0Var.f19637c, o0Var.f19638d, j3);
        fVar.n.getClass();
        fVar.q.j(uVar, k0Var.f19593c);
        com.google.android.exoplayer2.source.dash.manifest.c cVar = (com.google.android.exoplayer2.source.dash.manifest.c) k0Var.f19596f;
        com.google.android.exoplayer2.source.dash.manifest.c cVar2 = fVar.H;
        int size = cVar2 == null ? 0 : cVar2.f18342m.size();
        long j5 = cVar.b(0).b;
        int i2 = 0;
        while (i2 < size && fVar.H.b(i2).b < j5) {
            i2++;
        }
        if (cVar.f18333d) {
            if (size - i2 > cVar.f18342m.size()) {
                LogInstrumentation.w("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j6 = fVar.N;
                if (j6 != -9223372036854775807L) {
                    long j7 = cVar.f18337h;
                    if (1000 * j7 <= j6) {
                        StringBuilder sb = new StringBuilder(73);
                        sb.append("Loaded stale dynamic manifest: ");
                        sb.append(j7);
                        sb.append(", ");
                        sb.append(j6);
                        LogInstrumentation.w("DashMediaSource", sb.toString());
                    }
                }
                fVar.M = 0;
            }
            int i3 = fVar.M;
            fVar.M = i3 + 1;
            if (i3 < fVar.n.c(k0Var.f19593c)) {
                fVar.D.postDelayed(fVar.v, Math.min((fVar.M - 1) * 1000, 5000));
                return;
            } else {
                fVar.C = new DashManifestStaleException();
                return;
            }
        }
        fVar.H = cVar;
        fVar.I = cVar.f18333d & fVar.I;
        fVar.J = j2 - j3;
        fVar.K = j2;
        synchronized (fVar.t) {
            try {
                if (k0Var.b.f19612a == fVar.F) {
                    Uri uri = fVar.H.f18340k;
                    if (uri == null) {
                        uri = k0Var.f19594d.f19637c;
                    }
                    fVar.F = uri;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (size != 0) {
            fVar.O += i2;
            fVar.y(true);
            return;
        }
        com.google.android.exoplayer2.source.dash.manifest.c cVar3 = fVar.H;
        if (!cVar3.f18333d) {
            fVar.y(true);
            return;
        }
        com.airbnb.lottie.network.f fVar2 = cVar3.f18338i;
        if (fVar2 == null) {
            fVar.w();
            return;
        }
        String str = (String) fVar2.b;
        if (x.a(str, "urn:mpeg:dash:utc:direct:2014") || x.a(str, "urn:mpeg:dash:utc:direct:2012")) {
            try {
                fVar.L = x.G((String) fVar2.f14457c) - fVar.K;
                fVar.y(true);
                return;
            } catch (ParserException e2) {
                com.google.android.exoplayer2.util.b.d("DashMediaSource", "Failed to resolve time offset.", e2);
                fVar.y(true);
                return;
            }
        }
        int i4 = 28;
        if (x.a(str, "urn:mpeg:dash:utc:http-iso:2014") || x.a(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            k0 k0Var2 = new k0(fVar.z, Uri.parse((String) fVar2.f14457c), 5, new com.google.android.exoplayer2.source.dash.e());
            fVar.A.f(k0Var2, new i.c(fVar, i4), 1);
            fVar.q.p(new com.google.android.exoplayer2.source.u(k0Var2.b), k0Var2.f19593c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        } else if (x.a(str, "urn:mpeg:dash:utc:http-xsdate:2014") || x.a(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            k0 k0Var3 = new k0(fVar.z, Uri.parse((String) fVar2.f14457c), 5, new in.swiggy.android.discovery.sheets.a(26));
            fVar.A.f(k0Var3, new i.c(fVar, i4), 1);
            fVar.q.p(new com.google.android.exoplayer2.source.u(k0Var3.b), k0Var3.f19593c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        } else if (x.a(str, "urn:mpeg:dash:utc:ntp:2014") || x.a(str, "urn:mpeg:dash:utc:ntp:2012")) {
            fVar.w();
        } else {
            com.google.android.exoplayer2.util.b.d("DashMediaSource", "Failed to resolve time offset.", new IOException("Unsupported UTC timing scheme"));
            fVar.y(true);
        }
    }

    public long[] m0() {
        androidx.collection.d0 d0Var = (androidx.collection.d0) this.b;
        int i2 = d0Var.b;
        if (i2 == 0) {
            return null;
        }
        long[] jArr = new long[i2];
        long[] jArr2 = d0Var.f2114a;
        for (int i3 = 0; i3 < i2; i3++) {
            jArr[i3] = jArr2[i3];
        }
        return jArr;
    }

    public ViewStructure n0() {
        return (ViewStructure) this.b;
    }

    @Override // com.amazon.identity.auth.device.authorization.api.AuthorizationListener, com.amazon.identity.auth.device.api.CancellableListener
    public void onCancel(Bundle bundle) {
        AuthorizationListener authorizationListener = (AuthorizationListener) this.b;
        if (authorizationListener != null) {
            authorizationListener.onCancel(bundle);
        }
    }

    @Override // com.bureau.devicefingerprint.models.PayLoadCallback
    public void onError(ErrorResponsePayloadCallback errorResponsePayloadCallback) {
        Deobfuscator$devicefingerprint$Release.getString(-64765662451075L);
        errorResponsePayloadCallback.getClass();
        BureauAPI.submitGuard.a();
        ((PayLoadCallback) this.b).onError(errorResponsePayloadCallback);
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public void onFailure(Throwable th) throws Exception {
        switch (this.f20523a) {
            case 8:
                ((androidx.camera.core.n0) this.b).close();
                break;
        }
    }

    @Override // com.bureau.devicefingerprint.models.PayLoadCallback
    public void onResult(String str, EncryptedDeviceData encryptedDeviceData) {
        Deobfuscator$devicefingerprint$Release.getString(-64731302712707L);
        str.getClass();
        BureauAPI.submitGuard.a();
        ((PayLoadCallback) this.b).onResult(str, encryptedDeviceData);
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public void onSuccess(Object obj) {
        switch (this.f20523a) {
            case 8:
                break;
            case 9:
                ((androidx.camera.core.processing.g) this.b).run();
                break;
            default:
                onSuccess((Bundle) obj);
                break;
        }
    }

    @Override // androidx.compose.foundation.gestures.snapping.b
    public Object p(v0 v0Var, Float f2, Float f3, Function1 function1, kotlin.coroutines.d dVar) {
        Object objA = androidx.compose.foundation.gestures.snapping.h.a(v0Var, f2.floatValue(), com.facebook.appevents.f.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3.floatValue(), 28), (androidx.compose.animation.core.u) this.b, function1, (ContinuationImpl) dVar);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : (androidx.compose.foundation.gestures.snapping.a) objA;
    }

    public synchronized void p0() {
        a aVar = (a) this.b;
        ReentrantLock reentrantLock = aVar.f20506a;
        reentrantLock.lock();
        try {
            aVar.b.edit().clear().apply();
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public com.caverock.androidsvg.n t(f0 f0Var, long j2, long j3, IOException iOException, int i2) {
        long jMin;
        k0 k0Var = (k0) f0Var;
        com.google.android.exoplayer2.source.dash.f fVar = (com.google.android.exoplayer2.source.dash.f) this.b;
        long j4 = k0Var.f19592a;
        o0 o0Var = k0Var.f19594d;
        com.google.android.exoplayer2.source.u uVar = new com.google.android.exoplayer2.source.u(o0Var.f19637c, o0Var.f19638d, j3);
        int i3 = k0Var.f19593c;
        fVar.n.getClass();
        if (!(iOException instanceof ParserException) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof HttpDataSource$CleartextNotPermittedException) && !(iOException instanceof Loader$UnexpectedLoaderException)) {
            Throwable cause = iOException;
            while (true) {
                if (cause == null) {
                    jMin = Math.min((i2 - 1) * 1000, 5000);
                    break;
                }
                if ((cause instanceof DataSourceException) && ((DataSourceException) cause).f19484a == 2008) {
                    jMin = -9223372036854775807L;
                    break;
                }
                cause = cause.getCause();
            }
        } else {
            jMin = -9223372036854775807L;
            break;
        }
        com.caverock.androidsvg.n nVar = jMin == -9223372036854775807L ? h0.f19585f : new com.caverock.androidsvg.n(jMin, 0, false);
        fVar.q.n(uVar, i3, iOException, !nVar.a());
        return nVar;
    }

    @Override // androidx.appcompat.view.menu.y
    public boolean u(androidx.appcompat.view.menu.n nVar) {
        Window.Callback callback = ((n0) this.b).f287l.getCallback();
        if (callback == null) {
            return true;
        }
        callback.onMenuOpened(PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, nVar);
        return true;
    }

    @Override // com.amazon.identity.auth.device.authorization.api.AuthorizationListener, com.amazon.identity.auth.device.shared.APIListener
    public void onSuccess(Bundle bundle) {
        AuthorizationListener authorizationListener = (AuthorizationListener) this.b;
        if (authorizationListener != null) {
            authorizationListener.onSuccess(bundle);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.identity.auth.device.authorization.api.AuthorizationListener, com.amazon.identity.auth.device.shared.APIListener, com.amazon.identity.auth.device.api.Listener
    public void onError(AuthError authError) {
        authError.getMessage();
        AuthorizationListener authorizationListener = (AuthorizationListener) this.b;
        if (authorizationListener != null) {
            authorizationListener.onError(authError);
        }
    }

    private final void Y(Throwable th) {
    }

    public void r(int i2) {
    }

    public void z(int i2) {
    }

    public void v(int i2, float f2) {
    }

    public /* synthetic */ h(Object obj, int i2) {
        this.f20523a = i2;
        this.b = obj;
    }

    public h(Context context) {
        String strE;
        this.f20523a = 0;
        a aVarA = a.a(context);
        this.b = aVarA;
        aVarA.b();
        String strE2 = aVarA.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(strE2) || (strE = aVarA.e(a.f("googleSignInOptions", strE2))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.a(strE);
        } catch (JSONException unused) {
        }
    }

    public h(int i2) {
        this.f20523a = i2;
        switch (i2) {
            case 10:
                this.b = (LargeJpegImageQuirk) androidx.camera.core.internal.compat.quirk.a.f1656a.b(LargeJpegImageQuirk.class);
                break;
            case 29:
                this.b = new m0(2);
                break;
            default:
                this.b = (SmallDisplaySizeQuirk) androidx.camera.camera2.internal.compat.quirk.b.f1028a.b(SmallDisplaySizeQuirk.class);
                break;
        }
    }

    public h(CameraCaptureSession cameraCaptureSession, Handler handler) {
        this.f20523a = 4;
        if (Build.VERSION.SDK_INT >= 28) {
            this.b = new androidx.camera.camera2.internal.compat.i(cameraCaptureSession, null);
        } else {
            this.b = new com.google.net.cronet.okhttptransport.b(cameraCaptureSession, new androidx.camera.camera2.internal.compat.j(handler));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(String str, String str2, int i2) {
        this(29);
        this.f20523a = 29;
        B(Constants.Network.USER_AGENT_HEADER, str);
        B("CSeq", String.valueOf(i2));
        if (str2 != null) {
            B("Session", str2);
        }
    }

    public /* synthetic */ h(int i2, Object obj, Object obj2) {
        this.f20523a = i2;
        this.b = obj;
    }

    public h(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f20523a = 17;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new androidx.core.view.inputmethod.e(uri, clipDescription, uri2);
        } else {
            this.b = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(uri, clipDescription, uri2, false, 5);
        }
    }

    public h(byte[] bArr, int i2) {
        this.f20523a = 23;
        this.b = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i2);
    }

    public h(float f2, float f3, androidx.compose.animation.core.o oVar) {
        this.f20523a = 11;
        int iB = oVar.b();
        androidx.compose.animation.core.d0[] d0VarArr = new androidx.compose.animation.core.d0[iB];
        for (int i2 = 0; i2 < iB; i2++) {
            d0VarArr[i2] = new androidx.compose.animation.core.d0(f2, f3, oVar.a(i2));
        }
        this.b = d0VarArr;
    }
}
