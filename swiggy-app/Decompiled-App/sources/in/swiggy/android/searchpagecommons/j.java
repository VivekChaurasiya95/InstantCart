package in.swiggy.android.searchpagecommons;

import androidx.compose.foundation.lazy.layout.r1;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.searchcommons.SearchStackBehaviour;
import in.swiggy.android.searchresults.o0;
import in.swiggy.android.searchresultskit.BackSource;
import in.swiggy.android.searchutils.SearchEntryPoint;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63851a;
    public final /* synthetic */ o b;

    public /* synthetic */ j(o oVar, int i2) {
        this.f63851a = i2;
        this.b = oVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float fS;
        int iN;
        int i2 = this.f63851a;
        String str = APIConstants.AUTH_OUTSIDE_PAYU;
        boolean z = true;
        o oVar = this.b;
        switch (i2) {
            case 0:
                if (oVar.O) {
                    fS = oVar.m().s(in.swiggy.android.commonsui.ui.g.dimen_14dp);
                } else {
                    oVar.e();
                    fS = oVar.m().s(in.swiggy.android.commonsui.ui.g.dimen_16dp);
                }
                return Float.valueOf(fS);
            case 1:
                oVar.e();
                return Float.valueOf(oVar.m().s(in.swiggy.android.commonsui.ui.g.dimen_16dp));
            case 2:
                oVar.e();
                return Float.valueOf(oVar.m().s(in.swiggy.android.commonsui.ui.g.dimen_0dp));
            case 3:
                String value = oVar.g().getValue("search_query_length");
                if (value != null) {
                    str = value;
                }
                Integer intOrNull = StringsKt.toIntOrNull(str);
                return Integer.valueOf(intOrNull != null ? intOrNull.intValue() : 2);
            case 4:
                String value2 = oVar.g().getValue("im_search_query_length_xp");
                if (value2 != null) {
                    str = value2;
                }
                Integer intOrNull2 = StringsKt.toIntOrNull(str);
                return Integer.valueOf(intOrNull2 != null ? intOrNull2.intValue() : 2);
            case 5:
                oVar.s = false;
                oVar.u();
                oVar.y();
                r1 r1Var = oVar.J;
                if ((r1Var != null ? r1Var.p() : null) instanceof o0) {
                    if (oVar.p == SearchStackBehaviour.Requery) {
                        oVar.f63867m.invoke();
                    } else {
                        oVar.I.invoke(Boolean.FALSE);
                    }
                }
                if (!oVar.a0) {
                    in.swiggy.android.analytics.gtm.c cVarT = oVar.f().t(oVar.n(), "click-search", "-", 9999);
                    if (oVar.f63858d == SearchEntryPoint.INSTAMART) {
                        Pair pair = new Pair("bl", "IM");
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        Function0 function0 = oVar.o;
                        ArrayList arrayList = function0 != null ? (ArrayList) function0.invoke() : null;
                        aVar.getClass();
                        cVarT.o = p0.e(pair, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList)));
                    }
                    oVar.f().d(cVarT);
                    oVar.a0 = true;
                }
                return Boolean.FALSE;
            case 6:
                oVar.b();
                String string = UUID.randomUUID().toString();
                string.getClass();
                oVar.L = string;
                return Unit.f87273a;
            case 7:
                oVar.u();
                return Unit.f87273a;
            case 8:
                if (oVar.O) {
                    in.swiggy.android.feature.search.screenname.a aVar2 = oVar.D;
                    if (aVar2 == null) {
                        Intrinsics.l("searchStateProvider");
                        throw null;
                    }
                    if (aVar2.f50488a instanceof in.swiggy.android.searchkit.i) {
                        in.swiggy.android.analytics.interfaces.a aVarF = oVar.f();
                        String strN = oVar.n();
                        String str2 = (String) oVar.U.b;
                        oVar.f().d(aVarF.s(strN, "click-close-search", str2 == null ? "-" : str2, 9999, "-", oVar.h()));
                        z = false;
                    }
                }
                in.swiggy.android.feature.search.instamart.e eVar = oVar.r0;
                boolean zE = Intrinsics.e(eVar != null ? (Boolean) eVar.invoke() : null, Boolean.TRUE);
                oVar.a(false);
                oVar.b();
                ((Function0) oVar.f63856a.f29598c).invoke();
                oVar.u();
                if (z) {
                    oVar.v("click-cross-button", BackSource.ButtonClick, zE);
                }
                return Unit.f87273a;
            case 9:
                oVar.O0.invoke(BackSource.ButtonClick);
                return Unit.f87273a;
            case 10:
                if (oVar.P) {
                    iN = oVar.m().n(in.swiggy.android.commonsui.ui.g.dimen_8dp);
                } else {
                    in.swiggy.android.mvvm.services.k kVarM = oVar.m();
                    AppType appType = oVar.f63866l;
                    appType.getClass();
                    iN = kVarM.n(g.f63840a[appType.ordinal()] == 1 ? in.swiggy.android.commonsui.ui.g.dimen_16dp : in.swiggy.android.commonsui.ui.g.dimen_12dp);
                }
                return Integer.valueOf(iN);
            default:
                oVar.e();
                return Float.valueOf(oVar.m().s(in.swiggy.android.commonsui.ui.g.dimen_16dp));
        }
    }
}
