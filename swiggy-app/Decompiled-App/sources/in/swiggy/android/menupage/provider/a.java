package in.swiggy.android.menupage.provider;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56513a;
    public final /* synthetic */ Ref$BooleanRef b;

    public /* synthetic */ a(Ref$BooleanRef ref$BooleanRef, int i2) {
        this.f56513a = i2;
        this.b = ref$BooleanRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f56513a;
        Ref$BooleanRef ref$BooleanRef = this.b;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        switch (i2) {
            case 0:
                ref$BooleanRef.f87424a = zBooleanValue;
                break;
            case 1:
                ref$BooleanRef.f87424a = zBooleanValue;
                break;
            default:
                ref$BooleanRef.f87424a = zBooleanValue;
                break;
        }
        return Unit.f87273a;
    }
}
