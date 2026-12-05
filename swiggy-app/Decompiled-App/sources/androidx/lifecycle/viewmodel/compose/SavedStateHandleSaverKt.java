package androidx.lifecycle.viewmodel.compose;

import android.os.Bundle;
import androidx.camera.core.b0;
import androidx.compose.animation.core.g0;
import androidx.compose.foundation.o1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.saveable.j;
import androidx.compose.runtime.saveable.k;
import androidx.compose.runtime.saveable.l;
import androidx.compose.runtime.snapshots.o;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.lifecycle.SavedStateHandle;
import androidx.work.impl.model.e;
import com.google.gson.internal.c;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.properties.d;
import org.apache.commons.io.FilenameUtils;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aK\u0010\t\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001aQ\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u00052\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u0007H\u0007¢\u0006\u0004\b\t\u0010\r\u001a_\u0010\t\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00028\u00000\u000f0\u000e\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0007¢\u0006\u0004\b\t\u0010\u0010\u001ak\u0010\t\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00028\u00000\u00120\u000e\"\u0004\b\u0000\u0010\u0001\"\u000e\b\u0001\u0010\u0011*\b\u0012\u0004\u0012\u00028\u00000\f*\u00020\u00022\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007H\u0007¢\u0006\u0004\b\u0013\u0010\u0010\u001aE\u0010\u0015\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\f0\u0005\"\u0004\b\u0000\u0010\u00012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"", "T", "Landroidx/lifecycle/SavedStateHandle;", "", PayU3DS2Constants.KEY, "Landroidx/compose/runtime/saveable/j;", "saver", "Lkotlin/Function0;", "init", "saveable", "(Landroidx/lifecycle/SavedStateHandle;Ljava/lang/String;Landroidx/compose/runtime/saveable/j;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "stateSaver", "Landroidx/compose/runtime/h1;", "(Landroidx/lifecycle/SavedStateHandle;Ljava/lang/String;Landroidx/compose/runtime/saveable/j;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/h1;", "Lkotlin/properties/c;", "Lkotlin/properties/d;", "(Landroidx/lifecycle/SavedStateHandle;Landroidx/compose/runtime/saveable/j;Lkotlin/jvm/functions/Function0;)Lkotlin/properties/c;", "M", "Lkotlin/properties/e;", "saveableMutableState", "inner", "mutableStateSaver", "(Landroidx/compose/runtime/saveable/j;)Landroidx/compose/runtime/saveable/j;", "lifecycle-viewmodel-compose"}, k = 2, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SavedStateHandleSaverKt {
    private static final <T> j mutableStateSaver(j jVar) {
        jVar.getClass();
        return new e(1, new g0(jVar, 13), new o1(jVar, 23));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h1 mutableStateSaver$lambda$0$0(j jVar, l lVar, h1 h1Var) {
        if (!(h1Var instanceof o)) {
            c.t("If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()");
            return null;
        }
        o oVar = (o) h1Var;
        Object objA = jVar.a(lVar, oVar.getValue());
        w0 w0VarE = oVar.e();
        w0VarE.getClass();
        return t.o(objA, w0VarE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h1 mutableStateSaver$lambda$0$1(j jVar, h1 h1Var) {
        Object objB = null;
        if (!(h1Var instanceof o)) {
            c.t("Failed requirement.");
            return null;
        }
        o oVar = (o) h1Var;
        if (oVar.getValue() != null) {
            Object value = oVar.getValue();
            value.getClass();
            objB = jVar.b(value);
        }
        w0 w0VarE = oVar.e();
        w0VarE.getClass();
        return t.o(objB, w0VarE);
    }

    @SavedStateHandleSaveableApi
    @NotNull
    /* JADX INFO: renamed from: saveable, reason: collision with other method in class */
    public static final <T> T m17saveable(@NotNull SavedStateHandle savedStateHandle, @NotNull String str, @NotNull final j jVar, @NotNull Function0<? extends T> function0) {
        T t;
        Object obj;
        jVar.getClass();
        Bundle bundle = (Bundle) savedStateHandle.get(str);
        if (bundle == null || (obj = bundle.get("value")) == null || (t = (T) jVar.b(obj)) == null) {
            t = (T) function0.invoke();
        }
        final T t2 = t;
        savedStateHandle.setSavedStateProvider(str, new androidx.savedstate.e() { // from class: androidx.lifecycle.viewmodel.compose.a
            @Override // androidx.savedstate.e
            public final Bundle saveState() {
                return SavedStateHandleSaverKt.saveable$lambda$0(jVar, t2);
            }
        });
        return t;
    }

    public static /* synthetic */ Object saveable$default(SavedStateHandle savedStateHandle, String str, j jVar, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            jVar = k.f6685a;
        }
        return m17saveable(savedStateHandle, str, jVar, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle saveable$lambda$0(j jVar, Object obj) {
        Pair[] pairArr;
        Map mapB = o0.b(new Pair("value", jVar.a(new SavedStateHandleSaverKt$saveable$1$1$1(SavedStateHandle.INSTANCE), obj)));
        if (mapB.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapB.size());
            for (Map.Entry entry : mapB.entrySet()) {
                arrayList.add(new Pair((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        return com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
    }

    private static final d saveable$lambda$1(SavedStateHandle savedStateHandle, j jVar, Function0 function0, Object obj, kotlin.reflect.k kVar) {
        String str;
        if (obj != null) {
            str = q.a(obj.getClass()).e() + FilenameUtils.EXTENSION_SEPARATOR;
        } else {
            str = "";
        }
        StringBuilder sbY = androidx.camera.camera2.internal.l.y(str);
        sbY.append(kVar.getName());
        return new b0(m17saveable(savedStateHandle, sbY.toString(), jVar, function0), 9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object saveable$lambda$1$0(Object obj, Object obj2, kotlin.reflect.k kVar) {
        return obj;
    }

    private static final kotlin.properties.e saveable$lambda$2(SavedStateHandle savedStateHandle, j jVar, Function0 function0, Object obj, kotlin.reflect.k kVar) {
        String str;
        if (obj != null) {
            str = q.a(obj.getClass()).e() + FilenameUtils.EXTENSION_SEPARATOR;
        } else {
            str = "";
        }
        StringBuilder sbY = androidx.camera.camera2.internal.l.y(str);
        sbY.append(kVar.getName());
        final h1 h1VarSaveable = saveable(savedStateHandle, sbY.toString(), jVar, (Function0<? extends h1>) function0);
        return new kotlin.properties.e() { // from class: androidx.lifecycle.viewmodel.compose.SavedStateHandleSaverKt$saveable$3$1
            /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
            @Override // kotlin.properties.d
            public T getValue(Object thisRef, kotlin.reflect.k property) {
                return h1VarSaveable.getValue();
            }

            public void setValue(Object thisRef, kotlin.reflect.k property, T value) {
                h1VarSaveable.setValue(value);
            }
        };
    }

    @SavedStateHandleSaveableApi
    @NotNull
    public static final <T, M extends h1> kotlin.properties.c saveableMutableState(@NotNull SavedStateHandle savedStateHandle, @NotNull j jVar, @NotNull Function0<? extends M> function0) {
        return new b0(function0, 8);
    }

    public static /* synthetic */ kotlin.properties.c saveableMutableState$default(SavedStateHandle savedStateHandle, j jVar, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            jVar = k.f6685a;
        }
        return saveableMutableState(savedStateHandle, jVar, function0);
    }

    public static /* synthetic */ kotlin.properties.c saveable$default(SavedStateHandle savedStateHandle, j jVar, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            jVar = k.f6685a;
        }
        return saveable(savedStateHandle, jVar, function0);
    }

    @SavedStateHandleSaveableApi
    @NotNull
    public static final <T> h1 saveable(@NotNull SavedStateHandle savedStateHandle, @NotNull String str, @NotNull j jVar, @NotNull Function0<? extends h1> function0) {
        return (h1) m17saveable(savedStateHandle, str, mutableStateSaver(jVar), (Function0) function0);
    }

    @SavedStateHandleSaveableApi
    @NotNull
    public static final <T> kotlin.properties.c saveable(@NotNull SavedStateHandle savedStateHandle, @NotNull j jVar, @NotNull Function0<? extends T> function0) {
        return new b0(function0, 8);
    }
}
