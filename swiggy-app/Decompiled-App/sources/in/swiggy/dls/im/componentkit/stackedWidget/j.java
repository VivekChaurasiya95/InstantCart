package in.swiggy.dls.im.componentkit.stackedWidget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.view.View;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f84311a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.dynamicanimation.animation.h f84312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.dynamicanimation.animation.h f84313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f84314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f84315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f84316g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f84317h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Path f84318i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f84319j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ ThemedImageWithTextBelowTabStrip f84320k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, ThemedImageWithTextBelowTabStrip themedImageWithTextBelowTabStrip) {
        super(context);
        context.getClass();
        this.f84320k = themedImageWithTextBelowTabStrip;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.f84316g = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(themedImageWithTextBelowTabStrip.f84273i);
        this.f84317h = paint2;
        this.f84318i = new Path();
        this.f84319j = new Path();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        LinearGradient linearGradient;
        ThemedImageWithTextBelowTabStrip themedImageWithTextBelowTabStrip = this.f84320k;
        l lVar = themedImageWithTextBelowTabStrip.f84277m;
        float f2 = themedImageWithTextBelowTabStrip.f84273i;
        canvas.getClass();
        if (this.b <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        float fMin = Math.min(themedImageWithTextBelowTabStrip.f84276l, this.b / 2.0f);
        float fMin2 = Math.min(themedImageWithTextBelowTabStrip.f84274j, fMin);
        float f3 = themedImageWithTextBelowTabStrip.f84273i;
        float height = getHeight() - f2;
        Path path = this.f84318i;
        path.reset();
        Path path2 = this.f84319j;
        path2.reset();
        float f4 = ThemedImageWithTextBelowTabStrip.w;
        in.swiggy.android.widget.list.label.di.a.E(path, this.f84311a, this.b, getWidth(), height, f3, fMin, fMin2);
        path.close();
        in.swiggy.android.widget.list.label.di.a.E(path2, this.f84311a, this.b, getWidth(), height, f3, fMin, fMin2);
        int i2 = this.f84314e;
        Paint paint = this.f84316g;
        paint.setColor(i2);
        canvas.drawPath(path, paint);
        float f5 = this.f84311a;
        canvas.drawRect(f5 - fMin2, height, f5 + this.b + fMin2, getHeight(), paint);
        int i3 = this.f84315f;
        Paint paint2 = this.f84317h;
        paint2.setColor(i3);
        paint2.setStrokeWidth(f2);
        float width = getWidth();
        float f6 = this.f84311a;
        float f7 = this.b;
        float fC = r.c(f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width);
        float fC2 = r.c(f6 + f7, fC, width);
        int width2 = lVar.getWidth();
        Integer numValueOf = Integer.valueOf(width2);
        if (width2 <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : getResources().getDisplayMetrics().widthPixels;
        float fC3 = r.c(lVar.getScrollX(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width);
        float fC4 = r.c(iIntValue + fC3, fC3, width);
        int i4 = this.f84315f;
        int i5 = 0;
        int iArgb = Color.argb(r.d((int) (Color.alpha(i4) * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), 0, 255), Color.red(i4), Color.green(i4), Color.blue(i4));
        TreeMap treeMap = new TreeMap();
        p0.m(treeMap, new Pair[0]);
        treeMap.put(Float.valueOf(fC / width), Integer.valueOf(i4));
        treeMap.put(Float.valueOf(fC2 / width), Integer.valueOf(i4));
        if (fC3 < fC) {
            treeMap.put(Float.valueOf(fC3 / width), Integer.valueOf(iArgb));
        }
        if (fC4 > fC2) {
            treeMap.put(Float.valueOf(fC4 / width), Integer.valueOf(iArgb));
        }
        if (treeMap.size() < 2) {
            paint2.setShader(null);
            linearGradient = new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new int[]{i4, i4}, (float[]) null, Shader.TileMode.CLAMP);
        } else {
            float[] fArr = new float[treeMap.size()];
            int[] iArr = new int[treeMap.size()];
            Set setEntrySet = treeMap.entrySet();
            setEntrySet.getClass();
            for (Object obj : setEntrySet) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    a0.p();
                    throw null;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                key.getClass();
                fArr[i5] = ((Number) key).floatValue();
                Object value = entry.getValue();
                value.getClass();
                iArr[i5] = ((Number) value).intValue();
                i5 = i6;
            }
            linearGradient = new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, iArr, fArr, Shader.TileMode.CLAMP);
        }
        paint2.setShader(linearGradient);
        canvas.drawPath(path2, paint2);
    }
}
