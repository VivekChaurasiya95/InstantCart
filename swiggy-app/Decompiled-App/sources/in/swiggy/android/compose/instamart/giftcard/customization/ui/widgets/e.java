package in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets;

import androidx.compose.runtime.h1;
import androidx.compose.ui.focus.FocusStateImpl;
import in.swiggy.android.compose.search.result.filters.g0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33335a;
    public final /* synthetic */ Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f33336c;

    public /* synthetic */ e(Function0 function0, h1 h1Var, int i2) {
        this.f33335a = i2;
        this.b = function0;
        this.f33336c = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f33335a;
        h1 h1Var = this.f33336c;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                FocusStateImpl focusStateImpl = (FocusStateImpl) obj;
                focusStateImpl.getClass();
                boolean zBooleanValue = ((Boolean) h1Var.getValue()).booleanValue();
                h1Var.setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                if (zBooleanValue && !focusStateImpl.isFocused() && function0 != null) {
                    function0.invoke();
                }
                break;
            case 1:
                g0 g0Var = (g0) obj;
                g0Var.getClass();
                if (((Boolean) function0.invoke()).booleanValue()) {
                    ((in.swiggy.android.compose.search.result.filters.f) h1Var.getValue()).f36707f.invoke(g0Var);
                }
                break;
            case 2:
                String str = (String) obj;
                str.getClass();
                if (((Boolean) function0.invoke()).booleanValue()) {
                    ((in.swiggy.android.compose.search.result.filters.f) h1Var.getValue()).f36708g.invoke(str);
                }
                break;
            default:
                ((Boolean) obj).getClass();
                if (((Boolean) ((Function0) h1Var.getValue()).invoke()).booleanValue()) {
                    function0.invoke();
                }
                break;
        }
        return Unit.f87273a;
    }
}
