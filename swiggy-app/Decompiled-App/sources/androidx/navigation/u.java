package androidx.navigation;

import android.os.Bundle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11092a;
    public final /* synthetic */ Bundle b;

    public /* synthetic */ u(int i2, Bundle bundle) {
        this.f11092a = i2;
        this.b = bundle;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String string;
        int i2 = this.f11092a;
        Bundle bundle = this.b;
        String str = (String) obj;
        switch (i2) {
            case 0:
                str.getClass();
                return Boolean.valueOf(!bundle.containsKey(str));
            case 1:
                str.getClass();
                return Boolean.valueOf(!bundle.containsKey(str));
            default:
                Object obj2 = bundle.get(str);
                if (obj2 == null || (string = obj2.toString()) == null) {
                    string = "null";
                }
                return defpackage.w.m(str, ":", string);
        }
    }
}
