package in.swiggy.dls.componentkit.menuitem.dishtagitem;

import androidx.databinding.ObservableField;
import androidx.work.impl.model.p;
import in.swiggy.android.dls.imageloading.g;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.dls.common_component_kit.model.l;
import in.swiggy.dls.componentkit.menuitem.n;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f81041a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f81042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f81043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f81044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f81045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f81046g;

    public c(h hVar, g gVar) {
        hVar.getClass();
        gVar.getClass();
        this.f81041a = hVar;
        this.b = gVar;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f81042c = new ObservableField(fValueOf);
        this.f81043d = new ObservableField(fValueOf);
        this.f81044e = new ObservableField("");
        this.f81045f = new ObservableField(new l(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15));
        this.f81046g = new ObservableField(Boolean.FALSE);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f9  */
    public final void a(n nVar, BadgeViewTypeVariant badgeViewTypeVariant) {
        float f2;
        float f3;
        l lVar;
        int i2;
        int i3;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        badgeViewTypeVariant.getClass();
        ObservableField observableField = this.f81044e;
        ObservableField observableField2 = this.f81046g;
        ObservableField observableField3 = this.f81045f;
        ObservableField observableField4 = this.f81043d;
        ObservableField observableField5 = this.f81042c;
        if (nVar == null) {
            observableField4.f(fValueOf);
            observableField5.f(fValueOf);
            observableField2.f(Boolean.FALSE);
            observableField.f("");
            observableField3.f(new l(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15));
            return;
        }
        String str = nVar.f81102a;
        float f4 = nVar.b;
        if (f4 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f2 = 0.0f;
            if (!a0.j(BadgeViewTypeVariant.Dish, BadgeViewTypeVariant.Srp, BadgeViewTypeVariant.Reorder).contains(badgeViewTypeVariant)) {
            }
            observableField5.f(Float.valueOf(f4));
            f3 = nVar.f81103c;
            if (f3 == f2) {
                i3 = b.f81040a[badgeViewTypeVariant.ordinal()];
                if (i3 == 1 && i3 != 2 && i3 != 3 && i3 != 4 && i3 != 5) {
                    p.j();
                    return;
                }
                f3 = 1.0f;
            }
            observableField4.f(Float.valueOf(f3));
            lVar = nVar.f81104d;
            if (lVar != null || !a0.j(BadgeViewTypeVariant.Dish, BadgeViewTypeVariant.Srp, BadgeViewTypeVariant.Reorder).contains(badgeViewTypeVariant)) {
                i2 = b.f81040a[badgeViewTypeVariant.ordinal()];
                if (i2 != 1 || i2 == 2) {
                    float f5 = f2;
                    lVar = new l(f5, 8.0f, 8.0f, f5);
                } else if (i2 == 3) {
                    float f6 = f2;
                    lVar = new l(f6, 6.0f, 6.0f, f6);
                } else if (i2 == 4) {
                    float f7 = f2;
                    lVar = new l(f7, 12.0f, 12.0f, f7);
                } else if (i2 != 5) {
                    p.j();
                    return;
                } else {
                    float f8 = f2;
                    lVar = new l(20.0f, 12.0f, f8, f8);
                }
            }
            observableField3.f(lVar);
            observableField2.f(Boolean.valueOf(str.length() > 0));
            observableField.f(str);
        }
        f2 = 0.0f;
        int i4 = b.f81040a[badgeViewTypeVariant.ordinal()];
        if (i4 == 1) {
            f4 = 0.3077f;
        } else if (i4 == 2) {
            f4 = 0.4f;
        } else if (i4 == 3) {
            f4 = 0.34862f;
        } else if (i4 == 4) {
            f4 = 0.2073f;
        } else {
            if (i4 != 5) {
                p.j();
                return;
            }
            f4 = 0.188f;
        }
        observableField5.f(Float.valueOf(f4));
        f3 = nVar.f81103c;
        if (f3 == f2) {
            i3 = b.f81040a[badgeViewTypeVariant.ordinal()];
            if (i3 == 1) {
            }
            f3 = 1.0f;
        }
        observableField4.f(Float.valueOf(f3));
        lVar = nVar.f81104d;
        if (lVar != null) {
            i2 = b.f81040a[badgeViewTypeVariant.ordinal()];
            if (i2 != 1) {
                float f9 = f2;
                lVar = new l(f9, 8.0f, 8.0f, f9);
            } else {
                float f10 = f2;
                lVar = new l(f10, 8.0f, 8.0f, f10);
            }
        } else {
            i2 = b.f81040a[badgeViewTypeVariant.ordinal()];
            if (i2 != 1) {
                float f11 = f2;
                lVar = new l(f11, 8.0f, 8.0f, f11);
            } else {
                float f12 = f2;
                lVar = new l(f12, 8.0f, 8.0f, f12);
            }
        }
        observableField3.f(lVar);
        observableField2.f(Boolean.valueOf(str.length() > 0));
        observableField.f(str);
    }
}
