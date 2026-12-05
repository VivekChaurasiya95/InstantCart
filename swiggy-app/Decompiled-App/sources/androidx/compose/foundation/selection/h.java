package androidx.compose.foundation.selection;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4499a;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f4500c;

    public /* synthetic */ h(int i2, Function1 function1, boolean z) {
        this.f4499a = i2;
        this.b = function1;
        this.f4500c = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f4499a;
        boolean z = this.f4500c;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                function1.invoke(Boolean.valueOf(!z));
                return Unit.f87273a;
            case 1:
                function1.invoke(Boolean.valueOf(!z));
                return Unit.f87273a;
            case 2:
                function1.invoke(Boolean.valueOf(!z));
                return Unit.f87273a;
            case 3:
                function1.invoke(Boolean.valueOf(!z));
                return Unit.f87273a;
            case 4:
                Boolean bool = (Boolean) function1.invoke(Boolean.valueOf(z));
                bool.booleanValue();
                return bool;
            default:
                function1.invoke(Boolean.valueOf(z));
                return Unit.f87273a;
        }
    }
}
