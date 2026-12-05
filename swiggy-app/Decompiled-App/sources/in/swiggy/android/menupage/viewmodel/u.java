package in.swiggy.android.menupage.viewmodel;

import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.dish.dishviewmodels.c0;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import in.swiggy.android.tejas.feature.menu.search.PostableSearchRequest;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class u implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56931a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u(Object obj, int i2) {
        this.f56931a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f56931a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                v vVar = (v) obj2;
                String str = (String) obj;
                str.getClass();
                vVar.getClass();
                ObservableArrayList observableArrayList = vVar.z;
                observableArrayList.clear();
                vVar.F.f(false);
                if (StringsKt.u0(str).toString().length() >= ((Number) vVar.Q.getF87262a()).intValue()) {
                    String string = StringsKt.u0(str).toString();
                    string.getClass();
                    u1 u1Var = vVar.V;
                    if (u1Var != null) {
                        u1Var.e(null);
                    }
                    observableArrayList.clear();
                    observableArrayList.add(in.swiggy.android.perfmetrics.utils.b.f62146a.a(vVar.U3()) ? new in.swiggy.android.feature.menuv2.viewmodel.shimmer.d() : new in.swiggy.android.feature.menuv2.viewmodel.shimmer.c());
                    String str2 = vVar.R ? "menu_voice_search" : "menu_typed";
                    vVar.R = false;
                    PostableMenuRequest postableMenuRequest = vVar.x;
                    if (postableMenuRequest == null) {
                        Intrinsics.l("postableMenuRequest");
                        throw null;
                    }
                    String suggestType = postableMenuRequest.getSuggestType();
                    String str3 = vVar.T;
                    if (str3 == null) {
                        Intrinsics.l("restId");
                        throw null;
                    }
                    PostableMenuRequest postableMenuRequest2 = vVar.x;
                    if (postableMenuRequest2 == null) {
                        Intrinsics.l("postableMenuRequest");
                        throw null;
                    }
                    vVar.V = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(vVar), null, null, new MenuSearchViewModel$fetchSearchData$1(vVar, new PostableSearchRequest(string, "", str2, suggestType, str3, postableMenuRequest2.getSld(), vVar.U, Boolean.valueOf(vVar.V3().T), vVar.w), string, null), 3);
                } else if (((Boolean) vVar.M.getF87262a()).booleanValue()) {
                    vVar.d4();
                }
                return Unit.f87273a;
            case 1:
                return Boolean.valueOf(((v) obj2).V3().T ? kotlin.text.x.q(((c0) obj).n, MenuItem.VEG, true) : true);
            default:
                ((Ref$BooleanRef) obj2).f87424a = ((Boolean) obj).booleanValue();
                return Unit.f87273a;
        }
    }
}
