package androidx.lifecycle.serialization;

import androidx.lifecycle.SavedStateHandle;
import com.google.android.gms.common.api.internal.e0;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import kotlin.Metadata;
import kotlin.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.e;
import kotlinx.serialization.KSerializer;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aW\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00028\u00000\t\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\b\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0087\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001aS\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00028\u00000\t\"\u0006\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\b\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0087\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\u000b\u001a]\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00028\u00000\t\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000f\u001aY\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0007¢\u0006\u0004\b\f\u0010\u000f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0010"}, d2 = {"", "T", "Landroidx/lifecycle/SavedStateHandle;", "", PayU3DS2Constants.KEY, "Landroidx/savedstate/serialization/d;", CLConstants.INPUT_CONFIGURATION, "Lkotlin/Function0;", "init", "Lkotlin/properties/e;", "saved", "(Landroidx/lifecycle/SavedStateHandle;Ljava/lang/String;Landroidx/savedstate/serialization/d;Lkotlin/jvm/functions/Function0;)Lkotlin/properties/e;", "savedNullable", "Lkotlinx/serialization/KSerializer;", "serializer", "(Landroidx/lifecycle/SavedStateHandle;Lkotlinx/serialization/KSerializer;Ljava/lang/String;Landroidx/savedstate/serialization/d;Lkotlin/jvm/functions/Function0;)Lkotlin/properties/e;", "lifecycle-viewmodel-savedstate"}, k = 2, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SavedStateHandleDelegateKt {
    @d
    public static final /* synthetic */ e saved(SavedStateHandle savedStateHandle, KSerializer kSerializer, String str, androidx.savedstate.serialization.d dVar, Function0 function0) {
        savedStateHandle.getClass();
        kSerializer.getClass();
        dVar.getClass();
        function0.getClass();
        return new SavedStateHandleDelegate(savedStateHandle, kSerializer, str, dVar, function0);
    }

    public static e saved$default(SavedStateHandle savedStateHandle, String str, androidx.savedstate.serialization.d dVar, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            dVar = androidx.savedstate.serialization.d.f11960c;
        }
        savedStateHandle.getClass();
        dVar.getClass();
        function0.getClass();
        e0 e0Var = dVar.f11961a;
        Intrinsics.k();
        throw null;
    }

    @NotNull
    public static final <T> e savedNullable(@NotNull SavedStateHandle savedStateHandle, @NotNull KSerializer kSerializer, String str, @NotNull androidx.savedstate.serialization.d dVar, @NotNull Function0<? extends T> function0) {
        savedStateHandle.getClass();
        kSerializer.getClass();
        dVar.getClass();
        function0.getClass();
        return new SavedStateHandleDelegate(savedStateHandle, kSerializer, str, dVar, function0);
    }

    public static e savedNullable$default(SavedStateHandle savedStateHandle, String str, androidx.savedstate.serialization.d dVar, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            dVar = androidx.savedstate.serialization.d.f11960c;
        }
        savedStateHandle.getClass();
        dVar.getClass();
        function0.getClass();
        e0 e0Var = dVar.f11961a;
        Intrinsics.k();
        throw null;
    }

    public static /* synthetic */ e saved$default(SavedStateHandle savedStateHandle, KSerializer kSerializer, String str, androidx.savedstate.serialization.d dVar, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            dVar = androidx.savedstate.serialization.d.f11960c;
        }
        return saved(savedStateHandle, kSerializer, str, dVar, function0);
    }

    public static /* synthetic */ e savedNullable$default(SavedStateHandle savedStateHandle, KSerializer kSerializer, String str, androidx.savedstate.serialization.d dVar, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            dVar = androidx.savedstate.serialization.d.f11960c;
        }
        return savedNullable(savedStateHandle, kSerializer, str, dVar, function0);
    }

    @d
    public static final <T> e saved(SavedStateHandle savedStateHandle, String str, androidx.savedstate.serialization.d dVar, Function0<? extends T> function0) {
        savedStateHandle.getClass();
        dVar.getClass();
        function0.getClass();
        e0 e0Var = dVar.f11961a;
        Intrinsics.k();
        throw null;
    }

    public static final <T> e savedNullable(SavedStateHandle savedStateHandle, String str, androidx.savedstate.serialization.d dVar, Function0<? extends T> function0) {
        savedStateHandle.getClass();
        dVar.getClass();
        function0.getClass();
        e0 e0Var = dVar.f11961a;
        Intrinsics.k();
        throw null;
    }
}
