package in.swiggy.android.track.v4.viewmodels;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.utils.w;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67499a;
    public final /* synthetic */ i b;

    public /* synthetic */ d(i iVar, int i2) {
        this.f67499a = i2;
        this.b = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f67499a;
        Object objB = null;
        i iVar = this.b;
        switch (i2) {
            case 0:
                String str = iVar.y;
                if (str != null && !StringsKt.T(str)) {
                    kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.q(iVar.f67506g.b(str), new TrackActionsFragmentViewModel$loadAddressAndLaunchDirectionsToReach$1(iVar, null), 3), ViewModelKt.getViewModelScope(iVar));
                }
                return Unit.f87273a;
            default:
                String value = iVar.f67510k.getValue("delivery_instruction_icon_config");
                if (value == null) {
                    value = "{\"1\":{\"active\":\"track_assets/unified_page/mic-02_Selected.png\",\"inactive\":\"track_assets/unified_page/mic-02%20(1).png\"},\"2\":{\"active\":\"track_assets/unified_page/door-01_Selected.png\",\"inactive\":\"track_assets/unified_page/door-01.png\"},\"3\":{\"active\":\"track_assets/unified_page/phone-erase_Selected.png\",\"inactive\":\"track_assets/unified_page/phone-erase.png\"},\"4\":{\"active\":\"track_assets/unified_page/notification-off-02_Selected.png\",\"inactive\":\"track_assets/unified_page/notification-off-02.png\"},\"5\":{\"active\":\"track_assets/unified_page/police-cap_Selected.png\",\"inactive\":\"track_assets/unified_page/police-cap.png\"}}";
                }
                kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                if (!StringsKt.T(value)) {
                    try {
                        kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                        rVar2.getClass();
                        objB = rVar2.b(value, new r0(z1.f88597a, g.Companion.serializer()));
                    } catch (Throwable th) {
                        w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
                    }
                    break;
                }
                Map map = (Map) objB;
                return map == null ? p0.c() : map;
        }
    }
}
