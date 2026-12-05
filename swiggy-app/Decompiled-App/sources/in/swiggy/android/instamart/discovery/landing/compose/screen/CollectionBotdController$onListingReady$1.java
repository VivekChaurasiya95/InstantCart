package in.swiggy.android.instamart.discovery.landing.compose.screen;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.discovery.landing.compose.screen.CollectionBotdController$onListingReady$1", f = "CollectionBotdController.kt", l = {131, 132}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CollectionBotdController$onListingReady$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53541a;
    public final /* synthetic */ FrameLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z f53542c;

    /* JADX INFO: renamed from: in.swiggy.android.instamart.discovery.landing.compose.screen.CollectionBotdController$onListingReady$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.discovery.landing.compose.screen.CollectionBotdController$onListingReady$1$1", f = "CollectionBotdController.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ FrameLayout f53543a;
        public final /* synthetic */ z b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FrameLayout frameLayout, z zVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f53543a = frameLayout;
            this.b = zVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f53543a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            final FrameLayout frameLayout = this.f53543a;
            ViewPropertyAnimator interpolator = frameLayout.animate().alpha(0.5f).setInterpolator(new AccelerateInterpolator(1.9f));
            final z zVar = this.b;
            interpolator.withEndAction(new Runnable() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.x
                @Override // java.lang.Runnable
                public final void run() {
                    FrameLayout frameLayout2 = frameLayout;
                    frameLayout2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    frameLayout2.setVisibility(8);
                    z zVar2 = zVar;
                    zVar2.b.invoke(Boolean.FALSE);
                    View view = zVar2.f53926e;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    AppCompatActivity appCompatActivity = zVar2.f53923a;
                    com.facebook.appevents.c.b0(appCompatActivity.getWindow(), true);
                    in.swiggy.android.swiggylynx.utils.e.f66058a.remove("brand_of_the_day");
                    appCompatActivity.getWindow().setStatusBarColor(0);
                }
            }).start();
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionBotdController$onListingReady$1(FrameLayout frameLayout, z zVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = frameLayout;
        this.f53542c = zVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CollectionBotdController$onListingReady$1(this.b, this.f53542c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CollectionBotdController$onListingReady$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
    
        if (kotlinx.coroutines.n.D(r7, r1, r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53541a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f53541a = 1;
            if (kotlinx.coroutines.n.l(0L, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
        kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
        kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f53542c, null);
        this.f53541a = 2;
    }
}
