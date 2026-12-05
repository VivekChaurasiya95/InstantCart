package in.swiggy.android.instamart_widgets.multivariant.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54691a;
    public final /* synthetic */ f b;

    public /* synthetic */ a(f fVar, int i2) {
        this.f54691a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f54691a;
        f fVar = this.b;
        String str = (String) obj;
        String str2 = (String) obj2;
        switch (i2) {
            case 0:
                fVar.F0(str, str2);
                break;
            case 1:
                fVar.F0(str, str2);
                break;
            case 2:
                fVar.F0(str, str2);
                break;
            default:
                fVar.F0(str, str2);
                break;
        }
        return Unit.f87273a;
    }
}
