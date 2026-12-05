package in.swiggy.android.menu.header;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class y implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56020a;
    public final /* synthetic */ Ref$ObjectRef b;

    public /* synthetic */ y(Ref$ObjectRef ref$ObjectRef, int i2) {
        this.f56020a = i2;
        this.b = ref$ObjectRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f56020a;
        Ref$ObjectRef ref$ObjectRef = this.b;
        String str = (String) obj;
        switch (i2) {
            case 0:
                str.getClass();
                ref$ObjectRef.f87429a = str;
                break;
            default:
                str.getClass();
                ref$ObjectRef.f87429a = str;
                break;
        }
        return Unit.f87273a;
    }
}
