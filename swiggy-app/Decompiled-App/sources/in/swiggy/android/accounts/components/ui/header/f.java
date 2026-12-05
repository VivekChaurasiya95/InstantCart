package in.swiggy.android.accounts.components.ui.header;

import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.databinding.ObservableBoolean;
import com.facebook.internal.x;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.accounts.components.data.header.ReferAndEarnUiMode;
import in.swiggy.android.accounts.components.ui.screen.v;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.compose.screen.host.hc;
import in.swiggy.android.compose.screen.host.kc;
import in.swiggy.android.compose.screen.host.r2;
import in.swiggy.android.compose.screen.host.s0;
import in.swiggy.android.compose.screen.host.uf;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.dish.compose.kit.b0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29442a;

    public /* synthetic */ f(int i2) {
        this.f29442a = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f29442a;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    String strR = IconTextView.r(19);
                    int iJ = (int) kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.font_size_20sp);
                    ThemeColorMode themeColorMode = ThemeColorMode.Light;
                    Object objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = new in.swiggy.address.searchLocation.ui.addressComponent.e(19);
                        i0Var.t0(objU);
                    }
                    Function0 function0 = (Function0) objU;
                    Object objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = new in.swiggy.address.searchLocation.ui.addressComponent.e(20);
                        i0Var.t0(objU2);
                    }
                    t.m(new in.swiggy.android.accounts.components.data.header.t("Refer friends & earn upto ₹2500 ", "View Account Balance & Transaction History", "Did you know?", "You can get upto ₹500 Swiggy Money through Refer and Earn program.", "", function0, false, false, (Function0) objU2, strR, iJ, null, null, false, themeColorMode, null, null, 112768), null, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    String strR2 = IconTextView.r(19);
                    int iJ2 = (int) kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.commonsui.ui.g.font_size_20sp);
                    ThemeColorMode themeColorMode2 = ThemeColorMode.Light;
                    Object objU3 = i0Var2.U();
                    if (objU3 == w0Var) {
                        objU3 = new in.swiggy.address.searchLocation.ui.addressComponent.e(17);
                        i0Var2.t0(objU3);
                    }
                    Function0 function1 = (Function0) objU3;
                    Object objU4 = i0Var2.U();
                    if (objU4 == w0Var) {
                        objU4 = new in.swiggy.address.searchLocation.ui.addressComponent.e(18);
                        i0Var2.t0(objU4);
                    }
                    t.m(new in.swiggy.android.accounts.components.data.header.t("Refer friends & earn upto ₹2500 ", "View Account Balance & Transaction History", "Did you know?", "You can get upto ₹500 Swiggy Money through Refer and Earn program.", "", function1, false, false, (Function0) objU4, strR2, iJ2, null, null, false, themeColorMode2, null, null, 112768), null, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 2:
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    String strR3 = IconTextView.r(19);
                    int iJ3 = (int) kotlin.jvm.internal.m.j(i0Var3, in.swiggy.android.commonsui.ui.g.font_size_20sp);
                    swiggy.android.tejas.feature.referral.model.a aVar = new swiggy.android.tejas.feature.referral.model.a("Earn ₹100 when your friend signs up!", "https://example.com/reward_icon.png");
                    ReferAndEarnUiMode referAndEarnUiMode = ReferAndEarnUiMode.V2;
                    ThemeColorMode themeColorMode3 = ThemeColorMode.POP;
                    Object objU5 = i0Var3.U();
                    if (objU5 == w0Var) {
                        objU5 = new in.swiggy.address.searchLocation.ui.addressComponent.e(14);
                        i0Var3.t0(objU5);
                    }
                    Function0 function2 = (Function0) objU5;
                    Object objU6 = i0Var3.U();
                    if (objU6 == w0Var) {
                        objU6 = new in.swiggy.address.searchLocation.ui.addressComponent.e(15);
                        i0Var3.t0(objU6);
                    }
                    in.swiggy.android.accounts.components.data.header.t tVar = new in.swiggy.android.accounts.components.data.header.t("Refer friends & earn upto 250", "View Account Balance & Transaction History", null, null, "", function2, false, true, (Function0) objU6, strR3, iJ3, null, aVar, true, themeColorMode3, null, referAndEarnUiMode, 34828);
                    Object objU7 = i0Var3.U();
                    if (objU7 == w0Var) {
                        objU7 = new in.swiggy.address.searchLocation.ui.addressComponent.e(16);
                        i0Var3.t0(objU7);
                    }
                    t.i(tVar, (Function0) objU7, i0Var3, 48);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case 3:
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                i0 i0Var4 = (i0) mVar4;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    String strR4 = IconTextView.r(19);
                    int iJ4 = (int) kotlin.jvm.internal.m.j(i0Var4, in.swiggy.android.commonsui.ui.g.font_size_20sp);
                    ReferAndEarnUiMode referAndEarnUiMode2 = ReferAndEarnUiMode.V2;
                    ThemeColorMode themeColorMode4 = ThemeColorMode.POP;
                    Object objU8 = i0Var4.U();
                    if (objU8 == w0Var) {
                        objU8 = new in.swiggy.address.searchLocation.ui.addressComponent.e(11);
                        i0Var4.t0(objU8);
                    }
                    Function0 function3 = (Function0) objU8;
                    Object objU9 = i0Var4.U();
                    if (objU9 == w0Var) {
                        objU9 = new in.swiggy.address.searchLocation.ui.addressComponent.e(12);
                        i0Var4.t0(objU9);
                    }
                    in.swiggy.android.accounts.components.data.header.t tVar2 = new in.swiggy.android.accounts.components.data.header.t("Refer friends & earn upto ₹2500 ", "View Account Balance & Transaction History", null, null, "", function3, false, false, (Function0) objU9, strR4, iJ4, null, null, true, themeColorMode4, null, referAndEarnUiMode2, 38924);
                    Object objU10 = i0Var4.U();
                    if (objU10 == w0Var) {
                        objU10 = new in.swiggy.address.searchLocation.ui.addressComponent.e(13);
                        i0Var4.t0(objU10);
                    }
                    t.i(tVar2, (Function0) objU10, i0Var4, 48);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            case 4:
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                i0 i0Var5 = (i0) mVar5;
                if (i0Var5.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    androidx.compose.ui.q qVarG = n2.g(nVar, 84.0f);
                    int i3 = in.swiggy.android.composer.c.ic_refer;
                    swiggy.android.tejas.feature.referral.model.a aVar2 = new swiggy.android.tejas.feature.referral.model.a("", "Snacc/Refer%20&%20Win/Image%20Kit%20Assets/sparkle.png");
                    ReferAndEarnUiMode referAndEarnUiMode3 = ReferAndEarnUiMode.V3;
                    ThemeColorMode themeColorMode5 = ThemeColorMode.TOING;
                    Object objU11 = i0Var5.U();
                    if (objU11 == w0Var) {
                        objU11 = new in.swiggy.address.searchLocation.ui.addressComponent.e(21);
                        i0Var5.t0(objU11);
                    }
                    Function0 function4 = (Function0) objU11;
                    Object objU12 = i0Var5.U();
                    if (objU12 == w0Var) {
                        objU12 = new in.swiggy.address.searchLocation.ui.addressComponent.e(22);
                        i0Var5.t0(objU12);
                    }
                    in.swiggy.android.accounts.components.data.header.t tVar3 = new in.swiggy.android.accounts.components.data.header.t("Refer & Earn", "Share toing tickets to earn up to ₹1500", null, null, "", function4, false, false, (Function0) objU12, null, 20, Integer.valueOf(i3), aVar2, true, themeColorMode5, null, referAndEarnUiMode3, 33292);
                    Object objU13 = i0Var5.U();
                    if (objU13 == w0Var) {
                        objU13 = new in.swiggy.address.searchLocation.ui.addressComponent.e(10);
                        i0Var5.t0(objU13);
                    }
                    t.j(qVarG, tVar3, (Function0) objU13, i0Var5, 390, 0);
                } else {
                    i0Var5.c0();
                }
                return Unit.f87273a;
            case 5:
                ((Integer) obj2).getClass();
                v.f((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 6:
                androidx.compose.runtime.m mVar6 = (androidx.compose.runtime.m) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                i0 i0Var6 = (i0) mVar6;
                if (i0Var6.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    TextStyle textStyle = TextStyle.DISCOUNT_HEADER3_5;
                    TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                    Object objU14 = i0Var6.U();
                    if (objU14 == w0Var) {
                        objU14 = new e(8);
                        i0Var6.t0(objU14);
                    }
                    x.f("BROWSE PAST ORDERS", textStyle, textColor, androidx.compose.foundation.layout.k.n(androidx.compose.ui.semantics.r.b(nVar, false, (Function1) objU14), 16.0f, 10.0f, 16.0f, 5.0f), 0, null, 0, false, null, false, i0Var6, 438, 1008);
                } else {
                    i0Var6.c0();
                }
                return Unit.f87273a;
            case 7:
                return Unit.f87273a;
            case 8:
                return Unit.f87273a;
            case 9:
                return Unit.f87273a;
            case 10:
                return Unit.f87273a;
            case 11:
                return Unit.f87273a;
            case 12:
                ObservableBoolean observableBoolean = (ObservableBoolean) obj;
                androidx.databinding.m mVar7 = (androidx.databinding.m) obj2;
                observableBoolean.getClass();
                mVar7.getClass();
                observableBoolean.y3(mVar7);
                return Unit.f87273a;
            case 13:
                Function2 function5 = (Function2) obj;
                Function0 function6 = (Function0) obj2;
                function5.getClass();
                function6.getClass();
                if (((Boolean) function6.invoke()).booleanValue()) {
                    function5.invoke(null, Boolean.FALSE);
                }
                return Unit.f87273a;
            case 14:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.instamart.giftcard.customization.ui.n.i((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 15:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.instamart.giftcard.customization.ui.n.c((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 16:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.instamart.giftcard.customization.ui.n.b((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 17:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.instamart.print.composable.q.d((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 18:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.instamart.print.composable.q.f((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(7));
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.instamart.print.composable.q.i((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 20:
                androidx.compose.runtime.m mVar8 = (androidx.compose.runtime.m) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                i0 i0Var7 = (i0) mVar8;
                if (i0Var7.Z(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    s0.h((in.swiggy.android.widget.menu.header.compose.kit.a) ((y2) i0Var7.k(in.swiggy.android.widget.menu.header.compose.kit.b.f75487a)).getValue(), null, false, i0Var7, 0);
                } else {
                    i0Var7.c0();
                }
                return Unit.f87273a;
            case 21:
                androidx.compose.animation.l lVar = (androidx.compose.animation.l) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                lVar.getClass();
                return r2.h(lVar, r2.c(lVar, iIntValue8 != 1 ? 1 : 0));
            case 22:
                androidx.compose.animation.l lVar2 = (androidx.compose.animation.l) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                lVar2.getClass();
                return r2.i(lVar2, r2.c(lVar2, iIntValue9 != 1 ? 1 : 0));
            case 23:
                int iIntValue10 = ((Integer) obj).intValue();
                h0 h0Var = (h0) obj2;
                h0Var.getClass();
                String strK = ((c2) h0Var.f69889a.getValue()).k();
                String str = h0Var.f69891d;
                if (str != null) {
                    return str;
                }
                strK.getClass();
                if (strK.equals("paging_append_loading") || strK.equals("paging_append_error") || strK.equals("paging_terminal_footer")) {
                    return strK;
                }
                return iIntValue10 + "_" + strK;
            case 24:
                in.swiggy.android.listingkit.interfaces.t tVar4 = (in.swiggy.android.listingkit.interfaces.t) obj2;
                tVar4.getClass();
                tVar4.a0();
                return Unit.f87273a;
            case 25:
                ((Integer) obj2).getClass();
                hc.e((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 26:
                c2 c2Var = (c2) obj;
                String str2 = (String) obj2;
                c2Var.getClass();
                str2.getClass();
                b0 b0Var = c2Var instanceof b0 ? (b0) c2Var : null;
                return Boolean.valueOf(Intrinsics.e(b0Var != null ? b0Var.f70854d : null, str2));
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Integer) obj2).getClass();
                uf.a((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 28:
                ((Integer) obj).intValue();
                h0 h0Var2 = (h0) obj2;
                h0Var2.getClass();
                return kc.q(h0Var2);
            default:
                ((Integer) obj2).getClass();
                kc.h((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ f(int i2, int i3) {
        this.f29442a = i3;
    }
}
