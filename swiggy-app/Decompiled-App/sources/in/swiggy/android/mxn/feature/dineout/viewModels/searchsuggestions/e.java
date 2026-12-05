package in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.container.model.ContainerBackground;
import in.swiggy.android.tejas.commons.container.model.ImageToolTip;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58697a = 1;
    public final /* synthetic */ in.swiggy.android.tejas.feature.search.suggestions.model.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BusinessLine f58698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f58699d;

    public /* synthetic */ e(in.swiggy.android.tejas.feature.search.suggestions.model.f fVar, BusinessLine businessLine, f fVar2) {
        this.b = fVar;
        this.f58698c = businessLine;
        this.f58699d = fVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ContainerBackground containerBackgroundB;
        ImageToolTip imageToolTip;
        CtaMetaInfo meta;
        String ctaImage;
        int i2 = this.f58697a;
        f fVar = this.f58699d;
        in.swiggy.android.tejas.feature.search.suggestions.model.f fVar2 = this.b;
        switch (i2) {
            case 0:
                Lazy lazy = fVar.t3;
                Lazy lazy2 = fVar.s3;
                in.swiggy.android.tejas.feature.search.suggestions.model.e eVarW = fVar2.a().w();
                String imageUrl = (eVarW == null || (containerBackgroundB = eVarW.b()) == null || (imageToolTip = containerBackgroundB.getImageToolTip()) == null) ? null : imageToolTip.getImageUrl();
                if (imageUrl == null || StringsKt.T(imageUrl)) {
                    return "";
                }
                int iIntValue = ((Number) lazy2.getF87262a()).intValue();
                BusinessLine businessLine = this.f58698c;
                return (iIntValue <= 0 || ((Number) lazy.getF87262a()).intValue() <= 0) ? ((in.swiggy.android.commons.utils.contextservice.b) fVar.P0()).A(businessLine, imageUrl) : in.swiggy.android.commons.utils.contextservice.c.l(fVar.P0(), ((Number) lazy.getF87262a()).intValue(), ((Number) lazy2.getF87262a()).intValue(), imageUrl, businessLine, 48);
            default:
                CTA ctaI = fVar2.a().I();
                if (ctaI == null || (meta = ctaI.getMeta()) == null || (ctaImage = meta.getCtaImage()) == null) {
                    return "";
                }
                BusinessLine businessLine2 = BusinessLine.Dineout;
                BusinessLine businessLine3 = this.f58698c;
                boolean z = businessLine3 == businessLine2 && fVar.a1().i();
                fVar.P0();
                int iN = fVar.U0().n(in.swiggy.android.commonsui.ui.g.dimen_28dp);
                boolean z2 = z && fVar.a1().h();
                businessLine3.getClass();
                return in.swiggy.android.commons.utils.imageutil.g.m(-1, iN, 32, businessLine3, ctaImage, false, false, z, z2);
        }
    }

    public /* synthetic */ e(in.swiggy.android.tejas.feature.search.suggestions.model.f fVar, f fVar2, BusinessLine businessLine) {
        this.b = fVar;
        this.f58699d = fVar2;
        this.f58698c = businessLine;
    }
}
