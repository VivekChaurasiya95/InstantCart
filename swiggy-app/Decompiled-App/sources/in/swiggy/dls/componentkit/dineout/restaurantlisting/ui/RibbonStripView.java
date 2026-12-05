package in.swiggy.dls.componentkit.dineout.restaurantlisting.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.ViewOutlineProvider;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR(\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lin/swiggy/dls/componentkit/dineout/restaurantlisting/ui/RibbonStripView;", "Lin/swiggy/android/dls/textview/DlsTextView;", "", "Lin/swiggy/dls/componentkit/dineout/restaurantlisting/datamodels/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/dineout/restaurantlisting/datamodels/a;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/dineout/restaurantlisting/datamodels/a;)V", "value", "J", "Lin/swiggy/dls/componentkit/dineout/restaurantlisting/datamodels/a;", "setModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RibbonStripView extends DlsTextView {
    public String D;
    public List E;
    public final Paint F;
    public final Path G;
    public int H;
    public int I;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a model;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RibbonStripView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        Paint paint = new Paint(1);
        this.F = paint;
        this.G = new Path();
        setGravity(17);
        paint.setStyle(Paint.Style.FILL);
        setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        setClipToOutline(true);
    }

    private final void setModel(in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a aVar) {
        this.model = aVar;
        if (aVar != null) {
            setText(aVar.f80885a);
            TextColor textColor = aVar.b;
            if (textColor != null) {
                setTextColor(textColor);
            }
            this.D = aVar.f80886c;
            List list = aVar.f80887d;
            int i2 = aVar.f80888e;
            this.E = list;
            this.I = i2;
            invalidate();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float height;
        float width;
        float height2;
        float width2;
        int color;
        canvas.getClass();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        canvas.translate(-(this.H + 20), b.DEFAULT_ASPECT_RATIO);
        Path path = this.G;
        path.reset();
        path.moveTo(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO);
        float f2 = measuredWidth;
        path.lineTo(f2, b.DEFAULT_ASPECT_RATIO);
        path.lineTo(measuredWidth - this.H, measuredHeight / 2);
        float f3 = measuredHeight;
        path.lineTo(f2, f3);
        path.lineTo(b.DEFAULT_ASPECT_RATIO, f3);
        path.close();
        String str = this.D;
        int color2 = -16777216;
        Paint paint = this.F;
        if (str == null || str.length() == 0) {
            List list = this.E;
            if (list == null || !(!list.isEmpty())) {
                paint.setShader(null);
                paint.setColor(-16777216);
            } else {
                List list2 = this.E;
                if (list2 != null) {
                    List list3 = list2;
                    ArrayList arrayList = new ArrayList(b0.q(list3, 10));
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        try {
                            color = Color.parseColor((String) it.next());
                        } catch (Exception unused) {
                            color = -16777216;
                        }
                        arrayList.add(Integer.valueOf(color));
                    }
                    int[] iArrD0 = CollectionsKt.D0(arrayList);
                    GradientDrawable.Orientation orientationM = in.swiggy.android.widget.instamart.grid.di.a.m(this.I);
                    orientationM.getClass();
                    switch (a.f80892a[orientationM.ordinal()]) {
                        case 1:
                            height = getHeight();
                            width = 0.0f;
                            height2 = 0.0f;
                            width2 = height2;
                            break;
                        case 2:
                            width = getWidth();
                            height = getHeight();
                            height2 = 0.0f;
                            width2 = height2;
                            break;
                        case 3:
                            width = getWidth();
                            height2 = 0.0f;
                            width2 = 0.0f;
                            height = width2;
                            break;
                        case 4:
                            width = getWidth();
                            height2 = getHeight();
                            width2 = 0.0f;
                            height = width2;
                            break;
                        case 5:
                            height2 = getHeight();
                            width = 0.0f;
                            width2 = 0.0f;
                            height = width2;
                            break;
                        case 6:
                            float height3 = getHeight();
                            width2 = getWidth();
                            height = 0.0f;
                            height2 = height3;
                            width = 0.0f;
                            break;
                        case 7:
                            width2 = getWidth();
                            width = 0.0f;
                            height2 = 0.0f;
                            height = 0.0f;
                            break;
                        default:
                            width2 = getWidth();
                            height = getHeight();
                            width = 0.0f;
                            height2 = 0.0f;
                            break;
                    }
                    RectF rectF = new RectF(width, height2, width2, height);
                    paint.setShader(new LinearGradient(rectF.left, rectF.top, rectF.right, rectF.bottom, iArrD0, (float[]) null, Shader.TileMode.CLAMP));
                }
            }
        } else {
            paint.setShader(null);
            String str2 = this.D;
            if (str2 != null) {
                try {
                    color2 = Color.parseColor(str2);
                } catch (Exception unused2) {
                }
            }
            paint.setColor(color2);
        }
        canvas.drawPath(path, paint);
        canvas.translate(this.H, b.DEFAULT_ASPECT_RATIO);
        super.onDraw(canvas);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        this.H = 20;
        setMeasuredDimension(getMeasuredWidth() + this.H + 20, getMeasuredHeight());
    }

    public void setDataModel(@NotNull in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a model) {
        model.getClass();
        setModel(model);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a m364getDataModel() {
        return this.model;
    }
}
