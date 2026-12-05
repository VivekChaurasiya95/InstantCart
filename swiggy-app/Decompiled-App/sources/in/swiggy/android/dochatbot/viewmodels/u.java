package in.swiggy.android.dochatbot.viewmodels;

import androidx.lifecycle.ViewModelKt;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class u implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f45679a;

    public /* synthetic */ u(x xVar) {
        this.f45679a = xVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        Integer num = (Integer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        str.getClass();
        x xVar = this.f45679a;
        if (!xVar.A0) {
            xVar.A0 = true;
            xVar.c0.setValue(new in.swiggy.android.commons.utils.l(ChatBotScreenFragmentViewModel$LogoState.FINAL_WITH_ANIM));
        }
        xVar.c2 = false;
        u1 u1Var = xVar.d2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        xVar.T1 = false;
        xVar.U1 = null;
        return kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(xVar), null, null, new ChatBotScreenFragmentViewModel$onSuggestionItemClicked$1$1(xVar, str, num, iIntValue, null), 3);
    }
}
