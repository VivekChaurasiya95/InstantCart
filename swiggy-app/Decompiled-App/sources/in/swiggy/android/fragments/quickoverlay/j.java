package in.swiggy.android.fragments.quickoverlay;

import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51484a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ j(int i2, Function1 function1) {
        this.f51484a = i2;
        this.b = function1;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i2 = this.f51484a;
        in.swiggy.android.fragments.j jVar = (in.swiggy.android.fragments.j) this.b;
        switch (i2) {
            case 0:
                break;
        }
        return ((Boolean) jVar.invoke(obj)).booleanValue();
    }
}
