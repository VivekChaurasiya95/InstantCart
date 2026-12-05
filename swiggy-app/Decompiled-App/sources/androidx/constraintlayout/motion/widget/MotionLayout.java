package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.camera.camera2.internal.f2;
import androidx.compose.foundation.gestures.k0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class MotionLayout extends ConstraintLayout implements androidx.core.view.w {
    public static boolean C1;
    public int A;
    public final Rect A0;
    public final ArrayList A1;
    public int B;
    public boolean C;
    public boolean C0;
    public float D;
    public float E;
    public long F;
    public float G;
    public boolean H;
    public int I;
    public long J;
    public float K;
    public int L;
    public float M;
    public boolean N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public float U;
    public final androidx.constraintlayout.core.motion.utils.e V;
    public boolean W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b0 f9234a;
    public q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Interpolator f9235c;
    public w c0;
    public TransitionState c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f9236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9237e;
    public final u e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9239g;
    public boolean g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9240h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9241i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f9242j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f9243k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f9244l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f9245m;
    public float n;
    public float o;
    public long p;
    public Runnable p0;
    public final RectF p1;
    public float q;
    public boolean r;
    public boolean s;
    public x t;
    public int u;
    public t v;
    public boolean w;
    public final androidx.constraintlayout.motion.utils.b x;
    public View x1;
    public final s y;
    public Matrix y1;
    public a z;

    public enum TransitionState {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    public MotionLayout(Context context) {
        super(context);
        this.f9235c = null;
        this.f9236d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f9237e = -1;
        this.f9238f = -1;
        this.f9239g = -1;
        this.f9240h = 0;
        this.f9241i = 0;
        this.f9242j = true;
        this.f9243k = new HashMap();
        this.f9244l = 0L;
        this.f9245m = 1.0f;
        this.n = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.o = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.q = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.s = false;
        this.u = 0;
        this.w = false;
        this.x = new androidx.constraintlayout.motion.utils.b();
        this.y = new s(this);
        this.C = false;
        this.H = false;
        this.I = 0;
        this.J = -1L;
        this.K = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.L = 0;
        this.M = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.N = false;
        this.V = new androidx.constraintlayout.core.motion.utils.e(1);
        this.W = false;
        this.p0 = null;
        new HashMap();
        this.A0 = new Rect();
        this.C0 = false;
        this.c1 = TransitionState.UNDEFINED;
        this.e1 = new u(this);
        this.g1 = false;
        this.p1 = new RectF();
        this.x1 = null;
        this.y1 = null;
        this.A1 = new ArrayList();
        y(null);
    }

    public static Rect l(MotionLayout motionLayout, androidx.constraintlayout.core.widgets.e eVar) {
        Rect rect = motionLayout.A0;
        rect.top = eVar.u();
        rect.left = eVar.t();
        rect.right = eVar.s() + rect.left;
        rect.bottom = eVar.m() + rect.top;
        return rect;
    }

    public final void A() {
        if (this.t == null) {
            return;
        }
        ArrayList<Integer> arrayList = this.A1;
        for (Integer num : arrayList) {
            x xVar = this.t;
            if (xVar != null) {
                xVar.h(num.intValue(), this);
            }
        }
        arrayList.clear();
    }

    public final void B() {
        this.e1.i();
        invalidate();
    }

    public final void C(int i2, int i3) {
        if (!isAttachedToWindow()) {
            if (this.c0 == null) {
                this.c0 = new w(this);
            }
            w wVar = this.c0;
            wVar.f9410c = i2;
            wVar.f9411d = i3;
            return;
        }
        b0 b0Var = this.f9234a;
        if (b0Var != null) {
            this.f9237e = i2;
            this.f9239g = i3;
            b0Var.n(i2, i3);
            this.e1.g(this.f9234a.b(i2), this.f9234a.b(i3));
            B();
            this.o = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            q(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a0  */
    public final void D(float f2, float f3, int i2) {
        float f4;
        d0 d0Var;
        d0 d0Var2;
        d0 d0Var3;
        d0 d0Var4;
        d0 d0Var5;
        d0 d0Var6;
        d0 d0Var7;
        a0 a0Var;
        float f5;
        d0 d0Var8;
        float f6 = f2;
        if (this.f9234a == null || this.o == f6) {
            return;
        }
        this.w = true;
        this.f9244l = getNanoTime();
        b0 b0Var = this.f9234a;
        a0 a0Var2 = b0Var.f9262c;
        float f7 = (a0Var2 != null ? a0Var2.f9252h : b0Var.f9269j) / 1000.0f;
        this.f9245m = f7;
        this.q = f6;
        this.s = true;
        androidx.constraintlayout.motion.utils.b bVar = this.x;
        float f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            f4 = 1.0f;
            s sVar = this.y;
            if (i2 == 4) {
                float f9 = this.o;
                float f10 = b0Var.f();
                sVar.f9387a = f3;
                sVar.b = f9;
                sVar.f9388c = f10;
                this.b = sVar;
            } else if (i2 == 5) {
                float f11 = this.o;
                float f12 = b0Var.f();
                if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    float f13 = f3 / f12;
                    if (((f3 * f13) - (((f12 * f13) * f13) / 2.0f)) + f11 > 1.0f) {
                        float f14 = this.o;
                        float f15 = this.f9234a.f();
                        sVar.f9387a = f3;
                        sVar.b = f14;
                        sVar.f9388c = f15;
                        this.b = sVar;
                    } else {
                        float f16 = this.o;
                        float f17 = this.f9245m;
                        float f18 = this.f9234a.f();
                        a0Var = this.f9234a.f9262c;
                        if (a0Var != null || (d0Var8 = a0Var.f9256l) == null) {
                            f5 = 0.0f;
                        } else {
                            f5 = d0Var8.s;
                        }
                        this.x.b(f16, f6, f3, f17, f18, f5);
                        this.f9236d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        int i3 = this.f9238f;
                        this.q = f6;
                        this.f9238f = i3;
                        this.b = bVar;
                    }
                } else {
                    float f19 = (-f3) / f12;
                    if ((((f12 * f19) * f19) / 2.0f) + (f3 * f19) + f11 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        float f110 = this.o;
                        float f111 = this.f9234a.f();
                        sVar.f9387a = f3;
                        sVar.b = f110;
                        sVar.f9388c = f111;
                        this.b = sVar;
                    } else {
                        float f112 = this.o;
                        float f113 = this.f9245m;
                        float f114 = this.f9234a.f();
                        a0Var = this.f9234a.f9262c;
                        if (a0Var != null) {
                            f5 = 0.0f;
                        } else {
                            f5 = 0.0f;
                        }
                        this.x.b(f112, f6, f3, f113, f114, f5);
                        this.f9236d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        int i4 = this.f9238f;
                        this.q = f6;
                        this.f9238f = i4;
                        this.b = bVar;
                    }
                }
            } else if (i2 == 6 || i2 == 7) {
            }
            this.r = false;
            this.f9244l = getNanoTime();
            invalidate();
        }
        f4 = 1.0f;
        if (i2 == 1 || i2 == 7) {
            f6 = 0.0f;
        } else if (i2 == 2 || i2 == 6) {
            f6 = f4;
        }
        int i5 = (a0Var2 == null || (d0Var7 = a0Var2.f9256l) == null) ? 0 : d0Var7.D;
        float f20 = this.o;
        int i6 = i5;
        androidx.constraintlayout.motion.utils.b bVar2 = this.x;
        if (i6 == 0) {
            float f21 = b0Var.f();
            a0 a0Var3 = this.f9234a.f9262c;
            if (a0Var3 != null && (d0Var6 = a0Var3.f9256l) != null) {
                f8 = d0Var6.s;
            }
            bVar2.b(f20, f6, f3, f7, f21, f8);
        } else {
            float f22 = (a0Var2 == null || (d0Var5 = a0Var2.f9256l) == null) ? 0.0f : d0Var5.z;
            float f23 = (a0Var2 == null || (d0Var4 = a0Var2.f9256l) == null) ? 0.0f : d0Var4.A;
            float f24 = (a0Var2 == null || (d0Var3 = a0Var2.f9256l) == null) ? 0.0f : d0Var3.y;
            float f25 = (a0Var2 == null || (d0Var2 = a0Var2.f9256l) == null) ? 0.0f : d0Var2.B;
            int i7 = (a0Var2 == null || (d0Var = a0Var2.f9256l) == null) ? 0 : d0Var.C;
            if (bVar2.b == null) {
                androidx.constraintlayout.core.motion.utils.k kVar = new androidx.constraintlayout.core.motion.utils.k();
                kVar.f9050a = 0.5d;
                kVar.f9057i = 0;
                bVar2.b = kVar;
            }
            androidx.constraintlayout.core.motion.utils.k kVar2 = bVar2.b;
            bVar2.f9202c = kVar2;
            kVar2.f9051c = f6;
            kVar2.f9050a = f24;
            kVar2.f9053e = f20;
            kVar2.b = f23;
            kVar2.f9055g = f22;
            kVar2.f9056h = f25;
            kVar2.f9057i = i7;
            kVar2.f9052d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        int i8 = this.f9238f;
        this.q = f6;
        this.f9238f = i8;
        this.b = bVar;
        this.r = false;
        this.f9244l = getNanoTime();
        invalidate();
    }

    public final void E() {
        q(1.0f);
        this.p0 = null;
    }

    public final void F(int i2) {
        k0 k0Var;
        if (!isAttachedToWindow()) {
            if (this.c0 == null) {
                this.c0 = new w(this);
            }
            this.c0.f9411d = i2;
            return;
        }
        b0 b0Var = this.f9234a;
        if (b0Var != null && (k0Var = b0Var.b) != null) {
            int i3 = this.f9238f;
            androidx.constraintlayout.widget.w wVar = (androidx.constraintlayout.widget.w) ((SparseArray) k0Var.f3388c).get(i2);
            if (wVar != null) {
                ArrayList arrayList = wVar.b;
                int i4 = wVar.f9546c;
                if (i4 != i3) {
                    Iterator it = arrayList.iterator();
                    do {
                        if (!it.hasNext()) {
                            i3 = i4;
                            break;
                        }
                    } while (i3 != ((androidx.constraintlayout.widget.x) it.next()).f9550e);
                }
            } else {
                i3 = i2;
            }
            if (i3 != -1) {
                i2 = i3;
            }
        }
        int i5 = this.f9238f;
        if (i5 == i2) {
            return;
        }
        if (this.f9237e == i2) {
            q(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            return;
        }
        if (this.f9239g == i2) {
            q(1.0f);
            return;
        }
        this.f9239g = i2;
        if (i5 != -1) {
            C(i5, i2);
            q(1.0f);
            this.o = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            E();
            return;
        }
        this.w = false;
        this.q = 1.0f;
        this.n = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.o = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.p = getNanoTime();
        this.f9244l = getNanoTime();
        this.r = false;
        this.b = null;
        b0 b0Var2 = this.f9234a;
        a0 a0Var = b0Var2.f9262c;
        this.f9245m = (a0Var != null ? a0Var.f9252h : b0Var2.f9269j) / 1000.0f;
        this.f9237e = -1;
        b0Var2.n(-1, this.f9239g);
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        HashMap map = this.f9243k;
        map.clear();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            map.put(childAt, new p(childAt));
            sparseArray.put(childAt.getId(), (p) map.get(childAt));
        }
        this.s = true;
        androidx.constraintlayout.widget.q qVarB = this.f9234a.b(i2);
        u uVar = this.e1;
        uVar.g(null, qVarB);
        B();
        uVar.b();
        int childCount2 = getChildCount();
        for (int i7 = 0; i7 < childCount2; i7++) {
            View childAt2 = getChildAt(i7);
            p pVar = (p) map.get(childAt2);
            if (pVar != null) {
                y yVar = pVar.f9378f;
                yVar.f9414c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                yVar.f9415d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                yVar.d(childAt2.getX(), childAt2.getY(), childAt2.getWidth(), childAt2.getHeight());
                n nVar = pVar.f9380h;
                nVar.getClass();
                childAt2.getX();
                childAt2.getY();
                childAt2.getWidth();
                childAt2.getHeight();
                nVar.f9362c = childAt2.getVisibility();
                nVar.f9364e = childAt2.getVisibility() != 0 ? 0.0f : childAt2.getAlpha();
                nVar.f9365f = childAt2.getElevation();
                nVar.f9366g = childAt2.getRotation();
                nVar.f9367h = childAt2.getRotationX();
                nVar.f9361a = childAt2.getRotationY();
                nVar.f9368i = childAt2.getScaleX();
                nVar.f9369j = childAt2.getScaleY();
                nVar.f9370k = childAt2.getPivotX();
                nVar.f9371l = childAt2.getPivotY();
                nVar.f9372m = childAt2.getTranslationX();
                nVar.n = childAt2.getTranslationY();
                nVar.o = childAt2.getTranslationZ();
            }
        }
        int width = getWidth();
        int height = getHeight();
        for (int i8 = 0; i8 < childCount; i8++) {
            p pVar2 = (p) map.get(getChildAt(i8));
            if (pVar2 != null) {
                this.f9234a.e(pVar2);
                pVar2.g(width, height, getNanoTime());
            }
        }
        a0 a0Var2 = this.f9234a.f9262c;
        float f2 = a0Var2 != null ? a0Var2.f9253i : 0.0f;
        if (f2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i9 = 0; i9 < childCount; i9++) {
                y yVar2 = ((p) map.get(getChildAt(i9))).f9379g;
                float f3 = yVar2.f9417f + yVar2.f9416e;
                fMin = Math.min(fMin, f3);
                fMax = Math.max(fMax, f3);
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                p pVar3 = (p) map.get(getChildAt(i10));
                y yVar3 = pVar3.f9379g;
                float f4 = yVar3.f9416e;
                float f5 = yVar3.f9417f;
                pVar3.n = 1.0f / (1.0f - f2);
                pVar3.f9385m = f2 - ((((f4 + f5) - fMin) * f2) / (fMax - fMin));
            }
        }
        this.n = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.o = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.s = true;
        invalidate();
    }

    public final void G(int i2, androidx.constraintlayout.widget.q qVar) {
        b0 b0Var = this.f9234a;
        if (b0Var != null) {
            b0Var.f9266g.put(i2, qVar);
        }
        this.e1.g(this.f9234a.b(this.f9237e), this.f9234a.b(this.f9239g));
        B();
        if (this.f9238f == i2) {
            qVar.b(this);
        }
    }

    public final void H(int i2, View... viewArr) {
        b0 b0Var = this.f9234a;
        if (b0Var == null) {
            Log.e("MotionLayout", " no motionScene");
            return;
        }
        f2 f2Var = b0Var.q;
        String str = (String) f2Var.f1069d;
        ArrayList arrayList = new ArrayList();
        f0 f0Var = null;
        for (f0 f0Var2 : (ArrayList) f2Var.b) {
            if (f0Var2.f9318a == i2) {
                for (View view : viewArr) {
                    if (f0Var2.b(view)) {
                        arrayList.add(view);
                    }
                }
                if (arrayList.isEmpty()) {
                    f0Var = f0Var2;
                } else {
                    View[] viewArr2 = (View[]) arrayList.toArray(new View[0]);
                    MotionLayout motionLayout = (MotionLayout) f2Var.f1067a;
                    int currentState = motionLayout.getCurrentState();
                    if (f0Var2.f9321e != 2) {
                        if (currentState == -1) {
                            Log.w(str, "No support for ViewTransition within transition yet. Currently: ".concat(motionLayout.toString()));
                        } else {
                            androidx.constraintlayout.widget.q qVarW = motionLayout.w(currentState);
                            if (qVarW != null) {
                                f0Var = f0Var2;
                                f0Var.a(f2Var, (MotionLayout) f2Var.f1067a, currentState, qVarW, viewArr2);
                            }
                        }
                        f0Var = f0Var2;
                    } else {
                        f0Var = f0Var2;
                        f0Var.a(f2Var, (MotionLayout) f2Var.f1067a, currentState, null, viewArr2);
                    }
                    arrayList.clear();
                }
            }
        }
        if (f0Var == null) {
            Log.e(str, " Could not find ViewTransition");
        }
    }

    @Override // androidx.core.view.v
    public final void c(View view, View view2, int i2, int i3) {
        this.F = getNanoTime();
        this.G = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.D = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.E = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    @Override // androidx.core.view.v
    public final void d(View view, int i2) {
        d0 d0Var;
        int i3;
        b0 b0Var = this.f9234a;
        if (b0Var != null) {
            float f2 = this.G;
            float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                return;
            }
            float f4 = this.D / f2;
            float f5 = this.E / f2;
            a0 a0Var = b0Var.f9262c;
            if (a0Var == null || (d0Var = a0Var.f9256l) == null) {
                return;
            }
            float[] fArr = d0Var.n;
            d0Var.f9295m = false;
            MotionLayout motionLayout = d0Var.r;
            float progress = motionLayout.getProgress();
            d0Var.r.v(d0Var.f9286d, progress, d0Var.f9290h, d0Var.f9289g, fArr);
            float f6 = d0Var.f9293k;
            float f7 = f6 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? (f4 * f6) / fArr[0] : (f5 * d0Var.f9294l) / fArr[1];
            if (!Float.isNaN(f7)) {
                progress += f7 / 3.0f;
            }
            if (progress == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || progress == 1.0f || (i3 = d0Var.f9285c) == 3) {
                return;
            }
            if (progress >= 0.5d) {
                f3 = 1.0f;
            }
            motionLayout.D(f3, f7, i3);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i2;
        int i3;
        int i4;
        Paint paint;
        Paint paint2;
        int i5;
        Paint paint3;
        int i6;
        Paint paint4;
        float fMin;
        double dA;
        Paint paint5;
        String resourceEntryName;
        f2 f2Var;
        s(false);
        b0 b0Var = this.f9234a;
        if (b0Var != null && (f2Var = b0Var.q) != null) {
            ArrayList arrayList2 = (ArrayList) f2Var.f1071f;
            ArrayList arrayList3 = (ArrayList) f2Var.f1070e;
            if (arrayList3 != null) {
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    ((e0) it.next()).a();
                }
                ((ArrayList) f2Var.f1070e).removeAll(arrayList2);
                arrayList2.clear();
                if (((ArrayList) f2Var.f1070e).isEmpty()) {
                    f2Var.f1070e = null;
                }
            }
        }
        super.dispatchDraw(canvas);
        if (this.f9234a == null) {
            return;
        }
        if ((this.u & 1) == 1 && !isInEditMode()) {
            this.I++;
            long nanoTime = getNanoTime();
            long j2 = this.J;
            if (j2 != -1) {
                long j3 = nanoTime - j2;
                if (j3 > 200000000) {
                    this.K = ((int) ((this.I / (j3 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.I = 0;
                    this.J = nanoTime;
                }
            } else {
                this.J = nanoTime;
            }
            Paint paint6 = new Paint();
            paint6.setTextSize(42.0f);
            float progress = ((int) (getProgress() * 1000.0f)) / 10.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(this.K);
            sb.append(" fps ");
            int i7 = this.f9237e;
            StringBuilder sbY = androidx.camera.camera2.internal.l.y(androidx.camera.camera2.internal.l.v(sb, i7 == -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i7), " -> "));
            int i8 = this.f9239g;
            sbY.append(i8 == -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i8));
            sbY.append(" (progress: ");
            sbY.append(progress);
            sbY.append(" ) state=");
            int i9 = this.f9238f;
            if (i9 == -1) {
                resourceEntryName = "undefined";
            } else {
                resourceEntryName = i9 != -1 ? getContext().getResources().getResourceEntryName(i9) : "UNDEFINED";
            }
            sbY.append(resourceEntryName);
            String string = sbY.toString();
            paint6.setColor(-16777216);
            canvas.drawText(string, 11.0f, getHeight() - 29, paint6);
            paint6.setColor(-7864184);
            canvas.drawText(string, 10.0f, getHeight() - 30, paint6);
        }
        if (this.u > 1) {
            if (this.v == null) {
                this.v = new t(this);
            }
            t tVar = this.v;
            b0 b0Var2 = this.f9234a;
            a0 a0Var = b0Var2.f9262c;
            int i10 = a0Var != null ? a0Var.f9252h : b0Var2.f9269j;
            int i11 = this.u;
            Paint paint7 = tVar.f9395g;
            Paint paint8 = tVar.f9394f;
            Paint paint9 = tVar.f9397i;
            int i12 = tVar.f9401m;
            Paint paint10 = tVar.f9393e;
            MotionLayout motionLayout = tVar.n;
            HashMap map = this.f9243k;
            if (map == null || map.size() == 0) {
                return;
            }
            canvas.save();
            if (!motionLayout.isInEditMode() && (i11 & 1) == 2) {
                String str = motionLayout.getContext().getResources().getResourceName(motionLayout.f9239g) + ":" + motionLayout.getProgress();
                canvas.drawText(str, 10.0f, motionLayout.getHeight() - 30, tVar.f9396h);
                canvas.drawText(str, 11.0f, motionLayout.getHeight() - 29, paint10);
            }
            Iterator it2 = map.values().iterator();
            while (it2.hasNext()) {
                p pVar = (p) it2.next();
                y yVar = pVar.f9378f;
                ArrayList arrayList4 = pVar.u;
                int iMax = yVar.b;
                Iterator it3 = arrayList4.iterator();
                while (it3.hasNext()) {
                    iMax = Math.max(iMax, ((y) it3.next()).b);
                }
                int iMax2 = Math.max(iMax, pVar.f9379g.b);
                if (i11 > 0 && iMax2 == 0) {
                    iMax2 = 1;
                }
                if (iMax2 != 0) {
                    float[] fArr = tVar.f9391c;
                    int[] iArr = tVar.b;
                    if (fArr != null) {
                        double[] dArrV = pVar.f9382j[0].v();
                        if (iArr != null) {
                            Iterator it4 = arrayList4.iterator();
                            int i13 = 0;
                            while (it4.hasNext()) {
                                iArr[i13] = ((y) it4.next()).o;
                                i13++;
                                arrayList4 = arrayList4;
                            }
                        }
                        arrayList = arrayList4;
                        int i14 = 0;
                        int i15 = 0;
                        while (i14 < dArrV.length) {
                            float[] fArr2 = fArr;
                            double[] dArr = dArrV;
                            pVar.f9382j[0].r(dArrV[i14], pVar.p);
                            pVar.f9378f.c(dArr[i14], pVar.o, pVar.p, fArr2, i15);
                            i15 += 2;
                            i14++;
                            fArr = fArr2;
                            i10 = i10;
                            dArrV = dArr;
                        }
                        i2 = i10;
                        i3 = i15 / 2;
                    } else {
                        arrayList = arrayList4;
                        i2 = i10;
                        i3 = 0;
                    }
                    tVar.f9399k = i3;
                    if (iMax2 >= 1) {
                        int i16 = i2 / 16;
                        float[] fArr3 = tVar.f9390a;
                        if (fArr3 == null || fArr3.length != i16 * 2) {
                            tVar.f9390a = new float[i16 * 2];
                            tVar.f9392d = new Path();
                        }
                        float f2 = i12;
                        canvas.translate(f2, f2);
                        paint10.setColor(1996488704);
                        paint9.setColor(1996488704);
                        paint8.setColor(1996488704);
                        paint7.setColor(1996488704);
                        float[] fArr4 = tVar.f9390a;
                        float f3 = 1.0f / (i16 - 1);
                        HashMap map2 = pVar.y;
                        float f4 = 1.0f;
                        androidx.constraintlayout.motion.utils.l lVar = map2 == null ? null : (androidx.constraintlayout.motion.utils.l) map2.get("translationX");
                        HashMap map3 = pVar.y;
                        androidx.constraintlayout.motion.utils.l lVar2 = map3 == null ? null : (androidx.constraintlayout.motion.utils.l) map3.get("translationY");
                        i4 = i11;
                        HashMap map4 = pVar.z;
                        androidx.constraintlayout.motion.utils.g gVar = map4 == null ? null : (androidx.constraintlayout.motion.utils.g) map4.get("translationX");
                        HashMap map5 = pVar.z;
                        androidx.constraintlayout.motion.utils.g gVar2 = map5 == null ? null : (androidx.constraintlayout.motion.utils.g) map5.get("translationY");
                        int i17 = 0;
                        while (true) {
                            float f5 = Float.NaN;
                            float f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            if (i17 >= i16) {
                                break;
                            }
                            int i18 = i16;
                            float f7 = i17 * f3;
                            float f8 = pVar.n;
                            if (f8 != f4) {
                                float f9 = pVar.f9385m;
                                fMin = f7 < f9 ? 0.0f : f7;
                                i6 = i17;
                                paint4 = paint7;
                                if (fMin > f9 && fMin < 1.0d) {
                                    fMin = Math.min((fMin - f9) * f8, f4);
                                }
                            } else {
                                i6 = i17;
                                paint4 = paint7;
                                fMin = f7;
                            }
                            double d2 = fMin;
                            androidx.constraintlayout.core.motion.utils.e eVar = yVar.f9413a;
                            Iterator it5 = arrayList.iterator();
                            while (it5.hasNext()) {
                                Iterator it6 = it5;
                                y yVar2 = (y) it5.next();
                                y yVar3 = yVar;
                                androidx.constraintlayout.core.motion.utils.e eVar2 = yVar2.f9413a;
                                if (eVar2 != null) {
                                    float f10 = yVar2.f9414c;
                                    if (f10 < fMin) {
                                        f6 = f10;
                                        eVar = eVar2;
                                    } else if (Float.isNaN(f5)) {
                                        f5 = yVar2.f9414c;
                                    }
                                }
                                it5 = it6;
                                yVar = yVar3;
                            }
                            y yVar4 = yVar;
                            if (eVar != null) {
                                if (Float.isNaN(f5)) {
                                    f5 = 1.0f;
                                }
                                float f11 = f5 - f6;
                                dA = (((float) eVar.a((fMin - f6) / f11)) * f11) + f6;
                            } else {
                                dA = d2;
                            }
                            pVar.f9382j[0].r(dA, pVar.p);
                            androidx.constraintlayout.core.motion.utils.b bVar = pVar.f9383k;
                            if (bVar != null) {
                                double[] dArr2 = pVar.p;
                                paint5 = paint9;
                                if (dArr2.length > 0) {
                                    bVar.r(dA, dArr2);
                                }
                            } else {
                                paint5 = paint9;
                            }
                            int i19 = i6 * 2;
                            pVar.f9378f.c(dA, pVar.o, pVar.p, fArr4, i19);
                            if (gVar != null) {
                                fArr4[i19] = gVar.a(fMin) + fArr4[i19];
                            } else if (lVar != null) {
                                fArr4[i19] = lVar.a(fMin) + fArr4[i19];
                            }
                            if (gVar2 != null) {
                                int i20 = i19 + 1;
                                fArr4[i20] = gVar2.a(fMin) + fArr4[i20];
                            } else if (lVar2 != null) {
                                int i21 = i19 + 1;
                                fArr4[i21] = lVar2.a(fMin) + fArr4[i21];
                            }
                            i17 = i6 + 1;
                            i16 = i18;
                            paint7 = paint4;
                            yVar = yVar4;
                            i12 = i12;
                            paint9 = paint5;
                            f4 = 1.0f;
                        }
                        y yVar5 = yVar;
                        Paint paint11 = paint7;
                        tVar.a(canvas, iMax2, tVar.f9399k, pVar);
                        paint10.setColor(-21965);
                        paint8.setColor(-2067046);
                        paint2 = paint9;
                        paint2.setColor(-2067046);
                        Paint paint12 = paint11;
                        paint12.setColor(-13391360);
                        int i22 = i12;
                        float f12 = -i22;
                        canvas.translate(f12, f12);
                        tVar.a(canvas, iMax2, tVar.f9399k, pVar);
                        char c2 = 5;
                        if (iMax2 == 5) {
                            float[] fArr5 = tVar.f9398j;
                            tVar.f9392d.reset();
                            int i23 = 0;
                            while (i23 <= 50) {
                                char c3 = c2;
                                float[] fArr6 = fArr5;
                                pVar.f9382j[0].r(pVar.a(null, i23 / 50.0f), pVar.p);
                                int[] iArr2 = pVar.o;
                                double[] dArr3 = pVar.p;
                                y yVar6 = yVar5;
                                float f13 = yVar6.f9416e;
                                float fCos = yVar6.f9417f;
                                float f14 = yVar6.f9418g;
                                float f15 = yVar6.f9419h;
                                int i24 = i22;
                                p pVar2 = pVar;
                                int i25 = 0;
                                while (true) {
                                    paint3 = paint12;
                                    if (i25 >= iArr2.length) {
                                        break;
                                    }
                                    int[] iArr3 = iArr2;
                                    float f16 = (float) dArr3[i25];
                                    int i26 = iArr3[i25];
                                    int i27 = i25;
                                    if (i26 == 1) {
                                        f13 = f16;
                                    } else if (i26 == 2) {
                                        fCos = f16;
                                    } else if (i26 == 3) {
                                        f14 = f16;
                                    } else if (i26 == 4) {
                                        f15 = f16;
                                    }
                                    i25 = i27 + 1;
                                    iArr2 = iArr3;
                                    paint12 = paint3;
                                }
                                if (yVar6.f9424m != null) {
                                    double d3 = f13;
                                    double d4 = fCos;
                                    float fSin = (float) (((Math.sin(d4) * d3) + FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) - ((double) (f14 / 2.0f)));
                                    fCos = (float) ((FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE - (Math.cos(d4) * d3)) - ((double) (f15 / 2.0f)));
                                    f13 = fSin;
                                }
                                float f17 = f14 + f13;
                                float f18 = f15 + fCos;
                                Float.isNaN(Float.NaN);
                                Float.isNaN(Float.NaN);
                                float f19 = f13 + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                float f20 = fCos + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                float f21 = f17 + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                float f22 = f18 + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                fArr6[0] = f19;
                                fArr6[1] = f20;
                                fArr6[2] = f21;
                                fArr6[3] = f20;
                                fArr6[4] = f21;
                                fArr6[c3] = f22;
                                fArr6[6] = f19;
                                fArr6[7] = f22;
                                tVar.f9392d.moveTo(f19, f20);
                                tVar.f9392d.lineTo(fArr6[2], fArr6[3]);
                                tVar.f9392d.lineTo(fArr6[4], fArr6[c3]);
                                tVar.f9392d.lineTo(fArr6[6], fArr6[7]);
                                tVar.f9392d.close();
                                i23++;
                                yVar5 = yVar6;
                                fArr5 = fArr6;
                                c2 = c3;
                                pVar = pVar2;
                                paint12 = paint3;
                                i22 = i24;
                            }
                            i5 = i22;
                            paint = paint12;
                            paint10.setColor(1140850688);
                            canvas.translate(2.0f, 2.0f);
                            canvas.drawPath(tVar.f9392d, paint10);
                            canvas.translate(-2.0f, -2.0f);
                            paint10.setColor(-65536);
                            canvas.drawPath(tVar.f9392d, paint10);
                        } else {
                            i5 = i22;
                            paint = paint12;
                        }
                    } else {
                        i4 = i11;
                        paint = paint7;
                        paint2 = paint9;
                        i5 = i12;
                    }
                    paint9 = paint2;
                    it2 = it2;
                    i10 = i2;
                    i11 = i4;
                    paint7 = paint;
                    i12 = i5;
                }
            }
            canvas.restore();
        }
    }

    @Override // androidx.core.view.v
    public final void e(View view, int i2, int i3, int[] iArr, int i4) {
        a0 a0Var;
        boolean z;
        float f2;
        d0 d0Var;
        float f3;
        d0 d0Var2;
        d0 d0Var3;
        d0 d0Var4;
        int i5;
        b0 b0Var = this.f9234a;
        if (b0Var == null || (a0Var = b0Var.f9262c) == null || (z = a0Var.o)) {
            return;
        }
        int i6 = -1;
        if (z || (d0Var4 = a0Var.f9256l) == null || (i5 = d0Var4.f9287e) == -1 || view.getId() == i5) {
            a0 a0Var2 = b0Var.f9262c;
            if ((a0Var2 == null || (d0Var3 = a0Var2.f9256l) == null) ? false : d0Var3.u) {
                d0 d0Var5 = a0Var.f9256l;
                if (d0Var5 != null && (d0Var5.w & 4) != 0) {
                    i6 = i3;
                }
                float f4 = this.n;
                if ((f4 == 1.0f || f4 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) && view.canScrollVertically(i6)) {
                    return;
                }
            }
            d0 d0Var6 = a0Var.f9256l;
            if (d0Var6 == null || (d0Var6.w & 1) == 0) {
                f2 = 0.0f;
            } else {
                float f5 = i2;
                float f6 = i3;
                a0 a0Var3 = b0Var.f9262c;
                if (a0Var3 == null || (d0Var2 = a0Var3.f9256l) == null) {
                    f2 = 0.0f;
                    f3 = 0.0f;
                } else {
                    float[] fArr = d0Var2.n;
                    f2 = 0.0f;
                    d0Var2.r.v(d0Var2.f9286d, d0Var2.r.getProgress(), d0Var2.f9290h, d0Var2.f9289g, fArr);
                    float f7 = d0Var2.f9293k;
                    if (f7 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        if (fArr[0] == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            fArr[0] = 1.0E-7f;
                        }
                        f3 = (f5 * f7) / fArr[0];
                    } else {
                        if (fArr[1] == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            fArr[1] = 1.0E-7f;
                        }
                        f3 = (f6 * d0Var2.f9294l) / fArr[1];
                    }
                }
                float f8 = this.o;
                if ((f8 <= f2 && f3 < f2) || (f8 >= 1.0f && f3 > f2)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new r(2, (ViewGroup) view));
                    return;
                }
            }
            float f9 = this.n;
            long nanoTime = getNanoTime();
            float f10 = i2;
            this.D = f10;
            float f11 = i3;
            this.E = f11;
            this.G = (float) ((nanoTime - this.F) * 1.0E-9d);
            this.F = nanoTime;
            a0 a0Var4 = b0Var.f9262c;
            if (a0Var4 != null && (d0Var = a0Var4.f9256l) != null) {
                float[] fArr2 = d0Var.n;
                MotionLayout motionLayout = d0Var.r;
                float progress = motionLayout.getProgress();
                if (!d0Var.f9295m) {
                    d0Var.f9295m = true;
                    motionLayout.setProgress(progress);
                }
                d0Var.r.v(d0Var.f9286d, progress, d0Var.f9290h, d0Var.f9289g, fArr2);
                if (Math.abs((d0Var.f9294l * fArr2[1]) + (d0Var.f9293k * fArr2[0])) < 0.01d) {
                    fArr2[0] = 0.01f;
                    fArr2[1] = 0.01f;
                }
                float f12 = d0Var.f9293k;
                float fMax = Math.max(Math.min(progress + (f12 != f2 ? (f10 * f12) / fArr2[0] : (f11 * d0Var.f9294l) / fArr2[1]), 1.0f), f2);
                if (fMax != motionLayout.getProgress()) {
                    motionLayout.setProgress(fMax);
                }
            }
            if (f9 != this.n) {
                iArr[0] = i2;
                iArr[1] = i3;
            }
            s(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.C = true;
        }
    }

    @Override // androidx.core.view.w
    public final void f(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        if (this.C || i2 != 0 || i3 != 0) {
            iArr[0] = iArr[0] + i4;
            iArr[1] = iArr[1] + i5;
        }
        this.C = false;
    }

    public int[] getConstraintSetIds() {
        b0 b0Var = this.f9234a;
        if (b0Var == null) {
            return null;
        }
        SparseArray sparseArray = b0Var.f9266g;
        int size = sparseArray.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = sparseArray.keyAt(i2);
        }
        return iArr;
    }

    public int getCurrentState() {
        return this.f9238f;
    }

    public ArrayList<a0> getDefinedTransitions() {
        b0 b0Var = this.f9234a;
        if (b0Var == null) {
            return null;
        }
        return b0Var.f9263d;
    }

    public a getDesignTool() {
        if (this.z == null) {
            this.z = new a();
        }
        return this.z;
    }

    public int getEndState() {
        return this.f9239g;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.o;
    }

    public b0 getScene() {
        return this.f9234a;
    }

    public int getStartState() {
        return this.f9237e;
    }

    public float getTargetPosition() {
        return this.q;
    }

    public Bundle getTransitionState() {
        if (this.c0 == null) {
            this.c0 = new w(this);
        }
        w wVar = this.c0;
        MotionLayout motionLayout = wVar.f9412e;
        wVar.f9411d = motionLayout.f9239g;
        wVar.f9410c = motionLayout.f9237e;
        wVar.b = motionLayout.getVelocity();
        wVar.f9409a = motionLayout.getProgress();
        w wVar2 = this.c0;
        wVar2.getClass();
        Bundle bundle = new Bundle();
        bundle.putFloat("motion.progress", wVar2.f9409a);
        bundle.putFloat("motion.velocity", wVar2.b);
        bundle.putInt("motion.StartState", wVar2.f9410c);
        bundle.putInt("motion.EndState", wVar2.f9411d);
        return bundle;
    }

    public long getTransitionTimeMs() {
        b0 b0Var = this.f9234a;
        if (b0Var != null) {
            a0 a0Var = b0Var.f9262c;
            this.f9245m = (a0Var != null ? a0Var.f9252h : b0Var.f9269j) / 1000.0f;
        }
        return (long) (this.f9245m * 1000.0f);
    }

    public float getVelocity() {
        return this.f9236d;
    }

    @Override // androidx.core.view.v
    public final void j(View view, int i2, int i3, int i4, int i5, int i6) {
    }

    @Override // androidx.core.view.v
    public final boolean k(View view, View view2, int i2, int i3) {
        a0 a0Var;
        d0 d0Var;
        b0 b0Var = this.f9234a;
        return (b0Var == null || (a0Var = b0Var.f9262c) == null || (d0Var = a0Var.f9256l) == null || (d0Var.w & 2) != 0) ? false : true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void loadLayoutDescription(int i2) {
        a0 a0Var;
        if (i2 == 0) {
            this.f9234a = null;
            return;
        }
        try {
            b0 b0Var = new b0(getContext(), this, i2);
            this.f9234a = b0Var;
            int i3 = -1;
            if (this.f9238f == -1) {
                this.f9238f = b0Var.g();
                this.f9237e = this.f9234a.g();
                a0 a0Var2 = this.f9234a.f9262c;
                if (a0Var2 != null) {
                    i3 = a0Var2.f9247c;
                }
                this.f9239g = i3;
            }
            if (!isAttachedToWindow()) {
                this.f9234a = null;
                return;
            }
            try {
                Display display = getDisplay();
                if (display != null) {
                    display.getRotation();
                }
                b0 b0Var2 = this.f9234a;
                if (b0Var2 != null) {
                    androidx.constraintlayout.widget.q qVarB = b0Var2.b(this.f9238f);
                    this.f9234a.m(this);
                    if (qVarB != null) {
                        qVarB.b(this);
                    }
                    this.f9237e = this.f9238f;
                }
                z();
                w wVar = this.c0;
                if (wVar != null) {
                    if (this.C0) {
                        post(new r(0, this));
                        return;
                    } else {
                        wVar.a();
                        return;
                    }
                }
                b0 b0Var3 = this.f9234a;
                if (b0Var3 == null || (a0Var = b0Var3.f9262c) == null || a0Var.n != 4) {
                    return;
                }
                E();
                setState(TransitionState.SETUP);
                setState(TransitionState.MOVING);
            } catch (Exception e2) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e2);
            }
        } catch (Exception e3) {
            kotlinx.io.a.t("unable to parse MotionScene file", e3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a0 a0Var;
        int i2;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            display.getRotation();
        }
        b0 b0Var = this.f9234a;
        if (b0Var != null && (i2 = this.f9238f) != -1) {
            androidx.constraintlayout.widget.q qVarB = b0Var.b(i2);
            this.f9234a.m(this);
            if (qVarB != null) {
                qVarB.b(this);
            }
            this.f9237e = this.f9238f;
        }
        z();
        w wVar = this.c0;
        if (wVar != null) {
            if (this.C0) {
                post(new r(1, this));
                return;
            } else {
                wVar.a();
                return;
            }
        }
        b0 b0Var2 = this.f9234a;
        if (b0Var2 == null || (a0Var = b0Var2.f9262c) == null || a0Var.n != 4) {
            return;
        }
        E();
        setState(TransitionState.SETUP);
        setState(TransitionState.MOVING);
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x0111 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:69:0x011d  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        d0 d0Var;
        int i2;
        RectF rectFB;
        b0 b0Var = this.f9234a;
        if (b0Var == null || !this.f9242j) {
            return false;
        }
        f2 f2Var = b0Var.q;
        if (f2Var != null) {
            ArrayList<f0> arrayList = (ArrayList) f2Var.b;
            MotionLayout motionLayout = (MotionLayout) f2Var.f1067a;
            int currentState = motionLayout.getCurrentState();
            if (currentState == -1) {
                z = false;
            } else {
                if (((HashSet) f2Var.f1068c) == null) {
                    f2Var.f1068c = new HashSet();
                    for (f0 f0Var : arrayList) {
                        int childCount = motionLayout.getChildCount();
                        for (int i3 = 0; i3 < childCount; i3++) {
                            View childAt = motionLayout.getChildAt(i3);
                            if (f0Var.c(childAt)) {
                                childAt.getId();
                                ((HashSet) f2Var.f1068c).add(childAt);
                            }
                        }
                    }
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                Rect rect = new Rect();
                int action = motionEvent.getAction();
                ArrayList arrayList2 = (ArrayList) f2Var.f1070e;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    for (e0 e0Var : (ArrayList) f2Var.f1070e) {
                        Rect rect2 = e0Var.f9307l;
                        if (action != 1) {
                            if (action == 2) {
                                e0Var.f9298c.b.getHitRect(rect2);
                                if (!rect2.contains((int) x, (int) y) && !e0Var.f9303h) {
                                    e0Var.b();
                                }
                            }
                        } else if (!e0Var.f9303h) {
                            e0Var.b();
                        }
                    }
                }
                z = false;
                if (action == 0 || action == 1) {
                    androidx.constraintlayout.widget.q qVarW = motionLayout.w(currentState);
                    for (f0 f0Var2 : arrayList) {
                        int i4 = f0Var2.b;
                        if (i4 == 1) {
                            if (action == 0) {
                                for (View view : (HashSet) f2Var.f1068c) {
                                    if (f0Var2.c(view)) {
                                        view.getHitRect(rect);
                                        if (rect.contains((int) x, (int) y)) {
                                            f0Var2.a(f2Var, (MotionLayout) f2Var.f1067a, currentState, qVarW, view);
                                        }
                                    }
                                }
                            }
                        } else if (i4 == 2) {
                            if (action == 1) {
                                while (r2.hasNext()) {
                                    if (f0Var2.c(view)) {
                                        view.getHitRect(rect);
                                        if (rect.contains((int) x, (int) y)) {
                                            f0Var2.a(f2Var, (MotionLayout) f2Var.f1067a, currentState, qVarW, view);
                                        }
                                    }
                                }
                            }
                        } else if (i4 == 3 && action == 0) {
                            while (r2.hasNext()) {
                                if (f0Var2.c(view)) {
                                    view.getHitRect(rect);
                                    if (rect.contains((int) x, (int) y)) {
                                        f0Var2.a(f2Var, (MotionLayout) f2Var.f1067a, currentState, qVarW, view);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            z = false;
        }
        a0 a0Var = this.f9234a.f9262c;
        if (a0Var == null || a0Var.o || (d0Var = a0Var.f9256l) == null) {
            return z;
        }
        if ((motionEvent.getAction() == 0 && (rectFB = d0Var.b(this, new RectF())) != null && !rectFB.contains(motionEvent.getX(), motionEvent.getY())) || (i2 = d0Var.f9287e) == -1) {
            return z;
        }
        View view2 = this.x1;
        if (view2 == null || view2.getId() != i2) {
            this.x1 = findViewById(i2);
        }
        View view3 = this.x1;
        if (view3 == null) {
            return z;
        }
        float left = view3.getLeft();
        float top = this.x1.getTop();
        float right = this.x1.getRight();
        float bottom = this.x1.getBottom();
        RectF rectF = this.p1;
        rectF.set(left, top, right, bottom);
        return (!rectF.contains(motionEvent.getX(), motionEvent.getY()) || x((float) this.x1.getLeft(), (float) this.x1.getTop(), this.x1, motionEvent)) ? z : onTouchEvent(motionEvent);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        this.W = true;
        try {
            if (this.f9234a == null) {
                super.onLayout(z, i2, i3, i4, i5);
                return;
            }
            int i6 = i4 - i2;
            int i7 = i5 - i3;
            if (this.A != i6 || this.B != i7) {
                B();
                s(true);
            }
            this.A = i6;
            this.B = i7;
        } finally {
            this.W = false;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        boolean z;
        if (this.f9234a == null) {
            super.onMeasure(i2, i3);
            return;
        }
        boolean z2 = true;
        boolean z3 = (this.f9240h == i2 && this.f9241i == i3) ? false : true;
        if (this.g1) {
            this.g1 = false;
            z();
            A();
            z3 = true;
        }
        if (this.mDirtyHierarchy) {
            z3 = true;
        }
        this.f9240h = i2;
        this.f9241i = i3;
        int iG = this.f9234a.g();
        a0 a0Var = this.f9234a.f9262c;
        int i4 = a0Var == null ? -1 : a0Var.f9247c;
        u uVar = this.e1;
        if ((!z3 && iG == uVar.f9402a && i4 == uVar.b) || this.f9237e == -1) {
            if (z3) {
                super.onMeasure(i2, i3);
            }
            z = true;
        } else {
            super.onMeasure(i2, i3);
            uVar.g(this.f9234a.b(iG), this.f9234a.b(i4));
            uVar.i();
            uVar.f9402a = iG;
            uVar.b = i4;
            z = false;
        }
        if (this.N || z) {
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int iS = this.mLayoutWidget.s() + getPaddingRight() + getPaddingLeft();
            int iM = this.mLayoutWidget.m() + paddingBottom;
            int i5 = this.S;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                int i6 = this.O;
                iS = (int) ((this.U * (this.Q - i6)) + i6);
                requestLayout();
            }
            int i7 = this.T;
            if (i7 == Integer.MIN_VALUE || i7 == 0) {
                int i8 = this.P;
                iM = (int) ((this.U * (this.R - i8)) + i8);
                requestLayout();
            }
            setMeasuredDimension(iS, iM);
        }
        float fSignum = Math.signum(this.q - this.o);
        long nanoTime = getNanoTime();
        q qVar = this.b;
        float interpolation = this.o + (!(qVar instanceof androidx.constraintlayout.motion.utils.b) ? (((nanoTime - this.p) * fSignum) * 1.0E-9f) / this.f9245m : 0.0f);
        if (this.r) {
            interpolation = this.q;
        }
        if ((fSignum <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || interpolation < this.q) && (fSignum > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || interpolation > this.q)) {
            z2 = false;
        } else {
            interpolation = this.q;
        }
        if (qVar != null && !z2) {
            interpolation = this.w ? qVar.getInterpolation((nanoTime - this.f9244l) * 1.0E-9f) : qVar.getInterpolation(interpolation);
        }
        if ((fSignum > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && interpolation >= this.q) || (fSignum <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && interpolation <= this.q)) {
            interpolation = this.q;
        }
        this.U = interpolation;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator = this.f9235c;
        if (interpolator != null) {
            interpolation = interpolator.getInterpolation(interpolation);
        }
        float f2 = interpolation;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            p pVar = (p) this.f9243k.get(childAt);
            if (pVar != null) {
                pVar.d(f2, nanoTime2, childAt, this.V);
            }
        }
        if (this.N) {
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f2, float f3, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f2, float f3) {
        return false;
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        d0 d0Var;
        b0 b0Var = this.f9234a;
        if (b0Var != null) {
            boolean zIsRtl = isRtl();
            b0Var.p = zIsRtl;
            a0 a0Var = b0Var.f9262c;
            if (a0Var == null || (d0Var = a0Var.f9256l) == null) {
                return;
            }
            d0Var.c(zIsRtl);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r11v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v0 ??, new type: androidx.constraintlayout.motion.widget.MotionLayout
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v0 ??, new type: androidx.constraintlayout.motion.widget.MotionLayout
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v64 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v64 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v65 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v65 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v68 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v68 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v71 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v71 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v62 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    @Override // android.view.View
    public final boolean onTouchEvent(android.view.MotionEvent r31) {
        /*
            Method dump skipped, instruction units count: 1993
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void parseLayoutDescription(int i2) {
        this.mConstraintLayoutSpec = null;
    }

    public final void q(float f2) {
        b0 b0Var = this.f9234a;
        if (b0Var == null) {
            return;
        }
        float f3 = this.o;
        float f4 = this.n;
        if (f3 != f4 && this.r) {
            this.o = f4;
        }
        float f5 = this.o;
        if (f5 == f2) {
            return;
        }
        this.w = false;
        this.q = f2;
        a0 a0Var = b0Var.f9262c;
        this.f9245m = (a0Var != null ? a0Var.f9252h : b0Var.f9269j) / 1000.0f;
        setProgress(f2);
        this.b = null;
        this.f9235c = this.f9234a.d();
        this.r = false;
        this.f9244l = getNanoTime();
        this.s = true;
        this.n = f5;
        this.o = f5;
        invalidate();
    }

    public final void r(boolean z) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            p pVar = (p) this.f9243k.get(getChildAt(i2));
            if (pVar != null && "button".equals(in.swiggy.android.widgetlist.menufooter.di.a.y(pVar.b)) && pVar.A != null) {
                int i3 = 0;
                while (true) {
                    m[] mVarArr = pVar.A;
                    if (i3 < mVarArr.length) {
                        mVarArr[i3].g(pVar.b, z ? -100.0f : 100.0f);
                        i3++;
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        b0 b0Var;
        a0 a0Var;
        if (!this.N && this.f9238f == -1 && (b0Var = this.f9234a) != null && (a0Var = b0Var.f9262c) != null) {
            int i2 = a0Var.q;
            if (i2 == 0) {
                return;
            }
            if (i2 == 2) {
                int childCount = getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    ((p) this.f9243k.get(getChildAt(i3))).f9376d = true;
                }
                return;
            }
        }
        super.requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:127:0x01da  */
    /* JADX WARN: Code duplicated, block: B:129:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:143:0x020e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0182 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00db A[PHI: r3
  0x00db: PHI (r3v50 float) = (r3v49 float), (r3v51 float), (r3v51 float) binds: [B:47:0x00a9, B:58:0x00cf, B:60:0x00d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x0106  */
    /* JADX WARN: Code duplicated, block: B:74:0x010d  */
    /* JADX WARN: Code duplicated, block: B:86:0x012b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0142  */
    /* JADX WARN: Code duplicated, block: B:90:0x0144  */
    /* JADX WARN: Code duplicated, block: B:93:0x014d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0164  */
    /* JADX WARN: Code duplicated, block: B:98:0x0173  */
    public final void s(boolean z) {
        boolean z2;
        char c2;
        int childCount;
        long nanoTime;
        Interpolator interpolator;
        float interpolation;
        Interpolator interpolator2;
        int i2;
        int i3;
        int i4;
        int i5;
        View childAt;
        p pVar;
        boolean z3;
        if (this.p == -1) {
            this.p = getNanoTime();
        }
        float f2 = this.o;
        if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f2 < 1.0f) {
            this.f9238f = -1;
        }
        boolean z4 = false;
        if (this.H || (this.s && (z || this.q != f2))) {
            float fSignum = Math.signum(this.q - f2);
            long nanoTime2 = getNanoTime();
            q qVar = this.b;
            float f3 = qVar == null ? (((nanoTime2 - this.p) * fSignum) * 1.0E-9f) / this.f9245m : 0.0f;
            float f4 = this.o + f3;
            if (this.r) {
                f4 = this.q;
            }
            if ((fSignum <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f4 < this.q) && (fSignum > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f4 > this.q)) {
                z2 = false;
            } else {
                f4 = this.q;
                this.s = false;
                z2 = true;
            }
            this.o = f4;
            this.n = f4;
            this.p = nanoTime2;
            if (qVar == null || z2) {
                this.f9236d = f3;
            } else {
                if (this.w) {
                    float interpolation2 = qVar.getInterpolation((nanoTime2 - this.f9244l) * 1.0E-9f);
                    q qVar2 = this.b;
                    androidx.constraintlayout.motion.utils.b bVar = this.x;
                    c2 = qVar2 == bVar ? bVar.f9202c.b() ? (char) 2 : (char) 1 : (char) 0;
                    this.o = interpolation2;
                    this.p = nanoTime2;
                    q qVar3 = this.b;
                    if (qVar3 != null) {
                        float fA = qVar3.a();
                        this.f9236d = fA;
                        if (Math.abs(fA) * this.f9245m <= 1.0E-5f && c2 == 2) {
                            this.s = false;
                        }
                        if (fA > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && interpolation2 >= 1.0f) {
                            this.o = 1.0f;
                            this.s = false;
                            interpolation2 = 1.0f;
                        }
                        if (fA >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || interpolation2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            f4 = interpolation2;
                        } else {
                            this.o = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            this.s = false;
                            f4 = 0.0f;
                        }
                    } else {
                        f4 = interpolation2;
                    }
                } else {
                    float interpolation3 = qVar.getInterpolation(f4);
                    q qVar4 = this.b;
                    if (qVar4 != null) {
                        this.f9236d = qVar4.a();
                    } else {
                        this.f9236d = ((qVar4.getInterpolation(f4 + f3) - interpolation3) * fSignum) / f3;
                    }
                    f4 = interpolation3;
                }
                if (Math.abs(this.f9236d) > 1.0E-5f) {
                    setState(TransitionState.MOVING);
                }
                if (c2 != 1) {
                    if ((fSignum <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f4 >= this.q) || (fSignum <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f4 <= this.q)) {
                        f4 = this.q;
                        this.s = false;
                    }
                    if (f4 < 1.0f || f4 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        this.s = false;
                        setState(TransitionState.FINISHED);
                    }
                }
                childCount = getChildCount();
                this.H = false;
                nanoTime = getNanoTime();
                this.U = f4;
                interpolator = this.f9235c;
                if (interpolator == null) {
                    interpolation = f4;
                } else {
                    interpolation = interpolator.getInterpolation(f4);
                }
                interpolator2 = this.f9235c;
                if (interpolator2 != null) {
                    float interpolation4 = interpolator2.getInterpolation((fSignum / this.f9245m) + f4);
                    this.f9236d = interpolation4;
                    this.f9236d = interpolation4 - this.f9235c.getInterpolation(f4);
                }
                for (i2 = 0; i2 < childCount; i2++) {
                    childAt = getChildAt(i2);
                    pVar = (p) this.f9243k.get(childAt);
                    if (pVar != null) {
                        this.H = pVar.d(interpolation, nanoTime, childAt, this.V) | this.H;
                    }
                }
                boolean z5 = (fSignum <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f4 >= this.q) || (fSignum <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f4 <= this.q);
                if (!this.H && !this.s && z5) {
                    setState(TransitionState.FINISHED);
                }
                if (this.N) {
                    requestLayout();
                }
                this.H = (!z5) | this.H;
                if (f4 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && (i5 = this.f9237e) != -1 && this.f9238f != i5) {
                    this.f9238f = i5;
                    this.f9234a.b(i5).a(this);
                    setState(TransitionState.FINISHED);
                    z4 = true;
                }
                if (f4 >= 1.0d) {
                    i3 = this.f9238f;
                    i4 = this.f9239g;
                    if (i3 != i4) {
                        this.f9238f = i4;
                        this.f9234a.b(i4).a(this);
                        setState(TransitionState.FINISHED);
                        z4 = true;
                    }
                }
                if (!this.H || this.s) {
                    invalidate();
                } else if ((fSignum > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f4 == 1.0f) || (fSignum < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f4 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                    setState(TransitionState.FINISHED);
                }
                if (!this.H && !this.s && ((fSignum > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f4 == 1.0f) || (fSignum < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f4 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
                    z();
                }
            }
            c2 = 0;
            if (Math.abs(this.f9236d) > 1.0E-5f) {
                setState(TransitionState.MOVING);
            }
            if (c2 != 1) {
                if (fSignum <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f4 = this.q;
                    this.s = false;
                } else {
                    f4 = this.q;
                    this.s = false;
                }
                if (f4 < 1.0f) {
                    this.s = false;
                    setState(TransitionState.FINISHED);
                } else {
                    this.s = false;
                    setState(TransitionState.FINISHED);
                }
            }
            childCount = getChildCount();
            this.H = false;
            nanoTime = getNanoTime();
            this.U = f4;
            interpolator = this.f9235c;
            if (interpolator == null) {
                interpolation = f4;
            } else {
                interpolation = interpolator.getInterpolation(f4);
            }
            interpolator2 = this.f9235c;
            if (interpolator2 != null) {
                float interpolation5 = interpolator2.getInterpolation((fSignum / this.f9245m) + f4);
                this.f9236d = interpolation5;
                this.f9236d = interpolation5 - this.f9235c.getInterpolation(f4);
            }
            while (i2 < childCount) {
                childAt = getChildAt(i2);
                pVar = (p) this.f9243k.get(childAt);
                if (pVar != null) {
                    this.H = pVar.d(interpolation, nanoTime, childAt, this.V) | this.H;
                }
            }
            if (fSignum <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            }
            if (!this.H) {
                setState(TransitionState.FINISHED);
            }
            if (this.N) {
                requestLayout();
            }
            this.H = (!z5) | this.H;
            if (f4 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                this.f9238f = i5;
                this.f9234a.b(i5).a(this);
                setState(TransitionState.FINISHED);
                z4 = true;
            }
            if (f4 >= 1.0d) {
                i3 = this.f9238f;
                i4 = this.f9239g;
                if (i3 != i4) {
                    this.f9238f = i4;
                    this.f9234a.b(i4).a(this);
                    setState(TransitionState.FINISHED);
                    z4 = true;
                }
            }
            if (this.H) {
                invalidate();
            } else {
                invalidate();
            }
            if (!this.H) {
                z();
            }
        }
        float f5 = this.o;
        if (f5 < 1.0f) {
            if (f5 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                int i6 = this.f9238f;
                int i7 = this.f9237e;
                z3 = i6 == i7 ? z4 : true;
                this.f9238f = i7;
            }
            this.g1 |= z4;
            if (z4 && !this.W) {
                requestLayout();
            }
            this.n = this.o;
        }
        int i8 = this.f9238f;
        int i9 = this.f9239g;
        z3 = i8 == i9 ? z4 : true;
        this.f9238f = i9;
        z4 = z3;
        this.g1 |= z4;
        if (z4) {
            requestLayout();
        }
        this.n = this.o;
    }

    public void setDebugMode(int i2) {
        this.u = i2;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z) {
        this.C0 = z;
    }

    public void setInteractionEnabled(boolean z) {
        this.f9242j = z;
    }

    public void setInterpolatedProgress(float f2) {
        if (this.f9234a != null) {
            setState(TransitionState.MOVING);
            Interpolator interpolatorD = this.f9234a.d();
            if (interpolatorD != null) {
                setProgress(interpolatorD.getInterpolation(f2));
                return;
            }
        }
        setProgress(f2);
    }

    public void setOnHide(float f2) {
    }

    public void setOnShow(float f2) {
    }

    public void setProgress(float f2) {
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f2 > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.c0 == null) {
                this.c0 = new w(this);
            }
            this.c0.f9409a = f2;
            return;
        }
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            if (this.o == 1.0f && this.f9238f == this.f9239g) {
                setState(TransitionState.MOVING);
            }
            this.f9238f = this.f9237e;
            if (this.o == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                setState(TransitionState.FINISHED);
            }
        } else if (f2 >= 1.0f) {
            if (this.o == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && this.f9238f == this.f9237e) {
                setState(TransitionState.MOVING);
            }
            this.f9238f = this.f9239g;
            if (this.o == 1.0f) {
                setState(TransitionState.FINISHED);
            }
        } else {
            this.f9238f = -1;
            setState(TransitionState.MOVING);
        }
        if (this.f9234a == null) {
            return;
        }
        this.r = true;
        this.q = f2;
        this.n = f2;
        this.p = -1L;
        this.f9244l = -1L;
        this.b = null;
        this.s = true;
        invalidate();
    }

    public void setScene(b0 b0Var) {
        d0 d0Var;
        this.f9234a = b0Var;
        boolean zIsRtl = isRtl();
        b0Var.p = zIsRtl;
        a0 a0Var = b0Var.f9262c;
        if (a0Var != null && (d0Var = a0Var.f9256l) != null) {
            d0Var.c(zIsRtl);
        }
        B();
    }

    public void setStartState(int i2) {
        if (isAttachedToWindow()) {
            this.f9238f = i2;
            return;
        }
        if (this.c0 == null) {
            this.c0 = new w(this);
        }
        w wVar = this.c0;
        wVar.f9410c = i2;
        wVar.f9411d = i2;
    }

    public void setState(TransitionState transitionState) {
        TransitionState transitionState2 = TransitionState.FINISHED;
        if (transitionState == transitionState2 && this.f9238f == -1) {
            return;
        }
        TransitionState transitionState3 = this.c1;
        this.c1 = transitionState;
        TransitionState transitionState4 = TransitionState.MOVING;
        if (transitionState3 == transitionState4 && transitionState == transitionState4) {
            t();
        }
        int iOrdinal = transitionState3.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 && transitionState == transitionState2) {
                u();
                return;
            }
            return;
        }
        if (transitionState == transitionState4) {
            t();
        }
        if (transitionState == transitionState2) {
            u();
        }
    }

    public void setTransition(int i2) {
        a0 a0Var;
        float f2;
        b0 b0Var = this.f9234a;
        if (b0Var != null) {
            Iterator it = b0Var.f9263d.iterator();
            do {
                if (!it.hasNext()) {
                    a0Var = null;
                    break;
                }
                a0Var = (a0) it.next();
            } while (a0Var.f9246a != i2);
            this.f9237e = a0Var.f9248d;
            this.f9239g = a0Var.f9247c;
            if (!isAttachedToWindow()) {
                if (this.c0 == null) {
                    this.c0 = new w(this);
                }
                w wVar = this.c0;
                wVar.f9410c = this.f9237e;
                wVar.f9411d = this.f9239g;
                return;
            }
            int i3 = this.f9238f;
            if (i3 == this.f9237e) {
                f2 = 0.0f;
            } else {
                f2 = i3 == this.f9239g ? 1.0f : Float.NaN;
            }
            b0 b0Var2 = this.f9234a;
            b0Var2.f9262c = a0Var;
            d0 d0Var = a0Var.f9256l;
            if (d0Var != null) {
                d0Var.c(b0Var2.p);
            }
            this.e1.g(this.f9234a.b(this.f9237e), this.f9234a.b(this.f9239g));
            B();
            if (this.o != f2) {
                if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    r(true);
                    this.f9234a.b(this.f9237e).b(this);
                } else if (f2 == 1.0f) {
                    r(false);
                    this.f9234a.b(this.f9239g).b(this);
                }
            }
            this.o = Float.isNaN(f2) ? 0.0f : f2;
            if (!Float.isNaN(f2)) {
                setProgress(f2);
            } else {
                Log.v("MotionLayout", in.swiggy.android.widgetlist.menufooter.di.a.w().concat(" transitionToStart "));
                q(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
        }
    }

    public void setTransitionDuration(int i2) {
        b0 b0Var = this.f9234a;
        if (b0Var == null) {
            Log.e("MotionLayout", "MotionScene not defined");
            return;
        }
        a0 a0Var = b0Var.f9262c;
        if (a0Var != null) {
            a0Var.f9252h = Math.max(i2, 8);
        } else {
            b0Var.f9269j = i2;
        }
    }

    public void setTransitionListener(x xVar) {
        this.t = xVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.c0 == null) {
            this.c0 = new w(this);
        }
        w wVar = this.c0;
        wVar.getClass();
        wVar.f9409a = bundle.getFloat("motion.progress");
        wVar.b = bundle.getFloat("motion.velocity");
        wVar.f9410c = bundle.getInt("motion.StartState");
        wVar.f9411d = bundle.getInt("motion.EndState");
        if (isAttachedToWindow()) {
            this.c0.a();
        }
    }

    public final void t() {
        x xVar = this.t;
        if (xVar == null || this.M == this.n) {
            return;
        }
        if (this.L != -1) {
            xVar.b(this);
        }
        this.L = -1;
        float f2 = this.n;
        this.M = f2;
        x xVar2 = this.t;
        if (xVar2 != null) {
            xVar2.a(this, this.f9237e, this.f9239g, f2);
        }
    }

    @Override // android.view.View
    public final String toString() {
        Context context = getContext();
        return in.swiggy.android.widgetlist.menufooter.di.a.x(context, this.f9237e) + "->" + in.swiggy.android.widgetlist.menufooter.di.a.x(context, this.f9239g) + " (pos:" + this.o + " Dpos/Dt:" + this.f9236d;
    }

    public final void u() {
        if (this.t != null && this.L == -1) {
            this.L = this.f9238f;
            ArrayList arrayList = this.A1;
            int iIntValue = !arrayList.isEmpty() ? ((Integer) androidx.camera.camera2.internal.l.g(1, arrayList)).intValue() : -1;
            int i2 = this.f9238f;
            if (iIntValue != i2 && i2 != -1) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        A();
        Runnable runnable = this.p0;
        if (runnable != null) {
            runnable.run();
            this.p0 = null;
        }
    }

    public final void v(int i2, float f2, float f3, float f4, float[] fArr) {
        double[] dArr;
        View viewById = getViewById(i2);
        p pVar = (p) this.f9243k.get(viewById);
        if (pVar == null) {
            Log.w("MotionLayout", "WARNING could not find view id " + (viewById == null ? androidx.camera.camera2.internal.l.i(i2, "") : viewById.getContext().getResources().getResourceName(i2)));
            return;
        }
        y yVar = pVar.f9378f;
        float[] fArr2 = pVar.v;
        float fA = pVar.a(fArr2, f2);
        in.swiggy.android.widget.list.unserviceable.restaurant.di.b[] bVarArr = pVar.f9382j;
        int i3 = 0;
        if (bVarArr != null) {
            double d2 = fA;
            bVarArr[0].t(d2, pVar.q);
            pVar.f9382j[0].r(d2, pVar.p);
            float f5 = fArr2[0];
            while (true) {
                dArr = pVar.q;
                if (i3 >= dArr.length) {
                    break;
                }
                dArr[i3] = dArr[i3] * ((double) f5);
                i3++;
            }
            androidx.constraintlayout.core.motion.utils.b bVar = pVar.f9383k;
            if (bVar != null) {
                double[] dArr2 = pVar.p;
                if (dArr2.length > 0) {
                    bVar.r(d2, dArr2);
                    pVar.f9383k.t(d2, pVar.q);
                    int[] iArr = pVar.o;
                    double[] dArr3 = pVar.q;
                    double[] dArr4 = pVar.p;
                    yVar.getClass();
                    y.e(f3, f4, fArr, iArr, dArr3, dArr4);
                }
            } else {
                int[] iArr2 = pVar.o;
                double[] dArr5 = pVar.p;
                yVar.getClass();
                y.e(f3, f4, fArr, iArr2, dArr, dArr5);
            }
        } else {
            y yVar2 = pVar.f9379g;
            float f6 = yVar2.f9416e - yVar.f9416e;
            float f7 = yVar2.f9417f - yVar.f9417f;
            float f8 = yVar2.f9418g - yVar.f9418g;
            float f9 = (yVar2.f9419h - yVar.f9419h) + f7;
            fArr[0] = ((f8 + f6) * f3) + ((1.0f - f3) * f6);
            fArr[1] = (f9 * f4) + ((1.0f - f4) * f7);
        }
        viewById.getY();
    }

    public final androidx.constraintlayout.widget.q w(int i2) {
        b0 b0Var = this.f9234a;
        if (b0Var == null) {
            return null;
        }
        return b0Var.b(i2);
    }

    public final boolean x(float f2, float f3, View view, MotionEvent motionEvent) {
        boolean z;
        boolean zOnTouchEvent;
        if (!(view instanceof ViewGroup)) {
            z = false;
            break;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                z = false;
                break;
            }
            View childAt = viewGroup.getChildAt(childCount);
            if (x((childAt.getLeft() + f2) - view.getScrollX(), (childAt.getTop() + f3) - view.getScrollY(), childAt, motionEvent)) {
                z = true;
                break;
            }
            childCount--;
        }
        if (!z) {
            float right = (view.getRight() + f2) - view.getLeft();
            float bottom = (view.getBottom() + f3) - view.getTop();
            RectF rectF = this.p1;
            rectF.set(f2, f3, right, bottom);
            if (motionEvent.getAction() != 0 || rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                float f4 = -f2;
                float f5 = -f3;
                Matrix matrix = view.getMatrix();
                if (matrix.isIdentity()) {
                    motionEvent.offsetLocation(f4, f5);
                    zOnTouchEvent = view.onTouchEvent(motionEvent);
                    motionEvent.offsetLocation(-f4, -f5);
                } else {
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(f4, f5);
                    if (this.y1 == null) {
                        this.y1 = new Matrix();
                    }
                    matrix.invert(this.y1);
                    motionEventObtain.transform(this.y1);
                    zOnTouchEvent = view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (zOnTouchEvent) {
                    return true;
                }
            }
        }
        return z;
    }

    public final void y(AttributeSet attributeSet) {
        b0 b0Var;
        C1 = isInEditMode();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.u.MotionLayout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z = true;
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == androidx.constraintlayout.widget.u.MotionLayout_layoutDescription) {
                    this.f9234a = new b0(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == androidx.constraintlayout.widget.u.MotionLayout_currentState) {
                    this.f9238f = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == androidx.constraintlayout.widget.u.MotionLayout_motionProgress) {
                    this.q = typedArrayObtainStyledAttributes.getFloat(index, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    this.s = true;
                } else if (index == androidx.constraintlayout.widget.u.MotionLayout_applyMotionScene) {
                    z = typedArrayObtainStyledAttributes.getBoolean(index, z);
                } else if (index == androidx.constraintlayout.widget.u.MotionLayout_showPaths) {
                    if (this.u == 0) {
                        this.u = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == androidx.constraintlayout.widget.u.MotionLayout_motionDebug) {
                    this.u = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (this.f9234a == null) {
                Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
            }
            if (!z) {
                this.f9234a = null;
            }
        }
        if (this.u != 0) {
            b0 b0Var2 = this.f9234a;
            if (b0Var2 == null) {
                Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            } else {
                int iG = b0Var2.g();
                b0 b0Var3 = this.f9234a;
                androidx.constraintlayout.widget.q qVarB = b0Var3.b(b0Var3.g());
                String strX = in.swiggy.android.widgetlist.menufooter.di.a.x(getContext(), iG);
                int childCount = getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = getChildAt(i3);
                    int id = childAt.getId();
                    if (id == -1) {
                        StringBuilder sbV = defpackage.w.v("CHECK: ", strX, " ALL VIEWS SHOULD HAVE ID's ");
                        sbV.append(childAt.getClass().getName());
                        sbV.append(" does not!");
                        Log.w("MotionLayout", sbV.toString());
                    }
                    if (qVarB.o(id) == null) {
                        StringBuilder sbV2 = defpackage.w.v("CHECK: ", strX, " NO CONSTRAINTS for ");
                        sbV2.append(in.swiggy.android.widgetlist.menufooter.di.a.y(childAt));
                        Log.w("MotionLayout", sbV2.toString());
                    }
                }
                Integer[] numArr = (Integer[]) qVarB.f9543g.keySet().toArray(new Integer[0]);
                int length = numArr.length;
                int[] iArr = new int[length];
                for (int i4 = 0; i4 < length; i4++) {
                    iArr[i4] = numArr[i4].intValue();
                }
                for (int i5 = 0; i5 < length; i5++) {
                    int i6 = iArr[i5];
                    String strX2 = in.swiggy.android.widgetlist.menufooter.di.a.x(getContext(), i6);
                    if (findViewById(iArr[i5]) == null) {
                        Log.w("MotionLayout", "CHECK: " + strX + " NO View matches id " + strX2);
                    }
                    if (qVarB.n(i6).f9491e.f9497d == -1) {
                        Log.w("MotionLayout", androidx.camera.camera2.internal.l.q("CHECK: ", strX, "(", strX2, ") no LAYOUT_HEIGHT"));
                    }
                    if (qVarB.n(i6).f9491e.f9496c == -1) {
                        Log.w("MotionLayout", androidx.camera.camera2.internal.l.q("CHECK: ", strX, "(", strX2, ") no LAYOUT_HEIGHT"));
                    }
                }
                SparseIntArray sparseIntArray = new SparseIntArray();
                SparseIntArray sparseIntArray2 = new SparseIntArray();
                for (a0 a0Var : this.f9234a.f9263d) {
                    if (a0Var == this.f9234a.f9262c) {
                        Log.v("MotionLayout", "CHECK: CURRENT");
                    }
                    if (a0Var.f9248d == a0Var.f9247c) {
                        Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
                    }
                    int i7 = a0Var.f9248d;
                    int i8 = a0Var.f9247c;
                    String strX3 = in.swiggy.android.widgetlist.menufooter.di.a.x(getContext(), i7);
                    String strX4 = in.swiggy.android.widgetlist.menufooter.di.a.x(getContext(), i8);
                    if (sparseIntArray.get(i7) == i8) {
                        Log.e("MotionLayout", "CHECK: two transitions with the same start and end " + strX3 + "->" + strX4);
                    }
                    if (sparseIntArray2.get(i8) == i7) {
                        Log.e("MotionLayout", "CHECK: you can't have reverse transitions" + strX3 + "->" + strX4);
                    }
                    sparseIntArray.put(i7, i8);
                    sparseIntArray2.put(i8, i7);
                    if (this.f9234a.b(i7) == null) {
                        Log.e("MotionLayout", " no such constraintSetStart " + strX3);
                    }
                    if (this.f9234a.b(i8) == null) {
                        Log.e("MotionLayout", " no such constraintSetEnd " + strX3);
                    }
                }
            }
        }
        if (this.f9238f != -1 || (b0Var = this.f9234a) == null) {
            return;
        }
        this.f9238f = b0Var.g();
        this.f9237e = this.f9234a.g();
        a0 a0Var2 = this.f9234a.f9262c;
        this.f9239g = a0Var2 != null ? a0Var2.f9247c : -1;
    }

    public final void z() {
        a0 a0Var;
        d0 d0Var;
        View viewFindViewById;
        b0 b0Var = this.f9234a;
        if (b0Var == null) {
            return;
        }
        if (b0Var.a(this.f9238f, this)) {
            requestLayout();
            return;
        }
        int i2 = this.f9238f;
        if (i2 != -1) {
            b0 b0Var2 = this.f9234a;
            ArrayList<a0> arrayList = b0Var2.f9265f;
            ArrayList<a0> arrayList2 = b0Var2.f9263d;
            for (a0 a0Var2 : arrayList2) {
                if (a0Var2.f9257m.size() > 0) {
                    Iterator it = a0Var2.f9257m.iterator();
                    while (it.hasNext()) {
                        ((z) it.next()).b(this);
                    }
                }
            }
            for (a0 a0Var3 : arrayList) {
                if (a0Var3.f9257m.size() > 0) {
                    Iterator it2 = a0Var3.f9257m.iterator();
                    while (it2.hasNext()) {
                        ((z) it2.next()).b(this);
                    }
                }
            }
            for (a0 a0Var4 : arrayList2) {
                if (a0Var4.f9257m.size() > 0) {
                    Iterator it3 = a0Var4.f9257m.iterator();
                    while (it3.hasNext()) {
                        ((z) it3.next()).a(this, i2, a0Var4);
                    }
                }
            }
            for (a0 a0Var5 : arrayList) {
                if (a0Var5.f9257m.size() > 0) {
                    Iterator it4 = a0Var5.f9257m.iterator();
                    while (it4.hasNext()) {
                        ((z) it4.next()).a(this, i2, a0Var5);
                    }
                }
            }
        }
        if (!this.f9234a.o() || (a0Var = this.f9234a.f9262c) == null || (d0Var = a0Var.f9256l) == null) {
            return;
        }
        MotionLayout motionLayout = d0Var.r;
        int i3 = d0Var.f9286d;
        if (i3 != -1) {
            viewFindViewById = motionLayout.findViewById(i3);
            if (viewFindViewById == null) {
                Log.e("TouchResponse", "cannot find TouchAnchorId @id/" + in.swiggy.android.widgetlist.menufooter.di.a.x(motionLayout.getContext(), d0Var.f9286d));
            }
        } else {
            viewFindViewById = null;
        }
        if (viewFindViewById instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById;
            nestedScrollView.setOnTouchListener(new c0(0));
            nestedScrollView.setOnScrollChangeListener(new com.moengage.core.internal.utils.a(8));
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void setState(int i2, int i3, int i4) {
        setState(TransitionState.SETUP);
        this.f9238f = i2;
        this.f9237e = -1;
        this.f9239g = -1;
        androidx.constraintlayout.widget.j jVar = this.mConstraintLayoutSpec;
        if (jVar != null) {
            jVar.b(i3, i4, i2);
            return;
        }
        b0 b0Var = this.f9234a;
        if (b0Var != null) {
            b0Var.b(i2).b(this);
        }
    }

    public MotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9235c = null;
        this.f9236d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f9237e = -1;
        this.f9238f = -1;
        this.f9239g = -1;
        this.f9240h = 0;
        this.f9241i = 0;
        this.f9242j = true;
        this.f9243k = new HashMap();
        this.f9244l = 0L;
        this.f9245m = 1.0f;
        this.n = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.o = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.q = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.s = false;
        this.u = 0;
        this.w = false;
        this.x = new androidx.constraintlayout.motion.utils.b();
        this.y = new s(this);
        this.C = false;
        this.H = false;
        this.I = 0;
        this.J = -1L;
        this.K = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.L = 0;
        this.M = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.N = false;
        this.V = new androidx.constraintlayout.core.motion.utils.e(1);
        this.W = false;
        this.p0 = null;
        new HashMap();
        this.A0 = new Rect();
        this.C0 = false;
        this.c1 = TransitionState.UNDEFINED;
        this.e1 = new u(this);
        this.g1 = false;
        this.p1 = new RectF();
        this.x1 = null;
        this.y1 = null;
        this.A1 = new ArrayList();
        y(attributeSet);
    }

    public MotionLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f9235c = null;
        this.f9236d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f9237e = -1;
        this.f9238f = -1;
        this.f9239g = -1;
        this.f9240h = 0;
        this.f9241i = 0;
        this.f9242j = true;
        this.f9243k = new HashMap();
        this.f9244l = 0L;
        this.f9245m = 1.0f;
        this.n = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.o = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.q = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.s = false;
        this.u = 0;
        this.w = false;
        this.x = new androidx.constraintlayout.motion.utils.b();
        this.y = new s(this);
        this.C = false;
        this.H = false;
        this.I = 0;
        this.J = -1L;
        this.K = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.L = 0;
        this.M = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.N = false;
        this.V = new androidx.constraintlayout.core.motion.utils.e(1);
        this.W = false;
        this.p0 = null;
        new HashMap();
        this.A0 = new Rect();
        this.C0 = false;
        this.c1 = TransitionState.UNDEFINED;
        this.e1 = new u(this);
        this.g1 = false;
        this.p1 = new RectF();
        this.x1 = null;
        this.y1 = null;
        this.A1 = new ArrayList();
        y(attributeSet);
    }

    public void setTransition(a0 a0Var) {
        d0 d0Var;
        b0 b0Var = this.f9234a;
        b0Var.f9262c = a0Var;
        if (a0Var != null && (d0Var = a0Var.f9256l) != null) {
            d0Var.c(b0Var.p);
        }
        setState(TransitionState.SETUP);
        int i2 = this.f9238f;
        a0 a0Var2 = this.f9234a.f9262c;
        if (i2 == (a0Var2 == null ? -1 : a0Var2.f9247c)) {
            this.o = 1.0f;
            this.n = 1.0f;
            this.q = 1.0f;
        } else {
            this.o = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            this.n = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            this.q = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        this.p = (a0Var.r & 1) != 0 ? -1L : getNanoTime();
        int iG = this.f9234a.g();
        b0 b0Var2 = this.f9234a;
        a0 a0Var3 = b0Var2.f9262c;
        int i3 = a0Var3 != null ? a0Var3.f9247c : -1;
        if (iG == this.f9237e && i3 == this.f9239g) {
            return;
        }
        this.f9237e = iG;
        this.f9239g = i3;
        b0Var2.n(iG, i3);
        androidx.constraintlayout.widget.q qVarB = this.f9234a.b(this.f9237e);
        androidx.constraintlayout.widget.q qVarB2 = this.f9234a.b(this.f9239g);
        u uVar = this.e1;
        uVar.g(qVarB, qVarB2);
        int i4 = this.f9237e;
        int i5 = this.f9239g;
        uVar.f9402a = i4;
        uVar.b = i5;
        uVar.i();
        B();
    }
}
