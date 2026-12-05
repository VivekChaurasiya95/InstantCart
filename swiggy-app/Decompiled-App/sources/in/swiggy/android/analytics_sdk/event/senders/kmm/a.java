package in.swiggy.android.analytics_sdk.event.senders.kmm;

import in.swiggy.android.mxn.feature.dineout.entityTile.ui.g;
import in.swiggy.klytics.model.common.f;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.z;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30150a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f30151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f30152d;

    public /* synthetic */ a(String str, String str2, String str3, int i2) {
        this.f30150a = i2;
        this.b = str;
        this.f30151c = str2;
        this.f30152d = str3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f30150a;
        String str = this.f30152d;
        String str2 = this.f30151c;
        switch (i2) {
            case 0:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                z zVar = new z(linkedHashMap);
                g gVar = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar = (in.swiggy.klytics.transformer.c) gVar.b;
                cVar.getClass();
                String string = zVar.toString();
                String str3 = this.b;
                str3.getClass();
                return cVar.e(new f("impression", CLConstants.LABEL_ACCOUNT, "impression-my-super", str3, 9999L, string, new in.swiggy.klytics.model.input.e()));
            case 1:
                g gVar2 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar2 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar2 = (in.swiggy.klytics.transformer.c) gVar2.b;
                cVar2.getClass();
                Long lS0 = StringsKt.s0(10, str2);
                return cVar2.e(new f("impression", CLConstants.LABEL_ACCOUNT, "impression-gift-added-banner", this.b, lS0 != null ? lS0.longValue() : 9999L, this.f30152d, new in.swiggy.klytics.model.input.e()));
            case 2:
                g gVar3 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar3 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar3 = (in.swiggy.klytics.transformer.c) gVar3.b;
                cVar3.getClass();
                Long lS1 = StringsKt.s0(10, str2);
                return cVar3.e(new f("click", CLConstants.LABEL_ACCOUNT, "click-gift-added", this.b, lS1 != null ? lS1.longValue() : 9999L, this.f30152d, new in.swiggy.klytics.model.input.e()));
            default:
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                z zVar2 = new z(linkedHashMap2);
                g gVar4 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar4 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar4 = (in.swiggy.klytics.transformer.c) gVar4.b;
                cVar4.getClass();
                return cVar4.e(new f("click", CLConstants.LABEL_ACCOUNT, "click-my-super", this.b, 9999L, zVar2.toString(), new in.swiggy.klytics.model.input.e()));
        }
    }
}
