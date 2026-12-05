package in.swiggy.android.compose.navigation;

import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33845a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f33846c;

    public h(AppCompatActivity appCompatActivity) {
        appCompatActivity.getClass();
        this.b = new ArrayList();
        this.f33846c = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new in.swiggy.android.compose.cartcrouton.f(appCompatActivity, 4));
    }

    public final g a() {
        return (g) this.f33846c.getF87262a();
    }

    public final Object b(Function0 function0) {
        ArrayList arrayList = this.b;
        com.payu.crashlogger.e.p();
        this.f33845a++;
        try {
            Object objInvoke = function0.invoke();
            int i2 = this.f33845a - 1;
            this.f33845a = i2;
            if (i2 == 0) {
            }
            return objInvoke;
        } finally {
            this.f33845a--;
            if (this.f33845a == 0) {
                List<in.swiggy.android.compose.navigation.kit.b> listE0 = CollectionsKt.E0(arrayList);
                arrayList.clear();
                for (in.swiggy.android.compose.navigation.kit.b bVar : listE0) {
                    bVar.getClass();
                    a().f33844a.r(bVar);
                }
            }
        }
    }
}
