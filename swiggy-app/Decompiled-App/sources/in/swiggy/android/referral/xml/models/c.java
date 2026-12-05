package in.swiggy.android.referral.xml.models;

import androidx.lifecycle.LifecycleCoroutineScope;
import in.swiggy.android.composer.feature.referral.data.h0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f62688a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f62689c;

    public c(h0 h0Var, in.swiggy.android.referral.xml.a aVar, LifecycleCoroutineScope lifecycleCoroutineScope) {
        aVar.getClass();
        lifecycleCoroutineScope.getClass();
        this.f62688a = h0Var;
        this.b = aVar;
        this.f62689c = lifecycleCoroutineScope;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f62688a.equals(cVar.f62688a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f62689c, cVar.f62689c);
    }

    public final int hashCode() {
        return this.f62689c.hashCode() + androidx.activity.a.b(this.f62688a.hashCode() * 31, 31, this.b);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
    }

    public final String toString() {
        return "ReferralMediaDataModel(state=" + this.f62688a + ", onOpenShareDialogClicked=" + this.b + ", scope=" + this.f62689c + ")";
    }
}
