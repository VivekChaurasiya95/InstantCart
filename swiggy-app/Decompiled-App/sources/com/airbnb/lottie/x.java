package com.airbnb.lottie;

import android.animation.Animator;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.camera.camera2.internal.f2;
import com.airbnb.lottie.configurations.reducemotion.ReducedMotionMode;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.layer.Layer$LayerType;
import com.airbnb.lottie.model.layer.Layer$MatteType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class x extends Drawable implements Drawable.Callback, Animatable {
    public static final boolean U;
    public static final List V;
    public static final ThreadPoolExecutor W;
    public final Matrix A;
    public Bitmap B;
    public Canvas C;
    public Rect D;
    public RectF E;
    public com.airbnb.lottie.animation.a F;
    public Rect G;
    public Rect H;
    public RectF I;
    public RectF J;
    public Matrix K;
    public final float[] L;
    public Matrix M;
    public boolean N;
    public AsyncUpdates O;
    public final Semaphore P;
    public Handler Q;
    public u R;
    public final u S;
    public float T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f14594a;
    public final com.airbnb.lottie.utils.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f14595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f14596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LottieDrawable$OnVisibleAction f14598f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f14599g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.airbnb.lottie.manager.a f14600h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f14601i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f2 f14602j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map f14603k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f14604l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a f14605m;
    public j0 n;
    public final i.c o;
    public boolean p;
    public boolean q;
    public com.airbnb.lottie.model.layer.d r;
    public int s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public RenderMode y;
    public boolean z;

    static {
        U = Build.VERSION.SDK_INT <= 25;
        V = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");
        W = new ThreadPoolExecutor(0, 2, 35L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new com.airbnb.lottie.utils.e());
    }

    public x() {
        com.airbnb.lottie.utils.f fVar = new com.airbnb.lottie.utils.f();
        fVar.f14544d = 1.0f;
        fVar.f14545e = false;
        fVar.f14546f = 0L;
        fVar.f14547g = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        fVar.f14548h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        fVar.f14549i = 0;
        fVar.f14550j = -2.14748365E9f;
        fVar.f14551k = 2.14748365E9f;
        fVar.f14553m = false;
        fVar.n = false;
        this.b = fVar;
        this.f14595c = true;
        this.f14596d = false;
        this.f14597e = false;
        this.f14598f = LottieDrawable$OnVisibleAction.NONE;
        this.f14599g = new ArrayList();
        this.o = new i.c(19);
        this.p = false;
        this.q = true;
        this.s = 255;
        this.x = false;
        this.y = RenderMode.AUTOMATIC;
        this.z = false;
        this.A = new Matrix();
        this.L = new float[9];
        this.N = false;
        androidx.camera.view.l lVar = new androidx.camera.view.l(this, 1);
        this.P = new Semaphore(1);
        this.S = new u(this, 1);
        this.T = -3.4028235E38f;
        fVar.addUpdateListener(lVar);
    }

    public static void f(Rect rect, RectF rectF) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public static boolean m(float f2) {
        return (Float.isNaN(f2) || Float.isInfinite(f2)) ? false : true;
    }

    public final void A(float f2) {
        j jVar = this.f14594a;
        if (jVar == null) {
            this.f14599g.add(new s(this, f2, 2));
        } else {
            AsyncUpdates asyncUpdates = d.f14273a;
            this.b.i(com.airbnb.lottie.utils.h.f(jVar.f14300l, jVar.f14301m, f2));
        }
    }

    public final boolean B() {
        j jVar = this.f14594a;
        if (jVar == null) {
            return false;
        }
        float f2 = this.T;
        float fD = this.b.d();
        this.T = fD;
        return Math.abs(fD - f2) * jVar.b() >= 50.0f;
    }

    public final void a(final com.airbnb.lottie.model.e eVar, final Object obj, final in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar) {
        com.airbnb.lottie.model.layer.d dVar = this.r;
        if (dVar == null) {
            this.f14599g.add(new w() { // from class: com.airbnb.lottie.r
                @Override // com.airbnb.lottie.w
                public final void run() {
                    this.f14525a.a(eVar, obj, jVar);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (eVar == com.airbnb.lottie.model.e.f14418c) {
            dVar.f(jVar, obj);
        } else {
            com.airbnb.lottie.model.f fVar = eVar.b;
            if (fVar != null) {
                fVar.f(jVar, obj);
            } else {
                ArrayList arrayList = new ArrayList();
                this.r.e(eVar, 0, arrayList, new com.airbnb.lottie.model.e(new String[0]));
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((com.airbnb.lottie.model.e) arrayList.get(i2)).b.f(jVar, obj);
                }
                zIsEmpty = true ^ arrayList.isEmpty();
            }
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (obj == b0.C) {
                A(this.b.d());
            }
        }
    }

    public final boolean b(Context context) {
        if (this.f14596d) {
            return true;
        }
        if (!this.f14595c) {
            return false;
        }
        d.f14276e.getClass();
        return ((context == null || (com.airbnb.lottie.utils.k.d(context) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : (com.airbnb.lottie.utils.k.d(context) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : -1)) != 0) ? ReducedMotionMode.STANDARD_MOTION : ReducedMotionMode.REDUCED_MOTION) == ReducedMotionMode.STANDARD_MOTION;
    }

    public final void c() {
        j jVar = this.f14594a;
        if (jVar == null) {
            return;
        }
        in.swiggy.android.widget.compact.item.compose.factory.j jVar2 = com.airbnb.lottie.parser.t.f14513a;
        Rect rect = jVar.f14299k;
        List list = Collections.EMPTY_LIST;
        com.airbnb.lottie.model.layer.d dVar = new com.airbnb.lottie.model.layer.d(this, new com.airbnb.lottie.model.layer.f(list, jVar, "__container", -1L, Layer$LayerType.PRE_COMP, -1L, null, list, new com.airbnb.lottie.model.animatable.e(), 0, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, rect.width(), rect.height(), null, null, list, Layer$MatteType.NONE, null, false, null, null, LBlendMode.NORMAL), jVar.f14298j, jVar);
        this.r = dVar;
        if (this.u) {
            dVar.q(true);
        }
        this.r.L = this.q;
    }

    public final void d() {
        com.airbnb.lottie.utils.f fVar = this.b;
        if (fVar.f14553m) {
            fVar.cancel();
            if (!isVisible()) {
                this.f14598f = LottieDrawable$OnVisibleAction.NONE;
            }
        }
        this.f14594a = null;
        this.r = null;
        this.f14600h = null;
        this.T = -3.4028235E38f;
        fVar.f14552l = null;
        fVar.f14550j = -2.14748365E9f;
        fVar.f14551k = 2.14748365E9f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        com.airbnb.lottie.model.layer.d dVar = this.r;
        if (dVar == null) {
            return;
        }
        AsyncUpdates asyncUpdates = this.O;
        if (asyncUpdates == null) {
            asyncUpdates = d.f14273a;
        }
        boolean z = asyncUpdates == AsyncUpdates.ENABLED;
        u uVar = this.S;
        ThreadPoolExecutor threadPoolExecutor = W;
        com.airbnb.lottie.utils.f fVar = this.b;
        Semaphore semaphore = this.P;
        if (z) {
            try {
                semaphore.acquire();
            } catch (InterruptedException unused) {
                AsyncUpdates asyncUpdates2 = d.f14273a;
                if (!z) {
                    return;
                }
                semaphore.release();
                if (dVar.K == fVar.d()) {
                    return;
                }
            } catch (Throwable th) {
                AsyncUpdates asyncUpdates3 = d.f14273a;
                if (z) {
                    semaphore.release();
                    if (dVar.K != fVar.d()) {
                        threadPoolExecutor.execute(uVar);
                    }
                }
                throw th;
            }
        }
        AsyncUpdates asyncUpdates4 = d.f14273a;
        if (z && B()) {
            A(fVar.d());
        }
        boolean z2 = this.f14597e;
        boolean z3 = this.z;
        if (z2) {
            try {
                if (z3) {
                    p(canvas, dVar);
                } else {
                    g(canvas);
                }
            } catch (Throwable unused2) {
                com.airbnb.lottie.utils.d.f14540a.getClass();
                AsyncUpdates asyncUpdates5 = d.f14273a;
            }
        } else if (z3) {
            p(canvas, dVar);
        } else {
            g(canvas);
        }
        this.N = false;
        if (z) {
            semaphore.release();
            if (dVar.K == fVar.d()) {
                return;
            }
            threadPoolExecutor.execute(uVar);
        }
    }

    public final void e() {
        j jVar = this.f14594a;
        if (jVar == null) {
            return;
        }
        this.z = this.y.useSoftwareRendering(Build.VERSION.SDK_INT, jVar.o, jVar.p);
    }

    public final void g(Canvas canvas) {
        com.airbnb.lottie.model.layer.d dVar = this.r;
        j jVar = this.f14594a;
        if (dVar == null || jVar == null) {
            return;
        }
        Matrix matrix = this.A;
        matrix.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            float fWidth = bounds.width() / jVar.f14299k.width();
            float fHeight = bounds.height() / jVar.f14299k.height();
            matrix.preTranslate(bounds.left, bounds.top);
            matrix.preScale(fWidth, fHeight);
        }
        dVar.d(canvas, matrix, this.s, null);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.s;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        j jVar = this.f14594a;
        if (jVar == null) {
            return -1;
        }
        return jVar.f14299k.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        j jVar = this.f14594a;
        if (jVar == null) {
            return -1;
        }
        return jVar.f14299k.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void h(LottieFeatureFlag lottieFeatureFlag, boolean z) {
        boolean zRemove;
        HashSet hashSet = (HashSet) this.o.b;
        if (!z) {
            zRemove = hashSet.remove(lottieFeatureFlag);
        } else if (Build.VERSION.SDK_INT < lottieFeatureFlag.minRequiredSdkVersion) {
            com.airbnb.lottie.utils.d.b(String.format("%s is not supported pre SDK %d", lottieFeatureFlag.name(), Integer.valueOf(lottieFeatureFlag.minRequiredSdkVersion)));
            zRemove = false;
        } else {
            zRemove = hashSet.add(lottieFeatureFlag);
        }
        if (this.f14594a == null || !zRemove) {
            return;
        }
        c();
    }

    public final Context i() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable.Callback callback;
        if (this.N) {
            return;
        }
        this.N = true;
        if ((!U || Looper.getMainLooper() == Looper.myLooper()) && (callback = getCallback()) != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return l();
    }

    public final f2 j() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f14602j == null) {
            Drawable.Callback callback = getCallback();
            a aVar = this.f14605m;
            f2 f2Var = new f2();
            f2Var.f1067a = new in.swiggy.android.web.intentChooser.a(5);
            f2Var.b = new HashMap();
            f2Var.f1068c = new HashMap();
            f2Var.f1071f = ".ttf";
            f2Var.f1070e = aVar;
            if (callback instanceof View) {
                f2Var.f1069d = ((View) callback).getContext().getAssets();
            } else {
                com.airbnb.lottie.utils.d.b("LottieDrawable must be inside of a view for images to work.");
                f2Var.f1069d = null;
            }
            this.f14602j = f2Var;
            String str = this.f14604l;
            if (str != null) {
                f2Var.f1071f = str;
            }
        }
        return this.f14602j;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001a  */
    public final com.airbnb.lottie.manager.a k() {
        com.airbnb.lottie.manager.a aVar = this.f14600h;
        if (aVar != null) {
            Context contextI = i();
            Context context = aVar.f14313a;
            if (contextI != null) {
                if (context instanceof Application) {
                    contextI = contextI.getApplicationContext();
                }
                if (contextI != context) {
                    this.f14600h = null;
                }
            } else if (context != null) {
                this.f14600h = null;
            }
        }
        if (this.f14600h == null) {
            this.f14600h = new com.airbnb.lottie.manager.a(getCallback(), this.f14601i, this.f14594a.c());
        }
        return this.f14600h;
    }

    public final boolean l() {
        com.airbnb.lottie.utils.f fVar = this.b;
        if (fVar == null) {
            return false;
        }
        return fVar.f14553m;
    }

    public final void n() {
        this.f14599g.clear();
        com.airbnb.lottie.utils.f fVar = this.b;
        fVar.h(true);
        Iterator it = fVar.f14534c.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorPauseListener) it.next()).onAnimationPause(fVar);
        }
        if (isVisible()) {
            return;
        }
        this.f14598f = LottieDrawable$OnVisibleAction.NONE;
    }

    public final void o() {
        if (this.r == null) {
            this.f14599g.add(new v(this, 1));
            return;
        }
        e();
        boolean zB = b(i());
        com.airbnb.lottie.utils.f fVar = this.b;
        if (zB || fVar.getRepeatCount() == 0) {
            if (isVisible()) {
                fVar.f14553m = true;
                fVar.b(fVar.g());
                fVar.i((int) (fVar.g() ? fVar.e() : fVar.f()));
                fVar.f14546f = 0L;
                fVar.f14549i = 0;
                if (fVar.f14553m) {
                    fVar.h(false);
                    Choreographer.getInstance().postFrameCallback(fVar);
                }
                this.f14598f = LottieDrawable$OnVisibleAction.NONE;
            } else {
                this.f14598f = LottieDrawable$OnVisibleAction.PLAY;
            }
        }
        if (b(i())) {
            return;
        }
        Iterator it = V.iterator();
        com.airbnb.lottie.model.h hVarD = null;
        while (it.hasNext()) {
            hVarD = this.f14594a.d((String) it.next());
            if (hVarD != null) {
                break;
            }
        }
        if (hVarD != null) {
            s((int) hVarD.b);
        } else {
            s((int) (fVar.f14544d < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? fVar.f() : fVar.e()));
        }
        fVar.h(true);
        fVar.a(fVar.g());
        if (isVisible()) {
            return;
        }
        this.f14598f = LottieDrawable$OnVisibleAction.NONE;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00d3  */
    public final void p(Canvas canvas, com.airbnb.lottie.model.layer.d dVar) {
        boolean z;
        if (this.f14594a == null || dVar == null) {
            return;
        }
        if (this.C == null) {
            this.C = new Canvas();
            this.J = new RectF();
            this.K = new Matrix();
            this.M = new Matrix();
            this.D = new Rect();
            this.E = new RectF();
            this.F = new com.airbnb.lottie.animation.a();
            this.G = new Rect();
            this.H = new Rect();
            this.I = new RectF();
        }
        canvas.getMatrix(this.K);
        canvas.getClipBounds(this.D);
        Rect rect = this.D;
        this.E.set(rect.left, rect.top, rect.right, rect.bottom);
        this.K.mapRect(this.E);
        f(this.D, this.E);
        boolean z2 = this.q;
        RectF rectF = this.J;
        if (z2) {
            rectF.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            dVar.g(rectF, null, false);
        }
        this.K.mapRect(this.J);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        RectF rectF2 = this.J;
        rectF2.set(rectF2.left * fWidth, rectF2.top * fHeight, rectF2.right * fWidth, rectF2.bottom * fHeight);
        Drawable.Callback callback = getCallback();
        if (callback instanceof View) {
            ViewParent parent = ((View) callback).getParent();
            if (parent instanceof ViewGroup) {
                z = !((ViewGroup) parent).getClipChildren();
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (!z) {
            RectF rectF3 = this.J;
            Rect rect2 = this.D;
            rectF3.intersect(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        RectF rectF4 = this.J;
        if (!(m(rectF4.left) && m(rectF4.top) && m(rectF4.right) && m(rectF4.bottom))) {
            com.airbnb.lottie.utils.d.b("Skipping software rendering: transformed bounds contain non-finite values.");
            return;
        }
        int iCeil = (int) Math.ceil(this.J.width());
        int iCeil2 = (int) Math.ceil(this.J.height());
        if (iCeil <= 0 || iCeil2 <= 0) {
            com.airbnb.lottie.utils.d.b("Skipping software rendering: transformed bounds have negative values.");
            return;
        }
        long j2 = ((long) iCeil) * ((long) iCeil2);
        if (j2 > 50000000) {
            com.airbnb.lottie.utils.d.b("Skipping software rendering: bitmap request exceeds safe pixel count (" + j2 + ")");
            return;
        }
        Bitmap bitmap = this.B;
        if (bitmap == null || bitmap.getWidth() < iCeil || this.B.getHeight() < iCeil2) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
            this.B = bitmapCreateBitmap;
            this.C.setBitmap(bitmapCreateBitmap);
            this.N = true;
        } else if (this.B.getWidth() > iCeil || this.B.getHeight() > iCeil2) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.B, 0, 0, iCeil, iCeil2);
            this.B = bitmapCreateBitmap2;
            this.C.setBitmap(bitmapCreateBitmap2);
            this.N = true;
        }
        if (this.N) {
            Matrix matrix = this.K;
            float[] fArr = this.L;
            matrix.getValues(fArr);
            float f2 = fArr[0];
            float f3 = fArr[4];
            Matrix matrix2 = this.K;
            Matrix matrix3 = this.A;
            matrix3.set(matrix2);
            matrix3.preScale(fWidth, fHeight);
            RectF rectF5 = this.J;
            matrix3.postTranslate(-rectF5.left, -rectF5.top);
            matrix3.postScale(1.0f / f2, 1.0f / f3);
            this.B.eraseColor(0);
            this.C.setMatrix(com.airbnb.lottie.utils.k.f14569a);
            this.C.scale(f2, f3);
            dVar.d(this.C, matrix3, this.s, null);
            this.K.invert(this.M);
            this.M.mapRect(this.I, this.J);
            f(this.H, this.I);
        }
        this.G.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.B, this.G, this.H, this.F);
    }

    public final void q() {
        if (this.r == null) {
            this.f14599g.add(new v(this, 0));
            return;
        }
        e();
        boolean zB = b(i());
        com.airbnb.lottie.utils.f fVar = this.b;
        if (zB || fVar.getRepeatCount() == 0) {
            if (isVisible()) {
                fVar.f14553m = true;
                fVar.h(false);
                Choreographer.getInstance().postFrameCallback(fVar);
                fVar.f14546f = 0L;
                if (fVar.g() && fVar.f14548h == fVar.f()) {
                    fVar.i(fVar.e());
                } else if (!fVar.g() && fVar.f14548h == fVar.e()) {
                    fVar.i(fVar.f());
                }
                Iterator it = fVar.f14534c.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorPauseListener) it.next()).onAnimationResume(fVar);
                }
                this.f14598f = LottieDrawable$OnVisibleAction.NONE;
            } else {
                this.f14598f = LottieDrawable$OnVisibleAction.RESUME;
            }
        }
        if (b(i())) {
            return;
        }
        s((int) (fVar.f14544d < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? fVar.f() : fVar.e()));
        fVar.h(true);
        fVar.a(fVar.g());
        if (isVisible()) {
            return;
        }
        this.f14598f = LottieDrawable$OnVisibleAction.NONE;
    }

    public final boolean r(j jVar) {
        if (this.f14594a == jVar) {
            return false;
        }
        this.N = true;
        d();
        this.f14594a = jVar;
        c();
        com.airbnb.lottie.utils.f fVar = this.b;
        boolean z = fVar.f14552l == null;
        fVar.f14552l = jVar;
        if (z) {
            fVar.j(Math.max(fVar.f14550j, jVar.f14300l), Math.min(fVar.f14551k, jVar.f14301m));
        } else {
            fVar.j((int) jVar.f14300l, (int) jVar.f14301m);
        }
        float f2 = fVar.f14548h;
        fVar.f14548h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        fVar.f14547g = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        fVar.i((int) f2);
        fVar.c();
        A(fVar.getAnimatedFraction());
        ArrayList arrayList = this.f14599g;
        Iterator it = new ArrayList(arrayList).iterator();
        while (it.hasNext()) {
            w wVar = (w) it.next();
            if (wVar != null) {
                wVar.run();
            }
            it.remove();
        }
        arrayList.clear();
        jVar.f14290a.f14283a = this.t;
        e();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public final void s(int i2) {
        if (this.f14594a != null) {
            this.b.i(i2);
        } else {
            this.f14599g.add(new q(this, i2, 2));
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.s = i2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        com.airbnb.lottie.utils.d.b("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            LottieDrawable$OnVisibleAction lottieDrawable$OnVisibleAction = this.f14598f;
            if (lottieDrawable$OnVisibleAction == LottieDrawable$OnVisibleAction.PLAY) {
                o();
                return visible;
            }
            if (lottieDrawable$OnVisibleAction == LottieDrawable$OnVisibleAction.RESUME) {
                q();
                return visible;
            }
        } else {
            if (this.b.f14553m) {
                n();
                this.f14598f = LottieDrawable$OnVisibleAction.RESUME;
                return visible;
            }
            if (zIsVisible) {
                this.f14598f = LottieDrawable$OnVisibleAction.NONE;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        o();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f14599g.clear();
        com.airbnb.lottie.utils.f fVar = this.b;
        fVar.h(true);
        fVar.a(fVar.g());
        if (isVisible()) {
            return;
        }
        this.f14598f = LottieDrawable$OnVisibleAction.NONE;
    }

    public final void t(int i2) {
        if (this.f14594a == null) {
            this.f14599g.add(new q(this, i2, 0));
        } else {
            com.airbnb.lottie.utils.f fVar = this.b;
            fVar.j(fVar.f14550j, i2 + 0.99f);
        }
    }

    public final void u(String str) {
        j jVar = this.f14594a;
        if (jVar == null) {
            this.f14599g.add(new o(this, str, 1));
            return;
        }
        com.airbnb.lottie.model.h hVarD = jVar.d(str);
        if (hVarD != null) {
            t((int) (hVarD.b + hVarD.f14422c));
        } else {
            com.google.gson.internal.c.t(defpackage.w.D("Cannot find marker with name ", str, CLConstants.DOT_SALT_DELIMETER));
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public final void v(final int i2, final int i3) {
        if (this.f14594a == null) {
            this.f14599g.add(new w() { // from class: com.airbnb.lottie.t
                @Override // com.airbnb.lottie.w
                public final void run() {
                    this.f14530a.v(i2, i3);
                }
            });
        } else {
            this.b.j(i2, i3 + 0.99f);
        }
    }

    public final void w(String str) {
        j jVar = this.f14594a;
        if (jVar == null) {
            this.f14599g.add(new o(this, str, 0));
            return;
        }
        com.airbnb.lottie.model.h hVarD = jVar.d(str);
        if (hVarD == null) {
            com.google.gson.internal.c.t(defpackage.w.D("Cannot find marker with name ", str, CLConstants.DOT_SALT_DELIMETER));
        } else {
            int i2 = (int) hVarD.b;
            v(i2, ((int) hVarD.f14422c) + i2);
        }
    }

    public final void x(final float f2, final float f3) {
        j jVar = this.f14594a;
        if (jVar == null) {
            this.f14599g.add(new w() { // from class: com.airbnb.lottie.p
                @Override // com.airbnb.lottie.w
                public final void run() {
                    this.f14460a.x(f2, f3);
                }
            });
        } else {
            int iF = (int) com.airbnb.lottie.utils.h.f(jVar.f14300l, jVar.f14301m, f2);
            j jVar2 = this.f14594a;
            v(iF, (int) com.airbnb.lottie.utils.h.f(jVar2.f14300l, jVar2.f14301m, f3));
        }
    }

    public final void y(int i2) {
        if (this.f14594a == null) {
            this.f14599g.add(new q(this, i2, 1));
        } else {
            com.airbnb.lottie.utils.f fVar = this.b;
            fVar.j(i2, (int) fVar.f14551k);
        }
    }

    public final void z(String str) {
        j jVar = this.f14594a;
        if (jVar == null) {
            this.f14599g.add(new o(this, str, 2));
            return;
        }
        com.airbnb.lottie.model.h hVarD = jVar.d(str);
        if (hVarD != null) {
            y((int) hVarD.b);
        } else {
            com.google.gson.internal.c.t(defpackage.w.D("Cannot find marker with name ", str, CLConstants.DOT_SALT_DELIMETER));
        }
    }
}
