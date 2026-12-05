package in.swiggy.android.feature.dbbpopup.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import in.swiggy.android.commons.utils.z;
import in.swiggy.android.feature.dbbpopup.datamodel.j;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BottomToolTipCardType;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.r;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class PopupFrame extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f48384f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f48385a;
    public TailPainterType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f48386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f48387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f48388e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopupFrame(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.b = TailPainterType.DEFAULT;
        this.f48386c = LazyKt.lazy(new z(context, 4));
        this.f48387d = LazyKt.lazy(new z(context, 5));
        this.f48388e = LazyKt.lazy(new in.swiggy.android.feature.collection.compose.a(6));
        setBackgroundColor(0);
    }

    private final a getArrowTailPainter() {
        return (a) this.f48388e.getF87262a();
    }

    private final h getCbccPopupTailPainter() {
        return (h) this.f48387d.getF87262a();
    }

    private final g getPopupTailPainter() {
        return (g) this.f48386c.getF87262a();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        int i2 = f.f48409a[this.b.ordinal()];
        if (i2 == 1) {
            a arrowTailPainter = getArrowTailPainter();
            arrowTailPainter.getClass();
            if (arrowTailPainter.f48391d >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && canvas.getWidth() > 0 && canvas.getHeight() > 0) {
                j jVar = arrowTailPainter.f48390c;
                if (jVar.f48342a <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || jVar.b <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    return;
                }
                float width = canvas.getWidth();
                float height = canvas.getHeight() - arrowTailPainter.b;
                if (height < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    height = 0.0f;
                }
                RectF rectF = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width, height);
                Path path = new Path();
                path.moveTo(rectF.left, rectF.top);
                path.lineTo(rectF.right, rectF.top);
                path.lineTo(rectF.right, rectF.bottom);
                float f2 = arrowTailPainter.f48393f;
                float f3 = arrowTailPainter.f48392e;
                float f4 = rectF.right - rectF.left;
                if (f4 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f4 = 0.0f;
                }
                float f5 = arrowTailPainter.f48391d;
                float f6 = f4 - arrowTailPainter.f48390c.f48342a;
                if (f6 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f6 = 0.0f;
                }
                float fC = r.c(f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f6);
                j jVar2 = arrowTailPainter.f48390c;
                float f7 = jVar2.f48342a;
                float f8 = fC + f7;
                float f9 = (f7 / 2.0f) + fC;
                float f10 = rectF.bottom;
                float f11 = f10 + jVar2.b;
                path.lineTo(f8, f10);
                float f12 = arrowTailPainter.f48390c.f48342a;
                path.cubicTo(f8 - (f12 * f3), rectF.bottom, (f12 * f2) + f9, f11, f9, f11);
                float f13 = arrowTailPainter.f48390c.f48342a;
                float f14 = rectF.bottom;
                path.cubicTo(f9 - (f2 * f13), f11, (f13 * f3) + fC, f14, fC, f14);
                path.lineTo(rectF.left, rectF.bottom);
                path.close();
                canvas.drawPath(path, arrowTailPainter.f48389a);
                return;
            }
            return;
        }
        if (i2 != 2) {
            g popupTailPainter = getPopupTailPainter();
            popupTailPainter.getClass();
            float width2 = canvas.getWidth();
            float height2 = canvas.getHeight();
            RectF rectF2 = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width2 + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (height2 - popupTailPainter.f48411c) + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            float f15 = popupTailPainter.f48415g;
            float f16 = height2 - popupTailPainter.f48411c;
            j jVar3 = popupTailPainter.f48414f;
            RectF rectF3 = new RectF(f15, f16, jVar3.f48342a + f15, jVar3.b + f16);
            Path path2 = new Path();
            float f17 = popupTailPainter.f48412d;
            PointF pointF = new PointF(f17, rectF2.bottom - f17);
            float f18 = popupTailPainter.f48412d * 2.0f;
            RectF rectFZ = in.swiggy.android.instamart_widgets.di.b.z(pointF, f18, f18);
            PointF pointF2 = new PointF(rectFZ.left, rectFZ.bottom);
            path2.moveTo(pointF2.x, pointF2.y);
            if (popupTailPainter.f48413e) {
                path2.arcTo(rectFZ, 90.0f, 90.0f);
            }
            float f19 = popupTailPainter.f48412d;
            PointF pointF3 = new PointF(f19, f19);
            float f20 = popupTailPainter.f48412d * 2.0f;
            RectF rectFZ2 = in.swiggy.android.instamart_widgets.di.b.z(pointF3, f20, f20);
            PointF pointF4 = new PointF(rectFZ2.left, (rectFZ2.height() / 2.0f) + rectFZ2.top);
            path2.lineTo(pointF4.x, pointF4.y);
            path2.arcTo(rectFZ2, 180.0f, 90.0f);
            float f21 = rectF2.right;
            float f22 = popupTailPainter.f48412d;
            PointF pointF5 = new PointF(f21 - f22, f22);
            float f23 = popupTailPainter.f48412d * 2.0f;
            RectF rectFZ3 = in.swiggy.android.instamart_widgets.di.b.z(pointF5, f23, f23);
            PointF pointF6 = new PointF((rectFZ3.width() / 2.0f) + rectFZ3.left, rectFZ3.top);
            path2.lineTo(pointF6.x, pointF6.y);
            path2.arcTo(rectFZ3, 270.0f, 90.0f);
            float f24 = rectF2.right;
            float f25 = popupTailPainter.f48412d;
            PointF pointF7 = new PointF(f24 - f25, rectF2.bottom - f25);
            float f26 = popupTailPainter.f48412d * 2.0f;
            RectF rectFZ4 = in.swiggy.android.instamart_widgets.di.b.z(pointF7, f26, f26);
            PointF pointF8 = new PointF(rectFZ4.right, rectFZ4.bottom);
            path2.lineTo(pointF8.x, pointF8.y);
            if (popupTailPainter.f48413e) {
                path2.arcTo(rectFZ4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 90.0f);
            }
            if (popupTailPainter.f48415g > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                float f27 = new PointF(rectF3.right, rectF3.top).x;
                float f28 = popupTailPainter.f48410a;
                float f29 = 3.0f * f28;
                float f30 = f28 / 2.0f;
                List listJ = a0.j(new PointF(f27 + f29, new PointF(rectF3.right, rectF3.top).y), new PointF(new PointF(rectF3.right, rectF3.top).x + f28, new PointF(rectF3.right, rectF3.top).y), new PointF(new PointF(rectF3.right, rectF3.top).x - f30, new PointF(rectF3.right, rectF3.top).y + f28), new PointF(new PointF(rectF3.right, rectF3.top).x - f28, new PointF(rectF3.right, rectF3.top).y + f29), new PointF(in.swiggy.android.feature.egregiouscart.d.E(rectF3).x, in.swiggy.android.feature.egregiouscart.d.E(rectF3).y), new PointF(new PointF(rectF3.left, rectF3.top).x + f28, new PointF(rectF3.left, rectF3.top).y + f29), new PointF(f30 + new PointF(rectF3.left, rectF3.top).x, new PointF(rectF3.left, rectF3.top).y + f28), new PointF(new PointF(rectF3.left, rectF3.top).x - f28, new PointF(rectF3.right, rectF3.top).y), new PointF(new PointF(rectF3.left, rectF3.top).x - f29, new PointF(rectF3.left, rectF3.top).y));
                PointF pointF9 = (PointF) CollectionsKt.U(listJ);
                path2.lineTo(pointF9.x, pointF9.y);
                int size = listJ.size() - 1;
                int i3 = 0;
                while (i3 < size) {
                    PointF pointF10 = (PointF) listJ.get(i3);
                    i3++;
                    PointF pointFE0 = in.swiggy.android.feature.egregiouscart.d.e0(pointF10, (PointF) listJ.get(i3));
                    path2.quadTo(pointF10.x, pointF10.y, pointFE0.x, pointFE0.y);
                }
                PointF pointF11 = (PointF) CollectionsKt.c0(listJ);
                path2.lineTo(pointF11.x, pointF11.y);
            }
            canvas.drawPath(path2, popupTailPainter.b);
            return;
        }
        h cbccPopupTailPainter = getCbccPopupTailPainter();
        cbccPopupTailPainter.getClass();
        float width3 = canvas.getWidth();
        float height3 = canvas.getHeight();
        RectF rectF4 = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width3 + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (height3 - cbccPopupTailPainter.f48418d) + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        float f31 = cbccPopupTailPainter.f48422h;
        float f32 = height3 - cbccPopupTailPainter.f48418d;
        j jVar4 = cbccPopupTailPainter.f48421g;
        RectF rectF5 = new RectF(f31, f32, jVar4.f48342a + f31, jVar4.b + f32);
        Path path3 = new Path();
        float f33 = cbccPopupTailPainter.f48419e;
        PointF pointF12 = new PointF(f33, rectF4.bottom - f33);
        float f34 = cbccPopupTailPainter.f48419e * 2.0f;
        RectF rectFZ5 = in.swiggy.android.instamart_widgets.di.b.z(pointF12, f34, f34);
        PointF pointF13 = new PointF(rectFZ5.left, rectFZ5.bottom);
        path3.moveTo(pointF13.x, pointF13.y);
        if (cbccPopupTailPainter.f48420f) {
            path3.arcTo(rectFZ5, 90.0f, 90.0f);
        }
        float f35 = cbccPopupTailPainter.f48419e;
        PointF pointF14 = new PointF(f35, f35);
        float f36 = cbccPopupTailPainter.f48419e * 2.0f;
        RectF rectFZ6 = in.swiggy.android.instamart_widgets.di.b.z(pointF14, f36, f36);
        PointF pointF15 = new PointF(rectFZ6.left, (rectFZ6.height() / 2.0f) + rectFZ6.top);
        path3.lineTo(pointF15.x, pointF15.y);
        path3.arcTo(rectFZ6, 180.0f, 90.0f);
        float f37 = rectF4.right;
        float f38 = cbccPopupTailPainter.f48419e;
        PointF pointF16 = new PointF(f37 - f38, f38);
        float f39 = cbccPopupTailPainter.f48419e * 2.0f;
        RectF rectFZ7 = in.swiggy.android.instamart_widgets.di.b.z(pointF16, f39, f39);
        PointF pointF17 = new PointF((rectFZ7.width() / 2.0f) + rectFZ7.left, rectFZ7.top);
        path3.lineTo(pointF17.x, pointF17.y);
        path3.arcTo(rectFZ7, 270.0f, 90.0f);
        if (cbccPopupTailPainter.f48422h > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            float f40 = rectF4.right;
            float f41 = cbccPopupTailPainter.f48419e;
            PointF pointF18 = new PointF(f40 - f41, f41);
            float f42 = cbccPopupTailPainter.f48419e * 2.0f;
            float f43 = pointF18.x;
            float f44 = f42 / 2.0f;
            float f45 = pointF18.y;
            RectF rectF6 = new RectF(f43 - f44, f45 - f44, f43 + f44, f45 + f44);
            float f46 = cbccPopupTailPainter.f48416a;
            float f47 = 1.7f * f46;
            float f48 = 3.0f * f46;
            float f49 = f46 * 2.0f;
            float f50 = 1.0f * f46;
            float f51 = 3.5f * f46;
            List listJ2 = a0.j(new PointF(rectF6.right, new PointF(rectF5.right, rectF5.top).y - f48), new PointF(rectF6.right, new PointF(rectF5.right, rectF5.top).y - f49), new PointF(rectF6.right - cbccPopupTailPainter.b, new PointF(rectF5.right, rectF5.top).y - f50), new PointF(new PointF(rectF5.right, rectF5.top).x - (0.7f * f47), f50 + new PointF(rectF5.right, rectF5.top).y), new PointF(new PointF(rectF5.right, rectF5.top).x - f47, new PointF(rectF5.right, rectF5.top).y + f51), new PointF(in.swiggy.android.feature.egregiouscart.d.E(rectF5).x, in.swiggy.android.feature.egregiouscart.d.E(rectF5).y), new PointF(new PointF(rectF5.left, rectF5.top).x + f47, f51 + new PointF(rectF5.left, rectF5.top).y), new PointF((0.8f * f47) + new PointF(rectF5.left, rectF5.top).x, f49 + new PointF(rectF5.left, rectF5.top).y), new PointF(new PointF(rectF5.left, rectF5.top).x, new PointF(rectF5.left, rectF5.top).y), new PointF(new PointF(rectF5.left, rectF5.top).x - f48, new PointF(rectF5.left, rectF5.top).y));
            int size2 = listJ2.size() - 1;
            int i4 = 0;
            while (i4 < size2) {
                PointF pointF19 = (PointF) listJ2.get(i4);
                i4++;
                PointF pointFE1 = in.swiggy.android.feature.egregiouscart.d.e0(pointF19, (PointF) listJ2.get(i4));
                path3.quadTo(pointF19.x, pointF19.y, pointFE1.x, pointFE1.y);
            }
            PointF pointF20 = (PointF) CollectionsKt.c0(listJ2);
            path3.lineTo(pointF20.x, pointF20.y);
        }
        canvas.drawPath(path3, cbccPopupTailPainter.f48417c);
    }

    public final void setDataModel(@NotNull in.swiggy.android.feature.dbbpopup.datamodel.b bVar) {
        TailPainterType tailPainterType;
        bVar.getClass();
        in.swiggy.android.feature.dbbpopup.datamodel.g gVar = bVar.f48299j;
        float f2 = bVar.f48301l;
        BottomToolTipCardType bottomToolTipCardType = bVar.f48297h;
        j jVar = bVar.f48302m;
        float f3 = bVar.f48300k;
        int i2 = bVar.f48298i;
        boolean z = true;
        int i3 = gVar.b - 1;
        BannerType bannerType = bVar.f48296g;
        if (bannerType == BannerType.BG_LOTTIE && bottomToolTipCardType == BottomToolTipCardType.CARD_LARGE) {
            tailPainterType = TailPainterType.ARROW;
        } else {
            tailPainterType = i3 == gVar.f48327c ? TailPainterType.CBCC : TailPainterType.DEFAULT;
        }
        this.b = tailPainterType;
        int i4 = f.f48409a[tailPainterType.ordinal()];
        if (i4 == 1) {
            a arrowTailPainter = getArrowTailPainter();
            getArrowTailPainter().f48391d = this.f48385a;
            arrowTailPainter.f48389a.setColor(i2);
            arrowTailPainter.b = f3;
            arrowTailPainter.f48390c = jVar;
        } else if (i4 != 2) {
            g popupTailPainter = getPopupTailPainter();
            popupTailPainter.f48415g = this.f48385a;
            popupTailPainter.b.setColor(i2);
            popupTailPainter.f48412d = f2;
            if (bannerType != BannerType.OFFER_BUNDLE && bannerType != BannerType.CHURN_MANAGEMENT && bannerType != BannerType.HABIT_FORMING) {
                boolean z2 = bottomToolTipCardType == BottomToolTipCardType.CARD_SMALL || bottomToolTipCardType == BottomToolTipCardType.CARD_MEDIUM;
                int i5 = gVar.f48327c;
                boolean z3 = i5 >= 0;
                if (!com.facebook.appevents.j.C(Boolean.valueOf(i5 == 0)) || !z2 || !z3) {
                    z = false;
                }
            }
            popupTailPainter.f48413e = z;
            popupTailPainter.f48411c = f3;
            popupTailPainter.f48414f = jVar;
        } else {
            h cbccPopupTailPainter = getCbccPopupTailPainter();
            getCbccPopupTailPainter().f48422h = this.f48385a;
            cbccPopupTailPainter.f48417c.setColor(i2);
            cbccPopupTailPainter.f48419e = f2;
            cbccPopupTailPainter.f48420f = true;
            cbccPopupTailPainter.f48418d = f3;
            cbccPopupTailPainter.f48421g = jVar;
        }
        invalidate();
    }

    public final void setTailPosition(float f2) {
        this.f48385a = f2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PopupFrame(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PopupFrame(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PopupFrame(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
