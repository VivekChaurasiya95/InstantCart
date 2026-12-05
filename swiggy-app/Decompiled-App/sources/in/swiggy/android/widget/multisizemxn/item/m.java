package in.swiggy.android.widget.multisizemxn.item;

import android.graphics.Bitmap;
import in.swiggy.android.discovery.pageviewmodels.c0;
import in.swiggy.android.listingkit.interfaces.v;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75964a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m(Object obj, int i2) {
        this.f75964a = i2;
        this.b = obj;
    }

    public final void a(Bitmap bitmap) {
        v vVar;
        v vVar2;
        int i2 = this.f75964a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                o oVar = (o) obj;
                String str = oVar.W;
                if (!StringsKt.T(str)) {
                    String string = oVar.X.toString();
                    string.getClass();
                    if (StringsKt.T(string) && (vVar = oVar.t) != null) {
                        ((c0) vVar).b5(bitmap, str);
                    }
                }
                break;
            default:
                r rVar = (r) obj;
                String str2 = rVar.I;
                if (!StringsKt.T(str2)) {
                    String string2 = rVar.J.toString();
                    string2.getClass();
                    if (StringsKt.T(string2) && (vVar2 = rVar.o) != null) {
                        ((c0) vVar2).b5(bitmap, str2);
                    }
                }
                break;
        }
    }
}
