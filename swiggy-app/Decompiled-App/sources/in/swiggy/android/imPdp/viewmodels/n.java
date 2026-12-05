package in.swiggy.android.imPdp.viewmodels;

import in.swiggy.android.perfkit.mediapolicy.MediaIntent;
import in.swiggy.dls.im.componentkit.items.MediaPlaybackIntent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class n implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52920a;
    public final /* synthetic */ u b;

    public /* synthetic */ n(u uVar, int i2) {
        this.f52920a = i2;
        this.b = uVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MediaIntent mediaIntent;
        in.swiggy.android.perfkit.mediapolicy.c cVarA;
        int i2 = this.f52920a;
        u uVar = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                str.getClass();
                uVar.R4 = str;
                return Unit.f87273a;
            case 1:
                in.swiggy.android.tejas.commons.feature.e eVar = (in.swiggy.android.tejas.commons.feature.e) obj;
                eVar.getClass();
                uVar.f4().f52738a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.instamart.pdp.h(eVar)));
                return Unit.f87273a;
            default:
                MediaPlaybackIntent mediaPlaybackIntent = (MediaPlaybackIntent) obj;
                mediaPlaybackIntent.getClass();
                int i3 = s.f52933c[mediaPlaybackIntent.ordinal()];
                boolean z = true;
                if (i3 == 1) {
                    mediaIntent = MediaIntent.AUTOMATIC;
                } else {
                    if (i3 != 2) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    mediaIntent = MediaIntent.USER_INITIATED;
                }
                in.swiggy.android.perfkit.mediapolicy.e eVar2 = uVar.f52944m;
                if (eVar2 != null && (cVarA = eVar2.a(mediaIntent)) != null) {
                    z = cVarA.f61921a;
                }
                return Boolean.valueOf(z);
        }
    }
}
