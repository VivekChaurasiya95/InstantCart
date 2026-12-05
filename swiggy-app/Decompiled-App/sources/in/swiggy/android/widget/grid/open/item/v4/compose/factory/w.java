package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import in.swiggy.dls.im.componentkit.items.MediaPlaybackIntent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class w implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72565a;
    public final /* synthetic */ y b;

    public /* synthetic */ w(y yVar, int i2) {
        this.f72565a = i2;
        this.b = yVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f72565a;
        y yVar = this.b;
        switch (i2) {
            case 0:
                MediaPlaybackIntent mediaPlaybackIntent = (MediaPlaybackIntent) obj;
                mediaPlaybackIntent.getClass();
                return Boolean.valueOf(mediaPlaybackIntent != MediaPlaybackIntent.USER_INITIATED && ((Boolean) ((OpenItemV4ListingVideoProvider$session$1$1) yVar.f72569d).invoke()).booleanValue());
            case 1:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((w2) yVar.f72576k).setValue(bool);
                return Unit.f87273a;
            default:
                in.swiggy.android.widget.grid.open.item.v4.compose.kit.c0 c0Var = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.c0) obj;
                c0Var.getClass();
                h1 h1Var = yVar.f72577l;
                if (!Intrinsics.e((in.swiggy.android.widget.grid.open.item.v4.compose.kit.c0) ((w2) h1Var).getValue(), c0Var)) {
                    ((w2) h1Var).setValue(c0Var);
                }
                return Unit.f87273a;
        }
    }
}
