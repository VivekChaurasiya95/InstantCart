package androidx.camera.core.impl.utils;

import android.graphics.RectF;
import android.util.Rational;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1545a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1546c;

    public a(Rational rational, Rational rational2) {
        this.f1545a = 0;
        this.f1546c = rational2 == null ? new Rational(4, 3) : rational2;
        this.b = b(rational);
    }

    public static float a(RectF rectF, RectF rectF2) {
        return (rectF.width() < rectF2.width() ? rectF.width() : rectF2.width()) * (rectF.height() < rectF2.height() ? rectF.height() : rectF2.height());
    }

    public RectF b(Rational rational) {
        float fFloatValue = rational.floatValue();
        Rational rational2 = (Rational) this.f1546c;
        if (fFloatValue == rational2.floatValue()) {
            return new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, rational2.getNumerator(), rational2.getDenominator());
        }
        return rational.floatValue() > rational2.floatValue() ? new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, rational2.getNumerator(), (rational.getDenominator() * rational2.getNumerator()) / rational.getNumerator()) : new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (rational.getNumerator() * rational2.getDenominator()) / rational.getDenominator(), rational2.getDenominator());
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i2 = this.f1545a;
        Object obj3 = this.f1546c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                Rational rational = (Rational) obj;
                Rational rational2 = (Rational) obj2;
                RectF rectF = (RectF) obj4;
                boolean z = false;
                if (rational.equals(rational2)) {
                    return 0;
                }
                RectF rectFB = b(rational);
                RectF rectFB2 = b(rational2);
                boolean z2 = rectFB.width() >= rectF.width() && rectFB.height() >= rectF.height();
                if (rectFB2.width() >= rectF.width() && rectFB2.height() >= rectF.height()) {
                    z = true;
                }
                if (z2 && z) {
                    return (int) Math.signum((rectFB.height() * rectFB.width()) - (rectFB2.height() * rectFB2.width()));
                }
                if (z2) {
                    return -1;
                }
                if (z) {
                    return 1;
                }
                return -((int) Math.signum(a(rectFB, rectF) - a(rectFB2, rectF)));
            case 1:
                com.moengage.core.internal.repository.e eVar = (com.moengage.core.internal.repository.e) ((in.swiggy.dls.do_component_kit.offerwidget.v3.d) obj4).b;
                in.swiggy.koordinates.core.e eVar2 = (in.swiggy.koordinates.core.e) obj3;
                return Double.valueOf(eVar.c(eVar2, ((in.swiggy.koordinates.core.a) obj).b)).compareTo(Double.valueOf(eVar.c(eVar2, ((in.swiggy.koordinates.core.a) obj2).b)));
            default:
                com.moengage.core.internal.repository.e eVar3 = (com.moengage.core.internal.repository.e) ((in.swiggy.android.mxn.feature.dineout.entityTile.ui.g) obj4).b;
                in.swiggy.koordinates.core.e eVar4 = (in.swiggy.koordinates.core.e) obj3;
                return Double.valueOf(eVar3.c(eVar4, ((in.swiggy.koordinates.core.a) obj).b)).compareTo(Double.valueOf(eVar3.c(eVar4, ((in.swiggy.koordinates.core.a) obj2).b)));
        }
    }

    public /* synthetic */ a(Object obj, in.swiggy.koordinates.core.e eVar, int i2) {
        this.f1545a = i2;
        this.b = obj;
        this.f1546c = eVar;
    }
}
