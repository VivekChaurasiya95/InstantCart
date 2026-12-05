package androidx.lifecycle.serialization;

import android.os.Bundle;
import androidx.camera.camera2.internal.l;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.internal.CanonicalName_jvmKt;
import androidx.savedstate.serialization.d;
import androidx.savedstate.serialization.f;
import androidx.savedstate.serialization.g;
import com.facebook.appevents.cloudbridge.c;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.properties.e;
import kotlin.reflect.k;
import kotlinx.serialization.KSerializer;
import org.apache.commons.io.FilenameUtils;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0004:\u0001*B=\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J&\u0010\u0019\u001a\u00028\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ.\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00152\u0006\u0010\u001b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010!\u001a\u00060\u001fj\u0002` H\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010#R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010$R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010%R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010&R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Landroidx/lifecycle/serialization/SavedStateHandleDelegate;", "T", "Lkotlin/properties/e;", "", "Landroidx/savedstate/e;", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "Lkotlinx/serialization/KSerializer;", "serializer", "", PayU3DS2Constants.KEY, "Landroidx/savedstate/serialization/d;", CLConstants.INPUT_CONFIGURATION, "Lkotlin/Function0;", "init", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lkotlinx/serialization/KSerializer;Ljava/lang/String;Landroidx/savedstate/serialization/d;Lkotlin/jvm/functions/Function0;)V", "qualifiedKey", "loadInitialValue", "(Ljava/lang/String;)Ljava/lang/Object;", "thisRef", "Lkotlin/reflect/k;", "property", "getQualifiedKey", "(Ljava/lang/Object;Lkotlin/reflect/k;)Ljava/lang/String;", "getValue", "(Ljava/lang/Object;Lkotlin/reflect/k;)Ljava/lang/Object;", "value", "", "setValue", "(Ljava/lang/Object;Lkotlin/reflect/k;Ljava/lang/Object;)V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "saveState", "()Landroid/os/Bundle;", "Landroidx/lifecycle/SavedStateHandle;", "Lkotlinx/serialization/KSerializer;", "Ljava/lang/String;", "Landroidx/savedstate/serialization/d;", "Lkotlin/jvm/functions/Function0;", "cachedValue", "Ljava/lang/Object;", "UNINITIALIZED", "lifecycle-viewmodel-savedstate"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SavedStateHandleDelegate<T> implements e, androidx.savedstate.e {
    private Object cachedValue;

    @NotNull
    private final d configuration;

    @NotNull
    private final Function0<T> init;
    private final String key;

    @NotNull
    private final SavedStateHandle savedStateHandle;

    @NotNull
    private final KSerializer serializer;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/lifecycle/serialization/SavedStateHandleDelegate$UNINITIALIZED;", "", "<init>", "()V", "lifecycle-viewmodel-savedstate"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class UNINITIALIZED {

        @NotNull
        public static final UNINITIALIZED INSTANCE = new UNINITIALIZED();

        private UNINITIALIZED() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SavedStateHandleDelegate(@NotNull SavedStateHandle savedStateHandle, @NotNull KSerializer kSerializer, String str, @NotNull d dVar, @NotNull Function0<? extends T> function0) {
        savedStateHandle.getClass();
        kSerializer.getClass();
        dVar.getClass();
        function0.getClass();
        this.savedStateHandle = savedStateHandle;
        this.serializer = kSerializer;
        this.key = str;
        this.configuration = dVar;
        this.init = function0;
        this.cachedValue = UNINITIALIZED.INSTANCE;
    }

    private final String getQualifiedKey(Object thisRef, k property) {
        String str;
        String str2 = this.key;
        if (str2 != null) {
            return str2;
        }
        if (thisRef != null) {
            str = CanonicalName_jvmKt.getCanonicalName(q.a(thisRef.getClass())) + FilenameUtils.EXTENSION_SEPARATOR;
        } else {
            str = "";
        }
        StringBuilder sbY = l.y(str);
        sbY.append(property.getName());
        return sbY.toString();
    }

    private final T loadInitialValue(String qualifiedKey) {
        Bundle bundle = (Bundle) this.savedStateHandle.get(qualifiedKey);
        if (bundle == null) {
            return (T) this.init.invoke();
        }
        KSerializer kSerializer = this.serializer;
        kSerializer.getClass();
        d dVar = this.configuration;
        dVar.getClass();
        return (T) new f(bundle, dVar).D(kSerializer);
    }

    @Override // kotlin.properties.d
    public T getValue(Object thisRef, @NotNull k property) {
        property.getClass();
        if (Intrinsics.e(this.cachedValue, UNINITIALIZED.INSTANCE)) {
            String qualifiedKey = getQualifiedKey(thisRef, property);
            this.savedStateHandle.setSavedStateProvider(qualifiedKey, this);
            this.cachedValue = loadInitialValue(qualifiedKey);
        }
        return (T) this.cachedValue;
    }

    @Override // androidx.savedstate.e
    @NotNull
    public Bundle saveState() {
        if (Intrinsics.e(this.cachedValue, UNINITIALIZED.INSTANCE)) {
            p0.c();
            Pair[] pairArr = new Pair[0];
            return c.g((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        }
        Object obj = this.cachedValue;
        KSerializer kSerializer = this.serializer;
        d dVar = this.configuration;
        kSerializer.getClass();
        dVar.getClass();
        p0.c();
        Bundle bundleG = c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
        new g(bundleG, dVar).e(kSerializer, obj);
        return bundleG;
    }

    public void setValue(Object thisRef, @NotNull k property, T value) {
        property.getClass();
        if (Intrinsics.e(this.cachedValue, UNINITIALIZED.INSTANCE)) {
            this.savedStateHandle.setSavedStateProvider(getQualifiedKey(thisRef, property), this);
        }
        this.cachedValue = value;
    }
}
