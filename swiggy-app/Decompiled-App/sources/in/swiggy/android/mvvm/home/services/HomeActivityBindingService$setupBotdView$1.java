package in.swiggy.android.mvvm.home.services;

import android.animation.Animator;
import android.app.ActivityOptions;
import android.graphics.drawable.Drawable;
import android.view.ViewAnimationUtils;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp.databinding.n5;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.discovery.views.EdgeFadedRevealLayout;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.services.HomeActivityBindingService$setupBotdView$1", f = "HomeActivityBindingService.kt", l = {905, 915, 929, 943, 988}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityBindingService$setupBotdView$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ref$BooleanRef f57611a;
    public BusinessLine b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f57612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f57613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.discovery.interfaces.j f57614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f57615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j f57616g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z f57617h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.bumptech.glide.o f57618i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.accounts.components.ui.screen.i f57619j;

    /* JADX INFO: renamed from: in.swiggy.android.mvvm.home.services.HomeActivityBindingService$setupBotdView$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.services.HomeActivityBindingService$setupBotdView$1$1", f = "HomeActivityBindingService.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Drawable f57620a;
        public final /* synthetic */ com.bumptech.glide.o b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ z f57621c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ j f57622d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.accounts.components.ui.screen.i f57623e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Ref$BooleanRef f57624f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Drawable drawable, com.bumptech.glide.o oVar, z zVar, j jVar, in.swiggy.android.accounts.components.ui.screen.i iVar, Ref$BooleanRef ref$BooleanRef, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f57620a = drawable;
            this.b = oVar;
            this.f57621c = zVar;
            this.f57622d = jVar;
            this.f57623e = iVar;
            this.f57624f = ref$BooleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f57620a, this.b, this.f57621c, this.f57622d, this.f57623e, this.f57624f, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            LinkedHashMap linkedHashMap = in.swiggy.android.swiggylynx.utils.e.f66058a;
            LinkedHashMap linkedHashMap2 = in.swiggy.android.swiggylynx.utils.e.f66058a;
            Drawable drawable = this.f57620a;
            linkedHashMap2.put("brand_of_the_day", new WeakReference(drawable));
            com.bumptech.glide.l lVarQ = this.b.q(drawable);
            n5 n5Var = (n5) this.f57621c;
            lVarQ.P(n5Var.x);
            EdgeFadedRevealLayout edgeFadedRevealLayout = n5Var.w;
            edgeFadedRevealLayout.getClass();
            boolean zIsAttachedToWindow = edgeFadedRevealLayout.isAttachedToWindow();
            z zVar = this.f57621c;
            j jVar = this.f57622d;
            in.swiggy.android.accounts.components.ui.screen.i iVar = this.f57623e;
            Ref$BooleanRef ref$BooleanRef = this.f57624f;
            if (zIsAttachedToWindow) {
                n5 n5Var2 = (n5) zVar;
                EdgeFadedRevealLayout edgeFadedRevealLayout2 = n5Var2.w;
                EdgeFadedRevealLayout edgeFadedRevealLayout3 = n5Var2.w;
                double dHypot = Math.hypot(edgeFadedRevealLayout2.getWidth(), edgeFadedRevealLayout3.getHeight());
                int iQ = com.google.android.play.core.appupdate.b.Q(40.0f, ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) jVar.f57658a.K0().get())).f31949a);
                int width = edgeFadedRevealLayout3.getWidth() - iQ;
                int height = edgeFadedRevealLayout3.getHeight() - iQ;
                float f2 = (float) dHypot;
                Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(edgeFadedRevealLayout3, width, height, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2);
                edgeFadedRevealLayout3.b = width;
                edgeFadedRevealLayout3.f43324c = height;
                edgeFadedRevealLayout3.setVisibility(0);
                edgeFadedRevealLayout3.getClass();
                EdgeFadedRevealLayout.a(edgeFadedRevealLayout3, f2, Long.parseLong("400"));
                animatorCreateCircularReveal.setDuration(Long.parseLong("400"));
                animatorCreateCircularReveal.start();
                animatorCreateCircularReveal.addListener(new in.swiggy.android.feature.collection.service.f(jVar, zVar, iVar, ref$BooleanRef, 2));
            } else {
                edgeFadedRevealLayout.addOnAttachStateChangeListener(new f(edgeFadedRevealLayout, zVar, jVar, iVar, ref$BooleanRef));
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.mvvm.home.services.HomeActivityBindingService$setupBotdView$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.services.HomeActivityBindingService$setupBotdView$1$2", f = "HomeActivityBindingService.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j f57625a;
        public final /* synthetic */ z b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.accounts.components.ui.screen.i f57626c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Ref$BooleanRef f57627d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(j jVar, z zVar, in.swiggy.android.accounts.components.ui.screen.i iVar, Ref$BooleanRef ref$BooleanRef, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f57625a = jVar;
            this.b = zVar;
            this.f57626c = iVar;
            this.f57627d = ref$BooleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass2(this.f57625a, this.b, this.f57626c, this.f57627d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            HomeActivity homeActivity = this.f57625a.f57658a;
            n5 n5Var = (n5) this.b;
            this.f57626c.invoke(ActivityOptions.makeSceneTransitionAnimation(homeActivity, n5Var.w, "onBoard_shared_image").toBundle(), new Integer(n5Var.x.getHeight()), Boolean.valueOf(this.f57627d.f87424a));
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityBindingService$setupBotdView$1(in.swiggy.android.discovery.interfaces.j jVar, String str, j jVar2, z zVar, com.bumptech.glide.o oVar, in.swiggy.android.accounts.components.ui.screen.i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f57614e = jVar;
        this.f57615f = str;
        this.f57616g = jVar2;
        this.f57617h = zVar;
        this.f57618i = oVar;
        this.f57619j = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityBindingService$setupBotdView$1(this.f57614e, this.f57615f, this.f57616g, this.f57617h, this.f57618i, this.f57619j, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityBindingService$setupBotdView$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0167  */
    /* JADX WARN: Code duplicated, block: B:64:0x0182  */
    /* JADX WARN: Code duplicated, block: B:66:0x0192  */
    /* JADX WARN: Code duplicated, block: B:69:0x019a  */
    /* JADX WARN: Code duplicated, block: B:72:0x01bc  */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01b9, code lost:
    
        if (kotlinx.coroutines.n.D(r10, r1, r23) == r9) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01d9, code lost:
    
        if (kotlinx.coroutines.n.D(r8, r1, r23) == r9) goto L74;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Ref$BooleanRef ref$BooleanRef;
        BusinessLine businessLine;
        Ref$BooleanRef ref$BooleanRef2;
        Drawable drawableF;
        BusinessLine businessLineM0;
        String str;
        BusinessLine businessLine2;
        AppCompatImageView appCompatImageView;
        EdgeFadedRevealLayout edgeFadedRevealLayout;
        Ref$BooleanRef ref$BooleanRef3;
        Ref$BooleanRef ref$BooleanRef4;
        in.swiggy.android.accounts.components.ui.screen.i iVar;
        j jVar = this.f57616g;
        HomeActivity homeActivity = jVar.f57658a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57613d;
        z zVar = this.f57617h;
        if (i2 != 0) {
            if (i2 == 1) {
                str = this.f57612c;
                businessLine2 = this.b;
                ref$BooleanRef = this.f57611a;
                try {
                    kotlin.l.b(obj);
                    ref$BooleanRef.f87424a = false;
                    drawableF = (Drawable) ((com.bumptech.glide.l) ((com.bumptech.glide.l) this.f57618i.l().C(new com.bumptech.glide.load.engine.d(BucketKey$BucketKeyValue.AGGRESSIVE))).X(str).o()).a0(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
                } catch (Exception unused) {
                    businessLine = businessLine2;
                    if (businessLine == BusinessLine.Instamart) {
                        n5 n5Var = (n5) zVar;
                        appCompatImageView = n5Var.x;
                        appCompatImageView.getClass();
                        edgeFadedRevealLayout = n5Var.w;
                        edgeFadedRevealLayout.getClass();
                        this.f57611a = ref$BooleanRef;
                        this.b = null;
                        this.f57612c = null;
                        this.f57613d = 3;
                        if (j.a(appCompatImageView, edgeFadedRevealLayout, jVar, this, true) != coroutineSingletons) {
                            ref$BooleanRef3 = ref$BooleanRef;
                            ref$BooleanRef3.f87424a = true;
                            ref$BooleanRef2 = ref$BooleanRef3;
                            drawableF = homeActivity.C1().f(in.swiggy.android.commonapp.g.new_botd_transient_screen);
                            ref$BooleanRef4 = ref$BooleanRef2;
                            iVar = this.f57619j;
                            if (drawableF != null) {
                                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                                kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
                                AnonymousClass1 anonymousClass1 = new AnonymousClass1(drawableF, this.f57618i, this.f57617h, jVar, iVar, ref$BooleanRef4, null);
                                this.f57611a = null;
                                this.b = null;
                                this.f57612c = null;
                                this.f57613d = 4;
                            } else {
                                kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                                kotlinx.coroutines.android.d dVar2 = kotlinx.coroutines.internal.m.f88127a;
                                AnonymousClass2 anonymousClass2 = new AnonymousClass2(jVar, this.f57617h, iVar, ref$BooleanRef4, null);
                                this.f57611a = null;
                                this.b = null;
                                this.f57612c = null;
                                this.f57613d = 5;
                            }
                        }
                    } else {
                        ref$BooleanRef.f87424a = true;
                        drawableF = null;
                    }
                    return coroutineSingletons;
                }
                ref$BooleanRef2 = ref$BooleanRef;
                ref$BooleanRef4 = ref$BooleanRef2;
                iVar = this.f57619j;
                if (drawableF != null) {
                    kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
                    kotlinx.coroutines.android.d dVar3 = kotlinx.coroutines.internal.m.f88127a;
                    AnonymousClass1 anonymousClass3 = new AnonymousClass1(drawableF, this.f57618i, this.f57617h, jVar, iVar, ref$BooleanRef4, null);
                    this.f57611a = null;
                    this.b = null;
                    this.f57612c = null;
                    this.f57613d = 4;
                } else {
                    kotlinx.coroutines.scheduling.e eVar4 = o0.f88175a;
                    kotlinx.coroutines.android.d dVar4 = kotlinx.coroutines.internal.m.f88127a;
                    AnonymousClass2 anonymousClass4 = new AnonymousClass2(jVar, this.f57617h, iVar, ref$BooleanRef4, null);
                    this.f57611a = null;
                    this.b = null;
                    this.f57612c = null;
                    this.f57613d = 5;
                }
            } else if (i2 == 2) {
                businessLine = this.b;
                ref$BooleanRef2 = this.f57611a;
                try {
                    kotlin.l.b(obj);
                    ref$BooleanRef2.f87424a = true;
                    drawableF = homeActivity.C1().f(in.swiggy.android.commonapp.g.new_botd_transient_screen);
                } catch (Exception unused2) {
                    ref$BooleanRef = ref$BooleanRef2;
                    if (businessLine == BusinessLine.Instamart) {
                        n5 n5Var2 = (n5) zVar;
                        appCompatImageView = n5Var2.x;
                        appCompatImageView.getClass();
                        edgeFadedRevealLayout = n5Var2.w;
                        edgeFadedRevealLayout.getClass();
                        this.f57611a = ref$BooleanRef;
                        this.b = null;
                        this.f57612c = null;
                        this.f57613d = 3;
                        if (j.a(appCompatImageView, edgeFadedRevealLayout, jVar, this, true) != coroutineSingletons) {
                            ref$BooleanRef3 = ref$BooleanRef;
                            ref$BooleanRef3.f87424a = true;
                            ref$BooleanRef2 = ref$BooleanRef3;
                            drawableF = homeActivity.C1().f(in.swiggy.android.commonapp.g.new_botd_transient_screen);
                        }
                    } else {
                        ref$BooleanRef.f87424a = true;
                        drawableF = null;
                        ref$BooleanRef2 = ref$BooleanRef;
                    }
                    return coroutineSingletons;
                }
                ref$BooleanRef4 = ref$BooleanRef2;
                iVar = this.f57619j;
                if (drawableF != null) {
                    kotlinx.coroutines.scheduling.e eVar5 = o0.f88175a;
                    kotlinx.coroutines.android.d dVar5 = kotlinx.coroutines.internal.m.f88127a;
                    AnonymousClass1 anonymousClass5 = new AnonymousClass1(drawableF, this.f57618i, this.f57617h, jVar, iVar, ref$BooleanRef4, null);
                    this.f57611a = null;
                    this.b = null;
                    this.f57612c = null;
                    this.f57613d = 4;
                } else {
                    kotlinx.coroutines.scheduling.e eVar6 = o0.f88175a;
                    kotlinx.coroutines.android.d dVar6 = kotlinx.coroutines.internal.m.f88127a;
                    AnonymousClass2 anonymousClass6 = new AnonymousClass2(jVar, this.f57617h, iVar, ref$BooleanRef4, null);
                    this.f57611a = null;
                    this.b = null;
                    this.f57612c = null;
                    this.f57613d = 5;
                }
            } else if (i2 == 3) {
                ref$BooleanRef3 = this.f57611a;
                kotlin.l.b(obj);
                ref$BooleanRef3.f87424a = true;
                ref$BooleanRef2 = ref$BooleanRef3;
                drawableF = homeActivity.C1().f(in.swiggy.android.commonapp.g.new_botd_transient_screen);
                ref$BooleanRef4 = ref$BooleanRef2;
                iVar = this.f57619j;
                if (drawableF != null) {
                    kotlinx.coroutines.scheduling.e eVar7 = o0.f88175a;
                    kotlinx.coroutines.android.d dVar7 = kotlinx.coroutines.internal.m.f88127a;
                    AnonymousClass1 anonymousClass7 = new AnonymousClass1(drawableF, this.f57618i, this.f57617h, jVar, iVar, ref$BooleanRef4, null);
                    this.f57611a = null;
                    this.b = null;
                    this.f57612c = null;
                    this.f57613d = 4;
                } else {
                    kotlinx.coroutines.scheduling.e eVar8 = o0.f88175a;
                    kotlinx.coroutines.android.d dVar8 = kotlinx.coroutines.internal.m.f88127a;
                    AnonymousClass2 anonymousClass8 = new AnonymousClass2(jVar, this.f57617h, iVar, ref$BooleanRef4, null);
                    this.f57611a = null;
                    this.b = null;
                    this.f57612c = null;
                    this.f57613d = 5;
                }
            } else {
                if (i2 != 4 && i2 != 5) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        Ref$BooleanRef ref$BooleanRef5 = new Ref$BooleanRef();
        in.swiggy.android.discovery.interfaces.j jVar2 = this.f57614e;
        BusinessLine businessLineM1 = jVar2 != null ? ((DiscoveryWrapperFragment) jVar2).m0() : null;
        try {
            String str2 = this.f57615f;
            if (str2 != null && str2.length() != 0) {
                Object obj2 = homeActivity.K0().get();
                obj2.getClass();
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) obj2;
                String str3 = this.f57615f;
                int iD = ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) homeActivity.K0().get())).b.d();
                int iC = ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) homeActivity.K0().get())).b.c();
                LifecycleOwner lifecycleOwnerC = jVar.c();
                in.swiggy.android.discovery.interfaces.j jVar3 = lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) lifecycleOwnerC : null;
                if (jVar3 == null || (businessLineM0 = ((DiscoveryWrapperFragment) jVar3).m0()) == null) {
                    businessLineM0 = BusinessLine.Instamart;
                }
                String strI = in.swiggy.android.commons.utils.contextservice.c.i(iD, iC, 192, cVar, businessLineM0, str3, false, false);
                AppCompatImageView appCompatImageView2 = ((n5) zVar).x;
                appCompatImageView2.getClass();
                EdgeFadedRevealLayout edgeFadedRevealLayout2 = ((n5) zVar).w;
                edgeFadedRevealLayout2.getClass();
                this.f57611a = ref$BooleanRef5;
                this.b = businessLineM1;
                this.f57612c = strI;
                this.f57613d = 1;
                if (j.a(appCompatImageView2, edgeFadedRevealLayout2, jVar, this, false) != coroutineSingletons) {
                    BusinessLine businessLine3 = businessLineM1;
                    ref$BooleanRef = ref$BooleanRef5;
                    str = strI;
                    businessLine2 = businessLine3;
                    ref$BooleanRef.f87424a = false;
                    drawableF = (Drawable) ((com.bumptech.glide.l) ((com.bumptech.glide.l) this.f57618i.l().C(new com.bumptech.glide.load.engine.d(BucketKey$BucketKeyValue.AGGRESSIVE))).X(str).o()).a0(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
                    ref$BooleanRef2 = ref$BooleanRef;
                    ref$BooleanRef4 = ref$BooleanRef2;
                    iVar = this.f57619j;
                    if (drawableF != null) {
                        kotlinx.coroutines.scheduling.e eVar9 = o0.f88175a;
                        kotlinx.coroutines.android.d dVar9 = kotlinx.coroutines.internal.m.f88127a;
                        AnonymousClass1 anonymousClass9 = new AnonymousClass1(drawableF, this.f57618i, this.f57617h, jVar, iVar, ref$BooleanRef4, null);
                        this.f57611a = null;
                        this.b = null;
                        this.f57612c = null;
                        this.f57613d = 4;
                    } else {
                        kotlinx.coroutines.scheduling.e eVar10 = o0.f88175a;
                        kotlinx.coroutines.android.d dVar10 = kotlinx.coroutines.internal.m.f88127a;
                        AnonymousClass2 anonymousClass10 = new AnonymousClass2(jVar, this.f57617h, iVar, ref$BooleanRef4, null);
                        this.f57611a = null;
                        this.b = null;
                        this.f57612c = null;
                        this.f57613d = 5;
                    }
                }
            } else if (businessLineM1 == BusinessLine.Instamart) {
                AppCompatImageView appCompatImageView3 = ((n5) zVar).x;
                appCompatImageView3.getClass();
                EdgeFadedRevealLayout edgeFadedRevealLayout3 = ((n5) zVar).w;
                edgeFadedRevealLayout3.getClass();
                this.f57611a = ref$BooleanRef5;
                this.b = businessLineM1;
                this.f57613d = 2;
                if (j.a(appCompatImageView3, edgeFadedRevealLayout3, jVar, this, true) != coroutineSingletons) {
                    ref$BooleanRef2 = ref$BooleanRef5;
                    ref$BooleanRef2.f87424a = true;
                    drawableF = homeActivity.C1().f(in.swiggy.android.commonapp.g.new_botd_transient_screen);
                    ref$BooleanRef4 = ref$BooleanRef2;
                    iVar = this.f57619j;
                    if (drawableF != null) {
                        kotlinx.coroutines.scheduling.e eVar11 = o0.f88175a;
                        kotlinx.coroutines.android.d dVar11 = kotlinx.coroutines.internal.m.f88127a;
                        AnonymousClass1 anonymousClass11 = new AnonymousClass1(drawableF, this.f57618i, this.f57617h, jVar, iVar, ref$BooleanRef4, null);
                        this.f57611a = null;
                        this.b = null;
                        this.f57612c = null;
                        this.f57613d = 4;
                    } else {
                        kotlinx.coroutines.scheduling.e eVar12 = o0.f88175a;
                        kotlinx.coroutines.android.d dVar12 = kotlinx.coroutines.internal.m.f88127a;
                        AnonymousClass2 anonymousClass12 = new AnonymousClass2(jVar, this.f57617h, iVar, ref$BooleanRef4, null);
                        this.f57611a = null;
                        this.b = null;
                        this.f57612c = null;
                        this.f57613d = 5;
                    }
                }
            } else {
                ref$BooleanRef5.f87424a = true;
                ref$BooleanRef2 = ref$BooleanRef5;
                drawableF = null;
                ref$BooleanRef4 = ref$BooleanRef2;
                iVar = this.f57619j;
                if (drawableF != null) {
                    kotlinx.coroutines.scheduling.e eVar13 = o0.f88175a;
                    kotlinx.coroutines.android.d dVar13 = kotlinx.coroutines.internal.m.f88127a;
                    AnonymousClass1 anonymousClass13 = new AnonymousClass1(drawableF, this.f57618i, this.f57617h, jVar, iVar, ref$BooleanRef4, null);
                    this.f57611a = null;
                    this.b = null;
                    this.f57612c = null;
                    this.f57613d = 4;
                } else {
                    kotlinx.coroutines.scheduling.e eVar14 = o0.f88175a;
                    kotlinx.coroutines.android.d dVar14 = kotlinx.coroutines.internal.m.f88127a;
                    AnonymousClass2 anonymousClass14 = new AnonymousClass2(jVar, this.f57617h, iVar, ref$BooleanRef4, null);
                    this.f57611a = null;
                    this.b = null;
                    this.f57612c = null;
                    this.f57613d = 5;
                }
            }
        } catch (Exception unused3) {
            BusinessLine businessLine4 = businessLineM1;
            ref$BooleanRef = ref$BooleanRef5;
            businessLine = businessLine4;
            if (businessLine == BusinessLine.Instamart) {
                n5 n5Var3 = (n5) zVar;
                appCompatImageView = n5Var3.x;
                appCompatImageView.getClass();
                edgeFadedRevealLayout = n5Var3.w;
                edgeFadedRevealLayout.getClass();
                this.f57611a = ref$BooleanRef;
                this.b = null;
                this.f57612c = null;
                this.f57613d = 3;
                if (j.a(appCompatImageView, edgeFadedRevealLayout, jVar, this, true) != coroutineSingletons) {
                    ref$BooleanRef3 = ref$BooleanRef;
                    ref$BooleanRef3.f87424a = true;
                    ref$BooleanRef2 = ref$BooleanRef3;
                    drawableF = homeActivity.C1().f(in.swiggy.android.commonapp.g.new_botd_transient_screen);
                    ref$BooleanRef4 = ref$BooleanRef2;
                    iVar = this.f57619j;
                    if (drawableF != null) {
                        kotlinx.coroutines.scheduling.e eVar15 = o0.f88175a;
                        kotlinx.coroutines.android.d dVar15 = kotlinx.coroutines.internal.m.f88127a;
                        AnonymousClass1 anonymousClass15 = new AnonymousClass1(drawableF, this.f57618i, this.f57617h, jVar, iVar, ref$BooleanRef4, null);
                        this.f57611a = null;
                        this.b = null;
                        this.f57612c = null;
                        this.f57613d = 4;
                    } else {
                        kotlinx.coroutines.scheduling.e eVar16 = o0.f88175a;
                        kotlinx.coroutines.android.d dVar16 = kotlinx.coroutines.internal.m.f88127a;
                        AnonymousClass2 anonymousClass16 = new AnonymousClass2(jVar, this.f57617h, iVar, ref$BooleanRef4, null);
                        this.f57611a = null;
                        this.b = null;
                        this.f57612c = null;
                        this.f57613d = 5;
                    }
                }
            } else {
                ref$BooleanRef.f87424a = true;
                drawableF = null;
                ref$BooleanRef2 = ref$BooleanRef;
                ref$BooleanRef4 = ref$BooleanRef2;
                iVar = this.f57619j;
                if (drawableF != null) {
                    kotlinx.coroutines.scheduling.e eVar17 = o0.f88175a;
                    kotlinx.coroutines.android.d dVar17 = kotlinx.coroutines.internal.m.f88127a;
                    AnonymousClass1 anonymousClass17 = new AnonymousClass1(drawableF, this.f57618i, this.f57617h, jVar, iVar, ref$BooleanRef4, null);
                    this.f57611a = null;
                    this.b = null;
                    this.f57612c = null;
                    this.f57613d = 4;
                } else {
                    kotlinx.coroutines.scheduling.e eVar18 = o0.f88175a;
                    kotlinx.coroutines.android.d dVar18 = kotlinx.coroutines.internal.m.f88127a;
                    AnonymousClass2 anonymousClass18 = new AnonymousClass2(jVar, this.f57617h, iVar, ref$BooleanRef4, null);
                    this.f57611a = null;
                    this.b = null;
                    this.f57612c = null;
                    this.f57613d = 5;
                }
            }
        }
        return coroutineSingletons;
    }
}
