package androidx.navigation.internal;

import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SavedStateHandle f11000a;

    public b(@NotNull SavedStateHandle savedStateHandle) {
        savedStateHandle.getClass();
        this.f11000a = savedStateHandle;
    }

    public final SavedStateHandle J3() {
        return this.f11000a;
    }
}
