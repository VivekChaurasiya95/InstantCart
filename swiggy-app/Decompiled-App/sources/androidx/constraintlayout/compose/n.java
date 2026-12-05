package androidx.constraintlayout.compose;

import in.swiggy.android.mvvm.home.e1;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e1 f8930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8931f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f8932g = new ArrayList();

    public static androidx.compose.ui.q b(d dVar, Function1 function1) {
        function1.getClass();
        return new m(dVar, function1);
    }

    public final d c() {
        int i2 = this.f8931f;
        this.f8931f = i2 + 1;
        ArrayList arrayList = this.f8932g;
        d dVar = (d) CollectionsKt.W(i2, arrayList);
        if (dVar != null) {
            return dVar;
        }
        d dVar2 = new d(Integer.valueOf(this.f8931f));
        arrayList.add(dVar2);
        return dVar2;
    }
}
