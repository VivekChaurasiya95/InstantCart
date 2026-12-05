package androidx.navigation;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static l a(androidx.compose.ui.text.font.a aVar, a0 a0Var, Bundle bundle, Lifecycle.State state, r rVar) {
        String string = UUID.randomUUID().toString();
        string.getClass();
        a0Var.getClass();
        state.getClass();
        return new l(aVar, a0Var, bundle, state, rVar, string, null);
    }
}
