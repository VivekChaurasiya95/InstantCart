package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.w2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.CombinedContext;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h2 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4735a;

    public /* synthetic */ h2(int i2) {
        this.f4735a = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CombinedContext combinedContext;
        switch (this.f4735a) {
            case 0:
                i2 i2Var = (i2) obj2;
                return kotlin.collections.a0.j(Float.valueOf(i2Var.f4769a.i()), Boolean.valueOf(((Orientation) ((w2) i2Var.f4773f).getValue()) == Orientation.Vertical));
            case 1:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (!i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 2:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (!i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 3:
                return obj2;
            case 4:
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                androidx.compose.ui.text.input.y yVar = (androidx.compose.ui.text.input.y) obj2;
                return kotlin.collections.a0.e(androidx.compose.ui.text.q0.a(yVar.f8540a, androidx.compose.ui.text.q0.f8614a, lVar), androidx.compose.ui.text.q0.a(new androidx.compose.ui.text.a1(yVar.b), androidx.compose.ui.text.q0.p, lVar));
            case 5:
                return Boolean.valueOf(Intrinsics.e(((in.swiggy.koordinates.compass.core.dataModels.j) obj).f84864a, ((in.swiggy.koordinates.compass.core.dataModels.j) obj2).f84864a));
            case 6:
                CoroutineContext coroutineContext = (CoroutineContext) obj;
                CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                coroutineContext.getClass();
                element.getClass();
                CoroutineContext coroutineContextMinusKey = coroutineContext.minusKey(element.getKey());
                EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f87364a;
                if (coroutineContextMinusKey == emptyCoroutineContext) {
                    return element;
                }
                kotlin.coroutines.e eVar = kotlin.coroutines.f.i1;
                kotlin.coroutines.f fVar = (kotlin.coroutines.f) coroutineContextMinusKey.get(eVar);
                if (fVar == null) {
                    combinedContext = new CombinedContext(element, coroutineContextMinusKey);
                } else {
                    CoroutineContext coroutineContextMinusKey2 = coroutineContextMinusKey.minusKey(eVar);
                    if (coroutineContextMinusKey2 == emptyCoroutineContext) {
                        return new CombinedContext(fVar, element);
                    }
                    combinedContext = new CombinedContext(fVar, new CombinedContext(element, coroutineContextMinusKey2));
                }
                return combinedContext;
            case 7:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 8:
                return ((CoroutineContext) obj).plus((CoroutineContext.Element) obj2);
            case 9:
                return ((CoroutineContext) obj).plus((CoroutineContext.Element) obj2);
            case 10:
                return Boolean.valueOf(Intrinsics.e(obj, obj2));
            case 11:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 12:
                CoroutineContext.Element element2 = (CoroutineContext.Element) obj2;
                if (!(element2 instanceof kotlinx.coroutines.x1)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue3 = num != null ? num.intValue() : 1;
                return iIntValue3 == 0 ? element2 : Integer.valueOf(iIntValue3 + 1);
            case 13:
                kotlinx.coroutines.x1 x1Var = (kotlinx.coroutines.x1) obj;
                CoroutineContext.Element element3 = (CoroutineContext.Element) obj2;
                if (x1Var != null) {
                    return x1Var;
                }
                if (element3 instanceof kotlinx.coroutines.x1) {
                    return (kotlinx.coroutines.x1) element3;
                }
                return null;
            case 14:
                kotlinx.coroutines.internal.y yVar2 = (kotlinx.coroutines.internal.y) obj;
                CoroutineContext.Element element4 = (CoroutineContext.Element) obj2;
                if (element4 instanceof kotlinx.coroutines.x1) {
                    kotlinx.coroutines.x1 x1Var2 = (kotlinx.coroutines.x1) element4;
                    CoroutineContext coroutineContext2 = yVar2.f88143a;
                    yVar2.a(x1Var2, x1Var2.S());
                }
                return yVar2;
            case 15:
                kotlin.reflect.c cVar = (kotlin.reflect.c) obj;
                List list = (List) obj2;
                cVar.getClass();
                list.getClass();
                ArrayList arrayListI = okio.b0.i(kotlinx.serialization.modules.f.f88713a, list, true);
                arrayListI.getClass();
                return okio.b0.e(cVar, arrayListI, new kotlinx.serialization.i(list, 0));
            default:
                kotlin.reflect.c cVar2 = (kotlin.reflect.c) obj;
                List list2 = (List) obj2;
                cVar2.getClass();
                list2.getClass();
                ArrayList arrayListI2 = okio.b0.i(kotlinx.serialization.modules.f.f88713a, list2, true);
                arrayListI2.getClass();
                KSerializer kSerializerE = okio.b0.e(cVar2, arrayListI2, new androidx.compose.foundation.pager.b(list2, 8));
                if (kSerializerE != null) {
                    return com.facebook.appevents.j.x(kSerializerE);
                }
                return null;
        }
    }
}
