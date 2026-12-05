package in.swiggy.android.dosplitbill.presentation.ui.components;

import androidx.compose.animation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import in.swiggy.android.dosplitbill.data.model.Contact;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Contact f47326a;
    public final /* synthetic */ Function1 b;

    public f(Contact contact, Function1 function1) {
        this.f47326a = contact;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj3).intValue();
        ((p) obj).getClass();
        i0 i0Var = (i0) ((m) obj2);
        Function1 function1 = this.b;
        boolean zG = i0Var.g(function1);
        Contact contact = this.f47326a;
        boolean zI = zG | i0Var.i(contact);
        Object objU = i0Var.U();
        if (zI || objU == l.f6605a) {
            objU = new in.swiggy.android.dosplitbill.presentation.ui.d(function1, contact, 1);
            i0Var.t0(objU);
        }
        c.c(contact, (Function0) objU, null, i0Var, 0);
        return Unit.f87273a;
    }
}
