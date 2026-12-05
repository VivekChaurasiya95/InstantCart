package in.swiggy.android.feature.voiceSearch.viewmodels;

import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.voiceSearch.viewmodels.VoiceSearchHalfFragmentViewModel$launchDeeplink$1", f = "VoiceSearchHalfFragmentViewModel.kt", l = {348}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class VoiceSearchHalfFragmentViewModel$launchDeeplink$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50638a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f50639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f50640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f50641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f50642f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceSearchHalfFragmentViewModel$launchDeeplink$1(boolean z, c cVar, String str, String str2, boolean z2, d dVar) {
        super(2, dVar);
        this.b = z;
        this.f50639c = cVar;
        this.f50640d = str;
        this.f50641e = str2;
        this.f50642f = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new VoiceSearchHalfFragmentViewModel$launchDeeplink$1(this.b, this.f50639c, this.f50640d, this.f50641e, this.f50642f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoiceSearchHalfFragmentViewModel$launchDeeplink$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        c cVar = this.f50639c;
        String str = cVar.n;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f50638a;
        boolean z = this.b;
        if (i2 == 0) {
            l.b(obj);
            if (!z) {
                this.f50638a = 1;
                if (n.l(1000L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        String str2 = this.f50640d;
        str2.getClass();
        String str3 = this.f50641e;
        str3.getClass();
        boolean z2 = this.f50642f;
        if (z) {
            cVar.S3().d(cVar.S3().s(str3, "click-half-card-voice-search", "Try Again", 9999, in.swiggy.android.searchutils.c.k(cVar.B, new in.swiggy.android.feature.voiceSearch.a(str, str2)), cVar.R3(null, z2)));
        } else {
            cVar.S3().a(cVar.S3().s(str3, "impression-half-card-voice-search", z2 ? str2 : "Got it. Showing results for ".concat(str2), 9999, in.swiggy.android.searchutils.c.k(cVar.B, new in.swiggy.android.feature.voiceSearch.a(str, str2)), cVar.R3(str2, z2)));
        }
        cVar.x.invoke(str2, str);
        cVar.f50647f.f50634a.dismiss();
        return Unit.f87273a;
    }
}
