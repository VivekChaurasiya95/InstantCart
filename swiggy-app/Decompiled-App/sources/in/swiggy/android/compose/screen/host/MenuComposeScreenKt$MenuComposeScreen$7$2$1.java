package in.swiggy.android.compose.screen.host;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeScreenKt$MenuComposeScreen$7$2$1", f = "MenuComposeScreen.kt", l = {388}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuComposeScreenKt$MenuComposeScreen$7$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34252a;
    public final /* synthetic */ pb b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.list.paging.j f34256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34257g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.unit.d f34258h;

    /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.MenuComposeScreenKt$MenuComposeScreen$7$2$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeScreenKt$MenuComposeScreen$7$2$1$1", f = "MenuComposeScreen.kt", l = {393, 399}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass1 extends SuspendLambda implements Function2<Unit, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34259a;
        public final /* synthetic */ androidx.compose.runtime.h1 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.runtime.h1 f34260c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.runtime.h1 f34261d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.widget.list.paging.j f34262e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.runtime.h1 f34263f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.ui.unit.d f34264g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(androidx.compose.runtime.h1 h1Var, androidx.compose.runtime.h1 h1Var2, androidx.compose.runtime.h1 h1Var3, in.swiggy.android.widget.list.paging.j jVar, androidx.compose.runtime.h1 h1Var4, androidx.compose.ui.unit.d dVar, kotlin.coroutines.d dVar2) {
            super(2, dVar2);
            this.b = h1Var;
            this.f34260c = h1Var2;
            this.f34261d = h1Var3;
            this.f34262e = jVar;
            this.f34263f = h1Var4;
            this.f34264g = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f34260c, this.f34261d, this.f34262e, this.f34263f, this.f34264g, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((Unit) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:66:0x00fd  */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x012a, code lost:
        
            if (r12.j(r1, r6, r11) == r0) goto L75;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            int i2;
            Integer numValueOf;
            float f2;
            in.swiggy.android.widget.dish.compose.kit.j0 j0Var;
            kotlinx.coroutines.flow.p0 p0Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.f34259a;
            zb zbVar = null;
            zbVar = null;
            zbVar = null;
            if (i3 == 0) {
                kotlin.l.b(obj);
                if (!((Boolean) this.b.getValue()).booleanValue()) {
                    return Unit.f87273a;
                }
                this.f34259a = 1;
                if (kotlinx.coroutines.n.l(500L, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                kotlin.l.b(obj);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
            List list = (List) this.f34260c.getValue();
            ba baVar = (ba) this.f34261d.getValue();
            list.getClass();
            Iterator it = list.iterator();
            int i4 = 0;
            while (true) {
                i2 = -1;
                if (!it.hasNext()) {
                    i4 = -1;
                    break;
                }
                if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) it.next()).f69889a.getValue()).i(), "MenuFilterBadgeUiItem")) {
                    break;
                }
                i4++;
            }
            if (i4 >= 0) {
                if (baVar == null) {
                    numValueOf = null;
                } else {
                    Iterator it2 = list.iterator();
                    int i5 = 0;
                    while (it2.hasNext()) {
                        if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) it2.next()).f69889a.getValue()).i(), "MenuFreebieUiItem")) {
                            i2 = i5;
                            break;
                        }
                        i5++;
                    }
                    numValueOf = Integer.valueOf(i2 >= 0 ? i2 + 1 : i4 + 1);
                }
                if (numValueOf != null && i4 >= numValueOf.intValue()) {
                    i4++;
                }
                int i6 = i4 + 1;
                int size = list.size() + (numValueOf == null ? 0 : 1);
                if (i6 >= 0 && i6 < size) {
                    Integer numX = kc.x(i6, numValueOf);
                    if (numX == null) {
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    } else {
                        in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) CollectionsKt.W(numX.intValue(), list);
                        in.swiggy.android.widget.compose.kit.c2 c2Var = (h0Var == null || (p0Var = h0Var.f69889a) == null) ? null : (in.swiggy.android.widget.compose.kit.c2) p0Var.getValue();
                        in.swiggy.android.widget.dish.compose.kit.k0 k0Var = c2Var instanceof in.swiggy.android.widget.dish.compose.kit.k0 ? (in.swiggy.android.widget.dish.compose.kit.k0) c2Var : null;
                        if (k0Var == null || (j0Var = k0Var.f70920f) == null) {
                            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        } else {
                            f2 = j0Var.A;
                        }
                    }
                    zbVar = new zb(f2, i6);
                }
            }
            if (zbVar != null) {
                androidx.compose.foundation.lazy.grid.y yVar = this.f34262e.b;
                int i7 = zbVar.f36004a;
                int iIntValue = ((Number) this.f34263f.getValue()).intValue() - this.f34264g.S(zbVar.b);
                int i8 = iIntValue >= 0 ? iIntValue : 0;
                this.f34259a = 2;
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeScreenKt$MenuComposeScreen$7$2$1(pb pbVar, androidx.compose.runtime.h1 h1Var, androidx.compose.runtime.h1 h1Var2, androidx.compose.runtime.h1 h1Var3, in.swiggy.android.widget.list.paging.j jVar, androidx.compose.runtime.h1 h1Var4, androidx.compose.ui.unit.d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = pbVar;
        this.f34253c = h1Var;
        this.f34254d = h1Var2;
        this.f34255e = h1Var3;
        this.f34256f = jVar;
        this.f34257g = h1Var4;
        this.f34258h = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuComposeScreenKt$MenuComposeScreen$7$2$1(this.b, this.f34253c, this.f34254d, this.f34255e, this.f34256f, this.f34257g, this.f34258h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeScreenKt$MenuComposeScreen$7$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34252a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.flow.d0 d0Var = this.b.F2;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f34253c, this.f34254d, this.f34255e, this.f34256f, this.f34257g, this.f34258h, null);
            this.f34252a = 1;
            if (kotlinx.coroutines.flow.i.h(d0Var, anonymousClass1, this) == coroutineSingletons) {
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
