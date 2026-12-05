package in.swiggy.android.menu.header;

import in.swiggy.android.instamart.discovery.landing.compose.screen.r1;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55886a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ i(int i2, Function1 function1) {
        this.f55886a = i2;
        this.b = function1;
    }

    @Override // io.reactivex.functions.b
    public final void accept(Object obj) {
        int i2 = this.f55886a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                ((h) function1).invoke(obj);
                break;
            case 1:
                ((x) function1).invoke(obj);
                break;
            case 2:
                ((r1) function1).invoke(obj);
                break;
            case 3:
                ((x) function1).invoke(obj);
                break;
            case 4:
                ((r1) function1).invoke(obj);
                break;
            case 5:
                ((r1) function1).invoke(obj);
                break;
            case 6:
                ((c0) function1).invoke(obj);
                break;
            case 7:
                ((r1) function1).invoke(obj);
                break;
            default:
                ((c0) function1).invoke(obj);
                break;
        }
    }
}
