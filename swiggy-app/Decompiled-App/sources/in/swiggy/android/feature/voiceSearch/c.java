package in.swiggy.android.feature.voiceSearch;

import android.content.SharedPreferences;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.m;
import androidx.compose.ui.platform.ComposeView;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.foodcommons.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50635a;
    public final /* synthetic */ VoiceSearchHalfCardFragment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ComposeView f50636c;

    public /* synthetic */ c(VoiceSearchHalfCardFragment voiceSearchHalfCardFragment, ComposeView composeView, int i2) {
        this.f50635a = i2;
        this.b = voiceSearchHalfCardFragment;
        this.f50636c = composeView;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x009f  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:31:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:56:0x0149  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v6, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.ArrayList] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String string;
        ?? arrayList;
        BusinessLine businessLine;
        List listSplit$default;
        List listE0;
        int i2 = this.f50635a;
        ComposeView composeView = this.f50636c;
        VoiceSearchHalfCardFragment voiceSearchHalfCardFragment = this.b;
        int i3 = 1;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                e eVar = VoiceSearchHalfCardFragment.m2;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    BusinessLine businessLine2 = voiceSearchHalfCardFragment.M1() ? BusinessLine.Instamart : BusinessLine.Food;
                    in.swiggy.android.commons.utils.a aVar = voiceSearchHalfCardFragment.g2;
                    if (aVar == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    com.facebook.appevents.internal.e.e(in.swiggy.android.apputils.c.h(businessLine2, ((in.swiggy.android.dependencyconfig.d) aVar).a(), null, 28), g.d(932627148, new c(voiceSearchHalfCardFragment, composeView, i3), i0Var), i0Var, 48);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            default:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                e eVar2 = VoiceSearchHalfCardFragment.m2;
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    h1 h1VarN = coil3.network.g.N(((in.swiggy.android.feature.voiceSearch.viewmodels.c) voiceSearchHalfCardFragment.E1()).f50654m, i0Var2);
                    h1 h1VarO = coil3.network.g.O(((in.swiggy.android.feature.voiceSearch.viewmodels.c) voiceSearchHalfCardFragment.E1()).r, "", i0Var2, 48);
                    h1 h1VarO2 = coil3.network.g.O(((in.swiggy.android.feature.voiceSearch.viewmodels.c) voiceSearchHalfCardFragment.E1()).s, "", i0Var2, 48);
                    h1 h1VarO3 = coil3.network.g.O(((in.swiggy.android.feature.voiceSearch.viewmodels.c) voiceSearchHalfCardFragment.E1()).t, "", i0Var2, 48);
                    String string2 = composeView.getResources().getString(i.voice_search_caption);
                    string2.getClass();
                    in.swiggy.android.feature.voiceSearch.viewmodels.c cVar = (in.swiggy.android.feature.voiceSearch.viewmodels.c) voiceSearchHalfCardFragment.E1();
                    in.swiggy.android.differentialapps.b bVar = cVar.f50648g;
                    SharedPreferences sharedPreferences = cVar.f50645d;
                    switch (cVar.o) {
                        case "store-menu-search-suggestion-instamart":
                        case "store-menu-pre-search-instamart":
                        case "store-menu-instamart":
                            string = sharedPreferences.getString("im_voice_search_suggestion_list", "Milk,Chips,Ice creams");
                            break;
                        case "menu":
                        case "menu-search":
                            string = sharedPreferences.getString("menu_voice_search_suggestion_list", "");
                            break;
                        case "store-menu-search-instamart":
                            string = sharedPreferences.getString("im_voice_search_suggestion_list", "Milk,Chips,Ice creams");
                            break;
                        default:
                            bVar.getClass();
                            string = sharedPreferences.getString("voice_search_suggestion_list", "Pizza,Domino's,Biryani");
                            break;
                    }
                    if (string == null || (listSplit$default = StringsKt__StringsKt.split$default(string, new String[]{","}, false, 0, 6, null)) == null || (listE0 = CollectionsKt.E0(listSplit$default)) == null) {
                        arrayList = EmptyList.f87280a;
                    } else {
                        arrayList = new ArrayList();
                        for (Object obj3 : listE0) {
                            if (!StringsKt.T((String) obj3)) {
                                arrayList.add(obj3);
                            }
                        }
                    }
                    boolean zN1 = voiceSearchHalfCardFragment.N1();
                    d dVar = voiceSearchHalfCardFragment.j2;
                    in.swiggy.android.feature.landing.service.a aVar2 = voiceSearchHalfCardFragment.k2;
                    h1 h1VarO4 = coil3.network.g.O(((in.swiggy.android.feature.voiceSearch.viewmodels.c) voiceSearchHalfCardFragment.E1()).u, EmptyList.f87280a, i0Var2, 48);
                    d dVar2 = voiceSearchHalfCardFragment.l2;
                    if (voiceSearchHalfCardFragment.i2 == null) {
                        Intrinsics.l("differentialAppExperienceProvider");
                        throw null;
                    }
                    if (voiceSearchHalfCardFragment.M1()) {
                        businessLine = BusinessLine.Instamart;
                    } else {
                        in.swiggy.android.commons.utils.a aVar3 = voiceSearchHalfCardFragment.g2;
                        if (aVar3 == null) {
                            Intrinsics.l("appBuildDetails");
                            throw null;
                        }
                        if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) aVar3).a())) {
                            businessLine = BusinessLine.Instamart;
                        } else {
                            businessLine = BusinessLine.Invalid;
                        }
                    }
                    businessLine.getClass();
                    int i4 = in.swiggy.android.differentialapps.a.f41485a[businessLine.ordinal()];
                    in.swiggy.android.widget.list.expandable.cta.di.a.i(h1VarN, h1VarO, h1VarO2, h1VarO3, string2, arrayList, zN1, i4 != 1 ? i4 != 2 ? ThemeType.DEFAULT : ThemeType.DINEOUT_LIGHT : ThemeType.INSTAMART_LIGHT, h1VarO4, dVar, aVar2, dVar2, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
        }
    }
}
