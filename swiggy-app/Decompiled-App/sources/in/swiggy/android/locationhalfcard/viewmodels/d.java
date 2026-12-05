package in.swiggy.android.locationhalfcard.viewmodels;

import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.q;
import in.swiggy.android.mvvm.services.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55554a;
    public final /* synthetic */ f b;

    public /* synthetic */ d(f fVar, int i2) {
        this.f55554a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int iA;
        int iIntValue;
        float fN;
        int i2;
        int i3 = this.f55554a;
        f fVar = this.b;
        switch (i3) {
            case 0:
                Integer num = fVar.f55558f;
                if (num != null) {
                    return Integer.valueOf(fVar.R3().t(in.swiggy.android.dls.f.textColorHighestEmphasis, num.intValue()));
                }
                return null;
            case 1:
                Integer num2 = (Integer) fVar.p.getF87262a();
                return Integer.valueOf(num2 != null ? num2.intValue() : fVar.R3().a(in.swiggy.android.commonsui.ui.f.white));
            case 2:
                Integer num3 = (Integer) fVar.p.getF87262a();
                return Integer.valueOf(num3 != null ? num3.intValue() : fVar.R3().a(in.swiggy.android.commonsui.ui.f.white70));
            case 3:
                Integer num4 = fVar.f55558f;
                if (num4 != null) {
                    iA = fVar.R3().t(in.swiggy.android.dls.f.colorBackgroundTertiary, num4.intValue());
                } else {
                    in.swiggy.android.commons.utils.a aVar = fVar.f55564l;
                    if (aVar == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) aVar).a()) || fVar.f55557e == BusinessLine.Instamart) {
                        iA = fVar.R3().a(in.swiggy.android.dls.g.brightBlue);
                    } else {
                        in.swiggy.android.commons.utils.a aVar2 = fVar.f55564l;
                        if (aVar2 == null) {
                            Intrinsics.l("appBuildDetails");
                            throw null;
                        }
                        iA = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar2).a()) ? fVar.R3().a(in.swiggy.android.commonsui.ui.f.black100) : fVar.R3().a(in.swiggy.android.commonsui.ui.f.location_off_background);
                    }
                }
                return Integer.valueOf(iA);
            case 4:
                Integer num5 = fVar.f55558f;
                if (num5 != null) {
                    return Integer.valueOf(fVar.R3().t(in.swiggy.android.dls.f.colorBackgroundButtonPrimary, num5.intValue()));
                }
                return null;
            case 5:
                Integer num6 = fVar.f55558f;
                if (num6 != null) {
                    iIntValue = fVar.R3().t(in.swiggy.android.dls.f.textColorButtonPrimary, num6.intValue());
                } else {
                    iIntValue = ((Number) fVar.s.getF87262a()).intValue();
                }
                return Integer.valueOf(iIntValue);
            case 6:
                in.swiggy.android.commons.utils.a aVar3 = fVar.f55564l;
                if (aVar3 == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar3).a())) {
                    k kVarR3 = fVar.R3();
                    int i4 = in.swiggy.android.dls.f.cornerRadiusXS;
                    in.swiggy.android.commons.utils.a aVar4 = fVar.f55564l;
                    if (aVar4 == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar4).a();
                    appTypeA.getClass();
                    if (com.bumptech.glide.d.c0(appTypeA)) {
                        i2 = q.Theme_Swiggy_Instamart_Light;
                    } else {
                        i2 = appTypeA == AppType.Toing ? q.Theme_Swiggy_Storefront_Toing : q.Theme_Swiggy_Storefront_Light;
                    }
                    fN = kVarR3.i(i4, i2);
                } else {
                    fN = fVar.R3().n(in.swiggy.android.commonsui.ui.g.dimen_6dp);
                }
                return Float.valueOf(fN);
            default:
                fVar.f55556d.invoke(Integer.valueOf(fVar.f55565m));
                return Unit.f87273a;
        }
    }
}
