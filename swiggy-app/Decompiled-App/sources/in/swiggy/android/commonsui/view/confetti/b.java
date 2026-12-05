package in.swiggy.android.commonsui.view.confetti;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.appcompat.view.menu.e;
import androidx.compose.foundation.gestures.k0;
import com.google.android.exoplayer2.upstream.c0;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.commonsui.ui.g;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Random f32769a;
    public final k0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c0 f32770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewGroup f32771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConfettiView f32772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedList f32773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f32774g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ValueAnimator f32775h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f32776i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f32777j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f32778k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f32779l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Interpolator f32780m;
    public Rect n;
    public float o;
    public float p;
    public float q;
    public float r;
    public int s;
    public float t;
    public float u;
    public Float v;
    public Float w;
    public long x;

    public b(Context context, k0 k0Var, c0 c0Var, ViewGroup viewGroup) {
        ConfettiView confettiView = new ConfettiView(context, null);
        confettiView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        confettiView.setElevation(context.getResources().getDimensionPixelOffset(g.confetti_default_elevation));
        this.f32769a = new Random();
        this.f32773f = new LinkedList();
        ArrayList arrayList = new ArrayList(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
        this.f32774g = arrayList;
        this.b = k0Var;
        this.f32770c = c0Var;
        this.f32771d = viewGroup;
        this.f32772e = confettiView;
        confettiView.f32754a = arrayList;
        confettiView.addOnAttachStateChangeListener(new e(this, 2));
        this.x = -1L;
        this.n = new Rect(0, 0, viewGroup.getWidth(), viewGroup.getHeight());
    }

    public static float b(float f2, float f3, Random random) {
        return (((random.nextFloat() * 2.0f) - 1.0f) * f3) + f2;
    }

    public final void a(int i2, long j2) {
        for (int i3 = 0; i3 < i2; i3++) {
            a aVar = (a) this.f32773f.poll();
            Random random = this.f32769a;
            if (aVar == null) {
                k0 k0Var = this.b;
                aVar = new a((Bitmap) ((ArrayList) k0Var.f3388c).get(random.nextInt(k0Var.b)));
            }
            aVar.f32762g = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            aVar.f32761f = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            aVar.f32764i = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            aVar.f32763h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            aVar.f32766k = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            aVar.f32765j = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            Float fValueOf = null;
            aVar.f32768m = null;
            aVar.f32767l = null;
            aVar.n = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            aVar.o = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            aVar.p = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            aVar.q = null;
            aVar.r = null;
            aVar.s = 0L;
            aVar.u = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            aVar.t = null;
            aVar.w = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            aVar.v = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            aVar.x = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            aVar.y = 255;
            aVar.z = false;
            aVar.A = false;
            aVar.f32760e = j2;
            float fNextFloat = random.nextFloat();
            c0 c0Var = this.f32770c;
            int i4 = c0Var.b;
            aVar.f32761f = ((c0Var.f19496d - i4) * fNextFloat) + i4;
            float fNextFloat2 = random.nextFloat();
            int i5 = c0Var.f19495c;
            aVar.f32762g = ((c0Var.f19497e - i5) * fNextFloat2) + i5;
            aVar.f32763h = b(this.o, this.p, random);
            aVar.f32764i = b(this.q, this.r, random);
            aVar.f32765j = b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, random);
            aVar.f32766k = b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, random);
            aVar.n = b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.s, random);
            aVar.o = b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, random);
            aVar.p = b(this.t, this.u, random);
            Float f2 = this.v;
            if (f2 != null) {
                fValueOf = Float.valueOf(b(f2.floatValue(), this.w.floatValue(), random));
            }
            aVar.q = fValueOf;
            aVar.s = this.x;
            aVar.t = this.f32780m;
            aVar.d(this.n);
            this.f32774g.add(aVar);
        }
    }
}
