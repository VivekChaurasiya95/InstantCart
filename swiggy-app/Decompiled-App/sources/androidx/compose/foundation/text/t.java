package androidx.compose.foundation.text;

import androidx.compose.ui.focus.FocusStateImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5238a;
    public final /* synthetic */ androidx.compose.runtime.h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f5239c;

    public /* synthetic */ t(androidx.compose.runtime.h1 h1Var, Function1 function1, int i2) {
        this.f5238a = i2;
        this.b = h1Var;
        this.f5239c = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f5238a;
        androidx.compose.runtime.h1 h1Var = this.b;
        Function1 function1 = this.f5239c;
        switch (i2) {
            case 0:
                androidx.compose.ui.text.x0 x0Var = (androidx.compose.ui.text.x0) obj;
                h1Var.setValue(x0Var);
                function1.invoke(x0Var);
                break;
            case 1:
                androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj;
                androidx.compose.ui.text.x0 x0Var2 = (androidx.compose.ui.text.x0) h1Var.getValue();
                if (x0Var2 != null) {
                    function1.invoke(Integer.valueOf(x0Var2.b.g(bVar.f6991a)));
                }
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                h1Var.setValue(bool);
                Boolean bool2 = (Boolean) h1Var.getValue();
                bool2.getClass();
                function1.invoke(bool2);
                break;
            case 3:
                Boolean bool3 = (Boolean) obj;
                bool3.getClass();
                h1Var.setValue(bool3);
                Boolean bool4 = (Boolean) h1Var.getValue();
                bool4.getClass();
                function1.invoke(bool4);
                break;
            case 4:
                androidx.compose.ui.text.input.y yVar = (androidx.compose.ui.text.input.y) obj;
                yVar.getClass();
                h1Var.setValue(yVar);
                function1.invoke(yVar.f8540a.b);
                break;
            case 5:
                androidx.compose.ui.text.input.y yVar2 = (androidx.compose.ui.text.input.y) obj;
                yVar2.getClass();
                h1Var.setValue(yVar2);
                function1.invoke(yVar2.f8540a.b);
                break;
            case 6:
                Boolean bool5 = (Boolean) obj;
                bool5.getClass();
                h1Var.setValue(bool5);
                Boolean bool6 = (Boolean) h1Var.getValue();
                bool6.getClass();
                function1.invoke(bool6);
                break;
            case 7:
                FocusStateImpl focusStateImpl = (FocusStateImpl) obj;
                focusStateImpl.getClass();
                if (focusStateImpl.isFocused()) {
                    Boolean bool7 = Boolean.TRUE;
                    function1.invoke(bool7);
                    h1Var.setValue(bool7);
                } else if (((Boolean) h1Var.getValue()).booleanValue()) {
                    Boolean bool8 = Boolean.FALSE;
                    function1.invoke(bool8);
                    h1Var.setValue(bool8);
                }
                break;
            case 8:
                FocusStateImpl focusStateImpl2 = (FocusStateImpl) obj;
                focusStateImpl2.getClass();
                if (focusStateImpl2.isFocused()) {
                    Boolean bool9 = Boolean.TRUE;
                    function1.invoke(bool9);
                    h1Var.setValue(bool9);
                } else if (((Boolean) h1Var.getValue()).booleanValue()) {
                    Boolean bool10 = Boolean.FALSE;
                    function1.invoke(bool10);
                    h1Var.setValue(bool10);
                }
                break;
            default:
                String str = (String) obj;
                str.getClass();
                function1.invoke(str);
                h1Var.setValue(Boolean.TRUE);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ t(Function1 function1, androidx.compose.runtime.h1 h1Var, int i2) {
        this.f5238a = i2;
        this.f5239c = function1;
        this.b = h1Var;
    }
}
