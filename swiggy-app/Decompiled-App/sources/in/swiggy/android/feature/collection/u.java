package in.swiggy.android.feature.collection;

import androidx.lifecycle.Observer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class u implements Observer, kotlin.jvm.internal.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48235a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ u(int i2, Function1 function1) {
        this.f48235a = i2;
        this.b = function1;
    }

    public final boolean equals(Object obj) {
        switch (this.f48235a) {
            case 0:
                if ((obj instanceof Observer) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof Observer) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // kotlin.jvm.internal.j
    public final kotlin.f getFunctionDelegate() {
        int i2 = this.f48235a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                return function1;
            default:
                return (p0) function1;
        }
    }

    public final int hashCode() {
        switch (this.f48235a) {
            case 0:
                break;
        }
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i2 = this.f48235a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                function1.invoke(obj);
                break;
            default:
                ((p0) function1).invoke(obj);
                break;
        }
    }
}
