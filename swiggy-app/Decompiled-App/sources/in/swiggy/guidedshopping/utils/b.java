package in.swiggy.guidedshopping.utils;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f84593a;
    public final /* synthetic */ d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f84594c;

    public /* synthetic */ b(Ref$ObjectRef ref$ObjectRef, d0 d0Var, Function1 function1) {
        this.f84593a = ref$ObjectRef;
        this.b = d0Var;
        this.f84594c = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$ObjectRef ref$ObjectRef = this.f84593a;
        g1 g1Var = (g1) ref$ObjectRef.f87429a;
        if (g1Var != null) {
            g1Var.e(null);
        }
        ref$ObjectRef.f87429a = n.w(this.b, null, null, new KotlinExtensionsKt$debounce$1$1(this.f84594c, obj, null), 3);
        return Unit.f87273a;
    }
}
