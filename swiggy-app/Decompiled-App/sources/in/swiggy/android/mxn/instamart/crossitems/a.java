package in.swiggy.android.mxn.instamart.crossitems;

import in.swiggy.android.mxn.grid.nativemxn.u;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements Function1 {
    public static final a b = new a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f59787c = new a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59788a;

    public /* synthetic */ a(int i2) {
        this.f59788a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f59788a) {
            case 0:
                return Boolean.valueOf(obj instanceof u);
            default:
                return Boolean.valueOf(obj instanceof in.swiggy.android.widget.instamart.item.kit.interfaces.a);
        }
    }
}
