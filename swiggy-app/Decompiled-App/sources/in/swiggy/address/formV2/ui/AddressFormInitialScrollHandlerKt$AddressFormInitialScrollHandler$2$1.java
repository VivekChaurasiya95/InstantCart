package in.swiggy.address.formV2.ui;

import androidx.compose.animation.core.w1;
import androidx.compose.foundation.l2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.w2;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.addresskit.models.AddressFormFocusField;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.ui.AddressFormInitialScrollHandlerKt$AddressFormInitialScrollHandler$2$1", f = "AddressFormInitialScrollHandler.kt", l = {155, 156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AddressFormInitialScrollHandlerKt$AddressFormInitialScrollHandler$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AddressFormFocusField f28131a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddressFormFocusField f28133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f28134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l2 f28135f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressFormInitialScrollHandlerKt$AddressFormInitialScrollHandler$2$1(AddressFormFocusField addressFormFocusField, l lVar, l2 l2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f28133d = addressFormFocusField;
        this.f28134e = lVar;
        this.f28135f = l2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AddressFormInitialScrollHandlerKt$AddressFormInitialScrollHandler$2$1(this.f28133d, this.f28134e, this.f28135f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddressFormInitialScrollHandlerKt$AddressFormInitialScrollHandler$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x011a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AddressFormFocusField addressFormFocusField;
        boolean zBooleanValue;
        int i2;
        AddressFormFocusField addressFormFocusField2;
        h1 h1Var;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f28132c;
        l lVar = this.f28134e;
        if (i3 != 0) {
            if (i3 == 1) {
                i2 = this.b;
                AddressFormFocusField addressFormFocusField3 = this.f28131a;
                kotlin.l.b(obj);
                addressFormFocusField = addressFormFocusField3;
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                addressFormFocusField2 = this.f28131a;
                kotlin.l.b(obj);
            }
            lVar.getClass();
            h1Var = lVar.f28265i;
            addressFormFocusField2.getClass();
            if (((AddressFormFocusField) ((w2) h1Var).getValue()) == addressFormFocusField2) {
                ((w2) h1Var).setValue(null);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        addressFormFocusField = this.f28133d;
        if (addressFormFocusField == null) {
            return Unit.f87273a;
        }
        lVar.getClass();
        int[] iArr = k.f28257a;
        int i4 = iArr[addressFormFocusField.ordinal()];
        if (i4 == 1) {
            zBooleanValue = ((Boolean) ((w2) lVar.f28261e).getValue()).booleanValue();
        } else if (i4 == 2 || i4 == 3) {
            zBooleanValue = ((Boolean) ((w2) lVar.f28262f).getValue()).booleanValue();
        } else if (i4 == 4) {
            zBooleanValue = ((Boolean) ((w2) lVar.f28263g).getValue()).booleanValue();
        } else {
            if (i4 != 5) {
                androidx.work.impl.model.p.j();
                return null;
            }
            zBooleanValue = ((Boolean) ((w2) lVar.f28264h).getValue()).booleanValue();
        }
        if (!zBooleanValue) {
            return Unit.f87273a;
        }
        int i5 = iArr[addressFormFocusField.ordinal()];
        if (i5 == 1) {
            i2 = ((s2) lVar.f28258a).i();
        } else if (i5 == 2 || i5 == 3) {
            i2 = ((s2) lVar.b).i();
        } else if (i5 == 4) {
            i2 = ((s2) lVar.f28259c).i();
        } else {
            if (i5 != 5) {
                androidx.work.impl.model.p.j();
                return null;
            }
            i2 = ((s2) lVar.f28260d).i();
        }
        this.f28131a = addressFormFocusField;
        this.b = i2;
        this.f28132c = 1;
        if (kotlinx.coroutines.n.l(300L, this) != obj2) {
        }
        return obj2;
        l2 l2Var = this.f28135f;
        w1 w1VarI = androidx.compose.animation.core.c.i(kotlin.ranges.r.d(Math.abs(i2 - l2Var.g()) / 3, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 900), 0, androidx.compose.animation.core.a0.f2462a, 2);
        this.f28131a = addressFormFocusField;
        this.b = i2;
        this.f28132c = 2;
        Object objD = androidx.compose.foundation.gestures.d0.d(l2Var, i2 - l2Var.g(), w1VarI, this);
        if (objD != obj2) {
            objD = Unit.f87273a;
        }
        if (objD != obj2) {
            addressFormFocusField2 = addressFormFocusField;
            lVar.getClass();
            h1Var = lVar.f28265i;
            addressFormFocusField2.getClass();
            if (((AddressFormFocusField) ((w2) h1Var).getValue()) == addressFormFocusField2) {
                ((w2) h1Var).setValue(null);
            }
            return Unit.f87273a;
        }
        return obj2;
    }
}
