package in.swiggy.android.customisationsheets.sheets.ui;

import androidx.lifecycle.ViewModelProvider;
import in.swiggy.android.mvvm.utils.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IndividualItemsBottomSheet f39223a;
    public final /* synthetic */ kotlin.jvm.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IndividualItemsBottomSheet f39224c;

    public h(IndividualItemsBottomSheet individualItemsBottomSheet, kotlin.jvm.internal.f fVar, IndividualItemsBottomSheet individualItemsBottomSheet2) {
        this.f39223a = individualItemsBottomSheet;
        this.b = fVar;
        this.f39224c = individualItemsBottomSheet2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        com.bureau.backendconfig.di.c cVar = this.f39224c.X1;
        if (cVar != null) {
            return new ViewModelProvider(this.f39223a, new i(cVar)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
