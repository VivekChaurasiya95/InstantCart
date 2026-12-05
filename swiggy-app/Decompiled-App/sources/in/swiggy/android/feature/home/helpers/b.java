package in.swiggy.android.feature.home.helpers;

import in.swiggy.android.tejas.feature.locationbased.f;
import io.reactivex.internal.operators.single.d;
import io.reactivex.t;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f49040a;
    public final /* synthetic */ double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ double f49041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f49042d;

    public /* synthetic */ b(c cVar, double d2, double d3, List list) {
        this.f49040a = cVar;
        this.b = d2;
        this.f49041c = d3;
        this.f49042d = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Boolean bool = (Boolean) obj;
        bool.getClass();
        if (!bool.booleanValue()) {
            return t.b(Boolean.FALSE);
        }
        c cVar = this.f49040a;
        f fVar = cVar.f49043a;
        if (fVar != null) {
            return new io.reactivex.internal.operators.single.b(new io.reactivex.internal.operators.single.a(new io.reactivex.internal.operators.single.a(new d(fVar.b(this.b, this.f49041c, this.f49042d).e(io.reactivex.schedulers.f.f86927c), io.reactivex.android.schedulers.b.a(), 0), new in.swiggy.android.feature.collection.compose.d(new a(cVar, 2), 6), 2), new in.swiggy.android.feature.collection.compose.d(new a(cVar, 1), 7), 1), new in.swiggy.android.feature.collection.compose.d(new in.swiggy.android.dosplitbill.presentation.ui.b(20), 8), 2);
        }
        Intrinsics.l("manager");
        throw null;
    }
}
