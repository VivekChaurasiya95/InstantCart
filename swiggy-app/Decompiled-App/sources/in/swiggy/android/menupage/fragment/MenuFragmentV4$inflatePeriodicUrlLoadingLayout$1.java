package in.swiggy.android.menupage.fragment;

import android.content.Context;
import android.webkit.WebView;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.menupage.viewmodel.s;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.fragment.MenuFragmentV4$inflatePeriodicUrlLoadingLayout$1", f = "MenuFragmentV4.kt", l = {495, 496}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuFragmentV4$inflatePeriodicUrlLoadingLayout$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56284a;
    public final /* synthetic */ MenuFragmentV4 b;

    /* JADX INFO: renamed from: in.swiggy.android.menupage.fragment.MenuFragmentV4$inflatePeriodicUrlLoadingLayout$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.fragment.MenuFragmentV4$inflatePeriodicUrlLoadingLayout$1$1", f = "MenuFragmentV4.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    @Instrumented
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MenuFragmentV4 f56285a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MenuFragmentV4 menuFragmentV4, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f56285a = menuFragmentV4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f56285a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String name;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            MenuFragmentV4 menuFragmentV4 = this.f56285a;
            Context f30397e = menuFragmentV4.getF30397e();
            if (f30397e != null) {
                try {
                    WebView webView = new WebView(f30397e);
                    menuFragmentV4.X1 = webView;
                    String str = ((s) menuFragmentV4.u1()).z2;
                    WebViewInstrumentationCallbacks.loadUrlCalled(webView);
                    webView.loadUrl(str);
                } catch (Exception e2) {
                    int i2 = MenuFragmentV4.p2;
                    if (g.class.isAnonymousClass()) {
                        name = g.class.getName();
                        if (name.length() > 23) {
                            name = name.substring(name.length() - 23, name.length());
                        }
                    } else {
                        name = g.class.getSimpleName();
                        if (name.length() > 23) {
                            name = name.substring(0, 23);
                        }
                    }
                    w.l(name, e2);
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuFragmentV4$inflatePeriodicUrlLoadingLayout$1(MenuFragmentV4 menuFragmentV4, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = menuFragmentV4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuFragmentV4$inflatePeriodicUrlLoadingLayout$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuFragmentV4$inflatePeriodicUrlLoadingLayout$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        if (kotlinx.coroutines.n.D(r7, r1, r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f56284a;
        if (i2 == 0) {
            l.b(obj);
            this.f56284a = 1;
            if (n.l(3000L, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.android.d dVar = m.f88127a;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, null);
        this.f56284a = 2;
    }
}
