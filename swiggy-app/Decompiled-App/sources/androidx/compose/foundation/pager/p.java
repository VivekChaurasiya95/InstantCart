package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.q1;
import androidx.compose.runtime.h1;
import androidx.compose.ui.layout.s1;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4402a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4403c;

    public /* synthetic */ p(int i2, Object obj, Object obj2) {
        this.f4402a = i2;
        this.b = obj;
        this.f4403c = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f4402a;
        Object obj2 = this.f4403c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                ((Function2) obj3).invoke(Integer.valueOf(((q1) obj).f4053a), Integer.valueOf(((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a) obj2).K().b));
                break;
            default:
                s1 s1Var = (s1) obj;
                x xVar = new x(0, (ArrayList) obj2);
                s1Var.f7697a = true;
                xVar.invoke(s1Var);
                s1Var.f7697a = false;
                ((h1) obj3).getValue();
                break;
        }
        return Unit.f87273a;
    }
}
