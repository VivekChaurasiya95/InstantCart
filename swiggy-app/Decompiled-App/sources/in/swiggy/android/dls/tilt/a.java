package in.swiggy.android.dls.tilt;

import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.DisplayMetrics;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.r;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.b0;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static final float[] B = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.08f, 0.15f, 0.22f, 0.3f, 0.38f, 0.45f, 0.5f, 0.55f, 0.62f, 0.7f, 0.78f, 0.85f, 0.92f, 1.0f};
    public static final float[] C = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.03f, 0.08f, 0.15f, 0.25f, 0.35f, 0.42f, 0.45f, 0.42f, 0.35f, 0.25f, 0.15f, 0.08f, 0.03f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO};
    public final int[] A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.tilt.model.a f45231a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f45232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f45233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f45234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f45235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f45236g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f45237h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f45238i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f45239j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f45240k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f45241l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f45242m;
    public float n;
    public float o;
    public float p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final float u;
    public final float v;
    public final float w;
    public final float x;
    public final float y;
    public final int[] z;

    public a(in.swiggy.android.dls.tilt.model.a aVar, float f2) {
        DisplayMetrics displayMetrics;
        aVar.getClass();
        this.f45231a = aVar;
        this.b = f2;
        this.f45232c = new Paint(1);
        this.f45233d = new Paint(1);
        this.f45234e = new Path();
        this.f45235f = new Path();
        this.f45236g = new RectF();
        float f3 = 1.0f;
        this.f45239j = 1.0f;
        this.f45242m = Float.NaN;
        this.n = Float.NaN;
        String str = (String) CollectionsKt.firstOrNull(aVar.f45259a);
        int color = -1;
        if (str != null) {
            try {
                String strX = StringsKt.X(str, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX);
                int length = strX.length();
                if (length == 6) {
                    color = Color.parseColor(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(strX));
                } else if (length == 8) {
                    color = Color.argb(Integer.parseInt(b0.I(2, strX), CharsKt.checkRadix(16)), Integer.parseInt(strX.substring(2, 4), CharsKt.checkRadix(16)), Integer.parseInt(strX.substring(4, 6), CharsKt.checkRadix(16)), Integer.parseInt(strX.substring(6, 8), CharsKt.checkRadix(16)));
                }
            } catch (Exception unused) {
            }
        }
        this.q = Color.alpha(color);
        this.r = Color.red(color);
        this.s = Color.green(color);
        this.t = Color.blue(color);
        double d2 = (float) ((((double) this.f45231a.f45261d) * 3.141592653589793d) / 180.0d);
        float f4 = -((float) Math.sin(d2));
        this.u = f4;
        float fCos = (float) Math.cos(d2);
        this.v = fCos;
        this.w = fCos;
        this.x = -f4;
        Resources system = Resources.getSystem();
        if (system != null && (displayMetrics = system.getDisplayMetrics()) != null) {
            f3 = displayMetrics.density;
        }
        this.y = f3 * 4.0f;
        this.z = new int[15];
        this.A = new int[]{0, Color.argb(20, 255, 255, 255), Color.argb(51, 255, 255, 255), Color.argb(89, 255, 255, 255), Color.argb(127, 255, 255, 255), Color.argb(166, 255, 255, 255), Color.argb(191, 255, 255, 255), -1, Color.argb(191, 255, 255, 255), Color.argb(166, 255, 255, 255), Color.argb(127, 255, 255, 255), Color.argb(89, 255, 255, 255), Color.argb(51, 255, 255, 255), Color.argb(20, 255, 255, 255), 0};
        float f5 = this.f45231a.b;
        for (int i2 = 0; i2 < 15; i2++) {
            int[] iArr = this.z;
            float f6 = C[i2];
            iArr[i2] = f6 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : Color.argb(r.d((int) (this.q * f5 * f6), 0, 255), this.r, this.s, this.t);
        }
    }

    public final boolean a(float f2, float f3, float f4) {
        if (this.f45237h == f2 && this.f45238i == f3 && this.f45239j == f4) {
            return false;
        }
        this.f45237h = f2;
        this.f45238i = f3;
        if (f4 < 1.0f) {
            f4 = 1.0f;
        }
        this.f45239j = f4;
        return true;
    }
}
