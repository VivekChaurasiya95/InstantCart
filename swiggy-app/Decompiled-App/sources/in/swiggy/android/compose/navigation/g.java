package in.swiggy.android.compose.navigation;

import androidx.compose.foundation.lazy.layout.r1;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.google.android.material.internal.l;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r1 f33844a;
    public final l b;

    public g(@NotNull SavedStateHandle savedStateHandle) {
        savedStateHandle.getClass();
        this.f33844a = new r1(savedStateHandle);
        this.b = new l(savedStateHandle, 19);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        r1 r1Var = this.f33844a;
        LinkedHashMap linkedHashMap = (LinkedHashMap) r1Var.f4070d;
        com.payu.crashlogger.e.p();
        if (!r1Var.b) {
            r1Var.b = true;
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                ((c) it.next()).f33835a.e(null);
            }
            linkedHashMap.clear();
            ((LinkedHashMap) r1Var.f4071e).clear();
        }
        super.onCleared();
    }
}
