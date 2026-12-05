package in.swiggy.android.discovery.services;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.AdditionalInfo;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData f42388a;
    public final MutableLiveData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f42389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.dorestaurantdetail.ui.b f42390d;

    public d(String str) {
        str.getClass();
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f42388a = mutableLiveData;
        this.b = mutableLiveData;
    }

    public static void b(d dVar, BusinessLine businessLine, ThemeType themeType, List list, int i2, boolean z, int i3) {
        if ((i3 & 32) != 0) {
            z = false;
        }
        businessLine.getClass();
        themeType.getClass();
        list.getClass();
        dVar.f42388a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.interfaces.k(businessLine, themeType, list, i2, false, z)));
    }

    public final void a(AdditionalInfo additionalInfo, String str, BusinessLine businessLine) {
        additionalInfo.getClass();
        str.getClass();
        businessLine.getClass();
        this.f42389c = true;
        in.swiggy.android.dorestaurantdetail.ui.b bVar = this.f42390d;
        if (bVar != null) {
            bVar.invoke();
        }
        this.f42388a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.interfaces.h(additionalInfo, str, businessLine)));
    }
}
