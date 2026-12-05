package in.swiggy.android.commonapp.search.compose.result.overlays;

import in.swiggy.android.compose.search.core.b1;
import in.swiggy.android.compose.search.core.d1;
import in.swiggy.android.compose.search.core.e1;
import in.swiggy.android.compose.search.result.k0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements in.swiggy.android.searchcommons.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f31616a;

    public e(f fVar) {
        this.f31616a = fVar;
    }

    @Override // in.swiggy.android.searchcommons.f
    public final String j() {
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = this.f31616a.f31622g;
        e1 e1Var = eVar != null ? (e1) ((k0) eVar.f29598c).invoke() : null;
        return (Intrinsics.e(e1Var, b1.f36082a) || Intrinsics.e(e1Var, d1.f36088a)) ? "presearch" : "explore";
    }
}
