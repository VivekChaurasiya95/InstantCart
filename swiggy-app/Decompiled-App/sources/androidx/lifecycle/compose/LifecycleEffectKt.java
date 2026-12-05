package androidx.lifecycle.compose;

import androidx.compose.foundation.i;
import androidx.compose.foundation.lazy.layout.y0;
import androidx.compose.runtime.c0;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.core.view.n;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.payu.threeDS2.constants.LoggingConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a7\u0010\u000f\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aA\u0010\u000f\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0012\u001aK\u0010\u000f\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0014\u001aE\u0010\u000f\u001a\u00020\u00052\u0016\u0010\u0016\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\t0\u0015\"\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0017\u001a-\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0018\u001a3\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a7\u0010\u001e\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u000bH\u0007¢\u0006\u0004\b\u001e\u0010\u0010\u001aA\u0010\u001e\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u000bH\u0007¢\u0006\u0004\b\u001e\u0010\u0012\u001aK\u0010\u001e\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u000bH\u0007¢\u0006\u0004\b\u001e\u0010\u0014\u001aE\u0010\u001e\u001a\u00020\u00052\u0016\u0010\u0016\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\t0\u0015\"\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u000bH\u0007¢\u0006\u0004\b\u001e\u0010\u0017\u001a-\u0010\u001e\u001a\u00020\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u000bH\u0007¢\u0006\u0004\b\u001e\u0010\u0018\u001a3\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u001c2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u000bH\u0003¢\u0006\u0004\b\u001f\u0010 \"\u0014\u0010\"\u001a\u00020!8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#\"\u0014\u0010$\u001a\u00020!8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010#¨\u0006&²\u0006\u0012\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/lifecycle/Lifecycle$Event;", LoggingConstants.THREE_DS_EVENT, "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function0;", "", "onEvent", "LifecycleEventEffect", "(Landroidx/lifecycle/Lifecycle$Event;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/m;II)V", "", "key1", "Lkotlin/Function1;", "Landroidx/lifecycle/compose/LifecycleStartStopEffectScope;", "Landroidx/lifecycle/compose/LifecycleStopOrDisposeEffectResult;", "effects", "LifecycleStartEffect", "(Ljava/lang/Object;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/m;II)V", "key2", "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/m;II)V", "key3", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/m;II)V", "", UserMetadata.KEYDATA_FILENAME, "([Ljava/lang/Object;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/m;II)V", "(Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/m;II)V", AuthorizationResponseParser.SCOPE, "LifecycleStartEffectImpl", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/compose/LifecycleStartStopEffectScope;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/m;I)V", "Landroidx/lifecycle/compose/LifecycleResumePauseEffectScope;", "Landroidx/lifecycle/compose/LifecyclePauseOrDisposeEffectResult;", "LifecycleResumeEffect", "LifecycleResumeEffectImpl", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/compose/LifecycleResumePauseEffectScope;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/m;I)V", "", "LifecycleStartEffectNoParamError", "Ljava/lang/String;", "LifecycleResumeEffectNoParamError", "currentOnEvent", "lifecycle-runtime-compose"}, k = 2, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LifecycleEffectKt {

    @NotNull
    private static final String LifecycleResumeEffectNoParamError = "LifecycleResumeEffect must provide one or more 'key' parameters that define the identity of the LifecycleResumeEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.";

    @NotNull
    private static final String LifecycleStartEffectNoParamError = "LifecycleStartEffect must provide one or more 'key' parameters that define the identity of the LifecycleStartEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.";

    @Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void LifecycleEventEffect(@NotNull Lifecycle.Event event, LifecycleOwner lifecycleOwner, @NotNull Function0<Unit> function0, m mVar, int i2, int i3) {
        int i4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-709389590);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.e(event.ordinal()) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ((i3 & 2) == 0 && i0Var.i(lifecycleOwner)) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var.i(function0) ? 256 : 128;
        }
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                }
            } else if ((i3 & 2) != 0) {
                lifecycleOwner = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                i4 &= -113;
            }
            i0Var.t();
            if (event == Lifecycle.Event.ON_DESTROY) {
                com.google.gson.internal.c.t("LifecycleEventEffect cannot be used to listen for Lifecycle.Event.ON_DESTROY, since Compose disposes of the composition before ON_DESTROY observers are invoked.");
                return;
            }
            h1 h1VarW = t.w(function0, i0Var);
            boolean zG = i0Var.g(h1VarW) | ((i4 & 14) == 4) | i0Var.i(lifecycleOwner);
            Object objU = i0Var.U();
            if (zG || objU == l.f6605a) {
                objU = new i(10, lifecycleOwner, event, h1VarW);
                i0Var.t0(objU);
            }
            j.e(lifecycleOwner, (Function1) objU, i0Var);
        } else {
            i0Var.c0();
        }
        LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new y0(event, lifecycleOwner2, function0, i2, i3, 2);
        }
    }

    private static final Function0<Unit> LifecycleEventEffect$lambda$0(y2 y2Var) {
        return (Function0) y2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 LifecycleEventEffect$lambda$1$0(final LifecycleOwner lifecycleOwner, final Lifecycle.Event event, final y2 y2Var, d0 d0Var) {
        final LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: androidx.lifecycle.compose.b
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event2) {
                LifecycleEffectKt.LifecycleEventEffect$lambda$1$0$0(event, y2Var, lifecycleOwner2, event2);
            }
        };
        lifecycleOwner.getLifecycle().addObserver(lifecycleEventObserver);
        return new c0() { // from class: androidx.lifecycle.compose.LifecycleEffectKt$LifecycleEventEffect$lambda$1$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.c0
            public void dispose() {
                lifecycleOwner.getLifecycle().removeObserver(lifecycleEventObserver);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LifecycleEventEffect$lambda$1$0$0(Lifecycle.Event event, y2 y2Var, LifecycleOwner lifecycleOwner, Lifecycle.Event event2) {
        if (event2 == event) {
            LifecycleEventEffect$lambda$0(y2Var).invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LifecycleEventEffect$lambda$2(Lifecycle.Event event, LifecycleOwner lifecycleOwner, Function0 function0, int i2, int i3, m mVar, int i4) {
        LifecycleEventEffect(event, lifecycleOwner, function0, mVar, j.t(i2 | 1), i3);
        return Unit.f87273a;
    }

    public static final void LifecycleResumeEffect(@NotNull Object[] objArr, LifecycleOwner lifecycleOwner, @NotNull Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult> function1, m mVar, int i2, int i3) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-781756895);
        int i4 = (i2 & 48) == 0 ? (((i3 & 2) == 0 && i0Var.i(lifecycleOwner)) ? 32 : 16) | i2 : i2;
        if ((i2 & 384) == 0) {
            i4 |= i0Var.i(function1) ? 256 : 128;
        }
        i0Var.g0(350901714, Integer.valueOf(objArr.length));
        int i5 = i4 | (i0Var.e(objArr.length) ? 4 : 0);
        for (Object obj : objArr) {
            i5 |= i0Var.i(obj) ? 4 : 0;
        }
        i0Var.s(false);
        if ((i5 & 14) == 0) {
            i5 |= 2;
        }
        if (i0Var.Z(i5 & 1, (i5 & 147) != 146)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
                if ((i3 & 2) != 0) {
                    i5 &= -113;
                }
            } else if ((i3 & 2) != 0) {
                lifecycleOwner = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                i5 &= -113;
            }
            i0Var.t();
            com.airbnb.lottie.animation.content.c cVar = new com.airbnb.lottie.animation.content.c(2);
            ArrayList arrayList = cVar.b;
            cVar.d(objArr);
            cVar.b(lifecycleOwner);
            boolean zG = false;
            for (Object obj2 : arrayList.toArray(new Object[arrayList.size()])) {
                zG |= i0Var.g(obj2);
            }
            Object objU = i0Var.U();
            if (zG || objU == l.f6605a) {
                objU = new LifecycleResumePauseEffectScope(lifecycleOwner.getLifecycle());
                i0Var.t0(objU);
            }
            LifecycleResumeEffectImpl(lifecycleOwner, (LifecycleResumePauseEffectScope) objU, function1, i0Var, (i5 & 896) | ((i5 >> 3) & 14));
        } else {
            i0Var.c0();
        }
        LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d(objArr, lifecycleOwner2, function1, i2, i3, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LifecycleResumeEffect$lambda$1(Object obj, LifecycleOwner lifecycleOwner, Function1 function1, int i2, int i3, m mVar, int i4) {
        LifecycleResumeEffect(obj, lifecycleOwner, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) function1, mVar, j.t(i2 | 1), i3);
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LifecycleResumeEffect$lambda$3(Object obj, Object obj2, LifecycleOwner lifecycleOwner, Function1 function1, int i2, int i3, m mVar, int i4) {
        LifecycleResumeEffect(obj, obj2, lifecycleOwner, function1, mVar, j.t(i2 | 1), i3);
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LifecycleResumeEffect$lambda$5(Object obj, Object obj2, Object obj3, LifecycleOwner lifecycleOwner, Function1 function1, int i2, int i3, m mVar, int i4) {
        LifecycleResumeEffect(obj, obj2, obj3, lifecycleOwner, function1, mVar, j.t(i2 | 1), i3);
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LifecycleResumeEffect$lambda$7(Object[] objArr, LifecycleOwner lifecycleOwner, Function1 function1, int i2, int i3, m mVar, int i4) {
        LifecycleResumeEffect(objArr, lifecycleOwner, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) function1, mVar, j.t(i2 | 1), i3);
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LifecycleResumeEffect$lambda$8(LifecycleOwner lifecycleOwner, Function1 function1, int i2, int i3, m mVar, int i4) {
        LifecycleResumeEffect(lifecycleOwner, function1, mVar, j.t(i2 | 1), i3);
        return Unit.f87273a;
    }

    private static final void LifecycleResumeEffectImpl(LifecycleOwner lifecycleOwner, LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope, Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult> function1, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(912823238);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(lifecycleOwner) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(lifecycleResumePauseEffectScope) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            boolean zI = i0Var.i(lifecycleResumePauseEffectScope) | ((i3 & 896) == 256) | i0Var.i(lifecycleOwner);
            Object objU = i0Var.U();
            if (zI || objU == l.f6605a) {
                objU = new i(lifecycleOwner, lifecycleResumePauseEffectScope, function1, 12);
                i0Var.t0(objU);
            }
            j.d(lifecycleOwner, lifecycleResumePauseEffectScope, (Function1) objU, i0Var);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(lifecycleOwner, lifecycleResumePauseEffectScope, function1, i2, 12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 LifecycleResumeEffectImpl$lambda$0$0(final LifecycleOwner lifecycleOwner, LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope, Function1 function1, d0 d0Var) {
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        final n nVar = new n(lifecycleResumePauseEffectScope, ref$ObjectRef, function1, 2);
        lifecycleOwner.getLifecycle().addObserver(nVar);
        return new c0() { // from class: androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffectImpl$lambda$0$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.c0
            public void dispose() {
                lifecycleOwner.getLifecycle().removeObserver(nVar);
                LifecyclePauseOrDisposeEffectResult lifecyclePauseOrDisposeEffectResult = (LifecyclePauseOrDisposeEffectResult) ref$ObjectRef.f87429a;
                if (lifecyclePauseOrDisposeEffectResult != null) {
                    lifecyclePauseOrDisposeEffectResult.runPauseOrOnDisposeEffect();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LifecycleResumeEffectImpl$lambda$0$0$0(LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope, Ref$ObjectRef ref$ObjectRef, Function1 function1, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i2 == 3) {
            ref$ObjectRef.f87429a = function1.invoke(lifecycleResumePauseEffectScope);
        } else {
            if (i2 != 4) {
                return;
            }
            LifecyclePauseOrDisposeEffectResult lifecyclePauseOrDisposeEffectResult = (LifecyclePauseOrDisposeEffectResult) ref$ObjectRef.f87429a;
            if (lifecyclePauseOrDisposeEffectResult != null) {
                lifecyclePauseOrDisposeEffectResult.runPauseOrOnDisposeEffect();
            }
            ref$ObjectRef.f87429a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LifecycleResumeEffectImpl$lambda$1(LifecycleOwner lifecycleOwner, LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope, Function1 function1, int i2, m mVar, int i3) {
        LifecycleResumeEffectImpl(lifecycleOwner, lifecycleResumePauseEffectScope, function1, mVar, j.t(i2 | 1));
        return Unit.f87273a;
    }

    public static final void LifecycleStartEffect(@NotNull Object[] objArr, LifecycleOwner lifecycleOwner, @NotNull Function1<? super LifecycleStartStopEffectScope, ? extends LifecycleStopOrDisposeEffectResult> function1, m mVar, int i2, int i3) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1510305724);
        int i4 = (i2 & 48) == 0 ? (((i3 & 2) == 0 && i0Var.i(lifecycleOwner)) ? 32 : 16) | i2 : i2;
        if ((i2 & 384) == 0) {
            i4 |= i0Var.i(function1) ? 256 : 128;
        }
        i0Var.g0(295146261, Integer.valueOf(objArr.length));
        int i5 = i4 | (i0Var.e(objArr.length) ? 4 : 0);
        for (Object obj : objArr) {
            i5 |= i0Var.i(obj) ? 4 : 0;
        }
        i0Var.s(false);
        if ((i5 & 14) == 0) {
            i5 |= 2;
        }
        if (i0Var.Z(i5 & 1, (i5 & 147) != 146)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
                if ((i3 & 2) != 0) {
                    i5 &= -113;
                }
            } else if ((i3 & 2) != 0) {
                lifecycleOwner = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                i5 &= -113;
            }
            i0Var.t();
            com.airbnb.lottie.animation.content.c cVar = new com.airbnb.lottie.animation.content.c(2);
            ArrayList arrayList = cVar.b;
            cVar.d(objArr);
            cVar.b(lifecycleOwner);
            boolean zG = false;
            for (Object obj2 : arrayList.toArray(new Object[arrayList.size()])) {
                zG |= i0Var.g(obj2);
            }
            Object objU = i0Var.U();
            if (zG || objU == l.f6605a) {
                objU = new LifecycleStartStopEffectScope(lifecycleOwner.getLifecycle());
                i0Var.t0(objU);
            }
            LifecycleStartEffectImpl(lifecycleOwner, (LifecycleStartStopEffectScope) objU, function1, i0Var, (i5 & 896) | ((i5 >> 3) & 14));
        } else {
            i0Var.c0();
        }
        LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d(objArr, lifecycleOwner2, function1, i2, i3, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LifecycleStartEffect$lambda$1(Object obj, LifecycleOwner lifecycleOwner, Function1 function1, int i2, int i3, m mVar, int i4) {
        LifecycleStartEffect(obj, lifecycleOwner, (Function1<? super LifecycleStartStopEffectScope, ? extends LifecycleStopOrDisposeEffectResult>) function1, mVar, j.t(i2 | 1), i3);
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LifecycleStartEffect$lambda$3(Object obj, Object obj2, LifecycleOwner lifecycleOwner, Function1 function1, int i2, int i3, m mVar, int i4) {
        LifecycleStartEffect(obj, obj2, lifecycleOwner, function1, mVar, j.t(i2 | 1), i3);
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LifecycleStartEffect$lambda$5(Object obj, Object obj2, Object obj3, LifecycleOwner lifecycleOwner, Function1 function1, int i2, int i3, m mVar, int i4) {
        LifecycleStartEffect(obj, obj2, obj3, lifecycleOwner, function1, mVar, j.t(i2 | 1), i3);
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LifecycleStartEffect$lambda$7(Object[] objArr, LifecycleOwner lifecycleOwner, Function1 function1, int i2, int i3, m mVar, int i4) {
        LifecycleStartEffect(objArr, lifecycleOwner, (Function1<? super LifecycleStartStopEffectScope, ? extends LifecycleStopOrDisposeEffectResult>) function1, mVar, j.t(i2 | 1), i3);
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LifecycleStartEffect$lambda$8(LifecycleOwner lifecycleOwner, Function1 function1, int i2, int i3, m mVar, int i4) {
        LifecycleStartEffect(lifecycleOwner, function1, mVar, j.t(i2 | 1), i3);
        return Unit.f87273a;
    }

    private static final void LifecycleStartEffectImpl(LifecycleOwner lifecycleOwner, LifecycleStartStopEffectScope lifecycleStartStopEffectScope, Function1<? super LifecycleStartStopEffectScope, ? extends LifecycleStopOrDisposeEffectResult> function1, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(228371534);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(lifecycleOwner) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(lifecycleStartStopEffectScope) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            boolean zI = i0Var.i(lifecycleStartStopEffectScope) | ((i3 & 896) == 256) | i0Var.i(lifecycleOwner);
            Object objU = i0Var.U();
            if (zI || objU == l.f6605a) {
                objU = new i(lifecycleOwner, lifecycleStartStopEffectScope, function1, 11);
                i0Var.t0(objU);
            }
            j.d(lifecycleOwner, lifecycleStartStopEffectScope, (Function1) objU, i0Var);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(lifecycleOwner, lifecycleStartStopEffectScope, function1, i2, 13);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 LifecycleStartEffectImpl$lambda$0$0(final LifecycleOwner lifecycleOwner, LifecycleStartStopEffectScope lifecycleStartStopEffectScope, Function1 function1, d0 d0Var) {
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        final n nVar = new n(lifecycleStartStopEffectScope, ref$ObjectRef, function1, 1);
        lifecycleOwner.getLifecycle().addObserver(nVar);
        return new c0() { // from class: androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffectImpl$lambda$0$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.c0
            public void dispose() {
                lifecycleOwner.getLifecycle().removeObserver(nVar);
                LifecycleStopOrDisposeEffectResult lifecycleStopOrDisposeEffectResult = (LifecycleStopOrDisposeEffectResult) ref$ObjectRef.f87429a;
                if (lifecycleStopOrDisposeEffectResult != null) {
                    lifecycleStopOrDisposeEffectResult.runStopOrDisposeEffect();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LifecycleStartEffectImpl$lambda$0$0$0(LifecycleStartStopEffectScope lifecycleStartStopEffectScope, Ref$ObjectRef ref$ObjectRef, Function1 function1, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i2 == 1) {
            ref$ObjectRef.f87429a = function1.invoke(lifecycleStartStopEffectScope);
        } else {
            if (i2 != 2) {
                return;
            }
            LifecycleStopOrDisposeEffectResult lifecycleStopOrDisposeEffectResult = (LifecycleStopOrDisposeEffectResult) ref$ObjectRef.f87429a;
            if (lifecycleStopOrDisposeEffectResult != null) {
                lifecycleStopOrDisposeEffectResult.runStopOrDisposeEffect();
            }
            ref$ObjectRef.f87429a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LifecycleStartEffectImpl$lambda$1(LifecycleOwner lifecycleOwner, LifecycleStartStopEffectScope lifecycleStartStopEffectScope, Function1 function1, int i2, m mVar, int i3) {
        LifecycleStartEffectImpl(lifecycleOwner, lifecycleStartStopEffectScope, function1, mVar, j.t(i2 | 1));
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00a2  */
    public static final void LifecycleResumeEffect(Object obj, Object obj2, LifecycleOwner lifecycleOwner, @NotNull Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult> function1, m mVar, int i2, int i3) {
        int i4;
        LifecycleOwner lifecycleOwner2;
        LifecycleOwner lifecycleOwner3;
        boolean zG;
        Object objU;
        i0 i0Var = (i0) mVar;
        i0Var.l0(752680142);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.i(obj) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.i(obj2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ((i3 & 4) == 0 && i0Var.i(lifecycleOwner)) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                }
            } else {
                if ((i3 & 4) != 0) {
                    lifecycleOwner3 = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                    i4 &= -897;
                }
                i0Var.t();
                zG = i0Var.g(obj) | i0Var.g(obj2) | i0Var.g(lifecycleOwner3);
                objU = i0Var.U();
                if (!zG || objU == l.f6605a) {
                    objU = new LifecycleResumePauseEffectScope(lifecycleOwner3.getLifecycle());
                    i0Var.t0(objU);
                }
                LifecycleResumeEffectImpl(lifecycleOwner3, (LifecycleResumePauseEffectScope) objU, function1, i0Var, ((i4 >> 3) & 896) | ((i4 >> 6) & 14));
                lifecycleOwner2 = lifecycleOwner3;
            }
            lifecycleOwner3 = lifecycleOwner;
            i0Var.t();
            zG = i0Var.g(obj) | i0Var.g(obj2) | i0Var.g(lifecycleOwner3);
            objU = i0Var.U();
            if (!zG) {
                objU = new LifecycleResumePauseEffectScope(lifecycleOwner3.getLifecycle());
                i0Var.t0(objU);
            } else {
                objU = new LifecycleResumePauseEffectScope(lifecycleOwner3.getLifecycle());
                i0Var.t0(objU);
            }
            LifecycleResumeEffectImpl(lifecycleOwner3, (LifecycleResumePauseEffectScope) objU, function1, i0Var, ((i4 >> 3) & 896) | ((i4 >> 6) & 14));
            lifecycleOwner2 = lifecycleOwner3;
        } else {
            i0Var.c0();
            lifecycleOwner2 = lifecycleOwner;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e(obj, obj2, lifecycleOwner2, function1, i2, i3, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00a2  */
    public static final void LifecycleStartEffect(Object obj, Object obj2, LifecycleOwner lifecycleOwner, @NotNull Function1<? super LifecycleStartStopEffectScope, ? extends LifecycleStopOrDisposeEffectResult> function1, m mVar, int i2, int i3) {
        int i4;
        LifecycleOwner lifecycleOwner2;
        LifecycleOwner lifecycleOwner3;
        boolean zG;
        Object objU;
        i0 i0Var = (i0) mVar;
        i0Var.l0(696924721);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.i(obj) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.i(obj2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ((i3 & 4) == 0 && i0Var.i(lifecycleOwner)) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                }
            } else {
                if ((i3 & 4) != 0) {
                    lifecycleOwner3 = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                    i4 &= -897;
                }
                i0Var.t();
                zG = i0Var.g(obj) | i0Var.g(obj2) | i0Var.g(lifecycleOwner3);
                objU = i0Var.U();
                if (!zG || objU == l.f6605a) {
                    objU = new LifecycleStartStopEffectScope(lifecycleOwner3.getLifecycle());
                    i0Var.t0(objU);
                }
                LifecycleStartEffectImpl(lifecycleOwner3, (LifecycleStartStopEffectScope) objU, function1, i0Var, ((i4 >> 3) & 896) | ((i4 >> 6) & 14));
                lifecycleOwner2 = lifecycleOwner3;
            }
            lifecycleOwner3 = lifecycleOwner;
            i0Var.t();
            zG = i0Var.g(obj) | i0Var.g(obj2) | i0Var.g(lifecycleOwner3);
            objU = i0Var.U();
            if (!zG) {
                objU = new LifecycleStartStopEffectScope(lifecycleOwner3.getLifecycle());
                i0Var.t0(objU);
            } else {
                objU = new LifecycleStartStopEffectScope(lifecycleOwner3.getLifecycle());
                i0Var.t0(objU);
            }
            LifecycleStartEffectImpl(lifecycleOwner3, (LifecycleStartStopEffectScope) objU, function1, i0Var, ((i4 >> 3) & 896) | ((i4 >> 6) & 14));
            lifecycleOwner2 = lifecycleOwner3;
        } else {
            i0Var.c0();
            lifecycleOwner2 = lifecycleOwner;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e(obj, obj2, lifecycleOwner2, function1, i2, i3, 0);
        }
    }

    public static final void LifecycleResumeEffect(Object obj, Object obj2, Object obj3, LifecycleOwner lifecycleOwner, @NotNull Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult> function1, m mVar, int i2, int i3) {
        int i4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-485941842);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.i(obj) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.i(obj2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var.i(obj3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= ((i3 & 8) == 0 && i0Var.i(lifecycleOwner)) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= i0Var.i(function1) ? 16384 : 8192;
        }
        if (i0Var.Z(i4 & 1, (i4 & 9363) != 9362)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                }
            } else if ((i3 & 8) != 0) {
                lifecycleOwner = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                i4 &= -7169;
            }
            i0Var.t();
            boolean zG = i0Var.g(obj) | i0Var.g(obj2) | i0Var.g(obj3) | i0Var.g(lifecycleOwner);
            Object objU = i0Var.U();
            if (zG || objU == l.f6605a) {
                objU = new LifecycleResumePauseEffectScope(lifecycleOwner.getLifecycle());
                i0Var.t0(objU);
            }
            LifecycleResumeEffectImpl(lifecycleOwner, (LifecycleResumePauseEffectScope) objU, function1, i0Var, ((i4 >> 6) & 896) | ((i4 >> 9) & 14));
        } else {
            i0Var.c0();
        }
        LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f(obj, obj2, obj3, lifecycleOwner2, function1, i2, i3, 0);
        }
    }

    public static final void LifecycleStartEffect(Object obj, Object obj2, Object obj3, LifecycleOwner lifecycleOwner, @NotNull Function1<? super LifecycleStartStopEffectScope, ? extends LifecycleStopOrDisposeEffectResult> function1, m mVar, int i2, int i3) {
        int i4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(574812561);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.i(obj) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.i(obj2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var.i(obj3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= ((i3 & 8) == 0 && i0Var.i(lifecycleOwner)) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= i0Var.i(function1) ? 16384 : 8192;
        }
        if (i0Var.Z(i4 & 1, (i4 & 9363) != 9362)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                }
            } else if ((i3 & 8) != 0) {
                lifecycleOwner = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                i4 &= -7169;
            }
            i0Var.t();
            boolean zG = i0Var.g(obj) | i0Var.g(obj2) | i0Var.g(obj3) | i0Var.g(lifecycleOwner);
            Object objU = i0Var.U();
            if (zG || objU == l.f6605a) {
                objU = new LifecycleStartStopEffectScope(lifecycleOwner.getLifecycle());
                i0Var.t0(objU);
            }
            LifecycleStartEffectImpl(lifecycleOwner, (LifecycleStartStopEffectScope) objU, function1, i0Var, ((i4 >> 6) & 896) | ((i4 >> 9) & 14));
        } else {
            i0Var.c0();
        }
        LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f(obj, obj2, obj3, lifecycleOwner2, function1, i2, i3, 1);
        }
    }

    public static final void LifecycleResumeEffect(Object obj, LifecycleOwner lifecycleOwner, @NotNull Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult> function1, m mVar, int i2, int i3) {
        int i4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1220373486);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.i(obj) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ((i3 & 2) == 0 && i0Var.i(lifecycleOwner)) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var.i(function1) ? 256 : 128;
        }
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                }
            } else if ((i3 & 2) != 0) {
                lifecycleOwner = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                i4 &= -113;
            }
            i0Var.t();
            boolean zG = i0Var.g(obj) | i0Var.g(lifecycleOwner);
            Object objU = i0Var.U();
            if (zG || objU == l.f6605a) {
                objU = new LifecycleResumePauseEffectScope(lifecycleOwner.getLifecycle());
                i0Var.t0(objU);
            }
            LifecycleResumeEffectImpl(lifecycleOwner, (LifecycleResumePauseEffectScope) objU, function1, i0Var, (i4 & 896) | ((i4 >> 3) & 14));
        } else {
            i0Var.c0();
        }
        LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new a(obj, lifecycleOwner2, function1, i2, i3, 1);
        }
    }

    public static final void LifecycleStartEffect(Object obj, LifecycleOwner lifecycleOwner, @NotNull Function1<? super LifecycleStartStopEffectScope, ? extends LifecycleStopOrDisposeEffectResult> function1, m mVar, int i2, int i3) {
        int i4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1408314671);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.i(obj) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ((i3 & 2) == 0 && i0Var.i(lifecycleOwner)) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var.i(function1) ? 256 : 128;
        }
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                }
            } else if ((i3 & 2) != 0) {
                lifecycleOwner = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                i4 &= -113;
            }
            i0Var.t();
            boolean zG = i0Var.g(obj) | i0Var.g(lifecycleOwner);
            Object objU = i0Var.U();
            if (zG || objU == l.f6605a) {
                objU = new LifecycleStartStopEffectScope(lifecycleOwner.getLifecycle());
                i0Var.t0(objU);
            }
            LifecycleStartEffectImpl(lifecycleOwner, (LifecycleStartStopEffectScope) objU, function1, i0Var, (i4 & 896) | ((i4 >> 3) & 14));
        } else {
            i0Var.c0();
        }
        LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new a(obj, lifecycleOwner2, function1, i2, i3, 0);
        }
    }

    @kotlin.d
    public static final void LifecycleResumeEffect(LifecycleOwner lifecycleOwner, @NotNull Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult> function1, m mVar, int i2, int i3) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-747476210);
        int i4 = i2 & 1;
        if (i0Var.Z(i4, i4 != 0)) {
            i0Var.e0();
            if (i4 != 0 && !i0Var.F()) {
                i0Var.c0();
                int i5 = i3 & 1;
            } else if ((i3 & 1) != 0) {
            }
            i0Var.t();
            defpackage.e.f(LifecycleResumeEffectNoParamError);
            return;
        }
        i0Var.c0();
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(lifecycleOwner, function1, i2, i3, 1);
        }
    }

    @kotlin.d
    public static final void LifecycleStartEffect(LifecycleOwner lifecycleOwner, @NotNull Function1<? super LifecycleStartStopEffectScope, ? extends LifecycleStopOrDisposeEffectResult> function1, m mVar, int i2, int i3) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-50807951);
        int i4 = i2 & 1;
        if (i0Var.Z(i4, i4 != 0)) {
            i0Var.e0();
            if (i4 != 0 && !i0Var.F()) {
                i0Var.c0();
                int i5 = i3 & 1;
            } else if ((i3 & 1) != 0) {
            }
            i0Var.t();
            defpackage.e.f(LifecycleStartEffectNoParamError);
            return;
        }
        i0Var.c0();
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(lifecycleOwner, function1, i2, i3, 0);
        }
    }
}
