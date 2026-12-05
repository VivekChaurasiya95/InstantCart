package in.swiggy.android.feature.dynamicAppIcon;

import in.swiggy.android.commons.utils.w;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.dynamicAppIcon.AppIconController$handlePushTriggeredIconChange$1", f = "AppIconController.kt", l = {177}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AppIconController$handlePushTriggeredIconChange$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48587a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f48588c;

    /* JADX INFO: renamed from: in.swiggy.android.feature.dynamicAppIcon.AppIconController$handlePushTriggeredIconChange$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.dynamicAppIcon.AppIconController$handlePushTriggeredIconChange$1$1", f = "AppIconController.kt", l = {647}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public kotlinx.coroutines.sync.c f48589a;
        public Map b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public d f48590c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f48591d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ d f48592e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Map f48593f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(d dVar, Map map, kotlin.coroutines.d dVar2) {
            super(2, dVar2);
            this.f48592e = dVar;
            this.f48593f = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f48592e, this.f48593f, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x006c A[Catch: all -> 0x005a, Exception -> 0x0076, TryCatch #1 {Exception -> 0x0076, blocks: (B:12:0x003c, B:26:0x006c, B:28:0x0072, B:31:0x0078, B:36:0x0084, B:24:0x0063), top: B:46:0x003c, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:28:0x0072 A[Catch: all -> 0x005a, Exception -> 0x0076, TryCatch #1 {Exception -> 0x0076, blocks: (B:12:0x003c, B:26:0x006c, B:28:0x0072, B:31:0x0078, B:36:0x0084, B:24:0x0063), top: B:46:0x003c, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:31:0x0078 A[Catch: all -> 0x005a, Exception -> 0x0076, TryCatch #1 {Exception -> 0x0076, blocks: (B:12:0x003c, B:26:0x006c, B:28:0x0072, B:31:0x0078, B:36:0x0084, B:24:0x0063), top: B:46:0x003c, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x0080  */
        /* JADX WARN: Code duplicated, block: B:34:0x0081  */
        /* JADX WARN: Code duplicated, block: B:36:0x0084 A[Catch: all -> 0x005a, Exception -> 0x0076, TRY_LEAVE, TryCatch #1 {Exception -> 0x0076, blocks: (B:12:0x003c, B:26:0x006c, B:28:0x0072, B:31:0x0078, B:36:0x0084, B:24:0x0063), top: B:46:0x003c, outer: #2 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            d dVar;
            kotlinx.coroutines.sync.c cVar;
            Map map;
            a aVarF;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f48591d;
            boolean z = true;
            if (i2 == 0) {
                l.b(obj);
                d dVar2 = this.f48592e;
                kotlinx.coroutines.sync.c cVar2 = dVar2.f48633i;
                Map map2 = this.f48593f;
                this.f48589a = cVar2;
                this.b = map2;
                this.f48590c = dVar2;
                this.f48591d = 1;
                if (cVar2.a(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                dVar = dVar2;
                cVar = cVar2;
                map = map2;
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                dVar = this.f48590c;
                map = this.b;
                cVar = this.f48589a;
                l.b(obj);
            }
            try {
                try {
                    String str = (String) map.get("im_app_icon_config");
                    if (str != null) {
                        try {
                            aVarF = StringsKt.T(str) ? dVar.f() : (a) in.swiggy.android.tejas.commons.utils.a.a().a(str, a.class);
                        } catch (Exception e2) {
                            w.l("AppIconController", e2);
                            aVarF = dVar.f();
                        }
                        if (aVarF != null) {
                            if (aVarF.getEnabled()) {
                                dVar.f48632h = aVarF;
                                if (dVar.a(aVarF) == null) {
                                    z = false;
                                }
                                if (z) {
                                    dVar.p("push_notification");
                                }
                            } else {
                                dVar.r();
                            }
                        }
                    } else {
                        if (aVarF != null) {
                            if (aVarF.getEnabled()) {
                                dVar.r();
                            } else {
                                dVar.f48632h = aVarF;
                                if (dVar.a(aVarF) == null) {
                                    z = false;
                                }
                                if (z) {
                                    dVar.p("push_notification");
                                }
                            }
                        }
                    }
                } catch (Exception e3) {
                    w.l("AppIconController", e3);
                }
                return Unit.f87273a;
            } finally {
                cVar.e(null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppIconController$handlePushTriggeredIconChange$1(d dVar, Map map, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
        this.f48588c = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AppIconController$handlePushTriggeredIconChange$1(this.b, this.f48588c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AppIconController$handlePushTriggeredIconChange$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f48587a;
        if (i2 == 0) {
            l.b(obj);
            d dVar = this.b;
            z zVarR0 = dVar.f48631g.R0();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(dVar, this.f48588c, null);
            this.f48587a = 1;
            if (n.D(zVarR0, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
