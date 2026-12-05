package in.swiggy.android.mndutils.interfaces;

import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.PopUpDialog;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PopUpDialog f57132a;

    public a(PopUpDialog popUpDialog) {
        this.f57132a = popUpDialog;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f57132a, ((a) obj).f57132a);
    }

    public final int hashCode() {
        PopUpDialog popUpDialog = this.f57132a;
        if (popUpDialog == null) {
            return 0;
        }
        return popUpDialog.hashCode();
    }

    public final String toString() {
        return "LaunchCustomDialog(popUpDialog=" + this.f57132a + ")";
    }
}
