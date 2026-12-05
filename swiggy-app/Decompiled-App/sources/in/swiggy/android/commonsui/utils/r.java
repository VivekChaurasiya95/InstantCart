package in.swiggy.android.commonsui.utils;

import com.airbnb.lottie.LottieAnimationView;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r implements com.airbnb.lottie.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32662a = 1;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f32663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f32664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f32665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.f f32666f;

    public /* synthetic */ r(long j2, in.swiggy.dls.componentkit.util.b bVar, Function0 function0, in.swiggy.android.dls.c cVar, Function0 function1) {
        this.b = j2;
        this.f32663c = bVar;
        this.f32664d = function0;
        this.f32665e = cVar;
        this.f32666f = function1;
    }

    @Override // com.airbnb.lottie.z
    public final void onResult(Object obj) {
        int i2 = this.f32662a;
        kotlin.f fVar = this.f32666f;
        Object obj2 = this.f32665e;
        Object obj3 = this.f32664d;
        Object obj4 = this.f32663c;
        long j2 = this.b;
        switch (i2) {
            case 0:
                f fVar2 = (f) obj4;
                String str = (String) obj3;
                String str2 = (String) obj2;
                Function2 function2 = (Function2) fVar;
                Throwable th = (Throwable) obj;
                if (fVar2 != null) {
                    fVar2.a(AssetType.LOTTIE, str, new c(th));
                }
                ConcurrentHashMap concurrentHashMap = v.f32681a;
                th.getClass();
                in.swiggy.android.commons.utils.w.l(str2, th);
                long jCurrentTimeMillis = System.currentTimeMillis() - j2;
                if (function2 != null) {
                    function2.invoke(Boolean.FALSE, Long.valueOf(jCurrentTimeMillis));
                }
                break;
            default:
                in.swiggy.dls.componentkit.util.b bVar = (in.swiggy.dls.componentkit.util.b) obj4;
                Function0 function0 = (Function0) obj3;
                in.swiggy.android.dls.c cVar = (in.swiggy.android.dls.c) obj2;
                Function0 function1 = (Function0) fVar;
                com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj;
                long j3 = bVar.f82235d;
                LottieAnimationView lottieAnimationView = bVar.f82233a;
                if (j2 == j3) {
                    lottieAnimationView.setComposition(jVar);
                    lottieAnimationView.c(new androidx.recyclerview.widget.h(bVar, function0, cVar, function1));
                    lottieAnimationView.setSpeed(1.5f);
                    lottieAnimationView.j();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ r(f fVar, String str, long j2, String str2, Function2 function2) {
        this.f32663c = fVar;
        this.f32664d = str;
        this.b = j2;
        this.f32665e = str2;
        this.f32666f = function2;
    }
}
