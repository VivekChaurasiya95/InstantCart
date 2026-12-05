package in.swiggy.swiggylytics.core.eventHandler;

import android.content.Context;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.n;
import in.swiggy.swiggylytics.core.metadata.MetaStore;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85439a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f85440c;

    public /* synthetic */ a(Object obj, int i2, int i3) {
        this.f85439a = i3;
        this.b = obj;
        this.f85440c = i2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f85439a;
        int i3 = 1;
        int i4 = this.f85440c;
        Object obj = this.b;
        switch (i2) {
            case 0:
                CommonEventStorage commonEventStorage = (CommonEventStorage) obj;
                return (List) commonEventStorage.f85403a.u(new androidx.compose.foundation.relocation.b(new a(commonEventStorage, i4, i3), 17));
            case 1:
                CommonEventStorage commonEventStorage2 = (CommonEventStorage) obj;
                MetaStore metaStore = CommonEventStorage.f85402c;
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(commonEventStorage2.f85403a.x().m(i4, commonEventStorage2.b));
                commonEventStorage2.c(arrayList, true);
                return arrayList;
            default:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj;
                if (!lottieAnimationView.f13958j) {
                    return n.j(lottieAnimationView.getContext(), i4, null);
                }
                Context context = lottieAnimationView.getContext();
                return n.j(context, i4, n.p(context, i4));
        }
    }
}
