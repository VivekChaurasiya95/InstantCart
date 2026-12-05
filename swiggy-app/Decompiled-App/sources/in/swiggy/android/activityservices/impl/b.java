package in.swiggy.android.activityservices.impl;

import androidx.camera.camera2.internal.l;
import androidx.work.impl.model.j;
import in.swiggy.android.apputils.AddressTwoStepScreen1Configuration;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.mvvm.services.m;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f29884h = l.o("AddressFragmentService", ".addressDialog");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f29885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.moengage.core.internal.repository.e f29886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AppType f29887g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(m mVar, com.moengage.core.internal.repository.e eVar, AppType appType) {
        super(mVar);
        mVar.getClass();
        appType.getClass();
        this.f29885e = mVar;
        this.f29886f = eVar;
        this.f29887g = appType;
    }

    public final void G() {
        this.f29886f.getClass();
        m mVar = this.f29885e;
        mVar.getClass();
        in.swiggy.android.utils.c.n(mVar, new AddressTwoStepScreen1Configuration(true, false, false, "manage-address", null, null, 896), null);
    }
}
