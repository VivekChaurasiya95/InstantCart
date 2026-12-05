package in.swiggy.android.permission;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements androidx.activity.result.a, kotlin.jvm.internal.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62147a;
    public final /* synthetic */ in.swiggy.android.nux.login.b b;

    public /* synthetic */ a(in.swiggy.android.nux.login.b bVar, int i2) {
        this.f62147a = i2;
        this.b = bVar;
    }

    @Override // androidx.activity.result.a
    public final /* synthetic */ void a(Object obj) throws Exception {
        int i2 = this.f62147a;
        in.swiggy.android.nux.login.b bVar = this.b;
        switch (i2) {
            case 0:
                bVar.invoke(obj);
                break;
            default:
                bVar.invoke(obj);
                break;
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f62147a) {
            case 0:
                if ((obj instanceof androidx.activity.result.a) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof androidx.activity.result.a) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // kotlin.jvm.internal.j
    public final kotlin.f getFunctionDelegate() {
        int i2 = this.f62147a;
        return this.b;
    }

    public final int hashCode() {
        switch (this.f62147a) {
            case 0:
                break;
        }
        return getFunctionDelegate().hashCode();
    }
}
