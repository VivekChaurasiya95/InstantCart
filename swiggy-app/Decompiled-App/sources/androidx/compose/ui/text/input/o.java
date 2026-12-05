package androidx.compose.ui.text.input;

import android.os.Bundle;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes.dex */
public class o extends n {
    @Override // androidx.compose.ui.text.input.n, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i2, Bundle bundle) {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            return uVar.commitContent(inputContentInfo, i2, bundle);
        }
        return false;
    }
}
