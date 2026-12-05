package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuToolbarChromeKt$AnimatedStickySearchToolbar$1$1", f = "MenuToolbarChrome.kt", l = {212, 213, 215, 231}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuToolbarChromeKt$AnimatedStickySearchToolbar$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34536a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f34537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f34538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34539e;

    /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.MenuToolbarChromeKt$AnimatedStickySearchToolbar$1$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuToolbarChromeKt$AnimatedStickySearchToolbar$1$1$1", f = "MenuToolbarChrome.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f34540a;
        public final /* synthetic */ androidx.compose.animation.core.b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.animation.core.b f34541c;

        /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.MenuToolbarChromeKt$AnimatedStickySearchToolbar$1$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuToolbarChromeKt$AnimatedStickySearchToolbar$1$1$1$1", f = "MenuToolbarChrome.kt", l = {217, 218}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class C00641 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f34542a;
            public final /* synthetic */ androidx.compose.animation.core.b b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00641(androidx.compose.animation.core.b bVar, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new C00641(this.b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00641) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
            
                if (androidx.compose.animation.core.b.c(r11.b, r5, r6, null, null, r11, 12) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f34542a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    this.f34542a = 1;
                    if (kotlinx.coroutines.n.l(20L, this) != coroutineSingletons) {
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
                Float f2 = new Float(1.0f);
                androidx.compose.animation.core.w1 w1VarI = androidx.compose.animation.core.c.i(160, 0, null, 6);
                this.f34542a = 2;
            }
        }

        /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.MenuToolbarChromeKt$AnimatedStickySearchToolbar$1$1$1$2, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuToolbarChromeKt$AnimatedStickySearchToolbar$1$1$1$2", f = "MenuToolbarChrome.kt", l = {224}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f34543a;
            public final /* synthetic */ androidx.compose.animation.core.b b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(androidx.compose.animation.core.b bVar, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new AnonymousClass2(this.b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f34543a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    Float f2 = new Float(1.0f);
                    androidx.compose.animation.core.w1 w1VarI = androidx.compose.animation.core.c.i(20, 0, null, 6);
                    this.f34543a = 1;
                    if (androidx.compose.animation.core.b.c(this.b, f2, w1VarI, null, null, this, 12) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                }
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(androidx.compose.animation.core.b bVar, androidx.compose.animation.core.b bVar2, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = bVar;
            this.f34541c = bVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f34541c, dVar);
            anonymousClass1.f34540a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.f34540a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            kotlinx.coroutines.n.w(d0Var, null, null, new C00641(this.b, null), 3);
            kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass2(this.f34541c, null), 3);
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.MenuToolbarChromeKt$AnimatedStickySearchToolbar$1$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuToolbarChromeKt$AnimatedStickySearchToolbar$1$1$2", f = "MenuToolbarChrome.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lkotlinx/coroutines/g1;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lkotlinx/coroutines/g1;"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super kotlinx.coroutines.g1>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f34544a;
        public final /* synthetic */ androidx.compose.animation.core.b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.animation.core.b f34545c;

        /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.MenuToolbarChromeKt$AnimatedStickySearchToolbar$1$1$2$1, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuToolbarChromeKt$AnimatedStickySearchToolbar$1$1$2$1", f = "MenuToolbarChrome.kt", l = {233, 234}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f34546a;
            public final /* synthetic */ androidx.compose.animation.core.b b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(androidx.compose.animation.core.b bVar, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new AnonymousClass1(this.b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
            
                if (androidx.compose.animation.core.b.c(r11.b, r5, r6, null, null, r11, 12) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f34546a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    this.f34546a = 1;
                    if (kotlinx.coroutines.n.l(20L, this) != coroutineSingletons) {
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
                Float f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                androidx.compose.animation.core.w1 w1VarI = androidx.compose.animation.core.c.i(160, 0, null, 6);
                this.f34546a = 2;
            }
        }

        /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.MenuToolbarChromeKt$AnimatedStickySearchToolbar$1$1$2$2, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuToolbarChromeKt$AnimatedStickySearchToolbar$1$1$2$2", f = "MenuToolbarChrome.kt", l = {240, 241}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class C00652 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f34547a;
            public final /* synthetic */ androidx.compose.animation.core.b b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00652(androidx.compose.animation.core.b bVar, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new C00652(this.b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00652) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
            
                if (androidx.compose.animation.core.b.c(r11.b, r5, r6, null, null, r11, 12) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f34547a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    this.f34547a = 1;
                    if (kotlinx.coroutines.n.l(110L, this) != coroutineSingletons) {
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
                Float f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                androidx.compose.animation.core.w1 w1VarI = androidx.compose.animation.core.c.i(20, 0, null, 6);
                this.f34547a = 2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(androidx.compose.animation.core.b bVar, androidx.compose.animation.core.b bVar2, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = bVar;
            this.f34545c = bVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.b, this.f34545c, dVar);
            anonymousClass2.f34544a = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.f34544a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass1(this.b, null), 3);
            return kotlinx.coroutines.n.w(d0Var, null, null, new C00652(this.f34545c, null), 3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuToolbarChromeKt$AnimatedStickySearchToolbar$1$1(boolean z, androidx.compose.animation.core.b bVar, androidx.compose.animation.core.b bVar2, androidx.compose.runtime.h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f34537c = bVar;
        this.f34538d = bVar2;
        this.f34539e = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuToolbarChromeKt$AnimatedStickySearchToolbar$1$1(this.b, this.f34537c, this.f34538d, this.f34539e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuToolbarChromeKt$AnimatedStickySearchToolbar$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0067  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0072, code lost:
    
        if (kotlinx.coroutines.n.k(r12, r11) == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008c, code lost:
    
        if (kotlinx.coroutines.n.k(r12, r11) == r0) goto L31;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Float f2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34536a;
        androidx.compose.animation.core.b bVar = this.f34538d;
        androidx.compose.animation.core.b bVar2 = this.f34537c;
        androidx.compose.runtime.h1 h1Var = this.f34539e;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (!this.b) {
                if (((Boolean) h1Var.getValue()).booleanValue()) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(bVar2, bVar, null);
                    this.f34536a = 4;
                }
                return Unit.f87273a;
            }
            if (((Boolean) h1Var.getValue()).booleanValue()) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(bVar2, bVar, null);
                this.f34536a = 3;
            } else {
                h1Var.setValue(Boolean.TRUE);
                Float f3 = new Float(0.1f);
                this.f34536a = 1;
                if (bVar2.f(f3, this) != coroutineSingletons) {
                    f2 = new Float(0.1f);
                    this.f34536a = 2;
                    if (bVar.f(f2, this) != coroutineSingletons) {
                        AnonymousClass1 anonymousClass3 = new AnonymousClass1(bVar2, bVar, null);
                        this.f34536a = 3;
                    }
                }
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
            f2 = new Float(0.1f);
            this.f34536a = 2;
            if (bVar.f(f2, this) != coroutineSingletons) {
                AnonymousClass1 anonymousClass4 = new AnonymousClass1(bVar2, bVar, null);
                this.f34536a = 3;
            }
            return coroutineSingletons;
        }
        if (i2 == 2) {
            kotlin.l.b(obj);
            AnonymousClass1 anonymousClass5 = new AnonymousClass1(bVar2, bVar, null);
            this.f34536a = 3;
        } else if (i2 == 3) {
            kotlin.l.b(obj);
        } else {
            if (i2 != 4) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            h1Var.setValue(Boolean.FALSE);
        }
        return Unit.f87273a;
    }
}
