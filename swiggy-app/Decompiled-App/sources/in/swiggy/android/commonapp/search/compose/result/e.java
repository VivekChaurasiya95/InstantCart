package in.swiggy.android.commonapp.search.compose.result;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements in.swiggy.android.commons.utils.e0, kotlin.jvm.internal.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31493a;
    public final /* synthetic */ l b;

    public /* synthetic */ e(l lVar, int i2) {
        this.f31493a = i2;
        this.b = lVar;
    }

    public final boolean equals(Object obj) {
        switch (this.f31493a) {
            case 0:
                if ((obj instanceof in.swiggy.android.commons.utils.e0) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof in.swiggy.android.commons.utils.e0) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // kotlin.jvm.internal.j
    public final kotlin.f getFunctionDelegate() {
        int i2 = this.f31493a;
        return this.b;
    }

    public final int hashCode() {
        switch (this.f31493a) {
            case 0:
                break;
        }
        return getFunctionDelegate().hashCode();
    }

    @Override // in.swiggy.android.commons.utils.e0
    public final /* synthetic */ void run() {
        int i2 = this.f31493a;
        l lVar = this.b;
        switch (i2) {
            case 0:
                lVar.invoke();
                break;
            default:
                lVar.invoke();
                break;
        }
    }
}
