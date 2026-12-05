package com.moengage.core.internal.utils;

import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import androidx.activity.compose.i;
import androidx.compose.foundation.layout.k1;
import androidx.compose.foundation.layout.u2;
import androidx.compose.foundation.layout.y2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.widget.NestedScrollView;
import androidx.core.widget.h;
import androidx.navigation.j0;
import androidx.navigation.k0;
import androidx.navigation.l0;
import androidx.navigation.m0;
import androidx.navigation.n0;
import androidx.navigation.o0;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.work.impl.model.r;
import com.bumptech.glide.manager.m;
import com.bureau.devicefingerprint.models.ErrorResponse;
import com.bureau.devicefingerprint.models.SubmitResponse;
import com.bureau.devicefingerprint.tools.DataCallback;
import com.google.android.exoplayer2.mediacodec.j;
import com.google.android.exoplayer2.mediacodec.k;
import com.google.android.exoplayer2.source.rtsp.f0;
import com.google.android.exoplayer2.source.rtsp.g0;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import kotlin.text.x;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements androidx.compose.foundation.layout.g, h, androidx.preference.e, androidx.arch.core.util.a, com.airbnb.lottie.animation.keyframe.b, com.bumptech.glide.load.model.c, m, DataCallback, com.facebook.f, com.google.android.exoplayer2.extractor.c, j, com.google.android.exoplayer2.source.rtsp.d {
    public static a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a f24603c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24604a;

    public /* synthetic */ a(int i2) {
        this.f24604a = i2;
    }

    public static final androidx.compose.foundation.layout.b n(int i2, String str) {
        WeakHashMap weakHashMap = y2.v;
        return new androidx.compose.foundation.layout.b(i2, str);
    }

    public static final u2 o(int i2, String str) {
        WeakHashMap weakHashMap = y2.v;
        return new u2(new k1(0, 0, 0, 0), str);
    }

    public static y2 q(androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
        y2 y2VarS = s(view);
        boolean zI = i0Var.i(y2VarS) | i0Var.i(view);
        Object objU = i0Var.U();
        if (zI || objU == l.f6605a) {
            objU = new i(12, y2VarS, view);
            i0Var.t0(objU);
        }
        androidx.compose.runtime.j.e(y2VarS, (Function1) objU, i0Var);
        return y2VarS;
    }

    public static o0 r(String str, String str2) {
        o0 o0Var;
        boolean zEquals = "integer".equals(str);
        androidx.navigation.d dVar = o0.o;
        if (zEquals) {
            o0Var = o0.b;
        } else if ("integer[]".equals(str)) {
            o0Var = o0.f11067d;
        } else if ("List<Int>".equals(str)) {
            o0Var = o0.f11068e;
        } else if ("long".equals(str)) {
            o0Var = o0.f11069f;
        } else if ("long[]".equals(str)) {
            o0Var = o0.f11070g;
        } else if ("List<Long>".equals(str)) {
            o0Var = o0.f11071h;
        } else if ("boolean".equals(str)) {
            o0Var = o0.f11075l;
        } else if ("boolean[]".equals(str)) {
            o0Var = o0.f11076m;
        } else if ("List<Boolean>".equals(str)) {
            o0Var = o0.n;
        } else if ("string".equals(str)) {
            o0Var = dVar;
        } else if ("string[]".equals(str)) {
            o0Var = o0.p;
        } else if ("List<String>".equals(str)) {
            o0Var = o0.q;
        } else if ("float".equals(str)) {
            o0Var = o0.f11072i;
        } else if ("float[]".equals(str)) {
            o0Var = o0.f11073j;
        } else {
            o0Var = "List<Float>".equals(str) ? o0.f11074k : null;
        }
        if (o0Var != null) {
            return o0Var;
        }
        if ("reference".equals(str)) {
            return o0.f11066c;
        }
        if (str.length() == 0) {
            return dVar;
        }
        try {
            String strConcat = (!x.x(str, CLConstants.DOT_SALT_DELIMETER, false) || str2 == null) ? str : str2.concat(str);
            boolean zP = x.p(str, APIConstants.AUTHENTICATION_INFO_VALUE, false);
            if (zP) {
                strConcat = strConcat.substring(0, strConcat.length() - 2);
            }
            o0 o0VarW = w(Class.forName(strConcat), zP);
            if (o0VarW != null) {
                return o0VarW;
            }
            throw new IllegalArgumentException(strConcat.concat(" is not Serializable or Parcelable.").toString());
        } catch (ClassNotFoundException e2) {
            kotlinx.io.a.n(e2);
            return null;
        }
    }

    public static y2 s(View view) {
        y2 y2Var;
        WeakHashMap weakHashMap = y2.v;
        synchronized (weakHashMap) {
            try {
                Object y2Var2 = weakHashMap.get(view);
                if (y2Var2 == null) {
                    y2Var2 = new y2(view);
                    weakHashMap.put(view, y2Var2);
                }
                y2Var = (y2) y2Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return y2Var;
    }

    public static String t(String str) {
        char c2;
        long j2;
        long j3;
        byte b2;
        long j4;
        byte[] bytes = str.getBytes(Charsets.f87535d);
        bytes.getClass();
        int length = str.length();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bytes);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        long jRotateLeft = 0;
        long jRotateLeft2 = 0;
        while (byteBufferWrap.remaining() >= 16) {
            long j5 = byteBufferWrap.getLong();
            long j6 = byteBufferWrap.getLong();
            long jRotateLeft3 = ((Long.rotateLeft((Long.rotateLeft(j5 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ jRotateLeft, 27) + jRotateLeft2) * 5) + 1390208809;
            jRotateLeft2 = ((Long.rotateLeft(jRotateLeft2 ^ (Long.rotateLeft(5545529020109919103L * j6, 33) * (-8663945395140668459L)), 31) + jRotateLeft3) * 5) + 944331445;
            jRotateLeft = jRotateLeft3;
        }
        byteBufferWrap.compact();
        byteBufferWrap.flip();
        if (byteBufferWrap.remaining() > 0) {
            switch (byteBufferWrap.remaining()) {
                case 1:
                    jRotateLeft = jRotateLeft;
                    j2 = ((long) byteBufferWrap.get(0)) & 255;
                    j4 = 0;
                    jRotateLeft ^= Long.rotateLeft(j2 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j4 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 2:
                    j3 = (((long) byteBufferWrap.get(1)) & 255) << 8;
                    b2 = byteBufferWrap.get(0);
                    j2 = (((long) b2) & 255) ^ j3;
                    j4 = 0;
                    jRotateLeft ^= Long.rotateLeft(j2 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j4 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 3:
                    jRotateLeft = jRotateLeft;
                    j2 = (((((long) byteBufferWrap.get(2)) & 255) << 16) ^ ((((long) byteBufferWrap.get(1)) & 255) << 8)) ^ (((long) byteBufferWrap.get(0)) & 255);
                    j4 = 0;
                    jRotateLeft ^= Long.rotateLeft(j2 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j4 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 4:
                    j3 = (((((long) byteBufferWrap.get(3)) & 255) << 24) ^ ((((long) byteBufferWrap.get(2)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(1)) & 255) << 8);
                    b2 = byteBufferWrap.get(0);
                    j2 = (((long) b2) & 255) ^ j3;
                    j4 = 0;
                    jRotateLeft ^= Long.rotateLeft(j2 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j4 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 5:
                    j3 = ((((((long) byteBufferWrap.get(4)) & 255) << 32) ^ ((((long) byteBufferWrap.get(3)) & 255) << 24)) ^ ((((long) byteBufferWrap.get(2)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(1)) & 255) << 8);
                    b2 = byteBufferWrap.get(0);
                    j2 = (((long) b2) & 255) ^ j3;
                    j4 = 0;
                    jRotateLeft ^= Long.rotateLeft(j2 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j4 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 6:
                    j3 = (((((((long) byteBufferWrap.get(5)) & 255) << 40) ^ ((((long) byteBufferWrap.get(4)) & 255) << 32)) ^ ((((long) byteBufferWrap.get(3)) & 255) << 24)) ^ ((((long) byteBufferWrap.get(2)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(1)) & 255) << 8);
                    b2 = byteBufferWrap.get(0);
                    j2 = (((long) b2) & 255) ^ j3;
                    j4 = 0;
                    jRotateLeft ^= Long.rotateLeft(j2 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j4 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 7:
                    j3 = ((((((((long) byteBufferWrap.get(6)) & 255) << 48) ^ ((((long) byteBufferWrap.get(5)) & 255) << 40)) ^ ((((long) byteBufferWrap.get(4)) & 255) << 32)) ^ ((((long) byteBufferWrap.get(3)) & 255) << 24)) ^ ((((long) byteBufferWrap.get(2)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(1)) & 255) << 8);
                    b2 = byteBufferWrap.get(0);
                    j2 = (((long) b2) & 255) ^ j3;
                    j4 = 0;
                    jRotateLeft ^= Long.rotateLeft(j2 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j4 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 8:
                    jRotateLeft = jRotateLeft;
                    j2 = byteBufferWrap.getLong();
                    j4 = 0;
                    jRotateLeft ^= Long.rotateLeft(j2 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j4 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 9:
                    jRotateLeft = jRotateLeft;
                    j4 = ((long) byteBufferWrap.get(8)) & 255;
                    j2 = byteBufferWrap.getLong();
                    jRotateLeft ^= Long.rotateLeft(j2 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j4 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 10:
                    jRotateLeft = jRotateLeft;
                    j4 = ((((long) byteBufferWrap.get(9)) & 255) << 8) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j2 = byteBufferWrap.getLong();
                    jRotateLeft ^= Long.rotateLeft(j2 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j4 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 11:
                    jRotateLeft = jRotateLeft;
                    j4 = (((((long) byteBufferWrap.get(10)) & 255) << 16) ^ ((((long) byteBufferWrap.get(9)) & 255) << 8)) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j2 = byteBufferWrap.getLong();
                    jRotateLeft ^= Long.rotateLeft(j2 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j4 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 12:
                    jRotateLeft = jRotateLeft;
                    j4 = ((((((long) byteBufferWrap.get(11)) & 255) << 24) ^ ((((long) byteBufferWrap.get(10)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(9)) & 255) << 8)) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j2 = byteBufferWrap.getLong();
                    jRotateLeft ^= Long.rotateLeft(j2 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j4 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 13:
                    jRotateLeft = jRotateLeft;
                    j4 = (((((((long) byteBufferWrap.get(12)) & 255) << 32) ^ ((((long) byteBufferWrap.get(11)) & 255) << 24)) ^ ((((long) byteBufferWrap.get(10)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(9)) & 255) << 8)) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j2 = byteBufferWrap.getLong();
                    jRotateLeft ^= Long.rotateLeft(j2 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j4 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 14:
                    jRotateLeft = jRotateLeft;
                    j4 = ((((((((long) byteBufferWrap.get(13)) & 255) << 40) ^ ((((long) byteBufferWrap.get(12)) & 255) << 32)) ^ ((((long) byteBufferWrap.get(11)) & 255) << 24)) ^ ((((long) byteBufferWrap.get(10)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(9)) & 255) << 8)) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j2 = byteBufferWrap.getLong();
                    jRotateLeft ^= Long.rotateLeft(j2 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j4 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 15:
                    jRotateLeft = jRotateLeft;
                    j4 = (((((((((long) byteBufferWrap.get(13)) & 255) << 40) ^ ((((long) byteBufferWrap.get(14)) & 255) << 48)) ^ ((((long) byteBufferWrap.get(12)) & 255) << 32)) ^ ((((long) byteBufferWrap.get(11)) & 255) << 24)) ^ ((((long) byteBufferWrap.get(10)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(9)) & 255) << 8)) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j2 = byteBufferWrap.getLong();
                    jRotateLeft ^= Long.rotateLeft(j2 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j4 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                default:
                    kotlinx.io.a.d("Code should not reach here!");
                    return null;
            }
        } else {
            c2 = '!';
        }
        long j7 = length;
        long j8 = jRotateLeft ^ j7;
        long j9 = j7 ^ jRotateLeft2;
        long j10 = j8 + j9;
        long j11 = j9 + j10;
        long j12 = (j10 ^ (j10 >>> c2)) * (-49064778989728563L);
        long j13 = (j12 ^ (j12 >>> c2)) * (-4265267296055464877L);
        long j14 = j13 ^ (j13 >>> c2);
        long j15 = (j11 ^ (j11 >>> c2)) * (-49064778989728563L);
        long j16 = (j15 ^ (j15 >>> c2)) * (-4265267296055464877L);
        long j17 = j16 ^ (j16 >>> c2);
        long j18 = j14 + j17;
        long[] jArr = {j18, j17 + j18};
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < 2; i2++) {
            sb.append(Long.toHexString(jArr[i2]));
        }
        return sb.toString();
    }

    public static o0 u(String str) {
        str.getClass();
        try {
            try {
                try {
                    try {
                        androidx.navigation.d dVar = o0.b;
                        dVar.h(str);
                        return dVar;
                    } catch (IllegalArgumentException unused) {
                        androidx.navigation.d dVar2 = o0.f11075l;
                        dVar2.h(str);
                        return dVar2;
                    }
                } catch (IllegalArgumentException unused2) {
                    androidx.navigation.d dVar3 = o0.f11072i;
                    dVar3.h(str);
                    return dVar3;
                }
            } catch (IllegalArgumentException unused3) {
                return o0.o;
            }
        } catch (IllegalArgumentException unused4) {
            androidx.navigation.d dVar4 = o0.f11069f;
            dVar4.h(str);
            return dVar4;
        }
    }

    public static o0 w(Class cls, boolean z) {
        if (Parcelable.class.isAssignableFrom(cls)) {
            return z ? new k0(cls) : new l0(cls);
        }
        if (Enum.class.isAssignableFrom(cls) && !z) {
            return new j0(cls);
        }
        if (Serializable.class.isAssignableFrom(cls)) {
            return z ? new m0(cls) : new n0(cls);
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public k A(com.google.android.exoplayer2.mediacodec.i iVar) {
        String string;
        if (com.google.android.exoplayer2.util.x.f19759a < 31) {
            return new in.swiggy.android.discovery.sheets.a(25).A(iVar);
        }
        int iH = com.google.android.exoplayer2.util.m.h(iVar.f17937c.f18089l);
        switch (iH) {
            case -2:
                string = "none";
                break;
            case -1:
                string = "unknown";
                break;
            case 0:
                string = "default";
                break;
            case 1:
                string = "audio";
                break;
            case 2:
                string = CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO;
                break;
            case 3:
                string = ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT;
                break;
            case 4:
                string = CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE;
                break;
            case 5:
                string = "metadata";
                break;
            case 6:
                string = "camera motion";
                break;
            default:
                if (iH < 10000) {
                    string = "?";
                } else {
                    StringBuilder sb = new StringBuilder(20);
                    sb.append("custom (");
                    sb.append(iH);
                    sb.append(")");
                    string = sb.toString();
                }
                break;
        }
        LogInstrumentation.i("DMCodecAdapterFactory", string.length() != 0 ? "Creating an asynchronous MediaCodec adapter for track type ".concat(string) : new String("Creating an asynchronous MediaCodec adapter for track type "));
        return new in.swiggy.android.widget.compact.item.compose.factory.j(iH).A(iVar);
    }

    @Override // com.bumptech.glide.load.model.c
    public Class a() {
        return ByteBuffer.class;
    }

    @Override // androidx.arch.core.util.a
    /* JADX INFO: renamed from: apply */
    public Object mo2apply(Object obj) {
        List list = (List) obj;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return ((r) list.get(0)).a();
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public boolean b(float f2) {
        throw new IllegalStateException("not implemented");
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public com.airbnb.lottie.value.a d() {
        throw new IllegalStateException("not implemented");
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public boolean f(float f2) {
        return false;
    }

    @Override // androidx.preference.e
    public CharSequence g(Preference preference) {
        ListPreference listPreference = (ListPreference) preference;
        if (TextUtils.isEmpty(null)) {
            return listPreference.f11286a.getString(androidx.preference.i.not_set);
        }
        return null;
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public float h() {
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    @Override // com.facebook.f
    public String i() {
        return "ig_refresh_token";
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public boolean isEmpty() {
        return true;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.d
    public com.google.android.exoplayer2.source.rtsp.e j(int i2) throws IOException {
        g0 g0Var = new g0();
        g0 g0Var2 = new g0();
        try {
            g0Var.f18737a.u(in.swiggy.android.notificationkit.processors.b.q(0));
            int iC = g0Var.c();
            boolean z = iC % 2 == 0;
            g0Var2.f18737a.u(in.swiggy.android.notificationkit.processors.b.q(z ? iC + 1 : iC - 1));
            if (z) {
                g0Var.b = g0Var2;
                return g0Var;
            }
            g0Var2.b = g0Var;
            return g0Var2;
        } catch (IOException e2) {
            in.swiggy.android.dovoucher.di.a.g(g0Var);
            in.swiggy.android.dovoucher.di.a.g(g0Var2);
            throw e2;
        }
    }

    @Override // com.google.android.exoplayer2.source.rtsp.d
    public com.google.android.exoplayer2.source.rtsp.d l() {
        return new f0();
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public float m() {
        return 1.0f;
    }

    @Override // com.bureau.devicefingerprint.tools.DataCallback
    public void onError(ErrorResponse errorResponse) {
        Deobfuscator$devicefingerprint$Release.getString(-8681979499907L);
        errorResponse.getClass();
        LogInstrumentation.e(Deobfuscator$devicefingerprint$Release.getString(-8737814074755L), "asyncSubmit onError: " + errorResponse.getMessage());
    }

    @Override // com.bureau.devicefingerprint.tools.DataCallback
    public void onResult(SubmitResponse submitResponse) {
        Deobfuscator$devicefingerprint$Release.getString(-8604670088579L);
        submitResponse.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-8639029826947L);
        submitResponse.getEventId();
    }

    @Override // com.bumptech.glide.load.model.c
    public Object p(byte[] bArr) {
        return ByteBuffer.wrap(bArr);
    }

    public String toString() {
        switch (this.f24604a) {
            case 6:
                return "AbsoluteArrangement#Left";
            default:
                return super.toString();
        }
    }

    @Override // com.facebook.f
    public String v() {
        return "refresh_access_token";
    }

    public boolean x(String[] strArr) {
        try {
            for (String str : strArr) {
                Class.forName(str, false, a.class.getClassLoader());
            }
            return true;
        } catch (Throwable unused) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, null, null, new com.google.accompanist.drawablepainter.a(16, this, strArr), 6);
            return false;
        }
    }

    @Override // androidx.compose.foundation.layout.g
    public void z(androidx.compose.ui.unit.d dVar, int i2, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
        int length = iArr.length;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < length) {
            int i6 = iArr[i3];
            iArr2[i4] = i5;
            i5 += i6;
            i3++;
            i4++;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.c
    public long c(long j2) {
        return j2;
    }

    @Override // androidx.core.widget.h
    public void k(NestedScrollView nestedScrollView, int i2, int i3, int i4, int i5) {
    }
}
