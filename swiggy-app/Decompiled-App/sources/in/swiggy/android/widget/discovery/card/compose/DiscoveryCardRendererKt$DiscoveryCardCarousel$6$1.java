package in.swiggy.android.widget.discovery.card.compose;

import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import com.google.android.exoplayer2.r;
import com.google.android.exoplayer2.x0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.discovery.card.compose.DiscoveryCardRendererKt$DiscoveryCardCarousel$6$1", f = "DiscoveryCardRenderer.kt", l = {297}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryCardRendererKt$DiscoveryCardCarousel$6$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f70281a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f70282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f70283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f70284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f70285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h1 f70286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g1 f70287h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ g1 f70288i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ h1 f70289j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ g1 f70290k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ g1 f70291l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ g1 f70292m;
    public final /* synthetic */ g1 n;
    public final /* synthetic */ h1 o;
    public final /* synthetic */ h1 p;
    public final /* synthetic */ h1 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryCardRendererKt$DiscoveryCardCarousel$6$1(String str, r rVar, boolean z, h1 h1Var, g1 g1Var, g1 g1Var2, h1 h1Var2, g1 g1Var3, g1 g1Var4, g1 g1Var5, g1 g1Var6, h1 h1Var3, h1 h1Var4, h1 h1Var5, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f70283d = str;
        this.f70284e = rVar;
        this.f70285f = z;
        this.f70286g = h1Var;
        this.f70287h = g1Var;
        this.f70288i = g1Var2;
        this.f70289j = h1Var2;
        this.f70290k = g1Var3;
        this.f70291l = g1Var4;
        this.f70292m = g1Var5;
        this.n = g1Var6;
        this.o = h1Var3;
        this.p = h1Var4;
        this.q = h1Var5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryCardRendererKt$DiscoveryCardCarousel$6$1(this.f70283d, this.f70284e, this.f70285f, this.f70286g, this.f70287h, this.f70288i, this.f70289j, this.f70290k, this.f70291l, this.f70292m, this.n, this.o, this.p, this.q, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryCardRendererKt$DiscoveryCardCarousel$6$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00dc  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        int i2;
        String str2;
        int i3;
        s2 s2Var;
        s2 s2Var2;
        String str3;
        String str4;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = this.f70282c;
        h1 h1Var = this.f70286g;
        h1 h1Var2 = this.f70289j;
        String str5 = this.f70283d;
        r rVar = this.f70284e;
        if (i4 == 0) {
            kotlin.l.b(obj);
            if (StringsKt.T(str5)) {
                rVar.stop();
                int i5 = k.f70407h;
                h1Var.setValue(Boolean.FALSE);
                return Unit.f87273a;
            }
            int i6 = k.f70407h;
            int i7 = ((s2) this.f70287h).i();
            s2 s2Var3 = (s2) this.f70288i;
            str = str5 + ":" + i7 + ":" + s2Var3.i();
            if (!str.equals((String) h1Var2.getValue())) {
                i2 = !StringsKt.T((String) h1Var2.getValue()) ? 1 : 0;
                if (s2Var3.i() > 0) {
                    this.f70281a = str;
                    this.b = i2;
                    this.f70282c = 1;
                    if (kotlinx.coroutines.n.l(500L, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    str2 = str;
                    i3 = i2;
                } else {
                    int i8 = k.f70407h;
                    h1Var.setValue(Boolean.FALSE);
                    int i9 = ((s2) this.f70290k).i();
                    s2Var = (s2) this.f70291l;
                    s2Var.j(i9);
                    int i10 = ((s2) this.f70292m).i();
                    s2Var2 = (s2) this.n;
                    s2Var2.j(i10);
                    str3 = (String) this.o.getValue();
                    str4 = (String) this.p.getValue();
                    rVar.G(x0.b(str5));
                    rVar.seekTo(0L);
                    rVar.b();
                    h1Var2.setValue(str);
                    if (i2 != 0) {
                        ((Function1) this.q.getValue()).invoke(new in.swiggy.android.widget.discovery.card.compose.kit.d(s2Var.i(), s2Var2.i(), str3, str4));
                    }
                }
            }
            rVar.v(this.f70285f);
            return Unit.f87273a;
        }
        if (i4 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i3 = this.b;
        str2 = this.f70281a;
        kotlin.l.b(obj);
        i2 = i3;
        str = str2;
        int i11 = k.f70407h;
        h1Var.setValue(Boolean.FALSE);
        int i12 = ((s2) this.f70290k).i();
        s2Var = (s2) this.f70291l;
        s2Var.j(i12);
        int i13 = ((s2) this.f70292m).i();
        s2Var2 = (s2) this.n;
        s2Var2.j(i13);
        str3 = (String) this.o.getValue();
        str4 = (String) this.p.getValue();
        rVar.G(x0.b(str5));
        rVar.seekTo(0L);
        rVar.b();
        h1Var2.setValue(str);
        if (i2 != 0) {
            ((Function1) this.q.getValue()).invoke(new in.swiggy.android.widget.discovery.card.compose.kit.d(s2Var.i(), s2Var2.i(), str3, str4));
        }
        rVar.v(this.f70285f);
        return Unit.f87273a;
    }
}
