package in.swiggy.android.mxn.grid.basevm;

import java.util.HashMap;
import kotlin.Unit;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59350a;
    public final /* synthetic */ d b;

    public /* synthetic */ c(d dVar, int i2) {
        this.f59350a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f59350a;
        d dVar = this.b;
        String str = (String) obj;
        String str2 = (String) obj2;
        HashMap map = (HashMap) obj3;
        switch (i2) {
            case 0:
                str.getClass();
                dVar.V0(map, str, str2);
                break;
            default:
                str.getClass();
                dVar.V0(map, str, str2);
                break;
        }
        return Unit.f87273a;
    }
}
