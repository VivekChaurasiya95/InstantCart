package in.swiggy.android.widget.dish.compose.factory;

import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.dish.compose.kit.MenuCategoryHeaderKind;
import in.swiggy.android.widget.dish.compose.kit.d0;
import in.swiggy.android.widget.dish.compose.kit.f0;
import in.swiggy.android.widget.dish.compose.kit.i0;
import in.swiggy.android.widget.dish.compose.kit.j0;
import in.swiggy.android.widget.dish.compose.kit.k0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f70808a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f70809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f70810d;

    public n(k0 k0Var, Function1 function1, Function0 function0) {
        boolean z;
        function1.getClass();
        this.f70808a = function1;
        this.b = function0;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(k0Var);
        this.f70809c = q0VarA;
        this.f70810d = kotlinx.coroutines.flow.i.d(q0VarA);
        j0 j0Var = k0Var.f70920f;
        if (!j0Var.f70915m || (z = j0Var.n)) {
            return;
        }
        function1.invoke(new d0(k0Var.f70917c, j0Var.f70906d, z));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f70810d;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        Function0 function0;
        j0 j0Var;
        boolean z;
        bVar.getClass();
        if (!bVar.equals(in.swiggy.android.widget.dish.compose.kit.h.f70898a)) {
            if (!bVar.equals(in.swiggy.android.widget.dish.compose.kit.g.f70895a) || (function0 = this.b) == null) {
                return;
            }
            function0.invoke();
            return;
        }
        q0 q0Var = this.f70809c;
        Object value = q0Var.getValue();
        k0 k0Var = value instanceof k0 ? (k0) value : null;
        if (k0Var != null && (z = (j0Var = k0Var.f70920f).f70915m)) {
            boolean z2 = !j0Var.n;
            String str = j0Var.f70904a;
            String str2 = j0Var.b;
            String str3 = j0Var.f70905c;
            MenuCategoryHeaderKind menuCategoryHeaderKind = j0Var.f70906d;
            float f2 = j0Var.f70907e;
            float f3 = j0Var.f70908f;
            float f4 = j0Var.f70909g;
            float f5 = j0Var.f70910h;
            float f6 = j0Var.f70911i;
            float f7 = j0Var.f70912j;
            boolean z3 = j0Var.f70913k;
            boolean z4 = j0Var.f70914l;
            TextStyleV2 textStyleV2 = j0Var.o;
            TextColor textColor = j0Var.p;
            TextStyleV2 textStyleV3 = j0Var.q;
            TextColor textColor2 = j0Var.r;
            float f8 = j0Var.s;
            IconColor iconColor = j0Var.t;
            f0 f0Var = j0Var.u;
            i0 i0Var = j0Var.v;
            in.swiggy.android.widget.dish.compose.kit.e0 e0Var = j0Var.w;
            String str4 = j0Var.x;
            int i2 = j0Var.y;
            String str5 = j0Var.z;
            float f9 = j0Var.A;
            str.getClass();
            menuCategoryHeaderKind.getClass();
            textStyleV3.getClass();
            textColor2.getClass();
            iconColor.getClass();
            j0 j0Var2 = new j0(str, str2, str3, menuCategoryHeaderKind, f2, f3, f4, f5, f6, f7, z3, z4, z, z2, textStyleV2, textColor, textStyleV3, textColor2, f8, iconColor, f0Var, i0Var, e0Var, str4, i2, str5, f9);
            String str6 = k0Var.f70917c;
            in.swiggy.android.widget.griddishfirst.view.di.a aVar = k0Var.f70918d;
            in.swiggy.android.widget.griddishfirst.view.di.a aVar2 = k0Var.f70919e;
            str6.getClass();
            aVar.getClass();
            aVar2.getClass();
            k0 k0Var2 = new k0(str6, aVar, aVar2, j0Var2);
            q0Var.l(null, k0Var2);
            j0 j0Var3 = k0Var2.f70920f;
            this.f70808a.invoke(new d0(k0Var2.f70917c, j0Var3.f70906d, j0Var3.n));
        }
    }
}
