package androidx.compose.ui.platform;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.Rect;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.core.graphics.BlendModeCompat;
import androidx.work.impl.foreground.SystemForegroundService;
import com.google.mlkit.genai.common.GenAiException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public abstract class u0 {
    public static final Set a() {
        try {
            MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
            codecInfos.getClass();
            ArrayList arrayList = new ArrayList();
            for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                if (!mediaCodecInfo.isEncoder()) {
                    arrayList.add(mediaCodecInfo);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((MediaCodecInfo) obj).isHardwareAccelerated()) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                String[] supportedTypes = ((MediaCodecInfo) it.next()).getSupportedTypes();
                supportedTypes.getClass();
                kotlin.collections.f0.u(kotlin.collections.x.S(supportedTypes), arrayList3);
            }
            return CollectionsKt.I0(arrayList3);
        } catch (RuntimeException e2) {
            in.swiggy.android.commons.utils.w.i("Utils", e2.getMessage(), e2);
            return null;
        }
    }

    public static String b(Context context) {
        return context.getOpPackageName();
    }

    public static int c(AccessibilityManager accessibilityManager, int i2, int i3) {
        return accessibilityManager.getRecommendedTimeoutMillis(i2, i3);
    }

    public static final Set d() {
        try {
            MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
            codecInfos.getClass();
            ArrayList arrayList = new ArrayList();
            for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                if (!mediaCodecInfo.isEncoder()) {
                    arrayList.add(mediaCodecInfo);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String[] supportedTypes = ((MediaCodecInfo) it.next()).getSupportedTypes();
                supportedTypes.getClass();
                kotlin.collections.f0.u(kotlin.collections.x.S(supportedTypes), arrayList2);
            }
            return CollectionsKt.I0(arrayList2);
        } catch (RuntimeException e2) {
            in.swiggy.android.commons.utils.w.i("Utils", e2.getMessage(), e2);
            return null;
        }
    }

    public static final void e(Paint paint, CharSequence charSequence, int i2, int i3, Rect rect) {
        paint.getTextBounds(charSequence, i2, i3, rect);
    }

    public static Object f(BlendModeCompat blendModeCompat) {
        switch (androidx.core.graphics.a.f9748a[blendModeCompat.ordinal()]) {
            case 1:
                return BlendMode.CLEAR;
            case 2:
                return BlendMode.SRC;
            case 3:
                return BlendMode.DST;
            case 4:
                return BlendMode.SRC_OVER;
            case 5:
                return BlendMode.DST_OVER;
            case 6:
                return BlendMode.SRC_IN;
            case 7:
                return BlendMode.DST_IN;
            case 8:
                return BlendMode.SRC_OUT;
            case 9:
                return BlendMode.DST_OUT;
            case 10:
                return BlendMode.SRC_ATOP;
            case 11:
                return BlendMode.DST_ATOP;
            case 12:
                return BlendMode.XOR;
            case 13:
                return BlendMode.PLUS;
            case 14:
                return BlendMode.MODULATE;
            case 15:
                return BlendMode.SCREEN;
            case 16:
                return BlendMode.OVERLAY;
            case 17:
                return BlendMode.DARKEN;
            case 18:
                return BlendMode.LIGHTEN;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return BlendMode.COLOR_DODGE;
            case 20:
                return BlendMode.COLOR_BURN;
            case 21:
                return BlendMode.HARD_LIGHT;
            case 22:
                return BlendMode.SOFT_LIGHT;
            case 23:
                return BlendMode.DIFFERENCE;
            case 24:
                return BlendMode.EXCLUSION;
            case 25:
                return BlendMode.MULTIPLY;
            case 26:
                return BlendMode.HUE;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return BlendMode.SATURATION;
            case 28:
                return BlendMode.COLOR;
            case 29:
                return BlendMode.LUMINOSITY;
            default:
                return null;
        }
    }

    public static void g(Notification.Builder builder, boolean z) {
        builder.setAllowSystemGeneratedContextualActions(z);
    }

    public static void h(Paint paint, Object obj) {
        paint.setBlendMode((BlendMode) obj);
    }

    public static void i(Notification.Builder builder) {
        builder.setBubbleMetadata(null);
    }

    public static void j(Notification.Action.Builder builder) {
        builder.setContextual(false);
    }

    public static void k(View view, int i2) {
        view.setTransitionVisibility(i2);
    }

    public static void l(SystemForegroundService systemForegroundService, int i2, Notification notification, int i3) {
        try {
            systemForegroundService.startForeground(i2, notification, i3);
        } catch (ForegroundServiceStartNotAllowedException e2) {
            androidx.work.r rVarE = androidx.work.r.e();
            String str = SystemForegroundService.f12590d;
            if (rVarE.f12906a <= 5) {
                Log.w(str, "Unable to start foreground service", e2);
            }
        } catch (SecurityException e3) {
            androidx.work.r rVarE2 = androidx.work.r.e();
            String str2 = SystemForegroundService.f12590d;
            if (rVarE2.f12906a <= 5) {
                Log.w(str2, "Unable to start foreground service", e3);
            }
        }
    }
}
