package in.swiggy.android.instamart_tooltip_kit;

import android.graphics.RectF;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mndutils.datamodel.InstamartToolTipUrls;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import in.swiggy.dls.im.componentkit.items.tooltip.ImageTooltipConfig;
import in.swiggy.dls.im.componentkit.items.tooltip.MaxsaverrTooltipConfig;
import in.swiggy.dls.im.componentkit.items.tooltip.SwitchTooltipConfig;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f54394a;
    public final InstamartToolTipUrls b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.dls.im.componentkit.items.n0 f54395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f54396d;

    public m(in.swiggy.android.mvvm.services.k kVar, InstamartToolTipUrls instamartToolTipUrls, in.swiggy.dls.im.componentkit.items.n0 n0Var, IFeatureFlags iFeatureFlags) {
        kVar.getClass();
        instamartToolTipUrls.getClass();
        this.f54394a = kVar;
        this.b = instamartToolTipUrls;
        this.f54395c = n0Var;
        this.f54396d = iFeatureFlags;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final ToolTipConfig a(CKToolTipType cKToolTipType, CornerRadius cornerRadius) {
        String strValueOf;
        in.swiggy.dls.im.componentkit.items.a0 a0Var;
        in.swiggy.dls.im.componentkit.items.a0 a0Var2;
        cKToolTipType.getClass();
        boolean z = false;
        boolean z2 = cornerRadius != null && cornerRadius.a();
        int i2 = l.f54372a[cKToolTipType.ordinal()];
        InstamartToolTipUrls instamartToolTipUrls = this.b;
        in.swiggy.android.mvvm.services.k kVar = this.f54394a;
        switch (i2) {
            case 1:
                z0 z0VarB = a1.f54317a.b(this.f54396d);
                if (z0VarB != null) {
                    String str = instamartToolTipUrls.f57100g;
                    String str2 = !StringsKt.T(str) ? str : null;
                    String str3 = instamartToolTipUrls.f57101h;
                    String str4 = !StringsKt.T(str3) ? str3 : null;
                    if (str2 != null && str4 != null) {
                        kVar.getClass();
                        float fS = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_5dp);
                        RectF rectF = new RectF();
                        float f2 = -fS;
                        rectF.left = f2;
                        rectF.top = f2;
                        rectF.right = fS;
                        rectF.bottom = fS;
                        float fS2 = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_240dp);
                        float fS3 = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_131dp);
                        float fS4 = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_114dp);
                        float fS5 = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_29dp);
                        float fS6 = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_17dp);
                        float fS7 = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_12dp);
                        Integer numV = in.swiggy.android.dish.dishviewmodels.s.V(z0VarB.f54476d);
                        if (numV != null) {
                            int iIntValue = numV.intValue();
                            Integer numV2 = in.swiggy.android.dish.dishviewmodels.s.V(z0VarB.f54477e);
                            if (numV2 == null) {
                                com.google.gson.internal.c.t("Required value was null.");
                                return null;
                            }
                            int iIntValue2 = numV2.intValue();
                            Integer numV3 = in.swiggy.android.dish.dishviewmodels.s.V(z0VarB.f54478f);
                            if (numV3 == null) {
                                com.google.gson.internal.c.t("Required value was null.");
                                return null;
                            }
                            int iIntValue3 = numV3.intValue();
                            float fS8 = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_20dp);
                            float fS9 = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_32dp);
                            String str5 = z0VarB.b;
                            float fS10 = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_10dp);
                            return new SwitchTooltipConfig(fS2, fS3, fS4, fS5, fS6, fS7, iIntValue, iIntValue2, iIntValue3, fS8, fS9, str4, str5, str2, true, rectF, null, null, null, null, null, null, new CornerRadius(Float.valueOf(fS10), Float.valueOf(fS10), Float.valueOf(fS10), Float.valueOf(fS10)));
                        }
                        com.google.gson.internal.c.t("Required value was null.");
                    }
                }
                return null;
            case 2:
                float fS11 = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_240dp);
                float fS12 = (float) (((double) kVar.s(in.swiggy.android.commonsui.ui.g.dimen_240dp)) / 1.92d);
                String str6 = instamartToolTipUrls.f57096c;
                in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f54395c;
                if (n0Var == null || (a0Var2 = n0Var.N) == null || (strValueOf = String.valueOf(a0Var2.b)) == null) {
                    strValueOf = "";
                }
                String str7 = strValueOf;
                if (n0Var != null && (a0Var = n0Var.N) != null) {
                    z = a0Var.f83752d;
                }
                return new MaxsaverrTooltipConfig(fS11, fS12, str6, true, new RectF(1.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), str7, z, null, null, null, null, null, null);
            case 3:
                float f3 = -3.0f;
                float f4 = 1.5f;
                float fS13 = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_240dp);
                float fS14 = (float) (((double) kVar.s(in.swiggy.android.commonsui.ui.g.dimen_240dp)) / 1.528d);
                String str8 = instamartToolTipUrls.b;
                if (z2) {
                    f4 = 0.0f;
                }
                if (z2) {
                    f3 = 0.0f;
                }
                return new ImageTooltipConfig(fS13, fS14, str8, z2, cornerRadius, new RectF(f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), null, null, 4032);
            case 4:
                float fS15 = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_240dp);
                float fS16 = (float) (((double) kVar.s(in.swiggy.android.commonsui.ui.g.dimen_240dp)) / 1.528d);
                float f5 = -3.0f;
                String str9 = instamartToolTipUrls.f57095a;
                float f6 = 1.5f;
                if (z2) {
                    f6 = 0.0f;
                }
                if (z2) {
                    f5 = 0.0f;
                }
                return new ImageTooltipConfig(fS15, fS16, str9, z2, cornerRadius, new RectF(f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), null, null, 4032);
            case 5:
                float fQ = kVar.q() * 0.8f;
                return new ImageTooltipConfig(fQ, (float) (((double) fQ) / 3.8502d), instamartToolTipUrls.f57097d, true, null, new RectF(1.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), null, null, 4048);
            case 6:
                String str10 = instamartToolTipUrls.f57098e;
                float fS17 = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_208dp);
                return new ImageTooltipConfig(fS17, (456.0f * fS17) / 624.0f, str10, true, null, new RectF(1.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), null, null, 4048);
            case 7:
                String str11 = instamartToolTipUrls.f57099f;
                float fS18 = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_208dp);
                return new ImageTooltipConfig(fS18, (414.0f * fS18) / 624.0f, str11, true, null, new RectF(1.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), null, null, 4048);
            default:
                return null;
        }
    }

    public /* synthetic */ m(in.swiggy.android.mvvm.services.k kVar, InstamartToolTipUrls instamartToolTipUrls, in.swiggy.dls.im.componentkit.items.n0 n0Var, int i2) {
        this(kVar, instamartToolTipUrls, (i2 & 4) != 0 ? null : n0Var, (IFeatureFlags) null);
    }
}
