package in.swiggy.guidedshopping.utils;

import com.facebook.appevents.iap.t;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f84592a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ a(d0 d0Var, Function1 function1) {
        this.f84592a = d0Var;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        u1 u1Var = t.b;
        if (u1Var != null) {
            u1Var.e(null);
        }
        t.b = n.w(this.f84592a, null, null, new KotlinExtensionsKt$debounceWithCancelPreviousJob$1$1(this.b, obj, null), 3);
        return Unit.f87273a;
    }
}
