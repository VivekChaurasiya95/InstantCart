package in.swiggy.android.overlays.trackCrouton.ui;

import androidx.lifecycle.MutableLiveData;
import defpackage.e;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.overlays.trackCrouton.ui.HomeTrackCroutonData$onDismiss$1", f = "HomeTrackCroutonData.kt", l = {89}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeTrackCroutonData$onDismiss$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f61551a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f61552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f61553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f61554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f61555f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeTrackCroutonData$onDismiss$1(boolean z, a aVar, int i2, String str, d dVar) {
        super(2, dVar);
        this.f61552c = z;
        this.f61553d = aVar;
        this.f61554e = i2;
        this.f61555f = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new HomeTrackCroutonData$onDismiss$1(this.f61552c, this.f61553d, this.f61554e, this.f61555f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeTrackCroutonData$onDismiss$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i2;
        a aVar = this.f61553d;
        MutableLiveData mutableLiveData = aVar.f61568m;
        MutableLiveData mutableLiveData2 = aVar.f61562g;
        LinkedHashMap linkedHashMap = aVar.f61561f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.b;
        int iMax = 0;
        String str = this.f61555f;
        int i4 = this.f61554e;
        boolean z = this.f61552c;
        if (i3 == 0) {
            l.b(obj);
            if (!z) {
                mutableLiveData.setValue(new Integer(i4));
            }
            Iterator it = CollectionsKt.E0(linkedHashMap.values()).iterator();
            int i5 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i5 = -1;
                    break;
                }
                if (((b) it.next()).f61569a.equals(str)) {
                    break;
                }
                i5++;
            }
            if (i5 != -1) {
                this.f61551a = i5;
                this.b = 1;
                if (n.l(500L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i2 = i5;
            }
            return Unit.f87273a;
        }
        if (i3 != 1) {
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i2 = this.f61551a;
        l.b(obj);
        linkedHashMap.remove(str);
        mutableLiveData2.setValue(new Integer(linkedHashMap.size()));
        aVar.s.setValue(mutableLiveData2.getValue());
        Integer num = (Integer) mutableLiveData2.getValue();
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = (Integer) mutableLiveData.getValue();
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        if (iIntValue > 1) {
            if (i2 < iIntValue2) {
                iMax = iIntValue2 - 1;
            } else if (i2 == iIntValue2) {
                iMax = Math.max(0, iIntValue2 - 1);
            } else {
                iMax = iIntValue - 1;
                if (iIntValue2 <= iMax) {
                    iMax = iIntValue2;
                }
            }
        }
        aVar.q.setValue(new Integer(iMax));
        aVar.o.setValue(new Integer(i2));
        if (!z) {
            aVar.f61566k.f(new Integer(i4));
        }
        aVar.x.invoke(new Integer(iMax), CollectionsKt.R(linkedHashMap.keySet(), iMax));
        aVar.f61567l = iMax;
        return Unit.f87273a;
    }
}
