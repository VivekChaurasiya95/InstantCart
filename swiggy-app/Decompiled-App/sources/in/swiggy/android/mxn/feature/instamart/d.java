package in.swiggy.android.mxn.feature.instamart;

import androidx.lifecycle.ViewModelProvider;
import com.facebook.appevents.internal.e;
import in.swiggy.android.mvvm.utils.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TooltipHighlightFragment f59091a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TooltipHighlightFragment f59092c;

    public d(TooltipHighlightFragment tooltipHighlightFragment, f fVar, TooltipHighlightFragment tooltipHighlightFragment2) {
        this.f59091a = tooltipHighlightFragment;
        this.b = fVar;
        this.f59092c = tooltipHighlightFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        javax.inject.a aVar = this.f59092c.O;
        if (aVar != null) {
            return new ViewModelProvider(this.f59091a, new i(aVar)).get(e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
