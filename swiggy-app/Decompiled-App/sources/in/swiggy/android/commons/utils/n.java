package in.swiggy.android.commons.utils;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements io.reactivex.functions.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32017a;
    public final /* synthetic */ androidx.databinding.n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.databinding.m f32018c;

    public /* synthetic */ n(androidx.databinding.n nVar, androidx.databinding.m mVar, int i2) {
        this.f32017a = i2;
        this.b = nVar;
        this.f32018c = mVar;
    }

    @Override // io.reactivex.functions.a
    public final void run() {
        int i2 = this.f32017a;
        androidx.databinding.m mVar = this.f32018c;
        androidx.databinding.n nVar = this.b;
        switch (i2) {
            case 0:
                nVar.y3((o) mVar);
                break;
            case 1:
                ((ObservableField) nVar).y3((in.swiggy.android.commonsui.extensions.d) mVar);
                break;
            case 2:
                ((ObservableField) nVar).y3((in.swiggy.android.commonsui.extensions.d) mVar);
                break;
            case 3:
                ((ObservableBoolean) nVar).y3((in.swiggy.android.widget.dish.compose.factory.f) mVar);
                break;
            default:
                ((ObservableBoolean) nVar).y3((in.swiggy.android.composer.common.m) mVar);
                break;
        }
    }
}
