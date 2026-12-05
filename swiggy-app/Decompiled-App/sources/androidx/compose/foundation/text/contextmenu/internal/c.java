package androidx.compose.foundation.text.contextmenu.internal;

import in.swiggy.dls.componentkit.basecrouton.ui.CroutonsHalfCard;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4603a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ c(int i2, Function0 function0) {
        this.f4603a = i2;
        this.b = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f4603a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                function0.invoke();
                break;
            case 1:
                function0.invoke();
                break;
            case 2:
                function0.invoke();
                break;
            case 3:
                function0.invoke();
                break;
            case 4:
                function0.getClass();
                function0.invoke();
                break;
            case 5:
                function0.invoke();
                break;
            case 6:
                function0.invoke();
                break;
            case 7:
                function0.invoke();
                break;
            case 8:
                function0.invoke();
                break;
            case 9:
                function0.invoke();
                break;
            case 10:
                function0.invoke();
                break;
            default:
                int i3 = CroutonsHalfCard.f80194m;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
        }
    }
}
