package in.swiggy.android.widget.grid.open.item.v4.compose;

import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.grid.open.item.v4.compose.OpenItemV4CardKt$OpenItemV4FavouriteButton$3$1", f = "OpenItemV4Card.kt", l = {869, 870}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OpenItemV4CardKt$OpenItemV4FavouriteButton$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f72405a;
    public com.airbnb.lottie.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f72406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.f f72407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g1 f72408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f72409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.l f72410g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.l f72411h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h1 f72412i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ h1 f72413j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ h1 f72414k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenItemV4CardKt$OpenItemV4FavouriteButton$3$1(com.airbnb.lottie.compose.f fVar, g1 g1Var, h1 h1Var, com.airbnb.lottie.compose.l lVar, com.airbnb.lottie.compose.l lVar2, h1 h1Var2, h1 h1Var3, h1 h1Var4, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f72407d = fVar;
        this.f72408e = g1Var;
        this.f72409f = h1Var;
        this.f72410g = lVar;
        this.f72411h = lVar2;
        this.f72412i = h1Var2;
        this.f72413j = h1Var3;
        this.f72414k = h1Var4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new OpenItemV4CardKt$OpenItemV4FavouriteButton$3$1(this.f72407d, this.f72408e, this.f72409f, this.f72410g, this.f72411h, this.f72412i, this.f72413j, this.f72414k, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OpenItemV4CardKt$OpenItemV4FavouriteButton$3$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        com.airbnb.lottie.j jVar;
        boolean z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f72406c;
        h1 h1Var = this.f72412i;
        h1 h1Var2 = this.f72409f;
        if (i2 != 0) {
            if (i2 == 1) {
                zBooleanValue = this.f72405a;
                jVar = this.b;
                kotlin.l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = this.f72405a;
                kotlin.l.b(obj);
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            float f2 = y.f72822c;
            this.f72413j.setValue(boolValueOf);
            h1Var2.setValue(null);
            h1Var.setValue(Boolean.FALSE);
            ((Function0) this.f72414k.getValue()).invoke();
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        float f3 = y.f72822c;
        if (((s2) this.f72408e).i() == 0) {
            return Unit.f87273a;
        }
        Boolean bool = (Boolean) h1Var2.getValue();
        if (bool == null) {
            return Unit.f87273a;
        }
        zBooleanValue = bool.booleanValue();
        com.airbnb.lottie.j value = zBooleanValue ? this.f72410g.getValue() : this.f72411h.getValue();
        if (value == null) {
            h1Var2.setValue(null);
            h1Var.setValue(Boolean.FALSE);
            return Unit.f87273a;
        }
        this.b = value;
        this.f72405a = zBooleanValue;
        this.f72406c = 1;
        if (com.airbnb.lottie.compose.c.h(this.f72407d, value, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this, 12) != coroutineSingletons) {
            jVar = value;
        }
        return coroutineSingletons;
        boolean z2 = zBooleanValue;
        this.b = null;
        this.f72405a = z2;
        this.f72406c = 2;
        if (com.airbnb.lottie.compose.c.d(this.f72407d, jVar, 0, false, 1.5f, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, this, 2030) != coroutineSingletons) {
            z = z2;
            Boolean boolValueOf2 = Boolean.valueOf(z);
            float f4 = y.f72822c;
            this.f72413j.setValue(boolValueOf2);
            h1Var2.setValue(null);
            h1Var.setValue(Boolean.FALSE);
            ((Function0) this.f72414k.getValue()).invoke();
            return Unit.f87273a;
        }
        return coroutineSingletons;
    }
}
