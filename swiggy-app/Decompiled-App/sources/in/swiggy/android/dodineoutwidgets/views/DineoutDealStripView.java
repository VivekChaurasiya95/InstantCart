package in.swiggy.android.dodineoutwidgets.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.z;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dodineoutwidgets.databinding.v;
import in.swiggy.android.dodineoutwidgets.e;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.Metadata;
import kotlin.collections.a0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/dodineoutwidgets/views/DineoutDealStripView;", "Landroid/widget/LinearLayout;", "", "Lin/swiggy/android/dodineoutwidgets/models/bigtile/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/android/dodineoutwidgets/models/bigtile/a;", "model", "", "setDataModel", "(Lin/swiggy/android/dodineoutwidgets/models/bigtile/a;)V", "setCompactDataModel", "do-dineout-widgets"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutDealStripView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.dodineoutwidgets.models.bigtile.a f47022a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f47023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Path f47024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f47025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f47026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f47027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f47028h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutDealStripView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = androidx.compose.ui.contentcapture.b.c(44.62f, context);
        float fC = androidx.compose.ui.contentcapture.b.c(17.0f, context);
        this.f47023c = fC;
        this.f47024d = new Path();
        this.f47025e = new RectF();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.f47026f = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        this.f47027g = paint2;
        setOrientation(0);
        setGravity(16);
        setWillNotDraw(false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(h.spacing_small);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(h.spacing_x_small);
        setPadding(dimensionPixelSize, ((int) fC) + dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
    }

    public final void a(in.swiggy.android.dodineoutwidgets.models.bigtile.a aVar) {
        invalidate();
        removeAllViews();
        int i2 = 0;
        for (Object obj : aVar.f46615a) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.dodineoutwidgets.models.bigtile.b bVar = (in.swiggy.android.dodineoutwidgets.models.bigtile.b) obj;
            if (i2 > 0) {
                DoTextInfoV2 doTextInfoV2 = bVar.f46618c;
                Context context = getContext();
                context.getClass();
                DlsTextView dlsTextView = new DlsTextView(context, null, 2, null);
                dlsTextView.setIncludeFontPadding(!this.f47028h);
                int iC = (int) androidx.compose.ui.contentcapture.b.c(4.0f, dlsTextView.getContext());
                dlsTextView.setPadding(iC, 0, iC, 0);
                androidx.compose.ui.contentcapture.b.j(dlsTextView, DoTextInfoV2.a(doTextInfoV2, "+", null, null, 14));
                addView(dlsTextView);
            }
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            int i4 = v.A;
            DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
            v vVar = (v) z.s(layoutInflaterFrom, e.do_deal_strip, this, false, null);
            vVar.getClass();
            AppCompatImageView appCompatImageView = vVar.w;
            AppCompatImageView appCompatImageView2 = vVar.x;
            DlsTextView dlsTextView2 = vVar.z;
            appCompatImageView2.getClass();
            in.swiggy.android.dls.imageloading.e eVar = bVar.f46617a;
            in.swiggy.android.dls.imageloading.e eVar2 = bVar.b;
            int i5 = 8;
            appCompatImageView2.setVisibility(eVar != null ? 0 : 8);
            in.swiggy.android.dls.imageloading.e eVar3 = bVar.f46617a;
            if (eVar3 != null) {
                in.swiggy.android.dodineoutwidgets.di.a.G(appCompatImageView2, eVar3, -1, -1, 8);
            }
            View view = vVar.y;
            view.getClass();
            view.setVisibility(bVar.f46619d ? 0 : 8);
            int iC2 = (int) androidx.compose.ui.contentcapture.b.c(this.f47028h ? 12.0f : 16.0f, getContext());
            ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
            layoutParams.width = iC2;
            layoutParams.height = iC2;
            appCompatImageView.setLayoutParams(layoutParams);
            if (eVar2 != null) {
                in.swiggy.android.dodineoutwidgets.di.a.G(appCompatImageView, eVar2, iC2, iC2, 8);
            }
            appCompatImageView.setVisibility(eVar2 != null ? 0 : 8);
            DoTextInfoV2 doTextInfoV3 = bVar.f46618c;
            DoTextInfoV2 doTextInfoV4 = doTextInfoV3.f79603d ? doTextInfoV3 : null;
            if (doTextInfoV4 != null) {
                dlsTextView2.getClass();
                androidx.compose.ui.contentcapture.b.j(dlsTextView2, doTextInfoV4);
            }
            dlsTextView2.setIncludeFontPadding(!this.f47028h);
            if (doTextInfoV4 != null) {
                i5 = 0;
            }
            dlsTextView2.setVisibility(i5);
            addView(vVar.f10142e);
            i2 = i3;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int color;
        float[] fArr;
        canvas.getClass();
        super.onDraw(canvas);
        in.swiggy.android.dodineoutwidgets.models.bigtile.a aVar = this.f47022a;
        if (aVar == null) {
            return;
        }
        CornerRadius cornerRadius = aVar.f46616c;
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        String str = aVar.b;
        if (str == null || StringsKt.T(str)) {
            color = 0;
        } else if (in.swiggy.android.dlsutils.e.h(str)) {
            try {
                color = Color.parseColor(str);
            } catch (Exception unused) {
                color = 0;
            }
        } else {
            Context context = getContext();
            context.getClass();
            color = in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dlsutils.e.f(str, "button_background_primary"));
        }
        Paint paint = this.f47026f;
        paint.setColor(color);
        boolean z = this.f47028h;
        Paint paint2 = this.f47027g;
        Path path = this.f47024d;
        if (z) {
            float width = getWidth();
            float height = getHeight();
            if (cornerRadius != null) {
                fArr = new float[]{androidx.compose.ui.contentcapture.b.c(cornerRadius.getTopLeft(), getContext()), androidx.compose.ui.contentcapture.b.c(cornerRadius.getTopLeft(), getContext()), androidx.compose.ui.contentcapture.b.c(cornerRadius.getTopRight(), getContext()), androidx.compose.ui.contentcapture.b.c(cornerRadius.getTopRight(), getContext()), androidx.compose.ui.contentcapture.b.c(cornerRadius.getBottomRight(), getContext()), androidx.compose.ui.contentcapture.b.c(cornerRadius.getBottomRight(), getContext()), androidx.compose.ui.contentcapture.b.c(cornerRadius.getBottomLeft(), getContext()), androidx.compose.ui.contentcapture.b.c(cornerRadius.getBottomLeft(), getContext())};
            } else {
                float[] fArr2 = new float[8];
                for (int i2 = 0; i2 < 8; i2++) {
                    fArr2[i2] = 0.0f;
                }
                fArr = fArr2;
            }
            RectF rectF = this.f47025e;
            rectF.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width, height);
            path.reset();
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
            paint2.setColor(654311423);
            paint2.setStrokeWidth(androidx.compose.ui.contentcapture.b.c(1.0f, getContext()));
        } else {
            float width2 = getWidth();
            float height2 = getHeight();
            float f2 = this.b;
            float f3 = f2 > width2 ? width2 : f2;
            float f4 = this.f47023c;
            float f5 = f4 > height2 ? height2 : f4;
            float fC = androidx.compose.ui.contentcapture.b.c(cornerRadius != null ? cornerRadius.getTopRight() : 0.0f, getContext());
            float fC2 = androidx.compose.ui.contentcapture.b.c(cornerRadius != null ? cornerRadius.getBottomRight() : 0.0f, getContext());
            float fC3 = androidx.compose.ui.contentcapture.b.c(cornerRadius != null ? cornerRadius.getBottomLeft() : 0.0f, getContext());
            path.reset();
            path.moveTo(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            path.cubicTo(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5 * 0.86f, f3 * 0.32f, f5, f3, f5);
            path.lineTo(width2 - fC, f5);
            path.quadTo(width2, f5, width2, f5 + fC);
            path.lineTo(width2, height2 - fC2);
            path.quadTo(width2, height2, width2 - fC2, height2);
            path.lineTo(fC3, height2);
            path.quadTo(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, height2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, height2 - fC3);
            path.lineTo(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            path.close();
        }
        canvas.drawPath(path, paint);
        if (this.f47028h) {
            canvas.drawPath(path, paint2);
        }
    }

    public final void setCompactDataModel(@NotNull in.swiggy.android.dodineoutwidgets.models.bigtile.a model) {
        model.getClass();
        this.f47022a = model;
        this.f47028h = true;
        setPadding((int) androidx.compose.ui.contentcapture.b.c(12.0f, getContext()), (int) androidx.compose.ui.contentcapture.b.c(8.0f, getContext()), (int) androidx.compose.ui.contentcapture.b.c(12.0f, getContext()), (int) androidx.compose.ui.contentcapture.b.c(8.0f, getContext()));
        a(model);
    }

    public void setDataModel(@NotNull in.swiggy.android.dodineoutwidgets.models.bigtile.a model) {
        model.getClass();
        this.f47022a = model;
        this.f47028h = false;
        int dimensionPixelSize = getResources().getDimensionPixelSize(h.spacing_small);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(h.spacing_x_small);
        setPadding(dimensionPixelSize, ((int) this.f47023c) + dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
        a(model);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.android.dodineoutwidgets.models.bigtile.a m296getDataModel() {
        return this.f47022a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DineoutDealStripView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ DineoutDealStripView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
