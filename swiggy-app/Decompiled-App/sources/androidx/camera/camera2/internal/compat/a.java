package androidx.camera.camera2.internal.compat;

import android.app.ActivityManager;
import android.app.Notification;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.text.MeasuredText;
import android.os.Build;
import android.os.Trace;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.camera.camera2.internal.a0;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.fragment.app.FragmentActivity;
import androidx.work.impl.foreground.SystemForegroundService;
import in.swiggy.android.activities.MultiChatActivity;
import java.util.Objects;
import okio.e0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final void a(FragmentActivity fragmentActivity, boolean z) {
        com.facebook.appevents.cloudbridge.c m2Var;
        if (Build.VERSION.SDK_INT >= 29) {
            fragmentActivity.getWindow().setNavigationBarContrastEnforced(false);
            fragmentActivity.getWindow().setNavigationBarColor(z ? -16777216 : -1);
            fragmentActivity.getWindow().setNavigationBarDividerColor(0);
            Window window = fragmentActivity.getWindow();
            androidx.appcompat.app.v vVar = new androidx.appcompat.app.v(fragmentActivity.getWindow().getDecorView());
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 35) {
                m2Var = new o2(window, vVar);
            } else if (i2 >= 30) {
                m2Var = new n2(window, vVar);
            } else {
                m2Var = i2 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
            }
            m2Var.Y(!z);
        }
    }

    public static int b(float f2) {
        return Math.round((Resources.getSystem().getDisplayMetrics().densityDpi / 160.0f) * f2);
    }

    public static void c(Canvas canvas) {
        canvas.disableZ();
    }

    public static void d(Canvas canvas, int i2, BlendMode blendMode) {
        canvas.drawColor(i2, blendMode);
    }

    public static void e(Canvas canvas, long j2) {
        canvas.drawColor(j2);
    }

    public static void f(Canvas canvas, long j2, BlendMode blendMode) {
        canvas.drawColor(j2, blendMode);
    }

    public static void g(Canvas canvas, RectF rectF, float f2, float f3, RectF rectF2, float f4, float f5, Paint paint) {
        canvas.drawDoubleRoundRect(rectF, f2, f3, rectF2, f4, f5, paint);
    }

    public static void h(Canvas canvas, RectF rectF, float[] fArr, RectF rectF2, float[] fArr2, Paint paint) {
        canvas.drawDoubleRoundRect(rectF, fArr, rectF2, fArr2, paint);
    }

    public static void i(Canvas canvas, RenderNode renderNode) {
        canvas.drawRenderNode(renderNode);
    }

    public static void j(Canvas canvas, MeasuredText measuredText, int i2, int i3, int i4, int i5, float f2, float f3, boolean z, Paint paint) {
        canvas.drawTextRun(measuredText, i2, i3, i4, i5, f2, f3, z, paint);
    }

    public static void k(Canvas canvas) {
        canvas.enableZ();
    }

    public static void l(Canvas canvas, boolean z) {
        if (z) {
            canvas.enableZ();
        } else {
            canvas.disableZ();
        }
    }

    public static float m(View view) {
        return view.getTransitionAlpha();
    }

    public static Boolean n(Context context) {
        for (ActivityManager.RunningTaskInfo runningTaskInfo : ((ActivityManager) context.getSystemService("activity")).getRunningTasks(Integer.MAX_VALUE)) {
            String canonicalName = MultiChatActivity.class.getCanonicalName();
            Objects.requireNonNull(canonicalName);
            if (canonicalName.equalsIgnoreCase(runningTaskInfo.topActivity.getClassName())) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    public static void o(a0 a0Var) {
        a0Var.onCameraAccessPrioritiesChanged();
    }

    public static void p(View view, int i2, int i3, int i4, int i5) {
        view.setLeftTopRightBottom(i2, i3, i4, i5);
    }

    public static void q(View view, float f2) {
        view.setTransitionAlpha(f2);
    }

    public static void r(SystemForegroundService systemForegroundService, int i2, Notification notification, int i3) {
        systemForegroundService.startForeground(i2, notification, i3);
    }

    public static void s(ViewGroup viewGroup, boolean z) {
        viewGroup.suppressLayout(z);
    }

    public static final ImageDecoder.Source t(coil3.decode.n nVar, coil3.request.l lVar) {
        e0 e0VarE1;
        if (nVar.getFileSystem() == okio.o.SYSTEM && (e0VarE1 = nVar.e1()) != null) {
            return ImageDecoder.createSource(e0VarE1.toFile());
        }
        in.swiggy.android.menupage.fragment.g gVarH = nVar.h();
        if (gVarH instanceof coil3.decode.a) {
            return ImageDecoder.createSource(lVar.f13830a.getAssets(), ((coil3.decode.a) gVarH).f13533d);
        }
        if ((gVarH instanceof coil3.decode.e) && Build.VERSION.SDK_INT >= 29) {
            try {
                AssetFileDescriptor assetFileDescriptor = ((coil3.decode.e) gVarH).f13539d;
                Os.lseek(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), OsConstants.SEEK_SET);
                return ImageDecoder.createSource(new androidx.work.impl.utils.g(assetFileDescriptor, 1));
            } catch (ErrnoException unused) {
                return null;
            }
        }
        if (gVarH instanceof coil3.decode.o) {
            coil3.decode.o oVar = (coil3.decode.o) gVarH;
            if (oVar.f13552d.equals(lVar.f13830a.getPackageName())) {
                return ImageDecoder.createSource(lVar.f13830a.getResources(), oVar.f13553e);
            }
        }
        if (gVarH instanceof coil3.decode.d) {
            return ImageDecoder.createSource(((coil3.decode.d) gVarH).f13538d);
        }
        return null;
    }

    public static long u(MotionEvent motionEvent, int i2) {
        float rawX = motionEvent.getRawX(i2);
        return (((long) Float.floatToRawIntBits(motionEvent.getRawY(i2))) & 4294967295L) | (Float.floatToRawIntBits(rawX) << 32);
    }

    public static final void v(long j2, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            Trace.setCounter(str, j2);
        }
    }

    public static void w(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    public static void x(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
