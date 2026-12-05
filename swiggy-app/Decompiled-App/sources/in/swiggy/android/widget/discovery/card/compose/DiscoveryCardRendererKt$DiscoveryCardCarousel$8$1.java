package in.swiggy.android.widget.discovery.card.compose;

import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.u2;
import androidx.compose.runtime.y2;
import com.amazon.identity.auth.device.authorization.RegionUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.discovery.card.compose.DiscoveryCardRendererKt$DiscoveryCardCarousel$8$1", f = "DiscoveryCardRenderer.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryCardRendererKt$DiscoveryCardCarousel$8$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f70294a;
    public final /* synthetic */ y2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y2 f70295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f70296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g1 f70297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f70298f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h1 f70299g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h1 f70300h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h1 f70301i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ g1 f70302j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ g1 f70303k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ h1 f70304l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryCardRendererKt$DiscoveryCardCarousel$8$1(List list, y2 y2Var, y2 y2Var2, h1 h1Var, g1 g1Var, u2 u2Var, h1 h1Var2, h1 h1Var3, h1 h1Var4, g1 g1Var2, g1 g1Var3, h1 h1Var5, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f70294a = list;
        this.b = y2Var;
        this.f70295c = y2Var2;
        this.f70296d = h1Var;
        this.f70297e = g1Var;
        this.f70298f = u2Var;
        this.f70299g = h1Var2;
        this.f70300h = h1Var3;
        this.f70301i = h1Var4;
        this.f70302j = g1Var2;
        this.f70303k = g1Var3;
        this.f70304l = h1Var5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryCardRendererKt$DiscoveryCardCarousel$8$1(this.f70294a, this.b, this.f70295c, this.f70296d, this.f70297e, this.f70298f, this.f70299g, this.f70300h, this.f70301i, this.f70302j, this.f70303k, this.f70304l, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryCardRendererKt$DiscoveryCardCarousel$8$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer num;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        int i2 = k.f70407h;
        if (!((Boolean) this.b.getValue()).booleanValue()) {
            return Unit.f87273a;
        }
        List list = (List) CollectionsKt.W(((Number) this.f70295c.getValue()).intValue(), this.f70294a);
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof l) {
                    arrayList.add(obj2);
                }
            }
            l lVar = (l) CollectionsKt.firstOrNull(arrayList);
            if (lVar != null) {
                num = new Integer(lVar.f70494a);
            } else {
                num = null;
            }
        } else {
            num = null;
        }
        h1 h1Var = this.f70296d;
        if (num == null) {
            h1Var.setValue(Boolean.FALSE);
            return Unit.f87273a;
        }
        h1Var.setValue(Boolean.TRUE);
        s2 s2Var = (s2) this.f70297e;
        if (num.intValue() == s2Var.i()) {
            return Unit.f87273a;
        }
        if (System.currentTimeMillis() - this.f70298f.i() < 600) {
            return Unit.f87273a;
        }
        int i3 = s2Var.i();
        String str = System.currentTimeMillis() - ((Number) this.f70299g.getValue()).longValue() < 1000 ? "MANUAL" : RegionUtil.REGION_STRING_AUTO;
        h1 h1Var2 = this.f70300h;
        h1Var2.setValue(str);
        String str2 = num.intValue() >= i3 ? "RIGHT" : "LEFT";
        h1 h1Var3 = this.f70301i;
        h1Var3.setValue(str2);
        s2Var.j(num.intValue());
        ((s2) this.f70302j).j(0);
        s2 s2Var2 = (s2) this.f70303k;
        s2Var2.j(s2Var2.i() + 1);
        ((Function1) this.f70304l.getValue()).invoke(new in.swiggy.android.widget.discovery.card.compose.kit.a(num.intValue(), 0, (String) h1Var2.getValue(), (String) h1Var3.getValue()));
        return Unit.f87273a;
    }
}
