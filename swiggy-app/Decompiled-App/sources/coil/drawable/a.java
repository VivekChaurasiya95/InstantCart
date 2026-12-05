package coil.drawable;

import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import androidx.camera.camera2.internal.l;
import coil.size.Scale;
import coil3.size.f;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.internal.c;
import in.swiggy.android.discovery.b;
import in.swiggy.android.menu.header.s;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13171a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f13172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f13173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13175f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f13176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13177h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13178i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f13179j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Drawable f13180k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Enum f13181l;

    public a(Drawable drawable, Drawable drawable2, Scale scale, int i2, boolean z) {
        this.f13171a = 0;
        this.f13181l = scale;
        this.b = i2;
        this.f13172c = z;
        this.f13173d = new ArrayList();
        this.f13174e = a(drawable == null ? null : Integer.valueOf(drawable.getIntrinsicWidth()), drawable2 == null ? null : Integer.valueOf(drawable2.getIntrinsicWidth()));
        this.f13175f = a(drawable == null ? null : Integer.valueOf(drawable.getIntrinsicHeight()), drawable2 == null ? null : Integer.valueOf(drawable2.getIntrinsicHeight()));
        this.f13177h = 255;
        this.f13179j = drawable == null ? null : drawable.mutate();
        Drawable drawableMutate = drawable2 == null ? null : drawable2.mutate();
        this.f13180k = drawableMutate;
        if (i2 <= 0) {
            c.t("durationMillis must be > 0.");
            throw null;
        }
        Drawable drawable3 = this.f13179j;
        if (drawable3 != null) {
            drawable3.setCallback(this);
        }
        if (drawableMutate == null) {
            return;
        }
        drawableMutate.setCallback(this);
    }

    public final int a(Integer num, Integer num2) {
        switch (this.f13171a) {
            case 0:
                if (num != null && num.intValue() == -1) {
                    return -1;
                }
                if (num2 != null && num2.intValue() == -1) {
                    return -1;
                }
                return Math.max(num == null ? -1 : num.intValue(), num2 != null ? num2.intValue() : -1);
            default:
                if (num != null && num.intValue() == -1) {
                    return -1;
                }
                if (num2 != null && num2.intValue() == -1) {
                    return -1;
                }
                return Math.max(num != null ? num.intValue() : -1, num2 != null ? num2.intValue() : -1);
        }
    }

    public final void b() {
        int i2 = this.f13171a;
        int i3 = 0;
        ArrayList arrayList = this.f13173d;
        switch (i2) {
            case 0:
                this.f13178i = 2;
                this.f13179j = null;
                int size = arrayList.size();
                while (i3 < size) {
                    ((com.google.android.material.progressindicator.c) arrayList.get(i3)).a();
                    i3++;
                }
                break;
            default:
                this.f13178i = 2;
                this.f13179j = null;
                int size2 = arrayList.size();
                while (i3 < size2) {
                    ((com.google.android.material.progressindicator.c) arrayList.get(i3)).a();
                    i3++;
                }
                break;
        }
    }

    public void c(Drawable drawable, Rect rect) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            drawable.setBounds(rect);
            return;
        }
        int iWidth = rect.width();
        int iHeight = rect.height();
        double dS = b.s(intrinsicWidth, intrinsicHeight, iWidth, iHeight, (Scale) this.f13181l);
        int iA = kotlin.math.c.a((((double) iWidth) - (((double) intrinsicWidth) * dS)) / 2.0d);
        int iA2 = kotlin.math.c.a((((double) iHeight) - (dS * ((double) intrinsicHeight))) / 2.0d);
        drawable.setBounds(rect.left + iA, rect.top + iA2, rect.right - iA, rect.bottom - iA2);
    }

    public void d(Drawable drawable, Rect rect) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            drawable.setBounds(rect);
            return;
        }
        int iWidth = rect.width();
        int iHeight = rect.height();
        double dJ = s.j(intrinsicWidth, intrinsicHeight, iWidth, iHeight, (coil3.size.Scale) this.f13181l, f.f13848c);
        int iA = kotlin.math.c.a((((double) iWidth) - (((double) intrinsicWidth) * dJ)) / 2.0d);
        int iA2 = kotlin.math.c.a((((double) iHeight) - (dJ * ((double) intrinsicHeight))) / 2.0d);
        drawable.setBounds(rect.left + iA, rect.top + iA2, rect.right - iA, rect.bottom - iA2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z;
        Drawable drawable;
        Drawable drawable2;
        int i2 = this.f13171a;
        boolean z2 = this.f13172c;
        int i3 = this.b;
        Drawable drawable3 = this.f13180k;
        switch (i2) {
            case 0:
                int i4 = this.f13178i;
                if (i4 == 0) {
                    Drawable drawable4 = this.f13179j;
                    if (drawable4 == null) {
                        return;
                    }
                    drawable4.setAlpha(this.f13177h);
                    int iSave = canvas.save();
                    try {
                        drawable4.draw(canvas);
                        return;
                    } finally {
                        canvas.restoreToCount(iSave);
                    }
                }
                if (i4 == 2) {
                    if (drawable3 == null) {
                        return;
                    }
                    drawable3.setAlpha(this.f13177h);
                    int iSave2 = canvas.save();
                    try {
                        drawable3.draw(canvas);
                        return;
                    } finally {
                        canvas.restoreToCount(iSave2);
                    }
                }
                double dUptimeMillis = (SystemClock.uptimeMillis() - this.f13176g) / ((double) i3);
                double dB = r.b(dUptimeMillis, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 1.0d);
                int i5 = this.f13177h;
                int i6 = (int) (dB * ((double) i5));
                if (z2) {
                    i5 -= i6;
                }
                z = dUptimeMillis >= 1.0d;
                if (!z && (drawable = this.f13179j) != null) {
                    drawable.setAlpha(i5);
                    int iSave3 = canvas.save();
                    try {
                        drawable.draw(canvas);
                        canvas.restoreToCount(iSave3);
                    } catch (Throwable th) {
                        canvas.restoreToCount(iSave3);
                        throw th;
                    }
                }
                if (drawable3 != null) {
                    drawable3.setAlpha(i6);
                    int iSave4 = canvas.save();
                    try {
                        drawable3.draw(canvas);
                        canvas.restoreToCount(iSave4);
                    } catch (Throwable th2) {
                        canvas.restoreToCount(iSave4);
                        throw th2;
                    }
                }
                if (z) {
                    b();
                    return;
                } else {
                    invalidateSelf();
                    return;
                }
            default:
                int i7 = this.f13178i;
                if (i7 == 0) {
                    Drawable drawable5 = this.f13179j;
                    if (drawable5 != null) {
                        drawable5.setAlpha(this.f13177h);
                        int iSave5 = canvas.save();
                        try {
                            drawable5.draw(canvas);
                            return;
                        } finally {
                            canvas.restoreToCount(iSave5);
                        }
                    }
                    return;
                }
                if (i7 == 2) {
                    if (drawable3 != null) {
                        drawable3.setAlpha(this.f13177h);
                        int iSave6 = canvas.save();
                        try {
                            drawable3.draw(canvas);
                            return;
                        } finally {
                            canvas.restoreToCount(iSave6);
                        }
                    }
                    return;
                }
                double dUptimeMillis2 = (SystemClock.uptimeMillis() - this.f13176g) / ((double) i3);
                double dB2 = r.b(dUptimeMillis2, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 1.0d);
                int i8 = this.f13177h;
                int i9 = (int) (dB2 * ((double) i8));
                if (z2) {
                    i8 -= i9;
                }
                z = dUptimeMillis2 >= 1.0d;
                if (!z && (drawable2 = this.f13179j) != null) {
                    drawable2.setAlpha(i8);
                    int iSave7 = canvas.save();
                    try {
                        drawable2.draw(canvas);
                        canvas.restoreToCount(iSave7);
                    } catch (Throwable th3) {
                        canvas.restoreToCount(iSave7);
                        throw th3;
                    }
                }
                if (drawable3 != null) {
                    drawable3.setAlpha(i9);
                    int iSave8 = canvas.save();
                    try {
                        drawable3.draw(canvas);
                        canvas.restoreToCount(iSave8);
                    } catch (Throwable th4) {
                        canvas.restoreToCount(iSave8);
                        throw th4;
                    }
                }
                if (z) {
                    b();
                    return;
                } else {
                    invalidateSelf();
                    return;
                }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        switch (this.f13171a) {
            case 0:
                break;
        }
        return this.f13177h;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        ColorFilter colorFilter;
        int i2 = this.f13171a;
        Drawable drawable = this.f13180k;
        switch (i2) {
            case 0:
                int i3 = this.f13178i;
                if (i3 == 0) {
                    Drawable drawable2 = this.f13179j;
                    if (drawable2 == null) {
                        return null;
                    }
                    return drawable2.getColorFilter();
                }
                if (i3 != 1) {
                    if (i3 == 2 && drawable != null) {
                        return drawable.getColorFilter();
                    }
                    return null;
                }
                ColorFilter colorFilter2 = drawable == null ? null : drawable.getColorFilter();
                if (colorFilter2 != null) {
                    return colorFilter2;
                }
                Drawable drawable3 = this.f13179j;
                if (drawable3 == null) {
                    return null;
                }
                return drawable3.getColorFilter();
            default:
                int i4 = this.f13178i;
                if (i4 == 0) {
                    Drawable drawable4 = this.f13179j;
                    if (drawable4 != null) {
                        return drawable4.getColorFilter();
                    }
                    return null;
                }
                if (i4 != 1) {
                    if (i4 == 2 && drawable != null) {
                        return drawable.getColorFilter();
                    }
                    return null;
                }
                if (drawable != null && (colorFilter = drawable.getColorFilter()) != null) {
                    return colorFilter;
                }
                Drawable drawable5 = this.f13179j;
                if (drawable5 != null) {
                    return drawable5.getColorFilter();
                }
                return null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        switch (this.f13171a) {
            case 0:
                break;
        }
        return this.f13175f;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        switch (this.f13171a) {
            case 0:
                break;
        }
        return this.f13174e;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int i2 = this.f13171a;
        Drawable drawable = this.f13180k;
        switch (i2) {
            case 0:
                Drawable drawable2 = this.f13179j;
                int i3 = this.f13178i;
                if (i3 == 0) {
                    if (drawable2 == null) {
                        return -2;
                    }
                    return drawable2.getOpacity();
                }
                if (i3 == 2) {
                    if (drawable == null) {
                        return -2;
                    }
                    return drawable.getOpacity();
                }
                if (drawable2 != null && drawable != null) {
                    return Drawable.resolveOpacity(drawable2.getOpacity(), drawable.getOpacity());
                }
                if (drawable2 != null) {
                    return drawable2.getOpacity();
                }
                if (drawable != null) {
                    return drawable.getOpacity();
                }
                return -2;
            default:
                Drawable drawable3 = this.f13179j;
                int i4 = this.f13178i;
                if (i4 == 0) {
                    if (drawable3 != null) {
                        return drawable3.getOpacity();
                    }
                    return -2;
                }
                if (i4 == 2) {
                    if (drawable != null) {
                        return drawable.getOpacity();
                    }
                    return -2;
                }
                if (drawable3 != null && drawable != null) {
                    return Drawable.resolveOpacity(drawable3.getOpacity(), drawable.getOpacity());
                }
                if (drawable3 != null) {
                    return drawable3.getOpacity();
                }
                if (drawable != null) {
                    return drawable.getOpacity();
                }
                return -2;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        switch (this.f13171a) {
            case 0:
                invalidateSelf();
                break;
            default:
                invalidateSelf();
                break;
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        switch (this.f13171a) {
            case 0:
                return this.f13178i == 1;
            default:
                return this.f13178i == 1;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        switch (this.f13171a) {
            case 1:
                Drawable drawable = this.f13179j;
                if (!(drawable != null ? drawable.isStateful() : false)) {
                    Drawable drawable2 = this.f13180k;
                    if (!(drawable2 != null ? drawable2.isStateful() : false)) {
                        return false;
                    }
                }
                return true;
            default:
                return super.isStateful();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        int i2 = this.f13171a;
        Drawable drawable = this.f13180k;
        switch (i2) {
            case 0:
                Drawable drawable2 = this.f13179j;
                if (drawable2 != null) {
                    c(drawable2, rect);
                }
                if (drawable != null) {
                    c(drawable, rect);
                    break;
                }
                break;
            default:
                Drawable drawable3 = this.f13179j;
                if (drawable3 != null) {
                    d(drawable3, rect);
                }
                if (drawable != null) {
                    d(drawable, rect);
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i2) {
        int i3 = this.f13171a;
        Drawable drawable = this.f13180k;
        switch (i3) {
            case 0:
                Drawable drawable2 = this.f13179j;
                return (drawable2 == null ? false : drawable2.setLevel(i2)) || (drawable == null ? false : drawable.setLevel(i2));
            default:
                Drawable drawable3 = this.f13179j;
                return (drawable3 != null ? drawable3.setLevel(i2) : false) || (drawable != null ? drawable.setLevel(i2) : false);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int i2 = this.f13171a;
        Drawable drawable = this.f13180k;
        switch (i2) {
            case 0:
                Drawable drawable2 = this.f13179j;
                return (drawable2 == null ? false : drawable2.setState(iArr)) || (drawable == null ? false : drawable.setState(iArr));
            default:
                Drawable drawable3 = this.f13179j;
                return (drawable3 != null ? drawable3.setState(iArr) : false) || (drawable != null ? drawable.setState(iArr) : false);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
        switch (this.f13171a) {
            case 0:
                scheduleSelf(runnable, j2);
                break;
            default:
                scheduleSelf(runnable, j2);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        switch (this.f13171a) {
            case 0:
                if (i2 >= 0 && i2 < 256) {
                    this.f13177h = i2;
                } else {
                    kotlinx.io.a.q(Intrinsics.i(Integer.valueOf(i2), "Invalid alpha: "));
                }
                break;
            default:
                if (i2 >= 0 && i2 < 256) {
                    this.f13177h = i2;
                } else {
                    kotlinx.io.a.q(l.i(i2, "Invalid alpha: "));
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        int i2 = this.f13171a;
        Drawable drawable = this.f13180k;
        switch (i2) {
            case 0:
                Drawable drawable2 = this.f13179j;
                if (drawable2 != null) {
                    drawable2.setColorFilter(colorFilter);
                }
                if (drawable != null) {
                    drawable.setColorFilter(colorFilter);
                    break;
                }
                break;
            default:
                Drawable drawable3 = this.f13179j;
                if (drawable3 != null) {
                    drawable3.setColorFilter(colorFilter);
                }
                if (drawable != null) {
                    drawable.setColorFilter(colorFilter);
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i2) {
        int i3 = this.f13171a;
        Drawable drawable = this.f13180k;
        switch (i3) {
            case 0:
                Drawable drawable2 = this.f13179j;
                if (drawable2 != null) {
                    drawable2.setTint(i2);
                }
                if (drawable != null) {
                    drawable.setTint(i2);
                    break;
                }
                break;
            default:
                Drawable drawable3 = this.f13179j;
                if (drawable3 != null) {
                    drawable3.setTint(i2);
                }
                if (drawable != null) {
                    drawable.setTint(i2);
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintBlendMode(BlendMode blendMode) {
        int i2 = this.f13171a;
        Drawable drawable = this.f13180k;
        switch (i2) {
            case 0:
                Drawable drawable2 = this.f13179j;
                if (drawable2 != null) {
                    drawable2.setTintBlendMode(blendMode);
                }
                if (drawable != null) {
                    drawable.setTintBlendMode(blendMode);
                    break;
                }
                break;
            default:
                Drawable drawable3 = this.f13179j;
                if (drawable3 != null) {
                    drawable3.setTintBlendMode(blendMode);
                }
                if (drawable != null) {
                    drawable.setTintBlendMode(blendMode);
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        int i2 = this.f13171a;
        Drawable drawable = this.f13180k;
        switch (i2) {
            case 0:
                Drawable drawable2 = this.f13179j;
                if (drawable2 != null) {
                    drawable2.setTintList(colorStateList);
                }
                if (drawable != null) {
                    drawable.setTintList(colorStateList);
                    break;
                }
                break;
            default:
                Drawable drawable3 = this.f13179j;
                if (drawable3 != null) {
                    drawable3.setTintList(colorStateList);
                }
                if (drawable != null) {
                    drawable.setTintList(colorStateList);
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        int i2 = this.f13171a;
        Drawable drawable = this.f13180k;
        switch (i2) {
            case 0:
                Drawable drawable2 = this.f13179j;
                if (drawable2 != null) {
                    drawable2.setTintMode(mode);
                }
                if (drawable != null) {
                    drawable.setTintMode(mode);
                    break;
                }
                break;
            default:
                Drawable drawable3 = this.f13179j;
                if (drawable3 != null) {
                    drawable3.setTintMode(mode);
                }
                if (drawable != null) {
                    drawable.setTintMode(mode);
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        switch (this.f13171a) {
            case 1:
                boolean visible = super.setVisible(z, z2);
                Drawable drawable = this.f13179j;
                boolean z3 = drawable != null && drawable.setVisible(z, z2);
                Drawable drawable2 = this.f13180k;
                return visible || z3 || (drawable2 != null && drawable2.setVisible(z, z2));
            default:
                return super.setVisible(z, z2);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Animatable animatable;
        int i2 = this.f13171a;
        int i3 = 0;
        ArrayList arrayList = this.f13173d;
        Object obj = this.f13180k;
        switch (i2) {
            case 0:
                Object obj2 = this.f13179j;
                Animatable animatable2 = obj2 instanceof Animatable ? (Animatable) obj2 : null;
                if (animatable2 != null) {
                    animatable2.start();
                }
                animatable = obj instanceof Animatable ? (Animatable) obj : null;
                if (animatable != null) {
                    animatable.start();
                }
                if (this.f13178i == 0) {
                    this.f13178i = 1;
                    this.f13176g = SystemClock.uptimeMillis();
                    int size = arrayList.size();
                    while (i3 < size) {
                        ((com.google.android.material.progressindicator.c) arrayList.get(i3)).getClass();
                        i3++;
                    }
                    invalidateSelf();
                    break;
                }
                break;
            default:
                Object obj3 = this.f13179j;
                Animatable animatable3 = obj3 instanceof Animatable ? (Animatable) obj3 : null;
                if (animatable3 != null) {
                    animatable3.start();
                }
                animatable = obj instanceof Animatable ? (Animatable) obj : null;
                if (animatable != null) {
                    animatable.start();
                }
                if (this.f13178i == 0) {
                    this.f13178i = 1;
                    this.f13176g = SystemClock.uptimeMillis();
                    int size2 = arrayList.size();
                    while (i3 < size2) {
                        ((com.google.android.material.progressindicator.c) arrayList.get(i3)).getClass();
                        i3++;
                    }
                    invalidateSelf();
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Animatable animatable;
        int i2 = this.f13171a;
        Object obj = this.f13180k;
        switch (i2) {
            case 0:
                Object obj2 = this.f13179j;
                Animatable animatable2 = obj2 instanceof Animatable ? (Animatable) obj2 : null;
                if (animatable2 != null) {
                    animatable2.stop();
                }
                animatable = obj instanceof Animatable ? (Animatable) obj : null;
                if (animatable != null) {
                    animatable.stop();
                }
                if (this.f13178i != 2) {
                    b();
                }
                break;
            default:
                Object obj3 = this.f13179j;
                Animatable animatable3 = obj3 instanceof Animatable ? (Animatable) obj3 : null;
                if (animatable3 != null) {
                    animatable3.stop();
                }
                animatable = obj instanceof Animatable ? (Animatable) obj : null;
                if (animatable != null) {
                    animatable.stop();
                }
                if (this.f13178i != 2) {
                    b();
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        switch (this.f13171a) {
            case 0:
                unscheduleSelf(runnable);
                break;
            default:
                unscheduleSelf(runnable);
                break;
        }
    }

    public a(coil3.size.Scale scale, int i2, boolean z) {
        this.f13171a = 1;
        this.f13181l = scale;
        this.b = i2;
        this.f13172c = z;
        this.f13173d = new ArrayList();
        this.f13174e = a(null, null);
        this.f13175f = a(null, null);
        this.f13177h = 255;
        this.f13179j = null;
        this.f13180k = null;
        if (i2 > 0) {
            return;
        }
        c.t("durationMillis must be > 0.");
        throw null;
    }
}
