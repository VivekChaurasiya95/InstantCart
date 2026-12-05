package in.swiggy.android.imshoppinglist.fragments;

import androidx.lifecycle.ViewModelProvider;
import in.swiggy.android.mvvm.utils.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ShoppingListHalfCardFragment f53065a;
    public final /* synthetic */ kotlin.jvm.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ShoppingListHalfCardFragment f53066c;

    public e(ShoppingListHalfCardFragment shoppingListHalfCardFragment, kotlin.jvm.internal.f fVar, ShoppingListHalfCardFragment shoppingListHalfCardFragment2) {
        this.f53065a = shoppingListHalfCardFragment;
        this.b = fVar;
        this.f53066c = shoppingListHalfCardFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        com.bureau.backendconfig.di.c cVar = this.f53066c.S;
        if (cVar != null) {
            return new ViewModelProvider(this.f53065a, new i(cVar)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
