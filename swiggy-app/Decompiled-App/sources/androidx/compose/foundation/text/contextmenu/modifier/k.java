package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.foundation.text.selection.h0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public static final androidx.compose.ui.q a(androidx.compose.ui.q qVar, h0 h0Var) {
        return qVar.then(new b(h0Var));
    }

    public static final androidx.compose.ui.q b(Function2 function2) {
        return new g(function2);
    }
}
