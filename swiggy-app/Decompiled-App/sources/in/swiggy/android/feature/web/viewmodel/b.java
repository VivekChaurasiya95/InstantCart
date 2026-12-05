package in.swiggy.android.feature.web.viewmodel;

import in.swiggy.android.commons.utils.e0;
import kotlin.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements e0, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50687a = 0;
    public final /* synthetic */ Function0 b;

    public b(in.swiggy.android.feature.landing.service.a aVar) {
        aVar.getClass();
        this.b = aVar;
    }

    public final boolean equals(Object obj) {
        switch (this.f50687a) {
            case 0:
                if ((obj instanceof e0) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof e0) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // kotlin.jvm.internal.j
    public final f getFunctionDelegate() {
        switch (this.f50687a) {
            case 0:
                break;
        }
        return this.b;
    }

    public final int hashCode() {
        switch (this.f50687a) {
            case 0:
                break;
        }
        return getFunctionDelegate().hashCode();
    }

    @Override // in.swiggy.android.commons.utils.e0
    public final /* synthetic */ void run() {
        switch (this.f50687a) {
            case 0:
                this.b.invoke();
                break;
            default:
                this.b.invoke();
                break;
        }
    }

    public b(in.swiggy.android.menupage.subpages.couponcard.fragment.a aVar) {
        aVar.getClass();
        this.b = aVar;
    }
}
