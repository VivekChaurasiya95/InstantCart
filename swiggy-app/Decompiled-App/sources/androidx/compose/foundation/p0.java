package androidx.compose.foundation;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.foundation.gestures.Orientation;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4311a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4312c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EdgeEffect f4313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EdgeEffect f4314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EdgeEffect f4315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public EdgeEffect f4316g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public EdgeEffect f4317h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EdgeEffect f4318i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public EdgeEffect f4319j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public EdgeEffect f4320k;

    public p0(Context context, int i2) {
        this.f4311a = context;
        this.b = i2;
    }

    public static boolean f(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !edgeEffect.isFinished();
    }

    public static boolean g(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !((Build.VERSION.SDK_INT >= 31 ? n.b(edgeEffect) : 0.0f) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public final EdgeEffect a(Orientation orientation) {
        int i2 = Build.VERSION.SDK_INT;
        Context context = this.f4311a;
        EdgeEffect edgeEffectA = i2 >= 31 ? n.a(context) : new x0(context);
        edgeEffectA.setColor(this.b);
        if (!androidx.compose.ui.unit.m.b(this.f4312c, 0L)) {
            Orientation orientation2 = Orientation.Vertical;
            long j2 = this.f4312c;
            if (orientation == orientation2) {
                edgeEffectA.setSize((int) (j2 >> 32), (int) (j2 & 4294967295L));
                return edgeEffectA;
            }
            edgeEffectA.setSize((int) (4294967295L & j2), (int) (j2 >> 32));
        }
        return edgeEffectA;
    }

    public final EdgeEffect b() {
        EdgeEffect edgeEffect = this.f4314e;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a(Orientation.Vertical);
        this.f4314e = edgeEffectA;
        return edgeEffectA;
    }

    public final EdgeEffect c() {
        EdgeEffect edgeEffect = this.f4315f;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a(Orientation.Horizontal);
        this.f4315f = edgeEffectA;
        return edgeEffectA;
    }

    public final EdgeEffect d() {
        EdgeEffect edgeEffect = this.f4316g;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a(Orientation.Horizontal);
        this.f4316g = edgeEffectA;
        return edgeEffectA;
    }

    public final EdgeEffect e() {
        EdgeEffect edgeEffect = this.f4313d;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a(Orientation.Vertical);
        this.f4313d = edgeEffectA;
        return edgeEffectA;
    }
}
