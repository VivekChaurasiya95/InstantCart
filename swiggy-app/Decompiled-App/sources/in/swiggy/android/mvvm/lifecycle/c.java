package in.swiggy.android.mvvm.lifecycle;

import androidx.lifecycle.Observer;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Observer, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57879a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ c(int i2, Function1 function1) {
        this.f57879a = i2;
        this.b = function1;
    }

    public final boolean equals(Object obj) {
        switch (this.f57879a) {
            case 0:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 1:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 2:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 3:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 4:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 5:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 6:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 7:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 8:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 9:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 10:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 11:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 12:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // kotlin.jvm.internal.j
    public final f getFunctionDelegate() {
        int i2 = this.f57879a;
        return this.b;
    }

    public final int hashCode() {
        switch (this.f57879a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
        }
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i2 = this.f57879a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                function1.invoke(obj);
                break;
            case 1:
                function1.invoke(obj);
                break;
            case 2:
                function1.invoke(obj);
                break;
            case 3:
                function1.invoke(obj);
                break;
            case 4:
                function1.invoke(obj);
                break;
            case 5:
                function1.invoke(obj);
                break;
            case 6:
                function1.invoke(obj);
                break;
            case 7:
                function1.invoke(obj);
                break;
            case 8:
                function1.invoke(obj);
                break;
            case 9:
                function1.invoke(obj);
                break;
            case 10:
                function1.invoke(obj);
                break;
            case 11:
                function1.invoke(obj);
                break;
            case 12:
                function1.invoke(obj);
                break;
            default:
                function1.invoke(obj);
                break;
        }
    }
}
