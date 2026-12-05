package in.swiggy.android.docombinedinventory.viewmodels.combinedinventory;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends a implements in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.cta.model.a f45817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f45818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f45819f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.dls.common_component_kit.model.k f45820g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f45821h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f45822i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(in.swiggy.android.tejas.feature.listing.cta.model.a aVar, AnalyticsData analyticsData, boolean z, in.swiggy.dls.common_component_kit.model.k kVar, int i2) {
        super(analyticsData);
        z = (i2 & 4) != 0 ? false : z;
        boolean z2 = (i2 & 8) == 0;
        kVar = (i2 & 16) != 0 ? null : kVar;
        boolean z3 = (i2 & 32) == 0;
        aVar.getClass();
        this.f45817d = aVar;
        this.f45818e = z;
        this.f45819f = z2;
        this.f45820g = kVar;
        this.f45821h = z3;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82592i.add(this);
        this.f45822i = new ObservableBoolean(false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    public final in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.b M0() {
        ButtonType buttonType;
        CtaMetaInfo meta;
        CtaMetaInfo meta2;
        in.swiggy.android.tejas.feature.listing.cta.model.a aVar = this.f45817d;
        String strD = aVar.a().d();
        CTA ctaB = aVar.a().b();
        String type = ctaB != null ? ctaB.getType() : null;
        if (type != null) {
            switch (type) {
                case "secondary":
                    buttonType = ButtonType.Secondary;
                    break;
                case "primary":
                    buttonType = ButtonType.Primary;
                    break;
                case "disabled":
                    buttonType = ButtonType.Tertiary;
                    break;
                case "positive":
                    buttonType = ButtonType.Positive;
                    break;
                default:
                    buttonType = ButtonType.Positive;
                    break;
            }
        } else {
            buttonType = ButtonType.Positive;
        }
        ButtonType buttonType2 = buttonType;
        CTA ctaB2 = aVar.a().b();
        String ctaBgColor = (ctaB2 == null || (meta2 = ctaB2.getMeta()) == null) ? null : meta2.getCtaBgColor();
        boolean z = this.f45821h;
        String str = z ? ctaBgColor : null;
        CTA ctaB3 = aVar.a().b();
        return new in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.b(strD, this.f45818e, buttonType2, str, z ? (ctaB3 == null || (meta = ctaB3.getMeta()) == null) ? null : meta.getCtaTextColor() : null, this.f45819f, this.f45820g);
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        super.onRelease();
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82592i.remove(this);
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.c
    public final void p0(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar) {
        aVar.getClass();
        this.f45822i.f(true);
    }
}
