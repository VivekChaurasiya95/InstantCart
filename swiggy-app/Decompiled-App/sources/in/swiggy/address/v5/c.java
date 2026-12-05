package in.swiggy.address.v5;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f28968a;
    public final /* synthetic */ double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ double f28969c;

    public /* synthetic */ c(e eVar, double d2, double d3) {
        this.f28968a = eVar;
        this.b = d2;
        this.f28969c = d3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f28968a.v.b(new in.swiggy.koordinates.core.e(this.b, this.f28969c), true);
        return Unit.f87273a;
    }
}
