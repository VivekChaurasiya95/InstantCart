package in.swiggy.address.v5;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f28965a;
    public final /* synthetic */ double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ double f28966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f28967d;

    public /* synthetic */ b(e eVar, double d2, double d3, boolean z) {
        this.f28965a = eVar;
        this.b = d2;
        this.f28966c = d3;
        this.f28967d = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f28965a.v.b(new in.swiggy.koordinates.core.e(this.b, this.f28966c), this.f28967d);
        return Unit.f87273a;
    }
}
