package in.swiggy.android.track.v4.viewmodels;

import in.swiggy.android.track.v4.navigation.m0;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class m implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67573a;
    public final /* synthetic */ p b;

    public /* synthetic */ m(p pVar, int i2) {
        this.f67573a = i2;
        this.b = pVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f67573a;
        p pVar = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj2;
                ((String) obj).getClass();
                str.getClass();
                in.swiggy.android.track.v4.navigation.a.b(pVar.f67607l, str, null, 6);
                break;
            case 1:
                String str2 = (String) obj2;
                ((String) obj).getClass();
                str2.getClass();
                in.swiggy.android.track.v4.navigation.a.b(pVar.f67607l, str2, null, 6);
                break;
            default:
                WeakReference weakReference = (WeakReference) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                weakReference.getClass();
                pVar.b2.setValue(new in.swiggy.android.commons.utils.l(new m0(weakReference, zBooleanValue)));
                break;
        }
        return Unit.f87273a;
    }
}
