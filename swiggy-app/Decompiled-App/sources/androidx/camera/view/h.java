package androidx.camera.view;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Rational;
import android.util.Size;
import android.view.Display;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.app.c0;
import androidx.camera.core.d1;
import androidx.camera.core.f1;
import androidx.camera.core.impl.u;
import androidx.camera.core.r1;
import androidx.camera.core.s0;
import androidx.camera.core.u1;
import androidx.camera.view.internal.compat.quirk.SurfaceViewNotCroppedByParentQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import androidx.core.view.d2;
import androidx.core.view.x0;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.mvvm.home.e1;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends FrameLayout {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final PreviewView$ImplementationMode f1992m = PreviewView$ImplementationMode.PERFORMANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PreviewView$ImplementationMode f1993a;
    public i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f1994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f1995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData f1997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicReference f1998g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f1999h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u f2000i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f2001j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f f2002k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e1 f2003l;

    public h(Context context) {
        super(context, null, 0, 0);
        PreviewView$ImplementationMode previewView$ImplementationMode = f1992m;
        this.f1993a = previewView$ImplementationMode;
        e eVar = new e();
        eVar.f1989h = e.f1982i;
        this.f1995d = eVar;
        this.f1996e = true;
        this.f1997f = new MutableLiveData(PreviewView$StreamState.IDLE);
        this.f1998g = new AtomicReference();
        this.f1999h = new j(eVar);
        this.f2001j = new g(this);
        this.f2002k = new f(this, 0);
        this.f2003l = new e1(this);
        in.swiggy.android.nux.fragments.b.v();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, k.PreviewView, 0, 0);
        x0.n(this, context, k.PreviewView, null, typedArrayObtainStyledAttributes, 0);
        try {
            setScaleType(PreviewView$ScaleType.fromId(typedArrayObtainStyledAttributes.getInteger(k.PreviewView_scaleType, eVar.f1989h.getId())));
            setImplementationMode(PreviewView$ImplementationMode.fromId(typedArrayObtainStyledAttributes.getInteger(k.PreviewView_implementationMode, previewView$ImplementationMode.getId())));
            typedArrayObtainStyledAttributes.recycle();
            new in.swiggy.android.discovery.sheets.a(context, new c0(23));
            if (getBackground() == null) {
                setBackgroundColor(getContext().getColor(R.color.black));
            }
            o oVar = new o(context, null, 0, 0);
            oVar.setBackgroundColor(-1);
            oVar.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            oVar.setElevation(Float.MAX_VALUE);
            this.f1994c = oVar;
            oVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static boolean b(r1 r1Var, PreviewView$ImplementationMode previewView$ImplementationMode) {
        boolean zEquals = r1Var.f1862d.h().h().equals("androidx.camera.camera2.legacy");
        boolean z = (androidx.camera.view.internal.compat.quirk.a.f2008a.b(SurfaceViewStretchedQuirk.class) == null && androidx.camera.view.internal.compat.quirk.a.f2008a.b(SurfaceViewNotCroppedByParentQuirk.class) == null) ? false : true;
        if (Build.VERSION.SDK_INT > 24 && !zEquals && !z) {
            int iOrdinal = previewView$ImplementationMode.ordinal();
            if (iOrdinal == 0) {
                return false;
            }
            if (iOrdinal != 1) {
                com.facebook.appevents.h.g(previewView$ImplementationMode, "Invalid implementation mode: ");
                return false;
            }
        }
        return true;
    }

    private DisplayManager getDisplayManager() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return (DisplayManager) context.getApplicationContext().getSystemService("display");
    }

    private s0 getScreenFlashInternal() {
        return this.f1994c.getScreenFlash();
    }

    private int getViewPortScaleType() {
        int iOrdinal = getScaleType().ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i2 = 1;
        if (iOrdinal != 1) {
            i2 = 2;
            if (iOrdinal != 2) {
                i2 = 3;
                if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                    d2.n(getScaleType(), "Unexpected scale type: ");
                    return 0;
                }
            }
        }
        return i2;
    }

    private void setScreenFlashUiInfo(s0 s0Var) {
        in.swiggy.android.instamart_widgets.di.b.s("PreviewView", "setScreenFlashUiInfo: mCameraController is null!");
    }

    public final void a() {
        Rect rect;
        Display display;
        u uVar;
        in.swiggy.android.nux.fragments.b.v();
        if (this.b != null) {
            if (this.f1996e && (display = getDisplay()) != null && (uVar = this.f2000i) != null) {
                e eVar = this.f1995d;
                int i2 = uVar.i(display.getRotation());
                int rotation = display.getRotation();
                if (eVar.f1988g) {
                    eVar.f1984c = i2;
                    eVar.f1986e = rotation;
                }
            }
            this.b.f();
        }
        j jVar = this.f1999h;
        Size size = new Size(getWidth(), getHeight());
        int layoutDirection = getLayoutDirection();
        jVar.getClass();
        in.swiggy.android.nux.fragments.b.v();
        synchronized (jVar) {
            try {
                if (size.getWidth() != 0 && size.getHeight() != 0 && (rect = jVar.f2010c) != null) {
                    jVar.f2011d = jVar.b.a(layoutDirection, rect, size);
                    return;
                }
                jVar.f2011d = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Bitmap getBitmap() {
        in.swiggy.android.nux.fragments.b.v();
        i iVar = this.b;
        if (iVar == null) {
            return null;
        }
        FrameLayout frameLayout = iVar.b;
        Bitmap bitmapB = iVar.b();
        if (bitmapB == null) {
            return null;
        }
        e eVar = iVar.f2005c;
        Size size = new Size(frameLayout.getWidth(), frameLayout.getHeight());
        int layoutDirection = frameLayout.getLayoutDirection();
        if (!eVar.f()) {
            return bitmapB;
        }
        Matrix matrixD = eVar.d();
        RectF rectFE = eVar.e(size, layoutDirection);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), bitmapB.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(matrixD);
        matrix.postScale(rectFE.width() / eVar.f1983a.getWidth(), rectFE.height() / eVar.f1983a.getHeight());
        matrix.postTranslate(rectFE.left, rectFE.top);
        canvas.drawBitmap(bitmapB, matrix, new Paint(7));
        return bitmapCreateBitmap;
    }

    public a getController() {
        in.swiggy.android.nux.fragments.b.v();
        return null;
    }

    @NonNull
    public PreviewView$ImplementationMode getImplementationMode() {
        in.swiggy.android.nux.fragments.b.v();
        return this.f1993a;
    }

    @NonNull
    public d1 getMeteringPointFactory() {
        in.swiggy.android.nux.fragments.b.v();
        return this.f1999h;
    }

    public androidx.camera.view.transform.a getOutputTransform() {
        Matrix matrixC;
        e eVar = this.f1995d;
        in.swiggy.android.nux.fragments.b.v();
        try {
            matrixC = eVar.c(new Size(getWidth(), getHeight()), getLayoutDirection());
        } catch (IllegalStateException unused) {
            matrixC = null;
        }
        Rect rect = eVar.b;
        if (matrixC == null || rect == null) {
            in.swiggy.android.instamart_widgets.di.b.s("PreviewView", "Transform info is not ready");
            return null;
        }
        RectF rectF = androidx.camera.core.impl.utils.q.f1633a;
        RectF rectF2 = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(androidx.camera.core.impl.utils.q.f1633a, rectF2, Matrix.ScaleToFit.FILL);
        matrixC.preConcat(matrix);
        if (this.b instanceof t) {
            matrixC.postConcat(getMatrix());
        } else if (!getMatrix().isIdentity()) {
            in.swiggy.android.instamart_widgets.di.b.h0("PreviewView", "PreviewView needs to be in COMPATIBLE mode for the transform to work correctly.");
        }
        new Size(rect.width(), rect.height());
        return new androidx.camera.view.transform.a();
    }

    @NonNull
    public LiveData<PreviewView$StreamState> getPreviewStreamState() {
        return this.f1997f;
    }

    @NonNull
    public PreviewView$ScaleType getScaleType() {
        in.swiggy.android.nux.fragments.b.v();
        return this.f1995d.f1989h;
    }

    public s0 getScreenFlash() {
        return getScreenFlashInternal();
    }

    public Matrix getSensorToViewTransform() {
        in.swiggy.android.nux.fragments.b.v();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        Size size = new Size(getWidth(), getHeight());
        int layoutDirection = getLayoutDirection();
        e eVar = this.f1995d;
        if (!eVar.f()) {
            return null;
        }
        Matrix matrix = new Matrix(eVar.f1985d);
        matrix.postConcat(eVar.c(size, layoutDirection));
        return matrix;
    }

    @NonNull
    public f1 getSurfaceProvider() {
        in.swiggy.android.nux.fragments.b.v();
        return this.f2003l;
    }

    public u1 getViewPort() {
        in.swiggy.android.nux.fragments.b.v();
        if (getDisplay() == null) {
            return null;
        }
        getDisplay().getRotation();
        in.swiggy.android.nux.fragments.b.v();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        new Rational(getWidth(), getHeight());
        getViewPortScaleType();
        getLayoutDirection();
        return new u1();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        DisplayManager displayManager = getDisplayManager();
        if (displayManager != null) {
            displayManager.registerDisplayListener(this.f2001j, new Handler(Looper.getMainLooper()));
        }
        addOnLayoutChangeListener(this.f2002k);
        i iVar = this.b;
        if (iVar != null) {
            iVar.c();
        }
        in.swiggy.android.nux.fragments.b.v();
        getViewPort();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.f2002k);
        i iVar = this.b;
        if (iVar != null) {
            iVar.d();
        }
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.unregisterDisplayListener(this.f2001j);
    }

    public void setController(a aVar) {
        in.swiggy.android.nux.fragments.b.v();
        in.swiggy.android.nux.fragments.b.v();
        getViewPort();
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public void setImplementationMode(@NonNull PreviewView$ImplementationMode previewView$ImplementationMode) {
        in.swiggy.android.nux.fragments.b.v();
        this.f1993a = previewView$ImplementationMode;
        PreviewView$ImplementationMode previewView$ImplementationMode2 = PreviewView$ImplementationMode.PERFORMANCE;
    }

    public void setScaleType(@NonNull PreviewView$ScaleType previewView$ScaleType) {
        in.swiggy.android.nux.fragments.b.v();
        this.f1995d.f1989h = previewView$ScaleType;
        a();
        in.swiggy.android.nux.fragments.b.v();
        getViewPort();
    }

    public void setScreenFlashOverlayColor(int i2) {
        this.f1994c.setBackgroundColor(i2);
    }

    public void setScreenFlashWindow(Window window) {
        in.swiggy.android.nux.fragments.b.v();
        this.f1994c.setScreenFlashWindow(window);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }
}
