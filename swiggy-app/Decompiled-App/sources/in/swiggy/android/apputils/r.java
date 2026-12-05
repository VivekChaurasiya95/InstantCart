package in.swiggy.android.apputils;

import android.content.SharedPreferences;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil$DecoderQueryException;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f30382a = new r();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy f30383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy f30384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy f30385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Lazy f30386f;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        f30383c = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new com.moengage.pushamp.internal.e(24));
        f30384d = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new com.moengage.pushamp.internal.e(25));
        f30385e = LazyKt.lazy(new com.moengage.pushamp.internal.e(26));
        f30386f = LazyKt.lazy(new com.moengage.pushamp.internal.e(27));
    }

    public static List a(String str) {
        try {
            List listE = com.google.android.exoplayer2.mediacodec.s.e(str, false, false);
            listE.getClass();
            return listE;
        } catch (MediaCodecUtil$DecoderQueryException e2) {
            in.swiggy.android.commons.utils.w.i("MediaPlatformUtil", e2.getMessage(), e2);
            return EmptyList.f87280a;
        } catch (RuntimeException e3) {
            in.swiggy.android.commons.utils.w.i("MediaPlatformUtil", e3.getMessage(), e3);
            return EmptyList.f87280a;
        }
    }

    public static final String b(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        String string = sharedPreferences.getString("food_assets_base_url", "media-assets.swiggy.com");
        return string == null ? "media-assets.swiggy.com" : string;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007b  */
    public static boolean c(int i2, int i3, String str) {
        p pVar;
        p pVar2;
        boolean z;
        str.getClass();
        if (i2 <= 0 || i3 <= 0) {
            return false;
        }
        String str2 = str.equals("f_webm") ? "video/x-vnd.on2.vp9" : "video/avc";
        int iA = kotlin.math.c.a(((double) i2) * 1.7777777777777777d);
        q qVar = new q(str2, i2, iA);
        ConcurrentHashMap concurrentHashMap = b;
        p pVar3 = (p) concurrentHashMap.get(qVar);
        if (pVar3 != null) {
            return pVar3.a();
        }
        try {
            n0 n0Var = new n0();
            n0Var.c(str2);
            n0Var.d(i2);
            n0Var.b(iA);
            o0 o0VarA = n0Var.a();
            com.google.android.exoplayer2.mediacodec.l lVar = (com.google.android.exoplayer2.mediacodec.l) CollectionsKt.firstOrNull(com.google.android.exoplayer2.mediacodec.s.g(str2.equals("video/x-vnd.on2.vp9") ? (List) f30383c.getF87262a() : (List) f30384d.getF87262a(), o0VarA));
            if (lVar != null) {
                z = true;
                if (!lVar.c(o0VarA)) {
                    z = false;
                }
            } else {
                z = false;
            }
            pVar2 = new p(lVar, z);
        } catch (MediaCodecUtil$DecoderQueryException e2) {
            in.swiggy.android.commons.utils.w.i("MediaPlatformUtil", e2.getMessage(), e2);
            pVar = new p(null, false);
            pVar2 = pVar;
        } catch (RuntimeException e3) {
            in.swiggy.android.commons.utils.w.i("MediaPlatformUtil", e3.getMessage(), e3);
            pVar = new p(null, false);
            pVar2 = pVar;
        }
        p pVar4 = (p) concurrentHashMap.putIfAbsent(qVar, pVar2);
        if (pVar4 != null) {
            pVar2 = pVar4;
        }
        return pVar2.a();
    }
}
