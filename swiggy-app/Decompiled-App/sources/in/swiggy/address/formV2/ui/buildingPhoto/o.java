package in.swiggy.address.formV2.ui.buildingPhoto;

import in.swiggy.address.formV2.data.ImageSourceType;
import in.swiggy.address.formV2.utils.AddressFromAnalyticsActions;
import in.swiggy.android.composer.common.genericpermission.data.DialogDismissAction;
import in.swiggy.android.feature.userConsent.ui.EventType;
import in.swiggy.android.feature.userConsent.ui.PopUpType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class o implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28179a;
    public final /* synthetic */ Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f28180c;

    public /* synthetic */ o(Function0 function0, Function1 function1, int i2) {
        this.f28179a = i2;
        this.b = function0;
        this.f28180c = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f28179a) {
            case 0:
                this.b.invoke();
                this.f28180c.invoke(ImageSourceType.CAMERA);
                break;
            case 1:
                this.b.invoke();
                this.f28180c.invoke(ImageSourceType.GALLERY);
                break;
            case 2:
                this.b.invoke();
                this.f28180c.invoke(AddressFromAnalyticsActions.OPEN);
                break;
            case 3:
                this.b.invoke();
                this.f28180c.invoke(DialogDismissAction.OPEN);
                break;
            case 4:
                this.b.invoke();
                this.f28180c.invoke(new in.swiggy.android.feature.userConsent.ui.b(PopUpType.STOP_SHARING, EventType.CLICK_NO));
                break;
            case 5:
                this.b.invoke();
                this.f28180c.invoke(new in.swiggy.android.feature.userConsent.ui.b(PopUpType.STOP_SHARING, EventType.CLOSE_POPUP));
                break;
            case 6:
                this.b.invoke();
                this.f28180c.invoke(new in.swiggy.android.feature.userConsent.ui.b(PopUpType.START_SHARING, EventType.CLICK_NO));
                break;
            default:
                this.b.invoke();
                this.f28180c.invoke(new in.swiggy.android.feature.userConsent.ui.b(PopUpType.START_SHARING, EventType.CLOSE_POPUP));
                break;
        }
        return Unit.f87273a;
    }
}
