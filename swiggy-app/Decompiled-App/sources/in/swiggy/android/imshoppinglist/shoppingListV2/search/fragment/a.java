package in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment;

import in.swiggy.android.fragments.j;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53269a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ a(int i2, Function1 function1) {
        this.f53269a = i2;
        this.b = function1;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i2 = this.f53269a;
        j jVar = (j) this.b;
        switch (i2) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((Boolean) jVar.invoke(obj)).booleanValue();
    }
}
