package in.swiggy.dls.componentkit.deals;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.dls.componentkit.deals.datamodels.d;
import in.swiggy.dls.componentkit.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B/\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/dls/componentkit/deals/GradientStrokedView;", "Landroid/view/View;", "", "Lin/swiggy/dls/componentkit/deals/datamodels/d;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "getDataModel", "()Lin/swiggy/dls/componentkit/deals/datamodels/d;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/deals/datamodels/d;)V", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GradientStrokedView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f80835a;
    public final Path b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearGradient f80836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f80837d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GradientStrokedView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        context.getClass();
        this.b = new Path();
        int dimensionPixelSize = getResources().getDimensionPixelSize(e.dls_ck_dimen_2dp);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(dimensionPixelSize);
        paint.setAntiAlias(false);
        this.f80837d = paint;
    }

    public final void a(d dVar) {
        int[] iArr;
        dVar.getClass();
        float width = getWidth();
        int[] iArr2 = dVar.f80856a;
        if (iArr2.length == 1) {
            iArr = new int[]{iArr2[0], iArr2[0]};
        } else {
            if (iArr2.length == 0) {
                iArr2 = new int[]{-16777216, -16777216};
            }
            iArr = iArr2;
        }
        this.f80836c = new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        LinearGradient linearGradient = this.f80836c;
        Paint paint = this.f80837d;
        paint.setShader(linearGradient);
        Path path = this.b;
        canvas.clipPath(path);
        canvas.drawPath(path, paint);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        d dVar = this.f80835a;
        if (dVar != null) {
            a(dVar);
        }
        Path path = this.b;
        path.reset();
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        RectF rectF = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i2, i3);
        d dVar2 = this.f80835a;
        if (dVar2 != null) {
            f2 = dVar2.b;
        }
        path.addRoundRect(rectF, f2, f2, Path.Direction.CW);
    }

    public void setDataModel(@NotNull d model) {
        model.getClass();
        this.f80835a = model;
        if (model == null) {
            return;
        }
        this.f80837d.setStrokeWidth(model.f80857c);
        a(model);
        invalidate();
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public d m363getDataModel() {
        return this.f80835a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GradientStrokedView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 0, 8, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GradientStrokedView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    public /* synthetic */ GradientStrokedView(Context context, AttributeSet attributeSet, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3);
    }
}
