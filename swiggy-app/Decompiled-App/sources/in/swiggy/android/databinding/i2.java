package in.swiggy.android.databinding;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.tejas.commons.listing.grid.model.PopupInfo;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class i2 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41372a;
    public in.swiggy.android.feature.themedrop.c b;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f41372a) {
            case 0:
                this.b.f50531f.postValue(Boolean.TRUE);
                break;
            default:
                in.swiggy.android.feature.themedrop.c cVar = this.b;
                MutableLiveData mutableLiveData = cVar.f50533h;
                PopupInfo popupInfo = (PopupInfo) cVar.f50530e.getValue();
                mutableLiveData.postValue(popupInfo != null ? popupInfo.getCta() : null);
                break;
        }
        return null;
    }
}
