package in.swiggy.android.imshoppinglist.shoppingListV2.search.service;

import kotlin.f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements androidx.activity.result.a, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.nux.login.b f53319a;

    public d(in.swiggy.android.nux.login.b bVar) {
        this.f53319a = bVar;
    }

    @Override // androidx.activity.result.a
    public final /* synthetic */ void a(Object obj) throws Exception {
        this.f53319a.invoke(obj);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof androidx.activity.result.a) && (obj instanceof j)) {
            return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.j
    public final f getFunctionDelegate() {
        return this.f53319a;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
