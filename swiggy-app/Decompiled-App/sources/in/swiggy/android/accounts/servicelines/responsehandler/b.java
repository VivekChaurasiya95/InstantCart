package in.swiggy.android.accounts.servicelines.responsehandler;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29656a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f29657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f29658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.oldapi.network.responses.orderhistory.c f29659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BusinessLine f29660f;

    public /* synthetic */ b(d dVar, String str, int i2, in.swiggy.android.tejas.oldapi.network.responses.orderhistory.c cVar, BusinessLine businessLine, int i3) {
        this.f29656a = i3;
        this.b = dVar;
        this.f29657c = str;
        this.f29658d = i2;
        this.f29659e = cVar;
        this.f29660f = businessLine;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29656a;
        BusinessLine businessLine = this.f29660f;
        in.swiggy.android.tejas.oldapi.network.responses.orderhistory.c cVar = this.f29659e;
        int i3 = this.f29658d;
        String str = this.f29657c;
        d dVar = this.b;
        switch (i2) {
            case 0:
                dVar.e(str, i3, cVar.getBusinessLine(), businessLine);
                break;
            default:
                dVar.e(str, i3, cVar.getBusinessLine(), businessLine);
                break;
        }
        return Unit.f87273a;
    }
}
