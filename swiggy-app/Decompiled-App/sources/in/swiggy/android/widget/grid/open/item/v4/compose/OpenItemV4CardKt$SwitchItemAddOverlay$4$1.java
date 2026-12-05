package in.swiggy.android.widget.grid.open.item.v4.compose;

import androidx.compose.animation.core.w1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.u2;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.grid.open.item.v4.compose.OpenItemV4CardKt$SwitchItemAddOverlay$4$1", f = "OpenItemV4Card.kt", l = {1023, 1024, 1025, 1026}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OpenItemV4CardKt$SwitchItemAddOverlay$4$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.airbnb.lottie.j f72422a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f72423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f72424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f72425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.f f72426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h1 f72427g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u2 f72428h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h1 f72429i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ h1 f72430j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenItemV4CardKt$SwitchItemAddOverlay$4$1(long j2, androidx.compose.animation.core.b bVar, com.airbnb.lottie.compose.f fVar, h1 h1Var, u2 u2Var, h1 h1Var2, h1 h1Var3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f72424d = j2;
        this.f72425e = bVar;
        this.f72426f = fVar;
        this.f72427g = h1Var;
        this.f72428h = u2Var;
        this.f72429i = h1Var2;
        this.f72430j = h1Var3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new OpenItemV4CardKt$SwitchItemAddOverlay$4$1(this.f72424d, this.f72425e, this.f72426f, this.f72427g, this.f72428h, this.f72429i, this.f72430j, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OpenItemV4CardKt$SwitchItemAddOverlay$4$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:69:0x0122  */
    /* JADX WARN: Code duplicated, block: B:75:0x0133  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Boolean bool;
        com.airbnb.lottie.j jVar;
        int i2;
        int i3;
        int i4;
        com.airbnb.lottie.compose.f fVar;
        int i5;
        androidx.compose.animation.core.b bVar;
        Float f2;
        w1 w1VarI;
        OpenItemV4CardKt$SwitchItemAddOverlay$4$1 openItemV4CardKt$SwitchItemAddOverlay$4$1 = this;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i6 = openItemV4CardKt$SwitchItemAddOverlay$4$1.f72423c;
        h1 h1Var = openItemV4CardKt$SwitchItemAddOverlay$4$1.f72429i;
        h1 h1Var2 = openItemV4CardKt$SwitchItemAddOverlay$4$1.f72430j;
        int i7 = 1;
        try {
            if (i6 == 0) {
                kotlin.l.b(obj);
                float f3 = y.f72822c;
                jVar = (com.airbnb.lottie.j) openItemV4CardKt$SwitchItemAddOverlay$4$1.f72427g.getValue();
                if (jVar == null) {
                    return Unit.f87273a;
                }
                long j2 = openItemV4CardKt$SwitchItemAddOverlay$4$1.f72424d;
                if (j2 != 0) {
                    u2 u2Var = openItemV4CardKt$SwitchItemAddOverlay$4$1.f72428h;
                    if (u2Var.i() != j2) {
                        try {
                            u2Var.j(j2);
                            Boolean bool2 = Boolean.TRUE;
                            h1Var.setValue(bool2);
                            ((Function1) h1Var2.getValue()).invoke(bool2);
                            androidx.compose.animation.core.b bVar2 = openItemV4CardKt$SwitchItemAddOverlay$4$1.f72425e;
                            Float f4 = new Float(1.0f);
                            openItemV4CardKt$SwitchItemAddOverlay$4$1.f72422a = jVar;
                            openItemV4CardKt$SwitchItemAddOverlay$4$1.b = 1;
                            openItemV4CardKt$SwitchItemAddOverlay$4$1.f72423c = 1;
                            if (bVar2.f(f4, openItemV4CardKt$SwitchItemAddOverlay$4$1) == coroutineSingletons) {
                            }
                            return coroutineSingletons;
                        } catch (CancellationException e2) {
                            e = e2;
                            i2 = 0;
                            i7 = i2;
                            if (i7 != 0) {
                                float f5 = y.f72822c;
                                ((Function1) h1Var2.getValue()).invoke(Boolean.FALSE);
                            }
                            throw e;
                        } catch (Exception unused) {
                            i2 = 0;
                            i7 = i2;
                            float f6 = y.f72822c;
                            bool = Boolean.FALSE;
                            h1Var.setValue(bool);
                            if (i7 != 0) {
                                ((Function1) h1Var2.getValue()).invoke(bool);
                            }
                            return Unit.f87273a;
                        }
                    }
                }
                return Unit.f87273a;
            }
            if (i6 == 1) {
                i7 = openItemV4CardKt$SwitchItemAddOverlay$4$1.b;
                jVar = openItemV4CardKt$SwitchItemAddOverlay$4$1.f72422a;
                kotlin.l.b(obj);
            } else if (i6 == 2) {
                i7 = openItemV4CardKt$SwitchItemAddOverlay$4$1.b;
                jVar = openItemV4CardKt$SwitchItemAddOverlay$4$1.f72422a;
                kotlin.l.b(obj);
                i3 = i7;
                try {
                    fVar = openItemV4CardKt$SwitchItemAddOverlay$4$1.f72426f;
                    openItemV4CardKt$SwitchItemAddOverlay$4$1.f72422a = null;
                    openItemV4CardKt$SwitchItemAddOverlay$4$1.b = i3;
                    openItemV4CardKt$SwitchItemAddOverlay$4$1.f72423c = 3;
                    i2 = 0;
                    i4 = i3;
                    try {
                        openItemV4CardKt$SwitchItemAddOverlay$4$1 = this;
                        if (com.airbnb.lottie.compose.c.d(fVar, jVar, 1, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, this, 2042) != coroutineSingletons) {
                            i5 = i4;
                            bVar = openItemV4CardKt$SwitchItemAddOverlay$4$1.f72425e;
                            f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            w1VarI = androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, i2, null, 6);
                            openItemV4CardKt$SwitchItemAddOverlay$4$1.f72422a = null;
                            openItemV4CardKt$SwitchItemAddOverlay$4$1.b = i5;
                            openItemV4CardKt$SwitchItemAddOverlay$4$1.f72423c = 4;
                            if (androidx.compose.animation.core.b.c(bVar, f2, w1VarI, null, null, openItemV4CardKt$SwitchItemAddOverlay$4$1, 12) != coroutineSingletons) {
                                i7 = i5;
                            }
                        }
                        return coroutineSingletons;
                    } catch (CancellationException e3) {
                        e = e3;
                        i7 = i4;
                        if (i7 != 0) {
                            float f7 = y.f72822c;
                            ((Function1) h1Var2.getValue()).invoke(Boolean.FALSE);
                        }
                        throw e;
                    } catch (Exception unused2) {
                        i7 = i4;
                        float f8 = y.f72822c;
                        bool = Boolean.FALSE;
                        h1Var.setValue(bool);
                        if (i7 != 0) {
                            ((Function1) h1Var2.getValue()).invoke(bool);
                        }
                        return Unit.f87273a;
                    }
                } catch (CancellationException e4) {
                    e = e4;
                    i4 = i3;
                } catch (Exception unused3) {
                    i4 = i3;
                }
            } else if (i6 == 3) {
                int i8 = openItemV4CardKt$SwitchItemAddOverlay$4$1.b;
                kotlin.l.b(obj);
                i5 = i8;
                i2 = 0;
                try {
                    bVar = openItemV4CardKt$SwitchItemAddOverlay$4$1.f72425e;
                    f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    w1VarI = androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, i2, null, 6);
                    openItemV4CardKt$SwitchItemAddOverlay$4$1.f72422a = null;
                    openItemV4CardKt$SwitchItemAddOverlay$4$1.b = i5;
                    openItemV4CardKt$SwitchItemAddOverlay$4$1.f72423c = 4;
                    if (androidx.compose.animation.core.b.c(bVar, f2, w1VarI, null, null, openItemV4CardKt$SwitchItemAddOverlay$4$1, 12) != coroutineSingletons) {
                        i7 = i5;
                    }
                    return coroutineSingletons;
                } catch (CancellationException e5) {
                    e = e5;
                    i7 = i5;
                    if (i7 != 0) {
                        float f9 = y.f72822c;
                        ((Function1) h1Var2.getValue()).invoke(Boolean.FALSE);
                    }
                    throw e;
                } catch (Exception unused4) {
                    i7 = i5;
                    float f10 = y.f72822c;
                    bool = Boolean.FALSE;
                    h1Var.setValue(bool);
                    if (i7 != 0) {
                        ((Function1) h1Var2.getValue()).invoke(bool);
                    }
                }
            } else {
                if (i6 != 4) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i7 = openItemV4CardKt$SwitchItemAddOverlay$4$1.b;
                kotlin.l.b(obj);
                i2 = 0;
            }
            float f11 = y.f72822c;
            Boolean bool3 = Boolean.FALSE;
            h1Var.setValue(bool3);
            try {
                ((Function1) h1Var2.getValue()).invoke(bool3);
            } catch (CancellationException e6) {
                e = e6;
                i7 = i2;
                if (i7 != 0) {
                    float f12 = y.f72822c;
                    ((Function1) h1Var2.getValue()).invoke(Boolean.FALSE);
                }
                throw e;
            } catch (Exception unused5) {
                i7 = i2;
                float f13 = y.f72822c;
                bool = Boolean.FALSE;
                h1Var.setValue(bool);
                if (i7 != 0) {
                    ((Function1) h1Var2.getValue()).invoke(bool);
                }
            }
            return Unit.f87273a;
            com.airbnb.lottie.compose.f fVar2 = openItemV4CardKt$SwitchItemAddOverlay$4$1.f72426f;
            openItemV4CardKt$SwitchItemAddOverlay$4$1.f72422a = jVar;
            openItemV4CardKt$SwitchItemAddOverlay$4$1.b = i7;
            openItemV4CardKt$SwitchItemAddOverlay$4$1.f72423c = 2;
            if (com.airbnb.lottie.compose.c.h(fVar2, jVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, openItemV4CardKt$SwitchItemAddOverlay$4$1, 12) != coroutineSingletons) {
                i3 = i7;
                fVar = openItemV4CardKt$SwitchItemAddOverlay$4$1.f72426f;
                openItemV4CardKt$SwitchItemAddOverlay$4$1.f72422a = null;
                openItemV4CardKt$SwitchItemAddOverlay$4$1.b = i3;
                openItemV4CardKt$SwitchItemAddOverlay$4$1.f72423c = 3;
                i2 = 0;
                i4 = i3;
                openItemV4CardKt$SwitchItemAddOverlay$4$1 = this;
                if (com.airbnb.lottie.compose.c.d(fVar, jVar, 1, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, this, 2042) != coroutineSingletons) {
                    i5 = i4;
                    bVar = openItemV4CardKt$SwitchItemAddOverlay$4$1.f72425e;
                    f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    w1VarI = androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, i2, null, 6);
                    openItemV4CardKt$SwitchItemAddOverlay$4$1.f72422a = null;
                    openItemV4CardKt$SwitchItemAddOverlay$4$1.b = i5;
                    openItemV4CardKt$SwitchItemAddOverlay$4$1.f72423c = 4;
                    if (androidx.compose.animation.core.b.c(bVar, f2, w1VarI, null, null, openItemV4CardKt$SwitchItemAddOverlay$4$1, 12) != coroutineSingletons) {
                        i7 = i5;
                        float f14 = y.f72822c;
                        Boolean bool4 = Boolean.FALSE;
                        h1Var.setValue(bool4);
                        ((Function1) h1Var2.getValue()).invoke(bool4);
                        return Unit.f87273a;
                    }
                }
            }
            return coroutineSingletons;
        } catch (CancellationException e7) {
            e = e7;
        } catch (Exception unused6) {
        }
    }
}
