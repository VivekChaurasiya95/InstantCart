package in.swiggy.android.splashcommon.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.View;
import in.swiggy.android.accounts.fragmentservices.impl.e;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
public final class SwiggySplashImageView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f64572a;
    public final e b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiggySplashImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, in.swiggy.android.splash_common.e.SwiggySplashImageView, 0, 0);
            try {
                this.f64572a = typedArrayObtainStyledAttributes.getDrawable(in.swiggy.android.splash_common.e.SwiggySplashImageView_src);
            } catch (Exception unused) {
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        this.b = new e();
    }

    private final View getWindowDecorView() {
        if (getContext() instanceof Activity) {
            Context context = getContext();
            context.getClass();
            return ((Activity) context).getWindow().getDecorView();
        }
        if (!(getContext() instanceof ContextThemeWrapper)) {
            return null;
        }
        Context context2 = getContext();
        context2.getClass();
        if (!(((ContextThemeWrapper) context2).getBaseContext() instanceof Activity)) {
            return null;
        }
        Context context3 = getContext();
        context3.getClass();
        Context baseContext = ((ContextThemeWrapper) context3).getBaseContext();
        baseContext.getClass();
        return ((Activity) baseContext).getWindow().getDecorView();
    }

    private final Point getWindowPoint() {
        e eVar = this.b;
        Point point = (Point) eVar.f29598c;
        int[] iArr = (int[]) eVar.b;
        getLocationInWindow(iArr);
        point.set(iArr[0], iArr[1]);
        return point;
    }

    public final Drawable getDrawable() {
        return this.f64572a;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        Drawable drawable = this.f64572a;
        if (drawable != null) {
            if (drawable.getIntrinsicWidth() >= 0 && drawable.getIntrinsicHeight() >= 0) {
                Point windowPoint = getWindowPoint();
                View windowDecorView = getWindowDecorView();
                int height = windowDecorView != null ? windowDecorView.getHeight() : getContext().getResources().getDisplayMetrics().heightPixels;
                int width = windowDecorView != null ? windowDecorView.getWidth() : getContext().getResources().getDisplayMetrics().widthPixels;
                e eVar = this.b;
                Point point = (Point) eVar.f29599d;
                point.set((width / 2) - (drawable.getIntrinsicWidth() / 2), (height / 2) - (drawable.getIntrinsicHeight() / 2));
                Point point2 = (Point) eVar.f29600e;
                point2.set(point.x - windowPoint.x, point.y - windowPoint.y);
                int i2 = point2.x;
                drawable.setBounds(i2, point2.y, drawable.getIntrinsicWidth() + i2, drawable.getIntrinsicHeight() + point2.y);
            }
            drawable.draw(canvas);
        }
    }

    public final void setDrawable(Drawable drawable) {
        this.f64572a = drawable;
    }

    public final void setSource(int i2) {
        this.f64572a = getContext().getDrawable(i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwiggySplashImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwiggySplashImageView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ SwiggySplashImageView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
