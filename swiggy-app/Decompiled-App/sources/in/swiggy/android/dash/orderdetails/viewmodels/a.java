package in.swiggy.android.dash.orderdetails.viewmodels;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40880a;
    public final /* synthetic */ in.swiggy.android.dash.orderdetails.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mvvm.services.k f40881c;

    public /* synthetic */ a(in.swiggy.android.dash.orderdetails.a aVar, in.swiggy.android.mvvm.services.k kVar, int i2) {
        this.f40880a = i2;
        this.b = aVar;
        this.f40881c = kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f40880a;
        in.swiggy.android.mvvm.services.k kVar = this.f40881c;
        in.swiggy.android.dash.orderdetails.a aVar = this.b;
        String str = (String) obj;
        str.getClass();
        switch (i2) {
            case 0:
                aVar.c(str, kVar.getString(in.swiggy.android.dash.l.attachments));
                break;
            default:
                aVar.c(str, kVar.getString(in.swiggy.android.dash.l.attachments));
                break;
        }
        return Unit.f87273a;
    }
}
