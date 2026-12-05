package kotlin.text;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f87562a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l(Object obj, int i2) {
        this.f87562a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f87562a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                return ((m) obj2).a(((Integer) obj).intValue());
            default:
                String str = (String) obj2;
                String str2 = (String) obj;
                str2.getClass();
                if (StringsKt.T(str2)) {
                    return str2.length() < str.length() ? str : str2;
                }
                return str.concat(str2);
        }
    }
}
