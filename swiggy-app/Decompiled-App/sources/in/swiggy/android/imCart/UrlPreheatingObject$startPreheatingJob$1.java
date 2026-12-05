package in.swiggy.android.imCart;

import android.content.Context;
import android.webkit.WebView;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.UrlPreheatingObject$startPreheatingJob$1", f = "UrlPreheatingObject.kt", l = {109, 111}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class UrlPreheatingObject$startPreheatingJob$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f51998a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f51999c;

    /* JADX INFO: renamed from: in.swiggy.android.imCart.UrlPreheatingObject$startPreheatingJob$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.UrlPreheatingObject$startPreheatingJob$1$1", f = "UrlPreheatingObject.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    @Instrumented
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f52000a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f52000a = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f52000a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            dagger.a aVar = v0.f52491a;
            Context context = v0.f52494e;
            if (context == null) {
                Intrinsics.l("appContext");
                throw null;
            }
            WebView webView = new WebView(context);
            dagger.a aVar2 = v0.f52491a;
            webView.setWebViewClient(new u0());
            String str = this.f52000a;
            if (str == null) {
                dagger.a aVar3 = v0.f52491a;
                if (aVar3 == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                Object obj2 = aVar3.get();
                obj2.getClass();
                str = in.swiggy.android.widget.grid.meals.view.di.a.n((IFeatureFlags) obj2).f52457d;
            }
            WebViewInstrumentationCallbacks.loadUrlCalled(webView);
            webView.loadUrl(str);
            v0.f52500k = webView;
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UrlPreheatingObject$startPreheatingJob$1(String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f51999c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new UrlPreheatingObject$startPreheatingJob$1(this.f51999c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UrlPreheatingObject$startPreheatingJob$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006d, code lost:
    
        if (kotlinx.coroutines.n.D(r10, r1, r9) == r0) goto L31;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long jLongValue;
        long j2;
        Long lS0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    j2 = this.f51998a;
                    kotlin.l.b(obj);
                } else {
                    if (i2 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                }
                return Unit.f87273a;
            }
            kotlin.l.b(obj);
            dagger.a aVar = v0.f52491a;
            dagger.a aVar2 = v0.f52491a;
            if (aVar2 == null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            Object obj2 = aVar2.get();
            obj2.getClass();
            String str = in.swiggy.android.widget.grid.meals.view.di.a.n((IFeatureFlags) obj2).f52456c;
            jLongValue = (str == null || (lS0 = StringsKt.s0(10, str)) == null) ? 1000L : lS0.longValue();
            if (jLongValue > 0) {
                this.f51998a = jLongValue;
                this.b = 1;
                if (kotlinx.coroutines.n.l(jLongValue, this) != coroutineSingletons) {
                    j2 = jLongValue;
                }
            } else {
                kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
                kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f51999c, null);
                this.f51998a = jLongValue;
                this.b = 2;
            }
            return coroutineSingletons;
            jLongValue = j2;
            kotlinx.coroutines.scheduling.e eVar2 = kotlinx.coroutines.o0.f88175a;
            kotlinx.coroutines.android.d dVar2 = kotlinx.coroutines.internal.m.f88127a;
            AnonymousClass1 anonymousClass2 = new AnonymousClass1(this.f51999c, null);
            this.f51998a = jLongValue;
            this.b = 2;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("UrlPreheatingManager", e2);
            dagger.a aVar3 = v0.f52491a;
            v0.e();
        }
    }
}
