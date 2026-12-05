package androidx.compose.foundation.lazy;

import com.airbnb.lottie.LottieAnimationView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3896a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(Object obj, Ref$IntRef ref$IntRef, int i2, LottieAnimationView lottieAnimationView) {
        this.f3896a = 2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f3896a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj).getClass();
                return obj2;
            case 1:
                ((Integer) obj).intValue();
                return obj2;
            default:
                ((Exception) obj).getClass();
                return Unit.f87273a;
        }
    }

    public /* synthetic */ j(Object obj, int i2) {
        this.f3896a = i2;
        this.b = obj;
    }
}
