package androidx.compose.foundation.text;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;

/* JADX INFO: loaded from: classes.dex */
public final class c2 implements androidx.compose.runtime.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4579a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4580c;

    public /* synthetic */ c2(int i2, Object obj, Object obj2) {
        this.f4579a = i2;
        this.b = obj;
        this.f4580c = obj2;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() {
        int i2 = this.f4579a;
        Object obj = this.f4580c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj2;
                androidx.compose.foundation.interaction.n nVar = (androidx.compose.foundation.interaction.n) h1Var.getValue();
                if (nVar != null) {
                    androidx.compose.foundation.interaction.m mVar = new androidx.compose.foundation.interaction.m(nVar);
                    androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) obj;
                    if (lVar != null) {
                        lVar.b(mVar);
                    }
                    h1Var.setValue(null);
                }
                break;
            case 1:
                ((ObservableField) obj2).y3((in.swiggy.android.composer.common.n) obj);
                break;
            default:
                ((ObservableBoolean) obj2).y3((in.swiggy.android.composer.common.n) obj);
                break;
        }
    }
}
