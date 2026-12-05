package in.swiggy.android.croutonFramework;

import androidx.compose.foundation.lazy.layout.v0;
import defpackage.w;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.componentkit.basecrouton.models.CroutonTypeConfig;
import in.swiggy.dls.componentkit.basecrouton.models.LeadingImageCornerSize;
import in.swiggy.dls.componentkit.basecrouton.models.LeadingImageSize;
import in.swiggy.dls.componentkit.basecrouton.models.NudgeVariant;
import in.swiggy.dls.componentkit.basecrouton.models.b0;
import in.swiggy.dls.componentkit.basecrouton.models.c0;
import in.swiggy.dls.componentkit.basecrouton.models.d;
import in.swiggy.dls.componentkit.basecrouton.models.d0;
import in.swiggy.dls.componentkit.basecrouton.models.f0;
import in.swiggy.dls.componentkit.basecrouton.models.g;
import in.swiggy.dls.componentkit.basecrouton.models.g0;
import in.swiggy.dls.componentkit.basecrouton.models.h0;
import in.swiggy.dls.componentkit.basecrouton.models.i;
import in.swiggy.dls.componentkit.basecrouton.models.i0;
import in.swiggy.dls.componentkit.basecrouton.models.k;
import in.swiggy.dls.componentkit.basecrouton.models.k0;
import in.swiggy.dls.componentkit.basecrouton.models.l;
import in.swiggy.dls.componentkit.basecrouton.models.l0;
import in.swiggy.dls.componentkit.basecrouton.models.m;
import in.swiggy.dls.componentkit.basecrouton.models.m0;
import in.swiggy.dls.componentkit.basecrouton.models.n;
import in.swiggy.dls.componentkit.basecrouton.models.n0;
import in.swiggy.dls.componentkit.basecrouton.models.o;
import in.swiggy.dls.componentkit.basecrouton.models.o0;
import in.swiggy.dls.componentkit.basecrouton.models.p;
import in.swiggy.dls.componentkit.basecrouton.models.p0;
import in.swiggy.dls.componentkit.basecrouton.models.q;
import in.swiggy.dls.componentkit.basecrouton.models.q0;
import in.swiggy.dls.componentkit.basecrouton.models.r;
import in.swiggy.dls.componentkit.basecrouton.models.r0;
import in.swiggy.dls.componentkit.basecrouton.models.u0;
import in.swiggy.dls.componentkit.f;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final i a(s sVar) {
        l0 l0Var;
        o0 o0Var;
        o0 o0Var2;
        o0 o0Var3;
        in.swiggy.dls.componentkit.basecrouton.models.a aVar;
        o0 o0Var4;
        o0 o0Var5;
        o0 o0Var6;
        o0 o0Var7;
        o0 o0Var8;
        int i2 = 4;
        Function0 function0 = null;
        if (sVar instanceof m) {
            m mVar = (m) sVar;
            e eVarJ0 = mVar.j0();
            d0 d0Var = eVarJ0 != null ? new d0(eVarJ0, LeadingImageSize.MEDIUM, LeadingImageCornerSize.MEDIUM, mVar.k0()) : null;
            String strO0 = mVar.o0();
            i0 i0Var = strO0 != null ? new i0(NudgeVariant.POCKET_HERO, strO0) : null;
            in.swiggy.dls.componentkit.basecrouton.models.a aVar2 = new in.swiggy.dls.componentkit.basecrouton.models.a(new o0(mVar.g0()), !StringsKt.T(mVar.i0()) ? new o0(mVar.i0()) : null, mVar.l0(), Integer.valueOf(f.dls_ck_button_green), 2032);
            CroutonTypeConfig croutonTypeConfigH0 = mVar.h0();
            r0 r0Var = new r0(new o0(mVar.q0(), croutonTypeConfigH0.getTitleSegmentStyles().get(0)));
            TextStyleV2 subtitleTextStyle = croutonTypeConfigH0.getSubtitleTextStyle();
            if (subtitleTextStyle != null) {
                String strP0 = mVar.p0();
                TextColor subtitleTextColor = croutonTypeConfigH0.getSubtitleTextColor();
                if (subtitleTextColor == null) {
                    subtitleTextColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                }
                o0Var8 = new o0(strP0, new p0(subtitleTextColor, subtitleTextStyle, croutonTypeConfigH0.getSubtitleUnderline(), null, 24));
            } else {
                o0Var8 = null;
            }
            i iVar = new i(r0Var, o0Var8, d0Var, new u0(mVar.r0(), mVar.m0(), i2), aVar2, i0Var, (n0) null, new d(null, mVar.n0(), null, null, 13), new h0(i0Var != null ? g.f80025c : in.swiggy.dls.componentkit.basecrouton.models.f.f80020c), (Icon) null, (in.swiggy.android.dls.cardcontainer.a) null, (String) null, 7744);
            if (in.swiggy.android.utils.toolargetool.d.s(iVar)) {
                return iVar;
            }
        } else if (sVar instanceof q) {
            q qVar = (q) sVar;
            String strJ0 = qVar.j0();
            f0 f0Var = strJ0 != null ? new f0(strJ0, qVar.h0(), LeadingImageSize.LARGE, null, qVar.i0()) : null;
            CroutonTypeConfig croutonTypeConfigG0 = qVar.g0();
            r0 r0Var2 = new r0(new o0(qVar.n0(), croutonTypeConfigG0.getTitleSegmentStyles().get(0)));
            TextStyleV2 subtitleTextStyle2 = croutonTypeConfigG0.getSubtitleTextStyle();
            if (subtitleTextStyle2 != null) {
                String strM0 = qVar.m0();
                TextColor subtitleTextColor2 = croutonTypeConfigG0.getSubtitleTextColor();
                if (subtitleTextColor2 == null) {
                    subtitleTextColor2 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                }
                o0Var7 = new o0(strM0, new p0(subtitleTextColor2, subtitleTextStyle2, false, null, 28));
            } else {
                o0Var7 = null;
            }
            i iVar2 = new i(r0Var2, o0Var7, f0Var, new u0(qVar.o0(), qVar.l0(), i2), (in.swiggy.dls.componentkit.basecrouton.models.a) null, (i0) null, (n0) null, new d(null, null, qVar.k0(), null, 11), (h0) null, (Icon) null, (in.swiggy.android.dls.cardcontainer.a) null, (String) null, 8048);
            if (in.swiggy.android.utils.toolargetool.d.s(iVar2)) {
                return iVar2;
            }
        } else if (sVar instanceof r) {
            r rVar = (r) sVar;
            Integer numI0 = rVar.i0();
            c0 c0Var = numI0 != null ? new c0(numI0.intValue(), null, LeadingImageSize.LARGE, null, rVar.h0(), 10) : null;
            CroutonTypeConfig croutonTypeConfigG1 = rVar.g0();
            r0 r0Var3 = new r0(new o0(rVar.m0(), croutonTypeConfigG1.getTitleSegmentStyles().get(0)));
            TextStyleV2 subtitleTextStyle3 = croutonTypeConfigG1.getSubtitleTextStyle();
            if (subtitleTextStyle3 != null) {
                String strL0 = rVar.l0();
                TextColor subtitleTextColor3 = croutonTypeConfigG1.getSubtitleTextColor();
                if (subtitleTextColor3 == null) {
                    subtitleTextColor3 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                }
                o0Var6 = new o0(strL0, new p0(subtitleTextColor3, subtitleTextStyle3, false, null, 28));
            } else {
                o0Var6 = null;
            }
            i iVar3 = new i(r0Var3, o0Var6, c0Var, new u0(rVar.n0(), rVar.k0(), i2), (in.swiggy.dls.componentkit.basecrouton.models.a) null, (i0) null, (n0) null, new d(null, null, rVar.j0(), null, 11), (h0) null, (Icon) null, (in.swiggy.android.dls.cardcontainer.a) null, (String) null, 8048);
            if (in.swiggy.android.utils.toolargetool.d.s(iVar3)) {
                return iVar3;
            }
        } else if (sVar instanceof n) {
            n nVar = (n) sVar;
            CroutonTypeConfig croutonTypeConfigG2 = nVar.g0();
            r0 r0Var4 = new r0(new o0(nVar.k0(), croutonTypeConfigG2.getTitleSegmentStyles().get(0)));
            TextStyleV2 subtitleTextStyle4 = croutonTypeConfigG2.getSubtitleTextStyle();
            if (subtitleTextStyle4 != null) {
                String strJ1 = nVar.j0();
                TextColor subtitleTextColor4 = croutonTypeConfigG2.getSubtitleTextColor();
                if (subtitleTextColor4 == null) {
                    subtitleTextColor4 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                }
                o0Var5 = new o0(strJ1, new p0(subtitleTextColor4, subtitleTextStyle4, false, null, 28));
            } else {
                o0Var5 = null;
            }
            i iVar4 = new i(r0Var4, o0Var5, (g0) null, new u0(nVar.l0(), nVar.i0(), i2), (in.swiggy.dls.componentkit.basecrouton.models.a) null, (i0) null, new m0(), new d(null, null, nVar.h0(), null, 11), (h0) null, (Icon) null, (in.swiggy.android.dls.cardcontainer.a) null, (String) null, 7988);
            if (in.swiggy.android.utils.toolargetool.d.s(iVar4)) {
                return iVar4;
            }
        } else if (sVar instanceof o) {
            o oVar = (o) sVar;
            e eVarI0 = oVar.i0();
            d0 d0Var2 = eVarI0 != null ? new d0(eVarI0, LeadingImageSize.MEDIUM, LeadingImageCornerSize.MEDIUM, oVar.j0()) : null;
            String strG0 = oVar.g0();
            if (strG0 != null) {
                aVar = new in.swiggy.dls.componentkit.basecrouton.models.a(new o0(strG0), null, oVar.k0(), Integer.valueOf(f.dls_ck_button_green), 2034);
            } else {
                aVar = null;
            }
            CroutonTypeConfig croutonTypeConfigH1 = oVar.h0();
            q0 q0Var = new q0(a0.j(new o0(oVar.n0(), croutonTypeConfigH1.getTitleSegmentStyles().get(0)), new o0(w.k(" ", oVar.o0()), croutonTypeConfigH1.getTitleSegmentStyles().get(1))));
            TextStyleV2 subtitleTextStyle5 = croutonTypeConfigH1.getSubtitleTextStyle();
            if (subtitleTextStyle5 != null) {
                String strM1 = oVar.m0();
                TextColor subtitleTextColor5 = croutonTypeConfigH1.getSubtitleTextColor();
                if (subtitleTextColor5 == null) {
                    subtitleTextColor5 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                }
                o0Var4 = new o0(strM1, new p0(subtitleTextColor5, subtitleTextStyle5, croutonTypeConfigH1.getSubtitleUnderline(), null, 24));
            } else {
                o0Var4 = null;
            }
            i iVar5 = new i(q0Var, o0Var4, d0Var2, (u0) null, aVar, (i0) null, (n0) null, new d(null, oVar.l0(), oVar.l0(), oVar.l0(), 1), (h0) null, (Icon) null, (in.swiggy.android.dls.cardcontainer.a) null, (String) null, 8040);
            if (in.swiggy.android.utils.toolargetool.d.s(iVar5)) {
                return iVar5;
            }
        } else if (sVar instanceof p) {
            p pVar = (p) sVar;
            Integer numI1 = pVar.i0();
            c0 c0Var2 = numI1 != null ? new c0(numI1.intValue(), null, LeadingImageSize.MEDIUM, LeadingImageCornerSize.MEDIUM, pVar.h0(), 2) : null;
            CroutonTypeConfig croutonTypeConfigG3 = pVar.g0();
            q0 q0Var2 = new q0(a0.j(new o0(pVar.m0(), croutonTypeConfigG3.getTitleSegmentStyles().get(0)), new o0(w.k(" ", pVar.n0()), croutonTypeConfigG3.getTitleSegmentStyles().get(1))));
            TextStyleV2 subtitleTextStyle6 = croutonTypeConfigG3.getSubtitleTextStyle();
            if (subtitleTextStyle6 != null) {
                String strL1 = pVar.l0();
                TextColor subtitleTextColor6 = croutonTypeConfigG3.getSubtitleTextColor();
                if (subtitleTextColor6 == null) {
                    subtitleTextColor6 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                }
                o0Var3 = new o0(strL1, new p0(subtitleTextColor6, subtitleTextStyle6, false, null, 28));
            } else {
                o0Var3 = null;
            }
            i iVar6 = new i(q0Var2, o0Var3, c0Var2, new u0(pVar.o0(), pVar.k0(), i2), (in.swiggy.dls.componentkit.basecrouton.models.a) null, (i0) null, (n0) null, new d(null, null, null, pVar.j0(), 7), (h0) null, (Icon) null, (in.swiggy.android.dls.cardcontainer.a) null, (String) null, 8048);
            if (in.swiggy.android.utils.toolargetool.d.s(iVar6)) {
                return iVar6;
            }
        } else {
            int i3 = 6;
            if (sVar instanceof k) {
                k kVar = (k) sVar;
                e eVarH0 = kVar.h0();
                d0 d0Var3 = eVarH0 != null ? new d0(eVarH0, LeadingImageSize.MEDIUM, LeadingImageCornerSize.MEDIUM, kVar.i0()) : null;
                CroutonTypeConfig croutonTypeConfigG4 = kVar.g0();
                r0 r0Var5 = new r0(new o0(kVar.l0(), croutonTypeConfigG4.getTitleSegmentStyles().get(0)));
                TextStyleV2 subtitleTextStyle7 = croutonTypeConfigG4.getSubtitleTextStyle();
                if (subtitleTextStyle7 != null) {
                    String strK0 = kVar.k0();
                    TextColor subtitleTextColor7 = croutonTypeConfigG4.getSubtitleTextColor();
                    if (subtitleTextColor7 == null) {
                        subtitleTextColor7 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    }
                    o0Var2 = new o0(strK0, new p0(subtitleTextColor7, subtitleTextStyle7, false, null, 28));
                } else {
                    o0Var2 = null;
                }
                i iVar7 = new i(r0Var5, o0Var2, d0Var3, new u0(kVar.m0(), function0, i3), (in.swiggy.dls.componentkit.basecrouton.models.a) null, (i0) null, (n0) null, new d(null, null, kVar.j0(), null, 11), (h0) null, (Icon) null, (in.swiggy.android.dls.cardcontainer.a) null, (String) null, 8048);
                if (in.swiggy.android.utils.toolargetool.d.s(iVar7)) {
                    return iVar7;
                }
            } else if (sVar instanceof l) {
                l lVar = (l) sVar;
                Integer numI2 = lVar.i0();
                c0 c0Var3 = numI2 != null ? new c0(numI2.intValue(), null, LeadingImageSize.SMALL, null, lVar.h0(), 10) : null;
                CroutonTypeConfig croutonTypeConfigG5 = lVar.g0();
                i iVar8 = new i(new q0(a0.j(new o0(lVar.k0(), croutonTypeConfigG5.getTitleSegmentStyles().get(0)), new o0(w.k(" ", lVar.l0()), croutonTypeConfigG5.getTitleSegmentStyles().get(1)))), (o0) null, c0Var3, new u0(lVar.m0(), function0, i3), (in.swiggy.dls.componentkit.basecrouton.models.a) null, (i0) null, (n0) null, new d(null, null, lVar.j0(), null, 11), croutonTypeConfigG5.getLayoutConfig(), (Icon) null, (in.swiggy.android.dls.cardcontainer.a) null, (String) null, 7794);
                if (in.swiggy.android.utils.toolargetool.d.s(iVar8)) {
                    return iVar8;
                }
            } else {
                if (!(sVar instanceof in.swiggy.dls.componentkit.basecrouton.models.s)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                in.swiggy.dls.componentkit.basecrouton.models.s sVar2 = (in.swiggy.dls.componentkit.basecrouton.models.s) sVar;
                CroutonTypeConfig croutonTypeConfigG6 = sVar2.g0();
                if (sVar2.h0() != null) {
                    Pair pairH0 = sVar2.h0();
                    String str = pairH0 != null ? (String) pairH0.f87263a : null;
                    if (str == null) {
                        str = "";
                    }
                    TextStyleV2 textStyleV2 = TextStyleV2.SUBHEADING1_NEUTRAL_BLACK;
                    TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                    o0 o0Var9 = new o0(str, new p0(textColor, textStyleV2, false, null, 28));
                    k0 k0Var = new k0(13);
                    k0 k0Var2 = new k0(15);
                    Pair pairH1 = sVar2.h0();
                    String str2 = pairH1 != null ? (String) pairH1.b : null;
                    l0Var = new l0(new b0(o0Var9, k0Var, k0Var2, new o0(str2 != null ? str2 : "", new p0(textColor, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, false, null, 28))), null, croutonTypeConfigG6.getEtaBackgroundDrawableRes(), sVar2.j0(), sVar2.k0());
                } else if (sVar2.i0() != null) {
                    Integer numValueOf = in.swiggy.android.croutonFramework.builders.a.f39203a[croutonTypeConfigG6.ordinal()] == 1 ? Integer.valueOf(in.swiggy.android.dls.g.darkSpringGreen) : null;
                    Integer numI3 = sVar2.i0();
                    numI3.getClass();
                    l0Var = new l0(null, new c0(numI3.intValue(), numValueOf, LeadingImageSize.MEDIUM, LeadingImageCornerSize.X_SMALL, null, 16), croutonTypeConfigG6.getEtaBackgroundDrawableRes(), sVar2.j0(), sVar2.k0());
                } else {
                    l0Var = null;
                }
                r0 r0Var6 = new r0(new o0(sVar2.o0(), croutonTypeConfigG6.getTitleSegmentStyles().get(0)));
                TextStyleV2 subtitleTextStyle8 = croutonTypeConfigG6.getSubtitleTextStyle();
                if (subtitleTextStyle8 != null) {
                    String strN0 = sVar2.n0();
                    TextColor subtitleTextColor8 = croutonTypeConfigG6.getSubtitleTextColor();
                    if (subtitleTextColor8 == null) {
                        subtitleTextColor8 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    }
                    o0Var = new o0(strN0, new p0(subtitleTextColor8, subtitleTextStyle8, false, null, 28));
                } else {
                    o0Var = null;
                }
                v0 v0VarQ0 = sVar2.q0();
                i iVar9 = new i(r0Var6, o0Var, (g0) null, v0VarQ0 != null ? new u0(v0VarQ0, sVar2.m0(), i2) : null, (in.swiggy.dls.componentkit.basecrouton.models.a) null, (i0) null, l0Var, new d(null, null, sVar2.l0(), null, 11), (h0) null, sVar2.p0(), (in.swiggy.android.dls.cardcontainer.a) null, (String) null, 7476);
                if (in.swiggy.android.utils.toolargetool.d.s(iVar9)) {
                    return iVar9;
                }
            }
        }
        return null;
    }
}
