package in.swiggy.dls.common_component_kit.roundedhexagonwidget.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.dls.common_component_kit.model.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/dls/common_component_kit/roundedhexagonwidget/ui/RoundedHexagonFrameLayout;", "Landroid/widget/FrameLayout;", "", "Lin/swiggy/dls/common_component_kit/model/p;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getDataModel", "()Lin/swiggy/dls/common_component_kit/model/p;", "model", "", "setDataModel", "(Lin/swiggy/dls/common_component_kit/model/p;)V", "common_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RoundedHexagonFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f79755a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f79756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF[] f79757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f79758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f79759f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f79760g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f79761h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundedHexagonFrameLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(20.0f);
        this.b = paint;
        this.f79756c = new Path();
        PointF[] pointFArr = new PointF[6];
        for (int i3 = 0; i3 < 6; i3++) {
            pointFArr[i3] = new PointF();
        }
        this.f79757d = pointFArr;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.getClass();
        canvas.save();
        canvas.clipPath(this.f79756c);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDrawForeground(Canvas canvas) {
        canvas.getClass();
        super.onDrawForeground(canvas);
        canvas.drawPath(this.f79756c, this.b);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        PointF[] pointFArr;
        float[] fArr;
        int color;
        super.onSizeChanged(i2, i3, i4, i5);
        this.f79758e = i2 / 2.0f;
        this.f79759f = i3 / 2.0f;
        int iMin = Math.min(i2, i3);
        Paint paint = this.b;
        float strokeWidth = (iMin / 2.0f) - (paint.getStrokeWidth() / 2.0f);
        this.f79760g = strokeWidth;
        this.f79761h = strokeWidth * 0.2f;
        Path path = this.f79756c;
        path.reset();
        double radians = Math.toRadians(60.0d);
        double radians2 = Math.toRadians(-90.0d);
        int i6 = 0;
        while (true) {
            pointFArr = this.f79757d;
            if (i6 >= 6) {
                break;
            }
            double d2 = (((double) i6) * radians) + radians2;
            int i7 = i6;
            pointFArr[i7].set((float) ((Math.cos(d2) * ((double) this.f79760g)) + ((double) this.f79758e)), (float) ((Math.sin(d2) * ((double) this.f79760g)) + ((double) this.f79759f)));
            i6 = i7 + 1;
        }
        PointF[] pointFArr2 = new PointF[12];
        for (int i8 = 0; i8 < 12; i8++) {
            pointFArr2[i8] = new PointF();
        }
        int i9 = 0;
        while (i9 < 6) {
            PointF pointF = pointFArr[i9];
            PointF pointF2 = pointFArr[(i9 + 5) % 6];
            int i10 = i9 + 1;
            PointF pointF3 = pointFArr[i10 % 6];
            float f2 = pointF.x - pointF2.x;
            float f3 = pointF.y - pointF2.y;
            float fSqrt = (float) Math.sqrt((f3 * f3) + (f2 * f2));
            float f4 = f2 / fSqrt;
            float f5 = f3 / fSqrt;
            float f6 = pointF3.x - pointF.x;
            float f7 = pointF3.y - pointF.y;
            float fSqrt2 = (float) Math.sqrt((f7 * f7) + (f6 * f6));
            float f8 = f6 / fSqrt2;
            float f9 = f7 / fSqrt2;
            float f10 = pointF.x;
            float f11 = this.f79761h;
            float f12 = pointF.y;
            int i11 = i9 * 2;
            pointFArr2[i11] = new PointF(f10 - (f4 * f11), f12 - (f5 * f11));
            pointFArr2[i11 + 1] = new PointF((f8 * f11) + f10, (f9 * f11) + f12);
            i9 = i10;
        }
        PointF pointF4 = pointFArr2[0];
        path.moveTo(pointF4.x, pointF4.y);
        int i12 = 0;
        while (i12 < 6) {
            PointF pointF5 = pointFArr[i12];
            PointF pointF6 = pointFArr2[(i12 * 2) + 1];
            i12++;
            PointF pointF7 = pointFArr2[(i12 % 6) * 2];
            path.quadTo(pointF5.x, pointF5.y, pointF6.x, pointF6.y);
            path.lineTo(pointF7.x, pointF7.y);
        }
        path.close();
        p pVar = this.f79755a;
        List list = pVar != null ? pVar.f79678a : null;
        if (list == null || list.size() < 2) {
            paint.setStrokeWidth(b.DEFAULT_ASPECT_RATIO);
            paint.setShader(null);
            paint.setColor(0);
            return;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            try {
                color = Color.parseColor((String) it.next());
            } catch (Exception unused) {
                color = 0;
            }
            arrayList.add(Integer.valueOf(color));
        }
        int[] iArrD0 = CollectionsKt.D0(arrayList);
        if (iArrD0.length == 2) {
            fArr = new float[]{b.DEFAULT_ASPECT_RATIO, 0.5f};
        } else {
            int length = iArrD0.length;
            float[] fArr2 = new float[length];
            for (int i13 = 0; i13 < length; i13++) {
                float f13 = i13;
                int length2 = iArrD0.length - 1;
                if (length2 < 1) {
                    length2 = 1;
                }
                fArr2[i13] = f13 / length2;
            }
            fArr = fArr2;
        }
        PointF pointF8 = pointFArr[0];
        PointF pointF9 = pointFArr[4];
        paint.setShader(new LinearGradient(pointF8.x, pointF8.y, pointF9.x, pointF9.y, iArrD0, fArr, Shader.TileMode.CLAMP));
    }

    public void setDataModel(@NotNull p model) {
        model.getClass();
        if (getWidth() > 0 && getHeight() > 0) {
            onSizeChanged(getWidth(), getHeight(), getWidth(), getHeight());
            invalidate();
        }
        this.f79755a = model;
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public p m358getDataModel() {
        return this.f79755a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundedHexagonFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundedHexagonFrameLayout(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ RoundedHexagonFrameLayout(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
