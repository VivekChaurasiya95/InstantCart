package in.swiggy.swiggylytics.core.store;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85677a;
    public final /* synthetic */ EventDao_NonConfigAppDatabase_Impl b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ EventTable[] f85678c;

    public /* synthetic */ d(EventDao_NonConfigAppDatabase_Impl eventDao_NonConfigAppDatabase_Impl, EventTable[] eventTableArr, int i2) {
        this.f85677a = i2;
        this.b = eventDao_NonConfigAppDatabase_Impl;
        this.f85678c = eventTableArr;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f85677a;
        EventTable[] eventTableArr = this.f85678c;
        EventDao_NonConfigAppDatabase_Impl eventDao_NonConfigAppDatabase_Impl = this.b;
        androidx.sqlite.a aVar = (androidx.sqlite.a) obj;
        switch (i2) {
            case 0:
                aVar.getClass();
                eventDao_NonConfigAppDatabase_Impl.b.g(aVar, eventTableArr);
                break;
            default:
                aVar.getClass();
                eventDao_NonConfigAppDatabase_Impl.f85660c.X(aVar, eventTableArr);
                break;
        }
        return Unit.f87273a;
    }
}
